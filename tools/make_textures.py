"""Generates the mob skins and spawn-egg icons for the Bikini Bottom mod.

The skins are ordinary 64x64 player-format skins, so the mobs can ride on the vanilla
biped model instead of needing model geometry of their own. Run from the project root:

    python3 tools/make_textures.py

Rewrites everything under src/main/resources/assets/spongebob/textures/.
"""

import os
import zipfile

from PIL import Image, ImageDraw

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ENTITY_DIR = os.path.join(ROOT, "src/main/resources/assets/spongebob/textures/entity")
ITEM_DIR = os.path.join(ROOT, "src/main/resources/assets/spongebob/textures/item")
CLIENT_JAR = os.path.expanduser(
    "~/Documents/curseforge/minecraft/Install/versions/1.21.8/1.21.8.jar"
)

# --- player skin layout ------------------------------------------------------
# Each part is (x, y, width, height) of the *front* face, plus the width of the
# side faces, laid out the way vanilla unwraps a 64x64 skin.


def box(draw, x, y, w, h, d, colour):
    """Fills all six faces of one cuboid in the skin unwrap with a flat colour."""
    # top and bottom strips
    draw.rectangle([x, y - d, x + w - 1, y - 1], fill=colour)
    draw.rectangle([x + w, y - d, x + 2 * w - 1, y - 1], fill=colour)
    # right, front, left, back
    draw.rectangle([x - d, y, x - 1, y + h - 1], fill=colour)
    draw.rectangle([x, y, x + w - 1, y + h - 1], fill=colour)
    draw.rectangle([x + w, y, x + w + d - 1, y + h - 1], fill=colour)
    draw.rectangle([x + w + d, y, x + 2 * w + d - 1, y + h - 1], fill=colour)


def skin(skin_colour, shirt, trousers, shoes):
    """Builds a base skin: head + arms in skin colour, torso in shirt, legs in trousers."""
    img = Image.new("RGBA", (64, 64), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)

    box(d, 8, 8, 8, 8, 8, skin_colour)      # head
    box(d, 20, 20, 8, 12, 4, shirt)          # body
    box(d, 44, 20, 4, 12, 4, shirt)          # right arm
    box(d, 36, 52, 4, 12, 4, shirt)          # left arm
    box(d, 4, 20, 4, 12, 4, trousers)        # right leg
    box(d, 20, 52, 4, 12, 4, trousers)       # left leg

    # bare forearms and hands
    d.rectangle([40, 26, 55, 31], fill=skin_colour)
    d.rectangle([32, 58, 47, 63], fill=skin_colour)
    # shoes
    d.rectangle([0, 29, 15, 31], fill=shoes)
    d.rectangle([16, 61, 31, 63], fill=shoes)
    return img


def face(d, eye_white, pupil, mouth, brow=None):
    """Draws eyes and a mouth on the front of the head, at (8,8)-(15,15)."""
    d.rectangle([9, 10, 10, 11], fill=eye_white)
    d.rectangle([13, 10, 14, 11], fill=eye_white)
    d.point((10, 11), fill=pupil)
    d.point((13, 11), fill=pupil)
    if brow:
        d.rectangle([9, 9, 10, 9], fill=brow)
        d.rectangle([13, 9, 14, 9], fill=brow)
    d.rectangle([10, 13, 13, 13], fill=mouth)


def spongebob():
    img = skin((249, 226, 63, 255), (255, 255, 255, 255), (150, 106, 47, 255), (60, 45, 30, 255))
    d = ImageDraw.Draw(img)
    face(d, (255, 255, 255, 255), (40, 60, 200, 255), (120, 60, 40, 255))
    # sponge holes, scattered over head sides and back
    for hx, hy in [(2, 10), (5, 13), (17, 9), (20, 14), (26, 11), (29, 13), (10, 3), (13, 5)]:
        d.point((hx, hy), fill=(214, 186, 40, 255))
    # freckles
    d.point((9, 12), fill=(214, 152, 60, 255))
    d.point((14, 12), fill=(214, 152, 60, 255))
    # red tie down the front of the shirt
    d.rectangle([23, 20, 24, 24], fill=(200, 30, 30, 255))
    d.rectangle([22, 24, 25, 26], fill=(200, 30, 30, 255))
    # white collar
    d.rectangle([20, 20, 22, 20], fill=(235, 235, 235, 255))
    d.rectangle([25, 20, 27, 20], fill=(235, 235, 235, 255))
    return img


def patrick():
    img = skin((240, 150, 170, 255), (240, 150, 170, 255), (110, 190, 90, 255), (240, 150, 170, 255))
    d = ImageDraw.Draw(img)
    face(d, (255, 255, 255, 255), (40, 40, 40, 255), (150, 70, 90, 255), brow=(190, 110, 130, 255))
    # flowered shorts
    for fx in (21, 25):
        d.point((fx, 27), fill=(150, 90, 190, 255))
        d.point((fx + 1, 28), fill=(150, 90, 190, 255))
    for fx in (5, 21):
        d.point((fx, 22), fill=(150, 90, 190, 255))
    # belly
    d.rectangle([22, 24, 25, 27], fill=(250, 175, 190, 255))
    return img


def squidward():
    img = skin((120, 190, 185, 255), (150, 110, 85, 255), (120, 190, 185, 255), (120, 190, 185, 255))
    d = ImageDraw.Draw(img)
    face(d, (235, 235, 235, 255), (40, 40, 40, 255), (70, 130, 125, 255))
    # heavy lids and the nose
    d.rectangle([9, 9, 10, 9], fill=(95, 160, 155, 255))
    d.rectangle([13, 9, 14, 9], fill=(95, 160, 155, 255))
    d.rectangle([11, 11, 12, 14], fill=(95, 160, 155, 255))
    d.rectangle([11, 15, 12, 15], fill=(80, 145, 140, 255))
    return img


def spawn_egg(base, spots):
    """Recolours the vanilla pig spawn egg so the icon keeps the familiar egg silhouette."""
    with zipfile.ZipFile(CLIENT_JAR) as jar:
        with jar.open("assets/minecraft/textures/item/pig_spawn_egg.png") as fh:
            src = Image.open(fh).convert("RGBA")

    # The vanilla icon is two flat colours; whichever is darker is the spots.
    colours = sorted({px for px in src.getdata() if px[3] > 0}, key=sum)
    if len(colours) < 2:
        raise SystemExit("unexpected spawn egg texture")
    spot_colour, base_colour = colours[0], colours[-1]

    out = Image.new("RGBA", src.size, (0, 0, 0, 0))
    for i, px in enumerate(src.getdata()):
        if px[3] == 0:
            continue
        near_spot = sum(abs(a - b) for a, b in zip(px[:3], spot_colour[:3]))
        near_base = sum(abs(a - b) for a, b in zip(px[:3], base_colour[:3]))
        out.putpixel((i % src.width, i // src.width),
                     spots + (px[3],) if near_spot <= near_base else base + (px[3],))
    return out


def main():
    os.makedirs(ENTITY_DIR, exist_ok=True)
    os.makedirs(ITEM_DIR, exist_ok=True)

    for name, image in (("spongebob", spongebob()), ("patrick", patrick()),
                        ("squidward", squidward())):
        path = os.path.join(ENTITY_DIR, name + ".png")
        image.save(path)
        print("wrote", os.path.relpath(path, ROOT))

    eggs = {
        "spongebob": ((249, 226, 63), (200, 30, 30)),
        "patrick": ((240, 150, 170), (110, 190, 90)),
        "squidward": ((120, 190, 185), (150, 110, 85)),
    }
    for name, (base, spots) in eggs.items():
        path = os.path.join(ITEM_DIR, name + "_spawn_egg.png")
        spawn_egg(base, spots).save(path)
        print("wrote", os.path.relpath(path, ROOT))


if __name__ == "__main__":
    main()
