package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class voj extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ uhl i;
    public final /* synthetic */ uhl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ voj(uhl uhlVar, uhl uhlVar2, byte b) {
        super(0);
        this.h = b;
        this.i = uhlVar;
        this.j = uhlVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        uhl uhlVar = this.j;
        uhl uhlVar2 = this.i;
        switch (b) {
            case 0:
                Boolean bool = Boolean.FALSE;
                uhlVar2.setValue(bool);
                uhlVar.setValue(bool);
                break;
            case 1:
                uhlVar2.setValue(Boolean.TRUE);
                uhlVar.setValue(Boolean.FALSE);
                break;
            case 2:
                Boolean bool2 = Boolean.FALSE;
                uhlVar2.setValue(bool2);
                uhlVar.setValue(bool2);
                break;
            default:
                uhlVar2.setValue(Boolean.TRUE);
                uhlVar.setValue(Boolean.FALSE);
                break;
        }
        return Unit.a;
    }
}
