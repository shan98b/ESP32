package com.machete.circle3d;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.opengl.GLES10;
import android.opengl.GLException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.machete.circle3d.Utily.AngleUtil;
import com.machete.circle3d.Utily.SoftKeyBoardListener;
import com.machete.circle3d.Utily.fontmanager.FontManager;
import com.machete.circle3d.Utily.fontmanager.RTTypeface;
import com.machete.circle3d.Utily.opengl.MyGLSurfaceView;
import com.shehuan.niv.NiceImageView;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.regex.Pattern;
import javax.microedition.khronos.opengles.GL10;

public class ThreeDTextActivity extends BaseTransferActivity {
    public static final int REQUEST_MEDIA_PROJECTION = 10086;
    private final Pattern FilePattern = Pattern.compile("[\\\\/:*?\"<>|]");
    private LinearLayout GlLayout;
    private ArrayAdapter<String> adapter;
    /* access modifiers changed from: private */
    public AlertDialog alertDialogFavList;
    /* access modifiers changed from: private */

    /* renamed from: b */
    public int f119b;
    Handler backgroundHandler;
    private TextView bigFontTextview;
    private int brightness;
    /* access modifiers changed from: private */
    public NiceImageView circleBitmap;
    private TextView contentTextView;
    /* access modifiers changed from: private */
    public EditText durationEdittext;
    private TextView durationTextview;
    /* access modifiers changed from: private */
    public List<String> favLists = new ArrayList();
    private Button fontButton;
    /* access modifiers changed from: private */
    public int fontCount = 0;
    private SortedSet<RTTypeface> fontList;
    /* access modifiers changed from: private */
    public EditText fontTextLabel;
    private TextView fontTextview;
    /* access modifiers changed from: private */
    public EditText fontsizeLabel;
    /* access modifiers changed from: private */

    /* renamed from: g */
    public int f120g;
    private ImageView img;
    private boolean initSend;
    /* access modifiers changed from: private */
    public int lastX;
    /* access modifiers changed from: private */
    public int lastY;
    private Context mContext;
    private FontManager mFontManager;
    /* access modifiers changed from: private */
    public GestureDetector mGestureDetector;
    /* access modifiers changed from: private */
    public float[] mHsb2rgb;
    /* access modifiers changed from: private */
    public MediaProjection mMediaProjection;
    private MediaProjectionManager mMediaProjectionManager;
    private ViewGroup.LayoutParams mParam;
    private ProgressBar mProgressbar;
    private FramexMsgReceiver mReceiever;
    /* access modifiers changed from: private */
    public ImageView pointView;
    /* access modifiers changed from: private */
    public Button previewButton;
    private ImageView previewImageview;
    /* access modifiers changed from: private */

    /* renamed from: r */
    public int f121r;
    /* access modifiers changed from: private */
    public int screenHeight;
    /* access modifiers changed from: private */
    public boolean sendAbort;
    /* access modifiers changed from: private */
    public int singleFingerCount;
    /* access modifiers changed from: private */
    public EditText smallFontSizeLabel;
    private TextView smallFontTextview;
    private Bitmap snapshotBitmap;
    /* access modifiers changed from: private */
    public int sphereHeight;
    /* access modifiers changed from: private */
    public int sphereRAdius;
    private int sphereRadius = 1024;
    /* access modifiers changed from: private */
    public boolean startRotate = false;
    /* access modifiers changed from: private */
    public EditText textLabel;
    private ImageView textPreviewImageview;
    /* access modifiers changed from: private */
    public int textdisplayY;
    /* access modifiers changed from: private */
    public ConstraintLayout topLayout;
    /* access modifiers changed from: private */
    public ViewGroup.LayoutParams topLayoutParam;
    private final List<RTTypeface> typeFaceList = new ArrayList();
    /* access modifiers changed from: private */
    public Button uploadButton;
    private final double widthRate = 1.8849539999999998d;

    private interface BitmapReadyCallbacks {
        void onBitmapReady(Bitmap bitmap);
    }

    public boolean getIsEmoji(char c) {
        if (c == 0 || c == 9 || c == 10 || c == 13) {
            return false;
        }
        if (c >= ' ' && c <= 55295) {
            return false;
        }
        if (c < 57344 || c > 65533) {
            return c < 0 || c > 65535;
        }
        return false;
    }

    static /* synthetic */ int access$1108(ThreeDTextActivity threeDTextActivity) {
        int i = threeDTextActivity.singleFingerCount;
        threeDTextActivity.singleFingerCount = i + 1;
        return i;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.activity_three_d_text);
        Intent serviceIntent = new Intent(this, MediaProjectionService.class);
        startForegroundService(serviceIntent);
        ImageView imageView = (ImageView) findViewById(R.id.imageViewPreview);
        this.previewImageview = imageView;
        imageView.setVisibility(View.INVISIBLE);
        this.borderView = findViewById(R.id.Borderview);
        getWindow().setFlags(128, 128);
        SoftKeyBoardListener.setListener(getWindow().getDecorView(), new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() {
            public void keyBoardShow(int i) {
                ThreeDTextActivity.this.uploadButton.setVisibility(View.INVISIBLE);
            }

            public void keyBoardHide(int i) {
                ThreeDTextActivity.this.uploadButton.setVisibility(View.VISIBLE);
                ThreeDTextActivity.this.previewVideo();
            }
        });
        ImageView imageView2 = (ImageView) findViewById(R.id.img);
        this.img = imageView2;
        imageView2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreeDTextActivity.this.finish();
            }
        });
        this.topLayout = (ConstraintLayout) findViewById(R.id.toplayout);
        this.GlLayout = (LinearLayout) findViewById(R.id.gl_lay);
        this.textLabel = (EditText) findViewById(R.id.editTextName);
        this.durationTextview = (TextView) findViewById(R.id.textViewDuration);
        this.durationEdittext = (EditText) findViewById(R.id.editTextDuration);
        this.durationTextview.setText(getString(R.string.duration));
        this.durationEdittext.setText("10");
        this.textLabel.setText("Showcase Holograms");
        this.mFontManager = new FontManager();
        SortedSet<RTTypeface> fonts = FontManager.getFonts(this);
        this.fontList = fonts;
        this.favLists.clear();
        for (RTTypeface rTTypeface : fonts) {
            this.favLists.add(rTTypeface.getName());
            this.typeFaceList.add(rTTypeface);
        }
        this.mContext = this;
        this.f121r = 0;
        this.f120g = 255;
        this.f119b = 242;
        this.titleTextview = (TextView) findViewById(R.id.titleTextview);
        this.previewButton = (Button) findViewById(R.id.buttonPreview);
        this.uploadButton = (Button) findViewById(R.id.buttonUpload);
        this.fontButton = (Button) findViewById(R.id.buttonChooseFont);
        this.fontsizeLabel = (EditText) findViewById(R.id.editTextFontSize);
        this.fontTextLabel = (EditText) findViewById(R.id.editTextFontName);
        this.bigFontTextview = (TextView) findViewById(R.id.textViewBig);
        this.smallFontTextview = (TextView) findViewById(R.id.textViewSmall);
        this.contentTextView = (TextView) findViewById(R.id.textViewTextcontent);
        this.bigFontTextview.setText(getString(R.string.bigfont));
        this.smallFontTextview.setText(getString(R.string.smallfont));
        this.contentTextView.setText(getString(R.string.content3d));
        TextView textView = (TextView) findViewById(R.id.textViewFont);
        this.fontTextview = textView;
        textView.setText(getString(R.string.font));
        this.uploadButton.setText(getString(R.string.upload));
        this.previewButton.setText(getString(R.string.preview));
        this.fontTextLabel.setEnabled(false);
        this.fontTextLabel.setText(this.favLists.get(2));
        this.fontTextLabel.setText("Dancing Script Bold");
        for (int i = 0; i < this.favLists.size(); i++) {
            if (this.favLists.get(i).equals("Dancing Script Bold")) {
                this.fontCount = i;
            }
        }
        this.fontsizeLabel.setText("100");
        EditText editText = (EditText) findViewById(R.id.editTextPitch);
        this.smallFontSizeLabel = editText;
        editText.setText("40");
        this.mGestureDetector = new GestureDetector(new gestureListener());
        this.previewButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreeDTextActivity threeDTextActivity = ThreeDTextActivity.this;
                ViewGroup.LayoutParams unused = threeDTextActivity.topLayoutParam = threeDTextActivity.topLayout.getLayoutParams();
                ThreeDTextActivity.this.previewVideo();
            }
        });
        previewVideo();
        this.fontButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreeDTextActivity.this.showFontList();
            }
        });
        this.uploadButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreeDTextActivity threeDTextActivity = ThreeDTextActivity.this;
                ViewGroup.LayoutParams unused = threeDTextActivity.topLayoutParam = threeDTextActivity.topLayout.getLayoutParams();
                ThreeDTextActivity.this.isDetectBorder = false;
                ThreeDTextActivity.this.borderView.setVisibility(View.VISIBLE);
                ThreeDTextActivity threeDTextActivity2 = ThreeDTextActivity.this;
                threeDTextActivity2.duration = Integer.valueOf(threeDTextActivity2.durationEdittext.getText().toString()).intValue();
                boolean z = true;
                boolean z2 = ThreeDTextActivity.this.duration < 5;
                if (ThreeDTextActivity.this.duration <= 30) {
                    z = false;
                }
                if (z2 || z) {
                    ThreeDTextActivity.this.runOnUiThread(new Runnable() {
                        public void run() {
                            Toast.makeText(ThreeDTextActivity.this.getBaseContext(), ThreeDTextActivity.this.getString(R.string.durationerror), Toast.LENGTH_LONG).show();
                        }
                    });
                    return;
                }
                ThreeDTextActivity.this.previewVideo();
                boolean unused2 = ThreeDTextActivity.this.startRotate = false;
                ThreeDTextActivity threeDTextActivity3 = ThreeDTextActivity.this;
                int unused3 = threeDTextActivity3.sphereRAdius = threeDTextActivity3.getWindowManager().getDefaultDisplay().getWidth();
                ThreeDTextActivity.this.requestRecordScreenPermission();
            }
        });
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                if (ThreeDTextActivity.this.startRotate) {
                    ThreeDTextActivity.this.mPreviewSurfaceView.rotate(ThreeDTextActivity.this.xAngle, ThreeDTextActivity.this.yAngle);
                    ThreeDTextActivity.this.yAngle -= 3.0f;
                    if (ThreeDTextActivity.this.yAngle < 0.0f) {
                        ThreeDTextActivity.this.yAngle = 360.0f;
                    }
                }
                handler.postDelayed(this, 83);
            }
        }, 0);
        this.mReceiever = new FramexMsgReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("cn.com.SendToThreeDTextActivity");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(this.mReceiever, intentFilter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(this.mReceiever, intentFilter);
        }
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        this.mMediaProjectionManager = (MediaProjectionManager) this.getSystemService(Context.MEDIA_PROJECTION_SERVICE);
        this.titleTextview.setText(getString(R.string.text3d));
        this.currentColorMode = 2;
        this.isImageAllFramesAdded = false;
        this.uploadType = 6;
        this.isPreviewMode = false;
        this.circleBitmap = (NiceImageView) findViewById(R.id.imageViewCirclebitmap);
        this.mGestureDetector = new GestureDetector(new gestureListener());
        this.circleBitmap.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (ThreeDTextActivity.this.isPreviewMode) {
                    Boolean bool = Boolean.TRUE;
                    return true;
                } else if (motionEvent.getPointerCount() == 1) {
                    ThreeDTextActivity.access$1108(ThreeDTextActivity.this);
                    if (ThreeDTextActivity.this.singleFingerCount > 2) {
                        ThreeDTextActivity.this.mGestureDetector.onTouchEvent(motionEvent);
                    }
                    return true;
                } else {
                    int unused = ThreeDTextActivity.this.singleFingerCount = 0;
                    Boolean bool2 = Boolean.TRUE;
                    return true;
                }
            }
        });
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == REQUEST_MEDIA_PROJECTION && i2 == 0) {
            finish();
        }
        if (i == REQUEST_MEDIA_PROJECTION && i2 == -1) {
            this.uploadButton.setEnabled(false);
            this.mMediaProjection = this.mMediaProjectionManager.getMediaProjection(i2, intent);
            this.img.setEnabled(false);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                @SuppressLint("WrongConstant")
                public void run() {
                    ThreeDTextActivity.this.fontTextLabel.setEnabled(false);
                    ThreeDTextActivity.this.textLabel.setEnabled(false);
                    ThreeDTextActivity.this.fontsizeLabel.setEnabled(false);
                    ThreeDTextActivity.this.smallFontSizeLabel.setEnabled(false);
                    ThreeDTextActivity.this.durationEdittext.setEnabled(false);
                    int[] iArr = new int[2];
                    ThreeDTextActivity.this.mPreviewSurfaceView.getLocationOnScreen(iArr);
                    ThreeDTextActivity threeDTextActivity = ThreeDTextActivity.this;
                    threeDTextActivity.sphereWidth = threeDTextActivity.mPreviewSurfaceView.getWidth();
                    ThreeDTextActivity threeDTextActivity2 = ThreeDTextActivity.this;
                    int unused = threeDTextActivity2.sphereHeight = threeDTextActivity2.mPreviewSurfaceView.getHeight();
                    ThreeDTextActivity threeDTextActivity3 = ThreeDTextActivity.this;
                    int unused2 = threeDTextActivity3.screenHeight = threeDTextActivity3.getWindowManager().getDefaultDisplay().getHeight();
                    int i = iArr[0];
                    ThreeDTextActivity.this.sphereY = iArr[1];
                    ThreeDTextActivity.this.previewButton.getLocationOnScreen(iArr);
                    int unused3 = ThreeDTextActivity.this.textdisplayY = iArr[1];
                    ThreeDTextActivity.this.recordCount = 0;
                    ThreeDTextActivity.this.xAngle = 0.0f;
                    ThreeDTextActivity.this.yAngle = 0.0f;
                    ThreeDTextActivity.this.mPreviewSurfaceView.rotate(ThreeDTextActivity.this.xAngle, ThreeDTextActivity.this.yAngle);
                    ThreeDTextActivity threeDTextActivity4 = ThreeDTextActivity.this;
                    threeDTextActivity4.filename = threeDTextActivity4.textLabel.getText().toString();
                    if (ThreeDTextActivity.this.filename.length() == 0) {
                        ThreeDTextActivity.this.filename = "1";
                    }
                    ThreeDTextActivity threeDTextActivity5 = ThreeDTextActivity.this;
                    threeDTextActivity5.filename = threeDTextActivity5.filenameFilter(threeDTextActivity5.filename);
                    ThreeDTextActivity threeDTextActivity6 = ThreeDTextActivity.this;
                    threeDTextActivity6.filename = ThreeDTextActivity.this.filename + ".bin";
                    ThreeDTextActivity.this.uploadButton.setEnabled(false);
                    ThreeDTextActivity.this.previewButton.setEnabled(false);
                    boolean unused4 = ThreeDTextActivity.this.startRotate = false;
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    ThreeDTextActivity.this.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                    ThreeDTextActivity.this.getWindowManager().getDefaultDisplay().getWidth();
                    ThreeDTextActivity.this.getWindowManager().getDefaultDisplay().getHeight();
                    ThreeDTextActivity threeDTextActivity7 = ThreeDTextActivity.this;
                    threeDTextActivity7.mImageReader = ImageReader.newInstance(threeDTextActivity7.getWindowManager().getDefaultDisplay().getWidth(), ThreeDTextActivity.this.getWindowManager().getDefaultDisplay().getHeight(), 1, 3);
                    ThreeDTextActivity.this.mMediaProjection.createVirtualDisplay("shot_image", ThreeDTextActivity.this.getWindowManager().getDefaultDisplay().getWidth(), ThreeDTextActivity.this.getWindowManager().getDefaultDisplay().getHeight(), displayMetrics.densityDpi, 16, ThreeDTextActivity.this.mImageReader.getSurface(), (VirtualDisplay.Callback) null, (Handler) null);
                    ThreeDTextActivity.this.setListener();
                    boolean unused5 = ThreeDTextActivity.this.sendAbort = true;
                    ThreeDTextActivity.this.mConvertmat.Set_Device_Config(ThreeDTextActivity.this.Device_Models);
                    ThreeDTextActivity.this.mConvertmat.adjustGamma(ThreeDTextActivity.this.currentColorMode);
                    ThreeDTextActivity.this.isSendFileData = true;
                    ThreeDTextActivity.this.frameSend = 0;
                    ThreeDTextActivity.this.frameStored = 0;
                    ThreeDTextActivity.this.uploadDataArray.clear();
                    ThreeDTextActivity.this.initSocket();
                }
            }, 3000);
        }
    }

    private Handler getBackgroundHandler() {
        if (this.backgroundHandler == null) {
            HandlerThread handlerThread = new HandlerThread("catwindow", 10);
            handlerThread.start();
            this.backgroundHandler = new Handler(handlerThread.getLooper());
        }
        return this.backgroundHandler;
    }

    public void onDestroy() {
        unregisterReceiver(this.mReceiever);
        super.onDestroy();
        Intent serviceIntent = new Intent(this, MediaProjectionService.class);
        stopService(serviceIntent);
    }

    /* access modifiers changed from: private */
    public void previewVideo() {
        this.GlLayout.removeAllViews();
        Bitmap copy = BitmapFactory.decodeResource(getResources(), R.drawable.emptytexture).copy(Bitmap.Config.ARGB_8888, true);
        this.sphereRadius = 1524;
        this.mPreviewSurfaceView = new MyGLSurfaceView(this.mContext, (AttributeSet) null, setTextToImg(this.textLabel.getText().toString(), zoomImg(copy, (int) (this.widthRate * ((double) 1524)), 1524)), 255, 255, 255);
        this.startRotate = true;
        this.GlLayout.addView(this.mPreviewSurfaceView);
    }

    private Bitmap setTextToImg(String str, Bitmap bitmap) {
        int i;
        int i2;
        int i3;
        int i4;
        String str2 = str;
        int intValue = Integer.valueOf(this.fontsizeLabel.getText().toString()).intValue();
        int intValue2 = Integer.valueOf(this.smallFontSizeLabel.getText().toString()).intValue();
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setTextSize((float) intValue);
        paint.setFakeBoldText(true);
        paint.setStrokeWidth(5.0f);
        int i5 = 0;
        Typeface.create(this.fontTextLabel.getText().toString(), Typeface.NORMAL);
        Typeface typeface = this.typeFaceList.get(this.fontCount).getTypeface();
        paint.setTypeface(typeface);
        paint2.setTypeface(typeface);
        paint2.setAntiAlias(true);
        paint2.setDither(true);
        paint2.setTextSize((float) intValue2);
        paint2.setColor(Color.parseColor("#ffffff"));
        paint2.setFakeBoldText(true);
        paint2.setStrokeWidth(5.0f);
        int i6 = (int) (((double) this.sphereRadius) * this.widthRate);
        Rect rect = new Rect();
        paint.getTextBounds(str2, 0, str.length(), rect);
        int i7 = rect.right - rect.left;
        int i8 = rect.bottom - rect.top;
        Rect rect2 = new Rect();
        paint2.getTextBounds(str2, 0, str.length(), rect2);
        int i9 = rect2.right - rect2.left;
        int i10 = rect2.bottom;
        int i11 = rect2.top;
        int i12 = i9 + i7;
        int i13 = i6 / (i12 + 10);
        int i14 = (i12 + 20) * i13;
        int i15 = (int) (((double) ((float) i14)) / this.widthRate);
        this.sphereRadius = i15;
        Bitmap zoomImg = zoomImg(bitmap, i14, i15);
        Canvas canvas = new Canvas(zoomImg);
        int i16 = i8 * 2;
        int i17 = this.sphereRadius / i16;
        int i18 = 0;
        while (i18 <= i17) {
            Bitmap bitmap2 = zoomImg;
            float f = ((float) (((double) i8) * 2.5d)) / ((float) (i13 + 1));
            int i19 = 0;
            int i20 = 1;
            while (true) {
                i = i17;
                if (i19 >= i13 * 2) {
                    break;
                }
                if (i20 % 2 > 0) {
                    i3 = i13;
                    i2 = i9;
                    paint2.setColor(Color.rgb(this.f121r, this.f120g, this.f119b));
                    paint.setColor(Color.rgb(this.f121r, this.f120g, this.f119b));
                } else {
                    i3 = i13;
                    i2 = i9;
                    paint2.setColor(Color.parseColor("#ffffff"));
                    paint.setColor(Color.parseColor("#ffffff"));
                }
                i20++;
                if ((i19 + i18) % 2 > 0) {
                    canvas.drawText(str2, (float) i5, ((float) ((i18 * i16) + i8)) - (((float) (i19 / 2)) * f), paint);
                    i4 = i5 + i7;
                } else {
                    canvas.drawText(str2, (float) i5, ((float) ((i18 * i16) + i8)) - (((float) (i19 / 2)) * f), paint2);
                    i4 = i5 + i2;
                }
                i5 = i4 + 10;
                i19++;
                i17 = i;
                i13 = i3;
                i9 = i2;
            }
            int i21 = i13;
            int i22 = i9;
            i18++;
            zoomImg = bitmap2;
            i17 = i;
            i5 = 0;
        }
        return zoomImg;
    }

    private class gestureListener implements GestureDetector.OnGestureListener {
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return true;
        }

        public void onLongPress(MotionEvent motionEvent) {
        }

        public void onMove(MotionEvent motionEvent) {
        }

        public void onShowPress(MotionEvent motionEvent) {
        }

        private gestureListener() {
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            motionEvent.getX();
            motionEvent.getY();
            return false;
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            float x = motionEvent2.getX();
            float y = motionEvent2.getY();
            int width = ThreeDTextActivity.this.circleBitmap.getWidth() / 2;
            int height = ThreeDTextActivity.this.circleBitmap.getHeight() / 2;
            float f3 = (float) height;
            float f4 = (float) width;
            Math.atan((double) ((y - f3) / (x - f4)));
            int rotationBetweenLines = AngleUtil.getRotationBetweenLines(f4, f3, x, y);
            int unused = ThreeDTextActivity.this.lastX = (int) x;
            int unused2 = ThreeDTextActivity.this.lastY = (int) y;
            if (((int) Math.sqrt(Math.pow((double) Math.abs(width - ThreeDTextActivity.this.lastX), 2.0d) + Math.pow((double) Math.abs(height - ThreeDTextActivity.this.lastY), 2.0d))) > width) {
                double radians = Math.toRadians((double) (rotationBetweenLines - 90));
                Math.cos(radians);
//                int width2 = ThreeDTextActivity.this.pointView.getWidth() / 2;
                Math.sin(radians);
//                int width3 = ThreeDTextActivity.this.pointView.getWidth() / 2;
            }
            float[] unused3 = ThreeDTextActivity.this.mHsb2rgb = ThreeDTextActivity.hsb2rgb(new float[]{(float) rotationBetweenLines, 1.0f, 1.0f});
            ThreeDTextActivity threeDTextActivity = ThreeDTextActivity.this;
            int unused4 = threeDTextActivity.f121r = (int) threeDTextActivity.mHsb2rgb[0];
            ThreeDTextActivity threeDTextActivity2 = ThreeDTextActivity.this;
            int unused5 = threeDTextActivity2.f120g = (int) threeDTextActivity2.mHsb2rgb[1];
            ThreeDTextActivity threeDTextActivity3 = ThreeDTextActivity.this;
            int unused6 = threeDTextActivity3.f119b = (int) threeDTextActivity3.mHsb2rgb[2];
            ThreeDTextActivity.this.textLabel.setTextColor(Color.rgb(ThreeDTextActivity.this.f121r, ThreeDTextActivity.this.f120g, ThreeDTextActivity.this.f119b));
            return true;
        }
    }

    public static float[] hsb2rgb(float[] fArr) {
        float[] fArr2 = new float[3];
        int i = 240;
        int i2 = 0;
        while (i2 < 3) {
            float abs = Math.abs(((fArr[0] + ((float) i)) % 360.0f) - 240.0f);
            if (abs <= 60.0f) {
                fArr2[i2] = 255.0f;
            } else if (60.0f >= abs || abs >= 120.0f) {
                fArr2[i2] = 0.0f;
            } else {
                fArr2[i2] = (1.0f - ((abs - 60.0f) / 60.0f)) * 255.0f;
            }
            i2++;
            i -= 120;
        }
        for (int i3 = 0; i3 < 3; i3++) {
            fArr2[i3] = fArr2[i3] + ((255.0f - fArr2[i3]) * (1.0f - fArr[1]));
        }
        for (int i4 = 0; i4 < 3; i4++) {
            fArr2[i4] = fArr2[i4] * fArr[2];
        }
        return fArr2;
    }

    private Bitmap createBitmapFromGLSurface(int i, int i2, int i3, int i4, GL10 gl10) throws OutOfMemoryError {
        int i5 = i3 * i4;
        int[] iArr = new int[i5];
        int[] iArr2 = new int[i5];
        IntBuffer wrap = IntBuffer.wrap(iArr);
        wrap.position(0);
        try {
            GLES10.glReadPixels(i, i2, i3, i4, 6408, 5121, wrap);
            for (int i6 = 0; i6 < i4; i6++) {
                int i7 = i6 * i3;
                int i8 = ((i4 - i6) - 1) * i3;
                for (int i9 = 0; i9 < i3; i9++) {
                    int i10 = iArr[i7 + i9];
                    iArr2[i8 + i9] = (i10 & -16711936) | ((i10 << 16) & 16711680) | ((i10 >> 16) & 255);
                }
            }
            return Bitmap.createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888);
        } catch (GLException unused) {
            this.textLabel.setText("内存溢出");
            return null;
        }
    }

    private class FramexMsgReceiver extends BroadcastReceiver {
        private FramexMsgReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("TYPE");
                if (stringExtra.equals("startVideoFrame")) {
                    ThreeDTextActivity.this.upload();
                }
                if (stringExtra.equals("commandSocketConnected")) {
                    ThreeDTextActivity.this.isCommandSocketConnected = true;
                }
                if (stringExtra.equals("commandSocketDisconnected")) {
                    ThreeDTextActivity.this.isCommandSocketConnected = false;
                }
                if (stringExtra.equals("Toast")) {
                    final String stringExtra2 = intent.getStringExtra("content");
                    ThreeDTextActivity.this.runOnUiThread(new Runnable() {
                        public void run() {
                            Toast.makeText(ThreeDTextActivity.this.getBaseContext(), stringExtra2, Toast.LENGTH_LONG).show();
                        }
                    });
                    ThreeDTextActivity.this.finish();
                }
            }
        }
    }

    public Bitmap zoomImg(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(((float) i) / ((float) width), ((float) i2) / ((float) height));
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* access modifiers changed from: private */
    public void showFontList() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.AlertDialog);
        builder.setTitle(getString(R.string.choose_font));
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(this, R.layout.music_my_favsong_layout, R.id.TimeTextview, this.favLists);
        this.adapter = arrayAdapter;
        builder.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        AlertDialog create = builder.create();
        this.alertDialogFavList = create;
        create.setOnShowListener(new DialogInterface.OnShowListener() {
            public void onShow(DialogInterface dialogInterface) {
                ThreeDTextActivity.this.alertDialogFavList.getListView().setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                        ThreeDTextActivity.this.fontTextLabel.setText((CharSequence) ThreeDTextActivity.this.favLists.get(i));
                        int unused = ThreeDTextActivity.this.fontCount = i;
                        ThreeDTextActivity.this.alertDialogFavList.dismiss();
                    }
                });
            }
        });
        this.alertDialogFavList.show();
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = this.alertDialogFavList.getWindow().getAttributes();
        attributes.y = 10;
        attributes.height = (int) (((double) defaultDisplay.getHeight()) * 0.4d);
        attributes.width = (int) (((double) defaultDisplay.getWidth()) * 0.8d);
        this.alertDialogFavList.getWindow().setAttributes(attributes);
        this.alertDialogFavList.getWindow().setBackgroundDrawableResource(R.drawable.dialogbg);
    }

    /* access modifiers changed from: private */
    public void setListener() {
        this.mImageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() {
            public void onImageAvailable(final ImageReader imageReader) {
                new Thread(new Runnable() {
                    public void run() {
//                        ThreeDTextActivity.this.onFrameDataArrival();
                    }
                }).start();
            }
        }, getBackgroundHandler());
    }

    /* access modifiers changed from: private */
    public void requestRecordScreenPermission() {
        if (this.mImageReader != null) {
            this.mImageReader.setOnImageAvailableListener((ImageReader.OnImageAvailableListener) null, (Handler) null);
        }
        startActivityForResult(((MediaProjectionManager) getSystemService(Context.MEDIA_PROJECTION_SERVICE)).createScreenCaptureIntent(), REQUEST_MEDIA_PROJECTION);
    }

    public String filenameFilter(String str) {
        String str2 = "";
        String replaceAll = this.FilePattern.matcher(str).replaceAll(str2);
        for (int i = 0; i < replaceAll.length(); i++) {
            char charAt = replaceAll.charAt(i);
            if (!getIsEmoji(charAt)) {
                str2 = str2 + charAt;
            }
        }
        return str2;
    }
}
