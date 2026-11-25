package defpackage;

import android.content.Context;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mb40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final wl60 c;
    public final wl60 d;

    public /* synthetic */ mb40(wl60 wl60Var, wl60 wl60Var2, wl60 wl60Var3, byte b) {
        this.a = b;
        this.b = wl60Var;
        this.c = wl60Var2;
        this.d = wl60Var3;
    }

    public ak50 a() {
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new ak50(pp40Var, (o950) this.b.g(), (pb50) this.c.g(), (lk50) this.d.g(), (byte) 2);
    }

    public fk50 b() {
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        dq50 dq50VarA = ((q050) this.b).a();
        return new fk50(pp40Var, dq50VarA, ((Integer) this.d.g()).intValue());
    }

    public ak50 c() {
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new ak50(pp40Var, (s950) this.b.g(), ((q050) this.c).a(), (String) this.d.g(), (byte) 3);
    }

    public ak50 d() {
        Context contextA = ((iu40) this.b).a();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new ak50(contextA, pp40Var, ((q050) this.c).a(), ((su40) this.d).a());
    }

    @Override // defpackage.wl60
    public final Object g() {
        String string;
        switch (this.a) {
            case 0:
                ((iu40) this.b).a();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.c.g();
                return new lb40(scheduledExecutorService);
            case 1:
                vl8 vl8Var = (vl8) this.b.g();
                np40 np40VarG = ((tu40) this.c).g();
                String str = ((q050) this.d).a().f;
                g620 g620Var = np40VarG.c;
                synchronized (g620Var) {
                    string = ((BigInteger) g620Var.c).toString();
                    g620Var.c = ((BigInteger) g620Var.c).add(BigInteger.ONE);
                    g620Var.d = string;
                }
                return new fp40(vl8Var, np40VarG, string, str);
            case 2:
                return new tb50((ec50) this.b.g(), ((q050) this.c).a(), (String) this.d.g());
            case 3:
                return new tnt((kq50) this.b.g(), (n950) this.c.g(), (pa50) this.d.g());
            case 4:
                return b();
            case 5:
                return a();
            case 6:
                Context contextA = ((iu40) this.b).a();
                lp40 lp40Var = (lp40) this.c.g();
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) this.d.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new rk50(contextA, lp40Var, scheduledExecutorService2, pp40Var);
            case 7:
                return c();
            case 8:
                Object xj50Var = new xj50(((iu40) ((zj50) this.b).a).a(), (byte) 0);
                dl50 dl50Var = (dl50) this.c.g();
                if (true == ((List) this.d.g()).contains("2")) {
                    xj50Var = dl50Var;
                }
                av50.b(xj50Var);
                return xj50Var;
            case 9:
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                el50 el50Var = new el50(pp40Var2, (byte) 2);
                dl50 dl50Var2 = (dl50) this.b.g();
                List list = (List) this.c.g();
                ScheduledExecutorService scheduledExecutorService3 = (ScheduledExecutorService) this.d.g();
                if (list.contains("24")) {
                    return new xl50(dl50Var2, ((Integer) qb40.d.c.a(xa40.Ob)).intValue(), scheduledExecutorService3);
                }
                return new xl50(el50Var, ((Integer) qb40.d.c.a(xa40.Ob)).intValue(), scheduledExecutorService3);
            case 10:
                Object objG = ((am50) this.b).g();
                dl50 dl50Var3 = (dl50) this.c.g();
                if (true == ((List) this.d.g()).contains("29")) {
                    objG = dl50Var3;
                }
                av50.b(objG);
                return objG;
            case 11:
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new ak50((Object) pp40Var3, ((q050) this.b).a(), this.c.g(), (Object) ((hu40) this.d).g(), (byte) 5);
            default:
                return d();
        }
    }
}
