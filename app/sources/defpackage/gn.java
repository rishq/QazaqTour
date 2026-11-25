package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.StrictMode;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import com.alltrails.invalid.localmunity.feedpages.tabs.CommunityTab;
import com.alltrails.invalid.localmunity.page.CommunityActivity;
import com.alltrails.alltrails.ui.explore.a;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.alltrails.inspiration.content.ui.InspirationalContentActivity;
import com.alltrails.shared.poi.ui.PoiSelectionSource$Navigator$DeepLink;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gn {
    public static final v2y a = myh.b(new bk(1));

    public static final Intent a(Activity activity, mb20 mb20Var, boolean z, wd0 wd0Var) {
        activity.getClass();
        wd0Var.getClass();
        y.a("ActivityUtil", "Attempting to view profile with no ID specified, assuming self user");
        int i = ProfileActivity.O;
        if (mb20Var == null) {
            mb20Var = null;
        }
        Intent intentD = hw5.d(activity, null, wd0Var, mb20Var);
        if (z) {
            intentD.setFlags(268468224);
        }
        return intentD;
    }

    public static final void c(Activity activity, CommunityTab communityTab) {
        activity.getClass();
        int i = CommunityActivity.N;
        Intent intentX = wv7.x(activity, communityTab);
        if (communityTab == null) {
            intentX.setFlags(196608);
        }
        activity.startActivity(intentX);
    }

    public static void d(Activity activity) {
        ezf ezfVar = ezf.Default;
        activity.getClass();
        ezfVar.getClass();
        int i = HomepageActivity.O1;
        Intent intent = new Intent(activity, (Class<?>) HomepageActivity.class);
        intent.putExtra("HomepageLauncherOriginKey", ezfVar.ordinal());
        intent.setFlags(196608);
        activity.startActivity(intent);
    }

    public static void e(Context context, bi6 bi6Var, String str, bpg bpgVar, boolean z) {
        context.getClass();
        bi6Var.getClass();
        str.getClass();
        bpgVar.getClass();
        int i = InspirationalContentActivity.f;
        context.startActivity(us5.b(context, bi6Var, str, bpgVar, z, 32));
    }

    public static final void f(Activity activity, f0m f0mVar, mm0 mm0Var, qlo qloVar, Long l, PoiSelectionSource$Navigator$DeepLink poiSelectionSource$Navigator$DeepLink, boolean z) {
        activity.getClass();
        mm0Var.getClass();
        int i = NavigatorActivity.K;
        Intent intentE = vo5.e(activity, f0mVar, mm0Var, qloVar, l, poiSelectionSource$Navigator$DeepLink, null, null, 192);
        if (z) {
            intentE.setFlags(67108864);
        } else {
            intentE.setFlags(131072);
        }
        activity.startActivityForResult(intentE, 2000);
    }

    public static /* synthetic */ void g(Activity activity, mm0 mm0Var, qlo qloVar, Long l, int i) {
        PoiSelectionSource$Navigator$DeepLink.TrailDetailsPage trailDetailsPage = PoiSelectionSource$Navigator$DeepLink.TrailDetailsPage.b;
        if ((i & 4) != 0) {
            mm0Var = mm0.Unknown;
        }
        f(activity, null, mm0Var, (i & 8) != 0 ? null : qloVar, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : trailDetailsPage, false);
    }

    public static void h(Activity activity, wd0 wd0Var) {
        activity.getClass();
        wd0Var.getClass();
        Intent intentA = a(activity, null, false, wd0Var);
        intentA.setFlags(196608);
        activity.startActivity(intentA);
    }

    public static final void i(q qVar, long j) {
        qVar.getClass();
        int i = RecordingDetailActivity.B1;
        qVar.startActivity(us5.d(qVar, new pcs(j), (1952 & 4) != 0 ? false : false, (1952 & 8) != 0 ? null : null, (1952 & 16) != 0 ? null : null, (1952 & 32) != 0 ? false : false, false, false, null, null, null));
    }

    public static final void j(Activity activity, nqu nquVar) {
        activity.getClass();
        int i = SavedActivity.y1;
        Intent intentH = sju.h(activity, (u8h) a.getValue(), nquVar != null ? new itl(nquVar.toNavEntrySavedTab()) : null);
        intentH.setFlags(196608);
        activity.startActivity(intentH);
    }

    public static final void k(q qVar, long j, s0o s0oVar, mb20 mb20Var) {
        s0oVar.getClass();
        if (qVar == null) {
            y.h("ActivityUtil", "showUserDetails: activity IS NULL");
        } else {
            vbh.B(qVar.getLifecycle()).a(new fn(s0oVar, qVar, j, mb20Var, (Continuation) null));
        }
    }

    public static final void l(Activity activity, y60 y60Var, boolean z, boolean z2) {
        activity.getClass();
        y60Var.getClass();
        Intent intentA = a.a(activity, y60Var, z, 20);
        if (z2) {
            intentA.setFlags(67108864);
        }
        pb pbVar = new pb(activity, intentA, (byte) 2);
        StrictMode.allowThreadDiskReads().getClass();
        pbVar.invoke();
    }

    public static void m(Activity activity, String str) {
        activity.getClass();
        activity.startActivityForResult(a.c(activity, str, null, null, 12), Level.TRACE_INT);
    }

    public static void n(Activity activity, long j) {
        activity.getClass();
        activity.startActivityForResult(a.b(activity, j, 12), Level.TRACE_INT);
    }

    public static final void o(Context context, Uri uri) {
        context.getClass();
        uri.getClass();
        l3j.M(context, uri, 60);
    }
}
