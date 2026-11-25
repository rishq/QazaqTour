package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p020 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ nhi d;
    public final /* synthetic */ int e;

    public /* synthetic */ p020(Function2 function2, nhi nhiVar, int i, byte b) {
        this.b = b;
        this.c = function2;
        this.d = nhiVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        int i = this.e;
        nhi nhiVar = this.d;
        Function2 function2 = this.c;
        switch (b) {
            case 0:
                function2.invoke(nhiVar, Integer.valueOf(i));
                break;
            case 1:
                function2.invoke(nhiVar, Integer.valueOf(i));
                break;
            default:
                function2.invoke(nhiVar, Integer.valueOf(i));
                break;
        }
        return Unit.a;
    }
}
