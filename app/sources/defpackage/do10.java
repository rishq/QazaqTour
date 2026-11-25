package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class do10 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ do10(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(mo10.a);
                break;
            case 1:
                function1.invoke(te20.a);
                break;
            case 2:
                function1.invoke(se20.a);
                break;
            case 3:
                function1.invoke(re20.a);
                break;
            case 4:
                function1.invoke(qe20.a);
                break;
            case 5:
                function1.invoke(ue20.a);
                break;
            case 6:
                function1.invoke(new smo(rmo.Reviews));
                break;
            case 7:
                function1.invoke(dmo.a);
                break;
            default:
                function1.invoke(cmo.a);
                break;
        }
        return Unit.a;
    }
}
