package defpackage;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mn30 extends bp30 {
    public hey g;

    public static mn30 m(Activity activity) {
        g8i g8iVarB = q7i.b(activity);
        mn30 mn30Var = (mn30) g8iVarB.p(mn30.class, "GmsAvailabilityHelper");
        if (mn30Var != null) {
            if (mn30Var.g.a.isComplete()) {
                mn30Var.g = new hey();
            }
            return mn30Var;
        }
        mn30 mn30Var2 = new mn30(g8iVarB, GoogleApiAvailability.getInstance());
        mn30Var2.g = new hey();
        g8iVarB.g("GmsAvailabilityHelper", mn30Var2);
        return mn30Var2;
    }

    @Override // defpackage.q7i
    public final void e() {
        this.g.c(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // defpackage.bp30
    public final void j(ConnectionResult connectionResult, int i) {
        String str = connectionResult.e;
        if (str == null) {
            str = "Error connecting to Google Play services";
        }
        this.g.a(new ApiException(new Status(connectionResult.c, str, connectionResult.d, connectionResult)));
    }

    @Override // defpackage.bp30
    public final void k() {
        Activity activityG = this.b.G();
        if (activityG == null) {
            this.g.c(new ApiException(new Status(8, null, null, null)));
            return;
        }
        int iIsGooglePlayServicesAvailable = this.f.isGooglePlayServicesAvailable(activityG);
        hey heyVar = this.g;
        if (iIsGooglePlayServicesAvailable == 0) {
            heyVar.d(null);
        } else {
            if (heyVar.a.isComplete()) {
                return;
            }
            l(new ConnectionResult(iIsGooglePlayServicesAvailable, null, null), 0);
        }
    }

    public final w470 n() {
        return this.g.a;
    }
}
