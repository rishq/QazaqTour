package defpackage;

import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oqp implements Comparable {
    public static final String c;
    public final cs3 b;

    static {
        String str = File.separator;
        str.getClass();
        c = str;
    }

    public oqp(cs3 cs3Var) {
        cs3Var.getClass();
        this.b = cs3Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iC = e.c(this);
        cs3 cs3Var = this.b;
        if (iC == -1) {
            iC = 0;
        } else if (iC < cs3Var.d() && cs3Var.i(iC) == 92) {
            iC++;
        }
        int iD = cs3Var.d();
        int i = iC;
        while (iC < iD) {
            if (cs3Var.i(iC) == 47 || cs3Var.i(iC) == 92) {
                arrayList.add(cs3Var.n(i, iC));
                i = iC + 1;
            }
            iC++;
        }
        if (i < cs3Var.d()) {
            arrayList.add(cs3Var.n(i, cs3Var.d()));
        }
        return arrayList;
    }

    public final oqp b() {
        cs3 cs3Var = e.d;
        cs3 cs3Var2 = this.b;
        if (Intrinsics.f(cs3Var2, cs3Var)) {
            return null;
        }
        cs3 cs3Var3 = e.a;
        if (Intrinsics.f(cs3Var2, cs3Var3)) {
            return null;
        }
        cs3 cs3Var4 = e.b;
        if (Intrinsics.f(cs3Var2, cs3Var4)) {
            return null;
        }
        cs3 cs3Var5 = e.e;
        cs3Var2.getClass();
        cs3Var5.getClass();
        int iD = cs3Var2.d();
        byte[] bArr = cs3Var5.b;
        if (cs3Var2.m(iD - bArr.length, cs3Var5, bArr.length) && (cs3Var2.d() == 2 || cs3Var2.m(cs3Var2.d() - 3, cs3Var3, 1) || cs3Var2.m(cs3Var2.d() - 3, cs3Var4, 1))) {
            return null;
        }
        int iK = cs3.k(cs3Var2, cs3Var3);
        if (iK == -1) {
            iK = cs3.k(cs3Var2, cs3Var4);
        }
        if (iK == 2 && e() != null) {
            if (cs3Var2.d() == 3) {
                return null;
            }
            return new oqp(cs3.o(cs3Var2, 0, 3, 1));
        }
        if (iK == 1) {
            cs3Var4.getClass();
            if (cs3Var2.m(0, cs3Var4, cs3Var4.d())) {
                return null;
            }
        }
        if (iK != -1 || e() == null) {
            if (iK == -1) {
                return new oqp(cs3Var);
            }
            return iK == 0 ? new oqp(cs3.o(cs3Var2, 0, 1, 1)) : new oqp(cs3.o(cs3Var2, 0, iK, 1));
        }
        if (cs3Var2.d() == 2) {
            return null;
        }
        return new oqp(cs3.o(cs3Var2, 0, 2, 1));
    }

    public final oqp c(oqp oqpVar) {
        oqpVar.getClass();
        cs3 cs3Var = oqpVar.b;
        int iC = e.c(this);
        cs3 cs3Var2 = this.b;
        oqp oqpVar2 = iC == -1 ? null : new oqp(cs3Var2.n(0, iC));
        int iC2 = e.c(oqpVar);
        if (!Intrinsics.f(oqpVar2, iC2 == -1 ? null : new oqp(cs3Var.n(0, iC2)))) {
            bwm.p("Paths of different roots cannot be relative to each other: ", this, " and ", oqpVar);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = oqpVar.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && Intrinsics.f(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && cs3Var2.d() == cs3Var.d()) {
            return pk5.E(".", false);
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(e.e) != -1) {
            bwm.p("Impossible relative path to resolve: ", this, " and ", oqpVar);
            return null;
        }
        if (Intrinsics.f(cs3Var, e.d)) {
            return this;
        }
        fm3 fm3Var = new fm3();
        cs3 cs3VarB = e.b(oqpVar);
        if (cs3VarB == null && (cs3VarB = e.b(this)) == null) {
            cs3VarB = e.f(c);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            fm3Var.G(e.e);
            fm3Var.G(cs3VarB);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            fm3Var.G((cs3) arrayListA.get(i));
            fm3Var.G(cs3VarB);
            i++;
        }
        return e.d(fm3Var, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        oqp oqpVar = (oqp) obj;
        oqpVar.getClass();
        return this.b.compareTo(oqpVar.b);
    }

    public final oqp d(String str) {
        str.getClass();
        fm3 fm3Var = new fm3();
        fm3Var.Y(str);
        return e.a(this, e.d(fm3Var, false), false);
    }

    public final Character e() {
        cs3 cs3Var = e.a;
        cs3 cs3Var2 = this.b;
        if (cs3.g(cs3Var2, cs3Var) != -1 || cs3Var2.d() < 2 || cs3Var2.i(1) != 58) {
            return null;
        }
        char cI = (char) cs3Var2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof oqp) && Intrinsics.f(((oqp) obj).b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String name() {
        cs3 cs3Var = e.a;
        cs3 cs3VarO = this.b;
        int iK = cs3.k(cs3VarO, cs3Var);
        if (iK == -1) {
            iK = cs3.k(cs3VarO, e.b);
        }
        if (iK != -1) {
            cs3VarO = cs3.o(cs3VarO, iK + 1, 0, 2);
        } else if (e() != null && cs3VarO.d() == 2) {
            cs3VarO = cs3.e;
        }
        return cs3VarO.r();
    }

    public final File toFile() {
        return new File(this.b.r());
    }

    public final String toString() {
        return this.b.r();
    }
}
