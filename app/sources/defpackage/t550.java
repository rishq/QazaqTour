package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t550 implements sl60 {
    public final /* synthetic */ byte a;
    public final sf40 b;

    public /* synthetic */ t550(sf40 sf40Var, byte b) {
        this.a = b;
        this.b = sf40Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        sf40 sf40Var = this.b;
        switch (b) {
            case 0:
                return new q550(sf40Var.a());
            default:
                return new z850(sf40Var.a());
        }
    }
}
