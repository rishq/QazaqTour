package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pn50 extends gn50 {
    public static final pn50 f = new pn50(0, new Object[0]);
    public final transient Object[] d;
    public final transient int e;

    public pn50(int i, Object[] objArr) {
        this.d = objArr;
        this.e = i;
    }

    @Override // defpackage.em50
    public final Object[] d() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ll50.b(i, this.e);
        Object obj = this.d[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.em50
    public final int k() {
        return this.e;
    }

    @Override // defpackage.em50
    public final boolean l() {
        return false;
    }

    @Override // defpackage.gn50, defpackage.em50
    public final int n(Object[] objArr) {
        Object[] objArr2 = this.d;
        int i = this.e;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
