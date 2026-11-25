package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y1 implements egh {
    public Object a(int i) {
        return i == -1 ? new HashSet() : new HashSet((int) Math.ceil(i / 0.75f));
    }

    public int b(Object obj) {
        HashSet hashSet = (HashSet) obj;
        hashSet.getClass();
        return hashSet.size();
    }

    public Iterator c(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    public int d(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    @Override // defpackage.egh
    public Object deserialize(xh8 xh8Var) {
        xh8Var.getClass();
        return e(xh8Var);
    }

    public final Object e(xh8 xh8Var) {
        xh8Var.getClass();
        zk5 zk5VarB = xh8Var.b(getDescriptor());
        int iU = zk5VarB.u(getDescriptor());
        if (iU < -1) {
            wg3.l(fbu.f(iU, "Decoded collection size should be either non-negative, or -1 (meaning, unknown). Was: "));
            return null;
        }
        Object objA = a(iU);
        int iB = b(objA);
        if (!(zk5VarB instanceof q78)) {
            while (true) {
                int iY = zk5VarB.y(getDescriptor());
                if (iY == -1) {
                    break;
                }
                g(zk5VarB, iY + iB, objA);
            }
        } else {
            f(zk5VarB, objA, iB, iU);
        }
        zk5VarB.a(getDescriptor());
        return h(objA);
    }

    public abstract void f(zk5 zk5Var, Object obj, int i, int i2);

    public abstract void g(zk5 zk5Var, int i, Object obj);

    public Object h(Object obj) {
        HashSet hashSet = (HashSet) obj;
        hashSet.getClass();
        return hashSet;
    }
}
