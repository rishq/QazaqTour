package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class rp40 {
    public static int a(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public static void b(lpi lpiVar, String str) {
        t860 t860Var = new t860(str, (byte) 2);
        lpiVar.k(new d660(lpiVar, t860Var, (byte) 0), qp40.g);
    }

    public static huv c(Set set, t160 t160Var) {
        oz50.e(set, "set1");
        oz50.e(t160Var, "set2");
        return new huv(set, t160Var, (byte) 1);
    }

    public static void d(int i, int i2) {
        String strA;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strA = ox40.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    k530.l(rr4.q(new StringBuilder(String.valueOf(i2).length() + 15), "negative size: ", i2));
                    return;
                }
                strA = ox40.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static p260 e(Set set, pz50 pz50Var) {
        if (set instanceof SortedSet) {
            Collection collection = (SortedSet) set;
            if (!(collection instanceof p260)) {
                return new q260(collection, pz50Var);
            }
            p260 p260Var = (p260) collection;
            return new q260((SortedSet) p260Var.b, new qz50(Arrays.asList(p260Var.c, pz50Var)));
        }
        if (set instanceof p260) {
            p260 p260Var2 = (p260) set;
            return new p260((Set) p260Var2.b, new qz50(Arrays.asList(p260Var2.c, pz50Var)));
        }
        set.getClass();
        return new p260(set, pz50Var);
    }

    public static void f(int i, int i2, int i3) {
        String strH;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strH = h(i, i3, "start index");
            } else {
                strH = (i2 < 0 || i2 > i3) ? h(i2, i3, "end index") : ox40.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strH);
        }
    }

    public static boolean g(Object obj, Set set) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static String h(int i, int i2, String str) {
        if (i < 0) {
            return ox40.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return ox40.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        k530.l(rr4.q(new StringBuilder(String.valueOf(i2).length() + 15), "negative size: ", i2));
        return null;
    }

    public static boolean i(kuv kuvVar, Collection collection) {
        collection.getClass();
        if (collection instanceof d260) {
            collection = ((d260) collection).b();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= kuvVar.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= kuvVar.remove(it.next());
            }
            return zRemove;
        }
        Iterator<E> it2 = kuvVar.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }
}
