package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r31 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ a41 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r31(a41 a41Var, byte b) {
        super(1);
        this.h = b;
        this.i = a41Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        a41 a41Var = this.i;
        switch (b) {
            case 0:
                ((omd) a41Var.getFocusOwner()).h(((sld) obj).a, false);
                return Unit.a;
            default:
                return new e81(a41Var, a41Var.getTextInputService(), (to6) obj);
        }
    }
}
