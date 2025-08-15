package com.machete.circle3d.Utily.fontmanager;

import java.io.IOException;
import java.io.RandomAccessFile;

public class TTFRandomAccessFile implements TTFInputStream {
    private final RandomAccessFile mFile;

    TTFRandomAccessFile(RandomAccessFile randomAccessFile) {
        this.mFile = randomAccessFile;
    }

    public int read(byte[] bArr) throws IOException {
        return this.mFile.read(bArr);
    }

    public int read() throws IOException {
        return this.mFile.read();
    }

    public void seek(long j) throws IOException {
        this.mFile.seek(j);
    }

    public void close() throws IOException {
        this.mFile.close();
    }
}
