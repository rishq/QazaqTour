package defpackage;

import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nn50 implements om50 {
    public final lp40 a;
    public final boolean b;
    public final boolean c;
    public final ScheduledExecutorService d;
    public final pp40 e;
    public final int f;
    public final int g;

    public nn50(lp40 lp40Var, boolean z, boolean z2, pp40 pp40Var, ScheduledExecutorService scheduledExecutorService, int i, int i2) {
        this.a = lp40Var;
        this.b = z;
        this.c = z2;
        this.e = pp40Var;
        this.d = scheduledExecutorService;
        this.f = i;
        this.g = i2;
    }

    @Override // defpackage.om50
    public final int b() {
        return 50;
    }

    @Override // defpackage.om50
    public final lpi g() {
        qa40 qa40Var = xa40.F6;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue() && this.c) {
            return ha50.e(new gk50(null, (byte) 5));
        }
        if (this.g == 2) {
            return ha50.e(new gk50(null, (byte) 5));
        }
        if (!(((Boolean) wa40Var2.a(xa40.H6)).booleanValue() ? Arrays.asList(((String) wa40Var2.a(xa40.I6)).split(",")).contains(String.valueOf(this.f)) : this.b)) {
            return ha50.e(new gk50(null, (byte) 5));
        }
        f660 f660Var = f660.c;
        ew30 ew30Var = new ew30((byte) 16);
        pp40 pp40Var = this.e;
        return ha50.b(ha50.i(ha50.g(f660Var, ew30Var, pp40Var), ((Long) tc40.b.e()).longValue(), TimeUnit.MILLISECONDS, this.d), Exception.class, new dx30(this, (byte) 7), pp40Var);
    }
}
