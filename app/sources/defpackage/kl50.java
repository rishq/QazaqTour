package defpackage;

import android.content.Context;
import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kl50 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final sl60 c;

    public kl50(rl60 rl60Var, x050 x050Var) {
        this.a = HttpConstants.CR;
        this.b = rl60Var;
        this.c = x050Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x01b7  */
    @Override // defpackage.wl60
    public final Object g() {
        Object r260Var;
        byte b = this.a;
        sl60 sl60Var = this.c;
        wl60 wl60Var = this.b;
        switch (b) {
            case 0:
                return new xl50(((mb40) sl60Var).a(), ((Integer) qb40.d.c.a(xa40.Yb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 1:
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new xl50(new mk50(pp40Var, ((iu40) ((ya50) sl60Var).b).a(), (byte) 0), ((Integer) qb40.d.c.a(xa40.gc)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 2:
                return new xl50(new xj50((co50) ((ya50) sl60Var).b.g(), (byte) 3), ((Integer) qb40.d.c.a(xa40.Sb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 3:
                return new xl50(((mb40) sl60Var).c(), ((Integer) qb40.d.c.a(xa40.Zb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 4:
                Context contextA = ((iu40) ((ya50) sl60Var).b).a();
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new xl50(new mk50(contextA, pp40Var2, (byte) 3), ((Integer) qb40.d.c.a(xa40.Rb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 5:
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                mk50 mk50Var = new mk50(pp40Var3, ((iu40) ((ya50) sl60Var).b).a(), (byte) 4);
                Context contextA2 = ((iu40) wl60Var).a();
                if (((Boolean) qb40.d.c.a(xa40.Ya)).booleanValue()) {
                    m170 m170Var = g470.A.c;
                    if (m170.c(contextA2)) {
                        int i = t160.d;
                        r260Var = new r260(mk50Var);
                    } else {
                        int i2 = t160.d;
                        r260Var = m260.k;
                    }
                } else {
                    int i3 = t160.d;
                    r260Var = m260.k;
                }
                av50.b(r260Var);
                return r260Var;
            case 6:
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new xl50(new ck50(pp40Var4, ((q050) ((ya50) sl60Var).b).a(), (byte) 3), ((Integer) qb40.d.c.a(xa40.dc)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 7:
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new xl50(new ck50(pp40Var5, (ec50) ((ya50) sl60Var).b.g(), (byte) 5), ((Integer) qb40.d.c.a(xa40.Pb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 8:
                return new xl50(new xj50((ep50) ((ya50) sl60Var).b.g(), (byte) 4), ((Integer) qb40.d.c.a(xa40.ec)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 9:
                pp40 pp40Var6 = qp40.a;
                av50.b(pp40Var6);
                return new xl50(new el50(((iu40) ((ya50) sl60Var).b).a(), pp40Var6), ((Integer) qb40.d.c.a(xa40.Nb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 10:
                return new xl50(((mb40) sl60Var).d(), ((Integer) qb40.d.c.a(xa40.Lb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 11:
                iy40 iy40Var = (iy40) sl60Var;
                qo40 qo40Var = (qo40) iy40Var.b.g();
                pp40 pp40Var7 = qp40.a;
                av50.b(pp40Var7);
                return new xl50(new hk50(qo40Var, pp40Var7, ((iu40) iy40Var.c).a(), (byte) 2), ((Integer) qb40.d.c.a(xa40.Kb)).intValue(), (ScheduledExecutorService) wl60Var.g());
            case 12:
                pp40 pp40Var8 = qp40.a;
                av50.b(pp40Var8);
                return new xl50(new mk50(pp40Var8, ((iu40) ((ya50) sl60Var).b).a(), (byte) 5), ((Integer) qb40.d.c.a(xa40.Ib)).intValue(), (ScheduledExecutorService) wl60Var.g());
            default:
                pp40 pp40Var9 = qp40.a;
                av50.b(pp40Var9);
                return new wr50(pp40Var9, (ScheduledExecutorService) wl60Var.g(), new vr50(((x050) sl60Var).b.g()));
        }
    }

    public /* synthetic */ kl50(sl60 sl60Var, wl60 wl60Var, byte b) {
        this.a = b;
        this.c = sl60Var;
        this.b = wl60Var;
    }
}
