package com.machete.circle3d.Utily;

public class AngleUtil {
    public static int getRotationBetweenLines(float f, float f2, float f3, float f4) {
        double d = ((double) (f2 - f2)) / ((double) ((2.0f * f) - f));
        double d2 = ((double) (f4 - f2)) / ((double) (f3 - f));
        double d3 = 180.0d;
        double atan = (Math.atan(Math.abs(d - d2) / ((d * d2) + 1.0d)) / 3.141592653589793d) * 180.0d;
        double d4 = 90.0d;
        int i = (f3 > f ? 1 : (f3 == f ? 0 : -1));
        if (i <= 0 || f4 >= f2) {
            if (i <= 0 || f4 <= f2) {
                d4 = 270.0d;
                int i2 = (f3 > f ? 1 : (f3 == f ? 0 : -1));
                if (i2 >= 0 || f4 <= f2) {
                    if (i2 >= 0 || f4 >= f2) {
                        if ((i == 0 && f4 < f2) || i != 0 || f4 <= f2) {
                            d3 = 0.0d;
                        }
                        return (int) d3;
                    }
                }
            }
            d3 = atan + d4;
            return (int) d3;
        }
        d3 = d4 - atan;
        return (int) d3;
    }
}
