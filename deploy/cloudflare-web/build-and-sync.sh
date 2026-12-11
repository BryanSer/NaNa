#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/../.." && pwd)"
DEPLOY_DIR="$ROOT_DIR/deploy/cloudflare-web"

echo "==> 1. Building shared-core JS ES module library & Compose WasmJS bundle..."
cd "$ROOT_DIR"
./gradlew :shared-core:jvmTest :server:test :shared-core:jsBrowserProductionLibraryDistribution :composeApp:wasmJsBrowserDistribution

echo "==> 2. Syncing Kotlin/JS engine into deploy/cloudflare-web/src/engine..."
rm -rf "$DEPLOY_DIR/src/engine"
mkdir -p "$DEPLOY_DIR/src/engine"
cp "$ROOT_DIR/shared-core/build/dist/js/productionLibrary/"*.mjs "$DEPLOY_DIR/src/engine/"

echo "==> 3. Syncing Compose WasmJS static bundle into deploy/cloudflare-web/public..."
rm -rf "$DEPLOY_DIR/public"
mkdir -p "$DEPLOY_DIR/public"
cp -R "$ROOT_DIR/composeApp/build/dist/wasmJs/productionExecutable/"* "$DEPLOY_DIR/public/"

echo "==> Sync complete! Ready to run 'cf deploy' inside $DEPLOY_DIR."
