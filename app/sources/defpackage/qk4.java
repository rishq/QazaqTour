package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qk4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ int d;

    public /* synthetic */ qk4(int i, int i2, o7l o7lVar) {
        this.b = (byte) 8;
        this.c = o7lVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        o7l o7lVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                dl5.e(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 1:
                num.getClass();
                eg4.g(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 2:
                num.getClass();
                si3.g(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 3:
                num.getClass();
                doj.o(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 4:
                num.getClass();
                p510.y(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 5:
                num.getClass();
                tb20.v(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 6:
                num.getClass();
                rzi.d(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 7:
                num.getClass();
                gfj.n(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 8:
                num.getClass();
                zfj.m(i, p45.i0(1), rk5Var, o7lVar);
                break;
            case 9:
                num.getClass();
                rzi.f(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 10:
                num.intValue();
                egj.D(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 11:
                num.getClass();
                egj.I(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 12:
                num.getClass();
                egj.i(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            case 13:
                num.getClass();
                fti.i(o7lVar, rk5Var, p45.i0(i | 1));
                break;
            default:
                num.getClass();
                iaj.M(o7lVar, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ qk4(o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = o7lVar;
        this.d = i;
    }
}
