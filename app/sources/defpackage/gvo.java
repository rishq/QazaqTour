package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gvo implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ p8v c;
    public final /* synthetic */ sxo d;

    public /* synthetic */ gvo(p8v p8vVar, sxo sxoVar, byte b) {
        this.b = b;
        this.c = p8vVar;
        this.d = sxoVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        sxo sxoVar = this.d;
        p8v p8vVar = this.c;
        switch (b) {
            case 0:
                p8vVar.a(new l8v(sxoVar.a));
                break;
            default:
                p8vVar.a(new k8v(sxoVar.a, sxoVar.o));
                break;
        }
        return Unit.a;
    }
}
