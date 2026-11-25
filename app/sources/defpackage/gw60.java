package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gw60 extends g440 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gw60(Object obj, sp60 sp60Var, byte b) {
        super(sp60Var);
        this.e = b;
        this.f = obj;
    }

    @Override // defpackage.g440
    public final void c() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                kl8 kl8Var = (kl8) obj;
                vv60 vv60Var = (vv60) kl8Var.e;
                vv60Var.S1();
                ln60 ln60Var = (ln60) vv60Var.c;
                ln60Var.o.getClass();
                kl8Var.m(SystemClock.elapsedRealtime(), false, false);
                r740 r740VarL = ln60Var.l();
                ln60Var.o.getClass();
                r740VarL.Y1(SystemClock.elapsedRealtime());
                break;
            default:
                nw60 nw60Var = (nw60) obj;
                nw60Var.a2();
                nw60Var.j().p.b("Starting upload from DelayedRunnable");
                nw60Var.d.g0();
                break;
        }
    }
}
