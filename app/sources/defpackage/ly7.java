package defpackage;

import android.net.ConnectivityManager;
import com.qazaqtour.qazaqtour.track.recorder.LiveShareNotificationService;
import com.qazaqtour.qazaqtour.ui.photo.TrailPhotoEditActivity;
import com.qazaqtour.qazaqtour.ui.user.CalorieInfoFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ly7 implements p61 {
    public final /* synthetic */ byte b;
    public final p28 c;

    public /* synthetic */ ly7(p28 p28Var, byte b) {
        this.b = b;
        this.c = p28Var;
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                CalorieInfoFragment calorieInfoFragment = (CalorieInfoFragment) obj;
                calorieInfoFragment.b = p28Var.N();
                calorieInfoFragment.f = (pcz) p28Var.Q7.get();
                calorieInfoFragment.g = (ba20) p28Var.U3.get();
                calorieInfoFragment.h = (g0r) p28Var.A2.get();
                break;
            case 1:
                LiveShareNotificationService liveShareNotificationService = (LiveShareNotificationService) obj;
                liveShareNotificationService.a = new k3l((gvi) p28Var.a7.get(), (j4d) p28Var.N2.get(), (yti) p28Var.ua.get(), (ofy) p28Var.c3.get(), (to6) p28Var.L2.get());
                liveShareNotificationService.b = (to6) p28Var.L2.get();
                break;
            default:
                TrailPhotoEditActivity trailPhotoEditActivity = (TrailPhotoEditActivity) obj;
                trailPhotoEditActivity.h = (ast) p28Var.n6.get();
                trailPhotoEditActivity.k = (ofy) p28Var.c3.get();
                trailPhotoEditActivity.l = (ConnectivityManager) p28Var.W2.get();
                trailPhotoEditActivity.m = (s0o) p28Var.N3.get();
                trailPhotoEditActivity.n = p28Var.N();
                break;
        }
    }
}
