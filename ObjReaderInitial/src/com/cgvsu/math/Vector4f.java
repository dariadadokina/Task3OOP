package com.cgvsu.math;

public class Vector4f {
    private float x, y, z, w;

    public Vector4f(float x, float y, float z, float w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }
    public Vector4f(Vector3f v) {
        this.x = v.getX();
        this.y = v.getY();
        this.z = v.getZ();
        this.w = 1.0f;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getZ() { return z; }
    public float getW() { return w; }

    public float get(int index) {
        return switch (index) {
            case 0 -> x;
            case 1 -> y;
            case 2 -> z;
            case 3 -> w;
            default -> throw new IllegalArgumentException("Index must be between 0 and 3");
        };
    }

    // Преобразование обратно в 3D вектор (деление на w)
    public Vector3f toVector3f() {
        if (w == 0) {
            return new Vector3f(x, y, z);
        }
        return new Vector3f(x / w, y / w, z / w);
    }

}