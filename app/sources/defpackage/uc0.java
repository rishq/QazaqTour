package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uc0 implements dl3, xy0, ct8 {
    public final /* synthetic */ vc0 b;

    public /* synthetic */ uc0(vc0 vc0Var) {
        this.b = vc0Var;
    }

    @Override // defpackage.dl3
    public void b(cl3 cl3Var) {
        vc0 vc0Var = this.b;
        synchronized (vc0Var) {
            try {
                if (((dl3) vc0Var.c) instanceof dh9) {
                    ((ArrayList) vc0Var.b).add(cl3Var);
                }
                ((dl3) vc0Var.c).b(cl3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ct8
    public void e(Cfor cfor) {
        vc0 vc0Var = this.b;
        hct hctVar = hct.l;
        hctVar.l("AnalyticsConnector now available.");
        ic0 ic0Var = (ic0) cfor.get();
        s0f s0fVar = new s0f((Object) ic0Var, (byte) 29);
        boolean z = false;
        s39 s39Var = new s39((byte) 5, z);
        lc0 lc0Var = (lc0) ic0Var;
        hct hctVarB = lc0Var.b("clx", s39Var);
        if (hctVarB == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register AnalyticsConnectorListener with Crashlytics origin.", null);
            }
            hctVarB = lc0Var.b("crash", s39Var);
            if (hctVarB != null) {
                Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
            }
        }
        if (hctVarB == null) {
            hctVar.D("Could not register Firebase Analytics listener; a listener is already registered.", null);
            return;
        }
        hctVar.l("Registered Firebase Analytics listener.");
        s0f s0fVar2 = new s0f((byte) 14, z);
        rt60 rt60Var = new rt60();
        rt60Var.c = new Object();
        rt60Var.b = s0fVar;
        synchronized (vc0Var) {
            try {
                Iterator it = ((ArrayList) vc0Var.b).iterator();
                while (it.hasNext()) {
                    s0fVar2.b((cl3) it.next());
                }
                s39Var.d = s0fVar2;
                s39Var.c = rt60Var;
                vc0Var.c = s0fVar2;
                vc0Var.a = rt60Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xy0
    public void g(Bundle bundle) {
        ((xy0) this.b.a).g(bundle);
    }
}
