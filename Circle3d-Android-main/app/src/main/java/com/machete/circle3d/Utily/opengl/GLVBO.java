package com.machete.circle3d.Utily.opengl;

import java.nio.Buffer;
import javax.microedition.khronos.opengles.GL11;

public class GLVBO extends GLCache {
    public static final int VBO_INDEX = 3;
    public static final int VBO_TEXTURE = 2;
    public static final int VBO_VERTEX = 1;
    protected int VBO;
    protected Buffer buffer;
    protected int type;

    public GLVBO(int i, Buffer buffer2) {
        this.type = i;
        this.buffer = buffer2;
    }

    public Buffer getBuffer() {
        return this.buffer;
    }

    /* access modifiers changed from: protected */
    public boolean onUnBind() {
        if (this.mGL != null) {
            int i = this.type;
            if (i == 1) {
                this.mGL.glBindBuffer(34962, 0);
            } else if (i == 2) {
                this.mGL.glBindBuffer(34962, 0);
            } else {
                this.mGL.glBindBuffer(34963, 0);
            }
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean onBind() {
        int i = this.type;
        if (i == 1) {
            this.mGL.glBindBuffer(34962, this.VBO);
        } else if (i == 2) {
            this.mGL.glBindBuffer(34962, this.VBO);
        } else {
            this.mGL.glBindBuffer(34963, this.VBO);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean onGenerate(GL11 gl11) {
        int[] iArr = new int[1];
        gl11.glGenBuffers(1, iArr, 0);
        int i = this.type;
        if (i == 1) {
            gl11.glBindBuffer(34962, iArr[0]);
            gl11.glBufferData(34962, this.buffer.capacity() * 4, this.buffer, 35044);
        } else if (i == 2) {
            gl11.glBindBuffer(34962, iArr[0]);
            gl11.glBufferData(34962, this.buffer.capacity() * 4, this.buffer, 35044);
        } else if (i == 3) {
            gl11.glBindBuffer(34963, iArr[0]);
            gl11.glBufferData(34963, this.buffer.capacity() * 2, this.buffer, 35044);
        } else {
            throw new RuntimeException("GBVBO----Unsupport type");
        }
        if (gl11.glGetError() == 0) {
            this.VBO = iArr[0];
            return true;
        }
        throw new RuntimeException("GLVBO--GL error");
    }

    public boolean release() {
        if (this.mGL != null) {
            this.mGL.glDeleteBuffers(1, new int[]{this.VBO}, 0);
            this.mGL = null;
        }
        return true;
    }
}
