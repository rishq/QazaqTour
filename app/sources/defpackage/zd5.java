package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zd5 extends xd5 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ zd5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.xd5
    public final void j(oe5 oe5Var) {
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((xd5) obj2).i(new yd5(oe5Var, (xd5) obj, (byte) 0));
                break;
            case 1:
                ((xd5) obj2).i(new s39(this, oe5Var));
                break;
            default:
                yd5 yd5Var = new yd5(oe5Var, (x3e) obj, (byte) 4);
                oe5Var.c(yd5Var);
                ((ddw) obj2).j(yd5Var);
                break;
        }
    }
}
