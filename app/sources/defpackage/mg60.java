package defpackage;

import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mg60 implements lk60 {
    public static final j52 i = new j52(0);
    public static final String[] j = {Action.KEY_ATTRIBUTE, "value"};
    public final ContentResolver b;
    public final Uri c;
    public final Runnable d;
    public final h47 e;
    public final Object f;
    public volatile Map g;
    public final ArrayList h;

    public mg60(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        h47 h47Var = new h47(this, (byte) 2);
        this.e = h47Var;
        this.f = new Object();
        this.h = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.b = contentResolver;
        this.c = uri;
        this.d = runnable;
        contentResolver.registerContentObserver(uri, false, h47Var);
    }

    public static mg60 b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        mg60 mg60Var;
        synchronized (mg60.class) {
            j52 j52Var = i;
            mg60Var = (mg60) j52Var.get(uri);
            if (mg60Var == null) {
                try {
                    mg60 mg60Var2 = new mg60(contentResolver, uri, runnable);
                    try {
                        j52Var.put(uri, mg60Var2);
                    } catch (SecurityException unused) {
                    }
                    mg60Var = mg60Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return mg60Var;
    }

    public static synchronized void c() {
        try {
            for (mg60 mg60Var : (g52) i.values()) {
                mg60Var.b.unregisterContentObserver(mg60Var.e);
            }
            i.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.os.StrictMode$ThreadPolicy, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final Map a() {
        Map map;
        ?? r0;
        Object objMo550b;
        Map map2 = this.g;
        ?? r1 = map2;
        if (map2 == null) {
            synchronized (this.f) {
                try {
                    ?? r2 = this.g;
                    r0 = r2;
                    if (r2 == 0) {
                        try {
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                try {
                                    gfz gfzVar = new gfz((byte) 28);
                                    gfzVar.c = this;
                                    try {
                                        objMo550b = gfzVar.mo550b();
                                    } catch (SecurityException unused) {
                                        long jClearCallingIdentity = Binder.clearCallingIdentity();
                                        try {
                                            objMo550b = gfzVar.mo550b();
                                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                                        } catch (Throwable th) {
                                            Binder.restoreCallingIdentity(jClearCallingIdentity);
                                            throw th;
                                        }
                                    }
                                    map = (Map) objMo550b;
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                } catch (SecurityException e) {
                                    e = e;
                                    Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e);
                                    map = Collections.EMPTY_MAP;
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e);
                                map = Collections.EMPTY_MAP;
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            } catch (IllegalStateException e3) {
                                e = e3;
                                Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e);
                                map = Collections.EMPTY_MAP;
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            }
                            this.g = map;
                            r0 = map;
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(r2);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            r1 = r0;
        }
        return r1 != 0 ? r1 : Collections.EMPTY_MAP;
    }

    @Override // defpackage.lk60
    public final /* synthetic */ Object l(String str) {
        return (String) a().get(str);
    }
}
