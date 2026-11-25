package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vs60 extends co60 implements pr60, hu60, RandomAccess {
    public static final long[] e;
    public static final vs60 f;
    public long[] c;
    public int d;

    static {
        long[] jArr = new long[0];
        e = jArr;
        f = new vs60(jArr, 0, false);
    }

    public vs60(long[] jArr, int i, boolean z) {
        super(z);
        this.c = jArr;
        this.d = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        b();
        if (i < 0 || i > (i2 = this.d)) {
            wg3.m(d6e.l("Index:", i, this.d, ", Size:"));
            return;
        }
        long[] jArr = this.c;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[n830.c(jArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.c, 0, jArr2, 0, i);
            System.arraycopy(this.c, i, jArr2, i + 1, this.d - i);
            this.c = jArr2;
        }
        this.c[i] = jLongValue;
        this.d++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.co60, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = hr60.a;
        collection.getClass();
        if (!(collection instanceof vs60)) {
            return super.addAll(collection);
        }
        vs60 vs60Var = (vs60) collection;
        int i = vs60Var.d;
        if (i == 0) {
            return false;
        }
        int i2 = this.d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArrCopyOf = this.c;
        if (i3 > jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
            this.c = jArrCopyOf;
        }
        System.arraycopy(vs60Var.c, 0, jArrCopyOf, this.d, vs60Var.d);
        this.d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(long j) {
        b();
        int i = this.d;
        long[] jArr = this.c;
        if (i == jArr.length) {
            jArr = new long[n830.c(jArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.c, 0, jArr, 0, this.d);
            this.c = jArr;
        }
        int i2 = this.d;
        this.d = i2 + 1;
        jArr[i2] = j;
    }

    @Override // defpackage.co60, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vs60)) {
            return super.equals(obj);
        }
        vs60 vs60Var = (vs60) obj;
        if (this.d == vs60Var.d) {
            long[] jArr = vs60Var.c;
            for (int i = 0; i < this.d; i++) {
                if (this.c[i] == jArr[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final long f(int i) {
        l(i);
        return this.c[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Long.valueOf(f(i));
    }

    @Override // defpackage.co60, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.d; i++) {
            iA = (iA * 31) + hr60.a(this.c[i]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.c[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.ks60
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final vs60 a(int i) {
        if (i >= this.d) {
            return new vs60(i == 0 ? e : Arrays.copyOf(this.c, i), this.d, true);
        }
        qfu.e();
        return null;
    }

    public final void l(int i) {
        if (i < 0 || i >= this.d) {
            wg3.m(d6e.l("Index:", i, this.d, ", Size:"));
        }
    }

    @Override // defpackage.co60, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        b();
        l(i);
        long[] jArr = this.c;
        long j = jArr[i];
        int i2 = this.d;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            wg3.m("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.c;
        System.arraycopy(jArr, i2, jArr, i, this.d - i2);
        this.d -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        l(i);
        long[] jArr = this.c;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        d(((Long) obj).longValue());
        return true;
    }
}
