package defpackage;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rn60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q950 c;
    public final /* synthetic */ AppMeasurementDynamiteService d;

    public /* synthetic */ rn60(AppMeasurementDynamiteService appMeasurementDynamiteService, q950 q950Var, byte b) {
        this.b = b;
        this.c = q950Var;
        this.d = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.b) {
            case 0:
                ou60 ou60VarQ = this.d.b.q();
                q950 q950Var = this.c;
                ou60VarQ.S1();
                ou60VarQ.Y1();
                ou60VarQ.c2(new c86(ou60VarQ, ou60VarQ.n2(false), q950Var, false, (byte) 29));
                break;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.d;
                qy60 qy60Var = appMeasurementDynamiteService.b.m;
                ln60.c(qy60Var);
                q950 q950Var2 = this.c;
                ln60 ln60Var = appMeasurementDynamiteService.b;
                if (ln60Var.B != null && ln60Var.B.booleanValue()) {
                    z = true;
                }
                qy60Var.v2(q950Var2, z);
                break;
        }
    }
}
