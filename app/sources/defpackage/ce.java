package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ce implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vd20 c;

    public /* synthetic */ ce(vd20 vd20Var, byte b) {
        this.b = b;
        this.c = vd20Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        vd20 vd20Var = this.c;
        ud20 ud20Var = (ud20) obj;
        switch (b) {
            case 0:
                ud20Var.getClass();
                ((nqw) ud20Var.n).setValue(new cdx(vd20Var.a));
                ((nqw) ud20Var.q).setValue(new ujj(vd20Var.c));
                ((nqw) ud20Var.r).setValue(new ujj(vd20Var.d));
                break;
            case 1:
                ud20Var.getClass();
                ((nqw) ud20Var.n).setValue(new cdx(vd20Var.a));
                ((nqw) ud20Var.r).setValue(new ujj(vd20Var.d));
                break;
            case 2:
                ud20Var.getClass();
                ((nqw) ud20Var.n).setValue(new cdx(vd20Var.a));
                ((nqw) ud20Var.q).setValue(new ujj(vd20Var.c));
                ((nqw) ud20Var.r).setValue(new ujj(vd20Var.d));
                break;
            default:
                ud20Var.getClass();
                ((nqw) ud20Var.n).setValue(new cdx(vd20Var.a));
                ((nqw) ud20Var.q).setValue(new ujj(vd20Var.c));
                ((nqw) ud20Var.r).setValue(new ujj(vd20Var.d));
                break;
        }
        return Unit.a;
    }
}
