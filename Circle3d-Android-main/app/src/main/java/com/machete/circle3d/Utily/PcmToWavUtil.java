package com.machete.circle3d.Utily;

import android.media.AudioRecord;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class PcmToWavUtil {
    private final int mBufferSize;
    private int mChannel;
    private int mEncoding;
    private int mSampleRate;

    public PcmToWavUtil() {
        this.mSampleRate = 44100;
        this.mChannel = 12;
        this.mEncoding = 2;
        this.mBufferSize = AudioRecord.getMinBufferSize(44100, 12, 2);
    }

    public PcmToWavUtil(int i, int i2, int i3) {
        this.mSampleRate = 44100;
        this.mChannel = 12;
        this.mEncoding = 2;
        this.mSampleRate = i;
        this.mChannel = i2;
        this.mEncoding = i3;
        this.mBufferSize = AudioRecord.getMinBufferSize(i, i2, i3);
    }

    public void pcmToWav(String str, String str2) {
        int i = this.mSampleRate;
        long j = (long) i;
        long j2 = (long) (((i * 16) * 2) / 8);
        byte[] bArr = new byte[this.mBufferSize];
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            long size = fileInputStream.getChannel().size();
            writeWaveFileHeader(fileOutputStream, size, size + 36, j, 2, j2);
            while (fileInputStream.read(bArr) != -1) {
                fileOutputStream.write(bArr);
            }
            fileInputStream.close();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeWaveFileHeader(FileOutputStream fileOutputStream, long j, long j2, long j3, int i, long j4) throws IOException {
        fileOutputStream.write(new byte[]{82, 73, 70, 70, (byte) ((int) (j2 & 255)), (byte) ((int) ((j2 >> 8) & 255)), (byte) ((int) ((j2 >> 16) & 255)), (byte) ((int) ((j2 >> 24) & 255)), 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, (byte) i, 0, (byte) ((int) (j3 & 255)), (byte) ((int) ((j3 >> 8) & 255)), (byte) ((int) ((j3 >> 16) & 255)), (byte) ((int) ((j3 >> 24) & 255)), (byte) ((int) (j4 & 255)), (byte) ((int) ((j4 >> 8) & 255)), (byte) ((int) ((j4 >> 16) & 255)), (byte) ((int) ((j4 >> 24) & 255)), 4, 0, 16, 0, 100, 97, 116, 97, (byte) ((int) (j & 255)), (byte) ((int) ((j >> 8) & 255)), (byte) ((int) ((j >> 16) & 255)), (byte) ((int) ((j >> 24) & 255))}, 0, 44);
    }
}
