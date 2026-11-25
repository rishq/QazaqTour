package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fqt implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gqt c;
    public final /* synthetic */ ofu d;

    public /* synthetic */ fqt(gqt gqtVar, ofu ofuVar, byte b) {
        this.b = b;
        this.c = gqtVar;
        this.d = ofuVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ofu ofuVar = this.d;
        gqt gqtVar = this.c;
        qjj qjjVar = (qjj) obj;
        switch (b) {
            case 0:
                qjjVar.getClass();
                gqtVar.c(ofuVar, qjjVar);
                break;
            case 1:
                qjjVar.getClass();
                gqtVar.a(ofuVar, qjjVar);
                break;
            case 2:
                qjjVar.getClass();
                gqtVar.f(ofuVar, qjjVar);
                break;
            case 3:
                qjjVar.getClass();
                gqtVar.d(ofuVar, qjjVar);
                break;
            case 4:
                qjjVar.getClass();
                gqtVar.b(ofuVar, qjjVar);
                break;
            default:
                qjjVar.getClass();
                gqtVar.e(ofuVar, qjjVar);
                break;
        }
        return Unit.a;
    }
}
