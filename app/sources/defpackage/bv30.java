package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bv30 extends yv30 {
    public final transient int d;
    public final transient int e;
    public final /* synthetic */ yv30 f;

    public bv30(yv30 yv30Var, int i, int i2) {
        this.f = yv30Var;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.yr30
    public final Object[] d() {
        return this.f.d();
    }

    @Override // defpackage.yr30
    public final int f() {
        return this.f.f() + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rp40.d(i, this.e);
        return this.f.get(i + this.d);
    }

    @Override // defpackage.yr30
    public final int k() {
        return this.f.f() + this.d + this.e;
    }

    @Override // defpackage.yv30, java.util.List
    /* JADX INFO: renamed from: p */
    public final yv30 subList(int i, int i2) {
        rp40.f(i, i2, this.e);
        int i3 = this.d;
        return this.f.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
