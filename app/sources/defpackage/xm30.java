package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xm30 extends lh1 {
    public final /* synthetic */ byte a;

    public /* synthetic */ xm30(byte b) {
        this.a = b;
    }

    @Override // defpackage.lh1
    public qh1 buildClient(Context context, Looper looper, jq4 jq4Var, Object obj, l1f l1fVar, m1f m1fVar) {
        switch (this.a) {
            case 0:
                waw wawVar = jq4Var.f;
                Integer num = jq4Var.g;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new taw(context, looper, jq4Var, bundle, l1fVar, m1fVar);
            case 1:
                throw jwo.i(obj);
            case 2:
            case 3:
            case 6:
            default:
                return super.buildClient(context, looper, jq4Var, obj, l1fVar, m1fVar);
            case 4:
                return new qp30(context, looper, jq4Var, (rp30) obj, l1fVar, m1fVar);
            case 5:
                return new tp30(context, looper, jq4Var, (GoogleSignInOptions) obj, l1fVar, m1fVar);
            case 7:
                return new jq60(context, looper, jq4Var, l1fVar, m1fVar);
        }
    }

    @Override // defpackage.ph1
    public List getImpliedScopes(Object obj) {
        switch (this.a) {
            case 5:
                GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
                return googleSignInOptions == null ? Collections.EMPTY_LIST : new ArrayList(googleSignInOptions.c);
            default:
                return super.getImpliedScopes(obj);
        }
    }

    @Override // defpackage.lh1
    public qh1 buildClient(Context context, Looper looper, jq4 jq4Var, Object obj, l06 l06Var, s4o s4oVar) {
        switch (this.a) {
            case 2:
                return new cn30(context, looper, 449, jq4Var, l06Var, s4oVar);
            case 3:
                return new hp30(context, looper, jq4Var, (wfy) obj, l06Var, s4oVar);
            case 4:
            case 5:
            case 7:
            default:
                return super.buildClient(context, looper, jq4Var, obj, l06Var, s4oVar);
            case 6:
                return new mp50(context, looper, 23, jq4Var, l06Var, s4oVar);
            case 8:
                return new lp50(context, looper, 258, jq4Var, l06Var, s4oVar);
        }
    }
}
