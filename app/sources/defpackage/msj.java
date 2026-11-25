package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class msj implements add {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ uhl d;

    public msj(psj psjVar, uhl uhlVar, uhl uhlVar2) {
        this.c = uhlVar;
        this.d = uhlVar2;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        uhl uhlVar = this.d;
        boolean z = false;
        uhl uhlVar2 = this.c;
        switch (b) {
            case 0:
                uhlVar2.setValue(Float.valueOf(-((Number) obj).floatValue()));
                double dAbs = Math.abs(((Number) uhlVar2.getValue()).floatValue());
                if (dAbs < 359.0d && dAbs > 1.0d) {
                    z = true;
                }
                uhlVar.setValue(Boolean.valueOf(z));
                break;
            default:
                f7w f7wVar = (f7w) obj;
                z = f7wVar == ((f7w) uhlVar2.getValue());
                uhlVar2.setValue(null);
                if (!z) {
                    ((Function1) uhlVar.getValue()).invoke(f7wVar);
                }
                break;
        }
        return Unit.a;
    }

    public msj(uhl uhlVar, uhl uhlVar2) {
        this.c = uhlVar;
        this.d = uhlVar2;
    }
}
