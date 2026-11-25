package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.webkit.WebView;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g550 implements y050, c450 {
    public final lo40 b;
    public final Context c;
    public final qo40 d;
    public final View e;
    public String f;
    public final j840 g;

    public g550(lo40 lo40Var, Context context, qo40 qo40Var, WebView webView, j840 j840Var) {
        this.b = lo40Var;
        this.c = context;
        this.d = qo40Var;
        this.e = webView;
        this.g = j840Var;
    }

    @Override // defpackage.c450
    public final void T() {
        j840 j840Var = j840.APP_OPEN;
        j840 j840Var2 = this.g;
        if (j840Var2 == j840Var) {
            return;
        }
        qo40 qo40Var = this.d;
        AtomicReference atomicReference = qo40Var.f;
        Context context = this.c;
        String str = "";
        if (qo40Var.h(context) && qo40Var.p(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
            try {
                String str2 = (String) qo40Var.l(context, "getCurrentScreenName").invoke(atomicReference.get(), null);
                if (str2 == null) {
                    str2 = (String) qo40Var.l(context, "getCurrentScreenClass").invoke(atomicReference.get(), null);
                }
                if (str2 != null) {
                    str = str2;
                }
            } catch (Exception unused) {
                qo40Var.o("getCurrentScreenName", false);
            }
        }
        this.f = str;
        this.f = str.concat(j840Var2 == j840.REWARD_BASED_VIDEO_AD ? "/Rewarded" : "/Interstitial");
    }

    @Override // defpackage.y050
    public final void i() {
        this.b.a(false);
    }

    @Override // defpackage.y050
    public final void k(qm40 qm40Var, String str, String str2) {
        qo40 qo40Var = this.d;
        Context context = this.c;
        if (qo40Var.h(context)) {
            try {
                qo40Var.g(context, qo40Var.a(context), this.b.d, qm40Var.b, qm40Var.c);
            } catch (RemoteException e) {
                zvz.X("Remote Exception to get reward item.", e);
            }
        }
    }

    @Override // defpackage.y050
    public final void p() {
        View view = this.e;
        if (view != null && this.f != null) {
            Context context = view.getContext();
            String str = this.f;
            qo40 qo40Var = this.d;
            ConcurrentHashMap concurrentHashMap = qo40Var.h;
            AtomicReference atomicReference = qo40Var.g;
            if (qo40Var.h(context) && (context instanceof Activity) && qo40Var.p(context, "com.google.firebase.analytics.FirebaseAnalytics", atomicReference, false)) {
                Method declaredMethod = (Method) concurrentHashMap.get("setCurrentScreen");
                if (declaredMethod == null) {
                    try {
                        declaredMethod = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("setCurrentScreen", Activity.class, String.class, String.class);
                        concurrentHashMap.put("setCurrentScreen", declaredMethod);
                    } catch (Exception unused) {
                        qo40Var.o("setCurrentScreen", false);
                        declaredMethod = null;
                    }
                }
                try {
                    declaredMethod.invoke(atomicReference.get(), (Activity) context, str, context.getPackageName());
                } catch (Exception unused2) {
                    qo40Var.o("setCurrentScreen", false);
                }
            }
        }
        this.b.a(true);
    }

    @Override // defpackage.c450
    public final void a() {
    }

    @Override // defpackage.y050
    public final void c() {
    }

    @Override // defpackage.y050
    public final void d() {
    }

    @Override // defpackage.y050
    public final void n() {
    }
}
