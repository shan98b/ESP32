package com.machete.circle3d.Utily.fontmanager;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import com.machete.circle3d.Utily.fontmanager.io.FilenameUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeMap;

public class FontManager {
    private static final RTTypefaceSet ALL_FONTS = new RTTypefaceSet() {
        /* access modifiers changed from: package-private */
        public RTTypeface get(String str) {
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
            return get(str) != null;
        }
    };
    private static final Map<String, String> ASSET_FONTS_BY_NAME = new TreeMap();
    private static final String[] FONT_DIRS = {"/system/fonts", "/system/font", "/data/fonts"};
    private static final Map<String, String> SYSTEM_FONTS_BY_NAME = new TreeMap();
    private static final Map<String, String> SYSTEM_FONTS_BY_PATH = new TreeMap();

    public static void preLoadFonts(Context context) {
    }

    public static SortedSet<RTTypeface> getFonts(Context context) {
        Map<String, String> assetFonts = getAssetFonts(context);
        AssetManager assets = context.getResources().getAssets();
        for (String next : assetFonts.keySet()) {
            String str = assetFonts.get(next);
            RTTypefaceSet rTTypefaceSet = ALL_FONTS;
            if (!rTTypefaceSet.contains(next)) {
                try {
                    rTTypefaceSet.add(new RTTypeface(next, Typeface.createFromAsset(assets, str)));
                } catch (Exception unused) {
                }
            }
        }
        Map<String, String> systemFonts = getSystemFonts();
        for (String next2 : systemFonts.keySet()) {
            String str2 = systemFonts.get(next2);
            RTTypefaceSet rTTypefaceSet2 = ALL_FONTS;
            if (!rTTypefaceSet2.contains(next2)) {
                try {
                    rTTypefaceSet2.add(new RTTypeface(next2, Typeface.createFromFile(str2)));
                } catch (Exception unused2) {
                }
            }
        }
        return ALL_FONTS;
    }

    public static RTTypeface getTypeface(String str) {
        return ALL_FONTS.get(str);
    }

    private static Map<String, String> getAssetFonts(Context context) {
        Map<String, String> map;
        Map<String, String> map2 = ASSET_FONTS_BY_NAME;
        synchronized (map2) {
            if (map2.isEmpty()) {
                AssetManager assets = context.getResources().getAssets();
                Collection<String> assetIndex = AssetIndex.getAssetIndex(context);
                if (assetIndex == null || assetIndex.isEmpty()) {
                    assetIndex = listFontFiles(context.getResources());
                }
                for (String str : assetIndex) {
                    if (str.toLowerCase(Locale.getDefault()).endsWith("ttf")) {
                        String fontName = TTFAnalyzer.getFontName(assets, str);
                        if (fontName == null) {
                            fontName = getFileName(str);
                        }
                        ASSET_FONTS_BY_NAME.put(fontName, str);
                    }
                }
            }
            map = ASSET_FONTS_BY_NAME;
        }
        return map;
    }

    private static Collection<String> listFontFiles(Resources resources) {
        ArrayList arrayList = new ArrayList();
        listFontFiles(resources.getAssets(), arrayList, "", 0);
        return arrayList;
    }

    private static void listFontFiles(AssetManager assetManager, Collection<String> collection, String str, int i) {
        String str2;
        if (i < 8) {
            try {
                String[] list = assetManager.list(str);
                if (list != null && list.length > 0) {
                    for (String str3 : list) {
                        if ("".equals(str)) {
                            str2 = "";
                        } else {
                            str2 = str + File.separator;
                        }
                        i++;
                        listFontFiles(assetManager, collection, str2 + str3, i);
                    }
                } else if (str.endsWith("ttf")) {
                    collection.add(str);
                }
            } catch (IOException unused) {
            }
        }
    }

    private static Map<String, String> getSystemFonts() {
        Map<String, String> map;
        synchronized (SYSTEM_FONTS_BY_NAME) {
            for (String file : FONT_DIRS) {
                File file2 = new File(file);
                if (file2.exists()) {
                    File[] listFiles = file2.listFiles();
                    if (listFiles != null) {
                        for (File file3 : listFiles) {
                            String absolutePath = file3.getAbsolutePath();
                            Map<String, String> map2 = SYSTEM_FONTS_BY_PATH;
                            if (!map2.containsKey(absolutePath)) {
                                String fontName = TTFAnalyzer.getFontName(file3.getAbsolutePath());
                                if (fontName == null) {
                                    fontName = getFileName(absolutePath);
                                }
                                map2.put(absolutePath, fontName);
                                SYSTEM_FONTS_BY_NAME.put(fontName, absolutePath);
                            }
                        }
                    }
                }
            }
            map = SYSTEM_FONTS_BY_NAME;
        }
        return map;
    }

    private static String getFileName(String str) {
        return FilenameUtils.getBaseName(str).replace(File.pathSeparator, "");
    }
}
