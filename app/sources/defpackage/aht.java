package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aht implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dht c;
    public final /* synthetic */ ofu d;

    public /* synthetic */ aht(dht dhtVar, ofu ofuVar, byte b) {
        this.b = b;
        this.c = dhtVar;
        this.d = ofuVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ofu ofuVar = this.d;
        dht dhtVar = this.c;
        qjj qjjVar = (qjj) obj;
        switch (b) {
            case 0:
                qjjVar.getClass();
                dhtVar.o(ofuVar, qjjVar);
                break;
            case 1:
                qjjVar.getClass();
                dhtVar.r(ofuVar, qjjVar);
                break;
            case 2:
                qjjVar.getClass();
                dhtVar.n(ofuVar, qjjVar);
                break;
            case 3:
                qjjVar.getClass();
                dhtVar.m(ofuVar, qjjVar);
                break;
            case 4:
                qjjVar.getClass();
                dhtVar.p(ofuVar, qjjVar);
                break;
            default:
                qjjVar.getClass();
                dhtVar.q(ofuVar, qjjVar);
                break;
        }
        return Unit.a;
    }
}
