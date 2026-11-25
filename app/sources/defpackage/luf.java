package defpackage;

import android.content.Context;
import androidx.activity.ComponentActivity;
import com.qazaqtour.qazaqtour.ui.explore.TrailDetailsActivity;
import com.qazaqtour.qazaqtour.ui.foryou.ForYouActivity;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.qazaqtour.qazaqtour.util.debugdrawer.ToolboxActivity;
import com.qazaqtour.feature.yearinreview.ui.YearInReviewActivity;
import com.qazaqtour.infra.ui.exoplayer.FullScreenVideoActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class luf implements u4o {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ComponentActivity b;

    public /* synthetic */ luf(ComponentActivity componentActivity, byte b) {
        this.a = b;
        this.b = componentActivity;
    }

    @Override // defpackage.u4o
    public final void a(ComponentActivity componentActivity) {
        byte b = this.a;
        ComponentActivity componentActivity2 = this.b;
        switch (b) {
            case 0:
                ((z13) componentActivity2).t();
                break;
            case 1:
                ((ForYouActivity) componentActivity2).t();
                break;
            case 2:
                FullScreenVideoActivity fullScreenVideoActivity = (FullScreenVideoActivity) componentActivity2;
                if (!fullScreenVideoActivity.e) {
                    fullScreenVideoActivity.e = true;
                    fullScreenVideoActivity.f = (m4g) ((lx7) ((b3e) fullScreenVideoActivity.C())).c.yc.get();
                }
                break;
            case 3:
                ToolboxActivity toolboxActivity = (ToolboxActivity) componentActivity2;
                if (!toolboxActivity.e) {
                    toolboxActivity.e = true;
                    lx7 lx7Var = (lx7) ((m1z) toolboxActivity.C());
                    p28 p28Var = lx7Var.c;
                    toolboxActivity.f = (baw) p28Var.S8.get();
                    toolboxActivity.g = lx7Var.g();
                    toolboxActivity.h = (ix7) lx7Var.c0.get();
                    toolboxActivity.i = (jx7) lx7Var.d0.get();
                    toolboxActivity.j = (ozq) p28Var.u3.get();
                    toolboxActivity.k = p28Var.a2();
                    toolboxActivity.l = (q810) p28Var.M7.get();
                    toolboxActivity.m = p28Var.c1();
                    toolboxActivity.n = (kt00) lx7Var.e0.get();
                    toolboxActivity.o = (k98) p28Var.o3.get();
                    toolboxActivity.p = (l) p28Var.qa.get();
                }
                break;
            case 4:
                ((TrailDetailsActivity) componentActivity2).t();
                break;
            default:
                YearInReviewActivity yearInReviewActivity = (YearInReviewActivity) componentActivity2;
                if (!yearInReviewActivity.e) {
                    yearInReviewActivity.e = true;
                    lx7 lx7Var2 = (lx7) ((cc30) yearInReviewActivity.C());
                    ft3 ft3Var = (ft3) lx7Var2.f0.get();
                    p28 p28Var2 = lx7Var2.c;
                    rp1 rp1Var = p28Var2.c;
                    xi50 xi50Var = new xi50((Object) new zxm(kf60.B(rp1Var.b), (io6) p28Var2.M2.get()), (byte) 24);
                    Context context = rp1Var.b;
                    yearInReviewActivity.f = new mxt(new zt9(ft3Var, xi50Var, new ko40(context, (ft3) lx7Var2.f0.get(), (io6) p28Var2.M2.get()), (lbg) p28Var2.o7.get(), context), p28Var2.c2(), (ofy) p28Var2.c3.get());
                }
                break;
        }
    }
}
