package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pah extends n3 {
    public final w8h f;
    public final int g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pah(u8h u8hVar, w8h w8hVar) {
        super(u8hVar, null);
        u8hVar.getClass();
        this.f = w8hVar;
        this.g = w8hVar.b.size();
        this.h = -1;
    }

    @Override // defpackage.n3
    public final k9h H(String str) {
        str.getClass();
        return this.f.get(Integer.parseInt(str));
    }

    @Override // defpackage.n3
    public final String T(emv emvVar, int i) {
        emvVar.getClass();
        return String.valueOf(i);
    }

    @Override // defpackage.n3
    public final k9h V() {
        return this.f;
    }

    @Override // defpackage.zk5
    public final int y(emv emvVar) {
        emvVar.getClass();
        int i = this.h;
        if (i >= this.g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.h = i2;
        return i2;
    }
}
