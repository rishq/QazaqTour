package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eq4 extends e63 {
    public final /* synthetic */ izs c;
    public final /* synthetic */ ouv d;
    public final /* synthetic */ xnv e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eq4(xnv xnvVar, lng lngVar, izs izsVar, ouv ouvVar) {
        super(lngVar);
        this.e = xnvVar;
        this.c = izsVar;
        this.d = ouvVar;
    }

    @Override // defpackage.e63
    public final void a(IBinder iBinder) {
        w6g w6gVar;
        this.e.c.getClass();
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
        this.c.a(w6gVar, this.d);
    }

    @Override // defpackage.e63
    public final void c(Exception exc) {
        this.d.j(exc);
    }

    @Override // defpackage.e63
    public final e63 f(z340 z340Var) {
        ouv ouvVar = this.d;
        synchronized (((HashSet) z340Var.c)) {
            ((HashSet) z340Var.c).add(ouvVar);
            ouvVar.k(new om8(z340Var, ouvVar, (byte) 0), ng9.INSTANCE);
        }
        return this;
    }
}
