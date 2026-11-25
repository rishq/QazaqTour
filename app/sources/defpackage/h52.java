package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h52 extends hig {
    public final /* synthetic */ byte e = 0;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h52(o52 o52Var) {
        super(o52Var.d);
        this.f = o52Var;
    }

    @Override // defpackage.hig
    public final Object a(int i) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                return ((j52) obj).l(i);
            default:
                return ((o52) obj).c[i];
        }
    }

    @Override // defpackage.hig
    public final void b(int i) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                ((j52) obj).j(i);
                break;
            default:
                ((o52) obj).d(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h52(j52 j52Var) {
        super(j52Var.d);
        this.f = j52Var;
    }
}
