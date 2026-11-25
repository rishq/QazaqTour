package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jbx implements Function0 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ de30 d;

    public /* synthetic */ jbx(de30 de30Var, Function1 function1) {
        this.d = de30Var;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        de30 de30Var = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                if (de30Var != null) {
                    function1.invoke(new qd30(de30Var.c()));
                }
                break;
            default:
                function1.invoke(new qd30(de30Var.c()));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ jbx(Function1 function1, de30 de30Var) {
        this.c = function1;
        this.d = de30Var;
    }
}
