package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jqw extends l6x implements kqw, w5x, uhl {
    public iqw c;

    public jqw(long j) {
        wpw wpwVarH = cqw.h();
        iqw iqwVar = new iqw(wpwVarH.g(), j);
        if (!(wpwVarH instanceof a1f)) {
            iqwVar.b = new iqw(1L, j);
        }
        this.c = iqwVar;
    }

    @Override // defpackage.kqw
    public final oqw b() {
        return vlf.t;
    }

    @Override // defpackage.uhl
    public final Object component1() {
        return Long.valueOf(g());
    }

    @Override // defpackage.uhl
    public final Function1 component2() {
        return new kiu(this, (byte) 29);
    }

    public final long g() {
        return ((iqw) cqw.s(this.c, this)).c;
    }

    @Override // defpackage.w5x
    public final Object getValue() {
        return Long.valueOf(g());
    }

    public final void h(long j) {
        wpw wpwVarH;
        iqw iqwVar = (iqw) cqw.f(this.c);
        if (iqwVar.c != j) {
            iqw iqwVar2 = this.c;
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                ((iqw) cqw.n(iqwVar2, this, wpwVarH, iqwVar)).c = j;
                Unit unit = Unit.a;
            }
            cqw.l(wpwVarH, this);
        }
    }

    @Override // defpackage.k6x
    public final void k(n6x n6xVar) {
        this.c = (iqw) n6xVar;
    }

    @Override // defpackage.k6x
    public final n6x l() {
        return this.c;
    }

    @Override // defpackage.k6x
    public final n6x n(n6x n6xVar, n6x n6xVar2, n6x n6xVar3) {
        if (((iqw) n6xVar2).c == ((iqw) n6xVar3).c) {
            return n6xVar2;
        }
        return null;
    }

    @Override // defpackage.uhl
    public final void setValue(Object obj) {
        h(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((iqw) cqw.f(this.c)).c + ")@" + hashCode();
    }
}
