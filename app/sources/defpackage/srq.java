package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class srq extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ vrq i;
    public final /* synthetic */ bsq j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ srq(vrq vrqVar, bsq bsqVar, int i, byte b) {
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
                vrqVar.a(bsqVar, rk5Var, i | 1);
                break;
            case 1:
                vrqVar.b(bsqVar, rk5Var, i | 1);
                break;
            case 2:
                vrqVar.c(bsqVar, rk5Var, i | 1);
                break;
            case 3:
                vrqVar.d(bsqVar, rk5Var, i | 1);
                break;
            case 4:
                vrqVar.e(bsqVar, rk5Var, i | 1);
                break;
            case 5:
                vrqVar.f(bsqVar, rk5Var, i | 1);
                break;
            case 6:
                vrqVar.g(bsqVar, rk5Var, i | 1);
                break;
            case 7:
                vrqVar.h(bsqVar, rk5Var, i | 1);
                break;
            case 8:
                vrqVar.i(bsqVar, rk5Var, i | 1);
                break;
            case 9:
                vrqVar.j(bsqVar, rk5Var, i | 1);
                break;
            case 10:
                vrqVar.k(bsqVar, rk5Var, i | 1);
                break;
            case 11:
                vrqVar.l(bsqVar, rk5Var, i | 1);
                break;
            case 12:
                vrqVar.m(bsqVar, rk5Var, i | 1);
                break;
            case 13:
                vrqVar.n(bsqVar, rk5Var, i | 1);
                break;
            case 14:
                vrqVar.o(bsqVar, rk5Var, i | 1);
                break;
            case 15:
                vrqVar.p(bsqVar, rk5Var, i | 1);
                break;
            case 16:
                vrqVar.q(bsqVar, rk5Var, i | 1);
                break;
            case 17:
                vrqVar.r(bsqVar, rk5Var, i | 1);
                break;
            case 18:
                vrqVar.s(bsqVar, rk5Var, i | 1);
                break;
            case 19:
                vrqVar.t(bsqVar, rk5Var, i | 1);
                break;
            case 20:
                vrqVar.u(bsqVar, rk5Var, i | 1);
                break;
            case 21:
                vrqVar.v(bsqVar, rk5Var, i | 1);
                break;
            case 22:
                vrqVar.w(bsqVar, rk5Var, i | 1);
                break;
            case 23:
                vrqVar.x(bsqVar, rk5Var, i | 1);
                break;
            case 24:
                vrqVar.y(bsqVar, rk5Var, i | 1);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vrqVar.z(bsqVar, rk5Var, i | 1);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vrqVar.A(bsqVar, rk5Var, i | 1);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vrqVar.B(bsqVar, rk5Var, i | 1);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vrqVar.C(bsqVar, rk5Var, i | 1);
                break;
            default:
                vrqVar.D(bsqVar, rk5Var, i | 1);
                break;
        }
        return Unit.a;
    }
}
