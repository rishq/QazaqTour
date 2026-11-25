package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fr40 extends tl40 {
    public static final fr40 f = new fr40(0, new Object[0]);
    public final transient Object[] d;
    public final transient int e;

    public fr40(int i, Object[] objArr) {
        this.d = objArr;
        this.e = i;
    }

    @Override // defpackage.tl40, defpackage.zj40
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.d;
        int i = this.e;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.zj40
    public final int f() {
        return this.e;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uhj.V(i, this.e);
        Object obj = this.d[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.zj40
    public final int k() {
        return 0;
    }

    @Override // defpackage.zj40
    public final boolean n() {
        return false;
    }

    @Override // defpackage.zj40
    public final Object[] p() {
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
