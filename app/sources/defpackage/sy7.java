package defpackage;

import android.net.ConnectivityManager;
import com.qazaqtour.invalid.localponent.ConfirmationDialogFragment;
import com.qazaqtour.feature.sunset.UpgradeRequiredActivity;
import com.qazaqtour.map.data.service.MapLayerDownloadService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sy7 implements p61 {
    public final /* synthetic */ byte b;
    public final p28 c;

    public /* synthetic */ sy7(p28 p28Var, byte b) {
        this.b = b;
        this.c = p28Var;
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                ((ConfirmationDialogFragment) obj).r = p28Var.N();
                break;
            case 1:
                MapLayerDownloadService mapLayerDownloadService = (MapLayerDownloadService) obj;
                mapLayerDownloadService.b = (scn) p28Var.k5.get();
                v1k v1kVar = (v1k) p28Var.s5.get();
                sfk sfkVar = (sfk) p28Var.E5.get();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                k930 k930Var = new k930(sfkVar, q0bVar);
                ya30 ya30Var = (ya30) p28Var.Z4.get();
                cn3.D(q0bVar);
                mapLayerDownloadService.c = new zdk(v1kVar, k930Var, ya30Var, q0bVar);
                mapLayerDownloadService.d = (ConnectivityManager) p28Var.W2.get();
                mapLayerDownloadService.e = (ofy) p28Var.c3.get();
                break;
            default:
                ((UpgradeRequiredActivity) obj).c = p28Var.b1();
                break;
        }
    }
}
