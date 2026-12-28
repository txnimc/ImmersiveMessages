package toni.immersivemessages.legacy;

/** The part of JOML's class of this name that the mod uses: the game has JOML only since 1.19.3. */
public final class Vector2f {
    public float x, y;

    public Vector2f(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Vector2f add(Vector2f other) {
        x += other.x;
        y += other.y;
        return this;
    }
}
