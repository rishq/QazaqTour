package defpackage;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t160 extends j160 implements Set {
    public static final /* synthetic */ int d = 0;
    public transient o160 c;

    public static int r(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            oz50.j("collection too large", iMax < 1073741824);
            return Pow2.MAX_POW2;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static q160 t(int i) {
        q160 q160Var = new q160(i);
        q160Var.d = new Object[r(i)];
        return q160Var;
    }

    public static t160 u(int i, Object... objArr) {
        if (i == 0) {
            return m260.k;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new r260(obj);
        }
        int iR = r(i);
        Object[] objArr2 = new Object[iR];
        int i2 = iR - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                k530.j(fbu.f(i5, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iA = si40.a(iHashCode);
            while (true) {
                int i6 = iA & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new r260(obj4);
        }
        if (r(i4) < iR / 2) {
            return u(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new m260(i3, i2, i4, objArr, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof t160) && (this instanceof m260) && (((t160) obj) instanceof m260) && hashCode() != obj.hashCode()) {
            return false;
        }
        return rp40.g(obj, this);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return rp40.a(this);
    }

    @Override // defpackage.j160
    public o160 l() {
        o160 o160Var = this.c;
        if (o160Var != null) {
            return o160Var;
        }
        o160 o160VarS = s();
        this.c = o160VarS;
        return o160VarS;
    }

    public o160 s() {
        Object[] array = toArray(j160.b);
        m160 m160Var = o160.c;
        return o160.s(array.length, array);
    }
}
