package defpackage;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c160 extends AbstractMap implements Serializable {
    public static final Object k = new Object();
    public transient Object b;
    public transient int[] c;
    public transient Object[] d;
    public transient Object[] e;
    public transient int f = Math.min(Math.max(8, 1), 1073741823);
    public transient int g;
    public transient x060 h;
    public transient x060 i;
    public transient t4 j;

    public final int[] a() {
        int[] iArr = this.c;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] c() {
        Object[] objArr = this.e;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (h()) {
            return;
        }
        this.f += 32;
        Map mapE = e();
        if (mapE != null) {
            this.f = Math.min(Math.max(size(), 3), 1073741823);
            mapE.clear();
            this.b = null;
            this.g = 0;
            return;
        }
        Arrays.fill(b(), 0, this.g, (Object) null);
        Arrays.fill(c(), 0, this.g, (Object) null);
        Object obj = this.b;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.g, 0);
        this.g = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapE = e();
        if (mapE != null) {
            return mapE.containsKey(obj);
        }
        return j(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapE = e();
        if (mapE != null) {
            return mapE.containsValue(obj);
        }
        for (int i = 0; i < this.g; i++) {
            if (mz50.k(obj, c()[i])) {
                return true;
            }
        }
        return false;
    }

    public final Map e() {
        Object obj = this.b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        x060 x060Var = this.i;
        if (x060Var != null) {
            return x060Var;
        }
        x060 x060Var2 = new x060(this, (byte) 0);
        this.i = x060Var2;
        return x060Var2;
    }

    public final void g(int i, int i2) {
        Object obj = this.b;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrB[i] = null;
            objArrC[i] = null;
            iArrA[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = objArrB[i3];
        objArrB[i] = obj2;
        objArrC[i] = objArrC[i3];
        objArrB[i3] = null;
        objArrC[i3] = null;
        iArrA[i] = iArrA[i3];
        iArrA[i3] = 0;
        int iD = si40.d(obj2) & i2;
        int iD2 = d160.d(iD, obj);
        if (iD2 == size) {
            d160.f(iD, i4, obj);
            return;
        }
        while (true) {
            int i5 = iD2 - 1;
            int i6 = iArrA[i5];
            int i7 = i6 & i2;
            if (i7 == size) {
                iArrA[i5] = ((~i2) & i6) | (i4 & i2);
                return;
            }
            iD2 = i7;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapE = e();
        if (mapE != null) {
            return mapE.get(obj);
        }
        int iJ = j(obj);
        if (iJ == -1) {
            return null;
        }
        return c()[iJ];
    }

    public final boolean h() {
        return this.b == null;
    }

    public final int i() {
        return (1 << (this.f & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int j(Object obj) {
        if (h()) {
            return -1;
        }
        int iD = si40.d(obj);
        int i = i();
        Object obj2 = this.b;
        Objects.requireNonNull(obj2);
        int iD2 = d160.d(iD & i, obj2);
        if (iD2 != 0) {
            int i2 = ~i;
            int i3 = iD & i2;
            do {
                int i4 = iD2 - 1;
                int i5 = a()[i4];
                if ((i5 & i2) == i3 && mz50.k(obj, b()[i4])) {
                    return i4;
                }
                iD2 = i5 & i;
            } while (iD2 != 0);
        }
        return -1;
    }

    public final int k(int i, int i2, int i3, int i4) {
        int i5 = i2 - 1;
        Object objE = d160.e(i2);
        if (i4 != 0) {
            d160.f(i3 & i5, i4 + 1, objE);
        }
        Object obj = this.b;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        for (int i6 = 0; i6 <= i; i6++) {
            int iD = d160.d(i6, obj);
            while (iD != 0) {
                int i7 = iD - 1;
                int i8 = iArrA[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iD2 = d160.d(i10, objE);
                d160.f(i10, iD, objE);
                iArrA[i7] = ((~i5) & i9) | (iD2 & i5);
                iD = i8 & i;
            }
        }
        this.b = objE;
        this.f = ((32 - Integer.numberOfLeadingZeros(i5)) & 31) | (this.f & (-32));
        return i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        x060 x060Var = this.h;
        if (x060Var != null) {
            return x060Var;
        }
        x060 x060Var2 = new x060(this, (byte) 1);
        this.h = x060Var2;
        return x060Var2;
    }

    public final Object l(Object obj) {
        if (!h()) {
            int i = i();
            Object obj2 = this.b;
            Objects.requireNonNull(obj2);
            int iC = d160.c(obj, null, i, obj2, a(), b(), null);
            if (iC != -1) {
                Object obj3 = c()[iC];
                g(iC, i);
                this.g--;
                this.f += 32;
                return obj3;
            }
        }
        return k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i;
        int i2 = 32;
        if (h()) {
            oz50.o("Arrays already allocated", h());
            int i3 = this.f;
            int iMax = Math.max(i3 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = Pow2.MAX_POW2;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.b = d160.e(iMax2);
            this.f = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.f & (-32));
            this.c = new int[i3];
            this.d = new Object[i3];
            this.e = new Object[i3];
        }
        Map mapE = e();
        if (mapE != null) {
            return mapE.put(obj, obj2);
        }
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int i4 = this.g;
        int i5 = i4 + 1;
        int iD = si40.d(obj);
        int i6 = i();
        int i7 = iD & i6;
        Object obj3 = this.b;
        Objects.requireNonNull(obj3);
        int iD2 = d160.d(i7, obj3);
        if (iD2 == 0) {
            if (i5 > i6) {
                i6 = k(i6, (i6 + 1) * (i6 < 32 ? 4 : 2), iD, i4);
            } else {
                Object obj4 = this.b;
                Objects.requireNonNull(obj4);
                d160.f(i7, i5, obj4);
            }
            i = 1;
        } else {
            int i8 = ~i6;
            int i9 = iD & i8;
            int i10 = 0;
            while (true) {
                int i11 = iD2 - 1;
                int i12 = iArrA[i11];
                i = 1;
                int i13 = i12 & i8;
                int i14 = i2;
                if (i13 == i9 && mz50.k(obj, objArrB[i11])) {
                    Object obj5 = objArrC[i11];
                    objArrC[i11] = obj2;
                    return obj5;
                }
                int i15 = i12 & i6;
                int i16 = i10 + 1;
                if (i15 == 0) {
                    if (i16 < 9) {
                        if (i5 <= i6) {
                            iArrA[i11] = (i5 & i6) | i13;
                            break;
                        }
                        i6 = k(i6, (i6 + 1) * (i6 < i14 ? 4 : 2), iD, i4);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(i() + 1, 1.0f);
                    int i17 = isEmpty() ? -1 : 0;
                    while (i17 >= 0) {
                        linkedHashMap.put(b()[i17], c()[i17]);
                        int i18 = i17 + 1;
                        i17 = i18 < this.g ? i18 : -1;
                    }
                    this.b = linkedHashMap;
                    this.c = null;
                    this.d = null;
                    this.e = null;
                    this.f += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                i10 = i16;
                iD2 = i15;
                i2 = i14;
            }
        }
        int length = a().length;
        if (i5 > length) {
            int i19 = i;
            int iMin = Math.min(1073741823, (Math.max(i19, length >>> 1) + length) | i19);
            if (iMin != length) {
                this.c = Arrays.copyOf(a(), iMin);
                this.d = Arrays.copyOf(b(), iMin);
                this.e = Arrays.copyOf(c(), iMin);
            }
        }
        a()[i4] = (~i6) & iD;
        b()[i4] = obj;
        c()[i4] = obj2;
        this.g = i5;
        this.f += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapE = e();
        if (mapE != null) {
            return mapE.remove(obj);
        }
        Object objL = l(obj);
        if (objL == k) {
            return null;
        }
        return objL;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapE = e();
        return mapE != null ? mapE.size() : this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        t4 t4Var = this.j;
        if (t4Var != null) {
            return t4Var;
        }
        t4 t4Var2 = new t4((Serializable) this, (byte) 4);
        this.j = t4Var2;
        return t4Var2;
    }
}
