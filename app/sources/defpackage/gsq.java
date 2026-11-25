package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gsq extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ hsq i;
    public final /* synthetic */ dsq j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gsq(hsq hsqVar, dsq dsqVar, int i, byte b) {
        super(2);
        this.h = b;
        this.i = hsqVar;
        this.j = dsqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        dsq dsqVar = this.j;
        hsq hsqVar = this.i;
        rk5 rk5Var = (rk5) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                hsqVar.E(dsqVar, rk5Var, 9);
                break;
            case 1:
                hsqVar.F(dsqVar, rk5Var, 9);
                break;
            case 2:
                hsqVar.G(dsqVar, rk5Var, 9);
                break;
            case 3:
                hsqVar.H(dsqVar, rk5Var, 9);
                break;
            case 4:
                hsqVar.I(dsqVar, rk5Var, 9);
                break;
            case 5:
                hsqVar.J(dsqVar, rk5Var, 9);
                break;
            case 6:
                hsqVar.K(dsqVar, rk5Var, 9);
                break;
            case 7:
                hsqVar.L(dsqVar, rk5Var, 9);
                break;
            default:
                hsqVar.M(dsqVar, rk5Var, 9);
                break;
        }
        return Unit.a;
    }
}
