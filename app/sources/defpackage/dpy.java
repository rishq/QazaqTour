package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import ch.qos.logback.core.joran.action.Action;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class dpy {
    public static boolean a(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream2.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileOutputStream2.close();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static File b(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, fbu.f(i, str));
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static final int c(View view) {
        zng zngVarI;
        view.getClass();
        WeakHashMap weakHashMap = tj20.a;
        i530 i530VarA = mj20.a(view);
        if (i530VarA == null || (zngVarI = i530VarA.a.i(1)) == null) {
            return 0;
        }
        return zngVarI.b;
    }

    public static MappedByteBuffer d(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static final uoy e(int i, cpy... cpyVarArr) {
        return new uoy(i, (cpy[]) Arrays.copyOf(cpyVarArr, cpyVarArr.length));
    }

    public static final apy f(CharSequence charSequence) {
        charSequence.getClass();
        return new apy(charSequence);
    }

    public static final voy g(int i, cpy... cpyVarArr) {
        return new voy(i, (cpy[]) Arrays.copyOf(cpyVarArr, cpyVarArr.length));
    }

    public static final woy h(String str) {
        str.getClass();
        return new woy(str);
    }

    public static final zoy i(int i, int i2, cpy... cpyVarArr) {
        return new zoy(i, i2, (cpy[]) Arrays.copyOf(cpyVarArr, cpyVarArr.length));
    }

    public static final vf1 j(Spanned spanned, rk5 rk5Var) {
        tf1 tf1Var = new tf1();
        zw8 zw8Var = (zw8) ((wce) rk5Var).n(b39.d);
        tf1Var.e(spanned.toString());
        Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
        spans.getClass();
        for (Object obj : spans) {
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (obj instanceof StyleSpan) {
                int style = ((StyleSpan) obj).getStyle();
                if (style == 1) {
                    tf1Var.a(new nvw(0L, 0L, zw8Var.b(), (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65531), spanStart, spanEnd);
                } else if (style == 2) {
                    tf1Var.a(new nvw(0L, 0L, (grd) null, new crd(1), (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65527), spanStart, spanEnd);
                } else if (style == 3) {
                    tf1Var.a(new nvw(0L, 0L, zw8Var.b(), new crd(1), (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65523), spanStart, spanEnd);
                }
            } else if (obj instanceof StrikethroughSpan) {
                tf1Var.a(new nvw(0L, 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, ujy.d, (fwv) null, 61439), spanStart, spanEnd);
            } else if (obj instanceof UnderlineSpan) {
                tf1Var.a(new nvw(0L, 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, ujy.c, (fwv) null, 61439), spanStart, spanEnd);
            } else if (obj instanceof ForegroundColorSpan) {
                tf1Var.a(new nvw(uq50.b(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65534), spanStart, spanEnd);
            } else if (obj instanceof URLSpan) {
                String url = ((URLSpan) obj).getURL();
                url.getClass();
                tf1Var.b(new aq10(url), spanStart, spanEnd);
                tf1Var.a(new nvw(zw8Var.d(), 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, zw8Var.e(), (fwv) null, 61438), spanStart, spanEnd);
            }
        }
        return tf1Var.i();
    }

    public static final tc20 k(JSONObject jSONObject) {
        LinkedHashMap linkedHashMapM0;
        if (jSONObject != null) {
            try {
                String string = jSONObject.has(Action.KEY_ATTRIBUTE) ? jSONObject.getString(Action.KEY_ATTRIBUTE) : null;
                String string2 = jSONObject.has("value") ? jSONObject.getString("value") : null;
                if (string != null || string2 != null) {
                    String str = (string != null || string2 == null) ? string : string2;
                    Object obj = jSONObject.has("payload") ? jSONObject.get("payload") : null;
                    String string3 = jSONObject.has("expKey") ? jSONObject.getString("expKey") : null;
                    if (jSONObject.has("metadata")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("metadata");
                        jSONObject2.getClass();
                        linkedHashMapM0 = uq50.m0(jSONObject2);
                    } else {
                        linkedHashMapM0 = null;
                    }
                    HashMap linkedHashMap = linkedHashMapM0 != null ? new LinkedHashMap(linkedHashMapM0) : null;
                    if (linkedHashMap != null && linkedHashMap.get("experimentKey") != null) {
                        Object obj2 = linkedHashMap.get("experimentKey");
                        string3 = obj2 instanceof String ? (String) obj2 : null;
                    } else if (string3 != null) {
                        if (linkedHashMap == null) {
                            linkedHashMap = new HashMap();
                        }
                        linkedHashMap.put("experimentKey", string3);
                    }
                    return new tc20(string2, obj, string3, str, linkedHashMap);
                }
            } catch (JSONException e) {
                e.printStackTrace();
                cb60.M(ofj.r, "Error parsing Variant from json string " + jSONObject + ", " + e);
                return null;
            }
        }
        return null;
    }
}
