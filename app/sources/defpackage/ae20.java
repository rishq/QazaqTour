package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ae20 {
    public final dcd a;
    public af1 b;
    public af1 c;
    public af1 d;
    public final float e;

    public ae20(dcd dcdVar) {
        this.a = dcdVar;
        this.e = dcdVar.o();
    }

    public final af1 a(af1 af1Var, af1 af1Var2) {
        af1 af1VarC = this.d;
        if (af1VarC == null) {
            af1VarC = af1Var.c();
            this.d = af1VarC;
        }
        int iB = af1VarC.b();
        int i = 0;
        while (true) {
            af1 af1Var3 = this.d;
            if (i >= iB) {
                if (af1Var3 != null) {
                    return af1Var3;
                }
                Intrinsics.l("targetVector");
                throw null;
            }
            if (af1Var3 == null) {
                Intrinsics.l("targetVector");
                throw null;
            }
            af1Var3.e(i, this.a.s(af1Var.a(i), af1Var2.a(i)));
            i++;
        }
    }

    public final af1 b(long j, af1 af1Var, af1 af1Var2) {
        af1 af1VarC = this.c;
        if (af1VarC == null) {
            af1VarC = af1Var.c();
            this.c = af1VarC;
        }
        int iB = af1VarC.b();
        int i = 0;
        while (true) {
            af1 af1Var3 = this.c;
            if (i >= iB) {
                if (af1Var3 != null) {
                    return af1Var3;
                }
                Intrinsics.l("velocityVector");
                throw null;
            }
            if (af1Var3 == null) {
                Intrinsics.l("velocityVector");
                throw null;
            }
            af1Var.getClass();
            af1Var3.e(i, this.a.t(j, af1Var2.a(i)));
            i++;
        }
    }
}
