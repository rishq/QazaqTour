package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class crk implements q96 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kt9 c;
    public final /* synthetic */ yzi d;
    public final /* synthetic */ jqk e;

    public /* synthetic */ crk(kt9 kt9Var, yzi yziVar, jqk jqkVar, byte b) {
        this.b = b;
        this.c = kt9Var;
        this.d = yziVar;
        this.e = jqkVar;
    }

    @Override // defpackage.q96
    public final void accept(Object obj) {
        byte b = this.b;
        jqk jqkVar = this.e;
        yzi yziVar = this.d;
        kt9 kt9Var = this.c;
        erk erkVar = (erk) obj;
        switch (b) {
            case 0:
                erkVar.m(kt9Var.a, kt9Var.b, yziVar, jqkVar);
                break;
            default:
                erkVar.j(kt9Var.a, kt9Var.b, yziVar, jqkVar);
                break;
        }
    }
}
