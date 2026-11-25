package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wxc {
    public final Context a;

    public wxc(Context context) {
        this.a = context;
    }

    public static boolean g() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static String h(String str) {
        String fileExtensionFromUrl;
        if (TextUtils.isEmpty(str) || (fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str)) == null) {
            return null;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[SYNTHETIC] */
    public final int a(Uri uri, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(this.a.getContentResolver().openInputStream(uri));
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    int iX = a930.x(bufferedInputStream2, bufferedOutputStream);
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused2) {
                    }
                    return iX;
                } catch (Exception e) {
                    e = e;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        y.b("FileUtility", "Error copying file", e);
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (bufferedOutputStream == null) {
                            return -1;
                        }
                        try {
                            bufferedOutputStream.close();
                            return -1;
                        } catch (IOException unused4) {
                            return -1;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (bufferedOutputStream != null) {
                            throw th;
                        }
                        try {
                            bufferedOutputStream.close();
                            throw th;
                        } catch (IOException unused6) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedOutputStream != null) {
                        throw th;
                    }
                    bufferedOutputStream.close();
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                bufferedOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
    }

    public final String[] b() {
        ArrayList arrayList = new ArrayList();
        Context context = this.a;
        File[] externalFilesDirs = context.getExternalFilesDirs("tiles");
        if (externalFilesDirs == null || externalFilesDirs.length == 0) {
            File file = new File(context.getExternalFilesDir("tiles"), "tiles.db");
            if (file.exists()) {
                arrayList.add(file.toString());
            }
        } else {
            for (File file2 : externalFilesDirs) {
                if (file2 != null && file2.canWrite()) {
                    File file3 = new File(file2, "tiles.db");
                    if (file3.exists()) {
                        arrayList.add(file3.toString());
                    }
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final String c(String str) {
        StatFs statFs;
        Context context = this.a;
        File[] externalFilesDirs = context.getExternalFilesDirs("tiles");
        if (externalFilesDirs == null || externalFilesDirs.length == 0) {
            return null;
        }
        long availableBytes = 0;
        File file = null;
        for (File file2 : externalFilesDirs) {
            if (file2 != null && file2.canWrite()) {
                try {
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                } catch (Exception unused) {
                    y.h("FileUtility", String.format("Unable to mkdirs for location %s", file2));
                }
                try {
                    statFs = new StatFs(file2.toString());
                } catch (Exception unused2) {
                    y.h("FileUtility", String.format("Unable to determine stats for location %s", file2));
                    statFs = null;
                }
                if (statFs != null && statFs.getAvailableBytes() > availableBytes) {
                    availableBytes = statFs.getAvailableBytes();
                    file = file2;
                }
            }
        }
        return (file != null ? new File(file, str) : new File(context.getExternalFilesDir("tiles"), str)).toString();
    }

    public final String d(String str) {
        return this.a.getDatabasePath(str).toString();
    }

    public final File e() {
        StatFs statFs;
        Context context = this.a;
        File externalFilesDir = context.getExternalFilesDir("preload_uncompress");
        if (externalFilesDir != null) {
            try {
                statFs = new StatFs(externalFilesDir.toString());
                try {
                    y.e("FileUtility", String.format("Potential decompression directory: %s. %d bytes", externalFilesDir, Long.valueOf(statFs.getAvailableBytes())));
                } catch (Exception unused) {
                    y.h("FileUtility", String.format("Unable to determine stats for location %s", externalFilesDir));
                }
            } catch (Exception unused2) {
                statFs = null;
            }
            if (statFs == null || statFs.getAvailableBytes() < 209715200) {
                externalFilesDir = null;
            }
        }
        if (externalFilesDir == null || !externalFilesDir.canWrite()) {
            externalFilesDir = new File(context.getFilesDir(), "preload_uncompress");
            externalFilesDir.mkdirs();
        }
        y.e("FileUtility", "Preload decompression directory:" + externalFilesDir);
        return externalFilesDir;
    }

    public final File f(String str) {
        File externalFilesDir = this.a.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalFilesDir == null) {
            return null;
        }
        if (!externalFilesDir.exists() && !externalFilesDir.mkdirs()) {
            y.c("FileUtility", "Cannot create album storage dir", true);
        }
        return new File(externalFilesDir, String.format("%d%s", Long.valueOf(System.currentTimeMillis()), str));
    }
}
