package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zxg implements xxg {
    public final AtomicBoolean b = new AtomicBoolean(false);
    public Function0 c = bw2.n;

    public final void a(RuntimeException runtimeException, String str) {
        wxg wxgVar = wxg.ERROR;
        if (wxgVar.compareTo(wxg.INFO) >= 0) {
            int i = yxg.a[wxgVar.ordinal()];
            if (i == 1) {
                Log.d("[Embrace]", str, runtimeException);
                return;
            }
            if (i == 2) {
                Log.i("[Embrace]", str, runtimeException);
                return;
            }
            if (i == 3) {
                Log.w("[Embrace]", str, runtimeException);
            } else if (i == 4) {
                Log.e("[Embrace]", str, runtimeException);
            } else {
                k530.a();
            }
        }
    }

    public final void b(String str) {
        if (this.b.getAndSet(true)) {
            return;
        }
        String strB = d6e.B("Embrace SDK is not initialized yet, cannot ", str, ".");
        wxg wxgVar = wxg.WARNING;
        Throwable th = new Throwable(strB);
        if (wxgVar.compareTo(wxg.INFO) >= 0) {
            int i = yxg.a[wxgVar.ordinal()];
            if (i == 1) {
                Log.d("[Embrace]", strB, th);
                return;
            }
            if (i == 2) {
                Log.i("[Embrace]", strB, th);
                return;
            }
            if (i == 3) {
                Log.w("[Embrace]", strB, th);
            } else if (i == 4) {
                Log.e("[Embrace]", strB, th);
            } else {
                k530.a();
            }
        }
    }

    @Override // defpackage.lwg
    public final void c(x0 x0Var, Throwable th) {
        x0Var.getClass();
        try {
            lwg lwgVar = (lwg) this.c.invoke();
            if (lwgVar != null) {
                lwgVar.c(x0Var, th);
            }
        } catch (Throwable th2) {
            Log.w("[Embrace]", "Failed to track internal error", th2);
        }
    }
}
