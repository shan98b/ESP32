package com.machete.circle3d.Utily.fontmanager;

import java.io.Closeable;
import java.io.IOException;

public interface TTFInputStream extends Closeable {
    void close() throws IOException;

    int read() throws IOException;

    int read(byte[] bArr) throws IOException;

    void seek(long j) throws IOException;
}
