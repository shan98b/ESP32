package com.machete.circle3d.Utily.opengl;

import javax.microedition.khronos.opengles.GL11;

public abstract class GLCache implements IReleaseable {
    protected GL11 mGL = null;

    /* access modifiers changed from: protected */
    public abstract boolean onBind();

    /* access modifiers changed from: protected */
    public abstract boolean onGenerate(GL11 gl11);

    /* access modifiers changed from: protected */
    public abstract boolean onUnBind();

    public boolean release() {
        return true;
    }

    public void bind(GL11 gl11) {
        if (gl11 != this.mGL) {
            release();
            if (onGenerate(gl11)) {
                this.mGL = gl11;
                onBind();
                return;
            }
            return;
        }
        onBind();
    }

    public void unBind() {
        onUnBind();
    }
}
