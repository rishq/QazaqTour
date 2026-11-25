package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class st implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ int e;

    public /* synthetic */ st(o7l o7lVar, Function0 function0, int i) {
        this.b = (byte) 26;
        this.d = o7lVar;
        this.c = function0;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        o7l o7lVar = this.d;
        Function0 function0 = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                uwm.b(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 1:
                j62.b(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 2:
                oy2.c(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 3:
                kf60.a(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 4:
                mwr.e(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 5:
                o2o.e(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 6:
                nie.c(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 7:
                nh60.h(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 8:
                uf30.k(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 9:
                o2o.g(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 10:
                doj.n(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 11:
                uf30.n(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 12:
                k4q.o(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 13:
                lwi.E(i, p45.i0(1), rk5Var, o7lVar, function0);
                break;
            case 14:
                fti.f(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 15:
                e9j.n(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 16:
                mcj.i(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 17:
                zfj.j(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 18:
                h1q.c(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 19:
                tor.e(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 20:
                lwi.t(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 21:
                tsi.p(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 22:
                qej.r(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 23:
                mbj.h(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case 24:
                chj.c(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                x9j.a(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                s9j.s(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                baj.c(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
            default:
                f6j.v(p45.i0(i | 1), rk5Var, o7lVar, function0);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ st(o7l o7lVar, Function0 function0, int i, int i2) {
        this.b = HttpConstants.CR;
        this.e = i;
        this.c = function0;
        this.d = o7lVar;
    }

    public /* synthetic */ st(Function0 function0, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = function0;
        this.d = o7lVar;
        this.e = i;
    }
}
