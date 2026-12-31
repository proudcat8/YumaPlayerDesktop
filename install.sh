#!/usr/bin/env bash
# One-command Linux installer for YumaPlayer Desktop.
#
# Clone the repository and run:
#   ./install.sh
#
# The script checks runtime dependencies, builds the self-contained app image,
# and installs it for the current user under ~/.local (no root required for the
# install itself).
set -euo pipefail

REPO_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$REPO_ROOT"

SKIP_DEPS=0
RUN_TESTS=1

usage() {
  cat <<'EOF'
Usage: ./install.sh [options]

Options:
  --skip-deps    Do not try to install missing system packages
  --no-tests     Skip the Gradle unit tests while building
  -h, --help     Show this help
  --uninstall    Remove the current user installation

The installer needs Linux, Java 17 or newer (Gradle provisions JDK 21 for the
build), and an internet connection for Gradle dependencies. Runtime playback
uses mpv, yt-dlp and ffmpeg; missing packages are installed automatically when
a supported package manager (pacman, apt-get, dnf or zypper) is available.
EOF
}

if [[ $# -gt 0 ]]; then
  for arg in "$@"; do
    case "$arg" in
      --skip-deps) SKIP_DEPS=1 ;;
      --no-tests) RUN_TESTS=0 ;;
      -h|--help) usage; exit 0 ;;
      --uninstall)
        exec "$REPO_ROOT/desktop/packaging/linux/install-local.sh" --uninstall
        ;;
      *)
        echo "Unknown option: $arg" >&2
        usage >&2
        exit 2
        ;;
    esac
  done
fi

if [[ "$(uname -s)" != "Linux" ]]; then
  echo "This installer is for Linux. On Windows, download the latest .msi installer from GitHub Releases." >&2
  exit 1
fi

need_cmd() {
  command -v "$1" >/dev/null 2>&1
}

run_root() {
  if [[ $EUID -eq 0 ]]; then
    "$@"
  elif need_cmd sudo; then
    sudo "$@"
  else
    return 1
  fi
}

install_packages() {
  local packages=("$@")
  if need_cmd pacman; then
    run_root pacman -S --needed --noconfirm "${packages[@]}"
  elif need_cmd apt-get; then
    run_root apt-get update
    run_root apt-get install -y "${packages[@]}"
  elif need_cmd dnf; then
    run_root dnf install -y "${packages[@]}"
  elif need_cmd zypper; then
    run_root zypper --non-interactive install "${packages[@]}"
  else
    return 1
  fi
}

ensure_runtime_dependencies() {
  local missing=()
  for cmd in mpv yt-dlp ffmpeg; do
    if ! need_cmd "$cmd"; then
      missing+=("$cmd")
    fi
  done
  if [[ ${#missing[@]} -eq 0 ]]; then
    return 0
  fi

  if [[ $SKIP_DEPS -eq 1 ]]; then
    echo "Warning: missing runtime dependencies: ${missing[*]}" >&2
    echo "Playback needs mpv and yt-dlp; ffmpeg is recommended." >&2
    return 0
  fi

  echo "Installing missing runtime dependencies: ${missing[*]}"
  if ! install_packages "${missing[@]}"; then
    echo "Warning: could not install ${missing[*]} automatically." >&2
    echo "Install them with your package manager (for example: sudo pacman -S mpv yt-dlp ffmpeg, or sudo apt install mpv yt-dlp ffmpeg)." >&2
  fi

  missing=()
  for cmd in mpv yt-dlp ffmpeg; do
    if ! need_cmd "$cmd"; then
      missing+=("$cmd")
    fi
  done
  if [[ ${#missing[@]} -gt 0 ]]; then
    echo "Warning: still missing: ${missing[*]}. The app will install, but playback may fail until these are available." >&2
  fi
}

java_major() {
  local line major
  line="$(java -version 2>&1 | head -n 1 || true)"
  if [[ "$line" =~ version\ \"([0-9]+) ]]; then
    major="${BASH_REMATCH[1]}"
    echo "$major"
  else
    echo 0
  fi
}

ensure_java() {
  if need_cmd java; then
    local major
    major="$(java_major)"
    if [[ "$major" -ge 17 ]]; then
      return 0
    fi
    echo "Java 17 or newer is required to run the Gradle wrapper (found Java ${major})."
  else
    echo "Java was not found."
  fi

  if [[ $SKIP_DEPS -eq 1 ]]; then
    echo "Install Java 17 or newer (JDK 21 is recommended) and re-run ./install.sh." >&2
    exit 1
  fi

  echo "Installing a JDK..."
  if need_cmd pacman; then
    install_packages jdk-openjdk || true
  elif need_cmd apt-get; then
    install_packages openjdk-21-jdk || install_packages openjdk-17-jdk || true
  elif need_cmd dnf; then
    install_packages java-21-openjdk-devel || install_packages java-17-openjdk-devel || true
  elif need_cmd zypper; then
    install_packages java-21-openjdk-devel || install_packages java-17-openjdk-devel || true
  fi

  if ! need_cmd java || [[ "$(java_major)" -lt 17 ]]; then
    echo "Could not install Java automatically. Install JDK 21 (for example jdk-openjdk or openjdk-21-jdk) and re-run ./install.sh." >&2
    exit 1
  fi
}

ensure_runtime_dependencies
ensure_java

echo "Building YumaPlayer Desktop..."
if [[ $RUN_TESTS -eq 1 ]]; then
  ./gradlew -p desktop :test createDistributable --console=plain
else
  ./gradlew -p desktop createDistributable --console=plain
fi

echo "Installing YumaPlayer Desktop for the current user..."
"$REPO_ROOT/desktop/packaging/linux/install-local.sh"

echo
echo "YumaPlayer Desktop is installed."
if [[ ":$PATH:" != *":$HOME/.local/bin:"* ]]; then
  echo "Run it with: $HOME/.local/bin/yumaplayer"
  echo "Or launch YumaPlayer from your application menu."
else
  echo "Run it with: yumaplayer"
  echo "Or launch YumaPlayer from your application menu."
fi
