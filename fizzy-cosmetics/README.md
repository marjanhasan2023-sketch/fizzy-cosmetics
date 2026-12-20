# fizzy-cosmetics

Cosmetic files for the client, hosted with GitHub Pages.

- `manifest.json` lists every cosmetic (id, name, type, file)
- `capes/` holds 64x32 cape PNGs
- `src/CosmeticLoader.java` is the client-side loader (edit `BASE` first)

## Add a cosmetic
1. Put the PNG in `capes/`
2. Add an entry to `manifest.json`
3. `git add . && git commit -m "Add cosmetic" && git push`

## Host it
Settings -> Pages -> Deploy from a branch -> `main` -> `/ (root)`.
Files then live at `https://YOUR-USERNAME.github.io/fizzy-cosmetics/`.
