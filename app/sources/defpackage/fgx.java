package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fgx implements List, gfh {
    public final SnapshotStateList b;
    public final int c;
    public int d;
    public int e;

    public fgx(SnapshotStateList snapshotStateList, int i, int i2) {
        this.b = snapshotStateList;
        this.c = i;
        this.d = cn3.X(snapshotStateList);
        this.e = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        d();
        int i = this.c + this.e;
        SnapshotStateList snapshotStateList = this.b;
        snapshotStateList.add(i, obj);
        this.e++;
        this.d = cn3.X(snapshotStateList);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        int i2 = i + this.c;
        SnapshotStateList snapshotStateList = this.b;
        boolean zAddAll = snapshotStateList.addAll(i2, collection);
        if (zAddAll) {
            this.e = collection.size() + this.e;
            this.d = cn3.X(snapshotStateList);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.e > 0) {
            d();
            int i = this.e;
            int i2 = this.c;
            SnapshotStateList snapshotStateList = this.b;
            snapshotStateList.p(i2, i + i2);
            this.e = 0;
            this.d = cn3.X(snapshotStateList);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d() {
        if (cn3.X(this.b) == this.d) {
            return;
        }
        b31.c();
    }

    @Override // java.util.List
    public final Object get(int i) {
        d();
        cn3.x0(i, this.e);
        return this.b.get(this.c + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        d();
        int i = this.e;
        int i2 = this.c;
        Iterator it = ixr.l(i2, i + i2).iterator();
        while (((oug) it).d) {
            int iNextInt = ((hug) it).nextInt();
            if (Intrinsics.f(obj, this.b.get(iNextInt))) {
                return iNextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.e == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d();
        int i = this.e;
        int i2 = this.c;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (Intrinsics.f(obj, this.b.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        d();
        cls clsVar = new cls();
        clsVar.b = i - 1;
        return new cet(clsVar, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        d();
        int i2 = this.c + i;
        SnapshotStateList snapshotStateList = this.b;
        Object objRemove = snapshotStateList.remove(i2);
        this.e--;
        this.d = cn3.X(snapshotStateList);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int iD;
        d5 d5VarC;
        wpw wpwVarH;
        boolean zW;
        d();
        SnapshotStateList snapshotStateList = this.b;
        int i = this.c;
        int i2 = this.e + i;
        int size = snapshotStateList.size();
        do {
            synchronized (cn3.j) {
                g6x g6xVar = snapshotStateList.b;
                g6xVar.getClass();
                g6x g6xVar2 = (g6x) cqw.f(g6xVar);
                iD = g6xVar2.d();
                d5VarC = g6xVar2.c();
                Unit unit = Unit.a;
            }
            d5VarC.getClass();
            g3q g3qVarN = d5VarC.n();
            g3qVarN.subList(i, i2).retainAll(collection);
            d5 d5VarK = g3qVarN.k();
            if (Intrinsics.f(d5VarK, d5VarC)) {
                break;
            }
            g6x g6xVar3 = snapshotStateList.b;
            g6xVar3.getClass();
            synchronized (cqw.c) {
                wpwVarH = cqw.h();
                zW = cn3.w((g6x) cqw.w(g6xVar3, snapshotStateList, wpwVarH), iD, d5VarK, true);
            }
            cqw.l(wpwVarH, snapshotStateList);
        } while (!zW);
        int size2 = size - snapshotStateList.size();
        if (size2 > 0) {
            this.d = cn3.X(this.b);
            this.e -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        cn3.x0(i, this.e);
        d();
        int i2 = i + this.c;
        SnapshotStateList snapshotStateList = this.b;
        Object obj2 = snapshotStateList.set(i2, obj);
        this.d = cn3.X(snapshotStateList);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.e;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.e) {
            fyq.a("fromIndex or toIndex are out of bounds");
        }
        d();
        int i3 = this.c;
        return new fgx(this.b, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return vbh.f0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return vbh.g0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        d();
        int i2 = this.c + i;
        SnapshotStateList snapshotStateList = this.b;
        snapshotStateList.add(i2, obj);
        this.e++;
        this.d = cn3.X(snapshotStateList);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.e, collection);
    }
}
