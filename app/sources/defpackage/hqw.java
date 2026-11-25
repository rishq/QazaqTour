package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hqw extends l6x implements kqw, uhl, w5x {
    public gqw c;

    public hqw(int i) {
        wpw wpwVarH = cqw.h();
        gqw gqwVar = new gqw(wpwVarH.g(), i);
        if (!(wpwVarH instanceof a1f)) {
            gqwVar.b = new gqw(1L, i);
        }
        this.c = gqwVar;
    }

    @Override // defpackage.kqw
    public final oqw b() {
        return vlf.t;
    }

    @Override // defpackage.uhl
    public final Object component1() {
        return Integer.valueOf(g());
    }

    @Override // defpackage.uhl
    public final Function1 component2() {
        return new kht(this, (byte) 4);
    }

    public final int g() {
        return ((gqw) cqw.s(this.c, this)).c;
    }

    @Override // defpackage.w5x
    public Object getValue() {
        return Integer.valueOf(g());
    }

    public final void h(int i) {
        wpw wpwVarH;
        gqw gqwVar = (gqw) cqw.f(this.c);
        if (gqwVar.c != i) {
            gqw gqwVar2 = this.c;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                ((gqw) cqw.n(gqwVar2, this, wpwVarH, gqwVar)).c = i;
                Unit unit = Unit.a;
            }
            cqw.l(wpwVarH, this);
        }
    }

    @Override // defpackage.k6x
    public final void k(n6x n6xVar) {
        this.c = (gqw) n6xVar;
    }

    @Override // defpackage.k6x
    public final n6x l() {
        return this.c;
    }

    @Override // defpackage.k6x
    public final n6x n(n6x n6xVar, n6x n6xVar2, n6x n6xVar3) {
        if (((gqw) n6xVar2).c == ((gqw) n6xVar3).c) {
            return n6xVar2;
        }
        return null;
    }

    @Override // defpackage.uhl
    public void setValue(Object obj) {
        h(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((gqw) cqw.f(this.c)).c + ")@" + hashCode();
    }
}
