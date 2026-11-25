package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ck7 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ uhl i;
    public final /* synthetic */ n86 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck7(uhl uhlVar, n86 n86Var, byte b) {
        super(0);
        this.h = b;
        this.i = uhlVar;
        this.j = n86Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        n86 n86Var = this.j;
        uhl uhlVar = this.i;
        switch (b) {
            case 0:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                n86Var.e = true;
                break;
            case 1:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                n86Var.e = true;
                break;
            case 2:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                n86Var.e = true;
                break;
            default:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                n86Var.e = true;
                break;
        }
        return Unit.a;
    }
}
