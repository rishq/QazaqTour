package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gqs extends sfg {
    public final transient Object[] d;
    public final transient boolean e;
    public final transient int f;

    /* JADX WARN: Multi-variable type inference failed */
    public gqs(int i, int i2, Object[] objArr) {
        this.d = objArr;
        this.e = i;
        this.f = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ln1.z(i, this.f);
        Object obj = this.d[(i * 2) + (this.e ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.jfg
    public final boolean p() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f;
    }

    @Override // defpackage.sfg, defpackage.jfg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
