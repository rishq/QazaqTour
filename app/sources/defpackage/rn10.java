package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rn10 implements uj {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ rn10(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // defpackage.uj
    public final void a(Object obj) {
        byte b = this.b;
        Function1 function1 = this.c;
        qn10 qn10Var = (qn10) obj;
        switch (b) {
            case 0:
                qn10Var.getClass();
                function1.invoke(qn10Var);
                break;
            default:
                qn10Var.getClass();
                function1.invoke(qn10Var);
                break;
        }
    }
}
