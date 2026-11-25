package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dl50 implements om50 {
    public final AtomicReference a = new AtomicReference();
    public final AtomicReference b = new AtomicReference(Boolean.FALSE);
    public final vl8 c;
    public final pp40 d;
    public final om50 e;
    public final long f;
    public final pa50 g;

    public dl50(om50 om50Var, long j, vl8 vl8Var, pp40 pp40Var, pa50 pa50Var) {
        this.c = vl8Var;
        this.e = om50Var;
        this.f = j;
        this.d = pp40Var;
        this.g = pa50Var;
    }

    @Override // defpackage.om50
    public final int b() {
        return this.e.b();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    @Override // defpackage.om50
    public final lpi g() {
        cl50 cl50Var;
        qa40 qa40Var = xa40.tb;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            if (((Boolean) qb40Var.c.a(xa40.sb)).booleanValue() && !((Boolean) this.b.getAndSet(Boolean.TRUE)).booleanValue()) {
                op40 op40Var = qp40.d;
                bl50 bl50Var = new bl50(this, (byte) 0);
                long j = this.f;
                op40Var.scheduleWithFixedDelay(bl50Var, j, j, TimeUnit.MILLISECONDS);
            }
            synchronized (this) {
                try {
                    cl50Var = (cl50) this.a.get();
                    if (cl50Var == null) {
                        lpi lpiVarG = this.e.g();
                        this.a.set(new cl50(lpiVarG, this.f, this.c));
                        return lpiVarG;
                    }
                    if (!((Boolean) this.b.get()).booleanValue()) {
                        vl8 vl8Var = cl50Var.c;
                        long j2 = cl50Var.b;
                        vl8Var.getClass();
                        if (j2 < SystemClock.elapsedRealtime()) {
                            lpi lpiVar = cl50Var.a;
                            om50 om50Var = this.e;
                            cl50 cl50Var2 = new cl50(om50Var.g(), this.f, this.c);
                            this.a.set(cl50Var2);
                            if (((Boolean) qb40Var.c.a(xa40.ub)).booleanValue()) {
                                if (((Boolean) qb40Var.c.a(xa40.vb)).booleanValue()) {
                                    f000 f000VarA = this.g.a();
                                    f000VarA.B("action", "scs");
                                    f000VarA.B("sid", String.valueOf(this.e.b()));
                                    f000VarA.Q();
                                }
                                return lpiVar;
                            }
                            cl50Var = cl50Var2;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            cl50Var = (cl50) this.a.get();
            if (cl50Var != null) {
                vl8 vl8Var2 = cl50Var.c;
                long j3 = cl50Var.b;
                vl8Var2.getClass();
                if (j3 < SystemClock.elapsedRealtime()) {
                    om50 om50Var2 = this.e;
                    cl50 cl50Var3 = new cl50(om50Var2.g(), this.f, this.c);
                    this.a.set(cl50Var3);
                    cl50Var = cl50Var3;
                }
            } else {
                om50 om50Var3 = this.e;
                cl50 cl50Var4 = new cl50(om50Var3.g(), this.f, this.c);
                this.a.set(cl50Var4);
                cl50Var = cl50Var4;
            }
        }
        return cl50Var.a;
    }
}
