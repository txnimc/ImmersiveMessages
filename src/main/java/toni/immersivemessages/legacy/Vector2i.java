package toni.immersivemessages.legacy;

/** The part of JOML's class of this name that the mod uses: the game has JOML only since 1.19.3. */
public final class Vector2i {
    public int x, y;

    public Vector2i() {
    }

    public Vector2i(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Vector2i add(Vector2i other) {
        x += other.x;
        y += other.y;
        return this;
    }

    public Vector2i mul(int factor) {
        return mul(factor, this);
    }

    public Vector2i mul(int factor, Vector2i dest) {
        dest.x = x * factor;
        dest.y = y * factor;
        return dest;
    }
}
