package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class il10 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zks c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ il10(zks zksVar, Function1 function1, byte b) {
        this.b = b;
        this.c = zksVar;
        this.d = function1;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        Function1 function1 = this.d;
        zks zksVar = this.c;
        switch (b) {
            case 0:
                if (((Number) obj).intValue() > 0 && !zksVar.b) {
                    zksVar.b = true;
                    function1.invoke(i8l.a);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue() && !zksVar.b) {
                    zksVar.b = true;
                    function1.invoke(d8l.a);
                }
                break;
        }
        return Unit.a;
    }
}
