package defpackage;

import android.content.Context;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u950 implements sl60 {
    public final /* synthetic */ byte a;
    public final rl60 b;

    public /* synthetic */ u950(rl60 rl60Var, byte b) {
        this.a = b;
        this.b = rl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        rl60 rl60Var = this.b;
        switch (b) {
            case 0:
                v950 v950Var = (v950) rl60Var.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new i450(v950Var, pp40Var);
            case 1:
                ea50 ea50Var = (ea50) rl60Var.g();
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new i450(ea50Var, pp40Var2);
            case 2:
                ea50 ea50Var2 = (ea50) rl60Var.g();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new i450(ea50Var2, pp40Var3);
            case 3:
                ra50 ra50Var = (ra50) rl60Var.g();
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new i450(ra50Var, pp40Var4);
            case 4:
                sa50 sa50Var = (sa50) rl60Var.g();
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new pa50(sa50Var, pp40Var5);
            case 5:
                return new ua50((vl8) rl60Var.g());
            case 6:
                tb50 tb50Var = (tb50) rl60Var.g();
                pp40 pp40Var6 = qp40.a;
                av50.b(pp40Var6);
                return new i450(tb50Var, pp40Var6);
            case 7:
                return new i450((rc50) rl60Var.g(), qp40.g);
            case 8:
                return new i450((rc50) rl60Var.g(), qp40.g);
            case 9:
                Context context = (Context) rl60Var.g();
                pp40 pp40Var7 = qp40.a;
                av50.b(pp40Var7);
                return new ed50(context, pp40Var7, (byte) 0);
            case 10:
                se50 se50Var = (se50) rl60Var.g();
                pp40 pp40Var8 = qp40.a;
                av50.b(pp40Var8);
                return new i450(se50Var, pp40Var8);
            case 11:
                return new eq50((x340) rl60Var.g());
            case 12:
                return new i450((rq50) rl60Var.g(), qp40.g);
            case 13:
                ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, (ThreadFactory) rl60Var.g()));
                av50.b(scheduledExecutorServiceUnconfigurableScheduledExecutorService);
                return scheduledExecutorServiceUnconfigurableScheduledExecutorService;
            case 14:
                return new gt50((cf50) rl60Var.g());
            case 15:
                return new nt50((rt50) rl60Var.g());
            case 16:
                return new qt50((pa50) rl60Var.g());
            default:
                return new a470((sa50) rl60Var.g());
        }
    }
}
