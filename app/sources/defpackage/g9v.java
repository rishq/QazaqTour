package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g9v implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ w9v d;

    public /* synthetic */ g9v(Function1 function1, w9v w9vVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = w9vVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        w9v w9vVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(w9vVar);
                break;
            case 1:
                function1.invoke(w9vVar);
                break;
            default:
                function1.invoke(w9vVar.b().k);
                break;
        }
        return Unit.a;
    }
}
