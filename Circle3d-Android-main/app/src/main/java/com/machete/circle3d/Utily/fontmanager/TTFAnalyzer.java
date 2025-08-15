package com.machete.circle3d.Utily.fontmanager;

import android.content.res.AssetManager;
import com.machete.circle3d.Utily.fontmanager.io.IOUtils;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

abstract class TTFAnalyzer {
    TTFAnalyzer() {
    }

    static String getFontName(String str) {
        TTFRandomAccessFile tTFRandomAccessFile;
        TTFRandomAccessFile tTFRandomAccessFile2 = null;
        try {
            tTFRandomAccessFile = new TTFRandomAccessFile(new RandomAccessFile(str, "r"));
            try {
                String tTFFontName = getTTFFontName(tTFRandomAccessFile, str);
                IOUtils.closeQuietly((Closeable) tTFRandomAccessFile);
                return tTFFontName;
            } catch (Throwable th) {
                tTFRandomAccessFile2 = tTFRandomAccessFile;
                IOUtils.closeQuietly((Closeable) tTFRandomAccessFile2);
                throw th;
            }
        } catch (IOException unused2) {
            tTFRandomAccessFile = null;
            IOUtils.closeQuietly((Closeable) tTFRandomAccessFile);
            return null;
        } catch (Throwable th2) {
            IOUtils.closeQuietly((Closeable) tTFRandomAccessFile2);
            throw th2;
        }
    }

    static String getFontName(AssetManager assetManager, String str) {
        TTFAssetInputStream tTFAssetInputStream;
        TTFAssetInputStream tTFAssetInputStream2 = null;
        try {
            tTFAssetInputStream = new TTFAssetInputStream(assetManager.open(str, 1));
            try {
                String tTFFontName = getTTFFontName(tTFAssetInputStream, str);
                IOUtils.closeQuietly((Closeable) tTFAssetInputStream);
                return tTFFontName;
            } catch (Throwable th) {
                tTFAssetInputStream2 = tTFAssetInputStream;
                IOUtils.closeQuietly((Closeable) tTFAssetInputStream2);
                throw th;
            }
        } catch (FileNotFoundException unused3) {
            tTFAssetInputStream = null;
            IOUtils.closeQuietly((Closeable) tTFAssetInputStream);
            return null;
        } catch (IOException unused4) {
            tTFAssetInputStream = null;
            IOUtils.closeQuietly((Closeable) tTFAssetInputStream);
            return null;
        } catch (Throwable th2) {
            IOUtils.closeQuietly((Closeable) tTFAssetInputStream2);
            throw th2;
        }
    }

    private static String getTTFFontName(TTFInputStream tTFInputStream, String str) {
        try {
            int readDword = readDword(tTFInputStream);
            if (readDword != 1953658213 && readDword != 65536 && readDword != 1330926671) {
                return null;
            }
            int readWord = readWord(tTFInputStream);
            readWord(tTFInputStream);
            readWord(tTFInputStream);
            readWord(tTFInputStream);
            for (int i = 0; i < readWord; i++) {
                int readDword2 = readDword(tTFInputStream);
                readDword(tTFInputStream);
                int readDword3 = readDword(tTFInputStream);
                int readDword4 = readDword(tTFInputStream);
                if (readDword2 == 1851878757) {
                    byte[] bArr = new byte[readDword4];
                    tTFInputStream.seek((long) readDword3);
                    read(tTFInputStream, bArr);
                    int word = getWord(bArr, 2);
                    int word2 = getWord(bArr, 4);
                    for (int i2 = 0; i2 < word; i2++) {
                        int i3 = (i2 * 12) + 6;
                        int word3 = getWord(bArr, i3);
                        if (getWord(bArr, i3 + 6) == 4 && word3 == 1) {
                            int word4 = getWord(bArr, i3 + 8);
                            int word5 = getWord(bArr, i3 + 10) + word2;
                            if (word5 >= 0 && word5 + word4 < readDword4) {
                                return new String(bArr, word5, word4);
                            }
                        }
                    }
                    continue;
                }
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    private static int readByte(TTFInputStream tTFInputStream) throws IOException {
        return tTFInputStream.read() & 255;
    }

    private static int readWord(TTFInputStream tTFInputStream) throws IOException {
        return readByte(tTFInputStream) | (readByte(tTFInputStream) << 8);
    }

    private static int readDword(TTFInputStream tTFInputStream) throws IOException {
        return readByte(tTFInputStream) | (readByte(tTFInputStream) << 24) | (readByte(tTFInputStream) << 16) | (readByte(tTFInputStream) << 8);
    }

    private static void read(TTFInputStream tTFInputStream, byte[] bArr) throws IOException {
        if (tTFInputStream.read(bArr) != bArr.length) {
            throw new IOException();
        }
    }

    private static int getWord(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }
}
