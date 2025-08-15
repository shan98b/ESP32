package com.machete.circle3d;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;

import com.bigkoo.pickerview.builder.TimePickerBuilder;
import com.bigkoo.pickerview.listener.OnTimeSelectListener;
import com.bigkoo.pickerview.view.TimePickerView;
import com.machete.circle3d.Utily.BaseActivity;
import com.machete.circle3d.Utily.RadioGridGroup;
import com.ycuwq.datepicker.time.HourAndMinutePicker;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class ClockActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public RadioButton blackButton;
    private Button buttonApplyTimeSetting;
    private Button buttonSure;
    private Button buttonTimeSelector;
    private Button cancelButton;
    /* access modifiers changed from: private */
    public RadioButton chinesezodicButton;
    private ConstraintLayout chooseTimeTitleLayout;
    private RadioGroup colorRadioGroup;

    private Switch switchOnOff;
    /* access modifiers changed from: private */
    public RadioButton constellationButton;
    /* access modifiers changed from: private */
    public RadioButton digitalButton;
    private ImageButton exitButton;
    /* access modifiers changed from: private */
    public boolean isTimeSelectorShow = false;
    /* access modifiers changed from: private */
    public RadioButton offButton;
    /* access modifiers changed from: private */
    public RadioButton onButton;
    private RadioGroup onOffRadioGroup;
    private RadioGridGroup panelTypeRadioGroup;
    private HourAndMinutePicker picker;
    private TimePickerView pvTime;
    /* access modifiers changed from: private */
    public RadioButton symbolButton;
    private TextView textViewClockColor;
    private TextView textViewClockOnOff;
    private TextView textViewTimeDisplay;
    /* access modifiers changed from: private */
    public int time = -1;
    /* access modifiers changed from: private */
    public EditText timeEdit;
    /* access modifiers changed from: private */
    public RadioButton whiteButton;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.activity_clock);
//        Button button = (Button) findViewById(R.id.buttonTimeSelector);
//        this.buttonTimeSelector = button;
//        button.setOnClickListener(new View.OnClickListener() {
//            public void onClick(View view) {
//                boolean unused = ClockActivity.this.isTimeSelectorShow = true;
//                ClockActivity.this.showTimePicker();
//            }
//        });
        ImageButton imageButton = (ImageButton) findViewById(R.id.imageButtonExit);
        this.exitButton = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ClockActivity.this.finish();
            }
        });
//        Button button2 = (Button) findViewById(R.id.buttonApply);
//        this.buttonApplyTimeSetting = button2;
//        button2.setText(getString(R.string.applyclocksetting));
//        this.buttonApplyTimeSetting.setOnClickListener(new View.OnClickListener() {
//            public void onClick(View view) {
////                if (ClockActivity.this.time == -1) {
////                    ClockActivity clockActivity = ClockActivity.this;
////                    clockActivity.showMessage(clockActivity.getString(R.string.choosetimefirst), ClockActivity.this.getString(R.string.tip));
////                    return;
////                }
//                Intent intent = new Intent("com.machete.circle3d");
//                intent.putExtra("TYPE", "ClockTime");
//                intent.putExtra("value", ClockActivity.this.time);
//                ClockActivity.this.sendBroadcast(intent);
//                ClockActivity clockActivity2 = ClockActivity.this;
//                Calendar instance = Calendar.getInstance();
//                try {
//                    instance.setTime(new SimpleDateFormat("yyyy-MM-dd").parse("2020-11-20"));
//                } catch (ParseException unused) {
//                }
//                pvTime.setDate(instance);
//                pvTime.show();
//                clockActivity2.showMessage(clockActivity2.getString(R.string.applysettingsuccess), ClockActivity.this.getString(R.string.tip));
//            }
//        });

        Switch switchOnOff = (Switch) findViewById(R.id.sbClock);
        switchOnOff.setChecked(false);

        RadioButton radioButton = (RadioButton) findViewById(R.id.radioButtonTypeDigital);
        this.digitalButton = radioButton;
        radioButton.setText(getString(R.string.digital));
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.radioButtonTypeSymbol);
        this.symbolButton = radioButton2;
        radioButton2.setText(getString(R.string.symbol));
        RadioButton radioButton3 = (RadioButton) findViewById(R.id.radioButtonTypeConstellion);
        this.constellationButton = radioButton3;
        radioButton3.setText(getString(R.string.constellation));
        RadioButton radioButton4 = (RadioButton) findViewById(R.id.radioButtonTypeChinese);
        this.chinesezodicButton = radioButton4;
        radioButton4.setText(getString(R.string.chinese));
        this.onButton = (RadioButton) findViewById(R.id.radioButtonOn);
        this.offButton = (RadioButton) findViewById(R.id.radioButtonOff);
//        this.onButton.setText(getString(R.string.on));
//        this.offButton.setText(getString(R.string.off));
        this.whiteButton = (RadioButton) findViewById(R.id.radioButtonColorWhite);
        this.blackButton = (RadioButton) findViewById(R.id.radioButtonColorBlack);
        this.whiteButton.setText(getString(R.string.white));
        this.blackButton.setText(getString(R.string.black));
        this.colorRadioGroup = (RadioGroup) findViewById(R.id.radioGroupColor);
//        TextView textView = (TextView) findViewById(R.id.textViewClockOnOff);
//        this.textViewClockOnOff = textView;
//        textView.setText(getString(R.string.clockdisplay));
//        TextView textView2 = (TextView) findViewById(R.id.textViewClockColor);
//        this.textViewClockColor = textView2;
//        textView2.setText(getString(R.string.clockneedlecolor));
//        TextView textView3 = (TextView) findViewById(R.id.textViewTimeDisplay);
//        this.textViewTimeDisplay = textView3;
//        textView3.setText(getString(R.string.clickselecttime));
        this.colorRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (ClockActivity.this.whiteButton.isChecked()) {
                    Log.e("Clock", "white clicked");
                    ClockActivity.this.setColor(1);
                }
                if (ClockActivity.this.blackButton.isChecked()) {
                    Log.e("Clock", "black clicked");
                    ClockActivity.this.setColor(0);
                }
            }
        });

        // Handle the switch button's state change
        switchOnOff.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // Switch is in the "on" state
                    // Add your code for when the switch is turned on
                    ClockActivity.this.setOnoff(1);
                } else {
                    // Switch is in the "off" state
                    // Add your code for when the switch is turned off
                    ClockActivity.this.setOnoff(0);
                }
            }
        });
        RadioGridGroup radioGroup = (RadioGridGroup) findViewById(R.id.radioGroupPanelType);
        this.panelTypeRadioGroup = radioGroup;
        radioGroup.setOnCheckedChangeListener(new RadioGridGroup.OnCheckedChangeListener() {

            public void onCheckedChanged(RadioGridGroup radioGroup, int i) {
                if (ClockActivity.this.digitalButton.isChecked()) {
                    Log.e("Clock", "digitalButton clicked");
                    ClockActivity.this.setPanelType(0);
                }
                if (ClockActivity.this.symbolButton.isChecked()) {
                    Log.e("Clock", "symbol clicked");
                    ClockActivity.this.setPanelType(1);
                }
                if (ClockActivity.this.constellationButton.isChecked()) {
                    Log.e("Clock", "constellation clicked");
                    ClockActivity.this.setPanelType(2);
                }
                if (ClockActivity.this.chinesezodicButton.isChecked()) {
                    Log.e("Clock", "chinese clicked");
                    ClockActivity.this.setPanelType(3);
                }
            }
        });
        RadioGroup radioGroup2 = (RadioGroup) findViewById(R.id.radioGroupOnOff);
        this.onOffRadioGroup = radioGroup2;
//        radioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
//            public void onCheckedChanged(RadioGroup radioGroup, int i) {
//                if (ClockActivity.this.onButton.isChecked()) {
//                    Log.e("Clock", "on clicked");
//                    ClockActivity.this.setOnoff(1);
//                }
//                if (ClockActivity.this.offButton.isChecked()) {
//                    Log.e("Clock", "off clicked");
//                    ClockActivity.this.setOnoff(0);
//                }
//            }
//        });



//        final InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
//        EditText editText = (EditText) findViewById(R.id.editTextTextPersonName);
//        this.timeEdit = editText;
//        editText.setOnTouchListener(new View.OnTouchListener() {
//            public boolean onTouch(View view, MotionEvent motionEvent) {
//                ClockActivity.this.timeEdit.setInputType(0);
//                ClockActivity.this.timeEdit.onTouchEvent(motionEvent);
//
//                return true;
//            }
//        });
//        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

    }

    /* access modifiers changed from: private */
    public void setColor(int i) {
        byte[] bArr = {98, 0, 0, 0, 3};
        if (i == 1) {
            bArr[1] = 1;
        }
        String str = new String(bArr);
        Intent intent = new Intent("com.machete.circle3d");
        intent.putExtra("TYPE", "Clock");
        intent.putExtra("value", str);
        sendBroadcast(intent);
    }

    /* access modifiers changed from: private */
    public void setOnoff(int i) {
        byte[] bArr = {98, 0, 0, 0, 2};
        if (i == 1) {
            bArr[1] = 1;
        }
        String str = new String(bArr);
        Intent intent = new Intent("com.machete.circle3d");
        intent.putExtra("TYPE", "Clock");
        intent.putExtra("value", str);
        sendBroadcast(intent);
    }

    /* access modifiers changed from: private */
    public void setPanelType(int i) {
        byte[] bArr = {98, 0, 0, 0, 4};
        bArr[1] = (byte) i;
        String str = new String(bArr);
        Intent intent = new Intent("com.machete.circle3d");
        intent.putExtra("TYPE", "Clock");
        intent.putExtra("value", str);
        sendBroadcast(intent);
    }

//    public static byte[] intToBytes(int i) {
//        return String.valueOf(i).getBytes();
//    }
//
//    public void showTimePicker() {
//        this.pvTime = new TimePickerBuilder(this, new OnTimeSelectListener() {
//            @Override
//            public void onTimeSelect(Date date, View v) {
//                boolean unused = ClockActivity.this.isTimeSelectorShow = false;
//                int hours = date.getHours();
//                int minutes = date.getMinutes();
//                int seconds = date.getSeconds();
//                int unused2 = ClockActivity.this.time = (hours * 3600) + (minutes * 60) + seconds;
//                String valueOf = String.valueOf(hours);
//                String valueOf2 = String.valueOf(minutes);
//                String valueOf3 = String.valueOf(seconds);
//                if (valueOf.length() == 1) {
//                    valueOf = "0" + valueOf;
//                }
//                if (valueOf2.length() == 1) {
//                    valueOf2 = "0" + valueOf2;
//                }
//                if (valueOf3.length() == 1) {
//                    valueOf3 = "0" + valueOf3;
//                }
//                ClockActivity.this.timeEdit.setText(valueOf + ":" + valueOf2 + ":" + valueOf3);
//            }
//        }).setSubmitText(getString(R.string.ok)).setCancelText(getString(R.string.pickerview_cancel)).setCancelColor(ViewCompat.MEASURED_STATE_MASK).setSubmitColor(ViewCompat.MEASURED_STATE_MASK).setSubCalSize(16).setType(new boolean[]{false, false, false, true, true, true}).isCenterLabel(false).build();
//
//    }
}
