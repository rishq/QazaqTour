package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class so1 implements lq60 {
    public final w950 a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public so1(AppMeasurementDynamiteService appMeasurementDynamiteService, w950 w950Var) {
        this.b = appMeasurementDynamiteService;
        this.a = w950Var;
    }

    @Override // defpackage.lq60
    public final void a(long j, Bundle bundle, String str, String str2) {
        try {
            this.a.K1(j, bundle, str, str2);
        } catch (RemoteException e) {
            ln60 ln60Var = this.b.b;
            if (ln60Var != null) {
                qc60 qc60Var = ln60Var.j;
                ln60.e(qc60Var);
                qc60Var.k.a(e, "Event listener threw exception");
            }
        }
    }
}
