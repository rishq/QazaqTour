package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fsq extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ hsq i;
    public final /* synthetic */ dsq j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fsq(hsq hsqVar, dsq dsqVar, int i, byte b) {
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
                hsqVar.a(dsqVar, rk5Var, 9);
                break;
            case 1:
                hsqVar.b(dsqVar, rk5Var, 9);
                break;
            case 2:
                hsqVar.c(dsqVar, rk5Var, 9);
                break;
            case 3:
                hsqVar.d(dsqVar, rk5Var, 9);
                break;
            case 4:
                hsqVar.e(dsqVar, rk5Var, 9);
                break;
            case 5:
                hsqVar.f(dsqVar, rk5Var, 9);
                break;
            case 6:
                hsqVar.g(dsqVar, rk5Var, 9);
                break;
            case 7:
                hsqVar.h(dsqVar, rk5Var, 9);
                break;
            case 8:
                hsqVar.i(dsqVar, rk5Var, 9);
                break;
            case 9:
                hsqVar.j(dsqVar, rk5Var, 9);
                break;
            case 10:
                hsqVar.k(dsqVar, rk5Var, 9);
                break;
            case 11:
                hsqVar.l(dsqVar, rk5Var, 9);
                break;
            case 12:
                hsqVar.m(dsqVar, rk5Var, 9);
                break;
            case 13:
                hsqVar.n(dsqVar, rk5Var, 9);
                break;
            case 14:
                hsqVar.o(dsqVar, rk5Var, 9);
                break;
            case 15:
                hsqVar.p(dsqVar, rk5Var, 9);
                break;
            case 16:
                hsqVar.q(dsqVar, rk5Var, 9);
                break;
            case 17:
                hsqVar.r(dsqVar, rk5Var, 9);
                break;
            case 18:
                hsqVar.s(dsqVar, rk5Var, 9);
                break;
            case 19:
                hsqVar.t(dsqVar, rk5Var, 9);
                break;
            case 20:
                hsqVar.u(dsqVar, rk5Var, 9);
                break;
            case 21:
                hsqVar.v(dsqVar, rk5Var, 9);
                break;
            case 22:
                hsqVar.w(dsqVar, rk5Var, 9);
                break;
            case 23:
                hsqVar.x(dsqVar, rk5Var, 9);
                break;
            case 24:
                hsqVar.y(dsqVar, rk5Var, 9);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                hsqVar.z(dsqVar, rk5Var, 9);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                hsqVar.A(dsqVar, rk5Var, 9);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                hsqVar.B(dsqVar, rk5Var, 9);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                hsqVar.C(dsqVar, rk5Var, 9);
                break;
            default:
                hsqVar.D(dsqVar, rk5Var, 9);
                break;
        }
        return Unit.a;
    }
}
