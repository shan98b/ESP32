package com.machete.circle3d;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import com.machete.circle3d.Utily.BaseActivity;
import com.gyf.barlibrary.ImmersionBar;

public class WifiSettingActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public EditText editTextConfirmNewPassword;
    /* access modifiers changed from: private */
    public EditText editTextNewPassword;
    /* access modifiers changed from: private */
    public EditText editTextOldWifiPassword;
    /* access modifiers changed from: private */
    public EditText editTextWifiName;
    private ImageButton exitButton;
    /* access modifiers changed from: private */
    public String originalPassowrd;
    private Button saveButton;
    private TextView textViewConfirmNewPassword;
    private TextView textViewNewpassword;
    private TextView textViewOldWifiPassword;
    private TextView textViewWifiName;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.activity_wifi_setting);
        this.originalPassowrd = getIntent().getStringExtra("password");
        Button button = (Button) findViewById(R.id.saveButton);
        this.saveButton = button;
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                String obj = WifiSettingActivity.this.editTextWifiName.getText().toString();
                String obj2 = WifiSettingActivity.this.editTextNewPassword.getText().toString();
                String obj3 = WifiSettingActivity.this.editTextConfirmNewPassword.getText().toString();
                String obj4 = WifiSettingActivity.this.editTextOldWifiPassword.getText().toString();
                if (obj2.length() < 8 || obj2.length() > 16) {
                    WifiSettingActivity wifiSettingActivity = WifiSettingActivity.this;
                    wifiSettingActivity.showMessage(WifiSettingActivity.this.getString(R.string.password) + " " + WifiSettingActivity.this.getString(R.string.length816), WifiSettingActivity.this.getString(R.string.tip));
                } else if (obj.length() < 8 || obj.length() > 16) {
                    WifiSettingActivity wifiSettingActivity2 = WifiSettingActivity.this;
                    wifiSettingActivity2.showMessage(WifiSettingActivity.this.getString(R.string.wifiname) + " " + WifiSettingActivity.this.getString(R.string.length816), WifiSettingActivity.this.getString(R.string.tip));
                } else if (!WifiSettingActivity.this.originalPassowrd.equals(obj4)) {
                    WifiSettingActivity wifiSettingActivity3 = WifiSettingActivity.this;
                    wifiSettingActivity3.showMessage(wifiSettingActivity3.getString(R.string.passwordnotmatch), WifiSettingActivity.this.getString(R.string.tip));
                } else if (!obj3.equals(obj2)) {
                    WifiSettingActivity wifiSettingActivity4 = WifiSettingActivity.this;
                    wifiSettingActivity4.showMessage(wifiSettingActivity4.getString(R.string.confirmPasswordnotmatch), WifiSettingActivity.this.getString(R.string.tip));
                } else {
                    Intent intent = new Intent("com.machete.circle3d");
                    intent.putExtra("TYPE", "SETWIFI");
                    intent.putExtra("name", obj);
                    intent.putExtra("password", obj2);
                    WifiSettingActivity.this.sendBroadcast(intent);
                    final AlertDialog create = new AlertDialog.Builder(WifiSettingActivity.this, R.style.AlertDialogSetWifiPassword).create();
                    int i = WifiSettingActivity.this.getResources().getDisplayMetrics().widthPixels;
                    View inflate = View.inflate(WifiSettingActivity.this, R.layout.messagelayout, (ViewGroup) null);
                    create.setView(inflate);
                    Window window = create.getWindow();
                    window.getAttributes();
                    window.setSoftInputMode(48);
                    create.show();
                    WifiSettingActivity.this.getWindowManager().getDefaultDisplay();
                    WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
                    attributes.y = -150;
                    attributes.width = (int) (((double) ((float) i)) * 0.8d);
                    attributes.height = WifiSettingActivity.this.getPixelsFromDp(165);
                    create.getWindow().setAttributes(attributes);
                    create.getWindow().setBackgroundDrawableResource(R.drawable.whiteroundbackground);
                    ((TextView) inflate.findViewById(R.id.textViewAddWifiTitle)).setText(WifiSettingActivity.this.getString(R.string.tip));
                    ((TextView) inflate.findViewById(R.id.textViewContent)).setText(WifiSettingActivity.this.getString(R.string.wifichanged));
                    Button button = (Button) inflate.findViewById(R.id.btn_ok);
                    button.setText(WifiSettingActivity.this.getString(R.string.ok));
                    button.setOnClickListener(new View.OnClickListener() {
                        public void onClick(View view) {
                            create.dismiss();
                            WifiSettingActivity.this.finish();
                        }
                    });
                }
            }
        });
        TextView textView = (TextView) findViewById(R.id.textViewWifiName);
        this.textViewWifiName = textView;
        textView.setText(getString(R.string.wifiname));
        TextView textView2 = (TextView) findViewById(R.id.textViewOldWifiPassword);
        this.textViewOldWifiPassword = textView2;
        textView2.setText(getString(R.string.oldpassword));
        TextView textView3 = (TextView) findViewById(R.id.textViewNewpassword);
        this.textViewNewpassword = textView3;
        textView3.setText(getString(R.string.newpassword));
        TextView textView4 = (TextView) findViewById(R.id.textViewConfirmNewPassword);
        this.textViewConfirmNewPassword = textView4;
        textView4.setText(getString(R.string.confirmpassword));
        EditText editText = (EditText) findViewById(R.id.editTextWifiName);
        this.editTextWifiName = editText;
        editText.setHint(getString(R.string.inputwifiname));
        EditText editText2 = (EditText) findViewById(R.id.editTextOldWifiPassword);
        this.editTextOldWifiPassword = editText2;
        editText2.setHint(getString(R.string.oldpassword));
        EditText editText3 = (EditText) findViewById(R.id.editTextNewPassword);
        this.editTextNewPassword = editText3;
        editText3.setHint(getString(R.string.newpassword));
        EditText editText4 = (EditText) findViewById(R.id.editTextConfirmNewPassword);
        this.editTextConfirmNewPassword = editText4;
        editText4.setHint(getString(R.string.confirmpassword));
        ImageButton imageButton = (ImageButton) findViewById(R.id.imageButtonExit);
        this.exitButton = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                WifiSettingActivity.this.finish();
            }
        });
        ImmersionBar.with((Activity) this).init();
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
    }
}
