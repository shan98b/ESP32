package com.machete.circle3d;

import static com.luck.picture.lib.config.PictureMimeType.MIME_TYPE_PREFIX_VIDEO;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.gyf.barlibrary.ImmersionBar;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.config.SelectModeConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.machete.circle3d.Utily.BaseActivity;
import com.machete.circle3d.Utily.ContactUsActivity;
import com.machete.circle3d.Utily.GlideEngine;
import com.machete.circle3d.Utily.PrefUtils;
import com.machete.circle3d.Utily.Utils;
import com.machete.circle3d.adapter.deviceAdapter;
import com.yanzhenjie.recyclerview.OnItemMenuClickListener;
import com.yanzhenjie.recyclerview.SwipeMenu;
import com.yanzhenjie.recyclerview.SwipeMenuBridge;
import com.yanzhenjie.recyclerview.SwipeMenuCreator;
import com.yanzhenjie.recyclerview.SwipeMenuItem;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

import org.opencv.android.BaseLoaderCallback;
import org.opencv.android.OpenCVLoader;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class MainActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public boolean Clock_Version_Flag = false;
    int currentIndex = 0;
    private HomeMsgReceiver HomeReceiever;
    private AlertDialog dialog = null;

    private TextView tvConnected;
    private TextView tvGetHolograms;
    private final String[] PERMISSIONS_STORAGE = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private final int REQUEST_EXTERNAL_STORAGE = 1;
    /* access modifiers changed from: private */
    public deviceAdapter adapter;
    private int brightness;
    /* access modifiers changed from: private */
    public TextView brightnessLabel;
    private ImageButton clockButton;

    private SharedPreferences sharedPreferences;

    private ImageButton configButton;

    private TextView tvMarktet;

    /* access modifiers changed from: private */
    public TextView connectStatusLabel;
    /* access modifiers changed from: private */
    public int currentPlayNo;
    /* access modifiers changed from: private */
    public String currentVersion;
    private int deviceType;
    /* access modifiers changed from: private */
    public DataInputStream dis = null;
    /* access modifiers changed from: private */
    public DataOutputStream dos = null;
    ExecutorService exec = Executors.newCachedThreadPool();
    /* access modifiers changed from: private */
    public List<String> fileListArray = new ArrayList();
    private final Handler handler = null;
    /* access modifiers changed from: private */
    public boolean isCube;
    private int isHardwareAudioVersion;
    public boolean isSocketConnected;
    /* access modifiers changed from: private */
    public boolean isThreedImageVideo;
    public boolean isViewHidden;
    /* access modifiers changed from: private */
    public int loopMode;
    private ImageButton loopModebutton;
    private final BaseLoaderCallback mLoaderCallback = new BaseLoaderCallback(this) {
        public void onManagerConnected(int i) {
            if (i != 0) {
                super.onManagerConnected(i);
            }
        }
    };
    private final OnItemMenuClickListener mMenuItemClickListener = new OnItemMenuClickListener() {
        public void onItemClick(SwipeMenuBridge swipeMenuBridge, int i) {
            swipeMenuBridge.closeMenu();
            int direction = swipeMenuBridge.getDirection();
            swipeMenuBridge.getPosition();
            if (direction == -1) {
                MainActivity.this.delete(i);
            }
        }
    };
    private final String messageRecv = null;
    private ImageButton nextButton;
    private String password;
    private int playMode;
    private ImageButton playPausebutton;
    private int powerMode;
    private Button powerOnOffbutton;
    private Button connectDeviceButton;
    private int isPhoto = 0;

    private ImageView notConnectedImage;

    private ImageButton prevButton;
    /* access modifiers changed from: private */
    public int receieveDataLength;
    private SwipeRecyclerView recyclerView;
    private final Socket soc = null;
    /* access modifiers changed from: private */
    public Socket socket;

    private Boolean temp;
    private ImageButton uploadButton;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        sharedPreferences = getSharedPreferences("tutorial_prefs", MODE_PRIVATE);
        initUI();
        refreshUI();
        initSocket();

        // check if user has skipped the tutorial
        boolean hasSkippedTutorial = sharedPreferences.getBoolean("skip_tutorial", false);
        if (!hasSkippedTutorial) {
            // show the tutorial dialog
            askTutorialDialog();
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        DataOutputStream dataOutputStream = this.dos;
        if (dataOutputStream != null) {
            try {
                dataOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (this.dos != null) {
            try {
                this.dis.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        Socket socket2 = this.socket;
        if (socket2 != null) {
            try {
                socket2.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        HomeMsgReceiver homeMsgReceiver = this.HomeReceiever;
        if (homeMsgReceiver != null) {
            unregisterReceiver(homeMsgReceiver);
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        refreshUI();
        if (!OpenCVLoader.initDebug()) {
            OpenCVLoader.initAsync(OpenCVLoader.OPENCV_VERSION, this, this.mLoaderCallback);
        } else {
            this.mLoaderCallback.onManagerConnected(0);
        }

        if (this.isSocketConnected) {
            sendClockBroadcast();
            connectDeviceButton.setVisibility(View.GONE);
            notConnectedImage.setVisibility(View.GONE);
            tvConnected.setVisibility(View.VISIBLE);
        } else {
            connectDeviceButton.setVisibility(View.VISIBLE);
            notConnectedImage.setVisibility(View.VISIBLE);
            tvConnected.setVisibility(View.GONE);

        }

    }

    private void askTutorialDialog() {

        final AlertDialog create = new AlertDialog.Builder(this).create();
        create.show();
        Window window = create.getWindow();
//        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setContentView(R.layout.dialog_skip_tutorial);

        // create the alert dialog builder

        // Set the custom layout for the dialog

        Button cancelButton = window.findViewById(R.id.dialog_cancel_button);
        Button yesButton = window.findViewById(R.id.dialog_yes_button);
        Button noButton = window.findViewById(R.id.dialog_no_button);

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Dismiss the dialog when the Cancel button is clicked
                create.dismiss();
            }
        });

        yesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Handle the "Yes" button click
                // You can put your custom logic here
                showTutorialDialog();
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean("skip_tutorial", true);
                editor.apply();
                create.dismiss();
            }
        });

        noButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Handle the "No" button click
                // You can put your custom logic here
                // set the "skip_tutorial" preference to true
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean("skip_tutorial", true);
                editor.apply();
                // dismiss the dialog
                create.dismiss();
            }
        });

        // create and show the dialog

    }

    private void showTutorialDialog() {
        ImageView imageView;
        int[] imageResources = {R.drawable.tuto1, R.drawable.tuto2, R.drawable.tuto3, R.drawable.tuto4, R.drawable.tuto5};
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        View view = getLayoutInflater().inflate(R.layout.alert_dialog_tutorial, null);

        builder.setView(view);

        imageView = view.findViewById(R.id.image_view);
        ImageView buttonPrevious = view.findViewById(R.id.button_previous);
        ImageView buttonNext = view.findViewById(R.id.button_next);
        ImageView buttonCancel = view.findViewById(R.id.btnCancel);
        imageView.setImageResource(imageResources[currentIndex]);

        buttonPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentIndex > 0) {
                    currentIndex--;
                    imageView.setImageResource(imageResources[currentIndex]);
                }
            }
        });

        buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentIndex < imageResources.length - 1) {
                    currentIndex++;
                    imageView.setImageResource(imageResources[currentIndex]);
                } else {
                    // dismiss the dialog if this is the last image
                    dialog.dismiss();
                    currentIndex = 0;
                }
            }
        });

        buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });


// create and show the alert dialog
        dialog = builder.create();
        dialog.show();

    }

    public void verifyStoragePermissions(Activity activity) {
        if (ActivityCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(activity, this.PERMISSIONS_STORAGE, 1);
        }
    }


    private void initUI() {
        verifyStoragePermissions(this);
        this.currentVersion = getVersionNumber();
        this.HomeReceiever = new HomeMsgReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.machete.circle3d");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(this.HomeReceiever, intentFilter, Context.RECEIVER_NOT_EXPORTED);
        }else{
            registerReceiver(this.HomeReceiever, intentFilter);
        }
        this.password = "";
        Resources resources = getResources();
        Configuration configuration = resources.getConfiguration();
        String string = PrefUtils.getString("language", "", this);
        if (string.length() == 0) {
            if (configuration.locale.getLanguage().startsWith("zh")) {
                PrefUtils.putString("language", "cn", this);
                string = "cn";
            } else {
                PrefUtils.putString("language", "en", this);
                string = "en";
            }
        }
        if (string.equals("cn")) {
            configuration.locale = Locale.SIMPLIFIED_CHINESE;
        } else {
            configuration.locale = Locale.ENGLISH;
        }
        PrefUtils.putString("BluetoothStatus", "disconnected", this);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());

        brightnessLabel = findViewById(R.id.textViewDeviceInfo);
        connectStatusLabel = findViewById(R.id.titleTextviewStauts);

        configButton = findViewById(R.id.imageButtonConfig);
        tvMarktet = findViewById(R.id.tvMarket);
        tvConnected = findViewById(R.id.tvConnected);
        tvGetHolograms = findViewById(R.id.tvGetHolo);

        tvMarktet.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                String url = "http://showcaseholograms.com/market";
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });


        tvConnected.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                showTutorialDialog();
            }
        });

        tvGetHolograms.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                MainActivity.this.startActivity(new Intent(MainActivity.this, ContactUsActivity.class));

            }
        });

        configButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
//                if (!MainActivity.this.isSocketConnected) {
//                    MainActivity mainActivity = MainActivity.this;
//                    mainActivity.showMessage(mainActivity.getString(R.string.disconnectedunablefunction), MainActivity.this.getString(R.string.tip));
//                    return;
//                }
                MainActivity.this.startActivity(new Intent(MainActivity.this, SettingMainActivity.class));
            }
        });

        powerOnOffbutton = findViewById(R.id.imageButton);

        connectDeviceButton = findViewById(R.id.btnConnectDevice);
        notConnectedImage = findViewById(R.id.ivNotConnected);

        connectDeviceButton.setOnClickListener(view -> {
            showConnectDeviceAlertDialog();
        });



        powerOnOffbutton.setOnClickListener(view -> {
//                if (!MainActivity.this.isSocketConnected) {
//                    MainActivity mainActivity = MainActivity.this;
//                    mainActivity.showMessage(mainActivity.getString(R.string.disconnectedunablefunction), MainActivity.this.getString(R.string.tip));
//                    return;
//                }
//                MainActivity.this.Send_Commnd_To_THREE_DIME_FAN("a");

            String url = "http://showcaseholograms.com/market";
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });


        prevButton = findViewById(R.id.imageButtonPrev);
        prevButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (!MainActivity.this.isSocketConnected) {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.showMessage(mainActivity.getString(R.string.disconnectedunablefunction), MainActivity.this.getString(R.string.tip));
                    return;
                }
                MainActivity.this.Send_Commnd_To_THREE_DIME_FAN("d");
            }
        });
        nextButton = findViewById(R.id.imageButtonNext);
        nextButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (!MainActivity.this.isSocketConnected) {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.showMessage(mainActivity.getString(R.string.disconnectedunablefunction), MainActivity.this.getString(R.string.tip));
                    return;
                }
                MainActivity.this.Send_Commnd_To_THREE_DIME_FAN("c");
            }
        });
        loopModebutton = findViewById(R.id.imageButtonPlaymode);
        loopModebutton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (!MainActivity.this.isSocketConnected) {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.showMessage(mainActivity.getString(R.string.disconnectedunablefunction), MainActivity.this.getString(R.string.tip));
                    return;
                }
                MainActivity mainActivity2 = MainActivity.this;
                int unused = mainActivity2.loopMode = mainActivity2.loopMode == 0 ? 1 : 0;
                if (MainActivity.this.loopMode == 0) {
                    MainActivity.this.Send_Commnd_To_THREE_DIME_FAN("g");
                } else {
                    MainActivity.this.Send_Commnd_To_THREE_DIME_FAN("h");
                }
            }
        });

        playPausebutton = findViewById(R.id.imageButtonPlayPause);
        playPausebutton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (!MainActivity.this.isSocketConnected) {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.showMessage(mainActivity.getString(R.string.disconnectedunablefunction), MainActivity.this.getString(R.string.tip));
                    return;
                }
                MainActivity.this.Send_Commnd_To_THREE_DIME_FAN("e");
            }
        });
        uploadButton = findViewById(R.id.imageButtonAdd);
        uploadButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (!MainActivity.this.isSocketConnected) {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.showMessage(mainActivity.getString(R.string.devicedisconnnectunableupload), MainActivity.this.getString(R.string.tip));
                    return;
                }
                temp = sharedPreferences.getBoolean("skip_vid_bg", false);
                if (!temp) {
                    showVideoBgRemoveTutorial();
                } else {
                    MainActivity.this.chooseUploadType();

                }

            }
        });
        recyclerView = findViewById(R.id.deviceListRecycleview);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        adapter = new deviceAdapter(this.fileListArray, (deviceAdapter.OnRecyclerItemClickListener) null, this);
        adapter.setOnItemClickListener(new deviceAdapter.OnItemClickListener() {
            public void onClick(int i) {
                String str = new String(new byte[]{(byte) i});
                MainActivity mainActivity = MainActivity.this;
                mainActivity.Send_Commnd_To_THREE_DIME_FAN("B" + str);
            }
        });
        recyclerView.setSwipeMenuCreator(new SwipeMenuCreator() {
            public void onCreateMenu(SwipeMenu swipeMenu, SwipeMenu swipeMenu2, int i) {
//                swipeMenu2.addMenuItem(new SwipeMenuItem(MainActivity.this).setBackground((int) R.color.red).setText(MainActivity.this.getString(R.string.delete)).setTextColor(MainActivity.this.getResources().getColor(R.color.white)).setHeight(-1).setWidth(BaseActivity.dip2px(MainActivity.this, 80.0f)));


                // Create a new item with an ImageView
                SwipeMenuItem item = new SwipeMenuItem(MainActivity.this);
                item.setBackground(R.color.transparent)
                        .setImage(R.drawable.btn_delete) // Set the drawable here
                        .setHeight(BaseActivity.dip2px(MainActivity.this, 68))
                        .setWidth(BaseActivity.dip2px(MainActivity.this, 65));

                swipeMenu2.addMenuItem(item);
            }
        });
        recyclerView.setOnItemMenuClickListener(this.mMenuItemClickListener);
        recyclerView.setAdapter(this.adapter);

        ImmersionBar.with((Activity) this).init();
//        if (PrefUtils.getString("FirstBoot", "", this).equals("")) {
//            PrefUtils.putString("LastUpdate", String.valueOf(System.currentTimeMillis()), this);
//            PrefUtils.putString("FirstBoot", this.currentVersion, this);
//            AlertDialog.Builder builder = new AlertDialog.Builder(this);
//            builder.setTitle("");
//            builder.setMessage(getString(R.string.reboot));
//            builder.setPositiveButton(getString(R.string.ok), new DialogInterface.OnClickListener() {
//                public void onClick(DialogInterface dialogInterface, int i) {
//                    MainActivity.this.finish();
//                }
//            });
//            builder.show();
//            return;
//        }
//        getVersion();
        clockButton = findViewById(R.id.imageButtonClock);
        clockButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (!MainActivity.this.isSocketConnected) {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.showMessage(mainActivity.getString(R.string.disconnectedunablefunction), MainActivity.this.getString(R.string.tip));
                } else if (!MainActivity.this.Clock_Version_Flag) {
                    MainActivity mainActivity2 = MainActivity.this;
                    mainActivity2.showMessage(mainActivity2.getString(R.string.clockdisable), MainActivity.this.getString(R.string.tip));
                } else {
                    MainActivity.this.startActivity(new Intent(MainActivity.this, ClockActivity.class));
                }
            }
        });
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }

    private void showConnectDeviceAlertDialog() {

        final AlertDialog create = new AlertDialog.Builder(this).create();
        create.show();
        Window window = create.getWindow();
//        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setContentView(R.layout.alert_dialog_connect_device);

        // find the text views and button in the alert dialog layou
        Button buttonWifi = window.findViewById(R.id.btnWifiSettings);
        ImageView btnCancel = window.findViewById(R.id.btnCancel);

        // set any values or listeners for the text views and button

        // create and show the alert dialog

        buttonWifi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // dismiss the dialog
                create.dismiss();
                Intent intent = new Intent(Settings.ACTION_WIFI_SETTINGS);
                startActivity(intent);
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // dismiss the dialog
                create.dismiss();
            }
        });


    }

    /* access modifiers changed from: private */
    public void initSocket() {
        new ConnectionThread().start();
    }

    class ConnectionThread extends Thread {
        byte[] buff = new byte[4096];
        boolean isSocketReceieveRunning;

        public ConnectionThread() {
        }

        public void run() {
            if (MainActivity.this.socket == null) {
                try {
                    Socket unused = MainActivity.this.socket = new Socket("192.168.4.1", 20320);
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.isSocketConnected = mainActivity.socket.isConnected();
                    if (MainActivity.this.isSocketConnected) {
                        Intent intent = new Intent("cn.com.SendToThreeDTextActivity");
                        intent.putExtra("TYPE", "commandSocketConnected");
                        MainActivity.this.sendBroadcast(intent);
                        MainActivity.this.runOnUiThread(new Runnable() {
                            public void run() {
                                MainActivity.this.adapter.notifyDataSetChanged();
                            }
                        });
                        DataInputStream unused2 = MainActivity.this.dis = new DataInputStream(MainActivity.this.socket.getInputStream());
                        DataOutputStream unused3 = MainActivity.this.dos = new DataOutputStream(MainActivity.this.socket.getOutputStream());
                        MainActivity.this.dos.write("C0EEB7C9BAA3C0EEBDF9E5B7".getBytes());
                        this.isSocketReceieveRunning = true;
                        while (this.isSocketReceieveRunning) {
                            MainActivity mainActivity2 = MainActivity.this;
                            int unused4 = mainActivity2.receieveDataLength = mainActivity2.dis.read(this.buff);
                            if (MainActivity.this.receieveDataLength > 0) {
                                byte[] bArr = new byte[MainActivity.this.receieveDataLength];
                                System.arraycopy(this.buff, 0, bArr, 0, MainActivity.this.receieveDataLength);
                                MainActivity.this.onDataArrival(bArr);
                            }
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    if (MainActivity.this.dis != null) {
                        MainActivity.this.dis.close();
                    }
                    if (MainActivity.this.dos != null) {
                        MainActivity.this.dos.close();
                    }
                    if (MainActivity.this.socket != null) {
                        MainActivity.this.socket.close();
                        Socket unused5 = MainActivity.this.socket = null;
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                Intent intent2 = new Intent("cn.com.SendToThreeDTextActivity");
                intent2.putExtra("TYPE", "commandSocketDisconnected");
                MainActivity.this.sendBroadcast(intent2);
                MainActivity.this.isSocketConnected = false;
                boolean unused6 = MainActivity.this.Clock_Version_Flag = false;
                MainActivity.this.runOnUiThread(new Runnable() {
                    public void run() {
                        MainActivity.this.fileListArray.clear();
                        MainActivity.this.adapter.addDevices(MainActivity.this.fileListArray);
                        MainActivity.this.adapter.notifyDataSetChanged();
                        MainActivity.this.brightnessLabel.setText("");
                    }
                });
                try {
                    sleep(2);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
                MainActivity.this.initSocket();
            }
        }
    }

    /* access modifiers changed from: private */
    public void onDataArrival(byte[] bArr) {
        int i;
        String bytesToHexString = Utils.bytesToHexString(bArr);
        try {
            bytesToHexString = new String(bArr, "GB2312");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        int length = bytesToHexString.length();
        if ((bytesToHexString.startsWith("C0EEBDF9E5B7", length - 12) && bytesToHexString.startsWith("C0EEB7C9BAA3")) && (i = (bArr[12] * 323) + ((bArr[13] - 99) * 17) + (bArr[14] - 98)) == bArr.length - 27) {
            byte b = bArr[15];
            if (b == 105) {
                byte[] bArr2 = new byte[(bArr.length - 16)];
                System.arraycopy(bArr, 16, bArr2, 0, bArr.length - 16);
                onFileListInformation(bArr2, i - 1);
            } else if (b == 114) {
                int i2 = i - 1;
                byte[] bArr3 = new byte[i2];
                System.arraycopy(bArr, 16, bArr3, 0, i2);
                this.password = new String(bArr3);
                Intent intent = new Intent("com.config.3dcircle");
                intent.putExtra("TYPE", "passwordreturn");
                intent.putExtra("value", this.password);
                sendBroadcast(intent);
            }
        }
    }

    private void onFileListInformation(byte[] bArr, int i) {
        String str;
        String str2;
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, (bArr.length - 16) - 12, bArr2, 0, 16);
        this.fileListArray.clear();
        int i2 = 0;
        while (i2 < i - 16) {
            byte b = bArr[i2];
            byte[] bArr3 = new byte[b];
            System.arraycopy(bArr, i2 + 1, bArr3, 0, b);
            try {
                str2 = new String(bArr3, "GB2312");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                str2 = "";
            }
            this.fileListArray.add(str2);
            i2 = i2 + b + 1;
        }
        this.currentPlayNo = bArr2[0];
        this.deviceType = bArr2[1];
        this.isHardwareAudioVersion = bArr2[2];
        this.powerMode = bArr2[3];
        this.brightness = bArr2[4];
        byte b2 = bArr2[5];
        this.loopMode = b2;
        if (b2 != 0) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    loopModebutton.setBackground(getApplicationContext().getDrawable(R.drawable.img_loop));
                    loopModebutton.setImageDrawable(null);
                }
            });
//            this.loopModebutton.setImageBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.img_loop, (BitmapFactory.Options) null));
        } else {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    loopModebutton.setBackground(getApplicationContext().getDrawable(R.drawable.ic_loop));
                    loopModebutton.setImageDrawable(null);

                }
            });
        }
        this.playMode = bArr2[6];
        if (bArr2[7] > 0) {
            this.Clock_Version_Flag = true;
            Calendar instance = Calendar.getInstance();
            int i3 = (instance.get(11) * 3600) + (instance.get(12) * 60) + instance.get(13);
            int i4 = i3 & 255;
            int i5 = (i3 >> 8) & 255;
            int i6 = (i3 >> 16) & 255;
            str = new String(new byte[]{98, 1, 2, 3, 0}, StandardCharsets.US_ASCII);
            str.length();
            String substring = str.substring(0, 5);
            substring.length();
            Send_Commnd_To_SET_CLOCK(substring, i4, i5, i6);
        } else {
            this.Clock_Version_Flag = false;
        }
        if (this.playMode == 0) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    playPausebutton.setBackgroundResource(R.drawable.icons8pausebutton100); // Set the correct background drawable
                    playPausebutton.setImageResource(R.drawable.icons8pausebutton100); // Set the correct image source
                    playPausebutton.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.white), PorterDuff.Mode.SRC_ATOP); // Set the tint with PorterDuff mode
                }
            });
        } else {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    playPausebutton.setBackgroundResource(R.drawable.img_play); // Set the correct background drawable
                    playPausebutton.clearColorFilter(); // Clear the color filter
                    playPausebutton.setImageDrawable(null); // Clear the image source
                }
            });
        }
//        if (this.powerMode != 0) {
//            this.powerOnOffbutton.setImageBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.shutdownred, (BitmapFactory.Options) null));
//        } else {
//            this.powerOnOffbutton.setImageBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.turnon, (BitmapFactory.Options) null));
//        }
        runOnUiThread(new Runnable() {
            public void run() {
                MainActivity.this.adapter.addDevices(MainActivity.this.fileListArray);
                MainActivity.this.adapter.setCurPosition(MainActivity.this.currentPlayNo);
                MainActivity.this.adapter.notifyDataSetChanged();
                MainActivity.this.connectStatusLabel.setText("");
                MainActivity.this.refreshUI();
            }
        });
    }

    /* access modifiers changed from: private */
    public void refreshUI() {
        String str;
        switch (this.deviceType) {
            case 0:
                str = getString(R.string.deviceType0);
                break;
            case 1:
                str = getString(R.string.deviceType1);
                break;
            case 2:
                str = getString(R.string.deviceType2);
                break;
            case 3:
                str = getString(R.string.deviceType3);
                break;
            case 4:
                str = getString(R.string.deviceType4);
                break;
            case 5:
                str = getString(R.string.deviceType5);
                break;
            case 6:
                str = getString(R.string.deviceType6);
                break;
            case 7:
                str = getString(R.string.deviceType7);
                break;
            case 8:
                str = getString(R.string.deviceType8);
                break;
            case 9:
                str = getString(R.string.deviceType9);
                break;
            case 10:
                str = getString(R.string.deviceType10);
                break;
            case 11:
                str = getString(R.string.deviceType11);
                break;
            case 12:
                str = getString(R.string.deviceType12);
                break;
            case 13:
                str = getString(R.string.deviceType13);
                break;
            case 14:
                str = getString(R.string.deviceType14);
                break;
            case 15:
                str = getString(R.string.deviceType15);
                break;
            case 16:
                str = getString(R.string.deviceType16);
                break;
            case 17:
                str = getString(R.string.deviceType17);
                break;
            case 18:
                str = getString(R.string.deviceType18);
                break;
            case 19:
                str = getString(R.string.deviceType19);
                break;
            default:
                str = getString(R.string.deviceTypeunknown);
                break;
        }
        if (this.isHardwareAudioVersion == 1) {
            str = str + getString(R.string.audiosupported);
        }
        if (this.Clock_Version_Flag) {
            str = str + getString(R.string.clocksupported);
        }
        String string = getString(R.string.brightnesslow);
        if (this.brightness == 0) {
            string = getString(R.string.brightnesshigh);
        }
        if (this.brightness == 1) {
            string = getString(R.string.brightnessmiddle);
        }
        if (this.powerMode == 0) {
            if (this.loopMode == 0) {
                if (this.playMode == 0) {
                    str = str + " " + getString(R.string.brightness) + ":" + string + " " + getString(R.string.looponceplay);
                } else {
                    str = str + " " + getString(R.string.brightness) + ":" + string + " " + getString(R.string.pause);
                }
            } else if (this.playMode == 0) {
                str = str + " " + getString(R.string.brightness) + ":" + string + " " + getString(R.string.loopplay);
            } else {
                str = str + " " + getString(R.string.brightness) + ":" + string + " " + getString(R.string.pause);
            }
        }
        if (this.powerMode != 0) {
            str = str + " " + getString(R.string.Sleep);
        }
        if (this.isSocketConnected) {
            this.brightnessLabel.setText(str);
            connectDeviceButton.setVisibility(View.GONE);
            notConnectedImage.setVisibility(View.GONE);
            tvConnected.setVisibility(View.VISIBLE);

        } else {
            this.brightnessLabel.setText("");
            connectDeviceButton.setVisibility(View.VISIBLE);
            notConnectedImage.setVisibility(View.VISIBLE);
            tvConnected.setVisibility(View.GONE);
        }
        if (this.isSocketConnected && this.fileListArray.size() > 0) {
            this.connectStatusLabel.setText("");
        }
    }

    /* access modifiers changed from: private */
    public void Send_Commnd_To_THREE_DIME_FAN(String str) {
        if (this.isSocketConnected) {
            int length = str.length();
            String str2 = new String(new byte[]{(byte) (length / 323), (byte) (((length / 17) % 19) + 99), (byte) (((length % 323) % 17) + 98)}, StandardCharsets.US_ASCII);
            writeData("C0EEB7C9BAA3" + str2 + str + "C0EEBDF9E5B7");
        } else if (!this.isViewHidden) {
            Toast.makeText(this, getString(R.string.disconnectedunablefunction), Toast.LENGTH_SHORT);
        }
    }

    /* access modifiers changed from: private */
    public void Send_Commnd_To_SET_CLOCK(String str, int i, int i2, int i3) {
        if (this.isSocketConnected) {
            int length = str.length();
            String str2 = new String(new byte[]{(byte) (length / 323), (byte) (((length / 17) % 19) + 99), (byte) (((length % 323) % 17) + 98)}, StandardCharsets.US_ASCII);
            final byte[] bytes = ("C0EEB7C9BAA3" + str2 + str + "C0EEBDF9E5B7").getBytes();
            bytes[18] = (byte) i3;
            bytes[17] = (byte) i2;
            bytes[16] = (byte) i;
            this.exec.execute(new Runnable() {
                public void run() {
                    try {
                        MainActivity.this.dos.write(bytes);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            });
        } else if (!this.isViewHidden) {
            Toast.makeText(this, getString(R.string.disconnectedunablefunction), Toast.LENGTH_SHORT);
        }
    }

    private void writeData(final String str) {
        this.exec.execute(new Runnable() {
            public void run() {
                try {
                    MainActivity.this.dos.write(str.getBytes());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private class HomeMsgReceiver extends BroadcastReceiver {
        private HomeMsgReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("TYPE");
                if (stringExtra.equals("FORMAT")) {
                    MainActivity.this.format();
                }
                if (stringExtra.equals("CLEAR")) {
                    MainActivity.this.clear();
                }
                if (stringExtra.equals("increaseBrightness")) {
                    MainActivity.this.increaseBrightness();
                }
                if (stringExtra.equals("decreaseBrightness")) {
                    MainActivity.this.decreaseBrightness();
                }
                if (stringExtra.equals("colockwiserotate")) {
                    MainActivity.this.colockwiserotate();
                }
                if (stringExtra.equals("counterColockwiserotate")) {
                    MainActivity.this.counterColockwiserotate();
                }
                if (stringExtra.equals("duration")) {
                    byte[] bArr = {Byte.valueOf(intent.getStringExtra("value")).byteValue()};
                    MainActivity.this.setCommand("C" + new String(bArr));
                }
                if (stringExtra.equals("SETWIFI")) {
                    String stringExtra2 = intent.getStringExtra("name");
                    String stringExtra3 = intent.getStringExtra("password");
                    byte[] bArr2 = {Byte.valueOf(String.valueOf(stringExtra2.length())).byteValue()};
                    MainActivity.this.setCommand("s" + new String(bArr2) + stringExtra2 + stringExtra3);
                }
                if (stringExtra.equals("readpassword")) {
                    MainActivity.this.readpassword();
                }
                if (stringExtra.equals("Clock")) {
                    MainActivity.this.setCommand(intent.getStringExtra("value"));
                }
                if (stringExtra.equals("ClockTime")) {
                    int intExtra = intent.getIntExtra("value", 0);
                    int i = intExtra & 255;
                    int i2 = (intExtra >> 8) & 255;
                    int i3 = (intExtra >> 16) & 255;
                    String str = null;
                    str = new String(new byte[]{98, 1, 2, 3, 1}, StandardCharsets.US_ASCII);
                    str.length();
                    String substring = str.substring(0, 5);
                    substring.length();
                    MainActivity.this.Send_Commnd_To_SET_CLOCK(substring, i, i2, i3);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void setCommand(String str) {
        Send_Commnd_To_THREE_DIME_FAN(str);
    }

    /* access modifiers changed from: private */
    public void delete(int i) {
        byte[] bArr = {(byte) i};
        setCommand("A" + new String(bArr));
    }

    /* access modifiers changed from: private */
    public void format() {
        Send_Commnd_To_THREE_DIME_FAN("j");
    }

    /* access modifiers changed from: private */
    public void clear() {
        Send_Commnd_To_THREE_DIME_FAN("k");
    }

    /* access modifiers changed from: private */
    public void increaseBrightness() {
        Send_Commnd_To_THREE_DIME_FAN("m");
    }

    /* access modifiers changed from: private */
    public void decreaseBrightness() {
        Send_Commnd_To_THREE_DIME_FAN("l");
    }

    /* access modifiers changed from: private */
    public void colockwiserotate() {
        Send_Commnd_To_THREE_DIME_FAN("p");
    }

    /* access modifiers changed from: private */
    public void counterColockwiserotate() {
        Send_Commnd_To_THREE_DIME_FAN("q");
    }

    /* access modifiers changed from: private */
    public void readpassword() {
        Send_Commnd_To_THREE_DIME_FAN("r");
    }

    private void sendClockBroadcast() {
        byte[] bArr = {98, 2, 0, 0, 3};
        String str = new String(bArr);
        Intent intent = new Intent("com.machete.circle3d");
        intent.putExtra("TYPE", "Clock");
        intent.putExtra("value", str);
        sendBroadcast(intent);
    }

    /* access modifiers changed from: private */
    public void chooseUploadType() {

        final AlertDialog create = new AlertDialog.Builder(this).create();
        create.show();
        Window window = create.getWindow();
//        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setContentView(R.layout.dialog_add_content);

        LinearLayout btnVideo = window.findViewById(R.id.btnVideo);
        LinearLayout btnPhoto = window.findViewById(R.id.btnPhoto);
        LinearLayout btn3dText = window.findViewById(R.id.btn3dText);

        create.getWindow().clearFlags(131080);

        btnVideo.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                isThreedImageVideo = false;
                isCube = false;
                isPhoto = 0;
                MainActivity.this.showVideoBottomSheet();
            }
        });

        btnPhoto.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                isThreedImageVideo = false;
                isCube = false;
                isPhoto = 1;
                MainActivity.this.showPhotoBottomSheet();
            }
        });
        btn3dText.setOnClickListener(new View.OnClickListener() {
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                create.dismiss();
                MainActivity.this.startActivity(new Intent(MainActivity.this, ThreeDTextActivity.class));
            }
        });

    }

    private void showVideoBottomSheet() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        bottomSheetDialog.setContentView(R.layout.bottom_sheet_layout);

        TextView selectVideoTextView = bottomSheetDialog.findViewById(R.id.select);
        TextView recordVideoTextView = bottomSheetDialog.findViewById(R.id.record);
        TextView cancelTextView = bottomSheetDialog.findViewById(R.id.cancel);

        selectVideoTextView.setText("Select Video");
        recordVideoTextView.setText("Record Video");

        selectVideoTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bottomSheetDialog.dismiss();
                PictureSelector.create(MainActivity.this)
                        .openGallery(SelectMimeType.ofVideo())
                        .setSelectionMode(SelectModeConfig.SINGLE)
                        .isDirectReturnSingle(true)
                        .setImageEngine(GlideEngine.createGlideEngine())
                        .forResult(PictureConfig.CHOOSE_REQUEST);
            }

        });

        recordVideoTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bottomSheetDialog.dismiss();
                PictureSelector.create(MainActivity.this)
                        .openCamera(SelectMimeType.ofVideo())
                        .forResultActivity(PictureConfig.CHOOSE_REQUEST);

            }
        });

        cancelTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bottomSheetDialog.dismiss();
            }
        });

        bottomSheetDialog.show();
    }

    private void showPhotoBottomSheet() {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        bottomSheetDialog.setContentView(R.layout.bottom_sheet_layout);

        TextView selectPhotoTextView = bottomSheetDialog.findViewById(R.id.select);
        TextView takePhotoTextView = bottomSheetDialog.findViewById(R.id.record);
        TextView cancelTextView = bottomSheetDialog.findViewById(R.id.cancel);

        selectPhotoTextView.setText("Select Photo");
        takePhotoTextView.setText("Take Photo");

        selectPhotoTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bottomSheetDialog.dismiss();
                PictureSelector.create(MainActivity.this)
                        .openGallery(SelectMimeType.ofImage())
                        .setSelectionMode(SelectModeConfig.SINGLE)
                        .isDirectReturnSingle(true)
                        .setImageEngine(GlideEngine.createGlideEngine())
                        .forResult(PictureConfig.CHOOSE_REQUEST);
            }
        });

        takePhotoTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bottomSheetDialog.dismiss();
                PictureSelector.create(MainActivity.this)
                        .openCamera(SelectMimeType.ofImage())
                        .forResultActivity(PictureConfig.CHOOSE_REQUEST);
            }
        });

        cancelTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bottomSheetDialog.dismiss();
            }
        });

        bottomSheetDialog.show();
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i, int i2, Intent intent) {
        String str;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 188) {
            List<LocalMedia> obtainMultipleResult = PictureSelector.obtainSelectorList(intent);
            int i3 = 0;
            if (obtainMultipleResult.size() > 0) {
                LocalMedia localMedia = obtainMultipleResult.get(0);
                str = localMedia.getPath();
                if (!localMedia.getMimeType().contains(MIME_TYPE_PREFIX_VIDEO)) {
                    if (this.isCube) {
                        i3 = 4;
                    }
                    if (this.isThreedImageVideo) {
                        i3 = 2;
                    }
                } else {
                    i3 = this.isCube ? 5 : 1;
                    if (this.isThreedImageVideo) {
                        i3 = 3;
                    }
                }
            } else {
                str = "";
            }
            Intent intent2 = new Intent(this, uploadActivity.class);
            intent2.putExtra("imagePath", str);
            intent2.putExtra("uploadType", i3);
            intent2.putExtra("isPhoto", isPhoto);
            startActivity(intent2);
        }

    }

    private void gotoUpdate() {
        runOnUiThread(new Runnable() {
            public void run() {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle(MainActivity.this.getString(R.string.tip));
                builder.setCancelable(false);
                builder.setMessage(MainActivity.this.getString(R.string.newversionavailable));
                builder.setPositiveButton(MainActivity.this.getString(R.string.ok), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Uri parse = Uri.parse("http://d.7short.com/rhu5");
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.VIEW");
                        intent.setData(parse);
                        MainActivity.this.startActivity(intent);
                        MainActivity.this.finish();
                    }
                });
                builder.show();
            }
        });
    }

    /* access modifiers changed from: private */
    public void checkLastUpdate() {
        if (System.currentTimeMillis() - Long.valueOf(PrefUtils.getString("LastUpdate", "0", this)).longValue() > 7776000000L) {
            gotoUpdate();
        }
    }

    public String getVersionNumber() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            return "无法获取到版本号";
        }
    }

    private void showVideoBgRemoveTutorial() {
        final AlertDialog create = new AlertDialog.Builder(this).create();
        create.show();
        Window window = create.getWindow();
//        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setContentView(R.layout.dialog_video_bg_remove);

        Button buttonDone = window.findViewById(R.id.button_done);
        ImageView buttonCancel = window.findViewById(R.id.btnCancel);
        CheckBox checkBox = window.findViewById(R.id.checkbox);


        buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                create.dismiss();
                MainActivity.this.chooseUploadType();
            }
        });

        buttonDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (checkBox.isChecked()) {
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("skip_vid_bg", true);
                    editor.apply();
                } else {
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("skip_vid_bg", false);
                    editor.apply();
                }
                create.dismiss();
                MainActivity.this.chooseUploadType();
            }
        });

// create and show the alert dialog
//        dialog = builder.create();
//        dialog.show();

    }

}
