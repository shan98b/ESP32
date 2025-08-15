package com.machete.circle3d;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.machete.circle3d.Utily.BaseActivity;
import com.machete.circle3d.Utily.ContactUsActivity;
import com.machete.circle3d.Utily.PrefUtils;
import com.gyf.barlibrary.ImmersionBar;
import java.util.Locale;

public class SettingMainActivity extends BaseActivity {
    private HomeMsgReceiver HomeReceiever;

    int currentIndex = 0;
    private AlertDialog dialog = null;
    private AlertDialog alertDialog = null;
    private TextView buttonDuration;
    private TextView buttonWifiSetting;
    private Button chooseLanguageButton;
    private Button clearDiskButton;
    private Button faqNHelpButton;
    private Button contactUsButton;

    private ImageView btnRotationClickWise;
    private ImageView btnRotationAntiClickWise;

    private ImageButton countWiseLockRotateButton;
    private ImageButton decreaseBrightButton;
    private TextView deviceManageTextview;

    private Button btnTutorial;
    private ImageButton exitButton;
    private Button formatButton;
    private ImageButton increaseBrightButton;
    private InputMethodManager mInputMethodManager;
    private String originalPassowrd;
    private TextView textViewBrightness;
    private TextView textViewParam;
    private TextView textViewRotation;
    private Button wifiSettingButton;
    private ImageButton wiseClockRotateButton;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.activity_setting_main);
        this.mInputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        this.clearDiskButton = (Button) findViewById(R.id.buttonFormatClearDisk);
        this.textViewBrightness = (TextView) findViewById(R.id.textViewBrightness);
        this.textViewParam = (TextView) findViewById(R.id.textViewParam);
        this.formatButton = (Button) findViewById(R.id.buttonFormat);
        this.originalPassowrd = getIntent().getStringExtra("password");
        this.textViewRotation = (TextView) findViewById(R.id.textViewRotation);
        this.buttonWifiSetting = (TextView) findViewById(R.id.buttonWifiSetting);
        this.originalPassowrd = getIntent().getStringExtra("password");
        this.chooseLanguageButton = (Button) findViewById(R.id.buttonChooseLanguage);
        contactUsButton = findViewById(R.id.btnContactUs);
        faqNHelpButton = findViewById(R.id.btnFaqNHelp);
        TextView textView = (TextView) findViewById(R.id.buttonDuration);
        btnTutorial = findViewById(R.id.btnTutorial);
        btnRotationClickWise = findViewById(R.id.btnRotateClockWise);
        btnRotationAntiClickWise = findViewById(R.id.btnRotateAntiClockWise);
        this.buttonDuration = textView;


        btnRotationClickWise.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent("com.machete.circle3d");
                intent.putExtra("TYPE", "colockwiserotate");
                SettingMainActivity.this.sendBroadcast(intent);
            }
        });

        btnRotationAntiClickWise.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent("com.machete.circle3d");
                intent.putExtra("TYPE", "counterColockwiserotate");
                SettingMainActivity.this.sendBroadcast(intent);
            }
        });

        textView.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                SettingMainActivity.this.playDuration();
            }
        });
        ImageButton imageButton = (ImageButton) findViewById(R.id.imageButtonRotateWise);
        this.wiseClockRotateButton = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent("com.machete.circle3d");
                intent.putExtra("TYPE", "colockwiserotate");
                SettingMainActivity.this.sendBroadcast(intent);
            }
        });

        btnTutorial.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                showTutorialDialog();

            }
        });


        contactUsButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent(SettingMainActivity.this, ContactUsActivity.class);
                startActivity(intent);
            }
        });

        faqNHelpButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent(SettingMainActivity.this, FaqActivity.class);
                startActivity(intent);
            }
        });




        Button button = (Button) findViewById(R.id.buttonWifiSetting);
        this.wifiSettingButton = button;
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent("com.machete.circle3d");
                intent.putExtra("TYPE", "readpassword");
                SettingMainActivity.this.sendBroadcast(intent);
            }
        });

        ImageButton imageButton2 = (ImageButton) findViewById(R.id.imageButtonRotateCountwise);
        this.countWiseLockRotateButton = imageButton2;
        imageButton2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent("com.machete.circle3d");
                intent.putExtra("TYPE", "counterColockwiserotate");
                SettingMainActivity.this.sendBroadcast(intent);
            }
        });
        ImageButton imageButton3 = (ImageButton) findViewById(R.id.imageButtonIncreaseBrightness);
        this.increaseBrightButton = imageButton3;
        imageButton3.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent("com.machete.circle3d");
                intent.putExtra("TYPE", "increaseBrightness");
                SettingMainActivity.this.sendBroadcast(intent);
            }
        });
        ImageButton imageButton4 = (ImageButton) findViewById(R.id.imageButtonDecreaseBright);
        this.decreaseBrightButton = imageButton4;
        imageButton4.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent("com.machete.circle3d");
                intent.putExtra("TYPE", "decreaseBrightness");
                SettingMainActivity.this.sendBroadcast(intent);
            }
        });
        ImageButton imageButton5 = (ImageButton) findViewById(R.id.imageButtonExit);
        this.exitButton = imageButton5;
        imageButton5.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                SettingMainActivity.this.finish();
            }
        });
        this.formatButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                SettingMainActivity.this.format();
            }
        });
        this.clearDiskButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                SettingMainActivity.this.clear();
            }
        });
        Button button2 = (Button) findViewById(R.id.buttonChooseLanguage);
        this.chooseLanguageButton = button2;
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                SettingMainActivity.this.chooseLanguage();
            }
        });
        this.deviceManageTextview = (TextView) findViewById(R.id.textViewDeviceManage);
        ImmersionBar.with((Activity) this).init();
        this.HomeReceiever = new HomeMsgReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.config.3dcircle");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(this.HomeReceiever, intentFilter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(this.HomeReceiever, intentFilter);
        }
        refreshUI();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        HomeMsgReceiver homeMsgReceiver = this.HomeReceiever;
        if (homeMsgReceiver != null) {
            unregisterReceiver(homeMsgReceiver);
        }
    }

    /* access modifiers changed from: private */
    public void chooseLanguage() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.chooselanguage));
        builder.setItems(new String[]{"中文", "English"}, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                if (i == 0) {
                    PrefUtils.putString("language", "cn", SettingMainActivity.this);
                    SettingMainActivity.this.changeAppLanguage(Locale.SIMPLIFIED_CHINESE);
                    SettingMainActivity.this.refreshUI();
                } else if (i == 1) {
                    PrefUtils.putString("language", "en", SettingMainActivity.this);
                    SettingMainActivity.this.changeAppLanguage(Locale.ENGLISH);
                    SettingMainActivity.this.refreshUI();
                }
            }
        });
        AlertDialog create = builder.create();
        this.alertDialog = create;
        create.show();
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }

    /* access modifiers changed from: private */
    public void refreshUI() {
        this.deviceManageTextview.setText(getString(R.string.devicemanage));
        this.formatButton.setText(getString(R.string.format));
        this.clearDiskButton.setText(getString(R.string.clearDeviceStorage));
        this.textViewParam.setText(getString(R.string.parametersetting));
        this.textViewBrightness.setText(getString(R.string.brightness));
        this.textViewRotation.setText(getString(R.string.imageAdjust));
        this.chooseLanguageButton.setText(getString(R.string.language));
        this.buttonWifiSetting.setText(getString(R.string.wifipasssetting));
        this.buttonDuration.setText(getString(R.string.playTimeLimit));
    }

    public void changeAppLanguage(Locale locale) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Configuration configuration = getResources().getConfiguration();
        if (Build.VERSION.SDK_INT >= 17) {
            configuration.setLocale(locale);
        } else {
            configuration.locale = locale;
        }
        getResources().updateConfiguration(configuration, displayMetrics);
    }

    /* access modifiers changed from: private */
    public void format() {
        final AlertDialog create = new AlertDialog.Builder(this, R.style.AlertDialogSetWifiPassword).create();
        int i = getResources().getDisplayMetrics().widthPixels;
        View inflate = View.inflate(this, R.layout.messagewithcancellayout, (ViewGroup) null);
        create.setView(inflate);
        Window window = create.getWindow();
        window.getAttributes();
        window.setSoftInputMode(48);
        create.show();
        getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
        attributes.y = -150;
        attributes.width = (int) (((double) ((float) i)) * 0.9d);
        attributes.height = getPixelsFromDp(165);
        create.getWindow().setAttributes(attributes);
        create.getWindow().setBackgroundDrawableResource(R.drawable.whiteroundbackground);
        ((TextView) inflate.findViewById(R.id.textViewAddWifiTitle)).setText(getString(R.string.tip));
        ((TextView) inflate.findViewById(R.id.textViewContent)).setText(getString(R.string.confirmformat));
        Button button = (Button) inflate.findViewById(R.id.btn_cancel);
        button.setText(getString(R.string.Cancel));
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                create.dismiss();
            }
        });
        Button button2 = (Button) inflate.findViewById(R.id.btn_ok);
        button2.setText(getString(R.string.ok));
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent("com.machete.circle3d");
                intent.putExtra("TYPE", "FORMAT");
                SettingMainActivity.this.sendBroadcast(intent);
                create.dismiss();
            }
        });
    }

    /* access modifiers changed from: private */
    public void clear() {
        final AlertDialog create = new AlertDialog.Builder(this, R.style.AlertDialogSetWifiPassword).create();
        int i = getResources().getDisplayMetrics().widthPixels;
        View inflate = View.inflate(this, R.layout.messagewithcancellayout, (ViewGroup) null);
        create.setView(inflate);
        Window window = create.getWindow();
        window.getAttributes();
        window.setSoftInputMode(48);
        create.show();
        getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
        attributes.y = -150;
        attributes.width = (int) (((double) ((float) i)) * 0.9d);
        attributes.height = getPixelsFromDp(165);
        create.getWindow().setAttributes(attributes);
        create.getWindow().setBackgroundDrawableResource(R.drawable.whiteroundbackground);
        ((TextView) inflate.findViewById(R.id.textViewAddWifiTitle)).setText(getString(R.string.tip));
        ((TextView) inflate.findViewById(R.id.textViewContent)).setText(getString(R.string.confirmclear));
        Button button = (Button) inflate.findViewById(R.id.btn_cancel);
        button.setText(getString(R.string.Cancel));
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                create.dismiss();
            }
        });
        Button button2 = (Button) inflate.findViewById(R.id.btn_ok);
        button2.setText(getString(R.string.ok));
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent("com.machete.circle3d");
                intent.putExtra("TYPE", "CLEAR");
                SettingMainActivity.this.sendBroadcast(intent);
                create.dismiss();
            }
        });
    }

    /* access modifiers changed from: private */
    public void playDuration() {
        final AlertDialog create = new AlertDialog.Builder(this, R.style.AlertDialogSetWifiPassword).create();
        int i = getResources().getDisplayMetrics().widthPixels;
        View inflate = View.inflate(this, R.layout.messagewithtextfieldlayout, (ViewGroup) null);
        create.setView(inflate);
        Window window = create.getWindow();
        window.getAttributes();
        window.setSoftInputMode(48);
        create.show();
        getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
        attributes.y = -150;
        attributes.width = (int) (((double) ((float) i)) * 0.9d);
        attributes.height = getPixelsFromDp(165);
        create.getWindow().setAttributes(attributes);
        create.getWindow().setBackgroundDrawableResource(R.drawable.whiteroundbackground);
        ((TextView) inflate.findViewById(R.id.textViewAddWifiTitle)).setText(getString(R.string.tip));
        final EditText editText = (EditText) inflate.findViewById(R.id.textViewContent);
        editText.setHint(getString(R.string.inputplayduration));
        Button button = (Button) inflate.findViewById(R.id.btn_cancel);
        button.setText(getString(R.string.Cancel));
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                create.dismiss();
            }
        });
        Button button2 = (Button) inflate.findViewById(R.id.btn_ok);
        button2.setText(getString(R.string.ok));
        button2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                create.dismiss();
                String obj = editText.getText().toString();
                if (obj.length() == 0) {
                    SettingMainActivity settingMainActivity = SettingMainActivity.this;
                    settingMainActivity.showMessage(settingMainActivity.getString(R.string.durationnontempty), SettingMainActivity.this.getString(R.string.tip));
                } else if (!obj.matches("^[0-9]{1,200}$")) {
                    SettingMainActivity settingMainActivity2 = SettingMainActivity.this;
                    settingMainActivity2.showMessage(settingMainActivity2.getString(R.string.durationnontempty), SettingMainActivity.this.getString(R.string.tip));
                } else {
                    Intent intent = new Intent("com.machete.circle3d");
                    intent.putExtra("TYPE", "duration");
                    intent.putExtra("value", obj);
                    SettingMainActivity.this.sendBroadcast(intent);
                }
            }
        });
    }

    private class HomeMsgReceiver extends BroadcastReceiver {
        private HomeMsgReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getStringExtra("TYPE").equals("passwordreturn")) {
                Intent intent2 = new Intent(SettingMainActivity.this, WifiSettingActivity.class);
                intent2.putExtra("password", intent.getStringExtra("value"));
                SettingMainActivity.this.startActivity(intent2);
            }
        }
    }

    private void showTutorialDialog() {
        ImageView imageView;
        int[] imageResources = {R.drawable.tuto1, R.drawable.tuto2, R.drawable.tuto3, R.drawable.tuto4, R.drawable.tuto5,R.drawable.tuto6,R.drawable.tuto7};
        AlertDialog.Builder builder = new AlertDialog.Builder(SettingMainActivity.this);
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

}
