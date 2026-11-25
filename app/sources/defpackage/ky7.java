package defpackage;

import android.net.ConnectivityManager;
import com.alltrails.alltrails.ui.trail.reviews.TrailAddReviewActivity;
import com.alltrails.alltrails.ui.user.CalorieInfoActivity;
import com.alltrails.navigator.liveshare.ui.LiveShareIntroScreen;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ky7 implements p61 {
    public final /* synthetic */ byte b;
    public final p28 c;

    public /* synthetic */ ky7(p28 p28Var, byte b) {
        this.b = b;
        this.c = p28Var;
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        byte b = this.b;
        p28 p28Var = this.c;
        switch (b) {
            case 0:
                CalorieInfoActivity calorieInfoActivity = (CalorieInfoActivity) obj;
                calorieInfoActivity.h = (ast) p28Var.n6.get();
                calorieInfoActivity.k = (ofy) p28Var.c3.get();
                calorieInfoActivity.l = (ConnectivityManager) p28Var.W2.get();
                calorieInfoActivity.m = (s0o) p28Var.N3.get();
                calorieInfoActivity.n = p28Var.N();
                break;
            case 1:
                ((LiveShareIntroScreen) obj).u = (kpe) p28Var.kc.get();
                break;
            default:
                TrailAddReviewActivity trailAddReviewActivity = (TrailAddReviewActivity) obj;
                trailAddReviewActivity.h = (ast) p28Var.n6.get();
                trailAddReviewActivity.k = (ofy) p28Var.c3.get();
                trailAddReviewActivity.l = (ConnectivityManager) p28Var.W2.get();
                trailAddReviewActivity.m = (s0o) p28Var.N3.get();
                trailAddReviewActivity.n = p28Var.N();
                break;
        }
    }
}
