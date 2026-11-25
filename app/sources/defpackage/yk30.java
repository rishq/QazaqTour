package defpackage;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yk30 implements ComponentCallbacks {
    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        oi30 oi30Var;
        ai3 ai3Var;
        Integer num;
        oi30 oi30Var2;
        configuration.getClass();
        zk30 zk30Var = zk30.b;
        zk30Var.getClass();
        Integer num2 = zk30.s;
        if (num2 != null && Intrinsics.f(zk30.r.get(num2), "conversational") && (num = zk30.y) != null && configuration.orientation != num.intValue() && (oi30Var2 = zk30.q) != null && oi30Var2.j()) {
            si30 si30Var = si30.a;
            si30.c("Dismissing conversational survey due to orientation change (ComponentCallbacks)", ezw.INFO, 0, 4);
            zk30.z = true;
            zk30.v = false;
            zk30.o();
            zk30Var.dismissActiveSurvey();
        }
        oi30 oi30Var3 = zk30.q;
        if (oi30Var3 == null || !oi30Var3.j() || (oi30Var = zk30.q) == null || (ai3Var = oi30Var.c) == null || !ai3Var.isShowing()) {
            return;
        }
        oi30Var.e();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
