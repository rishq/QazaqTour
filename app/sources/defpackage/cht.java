package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cht implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dht c;
    public final /* synthetic */ hht d;

    public /* synthetic */ cht(dht dhtVar, hht hhtVar, byte b) {
        this.b = b;
        this.c = dhtVar;
        this.d = hhtVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        hht hhtVar = this.d;
        dht dhtVar = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                return Integer.valueOf(dhtVar.c.F(ofuVar, hhtVar));
            default:
                ofuVar.getClass();
                return Long.valueOf(dhtVar.b.G(ofuVar, hhtVar));
        }
    }
}
