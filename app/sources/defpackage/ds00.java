package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ds00 extends as00 {
    public final kz4 e;

    public ds00(kz4 kz4Var) {
        this.e = kz4Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.d;
        this.d = i + 2;
        Object[] objArr = this.b;
        return new sgl(this.e, objArr[i], objArr[i + 1]);
    }
}
