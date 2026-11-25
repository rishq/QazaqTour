package defpackage;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iy40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final wl60 c;

    public /* synthetic */ iy40(wl60 wl60Var, wl60 wl60Var2, byte b) {
        this.a = b;
        this.b = wl60Var;
        this.c = wl60Var2;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        wl60 wl60Var = this.c;
        wl60 wl60Var2 = this.b;
        switch (b) {
            case 0:
                return new lo40(((iu40) wl60Var2).a(), ((q050) wl60Var).a().f);
            case 1:
                return new tz40((wz40) wl60Var2.g(), ((q050) wl60Var).a());
            case 2:
                return new lo40(((iu40) wl60Var2).a(), ((q050) wl60Var).a().f);
            case 3:
                return new lo40(((iu40) wl60Var2).a(), ((q050) wl60Var).a().f);
            case 4:
                qi40 qi40Var = (qi40) wl60Var2.g();
                vl8 vl8Var = (vl8) wl60Var.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new m750(qi40Var, vl8Var, pp40Var);
            case 5:
                return new za50((ua50) wl60Var2.g(), (av40) wl60Var.g());
            case 6:
                return new rc50(((iu40) wl60Var2).a(), (pa50) wl60Var.g());
            case 7:
                return new nd50(((iu40) wl60Var2).a(), (qo40) wl60Var.g());
            case 8:
                return new ck50((vl8) wl60Var2.g(), ((q050) wl60Var).a(), (byte) 0);
            case 9:
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new hk50(pp40Var2, ((q050) wl60Var2).a(), ((tu40) wl60Var).g(), (byte) 1);
            case 10:
                return new xl50((dl50) wl60Var2.g(), ((Integer) qb40.d.c.a(xa40.Tb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 11:
                return new xl50((dl50) wl60Var2.g(), ((Integer) qb40.d.c.a(xa40.Hb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 12:
                return new cm50((String) wl60Var2.g(), ((Integer) wl60Var.g()).intValue());
            case 13:
                qo40 qo40Var = (qo40) wl60Var2.g();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new hk50(qo40Var, pp40Var3, ((iu40) wl60Var).a(), (byte) 2);
            case 14:
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) wl60Var2.g();
                ((iu40) wl60Var).a();
                return new xj50(scheduledExecutorService, (byte) 6);
            case 15:
                return new rq50(((iu40) wl60Var2).a(), ((tu40) wl60Var).g());
            default:
                return new yr50(((iu40) wl60Var2).a(), (hs50) wl60Var.g());
        }
    }
}
