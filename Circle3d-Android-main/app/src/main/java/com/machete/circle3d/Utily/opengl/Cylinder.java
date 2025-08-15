package com.machete.circle3d.Utily.opengl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.opengl.GLUtils;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import javax.microedition.khronos.opengles.GL11;
import org.opencv.videoio.Videoio;

public class Cylinder {

    /* renamed from: b */
    private final int f131b;
    private final int cols;

    /* renamed from: g */
    private final int f132g;
    private final double mAngle = 0.15707963267948966d;
    private final int mCount;
    private final GLVBO mIdxVBO;
    private final GLVBO mIdxVBODown;
    private final GLVBO mIdxVBOUp;
    private ShortBuffer mIndexBuffer;
    private ShortBuffer mIndexBufferDown;
    private ShortBuffer mIndexBufferUp;
    private final GLVBO mTexVBO;
    private final GLVBO mTexVBODown;
    private final GLVBO mTexVBOUp;
    private FloatBuffer mUVBuffer;
    private FloatBuffer mUVBufferDown;
    private FloatBuffer mUVBufferUp;
    private FloatBuffer mVertexBuffer;
    private FloatBuffer mVertexBufferDown;
    private FloatBuffer mVertexBufferUp;
    private final GLVBO mVertexVBO;
    private final GLVBO mVertexVBODown;
    private final GLVBO mVertexVBOUp;
    public final int numT = 40;

    /* renamed from: r */
    private final int f133r;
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

    public Cylinder(float f, int i, int i2, int i3, int i4, int i5) {
        this.f133r = i3;
        this.f132g = i4;
        this.f131b = i5;
        this.radius = f;
        this.rows = i;
        this.cols = i2;
        this.mCount = (i + 1) * (i2 + 1);
        initBuffer();
        build();
        this.mVertexBuffer.position(0);
        this.mIndexBuffer.position(0);
        this.mUVBuffer.position(0);
        this.mVertexBufferUp.position(0);
        this.mIndexBufferUp.position(0);
        this.mUVBufferUp.position(0);
        this.mVertexBufferDown.position(0);
        this.mIndexBufferDown.position(0);
        this.mUVBufferDown.position(0);
        this.mVertexVBO = new GLVBO(1, this.mVertexBuffer);
        this.mIdxVBO = new GLVBO(3, this.mIndexBuffer);
        this.mTexVBO = new GLVBO(2, this.mUVBuffer);
        this.mVertexVBOUp = new GLVBO(1, this.mVertexBufferUp);
        this.mIdxVBOUp = new GLVBO(3, this.mIndexBufferUp);
        this.mTexVBOUp = new GLVBO(2, this.mUVBufferUp);
        this.mVertexVBODown = new GLVBO(1, this.mVertexBufferDown);
        this.mIdxVBODown = new GLVBO(3, this.mIndexBufferDown);
        this.mTexVBODown = new GLVBO(2, this.mUVBufferDown);
    }

    private void initBuffer() {
        this.mVertexBuffer = BufferFactory.createFloatBuffer(this.mCount * 3 * 6 * 2);
        this.mIndexBuffer = BufferFactory.createShortBuffer(this.rows * this.cols * 12);
        this.mUVBuffer = BufferFactory.createFloatBuffer(this.mCount * 3 * 6 * 2 * 2);
        this.mVertexBufferUp = BufferFactory.createFloatBuffer(this.mCount * 3 * 3);
        this.mIndexBufferUp = BufferFactory.createShortBuffer(this.rows * this.cols * 3 * 3);
        this.mUVBufferUp = BufferFactory.createFloatBuffer(this.mCount * 3 * 3 * 2);
        this.mVertexBufferDown = BufferFactory.createFloatBuffer(this.mCount * 3 * 3);
        this.mIndexBufferDown = BufferFactory.createShortBuffer(this.rows * this.cols * 3);
        this.mUVBufferDown = BufferFactory.createFloatBuffer(this.mCount * 3 * 6 * 2 * 2);
    }

    private void build() {
        double d = this.mAngle;
        float f = this.radius;
        char c = 0;
        int i = 0;
        float f2 = 0.0f;
        while (i < 40) {
            float cos = ((float) Math.cos(d)) * this.radius;
            float f3 = this.radius;
            float sin = ((float) Math.sin(d)) * f3;
            float[] fArr = new float[9];
            fArr[c] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = f;
            fArr[4] = f2;
            fArr[5] = 0.0f;
            fArr[6] = cos;
            fArr[7] = sin;
            fArr[8] = 0.0f;
            fArr[2] = f3 * 2.0f;
            fArr[5] = f3 * 2.0f;
            fArr[7] = f3 * 2.0f;
            float f4 = fArr[2];
            float f5 = fArr[2];
            this.mVertexBufferDown.put(f);
            this.mVertexBufferDown.put(f2);
            this.mVertexBufferDown.put(fArr[2]);
            FloatBuffer floatBuffer = this.mUVBufferDown;
            float f6 = this.radius;
            floatBuffer.put((f + f6) / (f6 * 2.0f));
            FloatBuffer floatBuffer2 = this.mUVBufferDown;
            float f7 = this.radius;
            floatBuffer2.put((f2 + f7) / (f7 * 2.0f));
            this.mVertexBufferDown.put(cos);
            this.mVertexBufferDown.put(sin);
            this.mVertexBufferDown.put(fArr[2]);
            FloatBuffer floatBuffer3 = this.mUVBufferDown;
            float f8 = this.radius;
            floatBuffer3.put((cos + f8) / (f8 * 2.0f));
            FloatBuffer floatBuffer4 = this.mUVBufferDown;
            float f9 = this.radius;
            floatBuffer4.put((sin + f9) / (f9 * 2.0f));
            this.mVertexBufferDown.put(0.0f);
            this.mVertexBufferDown.put(0.0f);
            this.mVertexBufferDown.put(fArr[2]);
            this.mUVBufferDown.put(0.5f);
            this.mUVBufferDown.put(0.5f);
            this.mVertexBufferUp.put(f);
            this.mVertexBufferUp.put(f2);
            this.mVertexBufferUp.put(0.0f);
            FloatBuffer floatBuffer5 = this.mUVBufferUp;
            float f10 = this.radius;
            floatBuffer5.put((f + f10) / (f10 * 2.0f));
            FloatBuffer floatBuffer6 = this.mUVBufferUp;
            float f11 = this.radius;
            floatBuffer6.put((f2 + f11) / (f11 * 2.0f));
            this.mVertexBufferUp.put(cos);
            this.mVertexBufferUp.put(sin);
            this.mVertexBufferUp.put(0.0f);
            FloatBuffer floatBuffer7 = this.mUVBufferUp;
            float f12 = this.radius;
            floatBuffer7.put((cos + f12) / (f12 * 2.0f));
            FloatBuffer floatBuffer8 = this.mUVBufferUp;
            float f13 = this.radius;
            floatBuffer8.put((sin + f13) / (f13 * 2.0f));
            this.mVertexBufferUp.put(0.0f);
            this.mVertexBufferUp.put(0.0f);
            this.mVertexBufferUp.put(0.0f);
            this.mUVBufferUp.put(0.5f);
            this.mUVBufferUp.put(0.5f);
            float f14 = ((float) (i + 0)) / 40.0f;
            i++;
            float f15 = ((float) (i + 0)) / 40.0f;
            if (f14 < 0.0f) {
                f14 += 1.0f;
            }
            if (f15 < 0.0f) {
                f15 += 1.0f;
            }
            this.mVertexBuffer.put(f);
            this.mVertexBuffer.put(f2);
            this.mVertexBuffer.put(fArr[2]);
            this.mUVBuffer.put(f14);
            this.mUVBuffer.put(1.0f);
            this.mVertexBuffer.put(cos);
            this.mVertexBuffer.put(sin);
            this.mVertexBuffer.put(0.0f);
            this.mUVBuffer.put(f15);
            this.mUVBuffer.put(0.0f);
            this.mVertexBuffer.put(f);
            this.mVertexBuffer.put(f2);
            this.mVertexBuffer.put(0.0f);
            this.mUVBuffer.put(f14);
            this.mUVBuffer.put(0.0f);
            this.mVertexBuffer.put(f);
            this.mVertexBuffer.put(f2);
            this.mVertexBuffer.put(fArr[2]);
            this.mUVBuffer.put(f14);
            this.mUVBuffer.put(1.0f);
            this.mVertexBuffer.put(cos);
            this.mVertexBuffer.put(sin);
            this.mVertexBuffer.put(fArr[2]);
            this.mUVBuffer.put(f15);
            this.mUVBuffer.put(1.0f);
            this.mVertexBuffer.put(cos);
            this.mVertexBuffer.put(sin);
            this.mVertexBuffer.put(0.0f);
            this.mUVBuffer.put(f15);
            this.mUVBuffer.put(0.0f);
            d += this.mAngle;
            f = cos;
            f2 = sin;
            c = 0;
        }
        for (int i2 = 0; i2 < 40; i2++) {
            int i3 = i2 * 6;
            this.mIndexBuffer.put((short) i3);
            this.mIndexBuffer.put((short) (i3 + 1));
            this.mIndexBuffer.put((short) (i3 + 2));
            this.mIndexBuffer.put((short) (i3 + 3));
            this.mIndexBuffer.put((short) (i3 + 4));
            this.mIndexBuffer.put((short) (i3 + 5));
        }
        for (int i4 = 0; i4 < 40; i4++) {
            int i5 = i4 * 3;
            int i6 = i5 + 1;
            int i7 = i5 + 2;
            short s = (short) i5;
            this.mIndexBufferDown.put(s);
            short s2 = (short) i6;
            this.mIndexBufferDown.put(s2);
            short s3 = (short) i7;
            this.mIndexBufferDown.put(s3);
            this.mIndexBufferUp.put(s);
            this.mIndexBufferUp.put(s2);
            this.mIndexBufferUp.put(s3);
        }
    }

    public void release() {
        this.mVertexVBO.release();
        this.mIdxVBO.release();
        this.mTexVBO.release();
        this.mVertexVBODown.release();
        this.mIdxVBODown.release();
        this.mTexVBODown.release();
        this.mVertexVBOUp.release();
        this.mIdxVBOUp.release();
        this.mTexVBOUp.release();
    }

    public void draw(GL11 gl11, GLTexture gLTexture, GLTexture gLTexture2, float f, float f2, Bitmap bitmap) {
        int i;
        int i2;
        int i3;
        GL11 gl112 = gl11;
        GLTexture gLTexture3 = gLTexture;
        Bitmap zoomImg = zoomImg(bitmap, (int) (((double) ((float) bitmap.getWidth())) * 1.04719d), bitmap.getWidth());
        Bitmap bitmap2 = zoomImg;
        for (int i4 = 0; i4 < 2; i4++) {
            bitmap2 = add2Bitmap(bitmap2, zoomImg);
        }
        int height = bitmap2.getHeight();
        int width = bitmap2.getWidth();
        int i5 = (int) (((double) (((float) width) / 10.0f)) * 7.5d);
        Bitmap add2Bitmap = add2Bitmap(Bitmap.createBitmap(bitmap2, i5, 0, width - i5, height), Bitmap.createBitmap(bitmap2, 0, 0, i5, height));
        float f3 = ((float) this.f133r) / 255.0f;
        float f4 = ((float) this.f132g) / 255.0f;
        float f5 = ((float) this.f131b) / 255.0f;
        gl112.glShadeModel(7425);
        gl112.glDisable(2929);
        gl112.glClearDepthf(1.0f);
        gl112.glDepthFunc(Videoio.CAP_PROP_XI_LENS_FOCUS_DISTANCE);
        gl112.glHint(3152, 4354);
        gl112.glEnable(3042);
        gl112.glBlendFunc(770, 771);
        gl112.glEnable(3553);
        gl112.glColor4f(f3, f4, f5, 0.3f);
        gl112.glDisable(2884);
        if (gLTexture3 != null) {
            gl112.glEnableClientState(32888);
            gl112.glEnable(3553);
            gLTexture3.bind(gl112);
            GLUtils.texImage2D(3553, 0, add2Bitmap, 0);
            this.mTexVBO.bind(gl112);
            gl112.glTexCoordPointer(2, 5126, 0, 0);
            gl112.glTexEnvf(8960, 8704, 8448.0f);
        }
        this.mVertexVBO.bind(gl112);
        gl112.glVertexPointer(3, 5126, 0, 0);
        this.mIdxVBO.bind(gl112);
        gl112.glNormalPointer(5126, 0, this.mVertexBuffer);
        gl112.glRotatef(this.roatY, 0.0f, 0.0f, 1.0f);
        gl112.glDrawElements(4, this.mIndexBuffer.capacity(), 5123, 0);
        this.mIdxVBO.unBind();
        this.mVertexVBO.unBind();
        this.mTexVBO.unBind();
        if (gLTexture3 != null) {
            gLTexture.unBind();
            gl112.glActiveTexture(33984);
            gl112.glClientActiveTexture(33984);
            gl112.glMatrixMode(5890);
            gl11.glLoadIdentity();
            gl112.glMatrixMode(5888);
            gl112.glDisable(3553);
        }
        if (gLTexture3 != null) {
            gl112.glEnableClientState(32888);
            gl112.glEnable(3553);
            gLTexture3.bind(gl112);
            GLUtils.texImage2D(3553, 0, zoomImg, 0);
            this.mTexVBODown.bind(gl112);
            gl112.glTexCoordPointer(2, 5126, 0, 0);
            gl112.glTexEnvf(8960, 8704, 8448.0f);
        }
        this.mVertexVBODown.bind(gl112);
        gl112.glVertexPointer(3, 5126, 0, 0);
        this.mIdxVBODown.bind(gl112);
        gl112.glNormalPointer(5126, 0, this.mVertexBufferDown);
        gl112.glDrawElements(4, this.mIndexBufferDown.capacity(), 5123, 0);
        this.mIdxVBODown.unBind();
        this.mVertexVBODown.unBind();
        this.mTexVBODown.unBind();
        if (gLTexture3 != null) {
            gLTexture.unBind();
            gl112.glActiveTexture(33984);
            gl112.glClientActiveTexture(33984);
            gl112.glMatrixMode(5890);
            gl11.glLoadIdentity();
            gl112.glMatrixMode(5888);
            i = 3553;
            gl112.glDisable(3553);
        } else {
            i = 3553;
        }
        if (gLTexture3 != null) {
            gl112.glEnableClientState(32888);
            gl112.glEnable(i);
            gLTexture3.bind(gl112);
            GLUtils.texImage2D(i, 0, zoomImg, 0);
            this.mTexVBOUp.bind(gl112);
            gl112.glTexCoordPointer(2, 5126, 0, 0);
            gl112.glTexEnvf(8960, 8704, 8448.0f);
        }
        this.mVertexVBOUp.bind(gl112);
        gl112.glVertexPointer(3, 5126, 0, 0);
        this.mIdxVBOUp.bind(gl112);
        gl112.glNormalPointer(5126, 0, this.mVertexBufferUp);
        gl112.glDrawElements(4, this.mIndexBufferUp.capacity(), 5123, 0);
        this.mIdxVBOUp.unBind();
        this.mVertexVBOUp.unBind();
        this.mTexVBOUp.unBind();
        if (gLTexture3 != null) {
            gLTexture.unBind();
            gl112.glActiveTexture(33984);
            gl112.glClientActiveTexture(33984);
            gl112.glMatrixMode(5890);
            gl11.glLoadIdentity();
            gl112.glMatrixMode(5888);
            gl112.glDisable(3553);
        }
        gl112.glColor4f(f3, f4, f5, 1.0f);
        gl112.glEnable(2884);
        gl112.glCullFace(1028);
        gl112.glShadeModel(7425);
        gl112.glEnable(2929);
        gl112.glClearDepthf(1.0f);
        gl112.glDepthFunc(Videoio.CAP_PROP_XI_LENS_FOCUS_DISTANCE);
        gl112.glHint(3152, 4354);
        gl112.glEnable(3042);
        gl112.glBlendFunc(770, 771);
        gl112.glEnable(3553);
        if (gLTexture3 != null) {
            gl112.glEnableClientState(32888);
            gl112.glEnable(3553);
            gLTexture3.bind(gl112);
            GLUtils.texImage2D(3553, 0, add2Bitmap, 0);
            this.mTexVBO.bind(gl112);
            gl112.glTexCoordPointer(2, 5126, 0, 0);
            gl112.glTexEnvf(8960, 8704, 8448.0f);
        }
        this.mVertexVBO.bind(gl112);
        gl112.glVertexPointer(3, 5126, 0, 0);
        this.mIdxVBO.bind(gl112);
        gl112.glNormalPointer(5126, 0, this.mVertexBuffer);
        gl112.glDrawElements(4, this.mIndexBuffer.capacity(), 5123, 0);
        this.mIdxVBO.unBind();
        this.mVertexVBO.unBind();
        this.mTexVBO.unBind();
        if (gLTexture3 != null) {
            gLTexture.unBind();
            gl112.glActiveTexture(33984);
            gl112.glClientActiveTexture(33984);
            gl112.glMatrixMode(5890);
            gl11.glLoadIdentity();
            gl112.glMatrixMode(5888);
            i2 = 3553;
            gl112.glDisable(3553);
        } else {
            i2 = 3553;
        }
        if (gLTexture3 != null) {
            gl112.glEnableClientState(32888);
            gl112.glEnable(i2);
            gLTexture3.bind(gl112);
            GLUtils.texImage2D(i2, 0, zoomImg, 0);
            this.mTexVBODown.bind(gl112);
            gl112.glTexCoordPointer(2, 5126, 0, 0);
            gl112.glTexEnvf(8960, 8704, 8448.0f);
        }
        this.mVertexVBODown.bind(gl112);
        gl112.glVertexPointer(3, 5126, 0, 0);
        this.mIdxVBODown.bind(gl112);
        gl112.glNormalPointer(5126, 0, this.mVertexBufferDown);
        gl112.glDrawElements(4, this.mIndexBufferDown.capacity(), 5123, 0);
        this.mIdxVBODown.unBind();
        this.mVertexVBODown.unBind();
        this.mTexVBODown.unBind();
        if (gLTexture3 != null) {
            gLTexture.unBind();
            gl112.glActiveTexture(33984);
            gl112.glClientActiveTexture(33984);
            gl112.glMatrixMode(5890);
            gl11.glLoadIdentity();
            gl112.glMatrixMode(5888);
            i3 = 3553;
            gl112.glDisable(3553);
        } else {
            i3 = 3553;
        }
        if (gLTexture3 != null) {
            gl112.glEnableClientState(32888);
            gl112.glEnable(i3);
            gLTexture3.bind(gl112);
            GLUtils.texImage2D(i3, 0, zoomImg, 0);
            this.mTexVBOUp.bind(gl112);
            gl112.glTexCoordPointer(2, 5126, 0, 0);
            gl112.glTexEnvf(8960, 8704, 8448.0f);
        }
        this.mVertexVBOUp.bind(gl112);
        gl112.glVertexPointer(3, 5126, 0, 0);
        this.mIdxVBOUp.bind(gl112);
        gl112.glNormalPointer(5126, 0, this.mVertexBufferUp);
        gl112.glDrawElements(4, this.mIndexBufferUp.capacity(), 5123, 0);
        this.mIdxVBOUp.unBind();
        this.mVertexVBOUp.unBind();
        this.mTexVBOUp.unBind();
        if (gLTexture3 != null) {
            gLTexture.unBind();
            gl112.glActiveTexture(33984);
            gl112.glClientActiveTexture(33984);
            gl112.glMatrixMode(5890);
            gl11.glLoadIdentity();
            gl112.glMatrixMode(5888);
            gl112.glDisable(3553);
        }
    }

    private Bitmap add2Bitmap(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth() + bitmap2.getWidth(), Math.max(bitmap.getHeight(), bitmap2.getHeight()), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap2, (float) bitmap.getWidth(), 0.0f, (Paint) null);
        return createBitmap;
    }

    public Bitmap zoomImg(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(((float) i) / ((float) width), ((float) i2) / ((float) height));
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }
}
