package com.machete.circle3d.Utily.fontmanager;

import android.content.Context;
import android.util.Log;
import com.machete.circle3d.Utily.fontmanager.io.IOUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

abstract class AssetIndex {
    private static final List<String> mAssetIndex = new ArrayList();

    AssetIndex() {
    }

    static List<String> getAssetIndex(Context context) {
        InputStream inputStream;
        BufferedReader bufferedReader;
        IOException e;
        if (mAssetIndex.isEmpty()) {
            try {
                inputStream = context.getAssets().open("assets.index");
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            mAssetIndex.add(readLine);
                        } catch (IOException e2) {
                            e = e2;
                            try {
                                Log.w("AssetIndex", "The assets.index file could not be read. If you want to use your own fonts, please copy the fonts to the assets folder and the build code to generate the assets.index file into your build.gradle (for more details consult the readme, chapter fonts)", e);
                                IOUtils.closeQuietly(inputStream);
                                IOUtils.closeQuietly((Reader) bufferedReader);
                                return mAssetIndex;
                            } catch (Throwable th) {
                                IOUtils.closeQuietly(inputStream);
                                IOUtils.closeQuietly((Reader) bufferedReader);
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    bufferedReader = null;
                    IOUtils.closeQuietly(inputStream);
                    IOUtils.closeQuietly((Reader) bufferedReader);
                    throw th2;
                }
            } catch (IOException e4) {
                bufferedReader = null;
                e = e4;
                inputStream = null;
                Log.w("AssetIndex", "The assets.index file could not be read. If you want to use your own fonts, please copy the fonts to the assets folder and the build code to generate the assets.index file into your build.gradle (for more details consult the readme, chapter fonts)", e);
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly((Reader) bufferedReader);
                return mAssetIndex;
            } catch (Throwable th4) {
                bufferedReader = null;
                inputStream = null;
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly((Reader) bufferedReader);
                throw th4;
            }
            IOUtils.closeQuietly(inputStream);
            IOUtils.closeQuietly((Reader) bufferedReader);
        }
        return mAssetIndex;
    }
}
