package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a1f extends shl {
    @Override // defpackage.shl
    public final shl C(Function1 function1, Function1 function2) {
        return (shl) ((wpw) cqw.b(new fq8(new z5(function1, function2, (byte) 12), (byte) 2)));
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void c() {
        synchronized (cqw.c) {
            o();
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void k() {
        psg.e0();
        throw null;
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void l() {
        psg.e0();
        throw null;
    }

    @Override // defpackage.shl, defpackage.wpw
    public final void m() {
        cqw.c();
    }

    @Override // defpackage.shl, defpackage.wpw
    public final wpw u(Function1 function1) {
        return (f1s) ((wpw) cqw.b(new fq8(new lp5(function1, (byte) 3), (byte) 2)));
    }

    @Override // defpackage.shl
    public final cn3 w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
