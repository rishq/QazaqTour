package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class urq extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ vrq i;
    public final /* synthetic */ bsq j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ urq(vrq vrqVar, bsq bsqVar, int i, byte b) {
        super(2);
        this.h = b;
        this.i = vrqVar;
        this.j = bsqVar;
        this.k = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.k;
        bsq bsqVar = this.j;
        vrq vrqVar = this.i;
        rk5 rk5Var = (rk5) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                vrqVar.i0(bsqVar, rk5Var, i | 1);
                break;
            case 1:
                vrqVar.j0(bsqVar, rk5Var, i | 1);
                break;
            case 2:
                vrqVar.k0(bsqVar, rk5Var, i | 1);
                break;
            case 3:
                vrqVar.l0(bsqVar, rk5Var, i | 1);
                break;
            case 4:
                vrqVar.m0(bsqVar, rk5Var, i | 1);
                break;
            case 5:
                vrqVar.n0(bsqVar, rk5Var, i | 1);
                break;
            case 6:
                vrqVar.o0(bsqVar, rk5Var, i | 1);
                break;
            case 7:
                vrqVar.p0(bsqVar, rk5Var, i | 1);
                break;
            case 8:
                vrqVar.q0(bsqVar, rk5Var, i | 1);
                break;
            case 9:
                vrqVar.r0(bsqVar, rk5Var, i | 1);
                break;
            case 10:
                vrqVar.s0(bsqVar, rk5Var, i | 1);
                break;
            case 11:
                vrqVar.t0(bsqVar, rk5Var, i | 1);
                break;
            case 12:
                vrqVar.u0(bsqVar, rk5Var, i | 1);
                break;
            case 13:
                vrqVar.v0(bsqVar, rk5Var, i | 1);
                break;
            case 14:
                vrqVar.w0(bsqVar, rk5Var, i | 1);
                break;
            case 15:
                vrqVar.x0(bsqVar, rk5Var, i | 1);
                break;
            default:
                vrqVar.y0(bsqVar, rk5Var, i | 1);
                break;
        }
        return Unit.a;
    }
}
