package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bpm implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ bpm(Function0 function0, byte b) {
        this.b = b;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.c(((Number) function0.invoke()).floatValue());
                break;
            default:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                rdtVar2.c(((Number) function0.invoke()).floatValue());
                break;
        }
        return Unit.a;
    }
}
