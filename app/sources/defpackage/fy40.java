package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fy40 implements o250 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fy40(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.o250
    public final void i() {
        eu30 eu30VarA0;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((c250) obj).i();
                break;
            default:
                gt40 gt40Var = (gt40) obj;
                if (gt40Var != null && (eu30VarA0 = gt40Var.a0()) != null) {
                    eu30VarA0.n();
                    break;
                }
                break;
        }
    }
}
