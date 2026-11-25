package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cqs extends sfg {
    public static final cqs f = new cqs(0, new Object[0]);
    public final transient Object[] d;
    public final transient int e;

    public cqs(int i, Object[] objArr) {
        this.d = objArr;
        this.e = i;
    }

    @Override // defpackage.sfg, defpackage.jfg
    public final int f(int i, Object[] objArr) {
        Object[] objArr2 = this.d;
        int i2 = this.e;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ln1.z(i, this.e);
        Object obj = this.d[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.jfg
    public final Object[] k() {
        return this.d;
    }

    @Override // defpackage.jfg
    public final int l() {
        return this.e;
    }

    @Override // defpackage.jfg
    public final int n() {
        return 0;
    }

    @Override // defpackage.jfg
    public final boolean p() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }

    @Override // defpackage.sfg, defpackage.jfg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
