package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ug4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ ug4(int i, int i2, Function0 function0) {
        this.b = (byte) 8;
        this.d = i;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (this.b) {
            case 0:
                num.intValue();
                oy2.s(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 1:
                num.intValue();
                yqk.g(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 2:
                num.intValue();
                yqk.c(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 3:
                num.intValue();
                iym.q(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 4:
                num.intValue();
                khg.m(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 5:
                num.intValue();
                ta20.e(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 6:
                num.intValue();
                j61.c(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 7:
                num.getClass();
                syi.b(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 8:
                num.getClass();
                chj.z(this.d, this.c, rk5Var, p45.i0(1));
                break;
            case 9:
                num.intValue();
                z7j.f(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 10:
                num.intValue();
                c8j.d(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 11:
                num.intValue();
                egj.t(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 12:
                num.intValue();
                p2j.j(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 13:
                num.intValue();
                s7j.r(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 14:
                num.intValue();
                iaj.k(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 15:
                num.intValue();
                p2j.w(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 16:
                num.intValue();
                mcj.D(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            case 17:
                num.intValue();
                mcj.k(this.c, rk5Var, p45.i0(this.d | 1));
                break;
            default:
                num.intValue();
                pgj.y(this.c, rk5Var, p45.i0(this.d | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ug4(Function0 function0, int i) {
        this.b = (byte) 7;
        this.c = function0;
        this.d = i;
    }

    public /* synthetic */ ug4(Function0 function0, int i, byte b) {
        this.b = b;
        this.c = function0;
        this.d = i;
    }
}
