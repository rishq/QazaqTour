package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b850 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final rl60 c;
    public final rl60 d;
    public final rl60 e;

    public b850(rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4) {
        this.a = (byte) 2;
        this.c = rl60Var;
        this.b = rl60Var2;
        this.d = rl60Var3;
        this.e = rl60Var4;
    }

    public dl a() {
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new dl(pp40Var, (ScheduledExecutorService) this.b.g(), (fz40) this.c.g(), (ci50) this.d.g(), (ht50) this.e.g());
    }

    @Override // defpackage.wl60
    public final /* bridge */ /* synthetic */ Object g() {
        byte b = this.a;
        rl60 rl60Var = this.e;
        rl60 rl60Var2 = this.d;
        wl60 wl60Var = this.b;
        rl60 rl60Var3 = this.c;
        switch (b) {
            case 0:
                return new z750((Executor) wl60Var.g(), (tx40) rl60Var3.g(), (j450) rl60Var2.g(), (yw40) rl60Var.g());
            case 1:
                return a();
            default:
                return new a570((ia50) rl60Var3.g(), (a470) wl60Var.g(), (String) rl60Var2.g(), ((Integer) rl60Var.g()).intValue());
        }
    }

    public /* synthetic */ b850(rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, byte b) {
        this.a = b;
        this.b = rl60Var;
        this.c = rl60Var2;
        this.d = rl60Var3;
        this.e = rl60Var4;
    }
}
