package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e97 extends v4e implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e97(uhl uhlVar, byte b) {
        super(0, hzg.class, "onDismissRequest", "OverflowMenu$onDismissRequest(Landroidx/compose/runtime/MutableState;)V", 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = uhlVar;
                super(0, hzg.class, "onDismissRequest", "OverflowMenu$onDismissRequest(Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            case 2:
                this.c = uhlVar;
                super(0, hzg.class, "onDismissRequest", "OverflowMenu$onDismissRequest(Landroidx/compose/runtime/MutableState;)V", 0);
                break;
            default:
                this.c = uhlVar;
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                uhlVar.setValue(Boolean.FALSE);
                break;
            case 1:
                uhlVar.setValue(Boolean.FALSE);
                break;
            default:
                uhlVar.setValue(Boolean.FALSE);
                break;
        }
        return Unit.a;
    }
}
