package defpackage;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q1f extends k1f {
    public static byte b = 1;

    public final w470 c() {
        BasePendingResult basePendingResultDoWrite;
        n1f n1fVarAsGoogleApiClient = asGoogleApiClient();
        Context applicationContext = getApplicationContext();
        boolean z = d() == 3;
        wp30.a.j("Signing out", new Object[0]);
        wp30.b(applicationContext);
        if (z) {
            Status status = Status.f;
            basePendingResultDoWrite = new g9x(n1fVarAsGoogleApiClient);
            basePendingResultDoWrite.j(status);
        } else {
            basePendingResultDoWrite = ((jn30) n1fVarAsGoogleApiClient).b.doWrite(new vp30(n1fVarAsGoogleApiClient, (byte) 0));
        }
        return jq6.r0(basePendingResultDoWrite, new w5u((byte) 11));
    }

    public final synchronized int d() {
        byte b2;
        try {
            b2 = b;
            if (b2 == 1) {
                Context applicationContext = getApplicationContext();
                GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
                int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(applicationContext, 12451000);
                if (iIsGooglePlayServicesAvailable == 0) {
                    b2 = 4;
                    b = (byte) 4;
                } else if (googleApiAvailability.getErrorResolutionIntent(applicationContext, iIsGooglePlayServicesAvailable, null) != null || nx9.a(applicationContext, "com.google.android.gms.auth.api.fallback") == 0) {
                    b2 = 2;
                    b = (byte) 2;
                } else {
                    b2 = 3;
                    b = (byte) 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return b2;
    }
}
