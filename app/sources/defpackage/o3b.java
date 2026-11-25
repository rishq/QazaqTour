package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o3b implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ yhz d;

    public /* synthetic */ o3b(Function2 function2, yhz yhzVar, byte b) {
        this.b = b;
        this.c = function2;
        this.d = yhzVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        yhz yhzVar = this.d;
        Function2 function2 = this.c;
        switch (b) {
            case 0:
                function2.invoke(new v30(yhzVar.a), Long.valueOf(yhzVar.i));
                break;
            case 1:
                function2.invoke(new v30(yhzVar.a), Long.valueOf(yhzVar.i));
                break;
            default:
                function2.invoke(new v30(yhzVar.a), Long.valueOf(yhzVar.i));
                break;
        }
        return Unit.a;
    }
}
