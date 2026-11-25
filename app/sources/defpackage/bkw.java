package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bkw implements yl5, Iterable, efh {
    public int c;
    public int e;
    public int f;
    public boolean h;
    public int i;
    public HashMap k;
    public jgl l;
    public int[] b = new int[0];
    public Object[] d = new Object[0];
    public final Object g = new Object();
    public ArrayList j = new ArrayList();

    public static final void r(ekw ekwVar, int i) {
        while (ekwVar.v >= 0 && ekwVar.u <= i) {
            ekwVar.T();
            ekwVar.i();
        }
    }

    public final Object A(int i) {
        int iD = dkw.d(i, this.b);
        int i2 = i + 1;
        return (i2 < this.c ? this.b[(i2 * 5) + 4] : this.d.length) - iD > 0 ? this.d[iD] : qk5.a;
    }

    public final yce B(int i) {
        int i2;
        ArrayList arrayList;
        int iC;
        HashMap map = this.k;
        if (map != null) {
            if (this.h) {
                wk5.a("use active SlotWriter to crate an anchor for location instead");
            }
            rce rceVar = (i < 0 || i >= (i2 = this.c) || (iC = dkw.c((arrayList = this.j), i, i2)) < 0) ? null : (rce) arrayList.get(iC);
            if (rceVar != null) {
                return (yce) map.get(rceVar);
            }
        }
        return null;
    }

    public final int d(rce rceVar) {
        if (this.h) {
            wk5.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!rceVar.a()) {
            fyq.a("Anchor refers to a group that was removed");
        }
        return rceVar.a;
    }

    public final void f(i60 i60Var) {
        ekw ekwVarX = x();
        try {
            ekwVarX.m(ekwVarX.q(), new r0(i60Var, (byte) 23));
            ekwVarX.O();
            Unit unit = Unit.a;
            boolean z = true;
        } finally {
            ekwVarX.e(false);
        }
    }

    public final boolean isEmpty() {
        return this.c == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a8f(this, 0, this.c);
    }

    public final void k() {
        this.l = new jgl();
    }

    public final void l() {
        this.k = new HashMap();
    }

    public final void n(i60 i60Var) {
        ekw ekwVarX = x();
        try {
            ekwVarX.m(ekwVarX.t, new ydc((Object) i60Var, (Object) ekwVarX, (byte) 10));
            Unit unit = Unit.a;
            boolean z = true;
        } finally {
            ekwVarX.e(false);
        }
    }

    public final void p(i60 i60Var) {
        ekw ekwVarX = x();
        try {
            ekwVarX.m(ekwVarX.q(), new r0(i60Var, (byte) 23));
            ekwVarX.O();
            Unit unit = Unit.a;
            boolean z = true;
        } finally {
            ekwVarX.e(false);
        }
    }

    public final nhl q(dr1 dr1Var, ygl yglVar) {
        int i;
        Object[] objArr = yglVar.a;
        int i2 = yglVar.b;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        for (int i7 = 0; i7 < i2; i7++) {
            if (!y(nat.A(((ecl) objArr[i7]).e))) {
                ygl yglVar2 = new ygl();
                Object[] objArr2 = yglVar.a;
                int i8 = yglVar.b;
                for (int i9 = i3; i9 < i8; i9++) {
                    Object obj = objArr2[i9];
                    if (y(nat.A(((ecl) obj).e))) {
                        yglVar2.a(obj);
                    }
                }
                yglVar = yglVar2;
                break;
            }
        }
        kiu kiuVar = new kiu(this, (byte) 27);
        int i10 = 1;
        int i11 = 1;
        boolean z2 = true;
        if (yglVar.b > 1) {
            Comparable comparable = (Comparable) kiuVar.invoke(yglVar.g(i5));
            int i12 = yglVar.b;
            int i13 = i11;
            while (i13 < i12) {
                Comparable comparable2 = (Comparable) kiuVar.invoke(yglVar.g(i13));
                if (comparable.compareTo(comparable2) > 0) {
                    ygl yglVar3 = new ygl(yglVar.b);
                    Object[] objArr3 = yglVar.a;
                    int i14 = yglVar.b;
                    for (int i15 = i4; i15 < i14; i15++) {
                        yglVar3.a(objArr3[i15]);
                    }
                    wgl wglVar = yglVar3.c;
                    if (wglVar == null) {
                        wglVar = new wgl(yglVar3);
                        yglVar3.c = wglVar;
                    }
                    if (wglVar.b.b > i10) {
                        nz4.u(new ne6((Object) kiuVar, (byte) 2), wglVar);
                    }
                    yglVar = yglVar3;
                    break;
                }
                i13++;
                comparable = comparable2;
            }
        }
        if (yglVar.j()) {
            nhl nhlVar = juu.b;
            nhlVar.getClass();
            return nhlVar;
        }
        long[] jArr = juu.a;
        nhl nhlVar2 = new nhl();
        ekw ekwVarX = x();
        try {
            Object[] objArr4 = yglVar.a;
            int i16 = yglVar.b;
            for (int i17 = i6; i17 < i16; i17++) {
                ecl eclVar = (ecl) objArr4[i17];
                int iC = ekwVarX.c(nat.A(eclVar.e));
                int iL = ekwVarX.L(iC, ekwVarX.b);
                r(ekwVarX, iL);
                r(ekwVarX, iL);
                while (true) {
                    i = ekwVarX.t;
                    if (i == iL || i == ekwVarX.u) {
                        break;
                        break;
                    }
                    if (iL < ekwVarX.x(i) + i) {
                        ekwVarX.X();
                    } else {
                        ekwVarX.S();
                    }
                }
                if (i != iL) {
                    wk5.a("Unexpected slot table structure");
                }
                ekwVarX.X();
                ekwVarX.a(iC - ekwVarX.t);
                nhlVar2.l(eclVar, wk5.c(eclVar.c, eclVar, ekwVarX, dr1Var));
            }
            r(ekwVarX, Integer.MAX_VALUE);
            Unit unit = Unit.a;
            return nhlVar2;
        } finally {
            ekwVarX.e(z);
        }
    }

    public final boolean t(int i, s01 s01Var) {
        if (this.h) {
            wk5.a("Writer is active");
        }
        if (i < 0 || i >= this.c) {
            wk5.a("Invalid group index");
        }
        rce rceVarA = nat.A(s01Var);
        if (!y(rceVarA)) {
            return false;
        }
        int i2 = this.b[(i * 5) + 3] + i;
        int i3 = rceVarA.a;
        return i <= i3 && i3 < i2;
    }

    public final void u() {
        g6s g6sVar;
        for (Object obj : this.d) {
            f6s f6sVar = obj instanceof f6s ? (f6s) obj : null;
            if (f6sVar != null && (g6sVar = f6sVar.a) != null) {
                g6sVar.b(f6sVar, null);
            }
        }
    }

    public final zjw v() {
        if (this.h) {
            k530.f("Cannot read while a writer is pending");
            return null;
        }
        this.f++;
        return new zjw(this);
    }

    public final ekw x() {
        if (this.h) {
            wk5.a("Cannot start a writer when another writer is pending");
        }
        if (this.f > 0) {
            wk5.a("Cannot start a writer when a reader is pending");
        }
        this.h = true;
        this.i++;
        return new ekw(this);
    }

    public final boolean y(rce rceVar) {
        int iC;
        return rceVar.a() && (iC = dkw.c(this.j, rceVar.a, this.c)) >= 0 && Intrinsics.f(this.j.get(iC), rceVar);
    }

    public final boolean z(f6s f6sVar) {
        rce rceVar = f6sVar.c;
        return rceVar != null && y(nat.A(rceVar));
    }
}
