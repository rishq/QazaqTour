package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u9e implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ m1i c;
    public final /* synthetic */ i8e d;
    public final /* synthetic */ gh5 e;
    public final /* synthetic */ gh5 f;
    public final /* synthetic */ float g;
    public final /* synthetic */ Function1 h;

    public /* synthetic */ u9e(m1i m1iVar, i8e i8eVar, gh5 gh5Var, gh5 gh5Var2, float f, Function1 function1, int i, byte b) {
        this.b = b;
        this.c = m1iVar;
        this.d = i8eVar;
        this.e = gh5Var;
        this.f = gh5Var2;
        this.g = f;
        this.h = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(3465);
                u8o.i(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(3465);
                u8o.d(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }
}
