package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d94 implements t310 {
    public final t310 b;
    public final eh8 c;
    public final int d;

    public d94(t310 t310Var, eh8 eh8Var, int i) {
        this.b = t310Var;
        this.c = eh8Var;
        this.d = i;
    }

    @Override // defpackage.t310
    public final fcj B() {
        fcj fcjVarB = this.b.B();
        fcjVarB.getClass();
        return fcjVarB;
    }

    @Override // defpackage.t310
    public final boolean G() {
        return true;
    }

    @Override // defpackage.do4
    public final vcw H() {
        vcw vcwVarH = this.b.H();
        vcwVarH.getClass();
        return vcwVarH;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return this.b.Q(ih8Var, obj);
    }

    @Override // defpackage.eh8, defpackage.cw3
    /* JADX INFO: renamed from: a */
    public final t310 q0() {
        t310 t310VarQ0 = this.b.q0();
        t310VarQ0.getClass();
        return t310VarQ0;
    }

    @Override // defpackage.gh8
    public final ysw c() {
        ysw yswVarC = this.b.c();
        yswVarC.getClass();
        return yswVarC;
    }

    @Override // defpackage.t310, defpackage.do4
    public final y210 f() {
        y210 y210VarF = this.b.f();
        y210VarF.getClass();
        return y210VarF;
    }

    @Override // defpackage.bf1
    public final zg1 getAnnotations() {
        return this.b.getAnnotations();
    }

    @Override // defpackage.t310
    public final int getIndex() {
        return this.b.getIndex() + this.d;
    }

    @Override // defpackage.eh8
    public final ckl getName() {
        ckl name = this.b.getName();
        name.getClass();
        return name;
    }

    @Override // defpackage.t310
    public final List getUpperBounds() {
        List upperBounds = this.b.getUpperBounds();
        upperBounds.getClass();
        return upperBounds;
    }

    @Override // defpackage.eh8
    public final eh8 h() {
        return this.c;
    }

    @Override // defpackage.t310
    public final boolean p() {
        return this.b.p();
    }

    @Override // defpackage.t310
    public final sc20 s() {
        sc20 sc20VarS = this.b.s();
        sc20VarS.getClass();
        return sc20VarS;
    }

    public final String toString() {
        return this.b + "[inner-copy]";
    }
}
