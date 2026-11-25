package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class obw {
    public int[] b;
    public Object[] c;
    public int d;

    public obw(int i) {
        this.b = i == 0 ? ln1.e : new int[i];
        this.c = i == 0 ? ln1.g : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.d * 2;
        Object[] objArr = this.c;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i) {
        int i2 = this.d;
        int[] iArr = this.b;
        if (iArr.length < i) {
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i * 2);
        }
        if (this.d == i2) {
            return;
        }
        b31.c();
    }

    public final int c(int i, Object obj) {
        int i2 = this.d;
        if (i2 == 0) {
            return -1;
        }
        int iM = ln1.m(i2, i, this.b);
        if (iM < 0 || Intrinsics.f(obj, this.c[iM << 1])) {
            return iM;
        }
        int i3 = iM + 1;
        while (i3 < i2 && this.b[i3] == i) {
            if (Intrinsics.f(obj, this.c[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iM - 1; i4 >= 0 && this.b[i4] == i; i4--) {
            if (Intrinsics.f(obj, this.c[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public void clear() {
        int i = this.d;
        if (i > 0) {
            this.b = ln1.e;
            this.c = ln1.g;
            i = 0;
            this.d = 0;
        }
        if (i <= 0) {
            return;
        }
        b31.c();
    }

    public boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int e(Object obj) {
        return obj == null ? g() : c(obj.hashCode(), obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof obw) {
                int i = this.d;
                if (i != ((obw) obj).d) {
                    return false;
                }
                obw obwVar = (obw) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objH = h(i2);
                    Object objL = l(i2);
                    Object obj2 = obwVar.get(objH);
                    if (objL == null) {
                        if (obj2 != null || !obwVar.containsKey(objH)) {
                            return false;
                        }
                    } else if (!objL.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.d != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.d;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objH2 = h(i4);
                Object objL2 = l(i4);
                Object obj3 = ((Map) obj).get(objH2);
                if (objL2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objH2)) {
                        return false;
                    }
                } else if (!objL2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int g() {
        int i = this.d;
        if (i == 0) {
            return -1;
        }
        int iM = ln1.m(i, 0, this.b);
        if (iM < 0 || this.c[iM << 1] == null) {
            return iM;
        }
        int i2 = iM + 1;
        while (i2 < i && this.b[i2] == 0) {
            if (this.c[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM - 1; i3 >= 0 && this.b[i3] == 0; i3--) {
            if (this.c[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public Object get(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return this.c[(iE << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iE = e(obj);
        return iE >= 0 ? this.c[(iE << 1) + 1] : obj2;
    }

    public final Object h(int i) {
        if (i >= 0 && i < this.d) {
            return this.c[i << 1];
        }
        tsi.M("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public int hashCode() {
        int[] iArr = this.b;
        Object[] objArr = this.c;
        int i = this.d;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public void i(obw obwVar) {
        int i = obwVar.d;
        b(this.d + i);
        if (this.d != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(obwVar.h(i2), obwVar.l(i2));
            }
        } else if (i > 0) {
            t52.f(obwVar.b, 0, 0, this.b, i);
            t52.d(0, 0, i << 1, obwVar.c, this.c);
            this.d = i;
        }
    }

    public final boolean isEmpty() {
        return this.d <= 0;
    }

    public Object j(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            tsi.M("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        Object[] objArr = this.c;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.b;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                t52.f(iArr, i, i5, iArr, i2);
                Object[] objArr2 = this.c;
                t52.d(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.c;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.b = Arrays.copyOf(iArr, i7);
            this.c = Arrays.copyOf(this.c, i7 << 1);
            if (i2 != this.d) {
                b31.c();
                return null;
            }
            if (i > 0) {
                t52.f(iArr, 0, 0, this.b, i);
                t52.d(0, 0, i3, objArr, this.c);
            }
            if (i < i4) {
                int i8 = i + 1;
                t52.f(iArr, i, i8, this.b, i2);
                t52.d(i3, i8 << 1, i2 << 1, objArr, this.c);
            }
        }
        if (i2 == this.d) {
            this.d = i4;
            return obj;
        }
        b31.c();
        return null;
    }

    public Object k(int i, Object obj) {
        if (i < 0 || i >= this.d) {
            tsi.M("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.c;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final Object l(int i) {
        if (i >= 0 && i < this.d) {
            return this.c[(i << 1) + 1];
        }
        tsi.M("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public Object put(Object obj, Object obj2) {
        int i = this.d;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iC = obj != null ? c(iHashCode, obj) : g();
        if (iC >= 0) {
            int i2 = (iC << 1) + 1;
            Object[] objArr = this.c;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iC;
        int[] iArr = this.b;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.b = Arrays.copyOf(iArr, i4);
            this.c = Arrays.copyOf(this.c, i4 << 1);
            if (i != this.d) {
                b31.c();
                return null;
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.b;
            int i5 = i3 + 1;
            t52.f(iArr2, i5, i3, iArr2, i);
            Object[] objArr2 = this.c;
            t52.d(i5 << 1, i3 << 1, this.d << 1, objArr2, objArr2);
        }
        int i6 = this.d;
        if (i == i6) {
            int[] iArr3 = this.b;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.c;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.d = i6 + 1;
                return null;
            }
        }
        b31.c();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0 || !Intrinsics.f(obj2, l(iE))) {
            return false;
        }
        j(iE);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0 || !Intrinsics.f(obj2, l(iE))) {
            return false;
        }
        k(iE, obj3);
        return true;
    }

    public final int size() {
        return this.d;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append(CoreConstants.CURLY_LEFT);
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objH = h(i2);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objL = l(i2);
            if (objL != sb) {
                sb.append(objL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }

    public Object remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return j(iE);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE >= 0) {
            return k(iE, obj2);
        }
        return null;
    }

    public obw(obw obwVar) {
        this(0);
        i(obwVar);
    }
}
