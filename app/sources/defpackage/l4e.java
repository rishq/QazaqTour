package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class l4e extends l1 {
    public static final jn4 m = new jn4(k2x.k, ckl.e("Function"));
    public static final jn4 n = new jn4(k2x.i, ckl.e("KFunction"));
    public final fcj f;
    public final nro g;
    public final a5e h;
    public final int i;
    public final k4e j;
    public final o4e k;
    public final List l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4e(fcj fcjVar, yo3 yo3Var, a5e a5eVar, int i) {
        super(fcjVar, a5eVar.a(i));
        yo3Var.getClass();
        a5eVar.getClass();
        this.f = fcjVar;
        this.g = yo3Var;
        this.h = a5eVar;
        this.i = i;
        this.j = new k4e(this);
        this.k = new o4e(fcjVar, this);
        ArrayList arrayList = new ArrayList();
        IntRange intRange = new IntRange(1, i, 1);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, intRange));
        Iterator it = intRange.iterator();
        while (((oug) it).d) {
            int iNextInt = ((hug) it).nextInt();
            arrayList.add(u310.u0(this, sc20.IN_VARIANCE, ckl.e("P" + iNextInt), arrayList.size(), this.f));
            arrayList2.add(Unit.a);
        }
        arrayList.add(u310.u0(this, sc20.OUT_VARIANCE, ckl.e("R"), arrayList.size(), this.f));
        this.l = CollectionsKt.M0(arrayList);
        m4e m4eVar = n4e.Companion;
        a5e a5eVar2 = this.h;
        m4eVar.getClass();
        a5eVar2.getClass();
        if (a5eVar2.equals(w4e.d) || a5eVar2.equals(z4e.d) || a5eVar2.equals(x4e.d)) {
            return;
        }
        a5eVar2.equals(y4e.d);
    }

    @Override // defpackage.xtk
    public final boolean J() {
        return false;
    }

    @Override // defpackage.x9l, defpackage.eo4
    public final List K() {
        return this.l;
    }

    @Override // defpackage.x9l
    public final ln4 L() {
        return ln4.INTERFACE;
    }

    @Override // defpackage.xtk
    public final boolean O() {
        return false;
    }

    @Override // defpackage.gh8
    public final ysw c() {
        return ysw.P0;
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
        return false;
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

    @Override // defpackage.eh8
    public final eh8 h() {
        return this.g;
    }

    @Override // defpackage.x9l
    public final kuk i0(bnh bnhVar) {
        return this.k;
    }

    @Override // defpackage.xtk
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
        return i6l.ABSTRACT;
    }

    @Override // defpackage.x9l
    public final zb20 k0() {
        return null;
    }

    @Override // defpackage.x9l
    public final Collection l() {
        return y9a.b;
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
        String strB = getName().b();
        strB.getClass();
        return strB;
    }
}
