package com.machete.circle3d.Utily.fontmanager;

import java.io.IOException;
import java.io.InputStream;

public class TTFAssetInputStream implements TTFInputStream {
    private final InputStream mIn;

    TTFAssetInputStream(InputStream inputStream) {
        this.mIn = inputStream;
        if (inputStream.markSupported()) {
            inputStream.mark(-1);
        }
    }

    public int read(byte[] bArr) throws IOException {
        return this.mIn.read(bArr);
    }

    public int read() throws IOException {
        return this.mIn.read();
    }

    public void seek(long j) throws IOException {
        if (this.mIn.markSupported()) {
            this.mIn.reset();
            this.mIn.skip(j);
        }
    }

    public void close() throws IOException {
        this.mIn.close();
    }
}
