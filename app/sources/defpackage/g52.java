package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g52 implements Collection {
    public final /* synthetic */ j52 b;

    public g52(j52 j52Var) {
        this.b = j52Var;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.b.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new h52(this.b);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        j52 j52Var = this.b;
        int iA = j52Var.a(obj);
        if (iA < 0) {
            return false;
        }
        j52Var.j(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        j52 j52Var = this.b;
        int i = j52Var.d;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(j52Var.l(i2))) {
                j52Var.j(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        j52 j52Var = this.b;
        int i = j52Var.d;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(j52Var.l(i2))) {
                j52Var.j(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.b.d;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        j52 j52Var = this.b;
        int i = j52Var.d;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = j52Var.l(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        j52 j52Var = this.b;
        int i = j52Var.d;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = j52Var.l(i2);
        }
        return objArr;
    }
}
