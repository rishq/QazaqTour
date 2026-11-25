package defpackage;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tn10 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ yn10 c;

    public /* synthetic */ tn10(yn10 yn10Var, byte b) {
        this.b = b;
        this.c = yn10Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        yn10 yn10Var = this.c;
        switch (b) {
            case 0:
                IOException iOException = (IOException) obj;
                iOException.getClass();
                tfj.k(yn10Var.b, "UpsellSessionTrackingRepository", "Error writing isBackOnlineSessionKey to Datastore", iOException, null, null, 24);
                break;
            default:
                IOException iOException2 = (IOException) obj;
                iOException2.getClass();
                tfj.k(yn10Var.b, "UpsellSessionTrackingRepository", "Error writing isFirstAppSession to Datastore", iOException2, null, null, 24);
                break;
        }
        return Unit.a;
    }
}
