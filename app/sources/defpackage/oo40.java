package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class oo40 extends zj40 implements Set {
    public transient tl40 c;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // defpackage.zj40
    public tl40 l() {
        tl40 tl40Var = this.c;
        if (tl40Var != null) {
            return tl40Var;
        }
        tl40 tl40VarQ = q();
        this.c = tl40VarQ;
        return tl40VarQ;
    }

    public tl40 q() {
        Object[] array = toArray(zj40.b);
        ok40 ok40Var = tl40.c;
        return tl40.r(array.length, array);
    }
}
