package defpackage;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cg10 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dg10 c;

    public /* synthetic */ cg10(dg10 dg10Var, byte b) {
        this.b = b;
        this.c = dg10Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        dg10 dg10Var = this.c;
        switch (b) {
            case 0:
                ((Exception) obj).getClass();
                tfj.k(dg10Var.b.a(), "UpgradeReminderDatastoreRepository", "Error reading from DataStore", null, null, null, 28);
                break;
            default:
                ((IOException) obj).getClass();
                tfj.k(dg10Var.b.a(), "UpgradeReminderDatastoreRepository", "Error writing to DataStore", null, null, null, 28);
                break;
        }
        return Unit.a;
    }
}
