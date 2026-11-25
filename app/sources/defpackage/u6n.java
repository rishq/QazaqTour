package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class u6n extends dn4 {
    public final boolean h;
    public final ArrayList i;
    public final sn4 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6n(fcj fcjVar, on4 on4Var, ckl cklVar, boolean z, int i) {
        super(fcjVar, on4Var, cklVar, ysw.P0);
        on4Var.getClass();
        this.h = z;
        IntRange intRangeL = ixr.l(0, i);
        ArrayList arrayList = new ArrayList(jz4.q(10, intRangeL));
        Iterator it = intRangeL.iterator();
        while (((oug) it).d) {
            int iNextInt = ((hug) it).nextInt();
            arrayList.add(u310.u0(this, sc20.INVARIANT, ckl.e("T" + iNextInt), iNextInt, fcjVar));
        }
        this.i = arrayList;
        List listB = pny.b(this);
        int i2 = y69.a;
        z9l z9lVarC = w69.c(this);
        z9lVarC.getClass();
        this.j = new sn4(this, listB, luv.b(z9lVarC.d().e()), fcjVar);
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.x9l, defpackage.eo4
    public final List K() {
        return this.i;
    }

    @Override // defpackage.x9l
    public final ln4 L() {
        return ln4.CLASS;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return false;
    }

    @Override // defpackage.x9l
    public final kuk d0() {
        return juk.b;
    }

    @Override // defpackage.do4
    public final y210 f() {
        return this.j;
    }

    @Override // defpackage.eo4
    public final boolean g() {
        return this.h;
    }

    @Override // defpackage.bf1
    public final zg1 getAnnotations() {
        return ofj.d;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final zt8 getVisibility() {
        z69 z69Var = a79.e;
        z69Var.getClass();
        return z69Var;
    }

    @Override // defpackage.x9l
    public final kuk i0(bnh bnhVar) {
        return juk.b;
    }

    @Override // defpackage.dn4, defpackage.xtk
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.x9l
    public final zm4 j0() {
        return null;
    }

    @Override // defpackage.x9l, defpackage.xtk
    public final i6l k() {
        return i6l.FINAL;
    }

    @Override // defpackage.x9l
    public final zb20 k0() {
        return null;
    }

    @Override // defpackage.x9l
    public final Collection l() {
        return jaa.b;
    }

    @Override // defpackage.x9l
    public final boolean l0() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean m0() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean n0() {
        return false;
    }

    @Override // defpackage.x9l
    public final boolean o0() {
        return false;
    }

    public final String toString() {
        return "class " + getName() + " (not found)";
    }
}
