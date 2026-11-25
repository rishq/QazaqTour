package com.alltrails.area.download.ui.alert;

import android.app.Activity;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.ui.alerts.domain.UiAlert$Parameters;
import defpackage.b0f;
import defpackage.e810;
import defpackage.k530;
import defpackage.sz1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements e810 {
    public final sz1 a;

    public a(sz1 sz1Var) {
        sz1Var.getClass();
        this.a = sz1Var;
    }

    @Override // defpackage.e810
    public final boolean a(UiAlert$Parameters uiAlert$Parameters) {
        AreaDownloadUiAlertParameters areaDownloadUiAlertParameters = uiAlert$Parameters instanceof AreaDownloadUiAlertParameters ? (AreaDownloadUiAlertParameters) uiAlert$Parameters : null;
        if (areaDownloadUiAlertParameters != null) {
            if (areaDownloadUiAlertParameters instanceof AreaDownloadUiAlertParameters.NavigateToAreas) {
                long j = ((AreaDownloadUiAlertParameters.NavigateToAreas) areaDownloadUiAlertParameters).b.a;
                Activity activity = this.a.a;
                int i = AreaTrailListActivity.A;
                activity.startActivity(b0f.D(j, activity));
                return true;
            }
            k530.a();
        }
        return false;
    }

    @Override // defpackage.e810
    public final boolean b(UiAlert$Parameters uiAlert$Parameters) {
        AreaDownloadUiAlertParameters areaDownloadUiAlertParameters = uiAlert$Parameters instanceof AreaDownloadUiAlertParameters ? (AreaDownloadUiAlertParameters) uiAlert$Parameters : null;
        if (areaDownloadUiAlertParameters != null) {
            if (areaDownloadUiAlertParameters instanceof AreaDownloadUiAlertParameters.NavigateToAreas) {
                long j = ((AreaDownloadUiAlertParameters.NavigateToAreas) areaDownloadUiAlertParameters).b.a;
                Activity activity = this.a.a;
                int i = AreaTrailListActivity.A;
                activity.startActivity(b0f.D(j, activity));
                return true;
            }
            k530.a();
        }
        return false;
    }
}
