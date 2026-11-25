package defpackage;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xkh extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ uhl i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xkh(uhl uhlVar, byte b) {
        super(1);
        this.h = b;
        this.i = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        uhl uhlVar = this.i;
        switch (b) {
            case 0:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                uhlVar.setValue(new Rect(0, 0, (int) (guhVar.g() >> 32), (int) (guhVar.g() & 4294967295L)));
                break;
            case 1:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                for (lpp lppVar : (Iterable) uhlVar.getValue()) {
                    rt60 rt60VarB0 = yr9Var.B0();
                    long jO = rt60VarB0.o();
                    rt60VarB0.k().q();
                    s0f s0fVar = (s0f) rt60VarB0.b;
                    float f = lppVar.f;
                    float f2 = lppVar.b;
                    float f3 = (lppVar.c / 2.0f) + lppVar.a;
                    s0fVar.z(hzg.b(f3, (lppVar.d / 2.0f) + f2), f);
                    s0fVar.A(lppVar.g, 1.0f, hzg.b(f3, f2));
                    coj.z(lppVar.h, yr9Var, lppVar);
                    rt60VarB0.k().i();
                    rt60VarB0.K(jO);
                }
                break;
            default:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                uhlVar.setValue(szr.k(guhVar2, true));
                break;
        }
        return Unit.a;
    }
}
