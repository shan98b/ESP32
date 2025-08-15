package com.machete.circle3d.Utily.fontmanager.io.input;

import java.io.InputStream;

/* renamed from: com.machete.circle3d.Utily.fontmanager.io.input.ClosedInputStream */
public class ClosedInputStream extends InputStream {
    public static final ClosedInputStream CLOSED_INPUT_STREAM = new ClosedInputStream();

    public int read() {
        return -1;
    }
}
