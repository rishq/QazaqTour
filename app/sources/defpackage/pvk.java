package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pvk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xme c;

    public /* synthetic */ pvk(xme xmeVar, byte b) {
        this.b = b;
        this.c = xmeVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        xme xmeVar = this.c;
        switch (b) {
            case 0:
                sra sraVar = (sra) obj;
                sraVar.getClass();
                gh5 gh5Var = new gh5(true, -2128987750, new pqg(xmeVar, (byte) 7));
                x4h x4hVar = x4h.z;
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                sraVar.a(tos.a.b(yvk.class), x4hVar, new csd(aaaVar, (byte) 1), gh5Var);
                return Unit.a;
            default:
                ((hw6) obj).getClass();
                return ((fx7) xmeVar.d).a(y4z.ForYou, null);
        }
    }
}
