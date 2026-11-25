package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gjj implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ aky c;

    public /* synthetic */ gjj(aky akyVar, byte b) {
        this.b = b;
        this.c = akyVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        aky akyVar = this.c;
        switch (b) {
            case 0:
                akyVar.a(((z1o) obj).a, e3o.o);
                break;
            case 1:
                ssq ssqVar = (ssq) obj;
                akyVar.d(a930.N(ssqVar, false));
                ssqVar.a();
                break;
            default:
                ssq ssqVar2 = (ssq) obj;
                akyVar.d(a930.N(ssqVar2, false));
                ssqVar2.a();
                break;
        }
        return Unit.a;
    }
}
