package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uob implements Set, efh {
    public final Set b;
    public final LinkedHashMap c;

    public uob(Set set) {
        set.getClass();
        this.b = set;
        Set set2 = set;
        int iA = rjk.a(jz4.q(10, set2));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : set2) {
            linkedHashMap.put(((tob) obj).getClass(), obj);
        }
        this.c = linkedHashMap;
    }

    public final lob A() {
        Object obj = this.c.get(lob.class);
        if (!(obj instanceof lob)) {
            obj = null;
        }
        return (lob) obj;
    }

    public final nob B() {
        Object obj = this.c.get(nob.class);
        if (!(obj instanceof nob)) {
            obj = null;
        }
        return (nob) obj;
    }

    public final pob C() {
        Object obj = this.c.get(pob.class);
        if (!(obj instanceof pob)) {
            obj = null;
        }
        return (pob) obj;
    }

    public final sob D() {
        Object next;
        Iterator it = this.b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((tob) next) instanceof sob));
        sob sobVar = (sob) (next instanceof sob ? next : null);
        return sobVar == null ? rob.b : sobVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof tob)) {
            return false;
        }
        return this.b.contains((tob) obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        return this.b.containsAll(collection);
    }

    public final onb d() {
        Object obj = this.c.get(onb.class);
        if (!(obj instanceof onb)) {
            obj = null;
        }
        return (onb) obj;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uob) && Intrinsics.f(this.b, ((uob) obj).b);
    }

    public final qnb f() {
        Object obj = this.c.get(qnb.class);
        if (!(obj instanceof qnb)) {
            obj = null;
        }
        return (qnb) obj;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final tnb k() {
        Object obj = this.c.get(tnb.class);
        if (!(obj instanceof tnb)) {
            obj = null;
        }
        return (tnb) obj;
    }

    public final eob l() {
        Object obj = this.c.get(unb.class);
        if (!(obj instanceof unb)) {
            obj = null;
        }
        unb unbVar = (unb) obj;
        if (unbVar != null) {
            return unbVar.b;
        }
        return null;
    }

    public final xnb n() {
        Object obj = this.c.get(xnb.class);
        if (!(obj instanceof xnb)) {
            obj = null;
        }
        return (xnb) obj;
    }

    public final znb p() {
        Object obj = this.c.get(znb.class);
        if (!(obj instanceof znb)) {
            obj = null;
        }
        return (znb) obj;
    }

    public final aob q() {
        Object obj = this.c.get(aob.class);
        if (!(obj instanceof aob)) {
            obj = null;
        }
        return (aob) obj;
    }

    public final eob r() {
        Object obj = this.c.get(bob.class);
        if (!(obj instanceof bob)) {
            obj = null;
        }
        bob bobVar = (bob) obj;
        if (bobVar != null) {
            return bobVar.b;
        }
        return null;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.b.size();
    }

    public final eob t() {
        Object obj = this.c.get(cob.class);
        if (!(obj instanceof cob)) {
            obj = null;
        }
        cob cobVar = (cob) obj;
        if (cobVar != null) {
            return cobVar.b;
        }
        return null;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return vbh.g0(this, objArr);
    }

    public final String toString() {
        return "ExploreSearchFilterSet(filters=" + this.b + ")";
    }

    public final dob u() {
        Object obj = this.c.get(dob.class);
        if (!(obj instanceof dob)) {
            obj = null;
        }
        return (dob) obj;
    }

    public final gob v() {
        Object obj = this.c.get(gob.class);
        if (!(obj instanceof gob)) {
            obj = null;
        }
        return (gob) obj;
    }

    public final void x() {
        this.c.get(fob.class);
    }

    public final int y() {
        Object obj = this.c.get(hob.class);
        if (!(obj instanceof hob)) {
            obj = null;
        }
        hob hobVar = (hob) obj;
        if (hobVar != null) {
            return hobVar.b;
        }
        return 500;
    }

    public final iob z() {
        Object obj = this.c.get(iob.class);
        if (!(obj instanceof iob)) {
            obj = null;
        }
        return (iob) obj;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return vbh.f0(this);
    }
}
