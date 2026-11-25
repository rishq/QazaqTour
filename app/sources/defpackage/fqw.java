package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class fqw extends l6x implements kqw, uhl, w5x {
    public eqw c;

    public fqw(float f) {
        wpw wpwVarH = cqw.h();
        eqw eqwVar = new eqw(wpwVarH.g(), f);
        if (!(wpwVarH instanceof a1f)) {
            eqwVar.b = new eqw(1L, f);
        }
        this.c = eqwVar;
    }

    @Override // defpackage.kqw
    public final oqw b() {
        return vlf.t;
    }

    @Override // defpackage.uhl
    public final Object component1() {
        return Float.valueOf(g());
    }

    @Override // defpackage.uhl
    public final Function1 component2() {
        return new rc1(this, (byte) 5);
    }

    public final float g() {
        return ((eqw) cqw.s(this.c, this)).c;
    }

    @Override // defpackage.w5x
    public Object getValue() {
        return Float.valueOf(g());
    }

    public final void h(float f) {
        wpw wpwVarH;
        eqw eqwVar = (eqw) cqw.f(this.c);
        if (eqwVar.c == f) {
            return;
        }
        eqw eqwVar2 = this.c;
        synchronized (cqw.c) {
            wpwVarH = cqw.h();
            ((eqw) cqw.n(eqwVar2, this, wpwVarH, eqwVar)).c = f;
            Unit unit = Unit.a;
        }
        cqw.l(wpwVarH, this);
    }

    @Override // defpackage.k6x
    public final void k(n6x n6xVar) {
        this.c = (eqw) n6xVar;
    }

    @Override // defpackage.k6x
    public final n6x l() {
        return this.c;
    }

    @Override // defpackage.k6x
    public final n6x n(n6x n6xVar, n6x n6xVar2, n6x n6xVar3) {
        if (((eqw) n6xVar2).c == ((eqw) n6xVar3).c) {
            return n6xVar2;
        }
        return null;
    }

    @Override // defpackage.uhl
    public void setValue(Object obj) {
        h(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((eqw) cqw.f(this.c)).c + ")@" + hashCode();
    }
}
