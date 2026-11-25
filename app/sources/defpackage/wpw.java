package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class wpw {
    public bqw a;
    public long b;
    public boolean c;
    public int d;

    public wpw(long j, bqw bqwVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = bqwVar;
        this.b = j;
        ftu ftuVar = cqw.a;
        if (j != 0) {
            bqw bqwVarD = d();
            long j2 = bqwVarD.d;
            long[] jArr = bqwVarD.e;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = bqwVarD.c;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = bqwVarD.b;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (cqw.c) {
                iA = cqw.f.a(j);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void q(wpw wpwVar) {
        cqw.b.w(wpwVar);
    }

    public final void a() {
        synchronized (cqw.c) {
            b();
            p();
            Unit unit = Unit.a;
        }
    }

    public void b() {
        cqw.d = cqw.d.f(g());
    }

    public void c() {
        this.c = true;
        synchronized (cqw.c) {
            o();
            Unit unit = Unit.a;
        }
    }

    public bqw d() {
        return this.a;
    }

    public abstract Function1 e();

    public boolean f() {
        return false;
    }

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public Function1 i() {
        return null;
    }

    public final wpw j() {
        mxt mxtVar = cqw.b;
        wpw wpwVar = (wpw) mxtVar.f();
        mxtVar.w(this);
        return wpwVar;
    }

    public void k() {
        psg.e0();
        throw null;
    }

    public void l() {
        psg.e0();
        throw null;
    }

    public void n(k6x k6xVar) {
        ftu ftuVar = cqw.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            cqw.t(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(bqw bqwVar) {
        this.a = bqwVar;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract wpw u(Function1 function1);

    public void m() {
    }
}
