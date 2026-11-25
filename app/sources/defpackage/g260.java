package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g260 extends o160 {
    public static final g260 f = new g260(0, new Object[0]);
    public final transient Object[] d;
    public final transient int e;

    public g260(int i, Object[] objArr) {
        this.d = objArr;
        this.e = i;
    }

    @Override // defpackage.o160, defpackage.j160
    public final int d(int i, Object[] objArr) {
        Object[] objArr2 = this.d;
        int i2 = this.e;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.j160
    public final int f() {
        return this.e;
    }

    @Override // java.util.List
    public final Object get(int i) {
        oz50.a(i, this.e);
        Object obj = this.d[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.j160
    public final int k() {
        return 0;
    }

    @Override // defpackage.j160
    public final boolean p() {
        return false;
    }

    @Override // defpackage.j160
    public final Object[] q() {
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
