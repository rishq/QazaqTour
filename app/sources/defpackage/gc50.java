package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gc50 extends d0f {
    public final /* synthetic */ byte l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ oc50 o;

    public /* synthetic */ gc50(oc50 oc50Var, String str, String str2, byte b) {
        this.l = b;
        this.m = str;
        this.n = str2;
        this.o = oc50Var;
    }

    @Override // defpackage.d0f
    public final void N0(ryi ryiVar) {
        byte b = this.l;
        String str = this.n;
        oc50 oc50Var = this.o;
        switch (b) {
            case 0:
                oc50Var.h4(oc50.g4(ryiVar), str);
                break;
            case 1:
                oc50Var.h4(oc50.g4(ryiVar), str);
                break;
            default:
                oc50Var.h4(oc50.g4(ryiVar), str);
                break;
        }
    }

    @Override // defpackage.d0f
    public final /* bridge */ /* synthetic */ void O0(Object obj) {
        switch (this.l) {
            case 0:
                this.o.b4(this.m, this.n, (o640) obj);
                break;
            case 1:
                this.o.b4(this.m, this.n, (sn40) obj);
                break;
            default:
                this.o.b4(this.m, this.n, (co40) obj);
                break;
        }
    }
}
