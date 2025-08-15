package com.machete.circle3d;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.machete.circle3d.Utily.ImageBinder;
import com.machete.circle3d.Utily.SoftKeyBoardListener;
import com.machete.circle3d.Utily.fontmanager.FontManager;
import com.machete.circle3d.Utily.fontmanager.RTTypeface;
import com.machete.circle3d.Utily.opengl.CylinderSurfaceView;
import com.shehuan.niv.NiceImageView;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import org.opencv.videoio.Videoio;

public class ThreedImageActivity extends BaseTransferActivity {
    private static final int REQUEST_MEDIA_PROJECTION = 10086;
    private final Pattern FilePattern = Pattern.compile("[\\\\/:*?\"<>|]");
    private LinearLayout GlLayout;
    private ArrayAdapter<String> adapter;
    private AlertDialog alertDialogFavList;
    /* access modifiers changed from: private */
    public SeekBar alpahSeekbar;
    private TextView alpahTextview;
    /* access modifiers changed from: private */
    public SeekBar angleSeekbar;

    /* renamed from: b */
    private int f125b;
    Handler backgroundHandler;
    /* access modifiers changed from: private */
    public Button blackButton;
    private int brightness;
    private NiceImageView circleBitmap;
    private TextView contentTextView;
    private final int coverFaceHeight = 0;
    private final int coverFaceY = 0;
    /* access modifiers changed from: private */
    public EditText durationEdittext;
    private TextView durationTextview;
    private final ExecutorService executorPools = Executors.newCachedThreadPool();
    private final List<String> favLists = new ArrayList();
    private FileChannel fc_out;
    private String fileName;
    private Button fontButton;
    private final int fontCount = 0;
    private SortedSet<RTTypeface> fontList;
    private EditText fontTextLabel;
    private TextView fontTextview;

    /* renamed from: g */
    private int f126g;
    private ImageView img;
    private final boolean isCoverFace = false;
    /* access modifiers changed from: private */
    public boolean isDealingAlpha = false;
    private final boolean isNeedUpdateAlpah = false;
    private final boolean isReadyUPloadVideoFrame = false;
    private int lastX;
    private int lastY;
    private Context mContext;
    private FontManager mFontManager;
    private float[] mHsb2rgb;
    /* access modifiers changed from: private */
    public MediaProjection mMediaProjection;
    private MediaProjectionManager mMediaProjectionManager;
    /* access modifiers changed from: private */
    public ViewGroup.LayoutParams mParam;
    private ProgressBar mProgressbar;
    private FramexMsgReceiver mReceiever;
    /* access modifiers changed from: private */
    public Button normalButton;
    private TextView pitchAngleTextview;
    private ImageView pointView;
    private Button previewButton;

    /* renamed from: r */
    private int f127r;
    private TextView recommendTextview;
    /* access modifiers changed from: private */
    public int screenHeight;
    private int singleFingerCount;
    private Bitmap snapshotBitmap;
    private int sphereRadius = 1024;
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
    private Bitmap videoFrameBitamp;
    private final double widthRate = 1.8849539999999998d;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.activity_three_image);
        Intent serviceIntent = new Intent(this, MediaProjectionService.class);
        startForegroundService(serviceIntent);
        this.requestAcquireScreen = false;
        getWindow().setFlags(128, 128);
        this.borderView = findViewById(R.id.Borderview);
        SoftKeyBoardListener.setListener(getWindow().getDecorView(), new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() {
            public void keyBoardShow(int i) {
                ThreedImageActivity.this.uploadButton.setVisibility(View.INVISIBLE);
            }

            public void keyBoardHide(int i) {
                ThreedImageActivity.this.uploadButton.setVisibility(View.VISIBLE);
                ThreedImageActivity.this.init3DVideo();
            }
        });
        TextView textView = (TextView) findViewById(R.id.textViewButtonDescription);
        this.recommendTextview = textView;
        textView.setText(getString(R.string.recommend));
        Button button = (Button) findViewById(R.id.buttonNormal);
        this.normalButton = button;
        button.setText(getString(R.string.normalvideo));
        this.normalButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreedImageActivity.this.angleSeekbar.setProgress(34);
                ThreedImageActivity.this.alpahSeekbar.setProgress(0);
                ThreedImageActivity.this.angleEdittext.setText("34");
                ThreedImageActivity.this.alphaEdittext.setText("0");
                if (ThreedImageActivity.this.videoPath.length() == 0) {
                    ThreedImageActivity.this.adjustAlpha();
                }
            }
        });
        Button button2 = (Button) findViewById(R.id.buttonBlackbackground);
        this.blackButton = button2;
        button2.setText(getString(R.string.blackvideo));
        this.blackButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreedImageActivity.this.angleSeekbar.setProgress(55);
                ThreedImageActivity.this.alpahSeekbar.setProgress(10);
                ThreedImageActivity.this.angleEdittext.setText("55");
                ThreedImageActivity.this.alphaEdittext.setText("10");
                if (ThreedImageActivity.this.videoPath.length() == 0) {
                    ThreedImageActivity.this.adjustAlpha();
                }
            }
        });
        this.durationTextview = (TextView) findViewById(R.id.textViewDuration);
        this.durationEdittext = (EditText) findViewById(R.id.editTextDuration);
        this.angleSeekbar = (SeekBar) findViewById(R.id.angleSeekbar);
        this.alpahSeekbar = (SeekBar) findViewById(R.id.alpahSeekbar);
        this.durationTextview.setText(getString(R.string.duration));
        this.durationEdittext.setText("10");
        this.videoPath = getIntent().getStringExtra("videoPath");
        this.audioFilePath = this.videoPath;
        if (this.videoPath.length() > 0) {
            this.mBitmap = Bitmap.createBitmap(Videoio.CAP_PVAPI, Videoio.CAP_PVAPI, Bitmap.Config.ARGB_8888);
            this.videoRotation = getIntent().getIntExtra("videoRotation", 90);
            this.selectedX = getIntent().getIntExtra("selectedRectX", 100);
            this.selectedY = getIntent().getIntExtra("selectedRectY", 100);
            this.selectWidth = getIntent().getIntExtra("selectedRectWidth", 100);
            this.filename = getIntent().getStringExtra("photo_name");
            try {
                setDecoderParams("", Uri.parse(this.videoPath), 3);
            } catch (IOException unused) {
            }
            float f = (float) (this.mediaFormat.getLong("durationUs") / 1000000);
            this.FPS = ((float) getFrameTotalNum()) / f;
            this.durationEdittext.setText(String.valueOf((int) (((double) f) + 0.5d)));
            this.durationEdittext.setVisibility(View.INVISIBLE);
            this.durationTextview.setVisibility(View.INVISIBLE);
            this.uploadType = 3;
        } else {
            this.mBitmap = ((ImageBinder) getIntent().getExtras().getBinder("bitmap")).getBitmap();
            this.mBitmap = horverImage(this.mBitmap, true, false);
            this.filename = getIntent().getStringExtra("photo_name");
            this.uploadType = 2;
        }
        ImageView imageView = (ImageView) findViewById(R.id.img);
        this.img = imageView;
        imageView.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreedImageActivity.this.finish();
            }
        });
        this.topLayout = (ConstraintLayout) findViewById(R.id.toplayout);
        this.GlLayout = (LinearLayout) findViewById(R.id.gl_lay);
        this.mFontManager = new FontManager();
        SortedSet<RTTypeface> fonts = FontManager.getFonts(this);
        this.fontList = fonts;
        this.favLists.clear();
        for (RTTypeface rTTypeface : fonts) {
            this.favLists.add(rTTypeface.getName());
            this.typeFaceList.add(rTTypeface);
        }
        this.mContext = this;
        this.titleTextview = (TextView) findViewById(R.id.titleTextview);
        this.previewButton = (Button) findViewById(R.id.buttonPreview);
        this.uploadButton = (Button) findViewById(R.id.buttonUpload);
        this.fontButton = (Button) findViewById(R.id.buttonChooseFont);
        this.pitchAngleTextview = (TextView) findViewById(R.id.textViewBig);
        TextView textView2 = (TextView) findViewById(R.id.textViewSmall);
        this.alpahTextview = textView2;
        textView2.setVisibility(View.VISIBLE);
        this.pitchAngleTextview.setVisibility(View.VISIBLE);
        this.pitchAngleTextview.setText(getString(R.string.pitchangle));
        this.alpahTextview.setText(getString(R.string.alphalevel));
        this.angleEdittext = (EditText) findViewById(R.id.editTextPitch);
        this.alphaEdittext = (EditText) findViewById(R.id.editTextAlpha);
        this.uploadButton.setText(getString(R.string.upload));
        this.alphaEdittext.setText("0");
        this.angleEdittext.setText("34");
        this.alpahSeekbar.setProgress(0);
        this.angleSeekbar.setProgress(34);
        this.angleEdittext.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 6) {
                    if (ThreedImageActivity.this.alphaEdittext.getText().toString().length() == 0) {
                        ThreedImageActivity.this.alphaEdittext.setText("40");
                    }
                    ThreedImageActivity.this.angleSeekbar.setProgress(Integer.valueOf(ThreedImageActivity.this.angleEdittext.getText().toString()).intValue());
                }
                return false;
            }
        });
        this.alphaEdittext.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 6) {
                    if (ThreedImageActivity.this.alphaEdittext.getText().toString().length() == 0) {
                        ThreedImageActivity.this.alphaEdittext.setText("10");
                    }
                    ThreedImageActivity threedImageActivity = ThreedImageActivity.this;
                    ThreedImageActivity.this.alpahSeekbar.setProgress(Integer.valueOf(threedImageActivity.isNumeric(threedImageActivity.alphaEdittext.getText().toString())).intValue());
                }
                return false;
            }
        });
        this.alpahSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                ThreedImageActivity.this.alphaEdittext.setText(String.valueOf(i));
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                if (ThreedImageActivity.this.videoPath.length() == 0) {
                    ThreedImageActivity.this.adjustAlpha();
                }
            }
        });
        this.angleSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                ThreedImageActivity.this.angleEdittext.setText(String.valueOf(i));
                ThreedImageActivity.this.mPreviewSurfaceViewCylinder.updateAngle(i);
            }
        });

        this.uploadButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreedImageActivity threedImageActivity = ThreedImageActivity.this;
                ViewGroup.LayoutParams unused = threedImageActivity.topLayoutParam = threedImageActivity.topLayout.getLayoutParams();
                ThreedImageActivity threedImageActivity2 = ThreedImageActivity.this;
                threedImageActivity2.duration = Integer.valueOf(threedImageActivity2.durationEdittext.getText().toString()).intValue();
                ThreedImageActivity.this.isDetectBorder = false;
                ThreedImageActivity.this.borderView.setVisibility(View.VISIBLE);
                int i = ThreedImageActivity.this.duration;
                int i2 = ThreedImageActivity.this.duration;
                ThreedImageActivity.this.alpahSeekbar.setEnabled(false);
                ThreedImageActivity.this.angleSeekbar.setEnabled(false);
                ThreedImageActivity.this.angleEdittext.setEnabled(false);
                ThreedImageActivity.this.alphaEdittext.setEnabled(false);
                ThreedImageActivity.this.normalButton.setEnabled(false);
                ThreedImageActivity.this.blackButton.setEnabled(false);
                ThreedImageActivity.this.durationEdittext.setEnabled(false);
                if (ThreedImageActivity.this.videoPath.length() == 0) {
                    ThreedImageActivity.this.startRotate = false;
                    ThreedImageActivity.this.init3DVideo();
                    ThreedImageActivity threedImageActivity3 = ThreedImageActivity.this;
                    threedImageActivity3.sphereRAdius = threedImageActivity3.getWindowManager().getDefaultDisplay().getWidth();
                    ThreedImageActivity.this.requestRecordScreenPermission();
                    return;
                }
                ThreedImageActivity.this.sendAbort = true;
                ThreedImageActivity.this.startRotate = false;
                ThreedImageActivity.this.outputFrameCount = 0;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                    public void run() {
                        ThreedImageActivity.this.sphereRAdius = ThreedImageActivity.this.getWindowManager().getDefaultDisplay().getWidth();
                        ThreedImageActivity.this.requestRecordScreenPermission();
                    }
                }, 2000);
            }
        });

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

        if (this.videoPath.length() > 0) {
            this.titleTextview.setText(getString(R.string.video3d));
        } else {
            this.titleTextview.setText(getString(R.string.image3d));
        }
        this.currentColorMode = getIntent().getIntExtra("currentColorMode", 0);

        startPreview3D();

        final ProgressDialog dialog = ProgressDialog.show(this, "", "Creating 3D Image.Please wait....", true);
        final Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                if (mPreviewSurfaceViewCylinder != null ) {
                    if (ThreedImageActivity.this.startRotate) {
                        ThreedImageActivity.this.mPreviewSurfaceViewCylinder.rotate(ThreedImageActivity.this.xAngle, ThreedImageActivity.this.yAngle);
                        ThreedImageActivity.this.yAngle += 3.0f;
                        if (ThreedImageActivity.this.yAngle > 360.0f) {
                            ThreedImageActivity.this.yAngle -= 360.0f;
                        }
                    }
                    dialog.dismiss();
                    handler.postDelayed(this, 100);
                } else {
                    handler.postDelayed(this, 100);
                }
            }
        }, 100);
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
            new Thread(
                    new Runnable() {
                        @Override
                        public void run() {
                            ThreedImageActivity.this.durationEdittext.setEnabled(false);
                            int[] iArr = new int[2];
                            ThreedImageActivity.this.mPreviewSurfaceViewCylinder.getLocationOnScreen(iArr);
                            ThreedImageActivity threedImageActivity = ThreedImageActivity.this;
                            threedImageActivity.sphereWidth = threedImageActivity.mPreviewSurfaceViewCylinder.getWidth();
                            ThreedImageActivity threedImageActivity2 = ThreedImageActivity.this;
                            threedImageActivity2.sphereHeight = threedImageActivity2.mPreviewSurfaceViewCylinder.getHeight();
                            ThreedImageActivity threedImageActivity3 = ThreedImageActivity.this;
                            int unused = threedImageActivity3.screenHeight = threedImageActivity3.getWindowManager().getDefaultDisplay().getHeight();
                            int i = iArr[0];
                            ThreedImageActivity.this.sphereY = iArr[1];
                            int unused2 = ThreedImageActivity.this.textdisplayY = iArr[1];
                            ThreedImageActivity.this.recordCount = 0;
                            ThreedImageActivity.this.xAngle = 0.0f;
                            ThreedImageActivity.this.yAngle = 0.0f;
                            ThreedImageActivity.this.mPreviewSurfaceViewCylinder.rotate(ThreedImageActivity.this.xAngle, ThreedImageActivity.this.yAngle);
                            ThreedImageActivity.this.uploadButton.setEnabled(false);
                            ThreedImageActivity.this.startRotate = false;
                            DisplayMetrics displayMetrics = new DisplayMetrics();
                            ThreedImageActivity.this.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                            ThreedImageActivity.this.getWindowManager().getDefaultDisplay().getWidth();
                            ThreedImageActivity.this.getWindowManager().getDefaultDisplay().getHeight();
                            ThreedImageActivity threedImageActivity4 = ThreedImageActivity.this;
                            threedImageActivity4.mImageReader = ImageReader.newInstance(threedImageActivity4.getWindowManager().getDefaultDisplay().getWidth(), ThreedImageActivity.this.getWindowManager().getDefaultDisplay().getHeight(), 1, 3);
                            ThreedImageActivity.this.mMediaProjection.createVirtualDisplay("shot_image", ThreedImageActivity.this.getWindowManager().getDefaultDisplay().getWidth(), ThreedImageActivity.this.getWindowManager().getDefaultDisplay().getHeight(), displayMetrics.densityDpi, 16, ThreedImageActivity.this.mImageReader.getSurface(), (VirtualDisplay.Callback) null, (Handler) null);
                            ThreedImageActivity.this.setListener();
                            ThreedImageActivity.this.mConvertmat.Set_Device_Config(ThreedImageActivity.this.Device_Models);
                            ThreedImageActivity.this.mConvertmat.adjustGamma(ThreedImageActivity.this.currentColorMode);
                            ThreedImageActivity.this.frameSend = 0;
                            ThreedImageActivity.this.frameStored = 0;
                            ThreedImageActivity.this.isSendFileData = true;
                            ThreedImageActivity.this.uploadDataArray.clear();
                            ThreedImageActivity.this.initSocket();
                        }
                    }
            ).start();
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

    public void init3DVideo() {
        new Thread(new Runnable() {
            public void run() {
                sphereRadius = 1524;
                final Bitmap zoomImg = zoomImg(getImageToChange(mBitmap, Integer.parseInt(alphaEdittext.getText().toString())), 1024, 1024);
                if(mPreviewSurfaceViewCylinder != null){
                    mPreviewSurfaceViewCylinder = null;
                }
                mPreviewSurfaceViewCylinder = new CylinderSurfaceView(mContext, null, zoomImg, 255, 255, 255);
                mPreviewSurfaceViewCylinder.updateAngle(Integer.parseInt(angleEdittext.getText().toString()));
                runOnUiThread(new Runnable() {
                    public void run() {
                        GlLayout.removeAllViews();
                        GlLayout.addView(mPreviewSurfaceViewCylinder);
                        mPreviewSurfaceViewCylinder.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                            public void onGlobalLayout() {
                                mParam = mPreviewSurfaceViewCylinder.getLayoutParams();
                            }
                        });
                    }
                });
            }
        }).start();
    }
    private class FramexMsgReceiver extends BroadcastReceiver {
        private FramexMsgReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("TYPE");
                if (stringExtra.equals("commandSocketConnected")) {
                    ThreedImageActivity.this.isCommandSocketConnected = true;
                }
                if (stringExtra.equals("commandSocketDisconnected")) {
                    ThreedImageActivity.this.isCommandSocketConnected = false;
                }
                if (stringExtra.equals("drawopenglvideoframecomplete")) {
                    ThreedImageActivity.this.openGlImageReady = true;
                }
                if (stringExtra.equals("finishwriteaudiofile")) {
                    ThreedImageActivity.this.writeMp3();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void setListener() {
        this.mImageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() {
            public void onImageAvailable(final ImageReader imageReader) {
                new Thread(new Runnable() {
                    public void run() {
                        if (ThreedImageActivity.this.requestAcquireScreen) {
                            ThreedImageActivity.this.requestAcquireScreen = false;
//                            ThreedImageActivity.this.onFrameDataArrival();
                        }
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

    /* access modifiers changed from: private */
    public void adjustAlpha() {
        if (!this.isDealingAlpha) {
            final ProgressDialog dialog = ProgressDialog.show(this, "", "Updating 3D Image.Please wait....", true);
            this.normalButton.setEnabled(false);
            this.blackButton.setEnabled(false);
            this.uploadButton.setEnabled(false);
            this.alphaEdittext.setEnabled(false);
            this.alpahSeekbar.setEnabled(false);
            this.isDealingAlpha = true;
            if (this.videoPath.length() == 0) {
                new Thread(new Runnable() {
                    public void run() {
                        final Bitmap zoomImg = ThreedImageActivity.this.zoomImg(BaseTransferActivity.getImageToChange(ThreedImageActivity.this.mBitmap, ThreedImageActivity.this.alpahSeekbar.getProgress()), 1024, 1024);
                        boolean unused = ThreedImageActivity.this.isDealingAlpha = false;
                        ThreedImageActivity.this.runOnUiThread(new Runnable() {
                            public void run() {
                                ThreedImageActivity.this.mPreviewSurfaceViewCylinder.updateTexture(zoomImg);
                                ThreedImageActivity.this.normalButton.setEnabled(true);
                                ThreedImageActivity.this.blackButton.setEnabled(true);
                                ThreedImageActivity.this.uploadButton.setEnabled(true);
                                ThreedImageActivity.this.alphaEdittext.setEnabled(true);
                                ThreedImageActivity.this.alpahSeekbar.setEnabled(true);
                                dialog.dismiss();
                            }
                        });
                    }
                }).start();
            }
        }
    }
}
