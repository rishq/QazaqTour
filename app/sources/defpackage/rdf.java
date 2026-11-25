package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rdf implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ th3 d;

    public /* synthetic */ rdf(Function1 function1, th3 th3Var, byte b) {
        this.b = b;
        this.c = function1;
        this.d = th3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        th3 th3Var = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke((aef) obj);
                th3Var.b();
                break;
            default:
                tff tffVar = (tff) obj;
                tffVar.getClass();
                function1.invoke(tffVar);
                th3Var.b();
                break;
        }
        return Unit.a;
    }
}
