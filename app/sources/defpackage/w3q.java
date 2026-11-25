package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w3q implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ o4q d;

    public /* synthetic */ w3q(Function1 function1, o4q o4qVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = o4qVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        o4q o4qVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(Long.valueOf(o4qVar.a));
                break;
            case 1:
                function1.invoke(Long.valueOf(o4qVar.a));
                break;
            default:
                function1.invoke(Long.valueOf(o4qVar.a));
                break;
        }
        return Unit.a;
    }
}
