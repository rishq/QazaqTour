package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qbv {
    public final oig a;
    public final oig b;
    public final double c;
    public double d;
    public final double e;
    public final v2y f;
    public final v2y g;
    public final oig h;
    public final oig i;
    public final v2y j;
    public final v2y k;

    public qbv(oig oigVar, oig oigVar2) {
        oigVar.getClass();
        oigVar2.getClass();
        this.a = oigVar;
        this.b = oigVar2;
        f8j f8jVar = oigVar.b;
        f8j f8jVar2 = oigVar2.b;
        final byte b = 1;
        this.c = nn1.z(f8jVar, f8jVar2, true);
        this.e = f8jVar2.f() - f8jVar.f();
        final byte b2 = 0;
        this.f = myh.b(new Function0(this) { // from class: lbv
            public final /* synthetic */ qbv c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                qbv qbvVar = this.c;
                switch (b3) {
                    case 0:
                        return qbvVar.b.b.c().v(qbvVar.a.b.c());
                    case 1:
                        return ((kd20) qbvVar.f.getValue()).o();
                    case 2:
                        return qbvVar.i.b.c().v(qbvVar.h.b.c());
                    default:
                        return ((kd20) qbvVar.j.getValue()).o();
                }
            }
        });
        this.g = myh.b(new Function0(this) { // from class: lbv
            public final /* synthetic */ qbv c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                qbv qbvVar = this.c;
                switch (b3) {
                    case 0:
                        return qbvVar.b.b.c().v(qbvVar.a.b.c());
                    case 1:
                        return ((kd20) qbvVar.f.getValue()).o();
                    case 2:
                        return qbvVar.i.b.c().v(qbvVar.h.b.c());
                    default:
                        return ((kd20) qbvVar.j.getValue()).o();
                }
            }
        });
        this.h = new oig(f8jVar.a(), f8jVar.d(), 0.0d, oigVar.a);
        this.i = new oig(f8jVar2.a(), f8jVar2.d(), 0.0d, oigVar2.a);
        final byte b3 = 2;
        this.j = myh.b(new Function0(this) { // from class: lbv
            public final /* synthetic */ qbv c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                qbv qbvVar = this.c;
                switch (b4) {
                    case 0:
                        return qbvVar.b.b.c().v(qbvVar.a.b.c());
                    case 1:
                        return ((kd20) qbvVar.f.getValue()).o();
                    case 2:
                        return qbvVar.i.b.c().v(qbvVar.h.b.c());
                    default:
                        return ((kd20) qbvVar.j.getValue()).o();
                }
            }
        });
        final byte b4 = 3;
        this.k = myh.b(new Function0(this) { // from class: lbv
            public final /* synthetic */ qbv c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                qbv qbvVar = this.c;
                switch (b5) {
                    case 0:
                        return qbvVar.b.b.c().v(qbvVar.a.b.c());
                    case 1:
                        return ((kd20) qbvVar.f.getValue()).o();
                    case 2:
                        return qbvVar.i.b.c().v(qbvVar.h.b.c());
                    default:
                        return ((kd20) qbvVar.j.getValue()).o();
                }
            }
        });
    }

    public final double a(nj njVar, vg9 vg9Var) {
        njVar.getClass();
        vg9Var.getClass();
        vg9 vg9Var2 = vg9.Forward;
        double d = this.e;
        if (vg9Var != vg9Var2) {
            d = -d;
        }
        return ((Math.abs(d) / 100.0d) + (this.c / 1000.0d)) / (d >= 0.0d ? njVar.a : njVar.b);
    }

    public final double b(id20 id20Var) {
        kd20 kd20VarC;
        id20Var.getClass();
        double dM = ((kd20) this.f.getValue()).m();
        oig oigVar = this.a;
        if (dM == 0.0d || id20Var.equals(oigVar)) {
            kd20VarC = oigVar.b.c();
        } else {
            f8j f8jVar = oigVar.b;
            kd20 kd20VarN = id20Var.n(f8jVar.c());
            v2y v2yVar = this.g;
            double dK = ((kd20) v2yVar.getValue()).k(kd20VarN);
            if (dK <= 0.0d) {
                kd20VarC = f8jVar.c();
            } else {
                kd20VarC = dK >= dM ? this.b.b.c() : f8jVar.c().p(((kd20) v2yVar.getValue()).r(Double.valueOf(dK)));
            }
        }
        return kd20VarC.n(id20Var).m();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qbv)) {
            return false;
        }
        qbv qbvVar = (qbv) obj;
        return Intrinsics.f(this.a, qbvVar.a) && Intrinsics.f(this.b, qbvVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Segment(startLocation=" + this.a + ", endLocation=" + this.b + ")";
    }
}
