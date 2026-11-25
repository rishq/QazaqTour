package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lo {
    public final Context a;
    public final ul40 b;

    public lo(Context context, String str) {
        cn1.y(context, "context cannot be null");
        n640 n640Var = ua40.f.b;
        oi40 oi40Var = new oi40();
        n640Var.getClass();
        ul40 ul40Var = (ul40) new f140(n640Var, context, str, oi40Var).d(context, false);
        this.a = context;
        this.b = ul40Var;
    }
}
