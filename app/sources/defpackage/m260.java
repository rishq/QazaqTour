package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m260 extends t160 {
    public static final Object[] j;
    public static final m260 k;
    public final transient Object[] e;
    public final transient int f;
    public final transient Object[] g;
    public final transient int h;
    public final transient int i;

    static {
        Object[] objArr = new Object[0];
        j = objArr;
        k = new m260(0, 0, 0, objArr, objArr);
    }

    public m260(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.e = objArr;
        this.f = i;
        this.g = objArr2;
        this.h = i2;
        this.i = i3;
    }

    @Override // defpackage.j160, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.g;
            if (objArr.length != 0) {
                int iD = si40.d(obj);
                while (true) {
                    int i = iD & this.h;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iD = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.j160
    public final int d(int i, Object[] objArr) {
        Object[] objArr2 = this.e;
        int i2 = this.i;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.j160
    public final int f() {
        return this.i;
    }

    @Override // defpackage.t160, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return l().listIterator(0);
    }

    @Override // defpackage.j160
    public final int k() {
        return 0;
    }

    @Override // defpackage.j160
    public final wx30 n() {
        return l().listIterator(0);
    }

    @Override // defpackage.j160
    public final boolean p() {
        return false;
    }

    @Override // defpackage.j160
    public final Object[] q() {
        return this.e;
    }

    @Override // defpackage.t160
    public final o160 s() {
        return o160.s(this.i, this.e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.i;
    }
}
