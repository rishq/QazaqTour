package defpackage;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gj10 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oj10 c;

    public /* synthetic */ gj10(oj10 oj10Var, byte b) {
        this.b = b;
        this.c = oj10Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        oj10 oj10Var = this.c;
        switch (b) {
            case 0:
                IOException iOException = (IOException) obj;
                iOException.getClass();
                tfj.k(oj10Var.d, "UpsellCooloffDatastoreRepository", "Error writing snooze timestamp to Datastore", iOException, null, null, 24);
                break;
            case 1:
                Exception exc = (Exception) obj;
                exc.getClass();
                tfj.k(oj10Var.d, "UpsellCooloffDatastoreRepository", "Error reading snooze end timestamp from Datastore", exc, null, null, 24);
                break;
            case 2:
                IOException iOException2 = (IOException) obj;
                iOException2.getClass();
                tfj.k(oj10Var.d, "UpsellCooloffDatastoreRepository", "Error writing upsell timestamp to Datastore", iOException2, null, null, 24);
                break;
            default:
                Exception exc2 = (Exception) obj;
                exc2.getClass();
                tfj.k(oj10Var.d, "UpsellCooloffDatastoreRepository", "Error reading cooloff end timestamp from Datastore", exc2, null, null, 24);
                break;
        }
        return Unit.a;
    }
}
