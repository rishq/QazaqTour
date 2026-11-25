package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k260 extends o160 {
    public final transient Object[] d;
    public final transient boolean e;
    public final transient int f;

    /* JADX WARN: Multi-variable type inference failed */
    public k260(int i, int i2, Object[] objArr) {
        this.d = objArr;
        this.e = i;
        this.f = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        oz50.a(i, this.f);
        Object obj = this.d[i + i + (this.e ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.j160
    public final boolean p() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f;
    }
}
