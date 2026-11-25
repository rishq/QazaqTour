package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class acw extends i2 implements ur5, ia6, Serializable {
    public final List c;
    public final boolean d;

    public acw(ns5 ns5Var, List list, s9t s9tVar) {
        super(ns5Var);
        this.c = list;
        this.d = s9tVar == s9t.RESOLVED;
        if (s9tVar == s9t.b(list)) {
            return;
        }
        gww.k(this, "SimpleConfigList created with wrong resolve status: ");
        throw null;
    }

    public static UnsupportedOperationException R(String str) {
        return new UnsupportedOperationException(d6e.B("ConfigList is immutable, you can't call List.'", str, "'"));
    }

    private Object writeReplace() throws ObjectStreamException {
        return new wmv(this);
    }

    @Override // defpackage.i2
    public final i2 D(ecw ecwVar) {
        return new acw(ecwVar, this.c);
    }

    @Override // defpackage.i2
    public final i2 E(nqp nqpVar) {
        try {
            return Q(new xbw(nqpVar, (byte) 0), s9t.a(this.d));
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e2) {
            yll.n("unexpected checked exception", e2);
            return null;
        }
    }

    @Override // defpackage.i2
    public final void F(StringBuilder sb, int i, boolean z, us5 us5Var) {
        List list = this.c;
        if (list.isEmpty()) {
            sb.append("[]");
            return;
        }
        sb.append("[");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((i2) it.next()).F(sb, i + 1, z, us5Var);
            sb.append(",");
        }
        sb.setLength(sb.length() - 1);
        sb.append("]");
    }

    @Override // defpackage.i2
    public final s9t J() {
        return s9t.a(this.d);
    }

    @Override // defpackage.i2
    public final l9t K(o8t o8tVar, r9t r9tVar) throws h2 {
        if (this.d) {
            return new l9t(o8tVar, this);
        }
        if (o8tVar.c != null) {
            return new l9t(o8tVar, this);
        }
        try {
            dgn dgnVar = new dgn((Object) o8tVar, (Object) r9tVar.d(this), (byte) 16);
            o8tVar.b.getClass();
            return new l9t((o8t) dgnVar.c, Q(dgnVar, s9t.RESOLVED));
        } catch (h2 e) {
            throw e;
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception e3) {
            yll.n("unexpected checked exception", e3);
            return null;
        }
    }

    @Override // defpackage.i2
    public final i2 P(ecw ecwVar) {
        return (acw) super.P(ecwVar);
    }

    public final acw Q(f2 f2Var, s9t s9tVar) {
        List<i2> list = this.c;
        ArrayList arrayList = null;
        int i = 0;
        for (i2 i2Var : list) {
            i2 i2VarC = f2Var.c(i2Var, null);
            if (arrayList == null && i2VarC != i2Var) {
                arrayList = new ArrayList();
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(list.get(i2));
                }
            }
            if (arrayList != null && i2VarC != null) {
                arrayList.add(i2VarC);
            }
            i++;
        }
        if (arrayList == null) {
            return this;
        }
        ecw ecwVar = this.b;
        return s9tVar != null ? new acw(ecwVar, arrayList, s9tVar) : new acw(ecwVar, arrayList, s9t.b(arrayList));
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw R("add");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw R("addAll");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw R("clear");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.c.containsAll(collection);
    }

    @Override // defpackage.gt5
    public final Object d() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(((i2) it.next()).d());
        }
        return arrayList;
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (!(obj instanceof acw)) {
            return false;
        }
        Object obj2 = ((acw) obj).c;
        List list = this.c;
        return list == obj2 || list.equals(obj2);
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (i2) this.c.get(i);
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ybw(this.c.iterator());
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        return ht5.LIST;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return this.c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new zbw(this.c.listIterator());
    }

    @Override // defpackage.ia6
    public final boolean n(i2 i2Var) {
        return i2.v(this.c, i2Var);
    }

    @Override // defpackage.ia6
    public final i2 p(i2 i2Var, i2 i2Var2) {
        ArrayList arrayListH = i2.H(this.c, i2Var, i2Var2);
        if (arrayListH == null) {
            return null;
        }
        return new acw(this.b, arrayListH, s9t.b(arrayListH));
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw R("remove");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw R("removeAll");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw R("retainAll");
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw R("set");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.c.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.c.subList(i, i2).iterator();
        while (it.hasNext()) {
            arrayList.add((i2) it.next());
        }
        return arrayList;
    }

    @Override // defpackage.i2
    public final boolean t(gt5 gt5Var) {
        return gt5Var instanceof acw;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return this.c.toArray();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw R("addAll");
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw R("remove");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.c.toArray(objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        throw R("add");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new zbw(this.c.listIterator(i));
    }

    public acw(ns5 ns5Var, List list) {
        this(ns5Var, list, s9t.b(list));
    }
}
