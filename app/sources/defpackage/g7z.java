package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g7z implements Runnable {
    public static final Object h = new Object();
    public static Boolean i;
    public static Boolean j;
    public final /* synthetic */ byte b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public g7z(e7z e7zVar, Context context, k2l k2lVar, long j2) {
        this.b = (byte) 0;
        this.g = e7zVar;
        this.d = context;
        this.c = j2;
        this.e = k2lVar;
        this.f = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean zBooleanValue;
        synchronized (h) {
            try {
                Boolean bool = j;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? b(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                j = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static boolean b(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = context.checkCallingOrSelfPermission(str) == 0;
        if (!z && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return z;
    }

    public static boolean c(Context context) {
        boolean zBooleanValue;
        synchronized (h) {
            try {
                Boolean bool = i;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? b(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                i = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public synchronized boolean d() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) this.d).getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zC;
        byte b = this.b;
        long j2 = this.c;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.g;
        switch (b) {
            case 0:
                e7z e7zVar = (e7z) obj4;
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) obj;
                Context context = (Context) obj3;
                if (c(context)) {
                    wakeLock.acquire(180000L);
                }
                try {
                    e7zVar.d(true);
                    if (!((k2l) obj2).d()) {
                        e7zVar.d(false);
                        if (!zC) {
                            return;
                        }
                    } else if (!a(context) || d()) {
                        if (e7zVar.f()) {
                            e7zVar.d(false);
                        } else {
                            e7zVar.g(j2);
                        }
                        if (!zC) {
                            return;
                        }
                    } else {
                        new f7z(this, this).a();
                        if (!zC) {
                            return;
                        }
                    }
                } catch (IOException e) {
                    Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());
                    e7zVar.d(false);
                    if (!zC) {
                        return;
                    }
                } finally {
                    if (c(context)) {
                        try {
                            wakeLock.release();
                        } catch (RuntimeException unused) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                        break;
                    }
                }
                try {
                    return;
                } catch (RuntimeException unused2) {
                    return;
                }
            case 1:
                String str = (String) obj2;
                ax60 ax60Var = ((zn60) obj4).b;
                String str2 = (String) obj3;
                if (str2 == null) {
                    ax60Var.m().S1();
                    String str3 = ax60Var.G;
                    if (str3 == null || str3.equals(str)) {
                        ax60Var.G = str;
                        ax60Var.F = null;
                        return;
                    }
                    return;
                }
                du60 du60Var = new du60((String) obj, str2, j2);
                ax60Var.m().S1();
                String str4 = ax60Var.G;
                if (str4 != null) {
                    str4.equals(str);
                }
                ax60Var.G = str;
                ax60Var.F = du60Var;
                return;
            case 2:
                ((uq60) obj4).c2(this.c, this.f, (String) obj3, (String) obj2);
                return;
            default:
                cu60 cu60Var = (cu60) obj4;
                Bundle bundle = (Bundle) obj3;
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                cu60Var.f2((du60) obj2, (du60) obj, this.c, true, cu60Var.Q1().e2("screen_view", bundle, null, false));
                return;
        }
    }

    public /* synthetic */ g7z(Object obj, Object obj2, Object obj3, Object obj4, long j2, byte b) {
        this.b = b;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = j2;
        this.g = obj;
    }
}
