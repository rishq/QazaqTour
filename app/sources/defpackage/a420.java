package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a420 {
    public final Context a;
    public final ofy b;
    public final to6 c;
    public final io6 d;
    public qc2 e;
    public PendingIntent f;
    public Function1 g;
    public final caz h;
    public Long i;
    public bn j;
    public long k;
    public y1x l;

    public a420(Context context, ofy ofyVar, to6 to6Var, io6 io6Var) {
        ofyVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.a = context;
        this.b = ofyVar;
        this.c = to6Var;
        this.d = io6Var;
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {s2l.u};
        dazVar.getClass();
        this.h = new caz("UserMotionMonitorImpl", nfyVarArr);
        this.k = AbstractTrafficShapingHandler.DEFAULT_MAX_TIME;
    }

    public final boolean a() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        return (i >= 29 && szr.n(context, "android.permission.ACTIVITY_RECOGNITION") == 0) || (szr.n(context, "com.google.android.gms.permission.ACTIVITY_RECOGNITION") == 0);
    }
}
