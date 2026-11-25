package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dl40 extends tl40 {
    public final transient int d;
    public final transient int e;
    public final /* synthetic */ tl40 f;

    public dl40(tl40 tl40Var, int i, int i2) {
        this.f = tl40Var;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.zj40
    public final int f() {
        return this.f.k() + this.d + this.e;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uhj.V(i, this.e);
        return this.f.get(i + this.d);
    }

    @Override // defpackage.zj40
    public final int k() {
        return this.f.k() + this.d;
    }

    @Override // defpackage.zj40
    public final boolean n() {
        return true;
    }

    @Override // defpackage.zj40
    public final Object[] p() {
        return this.f.p();
    }

    @Override // defpackage.tl40, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final tl40 subList(int i, int i2) {
        uhj.Y(i, i2, this.e);
        int i3 = this.d;
        return this.f.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
