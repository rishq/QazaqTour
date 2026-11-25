package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class az20 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ az20(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                function1.invoke(new smo(rmo.ConditionsGraph));
                break;
            default:
                String str = (String) obj;
                str.getClass();
                function1.invoke(str);
                break;
        }
        return Unit.a;
    }
}
