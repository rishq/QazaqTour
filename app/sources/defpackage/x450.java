package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x450 implements sl60 {
    public final /* synthetic */ byte a;
    public final m330 b;

    public /* synthetic */ x450(m330 m330Var, byte b) {
        this.a = b;
        this.b = m330Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        m330 m330Var = this.b;
        switch (b) {
            case 0:
                gt40 gt40Var = (gt40) m330Var.d;
                if (gt40Var == null) {
                    return null;
                }
                return gt40Var.u();
            case 1:
                gt40 gt40Var2 = (gt40) m330Var.d;
                if (gt40Var2 != null) {
                    return gt40Var2.u();
                }
                return null;
            default:
                return (gt40) m330Var.d;
        }
    }
}
