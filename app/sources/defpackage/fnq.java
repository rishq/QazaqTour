package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fnq implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ foq d;

    public /* synthetic */ fnq(Function1 function1, foq foqVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = foqVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        foq foqVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(Boolean.valueOf(((eoq) foqVar).a()));
                break;
            case 1:
                function1.invoke(Boolean.valueOf(((eoq) foqVar).a()));
                break;
            case 2:
                function1.invoke(Boolean.valueOf(((eoq) foqVar).a()));
                break;
            default:
                function1.invoke(Boolean.valueOf(((eoq) foqVar).a()));
                break;
        }
        return Unit.a;
    }
}
