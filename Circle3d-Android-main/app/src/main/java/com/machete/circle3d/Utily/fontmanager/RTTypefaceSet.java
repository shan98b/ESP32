package com.machete.circle3d.Utily.fontmanager;

import java.util.Iterator;
import java.util.TreeSet;

public class RTTypefaceSet extends TreeSet<RTTypeface> {
    private final RTTypeface tmp = new RTTypeface();

    /* access modifiers changed from: package-private */
    public RTTypeface get(String str) {
        if (!contains(str)) {
            return null;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            RTTypeface rTTypeface = (RTTypeface) it.next();
            if (rTTypeface.getName().equals(str)) {
                return rTTypeface;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public boolean contains(String str) {
        this.tmp.setName(str);
        return contains(this.tmp);
    }
}
