package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cm50 implements om50 {
    public final String a;
    public final int b;

    public cm50(String str, int i) {
        this.a = str;
        this.b = i;
    }

    @Override // defpackage.om50
    public final int b() {
        return 31;
    }

    @Override // defpackage.om50
    public final lpi g() {
        return ha50.e(new sk50(this.a, this.b, (byte) 1));
    }
}
