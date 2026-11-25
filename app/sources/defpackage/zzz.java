package defpackage;

import com.qazaqtour.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ h000 c;

    public /* synthetic */ zzz(h000 h000Var, byte b) {
        this.b = b;
        this.c = h000Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        byte b = this.b;
        h000 h000Var = this.c;
        switch (b) {
            case 0:
                h000Var.l.D6();
                break;
            case 1:
                h000Var.x.C6();
                break;
            case 2:
                imz imzVar = h000Var.y;
                b6x b6xVar = imzVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((jlz) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value, jlz.c(imzVar.U4(), null, false, null, 5)));
                break;
            default:
                h000Var.A.E6(iz4.j(Tooltip.TrailDetail.SendToGarmin.INSTANCE, Tooltip.TrailDetail.SendToCoros.INSTANCE, Tooltip.TrailDetail.HikeTogetherGtm.INSTANCE));
                break;
        }
        return Unit.a;
    }
}
