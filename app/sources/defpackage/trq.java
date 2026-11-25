package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class trq extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ vrq i;
    public final /* synthetic */ bsq j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ trq(vrq vrqVar, bsq bsqVar, int i, byte b) {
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
                vrqVar.E(bsqVar, rk5Var, i | 1);
                break;
            case 1:
                vrqVar.F(bsqVar, rk5Var, i | 1);
                break;
            case 2:
                vrqVar.G(bsqVar, rk5Var, i | 1);
                break;
            case 3:
                vrqVar.H(bsqVar, rk5Var, i | 1);
                break;
            case 4:
                vrqVar.I(bsqVar, rk5Var, i | 1);
                break;
            case 5:
                vrqVar.J(bsqVar, rk5Var, i | 1);
                break;
            case 6:
                vrqVar.K(bsqVar, rk5Var, i | 1);
                break;
            case 7:
                vrqVar.L(bsqVar, rk5Var, i | 1);
                break;
            case 8:
                vrqVar.M(bsqVar, rk5Var, i | 1);
                break;
            case 9:
                vrqVar.N(bsqVar, rk5Var, i | 1);
                break;
            case 10:
                vrqVar.O(bsqVar, rk5Var, i | 1);
                break;
            case 11:
                vrqVar.P(bsqVar, rk5Var, i | 1);
                break;
            case 12:
                vrqVar.Q(bsqVar, rk5Var, i | 1);
                break;
            case 13:
                vrqVar.R(bsqVar, rk5Var, i | 1);
                break;
            case 14:
                vrqVar.S(bsqVar, rk5Var, i | 1);
                break;
            case 15:
                vrqVar.T(bsqVar, rk5Var, i | 1);
                break;
            case 16:
                vrqVar.U(bsqVar, rk5Var, i | 1);
                break;
            case 17:
                vrqVar.V(bsqVar, rk5Var, i | 1);
                break;
            case 18:
                vrqVar.W(bsqVar, rk5Var, i | 1);
                break;
            case 19:
                vrqVar.X(bsqVar, rk5Var, i | 1);
                break;
            case 20:
                vrqVar.Y(bsqVar, rk5Var, i | 1);
                break;
            case 21:
                vrqVar.Z(bsqVar, rk5Var, i | 1);
                break;
            case 22:
                vrqVar.a0(bsqVar, rk5Var, i | 1);
                break;
            case 23:
                vrqVar.b0(bsqVar, rk5Var, i | 1);
                break;
            case 24:
                vrqVar.c0(bsqVar, rk5Var, i | 1);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vrqVar.d0(bsqVar, rk5Var, i | 1);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vrqVar.e0(bsqVar, rk5Var, i | 1);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vrqVar.f0(bsqVar, rk5Var, i | 1);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vrqVar.g0(bsqVar, rk5Var, i | 1);
                break;
            default:
                vrqVar.h0(bsqVar, rk5Var, i | 1);
                break;
        }
        return Unit.a;
    }
}
