package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class bg8 implements lzq {
    public final /* synthetic */ byte b;
    public final String c;

    public /* synthetic */ bg8(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // defpackage.lzq
    public final String getName() {
        byte b = this.b;
        return this.c;
    }
}
