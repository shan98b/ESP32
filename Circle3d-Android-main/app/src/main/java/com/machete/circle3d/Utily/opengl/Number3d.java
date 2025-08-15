package com.machete.circle3d.Utily.opengl;

public class Number3d {
    private static final Number3d _temp = new Number3d();

    /* renamed from: x */
    public float f134x;

    /* renamed from: y */
    public float f135y;

    /* renamed from: z */
    public float f136z;

    public Number3d() {
        this.f134x = 0.0f;
        this.f135y = 0.0f;
        this.f136z = 0.0f;
    }

    public Number3d(float f, float f2, float f3) {
        this.f134x = f;
        this.f135y = f2;
        this.f136z = f3;
    }

    public void setAll(float f, float f2, float f3) {
        this.f134x = f;
        this.f135y = f2;
        this.f136z = f3;
    }

    public void setAllFrom(Number3d number3d) {
        this.f134x = number3d.f134x;
        this.f135y = number3d.f135y;
        this.f136z = number3d.f136z;
    }

    public void normalize() {
        float f = this.f134x;
        float f2 = this.f135y;
        float f3 = (f * f) + (f2 * f2);
        float f4 = this.f136z;
        float sqrt = (float) Math.sqrt((double) (f3 + (f4 * f4)));
        if (sqrt != 0.0f && sqrt != 1.0f) {
            float f5 = 1.0f / sqrt;
            this.f134x *= f5;
            this.f135y *= f5;
            this.f136z *= f5;
        }
    }

    public void add(Number3d number3d) {
        this.f134x += number3d.f134x;
        this.f135y += number3d.f135y;
        this.f136z += number3d.f136z;
    }

    public void sub(Number3d number3d) {
        this.f134x -= number3d.f134x;
        this.f135y -= number3d.f135y;
        this.f136z -= number3d.f136z;
    }

    public void multiply(Float f) {
        this.f134x *= f.floatValue();
        this.f135y *= f.floatValue();
        this.f136z *= f.floatValue();
    }

    public float length() {
        float f = this.f134x;
        float f2 = this.f135y;
        float f3 = (f * f) + (f2 * f2);
        float f4 = this.f136z;
        return (float) Math.sqrt((double) (f3 + (f4 * f4)));
    }

    public Number3d clone() {
        return new Number3d(this.f134x, this.f135y, this.f136z);
    }

    public void rotateX(float f) {
        double d = (double) f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        _temp.setAll(this.f134x, this.f135y, this.f136z);
        Number3d number3d = _temp;
        float f2 = number3d.f136z;
        this.f135y = (number3d.f135y * cos) - (f2 * sin);
        this.f136z = (number3d.f135y * sin) + (f2 * cos);
    }

    public void rotateY(float f) {
        double d = (double) f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        _temp.setAll(this.f134x, this.f135y, this.f136z);
        Number3d number3d = _temp;
        float f2 = number3d.f136z;
        this.f134x = (number3d.f134x * cos) + (f2 * sin);
        this.f136z = (number3d.f134x * (-sin)) + (f2 * cos);
    }

    public void rotateZ(float f) {
        double d = (double) f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        _temp.setAll(this.f134x, this.f135y, this.f136z);
        Number3d number3d = _temp;
        float f2 = number3d.f135y;
        this.f134x = (number3d.f134x * cos) - (f2 * sin);
        this.f135y = (number3d.f134x * sin) + (f2 * cos);
    }

    public String toString() {
        return this.f134x + "," + this.f135y + "," + this.f136z;
    }

    public static Number3d add(Number3d number3d, Number3d number3d2) {
        return new Number3d(number3d.f134x + number3d2.f134x, number3d.f135y + number3d2.f135y, number3d.f136z + number3d2.f136z);
    }

    public static Number3d subtract(Number3d number3d, Number3d number3d2) {
        return new Number3d(number3d.f134x - number3d2.f134x, number3d.f135y - number3d2.f135y, number3d.f136z - number3d2.f136z);
    }

    public static Number3d multiply(Number3d number3d, Number3d number3d2) {
        return new Number3d(number3d.f134x * number3d2.f134x, number3d.f135y * number3d2.f135y, number3d.f136z * number3d2.f136z);
    }

    public static Number3d cross(Number3d number3d, Number3d number3d2) {
        float f = number3d2.f135y;
        float f2 = number3d.f136z;
        float f3 = number3d2.f136z;
        float f4 = number3d.f135y;
        float f5 = number3d.f134x;
        float f6 = number3d2.f134x;
        return new Number3d((f * f2) - (f3 * f4), (f3 * f5) - (f2 * f6), (f6 * f4) - (f * f5));
    }

    public static float dot(Number3d number3d, Number3d number3d2) {
        return (number3d.f134x * number3d2.f134x) + (number3d.f135y * number3d2.f135y) + (number3d2.f136z * number3d.f136z);
    }
}
