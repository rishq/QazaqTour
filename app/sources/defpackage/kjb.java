package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kjb implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ekb c;

    public /* synthetic */ kjb(ekb ekbVar, byte b) {
        this.b = b;
        this.c = ekbVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ekb ekbVar = this.c;
        llw llwVar = (llw) obj;
        switch (b) {
            case 0:
                llwVar.getClass();
                ekbVar.h.b(gsv.B(llwVar));
                break;
            default:
                llwVar.getClass();
                ekbVar.h.b(gsv.B(llwVar));
                break;
        }
        return Unit.a;
    }
}
