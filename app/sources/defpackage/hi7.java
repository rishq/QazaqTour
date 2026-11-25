package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hi7 implements Function2 {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ hi7(float f, cpy cpyVar, gh5 gh5Var, acb acbVar, vi7 vi7Var, int i) {
        this.c = f;
        this.f = cpyVar;
        this.g = gh5Var;
        this.h = acbVar;
        this.d = vi7Var;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.d;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                cm60.j((ii7) obj6, (w5x) obj5, (lf7) obj4, this.c, (o7l) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                ((jy9) obj6).x(this.c, (wfx) obj5, (o7l) obj3, (hk9) obj4, (rk5) obj, iI1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                u2j.o(this.c, (cpy) obj6, (gh5) obj5, (acb) obj4, (vi7) obj3, (rk5) obj, iI2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                vzd.h((k3w) obj6, this.c, (Function1) obj5, (Function1) obj4, (gh5) obj3, (rk5) obj, iI3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ hi7(ii7 ii7Var, w5x w5xVar, lf7 lf7Var, float f, o7l o7lVar, int i) {
        this.f = ii7Var;
        this.g = w5xVar;
        this.h = lf7Var;
        this.c = f;
        this.d = o7lVar;
        this.e = i;
    }

    public /* synthetic */ hi7(jy9 jy9Var, float f, wfx wfxVar, o7l o7lVar, hk9 hk9Var, int i) {
        this.f = jy9Var;
        this.c = f;
        this.g = wfxVar;
        this.d = o7lVar;
        this.h = hk9Var;
        this.e = i;
    }

    public /* synthetic */ hi7(k3w k3wVar, float f, Function1 function1, Function1 function2, gh5 gh5Var, int i) {
        this.f = k3wVar;
        this.c = f;
        this.g = function1;
        this.h = function2;
        this.d = gh5Var;
        this.e = i;
    }
}
