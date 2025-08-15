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
import com.machete.circle3d.Utily.opengl.MyCubeSurfaceView;
import com.shehuan.niv.NiceImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import org.opencv.videoio.Videoio;

public class ThreedCubeActivity extends BaseTransferActivity {
    private static final int REQUEST_MEDIA_PROJECTION = 10086;
    private LinearLayout GlLayout;
    private String INPUT_FILE_PATH;
    private String OUTPUT_FILE_PATH;
    private ArrayAdapter<String> adapter;
    private AlertDialog alertDialogFavList;
    /* access modifiers changed from: private */
    public SeekBar alpahSeekbar;
    private TextView alpahTextview;
    /* access modifiers changed from: private */
    public SeekBar angleSeekbar;

    /* renamed from: b */
    private int f122b;
    Handler backgroundHandler;
    /* access modifiers changed from: private */
    public Button blackButton;
    private int brightness;
    private NiceImageView circleBitmap;
    private TextView contentTextView;
    /* access modifiers changed from: private */
    public EditText durationEdittext;
    private TextView durationTextview;
    private final List<String> favLists = new ArrayList();
    private String fileName;
    private Button fontButton;
    private final int fontCount = 0;
    private SortedSet<RTTypeface> fontList;
    private EditText fontTextLabel;
    private TextView fontTextview;

    /* renamed from: g */
    private int f123g;
    private ImageView img;
    /* access modifiers changed from: private */
    public boolean isDealingAlpha = false;
    private final boolean isNeedUpdateAlpah = false;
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
    private final int outputImageFileType = -1;
    private TextView pitchAngleTextview;
    private ImageView pointView;
    private Button previewButton;

    /* renamed from: r */
    private int f124r;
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
    private final double widthRate = 1.8849539999999998d;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.activity_three_cube);
        Intent serviceIntent = new Intent(this, MediaProjectionService.class);
        startForegroundService(serviceIntent);
        this.requestAcquireScreen = false;
        this.borderView = findViewById(R.id.Borderview);
        getWindow().setFlags(128, 128);
        SoftKeyBoardListener.setListener(getWindow().getDecorView(), new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() {
            public void keyBoardShow(int i) {
                ThreedCubeActivity.this.uploadButton.setVisibility(View.INVISIBLE);
            }

            public void keyBoardHide(int i) {
                ThreedCubeActivity.this.uploadButton.setVisibility(View.VISIBLE);
                ThreedCubeActivity.this.init3DVideo();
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
                ThreedCubeActivity.this.angleSeekbar.setProgress(15);
                ThreedCubeActivity.this.alpahSeekbar.setProgress(0);
                ThreedCubeActivity.this.angleEdittext.setText("15");
                ThreedCubeActivity.this.alphaEdittext.setText("0");
                if (ThreedCubeActivity.this.videoPath.length() == 0) {
                    ThreedCubeActivity.this.adjustAlpha();
                }
            }
        });
        Button button2 = (Button) findViewById(R.id.buttonBlackbackground);
        this.blackButton = button2;
        button2.setText(getString(R.string.blackvideo));
        this.blackButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreedCubeActivity.this.angleSeekbar.setProgress(45);
                ThreedCubeActivity.this.alpahSeekbar.setProgress(10);
                ThreedCubeActivity.this.angleEdittext.setText("45");
                ThreedCubeActivity.this.alphaEdittext.setText("10");
                if (ThreedCubeActivity.this.videoPath.length() == 0) {
                    ThreedCubeActivity.this.adjustAlpha();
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
            this.uploadType = 5;
        } else {
            this.mBitmap = ((ImageBinder) getIntent().getExtras().getBinder("bitmap")).getBitmap();
            this.mBitmap = horverImage(this.mBitmap, true, false);
            this.filename = getIntent().getStringExtra("photo_name");
            this.uploadType = 4;
        }
        ImageView imageView = (ImageView) findViewById(R.id.img);
        this.img = imageView;
        imageView.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreedCubeActivity.this.finish();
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
        this.angleEdittext.setText("15");
        this.alpahSeekbar.setProgress(0);
        this.angleSeekbar.setProgress(15);
        this.angleEdittext.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 6) {
                    if (ThreedCubeActivity.this.alphaEdittext.getText().toString().length() == 0) {
                        ThreedCubeActivity.this.alphaEdittext.setText("40");
                    }
                    ThreedCubeActivity.this.angleSeekbar.setProgress(Integer.valueOf(ThreedCubeActivity.this.angleEdittext.getText().toString()).intValue());
                }
                return false;
            }
        });
        this.alphaEdittext.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 6) {
                    if (ThreedCubeActivity.this.alphaEdittext.getText().toString().length() == 0) {
                        ThreedCubeActivity.this.alphaEdittext.setText("10");
                    }
                    ThreedCubeActivity threedCubeActivity = ThreedCubeActivity.this;
                    ThreedCubeActivity.this.alpahSeekbar.setProgress(Integer.valueOf(threedCubeActivity.isNumeric(threedCubeActivity.alphaEdittext.getText().toString())).intValue());
                }
                return false;
            }
        });
        this.alpahSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                ThreedCubeActivity.this.alphaEdittext.setText(String.valueOf(i));
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                if (ThreedCubeActivity.this.videoPath.length() == 0) {
                    ThreedCubeActivity.this.adjustAlpha();
                }
            }
        });
        this.angleSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                ThreedCubeActivity.this.angleEdittext.setText(String.valueOf(i));
                ThreedCubeActivity.this.mPreviewSurfaceViewCube.updateAngle(i);
            }
        });
        this.uploadButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ThreedCubeActivity threedCubeActivity = ThreedCubeActivity.this;
                ViewGroup.LayoutParams unused = threedCubeActivity.topLayoutParam = threedCubeActivity.topLayout.getLayoutParams();
                ThreedCubeActivity threedCubeActivity2 = ThreedCubeActivity.this;
                threedCubeActivity2.duration = Integer.valueOf(threedCubeActivity2.durationEdittext.getText().toString()).intValue();
                ThreedCubeActivity.this.isDetectBorder = false;
                ThreedCubeActivity.this.isImageAllFramesAdded = false;
                ThreedCubeActivity.this.borderView.setVisibility(View.VISIBLE);
                int i = ThreedCubeActivity.this.duration;
                int i2 = ThreedCubeActivity.this.duration;
                ThreedCubeActivity.this.alpahSeekbar.setEnabled(false);
                ThreedCubeActivity.this.angleSeekbar.setEnabled(false);
                ThreedCubeActivity.this.angleEdittext.setEnabled(false);
                ThreedCubeActivity.this.alphaEdittext.setEnabled(false);
                ThreedCubeActivity.this.normalButton.setEnabled(false);
                ThreedCubeActivity.this.blackButton.setEnabled(false);
                ThreedCubeActivity.this.durationEdittext.setEnabled(false);
                if (ThreedCubeActivity.this.videoPath.length() == 0) {
                    ThreedCubeActivity.this.startRotate = false;
                    ThreedCubeActivity.this.init3DVideo();
                    ThreedCubeActivity threedCubeActivity3 = ThreedCubeActivity.this;
                    threedCubeActivity3.sphereRAdius = threedCubeActivity3.getWindowManager().getDefaultDisplay().getWidth();
                    ThreedCubeActivity.this.requestRecordScreenPermission();
                    return;
                }
                ThreedCubeActivity.this.sendAbort = true;
                ThreedCubeActivity.this.startRotate = false;
                ThreedCubeActivity.this.outputFrameCount = 0;
                ThreedCubeActivity.this.init3DVideo();
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                    public void run() {
                        ThreedCubeActivity.this.sphereRAdius = ThreedCubeActivity.this.getWindowManager().getDefaultDisplay().getWidth();
                        ThreedCubeActivity.this.requestRecordScreenPermission();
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
        this.mMediaProjectionManager = (MediaProjectionManager) getSystemService(Context.MEDIA_PROJECTION_SERVICE);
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
                if(mPreviewSurfaceViewCube != null){
                    if (ThreedCubeActivity.this.startRotate) {
                        ThreedCubeActivity.this.mPreviewSurfaceViewCube.rotate(ThreedCubeActivity.this.xAngle, ThreedCubeActivity.this.yAngle);
                        ThreedCubeActivity.this.yAngle += 3.0f;
                        if (ThreedCubeActivity.this.yAngle > 360.0f) {
                            ThreedCubeActivity.this.yAngle -= 360.0f;
                        }
                    }
                    dialog.dismiss();
                    handler.postDelayed(this, 100);
                }
                else {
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
                            ThreedCubeActivity.this.durationEdittext.setEnabled(false);
                            int[] iArr = new int[2];
                            ThreedCubeActivity.this.mPreviewSurfaceViewCube.getLocationOnScreen(iArr);
                            ThreedCubeActivity threedCubeActivity = ThreedCubeActivity.this;
                            threedCubeActivity.sphereWidth = threedCubeActivity.mPreviewSurfaceViewCube.getWidth();
                            ThreedCubeActivity threedCubeActivity2 = ThreedCubeActivity.this;
                            threedCubeActivity2.sphereHeight = threedCubeActivity2.mPreviewSurfaceViewCube.getHeight();
                            ThreedCubeActivity threedCubeActivity3 = ThreedCubeActivity.this;
                            int unused = threedCubeActivity3.screenHeight = threedCubeActivity3.getWindowManager().getDefaultDisplay().getHeight();
                            int i = iArr[0];
                            ThreedCubeActivity.this.sphereY = iArr[1];
                            int unused2 = ThreedCubeActivity.this.textdisplayY = iArr[1];
                            ThreedCubeActivity.this.recordCount = 0;
                            ThreedCubeActivity.this.startRotate = false;
                            ThreedCubeActivity.this.xAngle = 0.0f;
                            ThreedCubeActivity.this.yAngle = 0.0f;
                            ThreedCubeActivity.this.mPreviewSurfaceViewCube.rotate(ThreedCubeActivity.this.xAngle, ThreedCubeActivity.this.yAngle);
                            ThreedCubeActivity.this.uploadButton.setEnabled(false);
                            DisplayMetrics displayMetrics = new DisplayMetrics();
                            ThreedCubeActivity.this.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                            ThreedCubeActivity threedCubeActivity4 = ThreedCubeActivity.this;
                            threedCubeActivity4.mImageReader = ImageReader.newInstance(threedCubeActivity4.getWindowManager().getDefaultDisplay().getWidth(), ThreedCubeActivity.this.getWindowManager().getDefaultDisplay().getHeight(), 1, 3);
                            ThreedCubeActivity.this.mMediaProjection.createVirtualDisplay("shot_image", ThreedCubeActivity.this.getWindowManager().getDefaultDisplay().getWidth(), ThreedCubeActivity.this.getWindowManager().getDefaultDisplay().getHeight(), displayMetrics.densityDpi, 16, ThreedCubeActivity.this.mImageReader.getSurface(), (VirtualDisplay.Callback) null, (Handler) null);
                            ThreedCubeActivity.this.setListener();
                            ThreedCubeActivity.this.mConvertmat.Set_Device_Config(ThreedCubeActivity.this.Device_Models);
                            ThreedCubeActivity.this.mConvertmat.adjustGamma(ThreedCubeActivity.this.currentColorMode);
                            ThreedCubeActivity.this.frameSend = 0;
                            ThreedCubeActivity.this.frameStored = 0;
                            ThreedCubeActivity.this.isSendFileData = true;
                            ThreedCubeActivity.this.uploadDataArray.clear();
                            ThreedCubeActivity.this.initSocket();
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
        new Thread(
                new Runnable() {
                    @Override
                    public void run() {
                        sphereRadius = 1524;
                        final Bitmap zoomImg = zoomImg(getImageToChange(mBitmap, Integer.parseInt(alphaEdittext.getText().toString())), 1024, 1024);
                        if (mPreviewSurfaceViewCube != null) {
                            mPreviewSurfaceViewCube = null;
                        }

                        mPreviewSurfaceViewCube = new MyCubeSurfaceView(mContext, null, zoomImg, 255, 255, 255);
                        mPreviewSurfaceViewCube.updateAngle(Integer.parseInt(angleEdittext.getText().toString()));

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                GlLayout.removeAllViews();
                                GlLayout.addView(mPreviewSurfaceViewCube);
                                mPreviewSurfaceViewCube.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                                    public void onGlobalLayout() {
                                        mParam = mPreviewSurfaceViewCube.getLayoutParams();
                                    }
                                });

                            }
                        });
                    }
                }
        ).start();
    }

    private class FramexMsgReceiver extends BroadcastReceiver {
        private FramexMsgReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("TYPE");
                if (stringExtra.equals("commandSocketConnected")) {
                    ThreedCubeActivity.this.isCommandSocketConnected = true;
                }
                if (stringExtra.equals("commandSocketDisconnected")) {
                    ThreedCubeActivity.this.isCommandSocketConnected = false;
                }
                if (stringExtra.equals("drawopenglvideoframecomplete")) {
                    ThreedCubeActivity.this.openGlImageReady = true;
                }
                if (stringExtra.equals("finishwriteaudiofile")) {
                    ThreedCubeActivity.this.writeMp3();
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
                        if (ThreedCubeActivity.this.requestAcquireScreen) {
                            ThreedCubeActivity.this.requestAcquireScreen = false;
//                            ThreedCubeActivity.this.onFrameDataArrival();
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
                        final Bitmap zoomImg = ThreedCubeActivity.this.zoomImg(BaseTransferActivity.getImageToChange(ThreedCubeActivity.this.mBitmap, ThreedCubeActivity.this.alpahSeekbar.getProgress()), 1024, 1024);
                        boolean unused = ThreedCubeActivity.this.isDealingAlpha = false;
                        ThreedCubeActivity.this.runOnUiThread(new Runnable() {
                            public void run() {
                                ThreedCubeActivity.this.mPreviewSurfaceViewCube.updateTexture(zoomImg);
                                ThreedCubeActivity.this.normalButton.setEnabled(true);
                                ThreedCubeActivity.this.blackButton.setEnabled(true);
                                ThreedCubeActivity.this.uploadButton.setEnabled(true);
                                ThreedCubeActivity.this.alphaEdittext.setEnabled(true);
                                ThreedCubeActivity.this.alpahSeekbar.setEnabled(true);
                                dialog.dismiss();
                            }
                        });
                    }
                }).start();
            }
        }
    }
}
