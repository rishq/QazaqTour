package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class va5 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ab5 c;
    public final /* synthetic */ hht d;

    public /* synthetic */ va5(ab5 ab5Var, hht hhtVar, byte b) {
        this.b = b;
        this.c = ab5Var;
        this.d = hhtVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        hht hhtVar = this.d;
        ab5 ab5Var = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                return Integer.valueOf(ab5Var.d.F(ofuVar, hhtVar));
            default:
                ofuVar.getClass();
                return Long.valueOf(ab5Var.b.G(ofuVar, hhtVar));
        }
    }
}
