package com.machete.circle3d.Utily;

import android.content.Context;
import android.content.Intent;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

public class AudioFromVideo {
    private MediaCodec amc;
    private final MediaExtractor ame;
    private MediaFormat amf;
    private String amime;
    private final String audio;
    private final Context mContext;
    private final PcmToWavUtil pcmToWavUtil = new PcmToWavUtil();
    private final int soundTrackIndex;
    private final String video;

    public AudioFromVideo(String str, String str2, Context context, int i) {
        this.audio = str2;
        this.soundTrackIndex = i;
        this.video = str;
        this.mContext = context;
        this.ame = new MediaExtractor();
        init();
    }

    public void init() {
        try {
            this.ame.setDataSource(this.video);
            this.amf = this.ame.getTrackFormat(this.soundTrackIndex);
            this.ame.selectTrack(this.soundTrackIndex);
            String string = this.amf.getString("mime");
            this.amime = string;
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string);
            this.amc = createDecoderByType;
            createDecoderByType.configure(this.amf, (Surface) null, (MediaCrypto) null, 0);
            this.amc.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void start() {
        new AudioService(this.amc, this.ame, this.audio, this.mContext).start();
    }

    private class AudioService extends Thread {
        private final ByteBuffer[] aInputBuffers;
        private ByteBuffer[] aOutputBuffers;
        private final MediaCodec amc;
        private final MediaExtractor ame;
        private final String destFile;
        private final Context mContext;

        AudioService(MediaCodec mediaCodec, MediaExtractor mediaExtractor, String str, Context context) {
            this.amc = mediaCodec;
            this.ame = mediaExtractor;
            this.destFile = str;
            this.mContext = context;
            this.aInputBuffers = mediaCodec.getInputBuffers();
            this.aOutputBuffers = mediaCodec.getOutputBuffers();

            if (mediaCodec == null) {
                throw new IllegalArgumentException("mediaCodec is null");
            }
        }

        public void run() {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(this.destFile));
                while (true) {
                    int dequeueInputBuffer = this.amc.dequeueInputBuffer(0);
                    if (dequeueInputBuffer != -1) {
                        int readSampleData = this.ame.readSampleData(this.aInputBuffers[dequeueInputBuffer], 0);
                        if (readSampleData == -1) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            Intent intent = new Intent("cn.com.SendToThreeDTextActivity");
                            intent.putExtra("TYPE", "finishwriteaudiofile");
                            this.mContext.sendBroadcast(intent);
                            return;
                        }
                        long sampleTime = this.ame.getSampleTime();
                        int sampleFlags = this.ame.getSampleFlags();
                        this.ame.advance();
                        this.amc.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, sampleTime, sampleFlags);
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        int dequeueOutputBuffer = this.amc.dequeueOutputBuffer(bufferInfo, 0);
                        if (dequeueOutputBuffer >= 0) {
                            int i = bufferInfo.size;
                            byte[] bArr = new byte[i];
                            this.aOutputBuffers[dequeueOutputBuffer].get(bArr, 0, i);
                            this.aOutputBuffers[dequeueOutputBuffer].clear();
                            fileOutputStream.write(bArr);
                            this.amc.releaseOutputBuffer(dequeueOutputBuffer, false);
                        } else if (dequeueOutputBuffer == -3) {
                            this.aOutputBuffers = this.amc.getOutputBuffers();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
