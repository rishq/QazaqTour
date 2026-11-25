package defpackage;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v4u implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w4u c;
    public final /* synthetic */ iy5 d;
    public final /* synthetic */ long e;

    public /* synthetic */ v4u(w4u w4uVar, iy5 iy5Var, long j, byte b) {
        this.b = b;
        this.c = w4uVar;
        this.d = iy5Var;
        this.e = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        long j = this.e;
        iy5 iy5Var = this.d;
        w4u w4uVar = this.c;
        switch (b) {
            case 0:
                Exception exc = (Exception) obj;
                exc.getClass();
                tfj.k(w4uVar.c, "RouteSendTimestampDatastoreRepository", "Error reading route-sent timestamp for " + iy5Var + "/" + j, exc, null, null, 24);
                break;
            default:
                IOException iOException = (IOException) obj;
                iOException.getClass();
                tfj.k(w4uVar.c, "RouteSendTimestampDatastoreRepository", "Error writing route-sent timestamp for " + iy5Var + "/" + j, iOException, null, null, 24);
                break;
        }
        return Unit.a;
    }
}
