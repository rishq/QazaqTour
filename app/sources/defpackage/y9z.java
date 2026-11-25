package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class y9z implements x9z {
    public final boolean a;
    public final boolean b;

    public y9z(fgg fggVar) {
        fggVar.getClass();
        byte b = fggVar.b;
        this.a = (b & 1) != 0;
        this.b = (b & 2) != 0;
    }

    @Override // defpackage.x9z
    public final boolean a() {
        return this.a;
    }

    @Override // defpackage.x9z
    public final boolean b() {
        return this.b;
    }
}
