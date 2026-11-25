package defpackage;

import com.alltrails.model.rpc.ErrorCollection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class woi implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ee5 c;

    public /* synthetic */ woi(ee5 ee5Var, byte b) {
        this.b = b;
        this.c = ee5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ee5 ee5Var = this.c;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                th.getClass();
                ee5Var.b(th);
                return Unit.a;
            case 1:
                th.getClass();
                return Boolean.valueOf(ee5Var.b(th));
            case 2:
                th.getClass();
                y.b("UserProfileWorker", "Error updating me data", th);
                ee5Var.onError(new bn2(new ErrorCollection()));
                return Unit.a;
            default:
                th.getClass();
                y.b("UserProfileWorker", "Error updating profile", th);
                ee5Var.onError(th);
                return Unit.a;
        }
    }
}
