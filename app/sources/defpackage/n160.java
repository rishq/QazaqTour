package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n160 extends o160 {
    public final transient int d;
    public final transient int e;
    public final /* synthetic */ o160 f;

    public n160(o160 o160Var, int i, int i2) {
        this.f = o160Var;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.j160
    public final int f() {
        return this.f.k() + this.d + this.e;
    }

    @Override // java.util.List
    public final Object get(int i) {
        oz50.a(i, this.e);
        return this.f.get(i + this.d);
    }

    @Override // defpackage.j160
    public final int k() {
        return this.f.k() + this.d;
    }

    @Override // defpackage.j160
    public final Object[] q() {
        return this.f.q();
    }

    @Override // defpackage.o160, java.util.List
    /* JADX INFO: renamed from: r */
    public final o160 subList(int i, int i2) {
        oz50.n(i, i2, this.e);
        int i3 = this.d;
        return this.f.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.e;
    }
}
