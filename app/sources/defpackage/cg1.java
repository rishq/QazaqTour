package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cg1 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ cg1(Function0 function0, uhl uhlVar, byte b) {
        this.b = b;
        this.c = function0;
        this.d = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.d;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                ((lrq) obj).getClass();
                Boolean bool = Boolean.TRUE;
                uhlVar.setValue(bool);
                function0.invoke();
                return bool;
            case 1:
                ((gj9) obj).getClass();
                return new wx2(function0, uhlVar, (byte) 4);
            case 2:
                ((guh) obj).getClass();
                if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.TRUE);
                    function0.invoke();
                }
                return Unit.a;
            case 3:
                smx smxVar = (smx) obj;
                smxVar.getClass();
                uhlVar.setValue(smxVar);
                function0.invoke();
                return Unit.a;
            case 4:
                nnx nnxVar = (nnx) obj;
                nnxVar.getClass();
                uhlVar.setValue(nnxVar);
                function0.invoke();
                return Unit.a;
            default:
                b030 b030Var = (b030) obj;
                b030Var.getClass();
                if (u2j.H(b030Var)) {
                    if ((b030Var instanceof yz20) || (b030Var instanceof a030)) {
                        uhlVar.setValue(Boolean.TRUE);
                    } else {
                        function0.invoke();
                    }
                }
                return Unit.a;
        }
    }
}
