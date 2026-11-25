package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ld20 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ nd20 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ld20(nd20 nd20Var, byte b) {
        super(1);
        this.h = b;
        this.i = nd20Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        nd20 nd20Var = this.i;
        switch (b) {
            case 0:
                nd20Var.c = true;
                nd20Var.e.invoke();
                return Unit.a;
            default:
                yr9 yr9Var = (yr9) obj;
                x7f x7fVar = nd20Var.b;
                float f = nd20Var.j;
                float f2 = nd20Var.k;
                rt60 rt60VarB0 = yr9Var.B0();
                long jO = rt60VarB0.o();
                rt60VarB0.k().q();
                try {
                    ((s0f) rt60VarB0.b).A(f, f2, 0L);
                    x7fVar.a(yr9Var);
                    return Unit.a;
                } finally {
                    u.D(rt60VarB0, jO);
                }
        }
    }
}
