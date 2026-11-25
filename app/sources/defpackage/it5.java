package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class it5 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ jt5 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ it5(jt5 jt5Var, byte b) {
        super(1);
        this.h = b;
        this.i = jt5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        jt5 jt5Var = this.i;
        switch (b) {
            case 0:
                es8 es8Var = (es8) obj;
                es8Var.getClass();
                jt5Var.u = es8Var.a();
                break;
            default:
                es8 es8Var2 = (es8) obj;
                es8Var2.getClass();
                jt5Var.u = es8Var2.a();
                break;
        }
        return Unit.a;
    }
}
