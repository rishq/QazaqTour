package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y0h extends p7h {
    public static final /* synthetic */ long i = rp.a.objectFieldOffset(y0h.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile;
    public final Function1 h;

    public y0h(Function1 function1) {
        this.h = function1;
    }

    @Override // defpackage.p7h
    public final boolean j() {
        return true;
    }

    @Override // defpackage.p7h
    public final void k(Throwable th) {
        if (rp.a.compareAndSwapInt(this, i, 0, 1)) {
            this.h.invoke(th);
        }
    }
}
