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

public class Cube {

    /* renamed from: b */
    private final int f128b;
    private final int cols;

    /* renamed from: g */
    private final int f129g;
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
    private final int f130r;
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

    public Cube(float f, int i, int i2, int i3, int i4, int i5) {
        this.f130r = i3;
        this.f129g = i4;
        this.f128b = i5;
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
        float[] fArr = {-0.5f, -0.5f, 0.5f, 0.0f, 0.0f, 0.5f, 0.5f, 0.5f, 1.0f, 1.0f, 0.5f, -0.5f, 0.5f, 1.0f, 0.0f, 0.5f, 0.5f, 0.5f, 1.0f, 1.0f, -0.5f, -0.5f, 0.5f, 0.0f, 0.0f, -0.5f, 0.5f, 0.5f, 0.0f, 1.0f};
        float[] fArr2 = {-0.5f, -0.5f, -0.5f, 1.0f, 0.0f, 0.5f, -0.5f, -0.5f, 0.0f, 0.0f, 0.5f, 0.5f, -0.5f, 0.0f, 1.0f, 0.5f, 0.5f, -0.5f, 0.0f, 1.0f, -0.5f, 0.5f, -0.5f, 1.0f, 1.0f, -0.5f, -0.5f, -0.5f, 1.0f, 0.0f, -0.5f, -0.5f, -0.5f, 0.0f, 0.0f, 0.5f, -0.5f, 0.5f, 1.0f, 1.0f, 0.5f, -0.5f, -0.5f, 1.0f, 0.0f, 0.5f, -0.5f, 0.5f, 1.0f, 1.0f, -0.5f, -0.5f, -0.5f, 0.0f, 0.0f, -0.5f, -0.5f, 0.5f, 0.0f, 1.0f, -0.5f, 0.5f, 0.5f, 0.0f, 1.0f, -0.5f, -0.5f, -0.5f, 1.0f, 0.0f, -0.5f, 0.5f, -0.5f, 0.0f, 0.0f, -0.5f, -0.5f, -0.5f, 1.0f, 0.0f, -0.5f, 0.5f, 0.5f, 0.0f, 1.0f, -0.5f, -0.5f, 0.5f, 1.0f, 1.0f};
        float[] fArr3 = {-0.5f, 0.5f, -0.5f, 1.0f, 0.0f, 0.5f, 0.5f, -0.5f, 0.0f, 0.0f, 0.5f, 0.5f, 0.5f, 0.0f, 1.0f, 0.5f, 0.5f, 0.5f, 0.0f, 1.0f, -0.5f, 0.5f, 0.5f, 1.0f, 1.0f, -0.5f, 0.5f, -0.5f, 1.0f, 0.0f, 0.5f, 0.5f, 0.5f, 1.0f, 1.0f, 0.5f, 0.5f, -0.5f, 1.0f, 0.0f, 0.5f, -0.5f, -0.5f, 0.0f, 0.0f, 0.5f, -0.5f, -0.5f, 0.0f, 0.0f, 0.5f, -0.5f, 0.5f, 0.0f, 1.0f, 0.5f, 0.5f, 0.5f, 1.0f, 1.0f};
        for (int i = 0; i < 18; i++) {
            int i2 = i * 5;
            this.mVertexBuffer.put(fArr2[i2] * 3.2f);
            this.mVertexBuffer.put(fArr2[i2 + 1] * 3.2f);
            this.mVertexBuffer.put(fArr2[i2 + 2] * 3.2f);
            this.mUVBuffer.put(fArr2[i2 + 3]);
            this.mUVBuffer.put(fArr2[i2 + 4]);
        }
        for (int i3 = 0; i3 < 18; i3++) {
            int i4 = i3 * 3;
            this.mIndexBuffer.put((short) i4);
            this.mIndexBuffer.put((short) (i4 + 1));
            this.mIndexBuffer.put((short) (i4 + 2));
        }
        for (int i5 = 0; i5 < 6; i5++) {
            int i6 = i5 * 5;
            this.mVertexBufferUp.put(fArr[i6] * 3.2f);
            this.mVertexBufferUp.put(fArr[i6 + 1] * 3.2f);
            this.mVertexBufferUp.put(fArr[i6 + 2] * 3.2f);
            this.mUVBufferUp.put(fArr[i6 + 3]);
            this.mUVBufferUp.put(fArr[i6 + 4]);
        }
        for (int i7 = 0; i7 < 6; i7++) {
            int i8 = i7 * 3;
            this.mIndexBufferUp.put((short) i8);
            this.mIndexBufferUp.put((short) (i8 + 1));
            this.mIndexBufferUp.put((short) (i8 + 2));
        }
        for (int i9 = 0; i9 < 12; i9++) {
            int i10 = i9 * 5;
            this.mVertexBufferDown.put(fArr3[i10] * 3.2f);
            this.mVertexBufferDown.put(fArr3[i10 + 1] * 3.2f);
            this.mVertexBufferDown.put(fArr3[i10 + 2] * 3.2f);
            this.mUVBufferDown.put(fArr3[i10 + 3]);
            this.mUVBufferDown.put(fArr3[i10 + 4]);
        }
        for (int i11 = 0; i11 < 12; i11++) {
            int i12 = i11 * 3;
            this.mIndexBufferDown.put((short) i12);
            this.mIndexBufferDown.put((short) (i12 + 1));
            this.mIndexBufferDown.put((short) (i12 + 2));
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
        GL11 gl112 = gl11;
        GLTexture gLTexture3 = gLTexture;
        Bitmap zoomImg = zoomImg(bitmap, (int) (((double) ((float) bitmap.getWidth())) * 1.04719d), bitmap.getWidth());
        for (int i = 0; i < 2; i++) {
        }
        float f3 = ((float) this.f130r) / 255.0f;
        float f4 = ((float) this.f129g) / 255.0f;
        float f5 = ((float) this.f128b) / 255.0f;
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
            GLUtils.texImage2D(3553, 0, zoomImg, 0);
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
            gl112.glDisable(3553);
        }
        if (gLTexture3 != null) {
            gl112.glEnableClientState(32888);
            gl112.glEnable(3553);
            gLTexture3.bind(gl112);
            GLUtils.texImage2D(3553, 0, zoomImg, 0);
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
            GLUtils.texImage2D(3553, 0, zoomImg, 0);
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
            gl112.glDisable(3553);
        }
        if (gLTexture3 != null) {
            gl112.glEnableClientState(32888);
            gl112.glEnable(3553);
            gLTexture3.bind(gl112);
            GLUtils.texImage2D(3553, 0, zoomImg, 0);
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
