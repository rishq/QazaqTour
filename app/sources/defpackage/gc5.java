package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gc5 extends ic5 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ kc5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc5(kc5 kc5Var, byte b) {
        super(kc5Var);
        this.g = b;
        this.h = kc5Var;
    }

    @Override // defpackage.ic5
    public final Object a(int i) {
        byte b = this.g;
        kc5 kc5Var = this.h;
        switch (b) {
            case 0:
                return kc5Var.l()[i];
            case 1:
                return new jc5(kc5Var, i);
            default:
                return kc5Var.m()[i];
        }
    }
}
