package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class nqw extends l6x implements kqw {
    public final oqw c;
    public mqw d;

    public nqw(Object obj, oqw oqwVar) {
        this.c = oqwVar;
        wpw wpwVarH = cqw.h();
        mqw mqwVar = new mqw(wpwVarH.g(), obj);
        if (!(wpwVarH instanceof a1f)) {
            mqwVar.b = new mqw(1L, obj);
        }
        this.d = mqwVar;
    }

    @Override // defpackage.kqw
    public final oqw b() {
        return this.c;
    }

    @Override // defpackage.uhl
    public final Object component1() {
        return getValue();
    }

    @Override // defpackage.uhl
    public final Function1 component2() {
        return new lqw((Object) this, (byte) 0);
    }

    @Override // defpackage.w5x
    public final Object getValue() {
        return ((mqw) cqw.s(this.d, this)).c;
    }

    @Override // defpackage.k6x
    public final void k(n6x n6xVar) {
        this.d = (mqw) n6xVar;
    }

    @Override // defpackage.k6x
    public final n6x l() {
        return this.d;
    }

    @Override // defpackage.k6x
    public final n6x n(n6x n6xVar, n6x n6xVar2, n6x n6xVar3) {
        if (this.c.p(((mqw) n6xVar2).c, ((mqw) n6xVar3).c)) {
            return n6xVar2;
        }
        return null;
    }

    @Override // defpackage.uhl
    public final void setValue(Object obj) {
        wpw wpwVarH;
        mqw mqwVar = (mqw) cqw.f(this.d);
        if (this.c.p(mqwVar.c, obj)) {
            return;
        }
        mqw mqwVar2 = this.d;
        synchronized (cqw.c) {
            wpwVarH = cqw.h();
            ((mqw) cqw.n(mqwVar2, this, wpwVarH, mqwVar)).c = obj;
            Unit unit = Unit.a;
        }
        cqw.l(wpwVarH, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((mqw) cqw.f(this.d)).c + ")@" + hashCode();
    }
}
