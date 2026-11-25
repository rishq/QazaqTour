package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yy40 implements sl60 {
    public final /* synthetic */ byte a;
    public final ne20 b;

    public /* synthetic */ yy40(ne20 ne20Var, byte b) {
        this.a = b;
        this.b = ne20Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        ne20 ne20Var = this.b;
        switch (b) {
            case 0:
                u250 u250Var = (u250) ne20Var.d;
                return u250Var != null ? new i450(u250Var, qp40.g) : new i450(new xy40(), qp40.g);
            default:
                return (u250) ne20Var.d;
        }
    }
}
