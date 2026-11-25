package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class je50 {
    public static volatile je50 j;
    public final String a;
    public final vl8 b;
    public final ExecutorService c;
    public final s0f d;
    public final ArrayList e;
    public int f;
    public boolean g;
    public final String h;
    public volatile h750 i;

    /* JADX WARN: Code duplicated, block: B:26:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    public je50(Context context, String str, String str2, String str3, Bundle bundle) {
        boolean z;
        if (str != null && str3 != null && str2 != null) {
            try {
                Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, je50.class.getClassLoader());
            } catch (ClassNotFoundException unused) {
                this.a = str;
            }
        }
        str = "FA";
        this.a = "FA";
        this.b = vl8.a;
        this.c = v5g.r.i(new v24((byte) 4));
        this.d = new s0f((Object) this, (byte) 11);
        this.e = new ArrayList();
        try {
            if (new ne20(context, ne20.u(context)).r() != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, je50.class.getClassLoader());
                } catch (ClassNotFoundException unused2) {
                    this.h = null;
                    this.g = true;
                    Log.w(str, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused3) {
        }
        if (str3 == null || str2 == null) {
            this.h = "fa";
            if (str2 != null || str3 == null) {
                if (str2 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z ^ (str3 == null)) {
                    Log.w(this.a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.a, "Deferring to Google Analytics for Firebase for event data collection. https://firebase.google.com/docs/analytics");
            }
        } else {
            try {
                Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, je50.class.getClassLoader());
                this.h = "fa";
                if (str2 != null) {
                    if (str2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z ^ (str3 == null)) {
                        Log.w(this.a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                    }
                } else {
                    if (str2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z ^ (str3 == null)) {
                        Log.w(this.a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                    }
                }
            } catch (ClassNotFoundException unused4) {
                this.h = str2;
            }
        }
        g(new sd50(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new ji(this, (byte) 2));
        }
    }

    public static je50 e(Context context, String str, String str2, String str3, Bundle bundle) {
        cn1.x(context);
        if (j == null) {
            synchronized (je50.class) {
                try {
                    if (j == null) {
                        j = new je50(context, str, str2, str3, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public final int a(String str) {
        t750 t750Var = new t750();
        g(new hn50(this, str, t750Var, (byte) 1));
        Integer num = (Integer) t750.i1(t750Var.l0(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long b() {
        t750 t750Var = new t750();
        g(new il50(this, t750Var, (byte) 3));
        Long lE1 = t750Var.E1();
        if (lE1 != null) {
            return lE1.longValue();
        }
        long jNanoTime = System.nanoTime();
        this.b.getClass();
        long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
        int i = this.f + 1;
        this.f = i;
        return jNextLong + ((long) i);
    }

    public final List c(String str, String str2) {
        t750 t750Var = new t750();
        g(new jg50(this, str, str2, t750Var, (byte) 0));
        List list = (List) t750.i1(t750Var.l0(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final Map d(String str, String str2, boolean z) {
        t750 t750Var = new t750();
        g(new wf50(this, str, str2, z, t750Var));
        Bundle bundleL0 = t750Var.l0(5000L);
        if (bundleL0 == null || bundleL0.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleL0.size());
        for (String str3 : bundleL0.keySet()) {
            Object obj = bundleL0.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void f(Exception exc, boolean z, boolean z2) {
        this.g |= z;
        String str = this.a;
        if (z) {
            Log.w(str, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            g(new hn50(this, "Error with data collection. Data lost.", exc));
        }
        Log.w(str, "Error with data collection. Data lost.", exc);
    }

    public final void g(ge50 ge50Var) {
        this.c.execute(ge50Var);
    }
}
