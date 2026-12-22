# Style preview workflow

The style pack will be reviewed building-by-building rather than only through
the final JAR.

## Required per building

1. Build the Structurize schematic for every upgrade level.
2. Load it in a clean MineColonies test world.
3. Confirm that the builder can place every machine, cable, and decorative block.
4. Capture at least one clear exterior image and one useful machine-room image.
5. Save the images under `previews/buildings/<building-id>/`.
6. Run `pwsh ./tools/build-preview-gallery.ps1`.
7. Review `previews/index.html` before calling the style pack ready.

The gallery intentionally marks missing schematics and images. CI will publish
the gallery as an artifact on every push and pull request once the repository
is online.
