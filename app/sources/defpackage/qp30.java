package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qp30 extends e1f {
    public final rp30 a;

    public qp30(Context context, Looper looper, jq4 jq4Var, rp30 rp30Var, l1f l1fVar, m1f m1fVar) {
        super(context, looper, 68, jq4Var, l1fVar, m1fVar);
        rp30Var = rp30Var == null ? rp30.d : rp30Var;
        m330 m330Var = new m330((byte) 3, false);
        m330Var.c = Boolean.FALSE;
        rp30 rp30Var2 = rp30.d;
        rp30Var.getClass();
        m330Var.c = Boolean.valueOf(rp30Var.b);
        m330Var.d = rp30Var.c;
        byte[] bArr = new byte[16];
        lp30.a.nextBytes(bArr);
        m330Var.d = Base64.encodeToString(bArr, 11);
        this.a = new rp30(m330Var);
    }

    @Override // defpackage.m33
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof sp30 ? (sp30) iInterfaceQueryLocalInterface : new sp30(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 1);
    }

    @Override // defpackage.m33
    public final Bundle getGetServiceRequestExtraArgs() {
        rp30 rp30Var = this.a;
        rp30Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", rp30Var.b);
        bundle.putString("log_session_id", rp30Var.c);
        return bundle;
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
