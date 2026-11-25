package defpackage;

import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hk50 implements om50 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public hk50(lp40 lp40Var, ScheduledExecutorService scheduledExecutorService, pp40 pp40Var) {
        this.a = (byte) 3;
        this.b = lp40Var;
        this.d = scheduledExecutorService;
        this.c = pp40Var;
    }

    @Override // defpackage.om50
    public final int b() {
        switch (this.a) {
            case 0:
                return 6;
            case 1:
                return 9;
            case 2:
                return 34;
            default:
                return 43;
        }
    }

    @Override // defpackage.om50
    public final lpi g() {
        byte b = this.a;
        Object obj = this.b;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pp40 pp40Var = (pp40) obj3;
                lpi lpiVarH = ha50.h((lpi) obj, new ry30((byte) 10), pp40Var);
                qa40 qa40Var = xa40.cc;
                qb40 qb40Var = qb40.d;
                if (((Integer) qb40Var.c.a(qa40Var)).intValue() > 0) {
                    lpiVarH = ha50.i(lpiVarH, ((Integer) qb40Var.c.a(qa40Var)).intValue(), timeUnit, (ScheduledExecutorService) obj2);
                }
                return ha50.c(lpiVarH, Throwable.class, new ry30((byte) 11), pp40Var);
            case 1:
                return ((pp40) obj).b(new mh9(this, (byte) 18));
            case 2:
                return ((pp40) obj3).b(new im50(this, (byte) 0));
            default:
                pp40 pp40Var2 = (pp40) obj3;
                qa40 qa40Var2 = xa40.P2;
                qb40 qb40Var2 = qb40.d;
                if (((Boolean) qb40Var2.c.a(qa40Var2)).booleanValue()) {
                    if (((Boolean) qb40Var2.c.a(xa40.U2)).booleanValue()) {
                        lpi lpiVarH2 = ha50.h(qx50.c(Tasks.d(null)), new ry30((byte) 14), pp40Var2);
                        if (((Boolean) pb40.a.e()).booleanValue()) {
                            lpiVarH2 = ha50.i(lpiVarH2, ((Long) pb40.b.e()).longValue(), timeUnit, (ScheduledExecutorService) obj2);
                        }
                        return ha50.b(lpiVarH2, Exception.class, new dx30(this, (byte) 6), pp40Var2);
                    }
                }
                return ha50.e(new sk50(null, -1, (byte) 3));
        }
    }

    public /* synthetic */ hk50(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
