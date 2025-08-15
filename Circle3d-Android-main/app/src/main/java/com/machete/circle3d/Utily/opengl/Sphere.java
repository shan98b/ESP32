package com.machete.circle3d.Utily.opengl;

import android.graphics.Bitmap;
import android.opengl.GLUtils;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;

public class Sphere {

    /* renamed from: b */
    private final int f137b;
    private final int cols;

    /* renamed from: g */
    private final int f138g;
    private final int mCount;
    private final GLVBO mIdxVBO;
    private ShortBuffer mIndexBuffer;
    private final GLVBO mTexVBO;
    private FloatBuffer mUVBuffer;
    private FloatBuffer mVertexBuffer;
    private final GLVBO mVertexVBO;

    /* renamed from: r */
    private final int f139r;
    private final float radius;
    private float roatX = 0.0f;
    private float roatY = 0.0f;
    private final int rows;

    public float getRoatX() {
        return this.roatX;
    }

    public void setRoatX(float f) {
        this.roatX = f;
    }

    public float getRoatY() {
        return this.roatY;
    }

    public void setRoatY(float f) {
        this.roatY = f;
    }

    public Sphere(float f, int i, int i2, int i3, int i4, int i5) {
        this.f139r = i3;
        this.f138g = i4;
        this.f137b = i5;
        this.radius = f;
        this.rows = i;
        this.cols = i2;
        this.mCount = (i + 1) * (i2 + 1);
        initBuffer();
        build();
        this.mVertexBuffer.position(0);
        this.mIndexBuffer.position(0);
        this.mUVBuffer.position(0);
        this.mVertexVBO = new GLVBO(1, this.mVertexBuffer);
        this.mIdxVBO = new GLVBO(3, this.mIndexBuffer);
        this.mTexVBO = new GLVBO(2, this.mUVBuffer);
    }

    private void initBuffer() {
        this.mVertexBuffer = BufferFactory.createFloatBuffer(this.mCount * 3);
        this.mIndexBuffer = BufferFactory.createShortBuffer(this.rows * this.cols * 6);
        this.mUVBuffer = BufferFactory.createFloatBuffer(this.mCount * 2);
    }

    private void build() {
        Number3d number3d = new Number3d();
        Number3d number3d2 = new Number3d();
        int i = 0;
        while (true) {
            int i2 = this.rows;
            if (i > i2) {
                break;
            }
            float f = ((float) i) / ((float) i2);
            number3d.setAll(0.0f, 1.0f, 0.0f);
            number3d.rotateZ(3.1415927f * f);
            int i3 = 0;
            while (true) {
                int i4 = this.cols;
                if (i3 > i4) {
                    break;
                }
                float f2 = ((float) i3) / ((float) i4);
                number3d2.setAllFrom(number3d);
                number3d2.rotateY(6.2831855f * f2);
                number3d2.multiply(Float.valueOf(this.radius));
                this.mVertexBuffer.put(number3d2.f134x);
                this.mVertexBuffer.put(number3d2.f135y);
                this.mVertexBuffer.put(number3d2.f136z);
                this.mUVBuffer.put(f2);
                this.mUVBuffer.put(f);
                i3++;
            }
            i++;
        }
        int i5 = this.cols + 1;
        for (int i6 = 0; i6 < this.rows; i6++) {
            int i7 = i6 * i5;
            for (int i8 = 0; i8 < this.cols; i8++) {
                int i9 = i7 + i8;
                int i10 = i9 + 1;
                int i11 = i9 + i5;
                short s = (short) i9;
                this.mIndexBuffer.put(s);
                short s2 = (short) (i10 + i5);
                this.mIndexBuffer.put(s2);
                this.mIndexBuffer.put((short) i10);
                this.mIndexBuffer.put(s);
                this.mIndexBuffer.put((short) i11);
                this.mIndexBuffer.put(s2);
            }
        }
    }

    public void release() {
        this.mVertexVBO.release();
        this.mIdxVBO.release();
        this.mTexVBO.release();
    }

    public void draw(GL11 gl11, GLTexture gLTexture, GLTexture gLTexture2, float f, float f2, Bitmap bitmap) {
        int i;
        GL11 gl112 = gl11;
        GLTexture gLTexture3 = gLTexture;
        GLTexture gLTexture4 = gLTexture2;
        float f3 = f;
        float f4 = f2;
        if (gLTexture3 != null) {
            gl112.glActiveTexture(33984);
            gl112.glClientActiveTexture(33984);
            gl112.glEnableClientState(32888);
            gl112.glEnable(3553);
            gLTexture3.bind(gl112);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            this.mTexVBO.bind(gl112);
            gl112.glTexCoordPointer(2, 5126, 0, 0);
            gl112.glTexEnvf(8960, 8704, 8448.0f);
        }
        if (gLTexture4 != null) {
            gl112.glActiveTexture(33985);
            gl112.glClientActiveTexture(33985);
            gl112.glEnable(3553);
            gl112.glEnableClientState(32888);
            gLTexture4.bind(gl112);
            this.mTexVBO.bind(gl112);
            gl112.glTexCoordPointer(2, 5126, 0, 0);
            gl112.glTexEnvf(8960, 8704, 8449.0f);
            if (!(f3 == 0.0f && f4 == 0.0f)) {
                gl112.glMatrixMode(5890);
                gl11.glLoadIdentity();
                gl112.glTranslatef(f3, f4, 0.0f);
                gl112.glMatrixMode(5888);
            }
        }
        float f5 = ((float) this.f139r) / 255.0f;
        float f6 = ((float) this.f138g) / 255.0f;
        float f7 = ((float) this.f137b) / 255.0f;
        gl112.glColor4f(f5, f6, f7, 0.3f);
        gl112.glDisable(2884);
        gl112.glFogx(2917, 2048);
        gl112.glFogfv(2918, new float[]{0.5f, 0.5f, 0.5f, 1.0f}, 0);
        gl112.glFogf(2914, 0.35f);
        gl112.glHint(3156, 4352);
        gl112.glFogf(2915, 0.0f);
        gl112.glFogf(2916, 0.1f);
        this.mVertexVBO.bind(gl112);
        gl112.glVertexPointer(3, 5126, 0, 0);
        this.mIdxVBO.bind(gl112);
        gl112.glNormalPointer(5126, 0, this.mVertexBuffer);
        gl112.glRotatef(this.roatX, 1.0f, 0.0f, 0.0f);
        gl112.glRotatef(this.roatY, 0.0f, 1.0f, 0.0f);
        gl112.glDrawElements(4, this.mIndexBuffer.capacity(), 5123, 0);
        gl112.glColor4f(f5, f6, f7, 1.0f);
        gl112.glEnable(2884);
        gl112.glDrawElements(4, this.mIndexBuffer.capacity(), 5123, 0);
        this.mIdxVBO.unBind();
        this.mVertexVBO.unBind();
        this.mTexVBO.unBind();
        if (gLTexture4 != null) {
            gLTexture2.unBind();
            gl112.glActiveTexture(33985);
            gl112.glMatrixMode(5890);
            gl11.glLoadIdentity();
            gl112.glMatrixMode(5888);
            gl112.glClientActiveTexture(33985);
            gl112.glDisableClientState(32888);
            i = 3553;
            gl112.glDisable(3553);
        } else {
            i = 3553;
        }
        if (gLTexture3 != null) {
            gLTexture.unBind();
            gl112.glActiveTexture(33984);
            gl112.glClientActiveTexture(33984);
            gl112.glMatrixMode(5890);
            gl11.glLoadIdentity();
            gl112.glMatrixMode(5888);
            gl112.glDisable(i);
        }
    }

    private void initMaterialWhite(GL10 gl10) {
        gl10.glMaterialfv(1032, 4608, new float[]{1.0f, 1.0f, 1.0f, 1.0f}, 0);
        gl10.glMaterialfv(1032, 4609, new float[]{0.8f, 0.8f, 0.8f, 1.0f}, 0);
        gl10.glMaterialfv(1032, 4610, new float[]{1.0f, 1.0f, 1.0f, 1.0f}, 0);
        gl10.glMaterialfv(1032, 5633, new float[]{1.5f}, 0);
        gl10.glMaterialfv(1032, 5632, new float[]{1.0f, 1.0f, 1.0f, 1.0f}, 0);
        gl10.glLightfv(16384, 4608, new float[]{0.5f, 0.5f, 0.5f, 1.0f}, 0);
        gl10.glLightfv(16384, 4609, new float[]{1.0f, 1.0f, 1.0f, 1.0f}, 0);
        gl10.glLightfv(16384, 4611, new float[]{1.0f, 1.0f, 1.0f, 1.0f}, 0);
        gl10.glEnable(2896);
        gl10.glEnable(16384);
    }
}
