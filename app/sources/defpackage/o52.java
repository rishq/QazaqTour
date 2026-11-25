package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o52 implements Collection, Set, ffh, pfh {
    public int[] b = ln1.e;
    public Object[] c = ln1.g;
    public int d;

    public o52(int i) {
        if (i > 0) {
            oo3.n(this, i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iM;
        int i2 = this.d;
        if (obj == null) {
            iM = oo3.M(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iM = oo3.M(this, obj, iHashCode);
        }
        if (iM >= 0) {
            return false;
        }
        int i3 = ~iM;
        int[] iArr = this.b;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.c;
            int[] iArr2 = new int[i4];
            this.b = iArr2;
            this.c = new Object[i4];
            if (i2 != this.d) {
                b31.c();
                return false;
            }
            if (iArr2.length != 0) {
                t52.i(iArr, 0, iArr.length, iArr2, 6);
                t52.h(0, objArr.length, 6, objArr, this.c);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.b;
            int i5 = i3 + 1;
            t52.f(iArr3, i5, i3, iArr3, i2);
            Object[] objArr2 = this.c;
            t52.d(i5, i3, i2, objArr2, objArr2);
        }
        int i6 = this.d;
        if (i2 == i6) {
            int[] iArr4 = this.b;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.c[i3] = obj;
                this.d = i6 + 1;
                return true;
            }
        }
        b31.c();
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.d;
        int i = this.d;
        int[] iArr = this.b;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.c;
            int[] iArr2 = new int[size];
            this.b = iArr2;
            this.c = new Object[size];
            if (i > 0) {
                t52.i(iArr, 0, i, iArr2, 6);
                t52.h(0, this.d, 6, objArr, this.c);
            }
        }
        if (this.d != i) {
            b31.c();
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.d;
        if (i != 0) {
            this.b = ln1.e;
            this.c = ln1.g;
            i = 0;
            this.d = 0;
        }
        if (i == 0) {
            return;
        }
        b31.c();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? oo3.M(this, null, 0) : oo3.M(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Object d(int i) {
        int i2 = this.d;
        Object[] objArr = this.c;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.b;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                t52.f(iArr, i, i4, iArr, i2);
                Object[] objArr2 = this.c;
                t52.d(i, i4, i2, objArr2, objArr2);
            }
            this.c[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.b = iArr2;
            this.c = new Object[i5];
            if (i > 0) {
                t52.i(iArr, 0, i, iArr2, 6);
                t52.h(0, i, 6, objArr, this.c);
            }
            if (i < i3) {
                int i6 = i + 1;
                t52.f(iArr, i, i6, this.b, i2);
                t52.d(i, i6, i2, objArr, this.c);
            }
        }
        if (i2 == this.d) {
            this.d = i3;
            return obj;
        }
        b31.c();
        return null;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.d != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.d;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.c[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.b;
        int i = this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.d <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new h52(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM = obj == null ? oo3.M(this, null, 0) : oo3.M(this, obj, obj.hashCode());
        if (iM < 0) {
            return false;
        }
        d(iM);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.d - 1; -1 < i; i--) {
            if (!CollectionsKt.O(this.c[i], collection)) {
                d(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.d;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        Object[] objArrM0 = keh.m0(this.d, objArr);
        t52.d(0, 0, this.d, this.c, objArrM0);
        return objArrM0;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 14);
        sb.append(CoreConstants.CURLY_LEFT);
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.c[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return t52.k(0, this.d, this.c);
    }
}
