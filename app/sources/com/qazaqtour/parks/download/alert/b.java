package com.qazaqtour.parks.download.alert;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import defpackage.a810;
import defpackage.b810;
import defpackage.bx8;
import defpackage.dx8;
import defpackage.gx8;
import defpackage.mx8;
import defpackage.ncp;
import defpackage.pcp;
import defpackage.php;
import defpackage.q810;
import defpackage.rcp;
import defpackage.ws00;
import defpackage.zfx;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements ws00 {
    public final Resources a;
    public final q810 b;

    public b(Resources resources, q810 q810Var) {
        this.a = resources;
        this.b = q810Var;
    }

    public final void a(php phpVar) {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        gx8 gx8Var = gx8.p;
        String string = this.a.getString(R.string.park_download_ui_alert_cancel, phpVar.b);
        string.getClass();
        this.b.a(ncp.b, new b810(gx8Var, string, a810.Info, null, null, 242));
    }

    public final void b(php phpVar) {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        dx8 dx8Var = dx8.r;
        Object[] objArr = {phpVar.b};
        Resources resources = this.a;
        String string = resources.getString(R.string.park_download_ui_alert_finished, objArr);
        string.getClass();
        this.b.a(rcp.b, new b810(dx8Var, string, a810.Info, resources.getString(R.string.park_download_ui_alert_finished_action_text), new ParkDownloadUiAlertParameters.NavigateToPark(phpVar), 192));
    }

    public final void c(php phpVar) {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        bx8 bx8Var = bx8.I;
        Object[] objArr = {phpVar.b};
        Resources resources = this.a;
        String string = resources.getString(R.string.park_download_ui_alert_error, objArr);
        string.getClass();
        this.b.a(pcp.b, new b810(bx8Var, string, a810.Error, resources.getString(R.string.park_download_ui_alert_retry), new ParkDownloadUiAlertParameters.GeneralError(phpVar), 194));
    }
}
