package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d040 extends AbstractList implements RandomAccess, Serializable {
    public final long[] b;
    public final int c;
    public final int d;

    public d040(long[] jArr, int i, int i2) {
        this.b = jArr;
        this.c = i;
        this.d = i2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Long)) {
            return false;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.c;
        while (i < this.d) {
            if (this.b[i] == jLongValue) {
                if (i != -1) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d040)) {
            return super.equals(obj);
        }
        d040 d040Var = (d040) obj;
        int i = d040Var.c;
        int i2 = this.d;
        int i3 = this.c;
        int i4 = i2 - i3;
        if (d040Var.d - i == i4) {
            for (int i5 = 0; i5 < i4; i5++) {
                if (this.b[i3 + i5] == d040Var.b[i + i5]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        int i2 = this.d;
        int i3 = this.c;
        l3j.T(i, i2 - i3);
        return Long.valueOf(this.b[i3 + i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = this.c; i2 < this.d; i2++) {
            long j = this.b[i2];
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            int i = this.c;
            int i2 = i;
            while (i2 < this.d) {
                if (this.b[i2] != jLongValue) {
                    i2++;
                } else if (i2 >= 0) {
                    return i2 - i;
                }
            }
            i2 = -1;
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            int i2 = this.d - 1;
            while (true) {
                i = this.c;
                if (i2 < i) {
                    i2 = -1;
                    break;
                }
                if (this.b[i2] == jLongValue) {
                    break;
                }
                i2--;
            }
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        Long l = (Long) obj;
        int i2 = this.d;
        int i3 = this.c;
        l3j.T(i, i2 - i3);
        int i4 = i3 + i;
        long[] jArr = this.b;
        long j = jArr[i4];
        l.getClass();
        jArr[i4] = l.longValue();
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d - this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        int i3 = this.d;
        int i4 = this.c;
        l3j.U(i, i2, i3 - i4);
        if (i == i2) {
            return Collections.EMPTY_LIST;
        }
        return new d040(this.b, i + i4, i4 + i2);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        int i = this.d;
        int i2 = this.c;
        StringBuilder sb = new StringBuilder((i - i2) * 10);
        sb.append('[');
        long[] jArr = this.b;
        sb.append(jArr[i2]);
        while (true) {
            i2++;
            if (i2 >= i) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(jArr[i2]);
        }
    }
}
