package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kb40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final wl60 c;
    public final wl60 d;
    public final wl60 e;

    public kb40(iu40 iu40Var, su40 su40Var, rl60 rl60Var, rl60 rl60Var2) {
        this.a = (byte) 15;
        this.d = iu40Var;
        this.e = su40Var;
        this.b = rl60Var;
        this.c = rl60Var2;
    }

    public w4g a() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ((rl60) this.b).g();
        rx60 rx60Var = (rx60) ((rl60) this.c).g();
        tp50 tp50Var = (tp50) ((rl60) this.d).g();
        sa50 sa50Var = (sa50) ((rl60) this.e).g();
        w4g w4gVar = new w4g();
        w4gVar.a = 0L;
        w4gVar.d = scheduledExecutorService;
        w4gVar.e = rx60Var;
        w4gVar.f = tp50Var;
        w4gVar.g = sa50Var;
        return w4gVar;
    }

    public ngu b() {
        Context contextA = ((iu40) this.b).a();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new ngu(contextA, pp40Var, ((xl60) this.c).g(), (hs50) this.d.g(), (pa50) this.e.g());
    }

    public si50 c() {
        return new si50((wr50) ((rl60) this.b).g(), (pp40) this.c.g(), (pg50) this.d.g(), (sg50) ((sl60) this.e).g(), (byte) 0);
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        wl60 wl60Var = this.c;
        wl60 wl60Var2 = this.b;
        wl60 wl60Var3 = this.e;
        wl60 wl60Var4 = this.d;
        switch (b) {
            case 0:
                return a();
            case 1:
                jo40 jo40Var = (jo40) wl60Var4;
                return new si50((wr50) ((rl60) wl60Var2).g(), (pp40) wl60Var.g(), ((kx40) wl60Var3).a(), new yg50((byte) 0, (Context) jo40Var.b.g(), (dv40) jo40Var.c.a), (byte) 0);
            case 2:
                jo40 jo40Var2 = (jo40) wl60Var4;
                return new si50((wr50) ((rl60) wl60Var2).g(), (pp40) wl60Var.g(), ((kx40) wl60Var3).a(), new gh50((Context) jo40Var2.b.g(), (py40) jo40Var2.c.a), (byte) 0);
            case 3:
                f150 f150Var = (f150) ((rl60) wl60Var2).g();
                fp50 fp50VarA = ((lz40) wl60Var).a();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) wl60Var4.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new i050(f150Var, fp50VarA, scheduledExecutorService, pp40Var, (String) ((lz40) wl60Var3).b.d);
            case 4:
                jo40 jo40Var3 = (jo40) wl60Var4;
                return new si50((wr50) ((rl60) wl60Var2).g(), (pp40) wl60Var.g(), ((kx40) wl60Var3).a(), new yg50((byte) 1, (Context) jo40Var3.b.g(), (iv40) jo40Var3.c.a), (byte) 0);
            case 5:
                q540 q540Var = (q540) ((rl60) wl60Var2).g();
                Executor executor = (Executor) wl60Var.g();
                Context context = (Context) wl60Var4.g();
                return new tx40(executor, new jx40(context, q540Var), (vl8) wl60Var3.g());
            case 6:
                i950 i950Var = (i950) wl60Var.g();
                t850 t850Var = (t850) ((p550) wl60Var4).b.d;
                av50.b(t850Var);
                tx40 tx40Var = (tx40) ((rl60) wl60Var2).g();
                n550 n550Var = (n550) ((b050) wl60Var3).b.g();
                av50.b(n550Var);
                return new y650(i950Var, t850Var, tx40Var, n550Var);
            case 7:
                return new m850(((iu40) wl60Var2).a(), ((sf40) wl60Var).a(), ((o650) wl60Var4).a(), (x550) ((bn50) wl60Var3).g());
            case 8:
                return new n850((String) ((lz40) wl60Var2).b.d, (x550) ((bn50) wl60Var).g(), ((sf40) wl60Var4).a(), (pa50) wl60Var3.g());
            case 9:
                jo40 jo40Var4 = (jo40) wl60Var4;
                return new si50((wr50) ((rl60) wl60Var2).g(), (pp40) wl60Var.g(), ((kx40) wl60Var3).a(), new yg50((byte) 2, (Context) jo40Var4.b.g(), (mv40) jo40Var4.c.a), (byte) 0);
            case 10:
                return new cg50(((iu40) wl60Var4).a(), (cf50) ((rl60) wl60Var2).g(), (g370) wl60Var3.g(), (pa50) ((rl60) wl60Var).g());
            case 11:
                return c();
            case 12:
                return new si50((wr50) ((rl60) wl60Var2).g(), (pp40) wl60Var.g(), (eb40) ((yi50) wl60Var4).b.c, new w030((iv40) ((bb50) wl60Var3).b.a, (byte) 17), (byte) 1);
            case 13:
                return b();
            case 14:
                return new rt50((ut50) ((rl60) wl60Var2).g(), new qt50((pa50) ((u950) wl60Var4).b.g()), ((iu40) wl60Var3).a(), (vl8) ((rl60) wl60Var).g());
            default:
                return new ut50(((iu40) wl60Var4).a(), ((su40) wl60Var3).a(), (ScheduledExecutorService) ((rl60) wl60Var2).g(), (vl8) ((rl60) wl60Var).g());
        }
    }

    public kb40(iu40 iu40Var, rl60 rl60Var, wl60 wl60Var, rl60 rl60Var2) {
        this.a = (byte) 10;
        this.d = iu40Var;
        this.b = rl60Var;
        this.e = wl60Var;
        this.c = rl60Var2;
    }

    public kb40(rl60 rl60Var, p550 p550Var, rl60 rl60Var2, b050 b050Var) {
        this.a = (byte) 6;
        this.c = rl60Var;
        this.d = p550Var;
        this.b = rl60Var2;
        this.e = b050Var;
    }

    public kb40(rl60 rl60Var, u950 u950Var, iu40 iu40Var, rl60 rl60Var2) {
        this.a = (byte) 14;
        this.b = rl60Var;
        this.d = u950Var;
        this.e = iu40Var;
        this.c = rl60Var2;
    }

    public /* synthetic */ kb40(wl60 wl60Var, wl60 wl60Var2, wl60 wl60Var3, wl60 wl60Var4, byte b) {
        this.a = b;
        this.b = wl60Var;
        this.c = wl60Var2;
        this.d = wl60Var3;
        this.e = wl60Var4;
    }
}
