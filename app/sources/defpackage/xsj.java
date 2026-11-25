package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xsj implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ xsj(Function2 function2, uhl uhlVar, byte b) {
        this.b = b;
        this.c = function2;
        this.d = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.d;
        Function2 function2 = this.c;
        tth tthVar = (tth) obj;
        switch (b) {
            case 0:
                tthVar.getClass();
                function2.invoke(tthVar, (List) uhlVar.getValue());
                break;
            default:
                tthVar.getClass();
                function2.invoke(tthVar, (List) uhlVar.getValue());
                break;
        }
        return Unit.a;
    }
}
