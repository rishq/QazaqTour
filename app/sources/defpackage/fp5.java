package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fp5 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ hqw d;

    public /* synthetic */ fp5(Function1 function1, hqw hqwVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = hqwVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        Function1 function1 = this.c;
        hqw hqwVar = this.d;
        switch (b) {
            case 0:
                gp5 gp5Var = (gp5) mri.F((tfg) obj);
                if (gp5Var != null) {
                    function1.invoke(gp5Var);
                    hqwVar.h(gp5Var.d);
                }
                break;
            default:
                float fFloatValue = ((Number) obj).floatValue();
                if (!Float.isNaN(fFloatValue)) {
                    int iG = hqwVar.g() - gmk.b(fFloatValue);
                    if (iG < 0) {
                        iG = 0;
                    }
                    function1.invoke(new Integer(iG));
                }
                break;
        }
        return Unit.a;
    }
}
