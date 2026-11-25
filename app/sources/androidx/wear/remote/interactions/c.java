package androidx.wear.remote.interactions;

import android.content.Context;
import android.content.Intent;
import defpackage.chg;
import defpackage.dgn;
import defpackage.gp30;
import defpackage.hys;
import defpackage.jn30;
import defpackage.jq6;
import defpackage.k530;
import defpackage.kzs;
import defpackage.n1f;
import defpackage.sq30;
import defpackage.swf;
import defpackage.tw3;
import defpackage.uw3;
import defpackage.w470;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements uw3 {
    public final /* synthetic */ Intent b;
    public final /* synthetic */ hys c;

    public c(Intent intent, hys hysVar) {
        this.b = intent;
        this.c = hysVar;
    }

    @Override // defpackage.uw3
    public final Object u(tw3 tw3Var) {
        Intent intent = this.b;
        if (!"android.intent.action.VIEW".equals(intent.getAction())) {
            k530.l("Only android.intent.action.VIEW action is currently supported for starting a remote activity");
            return null;
        }
        if (intent.getData() == null) {
            k530.l("Data Uri is required when starting a remote activity");
            return null;
        }
        Set<String> categories = intent.getCategories();
        if (categories == null || !categories.contains("android.intent.category.BROWSABLE")) {
            k530.l("The category android.intent.category.BROWSABLE must be present on the intent");
            return null;
        }
        hys hysVar = this.c;
        Context context = (Context) hysVar.c;
        gp30 gp30Var = (gp30) hysVar.e;
        dgn dgnVar = new dgn(hysVar, tw3Var, (byte) 9);
        Executor executor = (Executor) hysVar.d;
        if (kzs.a(context)) {
            context.sendBroadcast(hys.i(intent, new RemoteActivityHelper$RemoteIntentResultReceiver(tw3Var, 1), null, "com.google.android.wearable.app"));
        } else {
            n1f n1fVarAsGoogleApiClient = gp30Var.asGoogleApiClient();
            w470 w470VarR0 = jq6.r0(((jn30) n1fVarAsGoogleApiClient).b.doRead(new sq30(n1fVarAsGoogleApiClient, (byte) 1)), chg.B);
            w470VarR0.addOnSuccessListener(executor, new b(dgnVar, tw3Var, gp30Var, hysVar, intent));
            w470VarR0.addOnFailureListener(executor, new swf(dgnVar, (byte) 15));
        }
        return Unit.a;
    }
}
