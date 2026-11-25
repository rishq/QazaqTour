package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bb50 implements sl60 {
    public final /* synthetic */ byte a;
    public final tl60 b;

    public /* synthetic */ bb50(tl60 tl60Var, byte b) {
        this.a = b;
        this.b = tl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        tl60 tl60Var = this.b;
        switch (b) {
            case 0:
                return new qvy((zf40) tl60Var.a, (byte) 22);
            default:
                return new w030((iv40) tl60Var.a, (byte) 17);
        }
    }
}
