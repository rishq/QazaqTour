package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t18 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dor b;

    public /* synthetic */ t18(dor dorVar, byte b) {
        this.a = b;
        this.b = dorVar;
    }

    public final kgt a(Long l) {
        byte b = this.a;
        dor dorVar = this.b;
        switch (b) {
            case 0:
                e08 e08Var = (e08) dorVar;
                w18 w18Var = (w18) e08Var.d;
                return new kgt((eit) w18Var.t.get(), l, (xst) e08Var.b.tb.get(), (shs) w18Var.u.get());
            default:
                k28 k28Var = (k28) dorVar;
                hy7 hy7Var = (hy7) k28Var.d;
                return new kgt((eit) hy7Var.l.get(), l, (xst) k28Var.b.tb.get(), (shs) hy7Var.m.get());
        }
    }
}
