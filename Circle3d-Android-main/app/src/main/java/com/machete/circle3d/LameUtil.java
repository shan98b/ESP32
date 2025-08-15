package com.machete.circle3d;

public class LameUtil {
    public static final int QUALITY_HIGH = 3;
    public static final int QUALITY_LOW = 7;
    public static final int QUALITY_MIDDLE = 5;

    public static native String getVersion();

    public static native void pcm2mp3(String str, boolean z, String str2);

    public static native void pcm2mp3withParm(String str, boolean z, String str2, int i, int i2, int i3, int i4);

    static {
        System.loadLibrary("lamemp3");
    }
}
