package defpackage;

import android.content.Context;
import com.appsflyer.AppsFlyerLib;
import com.braze.Braze;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lz0 {
    public final ene a;
    public final ofy b;
    public final to6 c;
    public final List d;

    public lz0(ene eneVar, ofy ofyVar, to6 to6Var, Context context, va0 va0Var, wk3 wk3Var) {
        eneVar.getClass();
        ofyVar.getClass();
        to6Var.getClass();
        va0Var.getClass();
        wk3Var.getClass();
        this.a = eneVar;
        this.b = ofyVar;
        this.c = to6Var;
        this.d = iz4.j(new ygu(va0Var), new ygu(context), new ygu(wk3Var));
    }

    public final void a() {
        tfj.i(this.b.a(), "AnalyticsNetworkCapabilitiesListener", "Disabling analytics", null, 12);
        for (ygu yguVar : this.d) {
            switch (yguVar.a) {
                case 0:
                    ((va0) yguVar.b).a.p = Boolean.TRUE;
                    break;
                case 1:
                    AppsFlyerLib.getInstance().stop(true, (Context) yguVar.b);
                    break;
                default:
                    ((xk3) ((wk3) yguVar.b)).getClass();
                    Braze.INSTANCE.setOutboundNetworkRequestsOffline(true);
                    break;
            }
        }
    }

    public final void b() {
        tfj.i(this.b.a(), "AnalyticsNetworkCapabilitiesListener", "Enabling analytics", null, 12);
        for (ygu yguVar : this.d) {
            switch (yguVar.a) {
                case 0:
                    ((va0) yguVar.b).a.p = Boolean.FALSE;
                    break;
                case 1:
                    AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
                    Context context = (Context) yguVar.b;
                    appsFlyerLib.stop(false, context);
                    AppsFlyerLib.getInstance().start(context);
                    break;
                default:
                    ((xk3) ((wk3) yguVar.b)).getClass();
                    Braze.INSTANCE.setOutboundNetworkRequestsOffline(false);
                    break;
            }
        }
    }
}
