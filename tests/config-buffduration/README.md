# Buff duration menu regression

Headless Edge test with the real released HTML + config bridge + Flask config server. No installed game, database or model required. All writes go to throwaway fixtures.

Inputs:
- Actual [1.0.4.1 cloud patch](https://github.com/ronvotri/l2-tgds/releases/download/vi-1.0.4.1-build-3/L2-VietHoa-Patch-1.0-len-1.0.4.1.zip), SHA256 `6301480af4a924a08ca8d5b3e177c830c77083b7ab39c379520a3274b256d901`.
- Official patch archive for the currently pinned version from `build/sources.lock.json` (hash checked).
- Python with Flask 3.1.3; Node.js; Edge installed. `L2_TEST_PYTHON` may select a test Python interpreter.

```sh
npm ci --prefix tests/config-buffduration
python tests/config-buffduration/prepare.py --release path/to/released.zip --upstream path/to/official-current-patch.zip --out .ui-test
node tests/config-buffduration/run.cjs .ui-test
```

`before` must reproduce the missing menu while search still opens the page. `fixed` verifies the translated World menu, one duration entry, schema/defaults unchanged, navigation and search, real API save/reload of 180/90 minutes, every one of 92 native skill overrides, unrelated INI values/comments and custom overrides, 0 removing only its group, restoration to 120/120, a save sentinel, and hiding the page if Player.ini is absent. Output screenshots, DOM/schema snapshots and result.json remain outside Git. INI newline normalization is accepted; unrelated values/comments must remain identical.

This test does not publish a version or run the game. Keep this fix on a review branch until the owner approves release.
