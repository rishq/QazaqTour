package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.a;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qo40 {
    public final AtomicReference a = new AtomicReference(null);
    public final Object b = new Object();
    public String c = null;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicInteger e = new AtomicInteger(-1);
    public final AtomicReference f = new AtomicReference(null);
    public final AtomicReference g = new AtomicReference(null);
    public final ConcurrentHashMap h = new ConcurrentHashMap(9);
    public final Object i;

    public qo40() {
        new AtomicReference(null);
        new ArrayBlockingQueue(20);
        this.i = new Object();
    }

    public static final Bundle i(Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (String str : map.keySet()) {
                try {
                    if (Objects.equals(str, "value")) {
                        bundle.putDouble(str, Double.parseDouble((String) map.get(str)));
                    } else {
                        bundle.putString(str, (String) map.get(str));
                    }
                } catch (NullPointerException | NumberFormatException unused) {
                }
            }
        }
        return bundle;
    }

    public static final boolean j(Context context) {
        qa40 qa40Var = xa40.m0;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (!((Boolean) wa40Var.a(qa40Var)).booleanValue() || nx9.a(context, ModuleDescriptor.MODULE_ID) < ((Integer) wa40Var2.a(xa40.n0)).intValue()) {
            return false;
        }
        if (!((Boolean) wa40Var2.a(xa40.o0)).booleanValue()) {
            return true;
        }
        try {
            context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        }
    }

    public final String a(Context context) {
        Object objK;
        if (h(context) && (objK = k(context, "generateEventId")) != null) {
            return objK.toString();
        }
        return null;
    }

    public final String b(Context context) {
        if (h(context)) {
            qa40 qa40Var = xa40.k0;
            qb40 qb40Var = qb40.d;
            wa40 wa40Var = qb40Var.c;
            wa40 wa40Var2 = qb40Var.c;
            long jLongValue = ((Long) wa40Var.a(qa40Var)).longValue();
            if (jLongValue < 0) {
                return (String) k(context, "getAppInstanceId");
            }
            AtomicReference atomicReference = this.a;
            if (atomicReference.get() == null) {
                qa40 qa40Var2 = xa40.l0;
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(((Integer) wa40Var2.a(qa40Var2)).intValue(), ((Integer) wa40Var2.a(qa40Var2)).intValue(), 1L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new v24((byte) 2));
                while (!atomicReference.compareAndSet(null, threadPoolExecutor) && (atomicReference.get() == null || atomicReference.get() == null)) {
                }
            }
            try {
                return (String) ((ExecutorService) atomicReference.get()).submit(new y240(this, context, (byte) 4)).get(jLongValue, TimeUnit.MILLISECONDS);
            } catch (TimeoutException unused) {
                return "TIME_OUT";
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    public final String c(Context context) {
        if (!h(context)) {
            return null;
        }
        synchronized (this.b) {
            try {
                String str = this.c;
                if (str != null) {
                    return str;
                }
                String str2 = (String) k(context, "getGmpAppId");
                this.c = str2;
                return str2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Context context, String str) {
        n(context, "_aa", str, null);
    }

    public final void e(Context context, String str, Map map) {
        n(context, "_ac", str, i(map));
    }

    public final void f(Context context, String str, Map map) {
        n(context, "_ai", str, i(map));
    }

    public final void g(Context context, String str, String str2, String str3, int i) {
        if (h(context)) {
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str2);
            bundle.putString("reward_type", str3);
            bundle.putInt("reward_value", i);
            n(context, "_ar", str, bundle);
            zvz.N("Log a Firebase reward video event, reward type: " + str3 + ", reward value: " + i);
        }
    }

    public final boolean h(Context context) {
        int iIsGooglePlayServicesAvailable;
        qa40 qa40Var = xa40.e0;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && !this.d.get()) {
            if (!((Boolean) qb40Var.c.a(xa40.p0)).booleanValue()) {
                AtomicInteger atomicInteger = this.e;
                if (atomicInteger.get() == -1) {
                    sp50 sp50Var = ua40.f.a;
                    if (a.getInstance().isGooglePlayServicesAvailable(context, 12451000) != 0 && ((iIsGooglePlayServicesAvailable = a.getInstance().isGooglePlayServicesAvailable(context, 12451000)) == 0 || iIsGooglePlayServicesAvailable == 2)) {
                        zvz.W("Google Play Service is out of date, the Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires updated Google Play Service.");
                        atomicInteger.set(0);
                    } else {
                        atomicInteger.set(1);
                    }
                }
                if (atomicInteger.get() == 1) {
                }
            }
            return true;
        }
        return false;
    }

    public final Object k(Context context, String str) {
        AtomicReference atomicReference = this.f;
        if (!p(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            return null;
        }
        try {
            return l(context, str).invoke(atomicReference.get(), null);
        } catch (Exception unused) {
            o(str, true);
            return null;
        }
    }

    public final Method l(Context context, String str) {
        ConcurrentHashMap concurrentHashMap = this.h;
        Method method = (Method) concurrentHashMap.get(str);
        if (method != null) {
            return method;
        }
        try {
            Method declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str, null);
            concurrentHashMap.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception unused) {
            o(str, false);
            return null;
        }
    }

    public final void m(Context context, String str, String str2) {
        AtomicReference atomicReference = this.f;
        if (p(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            ConcurrentHashMap concurrentHashMap = this.h;
            Method declaredMethod = (Method) concurrentHashMap.get(str2);
            if (declaredMethod == null) {
                try {
                    declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod(str2, String.class);
                    concurrentHashMap.put(str2, declaredMethod);
                } catch (Exception unused) {
                    o(str2, false);
                    declaredMethod = null;
                }
            }
            try {
                declaredMethod.invoke(atomicReference.get(), str);
                zvz.N("Invoke Firebase method " + str2 + ", Ad Unit Id: " + str);
            } catch (Exception unused2) {
                o(str2, false);
            }
        }
    }

    public final void n(Context context, String str, String str2, Bundle bundle) {
        if (h(context)) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putLong("_aeid", Long.parseLong(str2));
            } catch (NullPointerException | NumberFormatException e) {
                zvz.U("Invalid event ID: ".concat(String.valueOf(str2)), e);
            }
            if ("_ac".equals(str)) {
                bundle2.putInt("_r", 1);
            }
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            AtomicReference atomicReference = this.f;
            if (p(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
                ConcurrentHashMap concurrentHashMap = this.h;
                Method declaredMethod = (Method) concurrentHashMap.get("logEventInternal");
                if (declaredMethod == null) {
                    try {
                        declaredMethod = context.getClassLoader().loadClass("com.google.android.gms.measurement.AppMeasurement").getDeclaredMethod("logEventInternal", String.class, String.class, Bundle.class);
                        concurrentHashMap.put("logEventInternal", declaredMethod);
                    } catch (Exception unused) {
                        o("logEventInternal", true);
                        declaredMethod = null;
                    }
                }
                try {
                    declaredMethod.invoke(atomicReference.get(), "am", str, bundle2);
                } catch (Exception unused2) {
                    o("logEventInternal", true);
                }
            }
        }
    }

    public final void o(String str, boolean z) {
        AtomicBoolean atomicBoolean = this.d;
        if (atomicBoolean.get()) {
            return;
        }
        zvz.W("Invoke Firebase method " + str + " error.");
        if (z) {
            zvz.W("The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date");
            atomicBoolean.set(true);
        }
    }

    public final boolean p(Context context, String str, AtomicReference atomicReference, boolean z) {
        if (atomicReference.get() != null) {
            return true;
        }
        try {
            Object objInvoke = context.getClassLoader().loadClass(str).getDeclaredMethod("getInstance", Context.class).invoke(null, context);
            while (!atomicReference.compareAndSet(null, objInvoke)) {
                if (atomicReference.get() != null && atomicReference.get() != null) {
                    return true;
                }
            }
            return true;
        } catch (Exception unused) {
            o("getInstance", z);
            return false;
        }
    }
}
