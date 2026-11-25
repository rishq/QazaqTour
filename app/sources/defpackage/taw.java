package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class taw extends e1f {
    public final boolean a;
    public final jq4 b;
    public final Bundle c;
    public final Integer d;

    public taw(Context context, Looper looper, jq4 jq4Var, Bundle bundle, l1f l1fVar, m1f m1fVar) {
        super(context, looper, 44, jq4Var, l1fVar, m1fVar);
        this.a = true;
        this.b = jq4Var;
        this.c = bundle;
        this.d = jq4Var.g;
    }

    @Override // defpackage.m33
    public final Bundle getGetServiceRequestExtraArgs() {
        jq4 jq4Var = this.b;
        boolean zEquals = getContext().getPackageName().equals(jq4Var.d);
        Bundle bundle = this.c;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", jq4Var.d);
        }
        return bundle;
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // defpackage.m33, defpackage.qh1
    public final boolean requiresSignIn() {
        return this.a;
    }
}
