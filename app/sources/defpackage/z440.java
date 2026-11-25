package defpackage;

import android.net.NetworkCapabilities;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z440 extends d540 {
    public final z340 i;
    public final long j;
    public final long k;

    public z440(k440 k440Var, z140 z140Var, int i, z340 z340Var, long j, long j2) {
        super(k440Var, "KjFacdNn5PPWCLQokyVsHYZkpB7lI2vjo8OL1Ig4+GFqroO1kDAlu4WZvBEp2Hv+", "4bybCIkxTAtnHNWCdmL1dmda4M1ht3MZm0TchEEbK5g=", z140Var, i, 11);
        this.i = z340Var;
        this.j = j;
        this.k = j2;
    }

    @Override // defpackage.d540
    public final void a() {
        z340 z340Var = this.i;
        if (z340Var != null) {
            String str = (String) this.f.invoke(null, (NetworkCapabilities) z340Var.c, Long.valueOf(this.j), Long.valueOf(this.k));
            y340 y340Var = new y340();
            HashMap mapN0 = gfj.n0(str);
            if (mapN0 != null) {
                y340Var.e = (Long) mapN0.get(0);
                y340Var.f = (Long) mapN0.get(1);
                y340Var.g = (Long) mapN0.get(2);
            }
            synchronized (this.e) {
                try {
                    z140 z140Var = this.e;
                    long jLongValue = y340Var.e.longValue();
                    z140Var.d();
                    m240.D((m240) z140Var.c, jLongValue);
                    if (((Long) y340Var.f).longValue() >= 0) {
                        z140 z140Var2 = this.e;
                        long jLongValue2 = ((Long) y340Var.f).longValue();
                        z140Var2.d();
                        m240.U((m240) z140Var2.c, jLongValue2);
                    }
                    if (((Long) y340Var.g).longValue() >= 0) {
                        z140 z140Var3 = this.e;
                        long jLongValue3 = ((Long) y340Var.g).longValue();
                        z140Var3.d();
                        m240.x0((m240) z140Var3.c, jLongValue3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
