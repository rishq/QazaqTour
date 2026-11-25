package defpackage;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cgg extends jfg implements Set {
    public static final /* synthetic */ int d = 0;
    public transient sfg c;

    public static int r(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            ln1.v("collection too large", iMax < 1073741824);
            return Pow2.MAX_POW2;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static cgg s(int i, Object... objArr) {
        if (i == 0) {
            return jqs.k;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new xgw(obj);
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
            int iT = hzg.T(iHashCode);
            while (true) {
                int i6 = iT & i2;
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
                iT++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new xgw(obj4);
        }
        if (r(i4) < iR / 2) {
            return s(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new jqs(i3, i2, i4, objArr, objArr2);
    }

    public static cgg t(Collection collection) {
        if ((collection instanceof cgg) && !(collection instanceof SortedSet)) {
            cgg cggVar = (cgg) collection;
            if (!cggVar.p()) {
                return cggVar;
            }
        }
        Object[] array = collection.toArray();
        return s(array.length, array);
    }

    public static cgg v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        ln1.v("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return s(length, objArr2);
    }

    @Override // defpackage.jfg
    public sfg d() {
        sfg sfgVar = this.c;
        if (sfgVar != null) {
            return sfgVar;
        }
        sfg sfgVarU = u();
        this.c = sfgVarU;
        return sfgVarU;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof cgg) && (this instanceof jqs) && (((cgg) obj) instanceof jqs) && ((jqs) this).f != obj.hashCode()) {
            return false;
        }
        return rzi.H(obj, this);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return rzi.N(this);
    }

    public sfg u() {
        Object[] array = toArray(jfg.b);
        ofg ofgVar = sfg.c;
        return sfg.r(array.length, array);
    }

    @Override // defpackage.jfg
    public Object writeReplace() {
        return new agg(toArray(jfg.b));
    }
}
