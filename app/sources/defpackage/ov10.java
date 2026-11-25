package defpackage;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import com.qazaqtour.infra.deeplink.navtypes.LogbookEntryPoint;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ov10 extends p2e {
    public final /* synthetic */ byte a;
    public final boolean b;

    public /* synthetic */ ov10(boolean z, byte b) {
        this.a = b;
        this.b = z;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b = this.a;
        boolean z = this.b;
        switch (b) {
            case 0:
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
                userDetailsFragment.getClass();
                if (!z) {
                    pxn pxnVar = userDetailsFragment.k;
                    if (pxnVar == null) {
                        Intrinsics.l("observationsNavigation");
                        throw null;
                    }
                    CameraEntryPoint cameraEntryPoint = CameraEntryPoint.Profile;
                    cameraEntryPoint.getClass();
                    pxnVar.a(new mwn(cameraEntryPoint));
                    return;
                }
                beo beoVar = userDetailsFragment.l;
                if (beoVar == null) {
                    Intrinsics.l("outdoorLensNavigation");
                    throw null;
                }
                CameraEntryPoint cameraEntryPoint2 = CameraEntryPoint.Profile;
                cameraEntryPoint2.getClass();
                mwn mwnVar = new mwn(cameraEntryPoint2);
                Activity activity = beoVar.a;
                int i = OutdoorLensActivity.t;
                activity.startActivity(vzd.x(activity, mwnVar));
                return;
            default:
                UserDetailsFragment userDetailsFragment2 = (UserDetailsFragment) fragment;
                userDetailsFragment2.getClass();
                if (!z) {
                    pxn pxnVar2 = userDetailsFragment2.k;
                    if (pxnVar2 == null) {
                        Intrinsics.l("observationsNavigation");
                        throw null;
                    }
                    LogbookEntryPoint logbookEntryPoint = LogbookEntryPoint.Profile;
                    logbookEntryPoint.getClass();
                    pxnVar2.a(new rwn(logbookEntryPoint));
                    return;
                }
                beo beoVar2 = userDetailsFragment2.l;
                if (beoVar2 == null) {
                    Intrinsics.l("outdoorLensNavigation");
                    throw null;
                }
                LogbookEntryPoint logbookEntryPoint2 = LogbookEntryPoint.Profile;
                logbookEntryPoint2.getClass();
                rwn rwnVar = new rwn(logbookEntryPoint2);
                Activity activity2 = beoVar2.a;
                int i2 = OutdoorLensActivity.t;
                activity2.startActivity(vzd.x(activity2, rwnVar));
                return;
        }
    }
}
