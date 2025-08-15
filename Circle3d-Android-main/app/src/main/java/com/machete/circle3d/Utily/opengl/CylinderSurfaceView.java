package com.machete.circle3d.Utily.opengl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.machete.circle3d.Constants;
import com.machete.circle3d.R;

public class CylinderSurfaceView extends GLSurfaceView {
    private final float TOUCH_SCALE_FACTOR = 0.5625f;
    private final Context mContext;
    private float mPreviousX;
    private float mPreviousY;
    CylinderGLRender myRenderer;

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void toRoatX(float f, float f2) {
        this.myRenderer.toRoatX(f, f2);
    }

    public void toRoatY(float f, float f2) {
        this.myRenderer.toRoatY(f, f2);
    }

    public void updateAngle(int i) {
        this.myRenderer.updateAngle(i);
    }

    public CylinderSurfaceView(Context context, AttributeSet attributeSet) {
        super(context);
        this.mContext = context;
        CylinderGLRender cylinderGLRender = new CylinderGLRender(this.mContext, BitmapFactory.decodeResource(getResources(), R.raw.texture).copy(Bitmap.Config.ARGB_8888, true), 255, 255, 255);
        this.myRenderer = cylinderGLRender;
        setRenderer(cylinderGLRender);
        setRenderMode(1);
    }

    public CylinderSurfaceView(Context context, AttributeSet attributeSet, Bitmap bitmap, int i, int i2, int i3) {
        super(context);
        this.mContext = context;
        CylinderGLRender cylinderGLRender = new CylinderGLRender(this.mContext, bitmap, i, i2, i3);
        this.myRenderer = cylinderGLRender;
        setRenderer(cylinderGLRender);
        setRenderMode(1);
    }

    public void updateTexture(Bitmap bitmap) {
        this.myRenderer.updateTexture(0, bitmap);
    }

    public void redrawTextSphere() {
        requestRender();
    }

    public void rotate(float f, float f2) {
        this.myRenderer.setRoatY(f2);
        this.myRenderer.setRoatX(f);
        requestRender();
    }
}
