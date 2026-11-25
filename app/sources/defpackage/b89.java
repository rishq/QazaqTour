package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class b89 extends hh8 implements s79, eo4 {
    public final fcj g;
    public final zt8 h;
    public List i;
    public final c6 j;
    public final rmr k;
    public final dkl l;
    public final p410 m;
    public final of20 n;
    public final p79 o;
    public vcw p;
    public vcw q;
    public List r;
    public vcw s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b89(fcj fcjVar, eh8 eh8Var, zg1 zg1Var, ckl cklVar, zt8 zt8Var, rmr rmrVar, dkl dklVar, p410 p410Var, of20 of20Var, p79 p79Var) {
        super(eh8Var, zg1Var, cklVar, ysw.P0);
        fcjVar.getClass();
        eh8Var.getClass();
        zg1Var.getClass();
        cklVar.getClass();
        zt8Var.getClass();
        rmrVar.getClass();
        dklVar.getClass();
        p410Var.getClass();
        of20Var.getClass();
        fcjVar.getClass();
        eh8Var.getClass();
        zg1Var.getClass();
        cklVar.getClass();
        zt8Var.getClass();
        this.g = fcjVar;
        this.h = zt8Var;
        this.j = new c6(this);
        this.k = rmrVar;
        this.l = dklVar;
        this.m = p410Var;
        this.n = of20Var;
        this.o = p79Var;
    }

    @Override // defpackage.do4
    public final vcw H() {
        vcw vcwVar = this.s;
        if (vcwVar != null) {
            return vcwVar;
        }
        Intrinsics.l("defaultTypeImpl");
        throw null;
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.eo4
    public final List K() {
        List list = this.i;
        if (list != null) {
            return list;
        }
        Intrinsics.l("declaredTypeParametersImpl");
        throw null;
    }

    @Override // defpackage.s79
    public final s4 M() {
        return this.k;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return false;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.h(this, obj);
    }

    @Override // defpackage.tnx
    public final gh8 e(m410 m410Var) {
        m410Var.getClass();
        if (m410Var.a.e()) {
            return this;
        }
        eh8 eh8VarH = h();
        eh8VarH.getClass();
        zg1 annotations = getAnnotations();
        annotations.getClass();
        ckl name = getName();
        name.getClass();
        b89 b89Var = new b89(this.g, eh8VarH, annotations, name, this.h, this.k, this.l, this.m, this.n, this.o);
        List listK = K();
        vcw vcwVarS0 = s0();
        sc20 sc20Var = sc20.INVARIANT;
        b89Var.t0(listK, f6j.D(m410Var.f(vcwVarS0, sc20Var)), f6j.D(m410Var.f(r0(), sc20Var)));
        return b89Var;
    }

    @Override // defpackage.do4
    public final y210 f() {
        return this.j;
    }

    @Override // defpackage.eo4
    public final boolean g() {
        return t410.c(s0(), new c1(this, (byte) 2), null);
    }

    @Override // defpackage.xtk
    public final zt8 getVisibility() {
        return this.h;
    }

    @Override // defpackage.xtk
    public final boolean isExternal() {
        return false;
    }

    public final vcw r0() {
        vcw vcwVar = this.q;
        if (vcwVar != null) {
            return vcwVar;
        }
        Intrinsics.l("expandedType");
        throw null;
    }

    public final vcw s0() {
        vcw vcwVar = this.p;
        if (vcwVar != null) {
            return vcwVar;
        }
        Intrinsics.l("underlyingType");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0034  */
    public final void t0(List list, vcw vcwVar, vcw vcwVar2) {
        x9l x9lVar;
        kuk kukVarH0;
        vcw vcwVarB0;
        list.getClass();
        vcwVar.getClass();
        vcwVar2.getClass();
        this.i = list;
        this.p = vcwVar;
        this.q = vcwVar2;
        this.r = pny.b(this);
        if (hzg.D(r0())) {
            x9lVar = null;
        } else {
            do4 do4VarC = r0().c0().C();
            if (do4VarC instanceof x9l) {
                x9lVar = (x9l) do4VarC;
            } else {
                x9lVar = null;
            }
        }
        if (x9lVar == null || (kukVarH0 = x9lVar.h0()) == null) {
            kukVarH0 = juk.b;
        }
        kuk kukVar = kukVarH0;
        hbw hbwVar = new hbw(this);
        jua juaVar = t410.a;
        if (oua.f(this)) {
            vcwVarB0 = oua.c(mua.UNABLE_TO_SUBSTITUTE_TYPE, toString());
        } else {
            y210 y210VarF = f();
            if (y210VarF == null) {
                t410.a(12);
                throw null;
            }
            List listD = t410.d(((c6) y210VarF).getParameters());
            t210.c.getClass();
            vcwVarB0 = isg.b0(t210.d, y210VarF, listD, false, kukVar, hbwVar);
        }
        this.s = vcwVarB0;
    }

    @Override // defpackage.fh8, defpackage.df1
    public final String toString() {
        return "typealias " + getName().b();
    }

    @Override // defpackage.s79
    public final p410 v() {
        return this.m;
    }

    @Override // defpackage.s79
    public final dkl y() {
        return this.l;
    }

    @Override // defpackage.s79
    public final p79 z() {
        return this.o;
    }

    @Override // defpackage.hh8, defpackage.fh8, defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final eh8 q0() {
        return this;
    }

    @Override // defpackage.hh8, defpackage.fh8, defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final do4 q0() {
        return this;
    }

    @Override // defpackage.hh8
    public final gh8 q0() {
        return this;
    }
}
