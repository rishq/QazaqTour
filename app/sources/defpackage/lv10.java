package defpackage;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lv10 extends p2e {
    public final /* synthetic */ byte a = 1;
    public final boolean b;
    public final Object c;

    public lv10(boolean z, hz0 hz0Var) {
        hz0Var.getClass();
        this.b = z;
        this.c = hz0Var;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((UserDetailsFragment) fragment).getClass();
                ((hz0) obj).b(new wdr(Boolean.TRUE, Boolean.valueOf(z)));
                return;
            default:
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
                agj agjVar = (agj) obj;
                userDetailsFragment.getClass();
                if (userDetailsFragment.X().isConnected() || !agjVar.a()) {
                    if (!z) {
                        pxn pxnVar = userDetailsFragment.k;
                        if (pxnVar == null) {
                            Intrinsics.l("observationsNavigation");
                            throw null;
                        }
                        ResultEntryPoint resultEntryPoint = ResultEntryPoint.Profile;
                        long j = agjVar.a;
                        String str = agjVar.e;
                        boolean zA = agjVar.a();
                        resultEntryPoint.getClass();
                        pxnVar.a(new xwn(Long.valueOf(j), resultEntryPoint, str, zA, (String) null, 16));
                        return;
                    }
                    beo beoVar = userDetailsFragment.l;
                    if (beoVar == null) {
                        Intrinsics.l("outdoorLensNavigation");
                        throw null;
                    }
                    ResultEntryPoint resultEntryPoint2 = ResultEntryPoint.Profile;
                    long j2 = agjVar.a;
                    String str2 = agjVar.e;
                    boolean zA2 = agjVar.a();
                    resultEntryPoint2.getClass();
                    xwn xwnVar = new xwn(Long.valueOf(j2), resultEntryPoint2, str2, zA2, (String) null, 16);
                    Activity activity = beoVar.a;
                    int i = OutdoorLensActivity.t;
                    activity.startActivity(vzd.x(activity, xwnVar));
                    return;
                }
                return;
        }
    }

    public lv10(boolean z, agj agjVar) {
        agjVar.getClass();
        this.b = z;
        this.c = agjVar;
    }
}
