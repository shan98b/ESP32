package com.machete.circle3d;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.media.ExifInterface;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

import com.gyf.barlibrary.ImmersionBar;
import com.machete.circle3d.Utily.ConvertMat;
import com.machete.circle3d.Utily.ImageBinder;
import com.machete.circle3d.Utily.fontmanager.io.IOUtils;
import com.slowmac.autobackgroundremover.BackgroundRemover;
import com.slowmac.autobackgroundremover.OnBackgroundChangeListener;

import org.opencv.core.Core;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.Rect;
import org.opencv.imgproc.Imgproc;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class uploadActivity extends BaseTransferActivity {

    private float FPS;
    private float FPS_Depart;
    private float FPS_Depart_Accumulate;
    private String INPUT_FILE_PATH;
    private String OUTPUT_FILE_PATH;
    private int Source_Total_Frame_Number;
    private Button actionButton;
    private Bitmap circleBmp;
    private ImageView circleImage;
    private int circleRadius;
    private ImageView currentImage;
    private String debugString;
    private int doneFrames;
    private ImageButton exitButton;
    private FileChannel fc_out;
    private int frameAdd;
    private int frameControl;
    int i;
    private boolean initSend;
    private boolean isCountFileLength;
    private boolean isFirstPhotoInited;
    private boolean isPreviewVideo;
    private boolean isScaleStart;
    private boolean isThreedImageVideo;
    private GestureDetector mGestureDetector;
    private FramexMsgReceiver mReceiever;
    private Bitmap newBitmap;
    private float oldX;
    private float oldY;
    private Bitmap originalImage;
    private float realImageHeight;
    private ScaleGestureDetector scaleGestureDetector;
    private int screenheight;
    private int screenwidth;
    private String selectedPhotoPath;
    private Rect selectedRect;
    private boolean sendAbort;
    private int singleFingerCount;
    private int singleX;
    private int singleY;
    private int skipFrames;
    private int totalSendFrames;
    private int totalSendLength;
    private String videoPath;
    private int videoRotation;
    private int My_FPS = 12;
    private int outputImageFileType = -1;
    private MediaExtractor extractor = null;
    private MediaCodec decoder = null;
    private MediaFormat mediaFormat = null;
    ConvertMat mConvertmat = new ConvertMat();
    private int outputFrameCount = 0;
    private ExecutorService executorPools = Executors.newCachedThreadPool();
    private boolean isCoverFace = false;
    private int coverFaceY = 0;
    private int coverFaceHeight = 0;
    private Bitmap zoomImg;

    CheckBox backgroundRemoverCheckBox;
    private ProgressDialog mProgressDialog;

    static /* synthetic */ int access$508(uploadActivity uploadactivity) {
        int i = uploadactivity.singleFingerCount;
        uploadactivity.singleFingerCount = i + 1;
        return i;
    }

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_upload);
        getWindow().setFlags(128, 128);

        ImageButton imageButton = findViewById(R.id.imageButtonExit);
        backgroundRemoverCheckBox = findViewById(R.id.background_remover_check_box);

        Intent intent = getIntent();
        int isPhoto = intent.getIntExtra("isPhoto", -1);

        if(isPhoto == 1) {
            backgroundRemoverCheckBox.setVisibility(View.VISIBLE);
        }

        this.exitButton = imageButton;

        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                uploadActivity.this.finish();
            }
        });

        mProgressDialog = new ProgressDialog(this, R.style.CustomProgressDialog);
        mProgressDialog.setCancelable(false);

        this.uploadType = getIntent().getIntExtra("uploadType", 0);
        this.selectedPhotoPath = getIntent().getStringExtra("imagePath");
        ImmersionBar.with(this).init();
        WindowManager windowManager = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
        this.screenwidth = windowManager.getDefaultDisplay().getWidth();
        this.screenheight = windowManager.getDefaultDisplay().getHeight();
        initUI();
        startPreview();
        this.audioFilePath = "";
        if ((this.uploadType == 1 || this.uploadType == 3) || this.uploadType == 5) {
            this.audioFilePath = this.selectedPhotoPath;
        }

        checkBoxHandler();  // Initialize checkbox handler here
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        unregisterReceiver(this.mReceiever);
        super.onDestroy();
        if (mProgressDialog != null && mProgressDialog.isShowing()) {
            mProgressDialog.dismiss();
        }
    }


    @SuppressLint("ClickableViewAccessibility")
    private void initUI() {
        this.selectedRect = null;
        this.mProgressDialog = new ProgressDialog(this);
        this.mProgressDialog.setCancelable(true);
        this.mProgressDialog.setCanceledOnTouchOutside(false);
        this.mProgressDialog.setTitle("");
        this.mReceiever = new FramexMsgReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("cn.com.SendToThreeDTextActivity");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(this.mReceiever, intentFilter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(this.mReceiever, intentFilter);
        }
        this.circleImage = findViewById(R.id.Circle);
        this.currentImage = findViewById(R.id.CurrentImage);
        Button button = findViewById(R.id.buttonAction);
        this.actionButton = button;

        button.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                uploadActivity.this.sendAbort = true;
                uploadActivity.this.enterFileNameAndChooseMode();
            }
        });

        this.actionButton.setText(getString(R.string.upload));
        if (this.uploadType > 1) {
            this.actionButton.setText(getString(R.string.next));
            this.isThreedImageVideo = true;
        } else {
            this.isThreedImageVideo = false;
        }
        this.scaleGestureDetector = new ScaleGestureDetector(this, new MyScaleGestureDetector());
        this.mGestureDetector = new GestureDetector(new gestureListener());
        this.currentImage.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getPointerCount() != 1) {
                    uploadActivity.this.singleFingerCount = 0;
                    return uploadActivity.this.scaleGestureDetector.onTouchEvent(motionEvent);
                }
                uploadActivity.access$508(uploadActivity.this);
                if (uploadActivity.this.singleFingerCount > 2) {
                    uploadActivity.this.mGestureDetector.onTouchEvent(motionEvent);
                }
                return true;
            }
        });
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }


    private void checkBoxHandler() {
        backgroundRemoverCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                removeBackgroundIfNeeded();
            } else {
                updateCurrentImageAndProcessBitmaps(null);
                updateLightAndCircleImage();
            }
        });
    }

    private void removeBackgroundIfNeeded() {
        mProgressDialog.show();
        BackgroundRemover.bitmapForProcessing(this.singlePhoto, false, 50, new OnBackgroundChangeListener() {
            @Override
            public void onSuccess(@NonNull Bitmap bitmap) {
                runOnUiThread(() -> {
                    updateCurrentImageAndProcessBitmaps(bitmap);
                    updateLightAndCircleImage();
                    mProgressDialog.dismiss();
                });
            }

            @Override
            public void onFailed(@NonNull Exception exception) {
                runOnUiThread(() -> {
                    Log.e("RemoveBackground", "Background removal failed", exception);
                    mProgressDialog.dismiss();
                });
            }

            @Override
            public void onFailed(@NonNull OutOfMemoryError exception) {
                runOnUiThread(() -> {
                    Log.e("RemoveBackground", "OutOfMemoryError during background removal", exception);
                    mProgressDialog.dismiss();
                });
            }
        });
    }

    private void updateCurrentImageAndProcessBitmaps(Bitmap image) {
        if (image == null) {
            this.singlePhoto = loadBitmap(this, this.selectedPhotoPath, true);
            Log.d("TAG", "Loaded original bitmap with Width: " + singlePhoto.getWidth() + ", Height: " + singlePhoto.getHeight());
        } else {
            this.singlePhoto = Bitmap.createScaledBitmap(image, singlePhoto.getWidth(), singlePhoto.getHeight(), true);
            Log.d("TAG", "Scaled Bitmap Width: " + singlePhoto.getWidth() + ", Height: " + singlePhoto.getHeight());
        }
        float height = (float) (this.screenwidth * this.singlePhoto.getHeight()) / this.singlePhoto.getWidth();
        this.realImageHeight = height;
        i = (int) height;
        new RelativeLayout.LayoutParams(this.screenwidth, i);
        zoomImg = zoomImg(this.singlePhoto, this.screenwidth, i);
        this.newBitmap = zoomImg;
        this.currentImage.setImageBitmap(newBitmap);
    }

    private void updateLightAndCircleImage() {
        changeLight(this.currentImage, -120);
        int i2 = this.screenwidth;
        if (i <= i2) {
            i2 = i;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        this.circleRadius = i2;
        this.circleImage.setLayoutParams(layoutParams);
        int i3 = i2 / 2;
        this.circleImage.setX(((float) this.screenwidth / 2) - i3);
        this.circleImage.setY((this.currentImage.getY() + ((float) i / 2)) - i3);
        this.oldX = this.circleImage.getX();
        float y = this.circleImage.getY();
        this.oldY = y;

        this.circleBmp = ImageCrop(this.newBitmap, (int) this.oldX, (int) y, i2);
        if (this.uploadType >= 2) {
            this.circleBmp = getRectBitmap(this.circleBmp, i2, i2);
        } else {
            this.circleBmp = getRoundBitmap(this.circleBmp, i2, i2);
        }

        this.circleImage.setImageBitmap(this.circleBmp);
    }


    private Bitmap replaceWhiteBackgroundWithBlack(Bitmap bitmap) {
        Bitmap blackBackgroundBitmap = Bitmap.createBitmap(this.singlePhoto.getWidth(), this.singlePhoto.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(blackBackgroundBitmap);
        canvas.drawColor(Color.BLACK);
        // Calculate the offsets to center the bitmap
        int offsetX = (blackBackgroundBitmap.getWidth() - bitmap.getWidth()) / 2;
        int offsetY = (blackBackgroundBitmap.getHeight() - bitmap.getHeight()) / 2;
        canvas.drawBitmap(bitmap, offsetX, offsetY, null);
        return blackBackgroundBitmap;
    }

    private void startPreview() {
        if (this.uploadType == 0 || this.uploadType == 4 || this.uploadType == 2) {
            previewPhoto();
        }
        if (this.uploadType == 1 || this.uploadType == 5 || this.uploadType == 3) {
            try {
                setDecoderParams("", Uri.parse(this.selectedPhotoPath), 3);
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.isPreviewVideo = true;
            new Thread(new Runnable() {
                @Override // java.lang.Runnable
                public void run() {
                    uploadActivity.this.previewVideo();
                }
            }).start();
        }
    }


    private void previewPhoto() {
        ExifInterface exifInterface;
        try {
            String filePath = getRealPathFromUri(this, Uri.parse(this.selectedPhotoPath));
            exifInterface = new ExifInterface(filePath);
        } catch (IOException e) {
            e.printStackTrace();
            exifInterface = null;
        }
        if (exifInterface != null) {
            int attributeInt = exifInterface.getAttributeInt("Orientation", 0);
            if (attributeInt == 3) {
                this.videoRotation = 180;
            } else if (attributeInt == 6) {
                this.videoRotation = 90;
            } else if (attributeInt == 8) {
                this.videoRotation = 270;
            } else {
                this.videoRotation = 0;
            }
        }
        updateCurrentImageAndProcessBitmaps(null);
        updateLightAndCircleImage();
    }


    /* JADX INFO: Access modifiers changed from: private */
    public void previewVideo() {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(getActualVideoFilePath(Uri.parse(this.selectedPhotoPath)));
        this.Source_Total_Frame_Number = getFrameTotalNum();
        this.FPS = this.Source_Total_Frame_Number / ((float) (this.mediaFormat.getLong("durationUs") / 1000000));
        String extractMetadata = mediaMetadataRetriever.extractMetadata(24);
        this.singlePhoto = null;
        this.videoRotation = Integer.valueOf(extractMetadata).intValue();
        try {
            setDecoderParams("", Uri.parse(this.selectedPhotoPath), 3);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            previewVideoDecode();
            this.Source_Total_Frame_Number = getFrameTotalNum();
            this.isPreviewVideo = true;
            if (this.sendAbort) {
                return;
            }
            previewVideo();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Finally extract failed */
    public void previewVideoDecode() throws IOException {
        try {
            decodeFramesToYUV(this.decoder, this.extractor, this.mediaFormat);
            this.decoder.stop();
            MediaCodec mediaCodec = this.decoder;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.decoder.release();
                this.decoder = null;
            }
            MediaExtractor mediaExtractor = this.extractor;
            if (mediaExtractor != null) {
                mediaExtractor.release();
                this.extractor = null;
            }
        } catch (Throwable th) {
            MediaCodec mediaCodec2 = this.decoder;
            if (mediaCodec2 != null) {
                mediaCodec2.stop();
                this.decoder.release();
                this.decoder = null;
            }
            MediaExtractor mediaExtractor2 = this.extractor;
            if (mediaExtractor2 != null) {
                mediaExtractor2.release();
                this.extractor = null;
            }
            throw th;
        }
    }

    private void decodeFramesToYUV(MediaCodec mediaCodec, MediaExtractor mediaExtractor, MediaFormat mediaFormat) throws IOException {
        long j;
        int dequeueInputBuffer;
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int i = 0;
        mediaFormat.setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatYUV420Planar);
        mediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
        mediaCodec.start();
        mediaFormat.getInteger("width");
        mediaFormat.getInteger("height");
        this.debugString = "";
        this.FPS_Depart_Accumulate = 0.0f;
        float Get_Current_FPS = (this.FPS - this.mConvertmat.Get_Current_FPS()) / this.mConvertmat.Get_Current_FPS();
        this.FPS_Depart = Get_Current_FPS;
        boolean z = true;
        this.initSend = true;
        this.outputFrameCount = 0;
        this.skipFrames = 0;
        this.doneFrames = 0;
        this.frameControl = 0;
        this.frameAdd = (int) (Get_Current_FPS * 100.0f);
        boolean z2 = false;
        boolean z3 = false;
        while (!z2) {
            if (this.sendAbort == z && this.isPreviewVideo) {
                return;
            }
            while (this.uploadDataArray.size() >= 32) {
                try {
                    Thread.sleep(this.BUFFERSIZEBEYOND32);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            if (z3 || (dequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L)) < 0) {
                j = 10000;
            } else {
                int readSampleData = mediaExtractor.readSampleData(mediaCodec.getInputBuffer(dequeueInputBuffer), i);
                if (readSampleData < 0) {
                    j = 10000;
                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                    z3 = true;
                } else {
                    j = 10000;
                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor.getSampleTime(), 0);
                    mediaExtractor.advance();
                }
            }
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j);
            if (dequeueOutputBuffer >= 0) {
                if ((bufferInfo.flags & 4) != 0) {
                    z2 = true;
                }
                if (bufferInfo.size != 0) {
                    Image outputImage = mediaCodec.getOutputImage(dequeueOutputBuffer);
                    int i2 = this.outputImageFileType;
                    if (i2 != -1) {
                        this.outputFrameCount++;
                        if (i2 == 3) {
                            if (!this.isCountFileLength) {
                                this.debugString += " Acc=" + String.valueOf(this.frameControl) + IOUtils.LINE_SEPARATOR_UNIX;
                            }
                            int i3 = this.frameControl;
                            if (i3 > 100) {
                                this.frameControl = i3 - 100;
                                if (!this.isCountFileLength) {
                                    this.debugString += " after -100=" + String.valueOf(this.frameControl) + "  \n";
                                }
                                this.skipFrames++;
                            } else {
                                this.frameStored++;
                                final String message = getString(R.string.uploading) + " " + (" " + this.frameSend + "/" + this.frameStored);
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        if (mProgressDialog != null) {
//                                            mProgressDialog.setMessage(message);
                                        }
                                    }
                                });
                                compressToJpeg(this.OUTPUT_FILE_PATH, outputImage);
                                this.frameControl = this.frameControl + this.frameAdd;
                            }
                        }
                    }
                    outputImage.close();
                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                }
            }
        }
    }

    private void compressToJpeg(String str, Image image) {
        android.graphics.Rect cropRect = image.getCropRect();
        if (this.isCountFileLength) {
            return;
        }
        final Bitmap adjustBitmap = adjustBitmap(rawByteArray2RGBABitmap2(getDataFromImage(image, 2), cropRect.width(), cropRect.height()), this.videoRotation);
        if (this.isPreviewVideo) {
            float height = (this.screenwidth * adjustBitmap.getHeight()) / adjustBitmap.getWidth();
            this.realImageHeight = height;
            final int i = (int) height;
            int i2 = this.screenwidth;
            final int i3 = i > i2 ? i2 : i;
            this.newBitmap = zoomImg(adjustBitmap, i2, i);
            int width = this.circleImage.getWidth();
            if (width > 0) {
                if (this.uploadType >= 2) {
                    this.circleBmp = getRectBitmap(ImageCrop(this.newBitmap, (int) this.circleImage.getX(), (int) this.circleImage.getY(), width), width, width);
                } else {
                    this.circleBmp = getRoundBitmap(ImageCrop(this.newBitmap, (int) this.circleImage.getX(), (int) this.circleImage.getY(), width), width, width);
                }
            }
            runOnUiThread(new Runnable() {
                @Override // java.lang.Runnable
                public void run() {
                    Bitmap roundBitmap;
                    uploadActivity.this.currentImage.setImageBitmap(uploadActivity.this.newBitmap);
                    uploadActivity uploadactivity = uploadActivity.this;
                    uploadactivity.changeLight(uploadactivity.currentImage, -120);
                    if (uploadActivity.this.circleBmp != null) {
                        uploadActivity.this.circleImage.setImageBitmap(uploadActivity.this.circleBmp);
                    }
                    if (uploadActivity.this.selectedRect == null) {
                        uploadActivity.this.selectedRect = new Rect(0, 0, adjustBitmap.getWidth(), adjustBitmap.getHeight());
                        uploadActivity.this.singleX = adjustBitmap.getWidth();
                        uploadActivity.this.singleY = adjustBitmap.getHeight();
                        uploadActivity.this.circleImage.setImageAlpha(180);
                        new RelativeLayout.LayoutParams(uploadActivity.this.screenwidth, i);
                        int i4 = i3;
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i4, i4);
                        uploadActivity.this.circleRadius = i3;
                        uploadActivity.this.circleImage.setLayoutParams(layoutParams);
                        uploadActivity.this.circleImage.setX((uploadActivity.this.screenwidth / 2) - (i3 / 2));
                        uploadActivity.this.circleImage.setY((uploadActivity.this.currentImage.getY() + (i / 2)) - (i3 / 2));
                        if (uploadActivity.this.uploadType >= 2) {
                            Bitmap ImageCrop = BaseTransferActivity.ImageCrop(uploadActivity.this.newBitmap, (int) uploadActivity.this.circleImage.getX(), (int) uploadActivity.this.circleImage.getY(), i3);
                            int i5 = i3;
                            roundBitmap = BaseTransferActivity.getRectBitmap(ImageCrop, i5, i5);
                        } else {
                            Bitmap ImageCrop2 = BaseTransferActivity.ImageCrop(uploadActivity.this.newBitmap, (int) uploadActivity.this.circleImage.getX(), (int) uploadActivity.this.circleImage.getY(), i3);
                            int i6 = i3;
                            roundBitmap = BaseTransferActivity.getRoundBitmap(ImageCrop2, i6, i6);
                        }
                        if (roundBitmap != null) {
                            uploadActivity.this.circleImage.setImageBitmap(roundBitmap);
                        }
                    }
                }
            });
            return;
        }
        this.uploadDataArray.add(this.mConvertmat.convert(Bitmap.createBitmap(adjustBitmap, this.selectedRect.x, this.selectedRect.y, this.selectedRect.width, this.selectedRect.width)));
    }

    private byte[] rotationYuvByOpenCV(byte[] bArr, int i, int i2, int i3) {
        byte[] bArr2 = new byte[(int) (i * i2 * 1.5d)];
        Mat mat = new Mat((int) (i2 * 1.5d), i, CvType.CV_8UC1);
        mat.put(0, 0, bArr);
        Imgproc.cvtColor(mat, mat, 101);
        Core.transpose(mat, mat);
        Core.flip(mat, mat, 1);
        if (this.isCoverFace) {
            Mat zeros = Mat.zeros(this.coverFaceHeight, mat.cols(), mat.type());
            zeros.copyTo(new Mat(mat, new Rect(0, this.coverFaceY, zeros.width(), this.coverFaceHeight)));
        }
        Imgproc.cvtColor(mat, mat, 128);
        mat.get(0, 0, bArr2);
        return bArr2;
    }

    public static Bitmap adjustBitmap(Bitmap bitmap, int i) {
        if (i != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        }
        return bitmap;
    }

    @Override
    public Bitmap rawByteArray2RGBABitmap2(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i2; i4++) {
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = (i4 * i) + i5;
                int i7 = 255;
                int i8 = bArr[i6] & 255;
                int i9 = ((i4 >> 1) * i) + i3 + (i5 & (-2));
                int i10 = bArr[i9 + 0] & 255;
                int i11 = bArr[i9 + 1] & 255;
                if (i8 < 16) {
                    i8 = 16;
                }
                float f = (i8 - 16) * 1.164f;
                float f2 = i11 - 128;
                int round = Math.round((1.596f * f2) + f);
                float f3 = i10 - 128;
                int round2 = Math.round((f - (f2 * 0.813f)) - (0.391f * f3));
                int round3 = Math.round(f + (f3 * 2.018f));
                if (round < 0) {
                    round = 0;
                } else if (round > 255) {
                    round = 255;
                }
                if (round2 < 0) {
                    round2 = 0;
                } else if (round2 > 255) {
                    round2 = 255;
                }
                if (round3 < 0) {
                    i7 = 0;
                } else if (round3 <= 255) {
                    i7 = round3;
                }
                iArr[i6] = (i7 << 16) + ViewCompat.MEASURED_STATE_MASK + (round2 << 8) + round;
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
        return createBitmap;
    }

    @Override
    public int getFrameTotalNum() {
        return Math.round((((float) this.mediaFormat.getLong("durationUs")) / 1000000.0f) * this.mediaFormat.getInteger("frame-rate"));
    }

    public String getActualVideoFilePath(Uri uri) {
        String filePath = null;
        ContentResolver contentResolver = this.getContentResolver();
        String[] projection = {MediaStore.Video.Media.DATA};
        Cursor cursor = contentResolver.query(uri, projection, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DATA);
            filePath = cursor.getString(column_index);
            cursor.close();
        }
        if(filePath == null || filePath.isEmpty()){
            filePath = uri.getPath();
        }
        return filePath;
    }


    @Override
    public void setDecoderParams(String outputStr, Uri uri, int i) throws IOException {
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalArgumentException("only support FILE_TypeI420 and FILE_TypeNV21 and FILE_TypeJPEG");
        }
        String filePath = getActualVideoFilePath(uri);
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("mp4 file does not exist");
        }
        if (file.isDirectory()) {
            throw new IllegalArgumentException("mp4Path is not a mp4 file , it is a directory");
        }
        this.INPUT_FILE_PATH = filePath;
        this.outputImageFileType = i;
        this.OUTPUT_FILE_PATH = outputStr;
        File file2 = new File(this.INPUT_FILE_PATH);
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.extractor = mediaExtractor;
        mediaExtractor.setDataSource(file2.getPath());
        int selectTrack = selectTrack(this.extractor);
        if (selectTrack < 0) {
            throw new RuntimeException("No video track found in " + this.INPUT_FILE_PATH);
        }
        this.extractor.selectTrack(selectTrack);
        MediaFormat trackFormat = this.extractor.getTrackFormat(selectTrack);
        this.mediaFormat = trackFormat;
        String string = trackFormat.getString("mime");
        MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string);
        this.decoder = createDecoderByType;
        if (isColorFormatSupported(2135033992, createDecoderByType.getCodecInfo().getCapabilitiesForType(string))) {
            this.mediaFormat.setInteger("color-format", 2135033992);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class MyScaleGestureDetector extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private MyScaleGestureDetector() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = uploadActivity.this.circleRadius * scaleGestureDetector.getScaleFactor();
            int i = (int) scaleFactor;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
            int height = uploadActivity.this.currentImage.getHeight();
            float f = scaleFactor / 2.0f;
            if (uploadActivity.this.oldX + f <= uploadActivity.this.currentImage.getWidth() && uploadActivity.this.oldY + f <= height && uploadActivity.this.oldX - f >= 0.0f && uploadActivity.this.oldY - f >= 0.0f) {
                uploadActivity.this.circleImage.setLayoutParams(layoutParams);
                uploadActivity.this.circleImage.setX(uploadActivity.this.oldX - f);
                uploadActivity.this.circleImage.setY(uploadActivity.this.oldY - f);
                uploadActivity uploadactivity = uploadActivity.this;
                uploadactivity.circleBmp = BaseTransferActivity.ImageCrop(uploadactivity.newBitmap, (int) uploadActivity.this.circleImage.getX(), (int) uploadActivity.this.circleImage.getY(), i);
                if (uploadActivity.this.uploadType >= 2) {
                    uploadActivity uploadactivity2 = uploadActivity.this;
                    uploadactivity2.circleBmp = BaseTransferActivity.getRectBitmap(uploadactivity2.circleBmp, i, i);
                } else {
                    uploadActivity uploadactivity3 = uploadActivity.this;
                    uploadactivity3.circleBmp = BaseTransferActivity.getRoundBitmap(uploadactivity3.circleBmp, i, i);
                }
                if (uploadActivity.this.circleBmp != null) {
                    uploadActivity.this.circleImage.setImageBitmap(uploadActivity.this.circleBmp);
                }
                return false;
            }
            return false;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            uploadActivity.this.isScaleStart = false;
            float scaleFactor = uploadActivity.this.circleRadius * scaleGestureDetector.getScaleFactor();
            uploadActivity.this.currentImage.getHeight();
            uploadActivity.this.currentImage.getWidth();
            uploadActivity.this.circleRadius = (int) scaleFactor;
            uploadActivity uploadactivity = uploadActivity.this;
            float f = scaleFactor / 2.0f;
            uploadactivity.oldX = uploadactivity.circleImage.getX() + f;
            uploadActivity uploadactivity2 = uploadActivity.this;
            uploadactivity2.oldY = uploadactivity2.circleImage.getY() + f;
            uploadActivity.this.singleFingerCount = 0;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            uploadActivity.this.isScaleStart = true;
            uploadActivity uploadactivity = uploadActivity.this;
            uploadactivity.oldX = uploadactivity.circleImage.getX() + (uploadActivity.this.circleRadius / 2);
            uploadActivity uploadactivity2 = uploadActivity.this;
            uploadactivity2.oldY = uploadactivity2.circleImage.getY() + (uploadActivity.this.circleRadius / 2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class gestureListener implements GestureDetector.OnGestureListener {
        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        public void onMove(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        private gestureListener() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (uploadActivity.this.isScaleStart) {
                return true;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int height = uploadActivity.this.currentImage.getHeight();
            int width = uploadActivity.this.currentImage.getWidth();
            int width2 = uploadActivity.this.circleImage.getWidth();
            int i = width2 / 2;
            float f = i;
            if (x < f) {
                x = f;
            }
            if (y < f) {
                y = f;
            }
            if (x + f > width) {
                x = width - i;
            }
            if (f + y > height) {
                y = height - i;
            }
            uploadActivity.this.circleImage.setX(x - (uploadActivity.this.circleImage.getWidth() / 2));
            uploadActivity.this.circleImage.setY((y + uploadActivity.this.currentImage.getY()) - (uploadActivity.this.circleImage.getHeight() / 2));
            uploadActivity uploadactivity = uploadActivity.this;
            uploadactivity.circleBmp = BaseTransferActivity.ImageCrop(uploadactivity.newBitmap, (int) uploadActivity.this.circleImage.getX(), (int) uploadActivity.this.circleImage.getY(), width2);
            if (uploadActivity.this.uploadType >= 2) {
                uploadActivity uploadactivity2 = uploadActivity.this;
                uploadactivity2.circleBmp = BaseTransferActivity.getRectBitmap(uploadactivity2.circleBmp, width2, width2);
            } else {
                uploadActivity uploadactivity3 = uploadActivity.this;
                uploadactivity3.circleBmp = BaseTransferActivity.getRoundBitmap(uploadactivity3.circleBmp, width2, width2);
            }
            if (uploadActivity.this.circleBmp != null) {
                uploadActivity.this.circleImage.setImageBitmap(uploadActivity.this.circleBmp);
                return false;
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            float x = motionEvent2.getX();
            float y = motionEvent2.getY();
            int i = uploadActivity.this.circleImage.getLayoutParams().height;
            int height = uploadActivity.this.currentImage.getHeight();
            int width = uploadActivity.this.currentImage.getWidth();
            int i2 = i / 2;
            float f3 = i2;
            if (x < f3) {
                x = f3;
            }
            if (y < f3) {
                y = f3;
            }
            if (x + f3 > width) {
                x = width - i2;
            }
            if (f3 + y > height) {
                y = height - i2;
            }
            uploadActivity.this.circleImage.setX(x - (uploadActivity.this.circleImage.getWidth() / 2));
            uploadActivity.this.circleImage.setY((y + uploadActivity.this.currentImage.getY()) - (uploadActivity.this.circleImage.getHeight() / 2));
            uploadActivity uploadactivity = uploadActivity.this;
            uploadactivity.circleBmp = BaseTransferActivity.ImageCrop(uploadactivity.newBitmap, (int) uploadActivity.this.circleImage.getX(), (int) uploadActivity.this.circleImage.getY(), i);
            if (uploadActivity.this.uploadType >= 2) {
                uploadActivity uploadactivity2 = uploadActivity.this;
                uploadactivity2.circleBmp = BaseTransferActivity.getRectBitmap(uploadactivity2.circleBmp, i, i);
            } else {
                uploadActivity uploadactivity3 = uploadActivity.this;
                uploadactivity3.circleBmp = BaseTransferActivity.getRoundBitmap(uploadactivity3.circleBmp, i, i);
            }
            if (uploadActivity.this.circleBmp != null) {
                uploadActivity.this.circleImage.setImageBitmap(uploadActivity.this.circleBmp);
                return true;
            }
            return true;
        }
    }

    @Override
    public void startTransferPhotoFile() {
        this.isSendFileData = true;
        this.exitButton.setEnabled(false);
        this.mConvertmat.Set_Device_Config(this.Device_Models);
        this.mConvertmat.adjustGamma(this.currentColorMode);
        ConvertMat convertMat = this.mConvertmat;
        Rect rect = this.selectedRect;
        convertMat.prePareForConvert(rect, rect.x, this.selectedRect.y, this.selectedRect.width, this.selectedRect.height);
        this.totalSendFrames = 0;
        this.frameSend = 0;
        this.frameStored = 0;
        this.totalSendLength = 0;
        this.isFirstPhotoInited = false;
        this.uploadDataArray.clear();
        new Thread(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                uploadActivity.this.initSend = true;
                Bitmap finalImage =
                        Bitmap.createBitmap(uploadActivity.this.singlePhoto, uploadActivity.this.selectedRect.x, uploadActivity.this.selectedRect.y, uploadActivity.this.selectedRect.width, uploadActivity.this.selectedRect.width);
                uploadActivity.this.uploadDataArray.add(uploadActivity.this.mConvertmat.convert(finalImage));
                uploadActivity.this.frameStored++;
                uploadActivity.this.isImageAllFramesAdded = true;
            }
        }).start();
    }

    @Override
    public void startTransferVideoFile() {
        this.isSendFileData = true;
        this.exitButton.setEnabled(false);
        this.mConvertmat.Set_Device_Config(this.Device_Models);
        this.mConvertmat.adjustGamma(this.currentColorMode);
        ConvertMat convertMat = this.mConvertmat;
        Rect rect = this.selectedRect;
        convertMat.prePareForConvert(rect, rect.x, this.selectedRect.y, this.selectedRect.width, this.selectedRect.height);
        this.totalSendFrames = 0;
        this.frameSend = 0;
        this.frameStored = 0;
        this.totalSendLength = 0;
        this.isFirstPhotoInited = false;
        this.uploadDataArray.clear();
        new Thread(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                uploadActivity.this.isPreviewVideo = false;
                try {
                    uploadActivity uploadactivity = uploadActivity.this;
                    uploadactivity.setDecoderParams("", Uri.parse(uploadactivity.selectedPhotoPath), 3);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    uploadActivity.this.previewVideoDecode();
                    uploadActivity.this.isImageAllFramesAdded = true;
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterFileNameAndChooseMode() {
        final AlertDialog create = new AlertDialog.Builder(this).create();
        create.show();
        Window window = create.getWindow();
        window.setContentView(R.layout.dialog_content_options);

        LinearLayout button1 = window.findViewById(R.id.buttonConfirmStandard);
        LinearLayout button2 = window.findViewById(R.id.buttonConfirmColorful);
        LinearLayout button3 = window.findViewById(R.id.buttonConfirmHighlight);

        create.getWindow().clearFlags(131080);
        final EditText editText = window.findViewById(R.id.filenameEditText);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                String obj = editText.getText().toString();
                uploadActivity.this.currentColorMode = 1;
                uploadActivity.this.startUpload(obj);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                String obj = editText.getText().toString();
                uploadActivity.this.currentColorMode = 0;
                uploadActivity.this.startUpload(obj);
            }
        });
        button3.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                String obj = editText.getText().toString();
                uploadActivity.this.currentColorMode = 2;
                uploadActivity.this.startUpload(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startUpload(String str) {
        float f;
        int i;
        this.filename = str;
        if (this.filename.length() == 0) {
            this.filename = "1";
        }
        this.filename += ".bin";
        this.circleImage.getWidth();
        float x = this.circleImage.getX();
        float y = this.circleImage.getY() - this.currentImage.getY();
        if (this.singlePhoto != null) {
            f = this.singlePhoto.getHeight();
            i = this.singlePhoto.getWidth();
        } else {
            f = this.singleY;
            i = this.singleX;
        }
        float f2 = i;
        int width = (int) ((x / this.currentImage.getWidth()) * f2);
        int i2 = (int) ((y / ((this.screenwidth * f) / f2)) * f);
        double scale = this.circleRadius / this.currentImage.getWidth();
        int width2 = (int) ((scale + 1) * f2);
        if (width + width2 > f2) {
            width2 = (int) (f2 - width);
        }
        if (i2 + width2 > f) {
            width2 = (int) (f - i2);
        }
        Log.d("Machete#", "startUpload-width = " + width);
        Log.d("Machete#", "startUpload-i2 = " + i2);
        Log.d("Machete#", "startUpload-width2 = " +  width2);
        this.selectedRect = new Rect(width, i2, width2, width2);
        Log.d("Machete#", "startUpload-selectedRect = " + this.selectedRect);
        if (this.uploadType >= 2) {
            if (this.uploadType == 2) {
                Bitmap ImageCrop = ImageCrop(this.singlePhoto, this.selectedRect.x, this.selectedRect.y, this.selectedRect.width);
                Bundle bundle = new Bundle();
                if (Build.VERSION.SDK_INT >= 18) {
                    bundle.putBinder("bitmap", new ImageBinder(ImageCrop));
                }
                Intent intent = new Intent(this, ThreedImageActivity.class);
                intent.putExtra("photo_name", this.filename);
                intent.putExtra("videoPath", "");
                intent.putExtra("currentColorMode", this.currentColorMode);
                intent.putExtra("videoRotation", this.videoRotation);
                intent.putExtra("selectedRectX", this.selectedRect.x);
                intent.putExtra("selectedRectY", this.selectedRect.y);
                intent.putExtra("selectedRectWidth", this.selectedRect.width);
                intent.putExtras(bundle);
                startActivity(intent);
            }
            if (this.uploadType == 3) {
                Intent intent2 = new Intent(this, ThreedImageActivity.class);
                intent2.putExtra("videoPath", this.selectedPhotoPath);
                intent2.putExtra("photo_name", this.filename);
                intent2.putExtra("videoRotation", this.videoRotation);
                intent2.putExtra("selectedRectX", this.selectedRect.x);
                intent2.putExtra("selectedRectY", this.selectedRect.y);
                intent2.putExtra("currentColorMode", this.currentColorMode);
                intent2.putExtra("selectedRectWidth", this.selectedRect.width);
                startActivity(intent2);
            }
            if (this.uploadType == 4) {
                Bitmap ImageCrop2 = ImageCrop(this.singlePhoto, this.selectedRect.x, this.selectedRect.y, this.selectedRect.width);
                Bundle bundle2 = new Bundle();
                if (Build.VERSION.SDK_INT >= 18) {
                    bundle2.putBinder("bitmap", new ImageBinder(ImageCrop2));
                }
                Intent intent3 = new Intent(this, ThreedCubeActivity.class);
                intent3.putExtra("photo_name", this.filename);
                intent3.putExtra("videoPath", "");
                intent3.putExtra("videoRotation", this.videoRotation);
                intent3.putExtra("selectedRectX", this.selectedRect.x);
                intent3.putExtra("selectedRectY", this.selectedRect.y);
                intent3.putExtra("currentColorMode", this.currentColorMode);
                intent3.putExtra("selectedRectWidth", this.selectedRect.width);
                intent3.putExtras(bundle2);
                startActivity(intent3);
            }
            if (this.uploadType == 5) {
                Intent intent4 = new Intent(this, ThreedCubeActivity.class);
                intent4.putExtra("videoPath", this.selectedPhotoPath);
                intent4.putExtra("photo_name", this.filename);
                intent4.putExtra("videoRotation", this.videoRotation);
                intent4.putExtra("selectedRectX", this.selectedRect.x);
                intent4.putExtra("selectedRectY", this.selectedRect.y);
                intent4.putExtra("currentColorMode", this.currentColorMode);
                intent4.putExtra("selectedRectWidth", this.selectedRect.width);
                startActivity(intent4);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                @Override // java.lang.Runnable
                public void run() {
                    new Thread(new Runnable() {
                        @Override // java.lang.Runnable
                        public void run() {
                            sendClockBroadcast();
                            uploadActivity.this.finish();
                        }
                    }).start();
                }
            }, 3000L);
            return;
        }
        this.mProgressDialog.show();
        this.sendAbort = true;
        initSocket();
    }

    private void sendClockBroadcast(){
        byte[] bArr = {98, 2, 0, 0, 3};
        String str = new String(bArr);
        Intent intent = new Intent("com.machete.circle3d");
        intent.putExtra("TYPE", "Clock");
        intent.putExtra("value", str);
        sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class FramexMsgReceiver extends BroadcastReceiver {
        private FramexMsgReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("TYPE");
                if (stringExtra.equals("commandSocketConnected")) {
                    uploadActivity.this.isCommandSocketConnected = true;
                }
                if (stringExtra.equals("commandSocketDisconnected")) {
                    uploadActivity.this.isCommandSocketConnected = false;
                }
                if (stringExtra.equals("finishwriteaudiofile")) {
                    uploadActivity.this.writeMp3();
                }
            }
        }
    }
}

