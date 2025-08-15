package com.machete.circle3d;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.ImageFormat;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.media.ExifInterface;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;

import com.machete.circle3d.Utily.AudioFromVideo;
import com.machete.circle3d.Utily.ConvertMat;
import com.machete.circle3d.Utily.Utils;
import com.machete.circle3d.Utily.opengl.CylinderSurfaceView;
import com.machete.circle3d.Utily.opengl.MyCubeSurfaceView;
import com.machete.circle3d.Utily.opengl.MyGLSurfaceView;

import org.opencv.android.BaseLoaderCallback;
import org.opencv.core.Rect;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

public class BaseTransferActivity extends AppCompatActivity {
    public static final int COLOR_FormatI420 = 1;
    public static final int COLOR_FormatNV21 = 2;
    public static final long DEFAULT_TIMEOUT_US = 10000;
    public static final int FILE_TypeI420 = 1;
    public static final int FILE_TypeJPEG = 3;
    public static final int FILE_TypeNV21 = 2;
    public static final boolean VERBOSE = false;
    public static final int decodeColorFormat = 2135033992;
    private int Check_Start_Send_Result;
    public int Device_Models;
    public float FPS;
    public String INPUT_FILE_PATH;
    public String OUTPUT_FILE_PATH;
    public boolean Send_Audio_Flag;
    private int Send_Operate_File_Length;
    private int Send_Operate_File_Length_Accumulate;
    public EditText alphaEdittext;
    public EditText angleEdittext;
    public String audioFilePath;
    public int audioSampleRate;
    public int bitRate;
    public View borderView;
    public Image captureImage;
    public int channelcount;
    public int currentColorMode;
    public int currentCount;
    public int duration;
    public String filename;
    public int frameSend;
    public int frameStored;
    public boolean isDetectBorder;
    public boolean isImageAllFramesAdded;
    public boolean isLastFrameDidWriteCalled;
    public boolean isPreviewMode;
    public boolean isSendFileData;
    public boolean isSocketConnected;
    public Bitmap mBitmap;
    public ImageReader mImageReader;
    public MyGLSurfaceView mPreviewSurfaceView;
    public MyCubeSurfaceView mPreviewSurfaceViewCube;
    public CylinderSurfaceView mPreviewSurfaceViewCylinder;
    public ProgressDialog mProgressDialog;
    public int realWidth;
    public float realX;
    public float realY;
    private int receieveDataLength;
    public boolean requestAcquireScreen;
    public int selectWidth;
    public Rect selectedRect;
    public int selectedX;
    public int selectedY;
    public Bitmap singlePhoto;
    public EditText smallFontSizeLabel;
    private Socket socket;
    public int sphereHeight;
    public int sphereRAdius;
    public int sphereWidth;
    public int sphereY;
    public TextView titleTextview;
    public int uploadType;
    public Bitmap videoFrameBitamp;
    public String videoPath;
    public int videoRotation;
    public float xAngle;
    public float yAngle;
    private Handler handler = null;
    private Socket soc = null;
    private DataOutputStream dos = null;
    private DataInputStream dis = null;
    private String messageRecv = null;
    public List<byte[]> uploadDataArray = new ArrayList();
    public int BUFFERSIZEBEYOND32 = 100;
    public boolean isCommandSocketConnected = true;
    public int transparentWidth = 0;
    public int recordCount = -1;
    public ConvertMat mConvertmat = new ConvertMat();
    public boolean isReadyGetNextFrame = false;
    public boolean isConvertingImage = false;
    public boolean isDrawFinish = false;
    public boolean sendAbort = false;
    public MediaExtractor extractor = null;
    public MediaCodec decoder = null;
    public MediaFormat mediaFormat = null;
    public int outputImageFileType = -1;
    public int outputFrameCount = 0;
    public boolean openGlImageReady = false;
    public boolean isGetFirstFrame = false;
    public boolean isReadyUPloadVideoFrame = false;
    public boolean startRotate = false;
    private BaseLoaderCallback mLoaderCallback = new BaseLoaderCallback(this) {
        @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
        public void onManagerConnected(int i) {
            if (i != 0) {
                super.onManagerConnected(i);
            }
        }
    };

    public void init3DVideo() {
    }

    public void startTransferPhotoFile() {
    }

    public void startTransferVideoFile() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public void showMessage(String str, String str2) {
        final AlertDialog create = new AlertDialog.Builder(this, R.style.AlertDialogSetWifiPassword).create();
        int i = getResources().getDisplayMetrics().widthPixels;
        View inflate = View.inflate(this, R.layout.messagelayout, null);
        create.setView(inflate);
        Window window = create.getWindow();
        window.getAttributes();
        window.setSoftInputMode(48);
        create.show();
        getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
        attributes.y = -150;
        attributes.width = (int) (i * 0.8d);
        attributes.height = getPixelsFromDp(165);
        create.getWindow().setAttributes(attributes);
        create.getWindow().setBackgroundDrawableResource(R.drawable.whiteroundbackground);
        ((TextView) inflate.findViewById(R.id.textViewAddWifiTitle)).setText(str2);
        ((TextView) inflate.findViewById(R.id.textViewContent)).setText(str);
        Button button = (Button) inflate.findViewById(R.id.btn_ok);
        button.setText(getString(R.string.ok));
        button.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
            }
        });
    }

    public void showMessageAndExit(final String str, final String str2) {
        runOnUiThread(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                final AlertDialog create = new AlertDialog.Builder(BaseTransferActivity.this, R.style.AlertDialogSetWifiPassword).create();
                int i = BaseTransferActivity.this.getResources().getDisplayMetrics().widthPixels;
                View inflate = View.inflate(BaseTransferActivity.this, R.layout.messagelayout, null);
                create.setView(inflate);
                Window window = create.getWindow();
                window.getAttributes();
                window.setSoftInputMode(48);
                create.show();
                BaseTransferActivity.this.getWindowManager().getDefaultDisplay();
                WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
                attributes.y = -150;
                attributes.width = (int) (i * 0.8d);
                attributes.height = BaseTransferActivity.this.getPixelsFromDp(165);
                create.getWindow().setAttributes(attributes);
                create.getWindow().setBackgroundDrawableResource(R.drawable.whiteroundbackground);
                ((TextView) inflate.findViewById(R.id.textViewAddWifiTitle)).setText(str2);
                ((TextView) inflate.findViewById(R.id.textViewContent)).setText(str);
                Button button = (Button) inflate.findViewById(R.id.btn_ok);
                button.setText(BaseTransferActivity.this.getString(R.string.ok));
                button.setOnClickListener(new View.OnClickListener() {
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        create.dismiss();
                        BaseTransferActivity.this.finish();
                    }
                });
            }
        });
    }

    public void hideKeyboard(EditText editText, EditText editText2) {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
    }

    public static String GetMinutes(int i) {
        int i2 = i / 60;
        if (i2 < 60) {
            return unitFormat(i2) + ":" + unitFormat(i % 60);
        }
        int i3 = i2 / 60;
        if (i3 > 99) {
            return "";
        }
        int i4 = i2 % 60;
        return unitFormat(i3) + ":" + unitFormat(i4) + ":" + unitFormat((i - (i3 * 3600)) - (i4 * 60));
    }

    private static String unitFormat(int i) {
        if (i >= 0 && i < 10) {
            return "0" + i;
        }
        return "" + i;
    }

    public int getPixelsFromDp(int i) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return (i * displayMetrics.densityDpi) / 160;
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int screenWidth(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService(Context.WINDOW_SERVICE)).getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        int i3 = displayMetrics.densityDpi;
        return (int) (i / f);
    }


    public static Bitmap getLoacalBitmap(Context context, String str) {
        try {
            ContentResolver contentResolver =context.getContentResolver();
            InputStream inputStream = contentResolver.openInputStream(Uri.parse(str));
            return BitmapFactory.decodeStream(inputStream);
        } catch (FileNotFoundException e) {
            try{
                return getLocalBitmapNextAttempt(context,str);
            }catch (Exception ex){
                ex.printStackTrace();
                return null;
            }
        }
    }

    public static  Bitmap getLocalBitmapNextAttempt(Context context, String filePath) {
        try {
            // Create a File object from the file path
            File file = new File(filePath);
            // Open an input stream from the Uri
            FileInputStream inputStream = new FileInputStream(file);
            // Get the ContentResolver
            ContentResolver contentResolver = context.getContentResolver();
            // Decode the Bitmap from the input stream
            return BitmapFactory.decodeStream(inputStream);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Bitmap zoomImg(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float scaleWidth = ((float) i) / width;
        float scaleHeight = ((float) i2) / height;
        Matrix matrix = new Matrix();
        matrix.postScale(scaleWidth, scaleHeight);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public void changeLight(ImageView imageView, int i) {
        ColorMatrix colorMatrix = new ColorMatrix();
        float f = i;
        colorMatrix.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 1.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 1.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public static Bitmap loadBitmap(Context context,String str, boolean z) {
        ExifInterface exifInterface;
        if (!z) {
            return getLoacalBitmap(context,str);
        }
        Bitmap loacalBitmap = getLoacalBitmap(context,str);
        try {
            String filePath = getRealPathFromUri(context, Uri.parse(str));
            exifInterface = new ExifInterface(filePath);
        } catch (IOException e) {
            e.printStackTrace();
            exifInterface = null;
        }
        int i = 0;
        if (exifInterface != null) {
            int attributeInt = exifInterface.getAttributeInt("Orientation", 0);
            if (attributeInt == 3) {
                i = 180;
            } else if (attributeInt == 6) {
                i = 90;
            } else if (attributeInt == 8) {
                i = 270;
            }
        }
        if (i != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            return Bitmap.createBitmap(loacalBitmap, 0, 0, loacalBitmap.getWidth(), loacalBitmap.getHeight(), matrix, true);
        }
        return loacalBitmap;
    }

    public static Bitmap ImageCrop(Bitmap bitmap, int i, int i2, int i3) {
        if (bitmap == null) {
            return null;
        }
        if ((i + i3 > bitmap.getWidth()) | (i2 + i3 > bitmap.getHeight())) {
            i3--;
        }
        int i4 = i3;
        if ((i + i4 > bitmap.getWidth()) || (i2 + i4 > bitmap.getHeight())) {
            return null;
        }
        return Bitmap.createBitmap(bitmap, i, i2, i4, i4, (Matrix) null, false);
    }

    public static Bitmap adjustBitmap(Bitmap bitmap, int i) {
        if (i != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        }
        return bitmap;
    }

    public Bitmap horverImage(Bitmap bitmap, boolean z, boolean z2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        if (z) {
            matrix.postScale(-1.0f, 1.0f);
        }
        if (z2) {
            matrix.postScale(1.0f, -1.0f);
        }
        if (z && z2) {
            matrix.postScale(-1.0f, -1.0f);
        }
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public boolean isImageFormatSupported(Image image) {
        int format = image.getFormat();
        return format == 17 || format == 35 || format == 842094169;
    }


    public byte[] getDataFromImage(Image image, int format) {
        if (format != COLOR_FormatI420 && format != COLOR_FormatNV21) {
            throw new IllegalArgumentException("Only support COLOR_FormatI420 and COLOR_FormatNV21");
        }

        android.graphics.Rect cropRect = image.getCropRect();
        int width = cropRect.width();
        int height = cropRect.height();

        Image.Plane[] planes = image.getPlanes();
        int bitsPerPixel = ImageFormat.getBitsPerPixel(image.getFormat());
        int pixelStride = planes[0].getPixelStride();

        byte[] data = new byte[width * height * bitsPerPixel / 8];
        int offset = 0;

        for (int i = 0; i < planes.length; i++) {
            ByteBuffer buffer = planes[i].getBuffer();
            int rowStride = planes[i].getRowStride();
            int planeWidth = (i == 0) ? width : width / 2;
            int planeHeight = (i == 0) ? height : height / 2;

            if (pixelStride == 1) {
                buffer.get(data, offset, planeWidth * planeHeight);
                offset += planeWidth * planeHeight;
            } else {
                byte[] row = new byte[rowStride];
                for (int j = 0; j < planeHeight - 1; j++) {
                    buffer.get(row, 0, rowStride);
                    for (int k = 0; k < planeWidth; k++) {
                        data[offset++] = row[k * pixelStride];
                    }
                }
                buffer.get(row, 0, Math.min(rowStride, buffer.remaining()));
                for (int k = 0; k < planeWidth; k++) {
                    data[offset++] = row[k * pixelStride];
                }
            }
        }

        if (format == COLOR_FormatNV21) {
            byte[] temp = new byte[width * height * 3 / 2];
            System.arraycopy(data, 0, temp, 0, width * height);
            for (int i = 0; i < width * height / 4; i++) {
                temp[width * height + 2 * i] = data[width * height + i + width * height / 4];
                temp[width * height + 2 * i + 1] = data[width * height + i];
            }
            data = temp;
        }

        return data;
    }


    public int selectTrack(MediaExtractor mediaExtractor) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            if (mediaExtractor.getTrackFormat(i).getString("mime").startsWith("video/")) {
                return i;
            }
        }
        return -1;
    }

    public static Bitmap getImageToChange(Bitmap bitmap, int i) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            for (int i2 = 0; i2 < height; i2++) {
                for (int i3 = 0; i3 < width; i3++) {
                    int pixel = bitmap.getPixel(i3, i2);
                    int green = Color.green(pixel);
                    int red = Color.red(pixel);
                    int blue = Color.blue(pixel);
                    int alpha = Color.alpha(pixel);
                    if ((blue < i) & (red < i) & (green < i)) {
                        alpha = 0;
                    }
                    createBitmap.setPixel(i3, i2, Color.argb(alpha, red, green, blue));
                }
            }
        }
        return createBitmap;
    }

    public void showSupportedColorFormat(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int[] iArr;
        System.out.print("supported color format: ");
        for (int i : codecCapabilities.colorFormats) {
            System.out.print(i + "\t");
        }
        System.out.println();
    }

    public boolean isColorFormatSupported(int i, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        for (int i2 : codecCapabilities.colorFormats) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public String isNumeric(String str) {
        return !Pattern.compile("[0-9]*").matcher(str).matches() ? "10" : str;
    }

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

    public static Bitmap getRectBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        int i3 = i > i2 ? i2 : i;
        canvas.drawRect(new android.graphics.Rect(0, 0, i, i2), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i3, i3, true);
        canvas.drawBitmap(createScaledBitmap, 0.0f, 0.0f, paint);
        Bitmap createBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint2);
        float f = i;
        float f2 = 4;
        canvas2.drawRect(0.0f, 0.0f, f, f2, paint2);
        float f3 = i - 4;
        canvas2.drawRect(f3, 0.0f, f, f, paint2);
        canvas2.drawRect(0.0f, f3, f, f, paint2);
        canvas2.drawRect(0.0f, 0.0f, f2, f3, paint2);
        bitmap.recycle();
        createBitmap.recycle();
        createScaledBitmap.recycle();
        return createBitmap2;
    }

    public static Bitmap getRoundBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        int i3 = i > i2 ? i2 : i;
        float f = i / 2;
        float f2 = i2 / 2;
        int i4 = i3 / 2;
        canvas.drawCircle(f, f2, i4 - 8, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i3, i3, true);
        canvas.drawBitmap(createScaledBitmap, 0.0f, 0.0f, paint);
        Bitmap createBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        canvas2.drawCircle(f, f2, i4 - 4, paint2);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint2);
        bitmap.recycle();
        createBitmap.recycle();
        createScaledBitmap.recycle();
        return createBitmap2;
    }

    public void initSocket() {
        new ConnectionThread().start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class ConnectionThread extends Thread {
        byte[] buff = new byte[4096];
        boolean isSocketReceieveRunning;

        public ConnectionThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (BaseTransferActivity.this.socket == null) {
                try {
                    BaseTransferActivity.this.socket = new Socket("192.168.4.1", 20320);
                    BaseTransferActivity baseTransferActivity = BaseTransferActivity.this;
                    baseTransferActivity.isSocketConnected = baseTransferActivity.socket.isConnected();
                    if (BaseTransferActivity.this.isSocketConnected) {
                        BaseTransferActivity.this.dis = new DataInputStream(BaseTransferActivity.this.socket.getInputStream());
                        BaseTransferActivity.this.dos = new DataOutputStream(BaseTransferActivity.this.socket.getOutputStream());
                        BaseTransferActivity.this.dos.write("B2DDDDEDC0EEBDF9E5B7".getBytes());
                        try {
                            sleep(100L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        BaseTransferActivity baseTransferActivity2 = BaseTransferActivity.this;
                        baseTransferActivity2.sendFileRequest(baseTransferActivity2.filename);
                        BaseTransferActivity baseTransferActivity3 = BaseTransferActivity.this;
                        baseTransferActivity3.receieveDataLength = baseTransferActivity3.dis.read(this.buff);
                        byte[] bArr = new byte[BaseTransferActivity.this.receieveDataLength];
                        System.arraycopy(this.buff, 0, bArr, 0, BaseTransferActivity.this.receieveDataLength);
                        BaseTransferActivity baseTransferActivity4 = BaseTransferActivity.this;
                        int Tcp_Data_Protocol = baseTransferActivity4.Tcp_Data_Protocol(bArr, baseTransferActivity4.receieveDataLength);
                        this.isSocketReceieveRunning = true;
                        if (Tcp_Data_Protocol == 0) {
                            if (BaseTransferActivity.this.uploadType == 0) {
                                BaseTransferActivity.this.startTransferPhotoFile();
                            }
                            if (BaseTransferActivity.this.uploadType == 1) {
                                BaseTransferActivity.this.startTransferVideoFile();
                            }
                            if (BaseTransferActivity.this.uploadType >= 2) {
                                BaseTransferActivity.this.startTransferFile();
                            }
                            BaseTransferActivity.this.sendingLoop();
                            return;
                        }
                        BaseTransferActivity.this.isSendFileData = false;
                        BaseTransferActivity.this.fullFillBuffer();
                        if (Tcp_Data_Protocol == -1) {
                            BaseTransferActivity baseTransferActivity5 = BaseTransferActivity.this;
                            baseTransferActivity5.showMessageAndExit(baseTransferActivity5.getString(R.string.invalidcommand), BaseTransferActivity.this.getString(R.string.tip));
                        } else if (Tcp_Data_Protocol == 1) {
                            BaseTransferActivity baseTransferActivity6 = BaseTransferActivity.this;
                            baseTransferActivity6.showMessageAndExit(baseTransferActivity6.getString(R.string.sderror), BaseTransferActivity.this.getString(R.string.tip));
                        } else if (Tcp_Data_Protocol == 2) {
                            BaseTransferActivity baseTransferActivity7 = BaseTransferActivity.this;
                            baseTransferActivity7.showMessageAndExit(baseTransferActivity7.getString(R.string.otherdevicesending), BaseTransferActivity.this.getString(R.string.tip));
                        } else if (Tcp_Data_Protocol == 4) {
                            BaseTransferActivity baseTransferActivity8 = BaseTransferActivity.this;
                            baseTransferActivity8.showMessageAndExit(baseTransferActivity8.getString(R.string.copyrighterror), BaseTransferActivity.this.getString(R.string.tip));
                        } else {
                            BaseTransferActivity baseTransferActivity9 = BaseTransferActivity.this;
                            baseTransferActivity9.showMessageAndExit(baseTransferActivity9.getString(R.string.devicebusy), BaseTransferActivity.this.getString(R.string.tip));
                        }
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private void onDataArrival(byte[] bArr) {
        String bytesToHexString = Utils.bytesToHexString(bArr);
        try {
            bytesToHexString = new String(bArr, "GB2312");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        int length = bytesToHexString.length();
        if ((bytesToHexString.substring(length - 12, length).equals("C0EEBDF9E5B7") && bytesToHexString.substring(0, 12).equals("C0EEB7C9BAA3")) && (bArr[12] * 323) + ((bArr[13] - 99) * 17) + (bArr[14] - 98) == bArr.length - 27) {
            byte b = bArr[15];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendFileRequest(String str) {
        byte[] bArr = new byte[0];
        try {
            bArr = str.getBytes("gb2312");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 23];
        bArr2[0] = 66;
        bArr2[1] = 50;
        bArr2[2] = 68;
        bArr2[3] = 68;
        bArr2[4] = 68;
        bArr2[5] = 68;
        bArr2[6] = 69;
        bArr2[7] = 68;
        bArr2[8] = (byte) (length / 15);
        bArr2[9] = (byte) (((length / 3) % 5) + 106);
        bArr2[10] = (byte) (((length % 15) % 3) + 99);
        bArr2[length + 11] = 67;
        bArr2[length + 12] = 48;
        bArr2[length + 13] = 69;
        bArr2[length + 14] = 69;
        bArr2[length + 15] = 66;
        bArr2[length + 16] = 68;
        bArr2[length + 17] = 70;
        bArr2[length + 18] = 57;
        bArr2[length + 19] = 69;
        bArr2[length + 20] = 53;
        bArr2[length + 21] = 66;
        bArr2[length + 22] = 55;
        for (int i = 0; i < length; i++) {
            bArr2[i + 11] = bArr[i];
        }
        try {
            this.dos.write(bArr2);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        getFileRequestCRC(str);
    }

    private void getFileRequestCRC(String str) {
        byte[] bArr;
        try {
            bArr = str.getBytes("gb2312");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            bArr = null;
        }
        int length = bArr.length;
        int i = length + 23;
        int[] iArr = new int[i];
        iArr[0] = 66;
        iArr[1] = 50;
        iArr[2] = 68;
        iArr[3] = 68;
        iArr[4] = 68;
        iArr[5] = 68;
        iArr[6] = 69;
        iArr[7] = 68;
        iArr[8] = length / 15;
        iArr[9] = ((length / 3) % 5) + 106;
        iArr[10] = ((length % 15) % 3) + 99;
        iArr[length + 11] = 67;
        iArr[length + 12] = 48;
        iArr[length + 13] = 69;
        iArr[length + 14] = 69;
        iArr[length + 15] = 66;
        iArr[length + 16] = 68;
        iArr[length + 17] = 70;
        iArr[length + 18] = 57;
        iArr[length + 19] = 69;
        iArr[length + 20] = 53;
        iArr[length + 21] = 66;
        iArr[length + 22] = 55;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2 + 11] = bArr[i2] & 255;
        }
        int[] iArr2 = {0, 0, 0, 0, 0, 0, 0, 0};
        for (int i3 = 0; i3 < 8; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                if ((iArr[i4] & (128 >> i3)) > 0) {
                    iArr2[i3] = iArr2[i3] + 1;
                }
            }
        }
        int i5 = iArr2[0] + iArr2[1] + iArr2[2] + iArr2[3] + iArr2[4] + iArr2[5] + iArr2[6] + iArr2[7];
        this.Check_Start_Send_Result = i5;
        int i6 = i5 + ((iArr2[0] + 199211) * 10);
        this.Check_Start_Send_Result = i6;
        int i7 = i6 + ((iArr2[1] + 199306) * 12);
        this.Check_Start_Send_Result = i7;
        int i8 = i7 + ((iArr2[2] + 202003) * 20);
        this.Check_Start_Send_Result = i8;
        int i9 = i8 + ((iArr2[3] | 90) * 31);
        this.Check_Start_Send_Result = i9;
        int i10 = i9 + ((iArr2[4] | 165) * 53);
        this.Check_Start_Send_Result = i10;
        int i11 = i10 + ((iArr2[5] | 195) * 79);
        this.Check_Start_Send_Result = i11;
        this.Check_Start_Send_Result = i11 | ((iArr2[6] << 15) + (iArr2[7] << 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Tcp_Data_Protocol(byte[] bArr, int i) {
        int i2;
        if (checkHeadAndTailerValid(bArr) && (i2 = (bArr[8] * 15) + ((bArr[9] - 106) * 3) + (bArr[10] - 99)) == i - 23 && i2 == 5) {
            if (bArr[11] == 0) {
                return bArr[12];
            }
            int i3 = bArr[11] & Byte.MAX_VALUE;
            this.Device_Models = i3;
            this.Send_Audio_Flag = (bArr[11] & 255) >= 128;
            if (i3 < 64) {
                return ((((bArr[12] & 255) << 24) + ((bArr[13] & 255) << 16)) + ((bArr[14] & 255) << 8)) + (bArr[15] & 255) == this.Check_Start_Send_Result ? 0 : -1;
            }
            return 127;
        }
        return -1;
    }

    private boolean checkHeadAndTailerValid(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        byte[] bArr3 = new byte[12];
        System.arraycopy(bArr, 0, bArr2, 0, 8);
        System.arraycopy(bArr, bArr.length - 12, bArr3, 0, 12);
        return new String(bArr2).equals("B2DDDDED") & new String(bArr3).equals("C0EEBDF9E5B7");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendingLoop() {
        while (this.isSendFileData) {
            if (this.uploadDataArray.size() > 0) {
                try {
                    this.dos.write(this.uploadDataArray.get(0));
                    this.Send_Operate_File_Length = this.dos.size();
                } catch (IOException unused) {
                    fullFillBuffer();
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override // java.lang.Runnable
                        public void run() {
                            new Thread(new Runnable() {
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (BaseTransferActivity.this.isCommandSocketConnected) {
                                        BaseTransferActivity.this.showMessageAndExit(BaseTransferActivity.this.getString(R.string.networkdisconnectedbydevice), BaseTransferActivity.this.getString(R.string.tip));
                                    } else {
                                        BaseTransferActivity.this.showMessageAndExit(BaseTransferActivity.this.getString(R.string.networkerror), BaseTransferActivity.this.getString(R.string.tip));
                                    }
                                }
                            }).start();
                        }
                    }, 1000L);
                    this.isSendFileData = false;
                }
                if (this.Send_Operate_File_Length <= 0) {
                    showMessageAndExit(getString(R.string.networkdisconnectedbydevice), getString(R.string.tip));
                    this.isSendFileData = false;
                }
                this.uploadDataArray.remove(0);
                this.frameSend++;
                this.currentCount++;
                this.isLastFrameDidWriteCalled = false;
                int i = this.uploadType;
                if ((i == 0) || (i == 1)) {
                    ProgressDialog progressDialog = this.mProgressDialog;
//                    progressDialog.setMessage(getString(R.string.uploading) + " " + (" " + this.frameSend + "/" + this.frameStored));
                } else if (i > 1) {
                    runOnUiThread(new Runnable() {
                        @Override // java.lang.Runnable
                        public void run() {
                            TextView textView = BaseTransferActivity.this.titleTextview;
                            textView.setText(BaseTransferActivity.this.getString(R.string.upload) + " " + BaseTransferActivity.this.frameSend + "/" + BaseTransferActivity.this.frameStored);
                        }
                    });
                }
            } else if (this.isImageAllFramesAdded) {
                endTransfer();
            }
            if (this.uploadDataArray.size() < 3 && !this.isImageAllFramesAdded) {
                int size = this.uploadDataArray.size();
                while (this.uploadDataArray.size() == size) {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    if (this.isImageAllFramesAdded) {
                        break;
                    }
                }
            }
        }
    }

    private void endTransfer() {
        this.isSendFileData = false;
        this.sendAbort = true;
        int i = this.uploadType;
        if ((i == 1) | (i == 0)) {
            if(mProgressDialog != null) {
                this.mProgressDialog.dismiss();
            }
        }
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            this.dos.write("B2DDDDEDC0EEBDF9E5B7".getBytes());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e3) {
            e3.printStackTrace();
        }
        DataOutputStream dataOutputStream = this.dos;
        if (dataOutputStream != null) {
            try {
                dataOutputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
        DataInputStream dataInputStream = this.dis;
        if (dataInputStream != null) {
            try {
                dataInputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
        Socket socket = this.socket;
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
        int i2 = this.uploadType;
        if ((i2 != 5) & (i2 != 1) & (i2 != 3)) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                @Override // java.lang.Runnable
                public void run() {
                    new Thread(new Runnable() {
                        @Override // java.lang.Runnable
                        public void run() {
                            sendClockBroadcast();
                            BaseTransferActivity.this.finish();
                        }
                    }).start();
                }
            }, 1000L);
        } else if (this.audioFilePath.length() > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                @Override // java.lang.Runnable
                public void run() {
                    new Thread(new Runnable() {
                        @Override // java.lang.Runnable
                        public void run() {
                            sendClockBroadcast();
                            BaseTransferActivity.this.finish();
                        }
                    }).start();
                }
            }, 1000L);
//            startTransferAudiofile();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                @Override // java.lang.Runnable
                public void run() {
                    new Thread(new Runnable() {
                        @Override // java.lang.Runnable
                        public void run() {
                            sendClockBroadcast();
                            BaseTransferActivity.this.finish();
                        }
                    }).start();
                }
            }, 1000L);
        }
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
    public void fullFillBuffer() {
        byte[] bArr = new byte[10];
        for (int i = 0; i < 32; i++) {
            this.uploadDataArray.add(bArr);
        }
    }

    public void checkBorder(Bitmap bitmap, int i) {
        int i2 = 0;
        while (true) {
            if (i2 >= bitmap.getWidth() - 1) {
                break;
            }
            int pixel = bitmap.getPixel(i2, this.sphereY + 50);
            int red = Color.red(pixel);
            int green = Color.green(pixel);
            int blue = Color.blue(pixel);
            if ((blue == 0) && ((red == 255) & (green == 240))) {
                this.transparentWidth = i2;
                break;
            }
            i2++;
        }
        this.realY = this.sphereY;
        int i3 = 50;
        while (true) {
            if (i3 >= this.sphereY + 50) {
                break;
            }
            int pixel2 = bitmap.getPixel(this.sphereWidth / 2, i3);
            int red2 = Color.red(pixel2);
            int green2 = Color.green(pixel2);
            int blue2 = Color.blue(pixel2);
            if ((blue2 == 0) && ((red2 == 255) & (green2 == 240))) {
                this.realY = i3;
                break;
            }
            i3++;
        }
        int i4 = this.transparentWidth;
        this.realWidth = (i - (i4 * 2)) - 1;
        this.realX = i4;
        this.isDetectBorder = true;
        this.borderView.setVisibility(View.INVISIBLE);
    }

    public void onFrameDataArrival(Image image) {
        int delay = 20;
        int uploadType = this.uploadType;
        if (uploadType == 2 || uploadType == 5) {
            delay = 100;
        } else if (uploadType == 3) {
            delay = 150;
        }

        while (uploadDataArray.size() >= 32) {
            try {
                Thread.sleep(BUFFERSIZEBEYOND32);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        if (image != null) {
            isConvertingImage = true;
            int width = image.getWidth();
            int height = image.getHeight();
            Image.Plane[] planes = image.getPlanes();
            ByteBuffer buffer = planes[0].getBuffer();
            int pixelStride = planes[0].getPixelStride();
            planes[0].getBuffer().remaining();
            Bitmap createBitmap = Bitmap.createBitmap(((planes[0].getRowStride() - (pixelStride * width)) / pixelStride) + width, height, Bitmap.Config.ARGB_8888);
            createBitmap.copyPixelsFromBuffer(buffer);
            Bitmap croppedBitmap = Bitmap.createBitmap(createBitmap, transparentWidth, (int) realY, width - (transparentWidth * 2), width - (transparentWidth * 2));
            if (!isDetectBorder) {
                checkBorder(croppedBitmap, width);
                recordCount--;
                isConvertingImage = false;
                upload();
            }
            else {
                if (uploadType == 6) {
                    yAngle -= 1.0f;
                    mPreviewSurfaceView.rotate(xAngle, yAngle);
                } else {
                    yAngle += 1.0f;
                    if (uploadType == 3 || uploadType == 2) {
                        mPreviewSurfaceViewCylinder.rotate(xAngle, yAngle);
                    }
                    if (uploadType == 4 || uploadType == 5) {
                        mPreviewSurfaceViewCube.rotate(xAngle, yAngle);
                    }
                }
                addFrameToUploadDataArray(croppedBitmap, delay);
            }

        }
    }

    private void addFrameToUploadDataArray(Bitmap croppedBitmap, int delay) {
        if (frameStored < duration * ((int) mConvertmat.Get_Current_FPS())) {
            if (selectedRect == null) {
                selectedRect = new Rect(0, 0, croppedBitmap.getWidth(), croppedBitmap.getHeight());
                mConvertmat.Set_Device_Config(Device_Models);
                mConvertmat.adjustGamma(currentColorMode);
                mConvertmat.prePareForConvert(selectedRect, selectedRect.x, selectedRect.y, selectedRect.width, selectedRect.height);
            }
            uploadDataArray.add(mConvertmat.convert(croppedBitmap));
            frameStored++;
            runOnUiThread(() -> {
                TextView textView = titleTextview;
                textView.setText(getString(R.string.upload) + " " + frameSend + "/" + frameStored);
            });
        } else {
            isImageAllFramesAdded = true;
        }
            new Handler(Looper.getMainLooper()).postDelayed(() -> isReadyGetNextFrame = true, delay);
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                isConvertingImage = false;
                upload();
            }, delay);
    }

    public void upload() {
        if (isConvertingImage) {
            return;
        }
        this.recordCount++;
        this.requestAcquireScreen = true;
        Image image = this.mImageReader.acquireLatestImage();
        if (image != null) {
            onFrameDataArrival(image);
            image.close();
        }
    }

    public void startTransferFile() {
        int i = this.uploadType;
        if ((i == 6) | (i < 2)) {
            this.isSendFileData = true;
            upload();
            return;
        }
        this.isSendFileData = true;
        if (this.videoPath.length() == 0) {
            upload();
            return;
        }
        this.isPreviewMode = false;
        new Thread(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BaseTransferActivity.this.xAngle = 0.0f;
                    BaseTransferActivity.this.yAngle = 0.0f;
                    BaseTransferActivity baseTransferActivity = BaseTransferActivity.this;
                    baseTransferActivity.setDecoderParams("", Uri.parse(baseTransferActivity.videoPath), 3);
                    BaseTransferActivity.this.VideoDecode();
                } catch (IOException unused) {
                }
            }
        }).start();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                new Thread(new Runnable() {
                    @Override // java.lang.Runnable
                    public void run() {
                        BaseTransferActivity.this.upload();
                    }
                }).start();
                BaseTransferActivity baseTransferActivity = BaseTransferActivity.this;
                baseTransferActivity.sphereRAdius = baseTransferActivity.getWindowManager().getDefaultDisplay().getWidth();
            }
        }, 5000L);
    }

    public void getVideoFrames(MediaCodec mediaCodec, MediaExtractor mediaExtractor, MediaFormat mediaFormat) throws IOException {
        boolean z;
        long j;
        int dequeueInputBuffer;
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        mediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
        mediaCodec.start();
        float frameTotalNum = getFrameTotalNum() / ((float) (mediaFormat.getLong("durationUs") / 1000000));
        this.FPS = frameTotalNum;
        float Get_Current_FPS = frameTotalNum / this.mConvertmat.Get_Current_FPS();
        mediaFormat.getInteger("width");
        mediaFormat.getInteger("height");
        this.openGlImageReady = false;
        this.isReadyGetNextFrame = true;
        this.sendAbort = false;
        float f = Get_Current_FPS;
        boolean z2 = false;
        boolean z3 = false;
        for (boolean z4 = true; !z2 && this.sendAbort != z4; z4 = true) {
            if (this.isPreviewMode) {
                while (!this.openGlImageReady) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception unused) {
                    }
                }
            } else {
                while (!this.isReadyGetNextFrame) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception unused2) {
                    }
                }
            }
            if (z3 || (dequeueInputBuffer = mediaCodec.dequeueInputBuffer(DEFAULT_TIMEOUT_US)) < 0) {
                z = z2;
                j = 10000;
            } else {
                int readSampleData = mediaExtractor.readSampleData(mediaCodec.getInputBuffer(dequeueInputBuffer), 0);
                if (readSampleData < 0) {
                    z = z2;
                    j = 10000;
                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                    z3 = true;
                } else {
                    z = z2;
                    j = 10000;
                    mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, mediaExtractor.getSampleTime(), 0);
                    mediaExtractor.advance();
                }
            }
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j);
            if (dequeueOutputBuffer >= 0) {
                z2 = (bufferInfo.flags & 4) != 0 ? true : z;
                if (bufferInfo.size != 0) {
                    f += 1.0f;
                    if (f >= Get_Current_FPS) {
                        f -= Get_Current_FPS;
                        Image outputImage = mediaCodec.getOutputImage(dequeueOutputBuffer);
                        int i = this.outputImageFileType;
                        if (i != -1) {
                            this.outputFrameCount++;
                            if (i == 3) {
                                android.graphics.Rect cropRect = outputImage.getCropRect();
                                this.openGlImageReady = false;
                                this.isReadyGetNextFrame = false;
                                Bitmap adjustBitmap = adjustBitmap(rawByteArray2RGBABitmap2(getDataFromImage(outputImage, 2), cropRect.width(), cropRect.height()), this.videoRotation);
                                this.videoFrameBitamp = adjustBitmap;
                                int i2 = this.selectedX;
                                int i3 = this.selectedY;
                                int i4 = this.selectWidth;
                                Bitmap createBitmap = Bitmap.createBitmap(adjustBitmap, i2, i3, i4, i4);
                                this.mBitmap = createBitmap;
                                this.mBitmap = horverImage(createBitmap, true, false);
                                runOnUiThread(new Runnable() {
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        BaseTransferActivity.this.isReadyGetNextFrame = false;
                                        int intValue = Integer.valueOf(BaseTransferActivity.this.alphaEdittext.getText().toString()).intValue();
                                        BaseTransferActivity baseTransferActivity = BaseTransferActivity.this;
                                        baseTransferActivity.mBitmap = BaseTransferActivity.getImageToChange(baseTransferActivity.mBitmap, intValue);
                                        BaseTransferActivity baseTransferActivity2 = BaseTransferActivity.this;
                                        baseTransferActivity2.mBitmap = baseTransferActivity2.zoomImg(baseTransferActivity2.mBitmap, 1024, 1024);
                                        if ((BaseTransferActivity.this.uploadType == 2) | (BaseTransferActivity.this.uploadType == 3)) {
                                            BaseTransferActivity.this.mPreviewSurfaceViewCylinder.updateTexture(BaseTransferActivity.this.mBitmap);
                                        }
                                        if ((BaseTransferActivity.this.uploadType == 5) | (BaseTransferActivity.this.uploadType == 4)) {
                                            BaseTransferActivity.this.mPreviewSurfaceViewCube.updateTexture(BaseTransferActivity.this.mBitmap);
                                        }
                                        if (BaseTransferActivity.this.isPreviewMode) {
                                            BaseTransferActivity.this.yAngle += 1.0f;
                                            if ((BaseTransferActivity.this.uploadType == 2) | (BaseTransferActivity.this.uploadType == 3)) {
                                                BaseTransferActivity.this.mPreviewSurfaceViewCylinder.rotate(BaseTransferActivity.this.xAngle, BaseTransferActivity.this.yAngle);
                                            }
                                            if ((BaseTransferActivity.this.uploadType == 5) || (BaseTransferActivity.this.uploadType == 4)) {
                                                BaseTransferActivity.this.mPreviewSurfaceViewCube.rotate(BaseTransferActivity.this.xAngle, BaseTransferActivity.this.yAngle);
                                            }
                                        }
                                    }
                                });
                            }
                        }
                        outputImage.close();
                    }
                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                }
            } else {
                z2 = z;
            }
        }
        this.openGlImageReady = true;
        this.isReadyGetNextFrame = true;
        if (this.isPreviewMode) {
            return;
        }
        this.isImageAllFramesAdded = true;
    }

    /* JADX WARN: Finally extract failed */
    public void VideoDecode() throws IOException {
        try {
            getVideoFrames(this.decoder, this.extractor, this.mediaFormat);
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

    public int getFrameTotalNum() {
        return Math.round((((float) this.mediaFormat.getLong("durationUs")) / 1000000.0f) * this.mediaFormat.getInteger("frame-rate"));
    }

    public static String getRealPathFromUri(Context context, Uri uri) {
        String filePath = "";
        String[] projection = { MediaStore.Images.Media.DATA };
        Cursor cursor = context.getContentResolver().query(uri, projection, null, null, null);
        if (cursor != null) {
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            if (cursor.moveToFirst()) {
                filePath = cursor.getString(column_index);
            }
            cursor.close();
        }
        if(filePath == null || filePath.isEmpty()){
            filePath = uri.getPath();
        }
        return filePath;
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

    public void setDecoderParams(String outputStr, Uri uri, int i) throws IOException {
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalArgumentException("only support FILE_TypeI420 and FILE_TypeNV21 and FILE_TypeJPEG");
        }
        String filePath = getActualVideoFilePath(uri);
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("mp4 file do not exist");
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
        showSupportedColorFormat(createDecoderByType.getCodecInfo().getCapabilitiesForType(string));
        if (isColorFormatSupported(decodeColorFormat, this.decoder.getCodecInfo().getCapabilitiesForType(string))) {
            this.mediaFormat.setInteger("color-format", decodeColorFormat);
        }
    }

    public void startPreview3D() {
        if (this.videoPath.length() == 0) {
            this.startRotate = true;
            init3DVideo();
            return;
        }
        this.startRotate = true;
        init3DVideo();
        this.isGetFirstFrame = true;
        this.startRotate = false;
        this.isPreviewMode = true;
        new Thread(new Runnable() {
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BaseTransferActivity.this.startRotate = false;
                    BaseTransferActivity baseTransferActivity = BaseTransferActivity.this;
                    baseTransferActivity.setDecoderParams("", Uri.parse(baseTransferActivity.videoPath), 3);
                    BaseTransferActivity.this.VideoDecode();
                } catch (IOException unused) {
                }
            }
        }).start();
    }

    private void startTransferAudiofile() {
        MediaExtractor mediaExtractor = new MediaExtractor();
        String filePath = getAudioFilePath(Uri.parse(this.audioFilePath));
        this.channelcount = 2;
        boolean z = true;
        int i = 0;
        try {
            mediaExtractor.setDataSource(filePath);
            int i2 = 0;
            while (true) {
                if (i2 >= mediaExtractor.getTrackCount()) {
                    z = false;
                    break;
                }
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i2);
                if (trackFormat.getString("mime").startsWith("audio/")) {
                } else {
                    i2++;
                }
            }
        } catch (IOException e) {
            z = false;
            e.printStackTrace();
        }
        if (!(this.Send_Audio_Flag & z)) {
            new AudioFromVideo(filePath, getStorePath() + "/audio.pcm", this, i).start();
            return;
        }
    }

    public String getAudioFilePath(Uri uri) {
        String[] projection = {MediaStore.Audio.Media.DATA};
        Cursor cursor = this.getContentResolver().query(uri, projection, null, null, null);
        int column_index = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DATA);
        cursor.moveToFirst();
        String filePath = cursor.getString(column_index);
        cursor.close();
        return filePath;
    }

    public String getStorePath() {
        File externalFilesDir = getExternalFilesDir(null);
        do {
            Objects.requireNonNull(externalFilesDir);
            externalFilesDir = externalFilesDir.getParentFile();
            Objects.requireNonNull(externalFilesDir);
        } while (externalFilesDir.getAbsolutePath().contains("/Android"));
        Objects.requireNonNull(externalFilesDir);
        return externalFilesDir.getAbsolutePath();
    }

    public void sendAudioFileThroughSocket() {
        this.uploadDataArray.clear();
        this.audioFilePath = "";
        this.isSendFileData = true;
        this.uploadType = -1;
        this.isImageAllFramesAdded = true;
        List<byte[]> list = this.uploadDataArray;
        list.add(readFileToByteArray(getStorePath() + "/audio.mp3"));
        this.filename = this.filename.replace(".bin", ".ANA");
        this.socket = null;
        initSocket();
    }

    private byte[] readFileToByteArray(String str) {
        File file = new File(str);
        if (file.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                if (fileInputStream.getChannel().size() == 0) {
                    return null;
                }
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return bArr;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return null;
            } catch (IOException e2) {
                e2.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public void writeMp3() {
        try {
            FileInputStream fileInputStream = new FileInputStream(getStorePath() + "/audio.pcm");
            FileOutputStream fileOutputStream = new FileOutputStream(getStorePath() + "/audionew.pcm");
            byte[] bArr = new byte[1024];
            byte[] bArr2 = new byte[512];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 <= read - 4; i3 += 4) {
                    bArr2[i2] = bArr[i3];
                    int i4 = i2 + 1;
                    bArr2[i4] = bArr[i3 + 1];
                    i2 = i4 + 1;
                    i += 2;
                }
                fileOutputStream.write(bArr2, 0, i);
            }
            fileInputStream.close();
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        LameUtil.pcm2mp3withParm(getStorePath() + (this.channelcount != 1 ? "/audionew.pcm" : "/audio.pcm"), false, getStorePath() + "/audio.mp3", 1, this.audioSampleRate, this.bitRate, 5);
        sendAudioFileThroughSocket();
    }
}

class FileHelper {

    public static void writeBytesToExternalStorage(byte[] bytes) {
        if (isExternalStorageWritable()) {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "imgFile.bin");
            FileOutputStream fos = null;
            try {
                fos = new FileOutputStream(file);
                fos.write(bytes);
                fos.close();
                System.out.println("File saved successfully to: " + file.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                if (fos != null) {
                    try {
                        fos.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        } else {
            System.out.println("External storage is not writable.");
        }
    }

    private static boolean isExternalStorageWritable() {
        String state = Environment.getExternalStorageState();
        return Environment.MEDIA_MOUNTED.equals(state);
    }
}
