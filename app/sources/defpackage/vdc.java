package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vdc implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j39 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ vdc(j39 j39Var, Function1 function1, byte b) {
        this.b = b;
        this.c = j39Var;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.d;
        j39 j39Var = this.c;
        guh guhVar = (guh) obj;
        switch (b) {
            case 0:
                guhVar.getClass();
                function1.invoke(new fp9(j39Var.p0((int) (guhVar.g() & 4294967295L))));
                break;
            default:
                guhVar.getClass();
                function1.invoke(new fp9(j39Var.p0((int) (guhVar.g() & 4294967295L))));
                break;
        }
        return Unit.a;
    }
}
