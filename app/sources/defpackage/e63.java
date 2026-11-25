package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class e63 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public e63(lng lngVar) {
        lngVar.getClass();
        this.b = lngVar;
    }

    public void a(IBinder iBinder) {
        w6g w6gVar;
        switch (this.a) {
            case 0:
                break;
            default:
                xnv xnvVar = (xnv) this.b;
                int i = v6g.b;
                if (iBinder == null) {
                    w6gVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.health.platform.client.service.IHealthDataService");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof w6g)) {
                        u6g u6gVar = new u6g();
                        u6gVar.b = iBinder;
                        w6gVar = u6gVar;
                    } else {
                        w6gVar = (w6g) iInterfaceQueryLocalInterface;
                    }
                }
                xnvVar.e = p7t.a(w6gVar).intValue();
                break;
        }
    }

    public void c(Exception exc) {
        byte b = this.a;
    }

    public e63 f(z340 z340Var) {
        byte b = this.a;
        return this;
    }

    public e63(xnv xnvVar, p7t p7tVar, p7t p7tVar2) {
        this.b = xnvVar;
    }

    private void b(IBinder iBinder) {
    }

    private void d(Exception exc) {
    }

    private final void e(Exception exc) {
    }
}
