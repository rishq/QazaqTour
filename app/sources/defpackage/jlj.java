package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import ch.qos.logback.core.net.SyslogConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jlj {
    public static final HashMap a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};
    public static final byte[] d = {31, -117, 8};

    public static jmj a(final String str, Callable callable, Runnable runnable) {
        elj eljVarA = str == null ? null : flj.b.a(str);
        jmj jmjVar = eljVarA != null ? new jmj(eljVarA) : null;
        HashMap map = a;
        if (str != null && map.containsKey(str)) {
            jmjVar = (jmj) map.get(str);
        }
        if (jmjVar != null) {
            if (runnable != null) {
                runnable.run();
            }
            return jmjVar;
        }
        final byte b2 = 0;
        jmj jmjVar2 = new jmj(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            jmjVar2.b(new fmj() { // from class: hlj
                @Override // defpackage.fmj
                public final void onResult(Object obj) {
                    byte b3 = b2;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str2 = str;
                    switch (b3) {
                        case 0:
                            HashMap map2 = jlj.a;
                            map2.remove(str2);
                            atomicBoolean2.set(true);
                            if (map2.size() == 0) {
                                jlj.k();
                            }
                            break;
                        default:
                            HashMap map3 = jlj.a;
                            map3.remove(str2);
                            atomicBoolean2.set(true);
                            if (map3.size() == 0) {
                                jlj.k();
                            }
                            break;
                    }
                }
            });
            final byte b3 = 1;
            jmjVar2.a(new fmj() { // from class: hlj
                @Override // defpackage.fmj
                public final void onResult(Object obj) {
                    byte b4 = b3;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str2 = str;
                    switch (b4) {
                        case 0:
                            HashMap map2 = jlj.a;
                            map2.remove(str2);
                            atomicBoolean2.set(true);
                            if (map2.size() == 0) {
                                jlj.k();
                            }
                            break;
                        default:
                            HashMap map3 = jlj.a;
                            map3.remove(str2);
                            atomicBoolean2.set(true);
                            if (map3.size() == 0) {
                                jlj.k();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, jmjVar2);
                if (map.size() == 1) {
                    k();
                }
            }
        }
        return jmjVar2;
    }

    public static hmj b(Context context, String str, String str2) {
        elj eljVarA = str2 == null ? null : flj.b.a(str2);
        if (eljVarA != null) {
            return new hmj(eljVarA);
        }
        try {
            return c(context, context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new hmj(e);
        }
    }

    public static hmj c(Context context, InputStream inputStream, String str) {
        elj eljVarA = str == null ? null : flj.b.a(str);
        if (eljVarA != null) {
            return new hmj(eljVarA);
        }
        try {
            j1s j1sVar = new j1s(t3o.b(inputStream));
            byte b2 = 1;
            if (j(j1sVar, c).booleanValue()) {
                return h(context, new ZipInputStream(new cm3(j1sVar, b2)), str);
            }
            if (j(j1sVar, d).booleanValue()) {
                return e(t3o.b(new GZIPInputStream(new cm3(j1sVar, b2))), str);
            }
            String[] strArr = mah.f;
            return d(new vah(j1sVar), str, true);
        } catch (IOException e) {
            return new hmj(e);
        }
    }

    public static hmj d(vah vahVar, String str, boolean z) {
        try {
            elj eljVarA = str == null ? null : flj.b.a(str);
            if (eljVarA != null) {
                return new hmj(eljVarA);
            }
            elj eljVarA2 = klj.a(vahVar);
            if (str != null) {
                flj.b.a.d(str, eljVarA2);
            }
            return new hmj(eljVarA2);
        } catch (Exception e) {
            return new hmj(e);
        } finally {
            if (z) {
                ib20.b(vahVar);
            }
        }
    }

    public static hmj e(d82 d82Var, String str) {
        j1s j1sVar = new j1s(d82Var);
        String[] strArr = mah.f;
        return d(new vah(j1sVar), str, true);
    }

    public static jmj f(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return a(str, new Callable() { // from class: ilj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return jlj.g(context2, i, str);
            }
        }, null);
    }

    public static hmj g(Context context, int i, String str) {
        elj eljVarA = str == null ? null : flj.b.a(str);
        if (eljVarA != null) {
            return new hmj(eljVarA);
        }
        try {
            j1s j1sVar = new j1s(t3o.b(context.getResources().openRawResource(i)));
            byte b2 = 1;
            if (j(j1sVar, c).booleanValue()) {
                return h(context, new ZipInputStream(new cm3(j1sVar, b2)), str);
            }
            if (!j(j1sVar, d).booleanValue()) {
                String[] strArr = mah.f;
                return d(new vah(j1sVar), str, true);
            }
            try {
                return e(t3o.b(new GZIPInputStream(new cm3(j1sVar, b2))), str);
            } catch (IOException e) {
                return new hmj(e);
            }
        } catch (Resources.NotFoundException e2) {
            return new hmj(e2);
        }
    }

    public static hmj h(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return i(context, zipInputStream, str);
        } finally {
            ib20.b(zipInputStream);
        }
    }

    public static hmj i(Context context, ZipInputStream zipInputStream, String str) {
        elj eljVarA;
        emj emjVar;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            eljVarA = null;
        } else {
            try {
                eljVarA = flj.b.a(str);
            } catch (IOException e) {
                return new hmj(e);
            }
        }
        if (eljVarA != null) {
            return new hmj(eljVarA);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        elj eljVar = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                j1s j1sVar = new j1s(t3o.b(zipInputStream));
                String[] strArr = mah.f;
                eljVar = d(new vah(j1sVar), null, false).a;
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new hmj(new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    ygj.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th5);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    ygj.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (eljVar == null) {
            return new hmj(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) eljVar.c()).values().iterator();
            do {
                if (!it.hasNext()) {
                    emjVar = null;
                    break;
                }
                emjVar = (emj) it.next();
            } while (!emjVar.b().equals(str4));
            if (emjVar != null) {
                emjVar.f(ib20.d((Bitmap) entry.getValue(), emjVar.e(), emjVar.c()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (aqd aqdVar : eljVar.f.values()) {
                if (aqdVar.a().equals(entry2.getKey())) {
                    aqdVar.c((Typeface) entry2.getValue());
                    z = true;
                }
            }
            if (!z) {
                ygj.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = ((HashMap) eljVar.c()).entrySet().iterator();
            while (it2.hasNext()) {
                emj emjVar2 = (emj) ((Map.Entry) it2.next()).getValue();
                if (emjVar2 == null) {
                    return null;
                }
                String strB = emjVar2.b();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = SyslogConstants.LOG_LOCAL4;
                if (strB.startsWith("data:") && strB.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strB.substring(strB.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            emjVar2.f(ib20.d(bitmapDecodeByteArray, emjVar2.e(), emjVar2.c()));
                        }
                    } catch (IllegalArgumentException e2) {
                        ygj.c("data URL did not have correct base64 format.", e2);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            flj.b.a.d(str, eljVar);
        }
        return new hmj(eljVar);
    }

    public static Boolean j(j1s j1sVar, byte[] bArr) {
        try {
            j1s j1sVarB = j1sVar.b();
            for (byte b2 : bArr) {
                if (j1sVarB.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            j1sVarB.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            ygj.a.getClass();
            h82 h82Var = fnh.a;
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void k() {
        ArrayList arrayList = new ArrayList(b);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        rbc.f();
    }

    public static String l(int i, Context context) {
        return rr4.q(new StringBuilder("rawRes"), (context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_", i);
    }
}
