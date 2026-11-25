package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class mu implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ uhl e;

    public /* synthetic */ mu(Function2 function2, uhl uhlVar, uhl uhlVar2, byte b) {
        this.b = b;
        this.c = function2;
        this.d = uhlVar;
        this.e = uhlVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uhl uhlVar = this.e;
        uhl uhlVar2 = this.d;
        Function2 function2 = this.c;
        switch (b) {
            case 0:
                function2.invoke(uhlVar2.getValue(), uhlVar.getValue());
                break;
            case 1:
                function2.invoke(uhlVar2.getValue(), uhlVar.getValue());
                break;
            default:
                function2.invoke((String) uhlVar2.getValue(), (String) uhlVar.getValue());
                break;
        }
        return Unit.a;
    }
}
