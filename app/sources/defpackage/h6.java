package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h6 implements y210 {
    public int b;
    public final xbj c;

    public h6(fcj fcjVar) {
        fcjVar.getClass();
        this.c = new xbj(fcjVar, new e6(this, (byte) 0), new c1(this, (byte) 3));
    }

    public abstract Collection a();

    public vmh b() {
        return oua.c(mua.CYCLIC_UPPER_BOUNDS, new String[0]);
    }

    public hct e() {
        return hct.r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y210) && obj.hashCode() == hashCode()) {
            y210 y210Var = (y210) obj;
            if (y210Var.getParameters().size() == getParameters().size()) {
                do4 do4VarC = C();
                do4 do4VarC2 = y210Var.C();
                if (do4VarC2 == null || oua.f(do4VarC) || w69.n(do4VarC) || oua.f(do4VarC2) || w69.n(do4VarC2)) {
                    return false;
                }
                return g(do4VarC2);
            }
        }
        return false;
    }

    @Override // defpackage.y210
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final List c() {
        return ((g6) this.c.invoke()).a();
    }

    public abstract boolean g(do4 do4Var);

    public List h(List list) {
        list.getClass();
        return list;
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        do4 do4VarC = C();
        int iIdentityHashCode = (oua.f(do4VarC) || w69.n(do4VarC)) ? System.identityHashCode(this) : w69.f(do4VarC).a.hashCode();
        this.b = iIdentityHashCode;
        return iIdentityHashCode;
    }
}
