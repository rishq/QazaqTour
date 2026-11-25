package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.view.Window;
import com.facebook.FacebookSdkNotInitializedException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class roy {
    public static final /* synthetic */ int a = 0;

    public roy() {
        new ConcurrentHashMap();
    }

    public static final void a(long j) {
        soy[] soyVarArr = qoy.b;
        if ((j & 1095216660480L) == 0) {
            img.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final long f(double d) {
        return l(4294967296L, (float) d);
    }

    public static final long g(int i) {
        return l(4294967296L, i);
    }

    public static final boolean h(Context context, String str) {
        List<ResolveInfo> listQueryIntentActivities;
        str.getClass();
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse(str));
            listQueryIntentActivities = packageManager.queryIntentActivities(intent, 64);
        } else {
            listQueryIntentActivities = null;
        }
        if (listQueryIntentActivities != null) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            boolean z = false;
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (Intrinsics.f(activityInfo.name, "com.facebook.CustomTabActivity") && Intrinsics.f(activityInfo.packageName, context.getPackageName())) {
                    z = true;
                }
            }
            return z;
        }
        return false;
    }

    public static final void i(String str, String str2) {
        str.getClass();
        if (str.length() > 0) {
            return;
        }
        wg3.l(d6e.B("Argument '", str2, "' cannot be empty"));
    }

    public static final void j(g4f g4fVar) {
        Iterator it = g4fVar.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                k530.j("Container 'requests' cannot contain null values");
                return;
            }
        }
        if (g4fVar.isEmpty()) {
            wg3.l("Container 'requests' cannot be empty");
        }
    }

    public static final void k(String str, String str2) {
        if (str == null || str.length() <= 0) {
            wg3.l(d6e.B("Argument '", str2, "' cannot be null or empty"));
        }
    }

    public static final long l(long j, float f) {
        long jFloatToRawIntBits = j | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        soy[] soyVarArr = qoy.b;
        return jFloatToRawIntBits;
    }

    public static final void m() {
        if (!y8c.o.get()) {
            throw new FacebookSdkNotInitializedException("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }

    public static void n(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            k.t(window, z);
        } else if (i >= 30) {
            p0n.g(window, z);
        } else {
            s7j.M(window, z);
        }
    }

    public abstract Typeface b(Context context, wqd wqdVar, Resources resources, int i);

    public abstract Typeface c(Context context, ird[] irdVarArr, int i);

    public Typeface d(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public abstract Typeface e(Context context, Resources resources, int i, String str);

    public void o(su60 su60Var, su60 su60Var2) {
        su60Var.b = su60Var2;
    }

    public void p(su60 su60Var, Thread thread) {
        su60Var.a = thread;
    }

    public boolean q(lx60 lx60Var, kj60 kj60Var, kj60 kj60Var2) {
        synchronized (lx60Var) {
            try {
                if (lx60Var.c != kj60Var) {
                    return false;
                }
                lx60Var.c = kj60Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean r(lx60 lx60Var, Object obj, Object obj2) {
        synchronized (lx60Var) {
            try {
                if (lx60Var.b != obj) {
                    return false;
                }
                lx60Var.b = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean s(lx60 lx60Var, su60 su60Var, su60 su60Var2) {
        synchronized (lx60Var) {
            try {
                if (lx60Var.d != su60Var) {
                    return false;
                }
                lx60Var.d = su60Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
