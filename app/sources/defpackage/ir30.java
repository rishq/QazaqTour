package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ir30 {
    public final Handler a;
    public final tp60 b;

    public /* synthetic */ ir30(Handler handler, tp60 tp60Var) {
        this.a = handler;
        this.b = tp60Var;
    }

    public void a(gs40 gs40Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new a6e(this, gs40Var, (byte) 16));
        }
    }
}
