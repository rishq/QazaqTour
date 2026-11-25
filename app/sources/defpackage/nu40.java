package defpackage;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class nu40 {
    public static final /* synthetic */ int a = 0;

    static {
        int i = zu40.x1;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ServerSentEventKt.COLON + message;
            int i = tq40.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static hn60 b(do60 do60Var, int i, db3 db3Var, String str, ro60 ro60Var) {
        try {
            yn60 yn60VarY = ho60.y();
            yn60VarY.e(db3Var.a);
            yn60VarY.c(db3Var.c);
            int i2 = db3Var.b;
            if (i2 != 0) {
                yn60VarY.b();
                ho60.v((ho60) yn60VarY.c, i2);
            }
            if (do60Var != null) {
                yn60VarY.d(do60Var);
            }
            if (str != null) {
                yn60VarY.b();
                ho60.t((ho60) yn60VarY.c, str);
            }
            cn60 cn60VarB = hn60.B();
            cn60VarB.c(yn60VarY);
            cn60VarB.e(i);
            if (!ro60Var.equals(ro60.BROADCAST_ACTION_UNSPECIFIED)) {
                cn60VarB.b();
                hn60.v((hn60) cn60VarB.c, ro60Var);
            }
            return (hn60) cn60VarB.a();
        } catch (Throwable th) {
            tq40.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static wn60 c(int i, ro60 ro60Var) {
        try {
            mn60 mn60VarZ = wn60.z();
            mn60VarZ.d(i);
            if (!ro60Var.equals(ro60.BROADCAST_ACTION_UNSPECIFIED)) {
                mn60VarZ.b();
                wn60.u((wn60) mn60VarZ.c, ro60Var);
            }
            return (wn60) mn60VarZ.a();
        } catch (Exception e) {
            tq40.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
