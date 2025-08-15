package com.machete.circle3d.Utily.fontmanager;

import android.graphics.Typeface;
import java.util.Locale;

public class RTTypeface implements Comparable<RTTypeface> {
    protected String mName;
    private Typeface mTypeface;

    public RTTypeface(String str, Typeface typeface) {
        if (str == null) {
            throw new IllegalArgumentException("fontName mustn't be null");
        } else if (typeface != null) {
            this.mName = str;
            this.mTypeface = typeface;
        } else {
            throw new IllegalArgumentException("typeface mustn't be null");
        }
    }

    protected RTTypeface() {
    }

    /* access modifiers changed from: protected */
    public void setName(String str) {
        this.mName = str;
    }

    public String getName() {
        return this.mName;
    }

    public Typeface getTypeface() {
        return this.mTypeface;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RTTypeface)) {
            return false;
        }
        return this.mName.equalsIgnoreCase(((RTTypeface) obj).getName());
    }

    public int compareTo(RTTypeface rTTypeface) {
        Locale locale = Locale.getDefault();
        return this.mName.toLowerCase(locale).compareTo(rTTypeface.getName().toLowerCase(locale));
    }
}
