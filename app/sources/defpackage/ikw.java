package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ikw extends d5 {
    public static final ikw d = new ikw(new Object[0]);
    public final Object[] c;

    public ikw(Object[] objArr) {
        this.c = objArr;
        int length = objArr.length;
    }

    @Override // defpackage.x1
    public final int d() {
        return this.c.length;
    }

    @Override // defpackage.d5
    public final d5 f(int i, Object obj) {
        Object[] objArr = this.c;
        j740.r(i, objArr.length);
        if (i == objArr.length) {
            return k(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            t52.h(0, i, 6, objArr, objArr2);
            t52.d(i + 1, i, objArr.length, objArr, objArr2);
            objArr2[i] = obj;
            return new ikw(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t52.d(i + 1, i, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new f3q(objArr.length + 1, 0, objArrCopyOf, objArr3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        j740.q(i, d());
        return this.c[i];
    }

    @Override // defpackage.v3, java.util.List
    public final int indexOf(Object obj) {
        return w52.D(this.c, obj);
    }

    @Override // defpackage.d5
    public final d5 k(Object obj) {
        Object[] objArr = this.c;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new ikw(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new f3q(objArr.length + 1, 0, objArr, objArr2);
    }

    @Override // defpackage.d5
    public final d5 l(Collection collection) {
        Object[] objArr = this.c;
        if (collection.size() + objArr.length > 32) {
            g3q g3qVarN = n();
            g3qVarN.addAll(collection);
            return g3qVarN.k();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new ikw(objArrCopyOf);
    }

    @Override // defpackage.v3, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.c;
        objArr.getClass();
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i >= 0) {
                        length = i;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.v3, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.c;
        j740.r(i, objArr.length);
        return new hm3(i, objArr.length, objArr);
    }

    @Override // defpackage.d5
    public final g3q n() {
        return new g3q(this, null, this.c, 0);
    }

    @Override // defpackage.d5
    public final d5 p(c5 c5Var) {
        Object[] objArr = this.c;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) c5Var.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? d : new ikw(t52.k(0, length, objArrCopyOf));
    }

    @Override // defpackage.d5
    public final d5 q(int i) {
        Object[] objArr = this.c;
        j740.q(i, objArr.length);
        if (objArr.length == 1) {
            return d;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        t52.d(i, i + 1, objArr.length, objArr, objArrCopyOf);
        return new ikw(objArrCopyOf);
    }

    @Override // defpackage.d5
    public final d5 r(int i, Object obj) {
        j740.q(i, d());
        Object[] objArr = this.c;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new ikw(objArrCopyOf);
    }
}
