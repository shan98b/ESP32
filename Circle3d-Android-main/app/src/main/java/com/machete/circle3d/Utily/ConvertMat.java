package com.machete.circle3d.Utily;

import android.graphics.Bitmap;
import androidx.core.view.PointerIconCompat;
import org.opencv.android.Utils;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;
import org.opencv.ml.DTrees;
import org.opencv.videoio.Videoio;

public class ConvertMat {
    public byte Center_Operate_Mode = 0;
    private int Change_Decode_Vedio_Start_Line_Num;
    private int Decode_One_Picture_Operate_Size;
    private int Decode_One_Picture_Target_Size;
    private int Decode_Vedio_Height;
    private boolean Decode_Vedio_Lower_Level_Flag;
    private int Decode_Vedio_Start_Line_Num;
    private int Decode_Vedio_Width;
    public byte Exchange_Mode = 0;
    private final byte[] Gamma_Code = new byte[256];
    private final int[] Lightness_Average_Serial_Array = new int[2048];
    private int Swift_Width_Num;
    private int Switch_Serial_Initial_Num;
    private int Switch_Serial_Num_Add_Five;
    private int Switch_Serial_Num_Add_Four;
    private int Switch_Serial_Num_Add_One;
    private int Switch_Serial_Num_Add_Seven;
    private int Switch_Serial_Num_Add_Six;
    private int Switch_Serial_Num_Add_Three;
    private int Switch_Serial_Num_Add_Two;
    byte[] Target_Bin;
    private int Target_Result_Width;
    private int Target_Result_Width_Eighth;
    private byte[] Three_Fan_File_Formats_Bin;
    private boolean initial_rang_flag;
    private boolean isFirstPhotoInited;
    private Rect selectedRect;
    private int startHeight;
    private int startwidth;
    private int startx;
    private int starty;
    public float targetFPS = 12.0f;
    private float totalScale;
    private Point userPoint;
    private float userRadius;

    public byte[] convert(Bitmap bitmap) {
        byte b;
        byte b2;
        byte b3;
        Mat mat = new Mat();
        Utils.bitmapToMat(bitmap, mat);
        int i = (int) this.selectedRect.size().width;
        int i2 = (int) this.selectedRect.size().width;
        if (!this.isFirstPhotoInited) {
            double d = (double) (i >> 1);
            double d2 = (double) (i2 >> 1);
            Point point = new Point(d, d2);
            if (i < i2) {
                b = 1;
                b3 = 3;
                Imgproc.linearPolar(mat, mat, point, d, 0);
                b2 = 2;
            } else {
                b = 1;
                b3 = 3;
                double d3 = d2;
                b2 = 2;
                Imgproc.linearPolar(mat, mat, point, d3, 0);
            }
            Size size = new Size();
            size.width = (double) this.Decode_Vedio_Width;
            size.height = (double) this.Decode_Vedio_Height;
            this.Three_Fan_File_Formats_Bin = new byte[this.Decode_One_Picture_Target_Size];
            this.Target_Bin = new byte[this.Decode_One_Picture_Operate_Size];
            Imgproc.resize(mat, mat, size);
            Imgproc.cvtColor(mat, mat, b);
            mat.convertTo(mat, CvType.CV_8UC3);
            mat.get(0, 0, this.Target_Bin);
            for (int i3 = 0; i3 < this.Decode_One_Picture_Operate_Size; i3++) {
                byte[] bArr = this.Target_Bin;
                bArr[i3] = this.Gamma_Code[bArr[i3] & 255];
            }
            byte b4 = this.Center_Operate_Mode;
            if (b4 == b2) {
                for (int i4 = 0; i4 < this.Decode_Vedio_Height; i4 += 3) {
                    byte[] bArr2 = this.Target_Bin;
                    int[] iArr = this.Lightness_Average_Serial_Array;
                    bArr2[iArr[i4]] = 0;
                    bArr2[iArr[i4] + b] = 0;
                    bArr2[iArr[i4] + b2] = 0;
                    int i5 = i4 + 1;
                    bArr2[iArr[i5]] = 0;
                    bArr2[iArr[i5] + b] = 0;
                    bArr2[iArr[i5] + b2] = 0;
                    bArr2[iArr[i4] + b3] = 0;
                    bArr2[iArr[i4] + 4] = 0;
                    bArr2[iArr[i4] + 5] = 0;
                    bArr2[iArr[i5] + b3] = 0;
                    bArr2[iArr[i5] + 4] = 0;
                    bArr2[iArr[i5] + 5] = 0;
                }
                for (int i6 = 0; i6 < this.Decode_Vedio_Height; i6 += 4) {
                    byte[] bArr3 = this.Target_Bin;
                    int[] iArr2 = this.Lightness_Average_Serial_Array;
                    bArr3[iArr2[i6] + 6] = 0;
                    bArr3[iArr2[i6] + 7] = 0;
                    bArr3[iArr2[i6] + 8] = 0;
                    int i7 = i6 + 1;
                    bArr3[iArr2[i7] + 6] = 0;
                    bArr3[iArr2[i7] + 7] = 0;
                    bArr3[iArr2[i7] + 8] = 0;
                    int i8 = i6 + 2;
                    bArr3[iArr2[i8] + 6] = 0;
                    bArr3[iArr2[i8] + 7] = 0;
                    bArr3[iArr2[i8] + 8] = 0;
                }
                for (int i9 = 0; i9 < this.Decode_Vedio_Height; i9 += 12) {
                    byte[] bArr4 = this.Target_Bin;
                    int[] iArr3 = this.Lightness_Average_Serial_Array;
                    bArr4[iArr3[i9] + 9] = 0;
                    bArr4[iArr3[i9] + 10] = 0;
                    bArr4[iArr3[i9] + 11] = 0;
                    int i10 = i9 + 2;
                    bArr4[iArr3[i10] + 9] = 0;
                    bArr4[iArr3[i10] + 10] = 0;
                    bArr4[iArr3[i10] + 11] = 0;
                    int i11 = i9 + 4;
                    bArr4[iArr3[i11] + 9] = 0;
                    bArr4[iArr3[i11] + 10] = 0;
                    bArr4[iArr3[i11] + 11] = 0;
                    int i12 = i9 + 6;
                    bArr4[iArr3[i12] + 9] = 0;
                    bArr4[iArr3[i12] + 10] = 0;
                    bArr4[iArr3[i12] + 11] = 0;
                    int i13 = i9 + 7;
                    bArr4[iArr3[i13] + 9] = 0;
                    bArr4[iArr3[i13] + 10] = 0;
                    bArr4[iArr3[i13] + 11] = 0;
                    int i14 = i9 + 9;
                    bArr4[iArr3[i14] + 9] = 0;
                    bArr4[iArr3[i14] + 10] = 0;
                    bArr4[iArr3[i14] + 11] = 0;
                    int i15 = i9 + 11;
                    bArr4[iArr3[i15] + 9] = 0;
                    bArr4[iArr3[i15] + 10] = 0;
                    bArr4[iArr3[i15] + 11] = 0;
                }
                for (int i16 = 0; i16 < this.Decode_Vedio_Height; i16 += 2) {
                    byte[] bArr5 = this.Target_Bin;
                    int[] iArr4 = this.Lightness_Average_Serial_Array;
                    bArr5[iArr4[i16] + 12] = 0;
                    bArr5[iArr4[i16] + 13] = 0;
                    bArr5[iArr4[i16] + 14] = 0;
                }
                for (int i17 = 0; i17 < this.Decode_Vedio_Height; i17 += 3) {
                    byte[] bArr6 = this.Target_Bin;
                    int[] iArr5 = this.Lightness_Average_Serial_Array;
                    bArr6[iArr5[i17] + 15] = 0;
                    bArr6[iArr5[i17] + 16] = 0;
                    bArr6[iArr5[i17] + 17] = 0;
                }
                for (int i18 = 0; i18 < this.Decode_Vedio_Height; i18 += 4) {
                    byte[] bArr7 = this.Target_Bin;
                    int[] iArr6 = this.Lightness_Average_Serial_Array;
                    bArr7[iArr6[i18] + 18] = 0;
                    bArr7[iArr6[i18] + 19] = 0;
                    bArr7[iArr6[i18] + 20] = 0;
                    bArr7[iArr6[i18] + 21] = 0;
                    bArr7[iArr6[i18] + 22] = 0;
                    bArr7[iArr6[i18] + 23] = 0;
                }
                for (int i19 = 0; i19 < this.Decode_Vedio_Height; i19 += 8) {
                    byte[] bArr8 = this.Target_Bin;
                    int[] iArr7 = this.Lightness_Average_Serial_Array;
                    bArr8[iArr7[i19] + 24] = 0;
                    bArr8[iArr7[i19] + 25] = 0;
                    bArr8[iArr7[i19] + 26] = 0;
                    bArr8[iArr7[i19] + 27] = 0;
                    bArr8[iArr7[i19] + 28] = 0;
                    bArr8[iArr7[i19] + 29] = 0;
                    bArr8[iArr7[i19] + 30] = 0;
                    bArr8[iArr7[i19] + 31] = 0;
                    bArr8[iArr7[i19] + 32] = 0;
                    bArr8[iArr7[i19] + 33] = 0;
                    bArr8[iArr7[i19] + 34] = 0;
                    bArr8[iArr7[i19] + 35] = 0;
                    bArr8[iArr7[i19] + 36] = 0;
                    bArr8[iArr7[i19] + 37] = 0;
                    bArr8[iArr7[i19] + 38] = 0;
                    bArr8[iArr7[i19] + 39] = 0;
                    bArr8[iArr7[i19] + 40] = 0;
                    bArr8[iArr7[i19] + 41] = 0;
                }
            } else if (b4 == b) {
                for (int i20 = 0; i20 < this.Decode_Vedio_Height; i20 += 6) {
                    byte[] bArr9 = this.Target_Bin;
                    int[] iArr8 = this.Lightness_Average_Serial_Array;
                    bArr9[iArr8[i20]] = 0;
                    bArr9[iArr8[i20] + b] = 0;
                    bArr9[iArr8[i20] + b2] = 0;
                    int i21 = i20 + 1;
                    bArr9[iArr8[i21]] = 0;
                    bArr9[iArr8[i21] + b] = 0;
                    bArr9[iArr8[i21] + b2] = 0;
                    int i22 = i20 + 2;
                    bArr9[iArr8[i22]] = 0;
                    bArr9[iArr8[i22] + b] = 0;
                    bArr9[iArr8[i22] + b2] = 0;
                    int i23 = i20 + 3;
                    bArr9[iArr8[i23]] = 0;
                    bArr9[iArr8[i23] + b] = 0;
                    bArr9[iArr8[i23] + b2] = 0;
                    int i24 = i20 + 4;
                    bArr9[iArr8[i24]] = 0;
                    bArr9[iArr8[i24] + b] = 0;
                    bArr9[iArr8[i24] + b2] = 0;
                }
                for (int i25 = 0; i25 < this.Decode_Vedio_Height; i25 += 4) {
                    byte[] bArr10 = this.Target_Bin;
                    int[] iArr9 = this.Lightness_Average_Serial_Array;
                    bArr10[iArr9[i25] + b3] = 0;
                    bArr10[iArr9[i25] + 4] = 0;
                    bArr10[iArr9[i25] + 5] = 0;
                    int i26 = i25 + 1;
                    bArr10[iArr9[i26] + b3] = 0;
                    bArr10[iArr9[i26] + 4] = 0;
                    bArr10[iArr9[i26] + 5] = 0;
                    int i27 = i25 + 2;
                    bArr10[iArr9[i27] + b3] = 0;
                    bArr10[iArr9[i27] + 4] = 0;
                    bArr10[iArr9[i27] + 5] = 0;
                }
                for (int i28 = 0; i28 < this.Decode_Vedio_Height; i28 += 12) {
                    byte[] bArr11 = this.Target_Bin;
                    int[] iArr10 = this.Lightness_Average_Serial_Array;
                    bArr11[iArr10[i28] + 6] = 0;
                    bArr11[iArr10[i28] + 7] = 0;
                    bArr11[iArr10[i28] + 8] = 0;
                    int i29 = i28 + 2;
                    bArr11[iArr10[i29] + 6] = 0;
                    bArr11[iArr10[i29] + 7] = 0;
                    bArr11[iArr10[i29] + 8] = 0;
                    int i30 = i28 + 4;
                    bArr11[iArr10[i30] + 6] = 0;
                    bArr11[iArr10[i30] + 7] = 0;
                    bArr11[iArr10[i30] + 8] = 0;
                    int i31 = i28 + 6;
                    bArr11[iArr10[i31] + 6] = 0;
                    bArr11[iArr10[i31] + 7] = 0;
                    bArr11[iArr10[i31] + 8] = 0;
                    int i32 = i28 + 7;
                    bArr11[iArr10[i32] + 6] = 0;
                    bArr11[iArr10[i32] + 7] = 0;
                    bArr11[iArr10[i32] + 8] = 0;
                    int i33 = i28 + 9;
                    bArr11[iArr10[i33] + 6] = 0;
                    bArr11[iArr10[i33] + 7] = 0;
                    bArr11[iArr10[i33] + 8] = 0;
                    int i34 = i28 + 11;
                    bArr11[iArr10[i34] + 6] = 0;
                    bArr11[iArr10[i34] + 7] = 0;
                    bArr11[iArr10[i34] + 8] = 0;
                    bArr11[iArr10[i28] + 9] = 0;
                    bArr11[iArr10[i28] + 10] = 0;
                    bArr11[iArr10[i28] + 11] = 0;
                    bArr11[iArr10[i29] + 9] = 0;
                    bArr11[iArr10[i29] + 10] = 0;
                    bArr11[iArr10[i29] + 11] = 0;
                    bArr11[iArr10[i30] + 9] = 0;
                    bArr11[iArr10[i30] + 10] = 0;
                    bArr11[iArr10[i30] + 11] = 0;
                    bArr11[iArr10[i31] + 9] = 0;
                    bArr11[iArr10[i31] + 10] = 0;
                    bArr11[iArr10[i31] + 11] = 0;
                    bArr11[iArr10[i32] + 9] = 0;
                    bArr11[iArr10[i32] + 10] = 0;
                    bArr11[iArr10[i32] + 11] = 0;
                    bArr11[iArr10[i33] + 9] = 0;
                    bArr11[iArr10[i33] + 10] = 0;
                    bArr11[iArr10[i33] + 11] = 0;
                    bArr11[iArr10[i34] + 9] = 0;
                    bArr11[iArr10[i34] + 10] = 0;
                    bArr11[iArr10[i34] + 11] = 0;
                }
                for (int i35 = 0; i35 < this.Decode_Vedio_Height; i35 += 2) {
                    byte[] bArr12 = this.Target_Bin;
                    int[] iArr11 = this.Lightness_Average_Serial_Array;
                    bArr12[iArr11[i35] + 12] = 0;
                    bArr12[iArr11[i35] + 13] = 0;
                    bArr12[iArr11[i35] + 14] = 0;
                }
                for (int i36 = 0; i36 < this.Decode_Vedio_Height; i36 += 3) {
                    byte[] bArr13 = this.Target_Bin;
                    int[] iArr12 = this.Lightness_Average_Serial_Array;
                    bArr13[iArr12[i36] + 15] = 0;
                    bArr13[iArr12[i36] + 16] = 0;
                    bArr13[iArr12[i36] + 17] = 0;
                }
                for (int i37 = 0; i37 < this.Decode_Vedio_Height; i37 += 4) {
                    byte[] bArr14 = this.Target_Bin;
                    int[] iArr13 = this.Lightness_Average_Serial_Array;
                    bArr14[iArr13[i37] + 18] = 0;
                    bArr14[iArr13[i37] + 19] = 0;
                    bArr14[iArr13[i37] + 20] = 0;
                    bArr14[iArr13[i37] + 21] = 0;
                    bArr14[iArr13[i37] + 22] = 0;
                    bArr14[iArr13[i37] + 23] = 0;
                }
                for (int i38 = 0; i38 < this.Decode_Vedio_Height; i38 += 8) {
                    byte[] bArr15 = this.Target_Bin;
                    int[] iArr14 = this.Lightness_Average_Serial_Array;
                    bArr15[iArr14[i38] + 24] = 0;
                    bArr15[iArr14[i38] + 25] = 0;
                    bArr15[iArr14[i38] + 26] = 0;
                    bArr15[iArr14[i38] + 27] = 0;
                    bArr15[iArr14[i38] + 28] = 0;
                    bArr15[iArr14[i38] + 29] = 0;
                    bArr15[iArr14[i38] + 30] = 0;
                    bArr15[iArr14[i38] + 31] = 0;
                    bArr15[iArr14[i38] + 32] = 0;
                    bArr15[iArr14[i38] + 33] = 0;
                    bArr15[iArr14[i38] + 34] = 0;
                    bArr15[iArr14[i38] + 35] = 0;
                    bArr15[iArr14[i38] + 36] = 0;
                    bArr15[iArr14[i38] + 37] = 0;
                    bArr15[iArr14[i38] + 38] = 0;
                    bArr15[iArr14[i38] + 39] = 0;
                    bArr15[iArr14[i38] + 40] = 0;
                    bArr15[iArr14[i38] + 41] = 0;
                }
            } else {
                int i39 = 0;
                byte b5 = 0;
                byte b6 = 0;
                byte b7 = 0;
                byte b8 = 0;
                byte b9 = 0;
                while (i39 < this.Decode_Vedio_Height) {
                    if (b5 != 0) {
                        byte[] bArr16 = this.Target_Bin;
                        int[] iArr15 = this.Lightness_Average_Serial_Array;
                        bArr16[iArr15[i39]] = 0;
                        bArr16[iArr15[i39] + 1] = 0;
                        bArr16[iArr15[i39] + 2] = 0;
                        if (b6 != 0) {
                            bArr16[iArr15[i39] + 3] = 0;
                            bArr16[iArr15[i39] + 4] = 0;
                            bArr16[iArr15[i39] + 5] = 0;
                            if (b7 != 0) {
                                bArr16[iArr15[i39] + 6] = 0;
                                bArr16[iArr15[i39] + 7] = 0;
                                bArr16[iArr15[i39] + 8] = 0;
                            }
                        }
                    }
                    if (b8 == 0) {
                        byte[] bArr17 = this.Target_Bin;
                        int[] iArr16 = this.Lightness_Average_Serial_Array;
                        bArr17[iArr16[i39] + 9] = 0;
                        bArr17[iArr16[i39] + 10] = 0;
                        bArr17[iArr16[i39] + 11] = 0;
                        if (b9 == 0) {
                            bArr17[iArr16[i39] + 12] = 0;
                            bArr17[iArr16[i39] + 13] = 0;
                            bArr17[iArr16[i39] + 14] = 0;
                        }
                    }
                    byte b10 = (byte) (b9 + 1);
                    b9 = b10 == 12 ? 0 : b10;
                    byte b11 = (byte) (b5 + 1);
                    if (b11 == 24) {
                        b11 = 0;
                    }
                    b6 = (byte) (b6 + 1);
                    if (b6 == 6) {
                        b6 = 0;
                    }
                    b7 = (byte) (b7 + 1);
                    if (b7 == b3) {
                        b7 = 0;
                    }
                    b8 = (byte) (b8 + 1);
                    if (b8 == b2) {
                        b8 = 0;
                    }
                    i39++;
                    b5 = b11;
                }
            }
            int i40 = 0;
            int i41 = 0;
            while (i40 < this.Decode_Vedio_Height) {
                if (this.Decode_Vedio_Start_Line_Num == 0) {
                    this.Decode_Vedio_Start_Line_Num = this.Decode_One_Picture_Target_Size;
                }
                this.Decode_Vedio_Start_Line_Num -= this.Target_Result_Width;
                int i42 = 0;
                int i43 = 0;
                while (i42 < this.Swift_Width_Num) {
                    int i44 = this.Decode_Vedio_Start_Line_Num - i43;
                    int i45 = 0;
                    while (i45 < b3) {
                        int i46 = (i45 << 3) + i41;
                        int i47 = i46 + 1;
                        int i48 = i46 + 2;
                        int i49 = i46 + 3;
                        int i50 = i46 + 4;
                        int i51 = i46 + 5;
                        int i52 = i46 + 6;
                        int i53 = i46 + 7;
                        int i54 = (this.Switch_Serial_Initial_Num - i45) + i44;
                        if (this.Decode_Vedio_Lower_Level_Flag) {
                            byte[] bArr18 = this.Three_Fan_File_Formats_Bin;
                            byte[] bArr19 = this.Target_Bin;
                            bArr18[this.Switch_Serial_Num_Add_Seven + i54] = (byte) ((bArr19[i46] & 1) | ((bArr19[i47] & 1) << 1) | ((bArr19[i48] & 1) << 2) | ((bArr19[i49] & 1) << 3) | ((bArr19[i50] & 1) << 4) | ((bArr19[i51] & 1) << 5) | ((bArr19[i52] & 1) << 6) | ((bArr19[i53] & 1) << 7));
                            bArr18[this.Switch_Serial_Num_Add_Six + i54] = (byte) (((bArr19[i46] & b2) >> b) | (bArr19[i47] & 2) | ((bArr19[i48] & 2) << 1) | ((bArr19[i49] & 2) << 2) | ((bArr19[i50] & 2) << 3) | ((bArr19[i51] & 2) << 4) | ((bArr19[i52] & 2) << 5) | ((bArr19[i53] & b2) << 6));
                        }
                        byte[] bArr20 = this.Three_Fan_File_Formats_Bin;
                        byte[] bArr21 = this.Target_Bin;
                        bArr20[this.Switch_Serial_Num_Add_Five + i54] = (byte) (((bArr21[i46] & 4) >> b2) | ((bArr21[i47] & 4) >> 1) | (bArr21[i48] & 4) | ((bArr21[i49] & 4) << 1) | ((bArr21[i50] & 4) << 2) | ((bArr21[i51] & 4) << 3) | ((bArr21[i52] & 4) << 4) | ((bArr21[i53] & 4) << 5));
                        bArr20[this.Switch_Serial_Num_Add_Four + i54] = (byte) (((bArr21[i46] & 8) >> 3) | ((bArr21[i47] & 8) >> 2) | ((bArr21[i48] & 8) >> 1) | (bArr21[i49] & 8) | ((bArr21[i50] & 8) << 1) | ((bArr21[i51] & 8) << 2) | ((bArr21[i52] & 8) << 3) | ((bArr21[i53] & 8) << 4));
                        bArr20[this.Switch_Serial_Num_Add_Three + i54] = (byte) (((bArr21[i46] & 16) >> 4) | ((bArr21[i47] & 16) >> 3) | ((bArr21[i48] & 16) >> 2) | ((bArr21[i49] & 16) >> 1) | (bArr21[i50] & 16) | ((bArr21[i51] & 16) << 1) | ((bArr21[i52] & 16) << 2) | ((bArr21[i53] & 16) << 3));
                        bArr20[this.Switch_Serial_Num_Add_Two + i54] = (byte) (((bArr21[i46] & 32) >> 5) | ((bArr21[i47] & 32) >> 4) | ((bArr21[i48] & 32) >> 3) | ((bArr21[i49] & 32) >> 2) | ((bArr21[i50] & 32) >> 1) | (bArr21[i51] & 32) | ((bArr21[i52] & 32) << 1) | ((bArr21[i53] & 32) << 2));
                        bArr20[this.Switch_Serial_Num_Add_One + i54] = (byte) (((bArr21[i46] & 64) >> 6) | ((bArr21[i47] & 64) >> 5) | ((bArr21[i48] & 64) >> 4) | ((bArr21[i49] & 64) >> 3) | ((bArr21[i50] & 64) >> 2) | ((bArr21[i51] & 64) >> 1) | (bArr21[i52] & 64) | ((bArr21[i53] & 64) << 1));
                        bArr20[i54] = (byte) (((bArr21[i46] & 128) >> 7) | ((bArr21[i47] & 128) >> 6) | ((bArr21[i48] & 128) >> 5) | ((bArr21[i49] & 128) >> 4) | ((bArr21[i50] & 128) >> 3) | ((bArr21[i51] & 128) >> b2) | ((bArr21[i52] & 128) >> b) | (bArr21[i53] & 128));
                        i45++;
                        b3 = 3;
                    }
                    i41 += 24;
                    i43 += 3;
                    i42++;
                    b3 = 3;
                }
                i40++;
                b3 = 3;
            }
            this.Decode_Vedio_Start_Line_Num -= this.Change_Decode_Vedio_Start_Line_Num;
            while (true) {
                int i55 = this.Decode_Vedio_Start_Line_Num;
                if (i55 >= 0) {
                    break;
                }
                this.Decode_Vedio_Start_Line_Num = i55 + this.Decode_One_Picture_Target_Size;
            }
        } else {
            b2 = 2;
            b = 1;
        }
        if (this.Exchange_Mode == b) {
            int i56 = this.Decode_Vedio_Height * 6;
            byte[] bArr22 = new byte[4];
            int i57 = 2;
            for (int i58 = 0; i58 < i56; i58++) {
                for (byte b12 = 0; b12 < 10; b12 = (byte) (b12 + 1)) {
                    byte[] bArr23 = this.Three_Fan_File_Formats_Bin;
                    bArr22[0] = bArr23[i57];
                    int i59 = i57 + 1;
                    bArr22[b] = bArr23[i59];
                    int i60 = i57 + 2;
                    bArr22[b2] = bArr23[i60];
                    int i61 = i57 + 3;
                    bArr22[3] = bArr23[i61];
                    bArr23[i57] = (byte) ((bArr22[0] & 128) | ((bArr22[b2] & 128) >> b) | ((bArr22[0] & 64) >> b) | ((bArr22[b2] & 64) >> b2) | ((bArr22[0] & 32) >> b2) | ((bArr22[b2] & 32) >> 3) | ((bArr22[0] & 16) >> 3) | ((bArr22[b2] & 16) >> 4));
                    bArr23[i59] = (byte) (((bArr22[0] & 1) << b) | ((bArr22[0] & 8) << 4) | ((bArr22[b2] & 8) << 3) | ((bArr22[0] & 4) << 3) | ((bArr22[b2] & 4) << b2) | ((bArr22[0] & b2) << b2) | ((bArr22[b2] & b2) << b) | (bArr22[b2] & b));
                    bArr23[i60] = (byte) ((bArr22[b] & 128) | ((bArr22[3] & 128) >> b) | ((bArr22[b] & 64) >> b) | ((bArr22[3] & 64) >> b2) | ((bArr22[b] & 32) >> b2) | ((bArr22[3] & 32) >> 3) | ((bArr22[b] & 16) >> 3) | ((bArr22[3] & 16) >> 4));
                    bArr23[i61] = (byte) (((bArr22[b] & 8) << 4) | ((bArr22[3] & 8) << 3) | ((bArr22[b] & 4) << 3) | ((bArr22[3] & 4) << b2) | ((bArr22[b] & b2) << b2) | ((bArr22[3] & b2) << b) | ((bArr22[b] & b) << b) | (bArr22[3] & b));
                    i57 += 4;
                }
                i57 += 2;
            }
        }
        if (this.Exchange_Mode == b2) {
            int i62 = this.Decode_Vedio_Height << 3;
            byte[] bArr24 = new byte[4];
            int i63 = 2;
            for (int i64 = 0; i64 < i62; i64++) {
                for (byte b13 = 0; b13 < 10; b13 = (byte) (b13 + 1)) {
                    byte[] bArr25 = this.Three_Fan_File_Formats_Bin;
                    bArr24[0] = bArr25[i63];
                    int i65 = i63 + 1;
                    bArr24[b] = bArr25[i65];
                    int i66 = i63 + 2;
                    bArr24[b2] = bArr25[i66];
                    int i67 = i63 + 3;
                    bArr24[3] = bArr25[i67];
                    bArr25[i63] = (byte) ((bArr24[0] & 128) | ((bArr24[b2] & 128) >> b) | ((bArr24[0] & 64) >> b) | ((bArr24[b2] & 64) >> b2) | ((bArr24[0] & 32) >> b2) | ((bArr24[b2] & 32) >> 3) | ((bArr24[0] & 16) >> 3) | ((bArr24[b2] & 16) >> 4));
                    bArr25[i65] = (byte) (((bArr24[0] & 1) << b) | ((bArr24[0] & 8) << 4) | ((bArr24[b2] & 8) << 3) | ((bArr24[0] & 4) << 3) | ((bArr24[b2] & 4) << b2) | ((bArr24[0] & b2) << b2) | ((bArr24[b2] & b2) << b) | (bArr24[b2] & b));
                    bArr25[i66] = (byte) ((bArr24[b] & 128) | ((bArr24[3] & 128) >> b) | ((bArr24[b] & 64) >> b) | ((bArr24[3] & 64) >> b2) | ((bArr24[b] & 32) >> b2) | ((bArr24[3] & 32) >> 3) | ((bArr24[b] & 16) >> 3) | ((bArr24[3] & 16) >> 4));
                    bArr25[i67] = (byte) (((bArr24[b] & 8) << 4) | ((bArr24[3] & 8) << 3) | ((bArr24[b] & 4) << 3) | ((bArr24[3] & 4) << b2) | ((bArr24[b] & b2) << b2) | ((bArr24[3] & b2) << b) | ((bArr24[b] & b) << b) | (bArr24[3] & b));
                    i63 += 4;
                }
                i63 += 2;
            }
        }
        if (this.Exchange_Mode == 3) {
            byte[] bArr26 = new byte[4];
            int i68 = this.Decode_Vedio_Height * 576;
            for (int i69 = 0; i69 < i68; i69 += 4) {
                byte[] bArr27 = this.Three_Fan_File_Formats_Bin;
                bArr26[0] = bArr27[i69];
                int i70 = i69 + 1;
                bArr26[b] = bArr27[i70];
                int i71 = i69 + 2;
                bArr26[b2] = bArr27[i71];
                int i72 = i69 + 3;
                bArr26[3] = bArr27[i72];
                bArr27[i69] = (byte) ((bArr26[0] & 128) | ((bArr26[b2] & 128) >> b) | ((bArr26[0] & 64) >> b) | ((bArr26[b2] & 64) >> b2) | ((bArr26[0] & 32) >> b2) | ((bArr26[b2] & 32) >> 3) | ((bArr26[0] & 16) >> 3) | ((bArr26[b2] & 16) >> 4));
                bArr27[i70] = (byte) (((bArr26[0] & 1) << b) | ((bArr26[0] & 8) << 4) | ((bArr26[b2] & 8) << 3) | ((bArr26[0] & 4) << 3) | ((bArr26[b2] & 4) << b2) | ((bArr26[0] & b2) << b2) | ((bArr26[b2] & b2) << b) | (bArr26[b2] & b));
                bArr27[i71] = (byte) ((bArr26[b] & 128) | ((bArr26[3] & 128) >> b) | ((bArr26[b] & 64) >> b) | ((bArr26[3] & 64) >> b2) | ((bArr26[b] & 32) >> b2) | ((bArr26[3] & 32) >> 3) | ((bArr26[b] & 16) >> 3) | ((bArr26[3] & 16) >> 4));
                bArr27[i72] = (byte) (((bArr26[b] & 8) << 4) | ((bArr26[3] & 8) << 3) | ((bArr26[b] & 4) << 3) | ((bArr26[3] & 4) << b2) | ((bArr26[b] & b2) << b2) | ((bArr26[3] & b2) << b) | ((bArr26[b] & b) << b) | (bArr26[3] & b));
            }
        }
        if (this.Exchange_Mode == 4) {
            byte[] bArr28 = new byte[4];
            int i73 = this.Decode_Vedio_Height * 288;
            for (int i74 = 0; i74 < i73; i74 += 4) {
                byte[] bArr29 = this.Three_Fan_File_Formats_Bin;
                bArr28[0] = bArr29[i74];
                int i75 = i74 + 1;
                bArr28[b] = bArr29[i75];
                int i76 = i74 + 2;
                bArr28[b2] = bArr29[i76];
                int i77 = i74 + 3;
                bArr28[3] = bArr29[i77];
                bArr29[i74] = (byte) ((bArr28[0] & 128) | ((bArr28[b2] & 128) >> b) | ((bArr28[0] & 64) >> b) | ((bArr28[b2] & 64) >> b2) | ((bArr28[0] & 32) >> b2) | ((bArr28[b2] & 32) >> 3) | ((bArr28[0] & 16) >> 3) | ((bArr28[b2] & 16) >> 4));
                bArr29[i75] = (byte) (((bArr28[0] & 1) << b) | ((bArr28[0] & 8) << 4) | ((bArr28[b2] & 8) << 3) | ((bArr28[0] & 4) << 3) | ((bArr28[b2] & 4) << b2) | ((bArr28[0] & b2) << b2) | ((bArr28[b2] & b2) << b) | (bArr28[b2] & b));
                bArr29[i76] = (byte) ((bArr28[b] & 128) | ((bArr28[3] & 128) >> b) | ((bArr28[b] & 64) >> b) | ((bArr28[3] & 64) >> b2) | ((bArr28[b] & 32) >> b2) | ((bArr28[3] & 32) >> 3) | ((bArr28[b] & 16) >> 3) | ((bArr28[3] & 16) >> 4));
                bArr29[i77] = (byte) (((bArr28[b] & 8) << 4) | ((bArr28[3] & 8) << 3) | ((bArr28[b] & 4) << 3) | ((bArr28[3] & 4) << b2) | ((bArr28[b] & b2) << b2) | ((bArr28[3] & b2) << b) | ((bArr28[b] & b) << b) | (bArr28[3] & b));
            }
        }
        if (this.Exchange_Mode == 5) {
            int i78 = this.Decode_Vedio_Height << 3;
            byte[] bArr30 = new byte[4];
            int i79 = 2;
            for (int i80 = 0; i80 < i78; i80++) {
                for (byte b14 = 0; b14 < 7; b14 = (byte) (b14 + 1)) {
                    byte[] bArr31 = this.Three_Fan_File_Formats_Bin;
                    bArr30[0] = bArr31[i79];
                    int i81 = i79 + 1;
                    bArr30[b] = bArr31[i81];
                    int i82 = i79 + 2;
                    bArr30[b2] = bArr31[i82];
                    int i83 = i79 + 3;
                    bArr30[3] = bArr31[i83];
                    bArr31[i79] = (byte) ((bArr30[0] & 128) | ((bArr30[b2] & 128) >> b) | ((bArr30[0] & 64) >> b) | ((bArr30[b2] & 64) >> b2) | ((bArr30[0] & 32) >> b2) | ((bArr30[b2] & 32) >> 3) | ((bArr30[0] & 16) >> 3) | ((bArr30[b2] & 16) >> 4));
                    bArr31[i81] = (byte) (((bArr30[0] & 1) << b) | ((bArr30[0] & 8) << 4) | ((bArr30[b2] & 8) << 3) | ((bArr30[0] & 4) << 3) | ((bArr30[b2] & 4) << b2) | ((bArr30[0] & b2) << b2) | ((bArr30[b2] & b2) << b) | (bArr30[b2] & b));
                    bArr31[i82] = (byte) ((bArr30[b] & 128) | ((bArr30[3] & 128) >> b) | ((bArr30[b] & 64) >> b) | ((bArr30[3] & 64) >> b2) | ((bArr30[b] & 32) >> b2) | ((bArr30[3] & 32) >> 3) | ((bArr30[b] & 16) >> 3) | ((bArr30[3] & 16) >> 4));
                    bArr31[i83] = (byte) (((bArr30[b] & 8) << 4) | ((bArr30[3] & 8) << 3) | ((bArr30[b] & 4) << 3) | ((bArr30[3] & 4) << b2) | ((bArr30[b] & b2) << b2) | ((bArr30[3] & b2) << b) | ((bArr30[b] & b) << b) | (bArr30[3] & b));
                    i79 += 4;
                }
                i79 += 2;
            }
        }
        if (this.Exchange_Mode == 6) {
            byte[] bArr32 = new byte[4];
            int i84 = this.Decode_Vedio_Height * 672;
            for (int i85 = 0; i85 < i84; i85 += 4) {
                byte[] bArr33 = this.Three_Fan_File_Formats_Bin;
                bArr32[0] = bArr33[i85];
                int i86 = i85 + 1;
                bArr32[b] = bArr33[i86];
                int i87 = i85 + 2;
                bArr32[b2] = bArr33[i87];
                int i88 = i85 + 3;
                bArr32[3] = bArr33[i88];
                bArr33[i85] = (byte) ((bArr32[0] & 128) | ((bArr32[b2] & 128) >> b) | ((bArr32[0] & 64) >> b) | ((bArr32[b2] & 64) >> b2) | ((bArr32[0] & 32) >> b2) | ((bArr32[b2] & 32) >> 3) | ((bArr32[0] & 16) >> 3) | ((bArr32[b2] & 16) >> 4));
                bArr33[i86] = (byte) (((bArr32[0] & 1) << b) | ((bArr32[0] & 8) << 4) | ((bArr32[b2] & 8) << 3) | ((bArr32[0] & 4) << 3) | ((bArr32[b2] & 4) << b2) | ((bArr32[0] & b2) << b2) | ((bArr32[b2] & b2) << b) | (bArr32[b2] & b));
                bArr33[i87] = (byte) ((bArr32[b] & 128) | ((bArr32[3] & 128) >> b) | ((bArr32[b] & 64) >> b) | ((bArr32[3] & 64) >> b2) | ((bArr32[b] & 32) >> b2) | ((bArr32[3] & 32) >> 3) | ((bArr32[b] & 16) >> 3) | ((bArr32[3] & 16) >> 4));
                bArr33[i88] = (byte) (((bArr32[b] & 8) << 4) | ((bArr32[3] & 8) << 3) | ((bArr32[b] & 4) << 3) | ((bArr32[3] & 4) << b2) | ((bArr32[b] & b2) << b2) | ((bArr32[3] & b2) << b) | ((bArr32[b] & b) << b) | (bArr32[3] & b));
            }
        }
        if (this.Exchange_Mode == 7) {
            byte[] bArr34 = new byte[4];
            int i89 = this.Decode_Vedio_Height * DTrees.PREDICT_MASK;
            for (int i90 = 0; i90 < i89; i90 += 4) {
                byte[] bArr35 = this.Three_Fan_File_Formats_Bin;
                bArr34[0] = bArr35[i90];
                int i91 = i90 + 1;
                bArr34[b] = bArr35[i91];
                int i92 = i90 + 2;
                bArr34[b2] = bArr35[i92];
                int i93 = i90 + 3;
                bArr34[3] = bArr35[i93];
                bArr35[i90] = (byte) ((bArr34[0] & 128) | ((bArr34[b2] & 128) >> b) | ((bArr34[0] & 64) >> b) | ((bArr34[b2] & 64) >> b2) | ((bArr34[0] & 32) >> b2) | ((bArr34[b2] & 32) >> 3) | ((bArr34[0] & 16) >> 3) | ((bArr34[b2] & 16) >> 4));
                bArr35[i91] = (byte) (((bArr34[0] & 1) << b) | ((bArr34[0] & 8) << 4) | ((bArr34[b2] & 8) << 3) | ((bArr34[0] & 4) << 3) | ((bArr34[b2] & 4) << b2) | ((bArr34[0] & b2) << b2) | ((bArr34[b2] & b2) << b) | (bArr34[b2] & b));
                bArr35[i92] = (byte) ((bArr34[b] & 128) | ((bArr34[3] & 128) >> b) | ((bArr34[b] & 64) >> b) | ((bArr34[3] & 64) >> b2) | ((bArr34[b] & 32) >> b2) | ((bArr34[3] & 32) >> 3) | ((bArr34[b] & 16) >> 3) | ((bArr34[3] & 16) >> 4));
                bArr35[i93] = (byte) (((bArr34[b] & 8) << 4) | ((bArr34[3] & 8) << 3) | ((bArr34[b] & 4) << 3) | ((bArr34[3] & 4) << b2) | ((bArr34[b] & b2) << b2) | ((bArr34[3] & b2) << b) | ((bArr34[b] & b) << b) | (bArr34[3] & b));
            }
        }
        if (this.Exchange_Mode == 8) {
            byte[] bArr36 = new byte[4];
            int i94 = this.Decode_Vedio_Height * 144;
            for (int i95 = 0; i95 < i94; i95 += 4) {
                byte[] bArr37 = this.Three_Fan_File_Formats_Bin;
                bArr36[0] = bArr37[i95];
                int i96 = i95 + 1;
                bArr36[b] = bArr37[i96];
                int i97 = i95 + 2;
                bArr36[b2] = bArr37[i97];
                int i98 = i95 + 3;
                bArr36[3] = bArr37[i98];
                bArr37[i95] = (byte) ((bArr36[0] & 128) | ((bArr36[b2] & 128) >> b) | ((bArr36[0] & 64) >> b) | ((bArr36[b2] & 64) >> b2) | ((bArr36[0] & 32) >> b2) | ((bArr36[b2] & 32) >> 3) | ((bArr36[0] & 16) >> 3) | ((bArr36[b2] & 16) >> 4));
                bArr37[i96] = (byte) (((bArr36[0] & 1) << b) | ((bArr36[0] & 8) << 4) | ((bArr36[b2] & 8) << 3) | ((bArr36[0] & 4) << 3) | ((bArr36[b2] & 4) << b2) | ((bArr36[0] & b2) << b2) | ((bArr36[b2] & b2) << b) | (bArr36[b2] & b));
                bArr37[i97] = (byte) ((bArr36[b] & 128) | ((bArr36[3] & 128) >> b) | ((bArr36[b] & 64) >> b) | ((bArr36[3] & 64) >> b2) | ((bArr36[b] & 32) >> b2) | ((bArr36[3] & 32) >> 3) | ((bArr36[b] & 16) >> 3) | ((bArr36[3] & 16) >> 4));
                bArr37[i98] = (byte) (((bArr36[b] & 8) << 4) | ((bArr36[3] & 8) << 3) | ((bArr36[b] & 4) << 3) | ((bArr36[3] & 4) << b2) | ((bArr36[b] & b2) << b2) | ((bArr36[3] & b2) << b) | ((bArr36[b] & b) << b) | (bArr36[3] & b));
            }
        }
        if (this.Exchange_Mode == 9) {
            byte[] bArr38 = new byte[4];
            int i99 = this.Decode_Vedio_Height * 192;
            for (int i100 = 0; i100 < i99; i100 += 4) {
                byte[] bArr39 = this.Three_Fan_File_Formats_Bin;
                bArr38[0] = bArr39[i100];
                int i101 = i100 + 1;
                bArr38[b] = bArr39[i101];
                int i102 = i100 + 2;
                bArr38[b2] = bArr39[i102];
                int i103 = i100 + 3;
                bArr38[3] = bArr39[i103];
                bArr39[i100] = (byte) ((bArr38[0] & 128) | ((bArr38[b2] & 128) >> b) | ((bArr38[0] & 64) >> b) | ((bArr38[b2] & 64) >> b2) | ((bArr38[0] & 32) >> b2) | ((bArr38[b2] & 32) >> 3) | ((bArr38[0] & 16) >> 3) | ((bArr38[b2] & 16) >> 4));
                bArr39[i101] = (byte) (((bArr38[0] & 1) << b) | ((bArr38[0] & 8) << 4) | ((bArr38[b2] & 8) << 3) | ((bArr38[0] & 4) << 3) | ((bArr38[b2] & 4) << b2) | ((bArr38[0] & b2) << b2) | ((bArr38[b2] & b2) << b) | (bArr38[b2] & b));
                bArr39[i102] = (byte) ((bArr38[b] & 128) | ((bArr38[3] & 128) >> b) | ((bArr38[b] & 64) >> b) | ((bArr38[3] & 64) >> b2) | ((bArr38[b] & 32) >> b2) | ((bArr38[3] & 32) >> 3) | ((bArr38[b] & 16) >> 3) | ((bArr38[3] & 16) >> 4));
                bArr39[i103] = (byte) (((bArr38[b] & 8) << 4) | ((bArr38[3] & 8) << 3) | ((bArr38[b] & 4) << 3) | ((bArr38[3] & 4) << b2) | ((bArr38[b] & b2) << b2) | ((bArr38[3] & b2) << b) | ((bArr38[b] & b) << b) | (bArr38[3] & b));
            }
        }
        if (this.Exchange_Mode == 10) {
            int i104 = this.Decode_Vedio_Height << 3;
            byte b15 = 4;
            byte[] bArr40 = new byte[4];
            int i105 = 2;
            int i106 = 0;
            while (i106 < i104) {
                byte b16 = 0;
                while (b16 < b15) {
                    byte[] bArr41 = this.Three_Fan_File_Formats_Bin;
                    bArr40[0] = bArr41[i105];
                    int i107 = i105 + 1;
                    bArr40[b] = bArr41[i107];
                    int i108 = i105 + 2;
                    bArr40[b2] = bArr41[i108];
                    int i109 = i105 + 3;
                    bArr40[3] = bArr41[i109];
                    bArr41[i105] = (byte) ((bArr40[0] & 128) | ((bArr40[b2] & 128) >> b) | ((bArr40[0] & 64) >> b) | ((bArr40[b2] & 64) >> b2) | ((bArr40[0] & 32) >> b2) | ((bArr40[b2] & 32) >> 3) | ((bArr40[0] & 16) >> 3) | ((bArr40[b2] & 16) >> 4));
                    bArr41[i107] = (byte) (((bArr40[0] & 1) << b) | ((bArr40[0] & 8) << 4) | ((bArr40[b2] & 8) << 3) | ((bArr40[0] & 4) << 3) | ((bArr40[b2] & 4) << b2) | ((bArr40[0] & b2) << b2) | ((bArr40[b2] & b2) << b) | (bArr40[b2] & b));
                    bArr41[i108] = (byte) ((bArr40[b] & 128) | ((bArr40[3] & 128) >> b) | ((bArr40[b] & 64) >> b) | ((bArr40[3] & 64) >> b2) | ((bArr40[b] & 32) >> b2) | ((bArr40[3] & 32) >> 3) | ((bArr40[b] & 16) >> 3) | ((bArr40[3] & 16) >> 4));
                    bArr41[i109] = (byte) (((bArr40[b] & 8) << 4) | ((bArr40[3] & 8) << 3) | ((bArr40[b] & 4) << 3) | ((bArr40[3] & 4) << b2) | ((bArr40[b] & b2) << b2) | ((bArr40[3] & b2) << b) | ((bArr40[b] & b) << b) | (bArr40[3] & b));
                    i105 += 4;
                    b16 = (byte) (b16 + 1);
                    b15 = 4;
                }
                i105 += 2;
                i106++;
                b15 = 4;
            }
        }
        if (this.Exchange_Mode == 11) {
            int i110 = this.Decode_Vedio_Height * 6;
            byte b17 = 4;
            byte[] bArr42 = new byte[4];
            int i111 = 2;
            int i112 = 0;
            while (i112 < i110) {
                byte b18 = 0;
                while (b18 < b17) {
                    byte[] bArr43 = this.Three_Fan_File_Formats_Bin;
                    bArr42[0] = bArr43[i111];
                    int i113 = i111 + 1;
                    bArr42[b] = bArr43[i113];
                    int i114 = i111 + 2;
                    bArr42[b2] = bArr43[i114];
                    int i115 = i111 + 3;
                    bArr42[3] = bArr43[i115];
                    bArr43[i111] = (byte) ((bArr42[0] & 128) | ((bArr42[b2] & 128) >> b) | ((bArr42[0] & 64) >> b) | ((bArr42[b2] & 64) >> b2) | ((bArr42[0] & 32) >> b2) | ((bArr42[b2] & 32) >> 3) | ((bArr42[0] & 16) >> 3) | ((bArr42[b2] & 16) >> 4));
                    bArr43[i113] = (byte) (((bArr42[0] & 8) << 4) | ((bArr42[b2] & 8) << 3) | ((bArr42[0] & 4) << 3) | ((bArr42[b2] & 4) << b2) | ((bArr42[0] & b2) << b2) | ((bArr42[b2] & b2) << b) | ((bArr42[0] & b) << b) | (bArr42[b2] & b));
                    bArr43[i114] = (byte) ((bArr42[b] & 128) | ((bArr42[3] & 128) >> b) | ((bArr42[b] & 64) >> b) | ((bArr42[3] & 64) >> b2) | ((bArr42[b] & 32) >> b2) | ((bArr42[3] & 32) >> 3) | ((bArr42[b] & 16) >> 3) | ((bArr42[3] & 16) >> 4));
                    bArr43[i115] = (byte) (((bArr42[b] & 8) << 4) | ((bArr42[3] & 8) << 3) | ((bArr42[b] & 4) << 3) | ((bArr42[3] & 4) << b2) | ((bArr42[b] & b2) << b2) | ((bArr42[3] & b2) << b) | ((bArr42[b] & b) << b) | (bArr42[3] & b));
                    i111 += 4;
                    b18 = (byte) (b18 + 1);
                    b17 = 4;
                }
                i111 += 2;
                i112++;
                b17 = 4;
            }
        }
        return this.Three_Fan_File_Formats_Bin;
    }

    public void Set_Device_Config(int i) {
        int i2 = 0;
        switch (i) {
            case 1:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 0;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 144;
                this.Decode_Vedio_Height = PointerIconCompat.TYPE_GRAB;
                this.Target_Result_Width = Videoio.CAP_PROP_XI_DECIMATION_VERTICAL;
                this.Swift_Width_Num = 144 / 8;
                this.Switch_Serial_Initial_Num = (Videoio.CAP_PROP_XI_DECIMATION_VERTICAL / 8) - 1;
                int i3 = Videoio.CAP_PROP_XI_DECIMATION_VERTICAL / 8;
                this.Target_Result_Width_Eighth = i3;
                this.Switch_Serial_Num_Add_One = i3;
                this.Switch_Serial_Num_Add_Two = i3 * 2;
                this.Switch_Serial_Num_Add_Three = i3 * 3;
                this.Switch_Serial_Num_Add_Four = i3 * 4;
                this.Switch_Serial_Num_Add_Five = i3 * 5;
                this.Switch_Serial_Num_Add_Six = i3 * 6;
                this.Switch_Serial_Num_Add_Seven = i3 * 7;
                this.Decode_One_Picture_Operate_Size = 440640;
                this.Decode_One_Picture_Target_Size = 440640;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 2:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 0;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 192;
                this.Decode_Vedio_Height = Videoio.CAP_DSHOW;
                this.Target_Result_Width = 576;
                this.Swift_Width_Num = 192 / 8;
                this.Switch_Serial_Initial_Num = (576 / 8) - 1;
                int i4 = 576 / 8;
                this.Target_Result_Width_Eighth = i4;
                this.Switch_Serial_Num_Add_One = i4;
                this.Switch_Serial_Num_Add_Two = i4 * 2;
                this.Switch_Serial_Num_Add_Three = i4 * 3;
                this.Switch_Serial_Num_Add_Four = i4 * 4;
                this.Switch_Serial_Num_Add_Five = i4 * 5;
                this.Switch_Serial_Num_Add_Six = i4 * 6;
                this.Switch_Serial_Num_Add_Seven = i4 * 7;
                this.Decode_One_Picture_Operate_Size = 403200;
                this.Decode_One_Picture_Target_Size = 403200;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 3:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 0;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 128;
                this.Decode_Vedio_Height = 640;
                this.Target_Result_Width = 384;
                this.Swift_Width_Num = 128 / 8;
                this.Switch_Serial_Initial_Num = (384 / 8) - 1;
                int i5 = 384 / 8;
                this.Target_Result_Width_Eighth = i5;
                this.Switch_Serial_Num_Add_One = i5;
                this.Switch_Serial_Num_Add_Two = i5 * 2;
                this.Switch_Serial_Num_Add_Three = i5 * 3;
                this.Switch_Serial_Num_Add_Four = i5 * 4;
                this.Switch_Serial_Num_Add_Five = i5 * 5;
                this.Switch_Serial_Num_Add_Six = i5 * 6;
                this.Switch_Serial_Num_Add_Seven = i5 * 7;
                this.Decode_One_Picture_Operate_Size = 245760;
                this.Decode_One_Picture_Target_Size = 245760;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 206976;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 4:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 0;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 256;
                this.Decode_Vedio_Height = PointerIconCompat.TYPE_GRAB;
                this.Target_Result_Width = DTrees.PREDICT_MASK;
                this.Swift_Width_Num = 256 / 8;
                this.Switch_Serial_Initial_Num = (DTrees.PREDICT_MASK / 8) - 1;
                int i6 = DTrees.PREDICT_MASK / 8;
                this.Target_Result_Width_Eighth = i6;
                this.Switch_Serial_Num_Add_One = i6;
                this.Switch_Serial_Num_Add_Two = i6 * 2;
                this.Switch_Serial_Num_Add_Three = i6 * 3;
                this.Switch_Serial_Num_Add_Four = i6 * 4;
                this.Switch_Serial_Num_Add_Five = i6 * 5;
                this.Switch_Serial_Num_Add_Six = i6 * 6;
                this.Switch_Serial_Num_Add_Seven = i6 * 7;
                this.Decode_One_Picture_Operate_Size = 783360;
                this.Decode_One_Picture_Target_Size = 783360;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 657408;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 5:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 8;
                this.targetFPS = 8.0f;
                this.Decode_Vedio_Lower_Level_Flag = false;
                this.Decode_Vedio_Width = 64;
                this.Decode_Vedio_Height = 512;
                this.Target_Result_Width = 144;
                this.Swift_Width_Num = 64 / 8;
                this.Switch_Serial_Initial_Num = (144 / 6) - 1;
                int i7 = 144 / 6;
                this.Target_Result_Width_Eighth = i7;
                this.Switch_Serial_Num_Add_One = i7;
                this.Switch_Serial_Num_Add_Two = i7 * 2;
                this.Switch_Serial_Num_Add_Three = i7 * 3;
                this.Switch_Serial_Num_Add_Four = i7 * 4;
                this.Switch_Serial_Num_Add_Five = i7 * 5;
                this.Switch_Serial_Num_Add_Six = i7 * 6;
                this.Switch_Serial_Num_Add_Seven = i7 * 7;
                this.Decode_One_Picture_Operate_Size = 98304;
                this.Decode_One_Picture_Target_Size = 73728;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = ((this.Target_Result_Width * i2) / 3) << 2;
                    i2++;
                }
                return;
            case 6:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 5;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 80;
                this.Decode_Vedio_Height = 512;
                this.Target_Result_Width = 240;
                this.Swift_Width_Num = 80 / 8;
                this.Switch_Serial_Initial_Num = (240 / 8) - 1;
                int i8 = 240 / 8;
                this.Target_Result_Width_Eighth = i8;
                this.Switch_Serial_Num_Add_One = i8;
                this.Switch_Serial_Num_Add_Two = i8 * 2;
                this.Switch_Serial_Num_Add_Three = i8 * 3;
                this.Switch_Serial_Num_Add_Four = i8 * 4;
                this.Switch_Serial_Num_Add_Five = i8 * 5;
                this.Switch_Serial_Num_Add_Six = i8 * 6;
                this.Switch_Serial_Num_Add_Seven = i8 * 7;
                this.Decode_One_Picture_Operate_Size = 122880;
                this.Decode_One_Picture_Target_Size = 122880;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 7:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 0;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 136;
                this.Decode_Vedio_Height = 1024;
                this.Target_Result_Width = Videoio.CAP_PROP_XI_GPI_LEVEL;
                this.Swift_Width_Num = 136 / 8;
                this.Switch_Serial_Initial_Num = (Videoio.CAP_PROP_XI_GPI_LEVEL / 8) - 1;
                int i9 = Videoio.CAP_PROP_XI_GPI_LEVEL / 8;
                this.Target_Result_Width_Eighth = i9;
                this.Switch_Serial_Num_Add_One = i9;
                this.Switch_Serial_Num_Add_Two = i9 * 2;
                this.Switch_Serial_Num_Add_Three = i9 * 3;
                this.Switch_Serial_Num_Add_Four = i9 * 4;
                this.Switch_Serial_Num_Add_Five = i9 * 5;
                this.Switch_Serial_Num_Add_Six = i9 * 6;
                this.Switch_Serial_Num_Add_Seven = i9 * 7;
                this.Decode_One_Picture_Operate_Size = 417792;
                this.Decode_One_Picture_Target_Size = 417792;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 8:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 0;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 224;
                this.Decode_Vedio_Height = 1152;
                this.Target_Result_Width = 672;
                this.Swift_Width_Num = 224 / 8;
                this.Switch_Serial_Initial_Num = (672 / 8) - 1;
                int i10 = 672 / 8;
                this.Target_Result_Width_Eighth = i10;
                this.Switch_Serial_Num_Add_One = i10;
                this.Switch_Serial_Num_Add_Two = i10 * 2;
                this.Switch_Serial_Num_Add_Three = i10 * 3;
                this.Switch_Serial_Num_Add_Four = i10 * 4;
                this.Switch_Serial_Num_Add_Five = i10 * 5;
                this.Switch_Serial_Num_Add_Six = i10 * 6;
                this.Switch_Serial_Num_Add_Seven = i10 * 7;
                this.Decode_One_Picture_Operate_Size = 774144;
                this.Decode_One_Picture_Target_Size = 774144;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 649152;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 9:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 0;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 128;
                this.Decode_Vedio_Height = 1024;
                this.Target_Result_Width = 384;
                this.Swift_Width_Num = 128 / 8;
                this.Switch_Serial_Initial_Num = (384 / 8) - 1;
                int i11 = 384 / 8;
                this.Target_Result_Width_Eighth = i11;
                this.Switch_Serial_Num_Add_One = i11;
                this.Switch_Serial_Num_Add_Two = i11 * 2;
                this.Switch_Serial_Num_Add_Three = i11 * 3;
                this.Switch_Serial_Num_Add_Four = i11 * 4;
                this.Switch_Serial_Num_Add_Five = i11 * 5;
                this.Switch_Serial_Num_Add_Six = i11 * 6;
                this.Switch_Serial_Num_Add_Seven = i11 * 7;
                this.Decode_One_Picture_Operate_Size = 393216;
                this.Decode_One_Picture_Target_Size = 393216;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 10:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 0;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 192;
                this.Decode_Vedio_Height = 1152;
                this.Target_Result_Width = 576;
                this.Swift_Width_Num = 192 / 8;
                this.Switch_Serial_Initial_Num = (576 / 8) - 1;
                int i12 = 576 / 8;
                this.Target_Result_Width_Eighth = i12;
                this.Switch_Serial_Num_Add_One = i12;
                this.Switch_Serial_Num_Add_Two = i12 * 2;
                this.Switch_Serial_Num_Add_Three = i12 * 3;
                this.Switch_Serial_Num_Add_Four = i12 * 4;
                this.Switch_Serial_Num_Add_Five = i12 * 5;
                this.Switch_Serial_Num_Add_Six = i12 * 6;
                this.Switch_Serial_Num_Add_Seven = i12 * 7;
                this.Decode_One_Picture_Operate_Size = 663552;
                this.Decode_One_Picture_Target_Size = 663552;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 419328;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 11:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 1;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = false;
                this.Decode_Vedio_Width = 112;
                this.Decode_Vedio_Height = 512;
                this.Target_Result_Width = 252;
                this.Swift_Width_Num = 112 / 8;
                this.Switch_Serial_Initial_Num = (252 / 6) - 1;
                int i13 = 252 / 6;
                this.Target_Result_Width_Eighth = i13;
                this.Switch_Serial_Num_Add_One = i13;
                this.Switch_Serial_Num_Add_Two = i13 * 2;
                this.Switch_Serial_Num_Add_Three = i13 * 3;
                this.Switch_Serial_Num_Add_Four = i13 * 4;
                this.Switch_Serial_Num_Add_Five = i13 * 5;
                this.Switch_Serial_Num_Add_Six = i13 * 6;
                this.Switch_Serial_Num_Add_Seven = i13 * 7;
                this.Decode_One_Picture_Operate_Size = 172032;
                this.Decode_One_Picture_Target_Size = 129024;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = ((this.Target_Result_Width * i2) / 3) << 2;
                    i2++;
                }
                return;
            case 12:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 2;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 112;
                this.Decode_Vedio_Height = 512;
                this.Target_Result_Width = 336;
                this.Swift_Width_Num = 112 / 8;
                this.Switch_Serial_Initial_Num = (336 / 8) - 1;
                int i14 = 336 / 8;
                this.Target_Result_Width_Eighth = i14;
                this.Switch_Serial_Num_Add_One = i14;
                this.Switch_Serial_Num_Add_Two = i14 * 2;
                this.Switch_Serial_Num_Add_Three = i14 * 3;
                this.Switch_Serial_Num_Add_Four = i14 * 4;
                this.Switch_Serial_Num_Add_Five = i14 * 5;
                this.Switch_Serial_Num_Add_Six = i14 * 6;
                this.Switch_Serial_Num_Add_Seven = i14 * 7;
                this.Decode_One_Picture_Operate_Size = 172032;
                this.Decode_One_Picture_Target_Size = 172032;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 13:
                this.Center_Operate_Mode = 1;
                this.Exchange_Mode = 3;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 192;
                this.Decode_Vedio_Height = 1536;
                this.Target_Result_Width = 576;
                this.Swift_Width_Num = 192 / 8;
                this.Switch_Serial_Initial_Num = (576 / 8) - 1;
                int i15 = 576 / 8;
                this.Target_Result_Width_Eighth = i15;
                this.Switch_Serial_Num_Add_One = i15;
                this.Switch_Serial_Num_Add_Two = i15 * 2;
                this.Switch_Serial_Num_Add_Three = i15 * 3;
                this.Switch_Serial_Num_Add_Four = i15 * 4;
                this.Switch_Serial_Num_Add_Five = i15 * 5;
                this.Switch_Serial_Num_Add_Six = i15 * 6;
                this.Switch_Serial_Num_Add_Seven = i15 * 7;
                this.Decode_One_Picture_Operate_Size = 884736;
                this.Decode_One_Picture_Target_Size = 884736;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 741888;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 14:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 4;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = false;
                this.Decode_Vedio_Width = 128;
                this.Decode_Vedio_Height = 512;
                this.Target_Result_Width = 288;
                this.Swift_Width_Num = 128 / 8;
                this.Switch_Serial_Initial_Num = (288 / 6) - 1;
                int i16 = 288 / 6;
                this.Target_Result_Width_Eighth = i16;
                this.Switch_Serial_Num_Add_One = i16;
                this.Switch_Serial_Num_Add_Two = i16 * 2;
                this.Switch_Serial_Num_Add_Three = i16 * 3;
                this.Switch_Serial_Num_Add_Four = i16 * 4;
                this.Switch_Serial_Num_Add_Five = i16 * 5;
                this.Switch_Serial_Num_Add_Six = i16 * 6;
                this.Switch_Serial_Num_Add_Seven = i16 * 7;
                this.Decode_One_Picture_Operate_Size = 196608;
                this.Decode_One_Picture_Target_Size = 147456;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = ((this.Target_Result_Width * i2) / 3) << 2;
                    i2++;
                }
                return;
            case 15:
                this.Center_Operate_Mode = 1;
                this.Exchange_Mode = 6;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 224;
                this.Decode_Vedio_Height = 1152;
                this.Target_Result_Width = 672;
                this.Swift_Width_Num = 224 / 8;
                this.Switch_Serial_Initial_Num = (672 / 8) - 1;
                int i17 = 672 / 8;
                this.Target_Result_Width_Eighth = i17;
                this.Switch_Serial_Num_Add_One = i17;
                this.Switch_Serial_Num_Add_Two = i17 * 2;
                this.Switch_Serial_Num_Add_Three = i17 * 3;
                this.Switch_Serial_Num_Add_Four = i17 * 4;
                this.Switch_Serial_Num_Add_Five = i17 * 5;
                this.Switch_Serial_Num_Add_Six = i17 * 6;
                this.Switch_Serial_Num_Add_Seven = i17 * 7;
                this.Decode_One_Picture_Operate_Size = 774144;
                this.Decode_One_Picture_Target_Size = 774144;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 649152;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 16:
                this.Center_Operate_Mode = 2;
                this.Exchange_Mode = 7;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 256;
                this.Decode_Vedio_Height = PointerIconCompat.TYPE_GRAB;
                this.Target_Result_Width = DTrees.PREDICT_MASK;
                this.Swift_Width_Num = 256 / 8;
                this.Switch_Serial_Initial_Num = (DTrees.PREDICT_MASK / 8) - 1;
                int i18 = DTrees.PREDICT_MASK / 8;
                this.Target_Result_Width_Eighth = i18;
                this.Switch_Serial_Num_Add_One = i18;
                this.Switch_Serial_Num_Add_Two = i18 * 2;
                this.Switch_Serial_Num_Add_Three = i18 * 3;
                this.Switch_Serial_Num_Add_Four = i18 * 4;
                this.Switch_Serial_Num_Add_Five = i18 * 5;
                this.Switch_Serial_Num_Add_Six = i18 * 6;
                this.Switch_Serial_Num_Add_Seven = i18 * 7;
                this.Decode_One_Picture_Operate_Size = 783360;
                this.Decode_One_Picture_Target_Size = 783360;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 657408;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 17:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 9;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 64;
                this.Decode_Vedio_Height = 512;
                this.Target_Result_Width = 192;
                this.Swift_Width_Num = 64 / 8;
                this.Switch_Serial_Initial_Num = (192 / 8) - 1;
                int i19 = 192 / 8;
                this.Target_Result_Width_Eighth = i19;
                this.Switch_Serial_Num_Add_One = i19;
                this.Switch_Serial_Num_Add_Two = i19 * 2;
                this.Switch_Serial_Num_Add_Three = i19 * 3;
                this.Switch_Serial_Num_Add_Four = i19 * 4;
                this.Switch_Serial_Num_Add_Five = i19 * 5;
                this.Switch_Serial_Num_Add_Six = i19 * 6;
                this.Switch_Serial_Num_Add_Seven = i19 * 7;
                this.Decode_One_Picture_Operate_Size = 98304;
                this.Decode_One_Picture_Target_Size = 98304;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 18:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 10;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 48;
                this.Decode_Vedio_Height = 512;
                this.Target_Result_Width = 144;
                this.Swift_Width_Num = 48 / 8;
                this.Switch_Serial_Initial_Num = (144 / 8) - 1;
                int i20 = 144 / 8;
                this.Target_Result_Width_Eighth = i20;
                this.Switch_Serial_Num_Add_One = i20;
                this.Switch_Serial_Num_Add_Two = i20 * 2;
                this.Switch_Serial_Num_Add_Three = i20 * 3;
                this.Switch_Serial_Num_Add_Four = i20 * 4;
                this.Switch_Serial_Num_Add_Five = i20 * 5;
                this.Switch_Serial_Num_Add_Six = i20 * 6;
                this.Switch_Serial_Num_Add_Seven = i20 * 7;
                this.Decode_One_Picture_Operate_Size = 73728;
                this.Decode_One_Picture_Target_Size = 73728;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            case 19:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 11;
                this.targetFPS = 8.0f;
                this.Decode_Vedio_Lower_Level_Flag = false;
                this.Decode_Vedio_Width = 48;
                this.Decode_Vedio_Height = 512;
                this.Target_Result_Width = 108;
                this.Swift_Width_Num = 48 / 8;
                this.Switch_Serial_Initial_Num = (108 / 6) - 1;
                int i21 = 108 / 6;
                this.Target_Result_Width_Eighth = i21;
                this.Switch_Serial_Num_Add_One = i21;
                this.Switch_Serial_Num_Add_Two = i21 * 2;
                this.Switch_Serial_Num_Add_Three = i21 * 3;
                this.Switch_Serial_Num_Add_Four = i21 * 4;
                this.Switch_Serial_Num_Add_Five = i21 * 5;
                this.Switch_Serial_Num_Add_Six = i21 * 6;
                this.Switch_Serial_Num_Add_Seven = i21 * 7;
                this.Decode_One_Picture_Operate_Size = 73728;
                this.Decode_One_Picture_Target_Size = 55296;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 0;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = ((this.Target_Result_Width * i2) / 3) << 2;
                    i2++;
                }
                return;
            case 20:
                this.Center_Operate_Mode = 1;
                this.Exchange_Mode = 7;
                this.targetFPS = 12.0f;
                this.Decode_Vedio_Lower_Level_Flag = true;
                this.Decode_Vedio_Width = 256;
                this.Decode_Vedio_Height = PointerIconCompat.TYPE_GRAB;
                this.Target_Result_Width = DTrees.PREDICT_MASK;
                this.Swift_Width_Num = 256 / 8;
                this.Switch_Serial_Initial_Num = (DTrees.PREDICT_MASK / 8) - 1;
                int i22 = DTrees.PREDICT_MASK / 8;
                this.Target_Result_Width_Eighth = i22;
                this.Switch_Serial_Num_Add_One = i22;
                this.Switch_Serial_Num_Add_Two = i22 * 2;
                this.Switch_Serial_Num_Add_Three = i22 * 3;
                this.Switch_Serial_Num_Add_Four = i22 * 4;
                this.Switch_Serial_Num_Add_Five = i22 * 5;
                this.Switch_Serial_Num_Add_Six = i22 * 6;
                this.Switch_Serial_Num_Add_Seven = i22 * 7;
                this.Decode_One_Picture_Operate_Size = 783360;
                this.Decode_One_Picture_Target_Size = 783360;
                this.Decode_Vedio_Start_Line_Num = 0;
                this.Change_Decode_Vedio_Start_Line_Num = 657408;
                while (i2 < this.Decode_Vedio_Height) {
                    this.Lightness_Average_Serial_Array[i2] = this.Target_Result_Width * i2;
                    i2++;
                }
                return;
            default:
                this.Center_Operate_Mode = 0;
                this.Exchange_Mode = 0;
                this.targetFPS = 12.0f;
                return;
        }
    }

    public void adjustGamma(int i) {
        int i2 = 0;
        if (i == 0) {
            while (i2 < 256) {
                int i3 = i2 + 1;
                this.Gamma_Code[i2] = (byte) (((i2 * i3) * i3) >> 16);
                i2 = i3;
            }
        } else if (i == 1) {
            while (i2 < 256) {
                int i4 = i2 + 1;
                this.Gamma_Code[i2] = (byte) ((i2 * i4) >> 8);
                i2 = i4;
            }
        } else {
            while (i2 < 256) {
                if (i2 > 180) {
                    this.Gamma_Code[i2] = -1;
                } else {
                    this.Gamma_Code[i2] = (byte) (((i2 + 1) * i2) >> 7);
                }
                i2++;
            }
        }
    }

    public void prePareForConvert(Rect rect, int i, int i2, int i3, int i4) {
        this.selectedRect = rect;
        this.isFirstPhotoInited = false;
        this.initial_rang_flag = true;
        this.startx = i;
        this.starty = i2;
        this.startwidth = i3;
        this.startHeight = i4;
    }

    public float Get_Current_FPS() {
        return this.targetFPS;
    }
}
