package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class m15 extends n15 {
    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        for (int i = 0; i < this.b; i++) {
            if (((jwa) this.a.get(i)).a(d0aVar, d0aVar2)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return hdx.f(", ", this.a);
    }
}
