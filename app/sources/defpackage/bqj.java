package defpackage;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bqj implements Map, Serializable, ifh {
    public static final wpj o = new wpj(null);
    public static final bqj p;
    public Object[] b;
    public Object[] c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public v2q k;
    public dqj l;
    public cqj m;
    public boolean n;

    static {
        bqj bqjVar = new bqj(0);
        bqjVar.n = true;
        p = bqjVar;
    }

    public bqj(int i) {
        if (i < 0) {
            k530.l("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        o.getClass();
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.b = objArr;
        this.c = null;
        this.d = iArr;
        this.e = new int[iHighestOneBit];
        this.f = 2;
        this.g = 0;
        this.h = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.n) {
            return new ymv(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iK = k(obj);
            int i = this.f * 2;
            int length = this.e.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.e;
                int i3 = iArr[iK];
                if (i3 == 0) {
                    int i4 = this.g;
                    Object[] objArr = this.b;
                    if (i4 >= objArr.length) {
                        h(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.g = i5;
                    objArr[i4] = obj;
                    this.d[i4] = iK;
                    iArr[iK] = i5;
                    this.j++;
                    this.i++;
                    if (i2 > this.f) {
                        this.f = i2;
                    }
                    return i4;
                }
                if (Intrinsics.f(this.b[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    l(this.e.length * 2);
                    break;
                }
                iK = iK == 0 ? this.e.length - 1 : iK - 1;
            }
        }
    }

    public final bqj b() {
        c();
        this.n = true;
        if (this.j > 0) {
            return this;
        }
        bqj bqjVar = p;
        bqjVar.getClass();
        return bqjVar;
    }

    public final void c() {
        if (this.n) {
            lr6.p();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.g - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.d;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.e[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        a930.O(0, this.g, this.b);
        Object[] objArr = this.c;
        if (objArr != null) {
            a930.O(0, this.g, objArr);
        }
        this.j = 0;
        this.g = 0;
        this.i++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return i(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return j(obj) >= 0;
    }

    public final void e(boolean z) {
        int i;
        Object[] objArr = this.c;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.g;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.d;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.b;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.e[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        a930.O(i3, i, this.b);
        if (objArr != null) {
            a930.O(i3, this.g, objArr);
        }
        this.g = i3;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        cqj cqjVar = this.m;
        if (cqjVar != null) {
            return cqjVar;
        }
        cqj cqjVar2 = new cqj(this);
        this.m = cqjVar2;
        return cqjVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.j == map.size() && g(map.entrySet());
    }

    public final boolean g(Collection collection) {
        boolean zF;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int i = i(entry.getKey());
                    if (i < 0) {
                        zF = false;
                    } else {
                        Object[] objArr = this.c;
                        objArr.getClass();
                        zF = Intrinsics.f(objArr[i], entry.getValue());
                    }
                    if (!zF) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int i = i(obj);
        if (i < 0) {
            return null;
        }
        Object[] objArr = this.c;
        objArr.getClass();
        return objArr[i];
    }

    public final void h(int i) {
        Object[] objArr = this.b;
        int length = objArr.length;
        int i2 = this.g;
        int i3 = length - i2;
        int i4 = i2 - this.j;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            e(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            r3 r3Var = v3.b;
            int length2 = objArr.length;
            r3Var.getClass();
            int iE = r3.e(length2, i5);
            Object[] objArr2 = this.b;
            objArr2.getClass();
            this.b = Arrays.copyOf(objArr2, iE);
            Object[] objArr3 = this.c;
            this.c = objArr3 != null ? Arrays.copyOf(objArr3, iE) : null;
            this.d = Arrays.copyOf(this.d, iE);
            o.getClass();
            int iHighestOneBit = Integer.highestOneBit((iE >= 1 ? iE : 1) * 3);
            if (iHighestOneBit > this.e.length) {
                l(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        xpj xpjVar = new xpj(this, (byte) 0);
        int iE = 0;
        while (xpjVar.hasNext()) {
            iE += xpjVar.e();
        }
        return iE;
    }

    public final int i(Object obj) {
        int iK = k(obj);
        int i = this.f;
        while (true) {
            int i2 = this.e[iK];
            if (i2 == 0) {
                return -1;
            }
            int i3 = i2 - 1;
            if (Intrinsics.f(this.b[i3], obj)) {
                return i3;
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iK = iK == 0 ? this.e.length - 1 : iK - 1;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.j == 0;
    }

    public final int j(Object obj) {
        int i = this.g;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.d[i] >= 0) {
                Object[] objArr = this.c;
                objArr.getClass();
                if (Intrinsics.f(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    public final int k(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.h;
    }

    @Override // java.util.Map
    public final Set keySet() {
        v2q v2qVar = this.k;
        if (v2qVar != null) {
            return v2qVar;
        }
        v2q v2qVar2 = new v2q(this, (byte) 2);
        this.k = v2qVar2;
        return v2qVar2;
    }

    public final void l(int i) {
        int[] iArr;
        this.i++;
        int i2 = 0;
        if (this.g > this.j) {
            e(false);
        }
        this.e = new int[i];
        o.getClass();
        this.h = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.g) {
            int i3 = i2 + 1;
            int iK = k(this.b[i2]);
            int i4 = this.f;
            while (true) {
                iArr = this.e;
                if (iArr[iK] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    k530.f("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                iK = iK == 0 ? iArr.length - 1 : iK - 1;
            }
            iArr[iK] = i3;
            this.d[i2] = iK;
            i2 = i3;
        }
    }

    public final void m(int i) {
        int i2;
        int i3;
        int iK;
        int[] iArr;
        Object[] objArr = this.b;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.c;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.d[i];
        loop0: while (true) {
            int i4 = length;
            int i5 = 0;
            do {
                length = length == 0 ? this.e.length - 1 : length - 1;
                int[] iArr2 = this.e;
                i2 = iArr2[length];
                i5++;
                if (i5 > this.f) {
                    iArr2[i4] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i4] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    iK = k(this.b[i3]) - length;
                    iArr = this.e;
                }
            } while ((iK & (iArr.length - 1)) < i5);
            iArr[i4] = i2;
            this.d[i3] = i4;
        }
        this.d[i] = -1;
        this.j--;
        this.i++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.c;
        if (objArr == null) {
            int length = this.b.length;
            if (length < 0) {
                k530.l("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.c = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        h(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.c;
            if (objArr == null) {
                int length = this.b.length;
                if (length < 0) {
                    k530.l("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.c = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!Intrinsics.f(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int i = i(obj);
        if (i < 0) {
            return null;
        }
        Object[] objArr = this.c;
        objArr.getClass();
        Object obj2 = objArr[i];
        m(i);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb = new StringBuilder((this.j * 3) + 2);
        sb.append("{");
        int i = 0;
        xpj xpjVar = new xpj(this, (byte) (0 == true ? 1 : 0));
        while (xpjVar.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            xpjVar.d(sb);
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        dqj dqjVar = this.l;
        if (dqjVar != null) {
            return dqjVar;
        }
        dqj dqjVar2 = new dqj(this, (byte) 0);
        this.l = dqjVar2;
        return dqjVar2;
    }

    public bqj() {
        this(8);
    }
}
