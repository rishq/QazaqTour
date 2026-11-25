package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ao1 {
    public static ScheduledThreadPoolExecutor c;
    public static final zn1 d = zn1.AUTO;
    public static final Object e = new Object();
    public static String f;
    public static boolean g;
    public final String a;
    public final y6 b;

    public ao1(String str, String str2) {
        roy.m();
        this.a = str;
        Date date = AccessToken.m;
        AccessToken accessTokenW = hzg.w();
        if (accessTokenW == null || new Date().after(accessTokenW.b) || !(str2 == null || str2.equals(accessTokenW.i))) {
            if (str2 == null) {
                y8c.a();
                str2 = y8c.b();
            }
            this.b = new y6(null, str2);
        } else {
            this.b = new y6(accessTokenW.f, y8c.b());
        }
        eo1.z();
    }

    public static final String a() {
        if (qp6.a.contains(ao1.class)) {
            return null;
        }
        try {
            return f;
        } catch (Throwable th) {
            qp6.a(ao1.class, th);
            return null;
        }
    }

    public static final ScheduledThreadPoolExecutor b() {
        if (qp6.a.contains(ao1.class)) {
            return null;
        }
        try {
            return c;
        } catch (Throwable th) {
            qp6.a(ao1.class, th);
            return null;
        }
    }

    public static final Object c() {
        if (qp6.a.contains(ao1.class)) {
            return null;
        }
        try {
            return e;
        } catch (Throwable th) {
            qp6.a(ao1.class, th);
            return null;
        }
    }

    public final void d(Bundle bundle, String str) {
        ao1 ao1Var;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            ao1Var = this;
            try {
                ao1Var.e(str, null, bundle, false, oi.b());
            } catch (Throwable th) {
                th = th;
                qp6.a(ao1Var, th);
            }
        } catch (Throwable th2) {
            th = th2;
            ao1Var = this;
        }
    }

    public final void e(String str, Double d2, Bundle bundle, boolean z, UUID uuid) {
        if (qp6.a.contains(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            AtomicBoolean atomicBoolean = vuc.a;
            if (vuc.b("app_events_killswitch", y8c.b(), false)) {
                ug5 ug5Var = ahj.d;
                ug5.q(ohj.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                return;
            }
            try {
                eo1.B(new zm1(this.a, str, d2, bundle, z, oi.c(), uuid), this.b);
            } catch (FacebookException e2) {
                ug5 ug5Var2 = ahj.d;
                ug5.q(ohj.APP_EVENTS, "AppEvents", "Invalid app event: %s", e2.toString());
            } catch (JSONException e3) {
                ug5 ug5Var3 = ahj.d;
                ug5.q(ohj.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e3.toString());
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void f(Bundle bundle, String str) {
        ao1 ao1Var;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            ao1Var = this;
            try {
                ao1Var.e(str, null, bundle, true, oi.b());
            } catch (Throwable th) {
                th = th;
                qp6.a(ao1Var, th);
            }
        } catch (Throwable th2) {
            th = th2;
            ao1Var = this;
        }
    }

    public final void g(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        Throwable th;
        ao1 ao1Var;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                ug5 ug5Var = ahj.d;
                ug5.p(ohj.DEVELOPER_ERRORS, "AppEvents", "purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                ug5 ug5Var2 = ahj.d;
                ug5.p(ohj.DEVELOPER_ERRORS, "AppEvents", "currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                ao1Var = this;
                try {
                    ao1Var.e("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, true, oi.b());
                    try {
                        if (eo1.w() != zn1.EXPLICIT_ONLY) {
                            an1 an1Var = fn1.a;
                            fn1.c(ajd.EAGER_FLUSHING_EVENT);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        qp6.a(ao1Var, th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    qp6.a(ao1Var, th);
                }
            } catch (Throwable th4) {
                th = th4;
                ao1Var = this;
            }
        } catch (Throwable th5) {
            th = th5;
            ao1Var = this;
        }
    }

    public ao1(Context context, String str) {
        this(bb20.J(context), str);
    }
}
