package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vlb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ olb d;

    public /* synthetic */ vlb(Function2 function2, olb olbVar, byte b) {
        this.b = b;
        this.c = function2;
        this.d = olbVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        olb olbVar = this.d;
        Function2 function2 = this.c;
        switch (b) {
            case 0:
                hlb hlbVar = (hlb) olbVar;
                function2.invoke(new q6p(hlbVar.a.a), Integer.valueOf(hlbVar.b));
                break;
            default:
                hlb hlbVar2 = (hlb) olbVar;
                function2.invoke(new q6p(hlbVar2.a.a), Integer.valueOf(hlbVar2.b));
                break;
        }
        return Unit.a;
    }
}
