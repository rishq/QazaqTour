package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class zfg extends ifg {
    public Object[] d;
    public int e;

    @Override // defpackage.ifg
    public /* bridge */ /* synthetic */ ifg a(Object obj) {
        g(obj);
        return this;
    }

    public zfg g(Object obj) {
        obj.getClass();
        if (this.d != null) {
            int iR = cgg.r(this.b);
            Object[] objArr = this.d;
            if (iR <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iT = hzg.T(iHashCode);
                while (true) {
                    int i = iT & length;
                    Object[] objArr2 = this.d;
                    Object obj2 = objArr2[i];
                    if (obj2 == null) {
                        objArr2[i] = obj;
                        this.e += iHashCode;
                        b(obj);
                        return this;
                    }
                    if (obj2.equals(obj)) {
                        return this;
                    }
                    iT = i + 1;
                }
            }
        }
        this.d = null;
        b(obj);
        return this;
    }

    public zfg h(Iterable iterable) {
        iterable.getClass();
        if (this.d == null) {
            d(iterable);
            return this;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            g(it.next());
        }
        return this;
    }

    public cgg i() {
        cgg cggVarS;
        int i = this.b;
        if (i == 0) {
            int i2 = cgg.d;
            return jqs.k;
        }
        if (i == 1) {
            Object obj = this.a[0];
            Objects.requireNonNull(obj);
            int i3 = cgg.d;
            return new xgw(obj);
        }
        if (this.d == null || cgg.r(i) != this.d.length) {
            cggVarS = cgg.s(this.b, this.a);
            this.b = cggVarS.size();
        } else {
            int i4 = this.b;
            Object[] objArrCopyOf = this.a;
            int length = objArrCopyOf.length;
            if (i4 < (length >> 1) + (length >> 2)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            }
            int i5 = this.e;
            Object[] objArr = this.d;
            cggVarS = new jqs(i5, objArr.length - 1, this.b, objArrCopyOf, objArr);
        }
        this.c = true;
        this.d = null;
        return cggVarS;
    }
}
