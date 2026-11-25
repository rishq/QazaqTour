package defpackage;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dxq extends z5x {
    public final qtg p;
    public final qyn q;
    public final bxq r;

    public dxq(qtg qtgVar) {
        super(qtgVar, cxq.b, wwu.UNKNOWN, 100);
        this.p = qtgVar;
        qyn qynVar = new qyn(this, (byte) 27);
        this.q = qynVar;
        this.r = new bxq(qynVar, new wyp(1, this, dxq.class, "onPowerSaveModeChanged", "onPowerSaveModeChanged(Z)V", 0, (byte) 11));
    }

    @Override // defpackage.z5x, defpackage.e98
    public final void f() {
        super.f();
        da30 da30Var = da30.f;
        qtg qtgVar = this.p;
        vy2 vy2VarA = qtgVar.n.a(da30Var);
        Context context = qtgVar.e;
        bxq bxqVar = this.r;
        bxqVar.getClass();
        context.getClass();
        c9i c9iVar = new c9i(bxqVar, context, (byte) 21);
        ScheduledExecutorService scheduledExecutorService = vy2VarA.a;
        scheduledExecutorService.submit(c9iVar).getClass();
        scheduledExecutorService.submit(new vke(this, (byte) 19)).getClass();
    }

    @Override // defpackage.z5x
    public final boolean h() {
        return false;
    }

    public final void k(boolean z) {
        long jD = this.d.d();
        Object obj = this.l.get();
        obj.getClass();
        if (obj != wwu.UNKNOWN || z) {
            z5x.j(this, z ? wwu.LOW : wwu.NORMAL, jD);
        }
    }
}
