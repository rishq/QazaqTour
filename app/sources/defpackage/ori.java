package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ori implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pri c;
    public final /* synthetic */ uri d;

    public /* synthetic */ ori(pri priVar, uri uriVar, byte b) {
        this.b = b;
        this.c = priVar;
        this.d = uriVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uri uriVar = this.d;
        pri priVar = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                return Long.valueOf(priVar.b.G(ofuVar, uriVar));
            case 1:
                ofuVar.getClass();
                priVar.c.F(ofuVar, uriVar);
                return Unit.a;
            default:
                ofuVar.getClass();
                return Integer.valueOf(priVar.d.F(ofuVar, uriVar));
        }
    }
}
