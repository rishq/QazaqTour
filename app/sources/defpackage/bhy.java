package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bhy implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ v48 d;

    public /* synthetic */ bhy(Function1 function1, v48 v48Var, byte b) {
        this.b = b;
        this.c = function1;
        this.d = v48Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ilo iloVar;
        smo smoVar;
        byte b = this.b;
        v48 v48Var = this.d;
        Function1 function1 = this.c;
        ((Boolean) obj).booleanValue();
        switch (b) {
            case 0:
                if (v48Var != null) {
                    if (v48Var instanceof r48) {
                        iloVar = new ilo(rmo.Precipitation);
                    } else if (v48Var instanceof u48) {
                        iloVar = new ilo(rmo.Temperature);
                    }
                    function1.invoke(iloVar);
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                if (v48Var != null) {
                    if (v48Var instanceof r48) {
                        smoVar = new smo(rmo.Precipitation);
                    } else if (v48Var instanceof u48) {
                        smoVar = new smo(rmo.Temperature);
                    }
                    function1.invoke(smoVar);
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }
}
