package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class md5 implements gej {
    public final h4d a;

    public md5() {
        h4d h4dVar = new h4d();
        h4dVar.a = 128;
        this.a = h4dVar;
    }

    @Override // defpackage.ma2
    public final void a(int i) {
        uny.b("maxNumberOfAttributes must be non-negative", i >= 0);
        this.a.a = i;
    }
}
