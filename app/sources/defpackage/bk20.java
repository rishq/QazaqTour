package defpackage;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bk20 implements Choreographer.FrameCallback {
    public final /* synthetic */ ek20 b;

    public bk20(ek20 ek20Var) {
        this.b = ek20Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.b.a.run();
    }
}
