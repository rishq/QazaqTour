package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t560 extends dq30 {
    public final /* synthetic */ m33 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t560(m33 m33Var, int i, Bundle bundle) {
        super(m33Var, i, bundle);
        this.g = m33Var;
    }

    @Override // defpackage.dq30
    public final boolean a() {
        this.g.zzc.a(ConnectionResult.g);
        return true;
    }

    @Override // defpackage.dq30
    public final void b(ConnectionResult connectionResult) {
        m33 m33Var = this.g;
        if (m33Var.enableLocalFallback() && m33Var.zzg()) {
            m33Var.zzf(16);
        } else {
            m33Var.zzc.a(connectionResult);
            m33Var.onConnectionFailed(connectionResult);
        }
    }
}
