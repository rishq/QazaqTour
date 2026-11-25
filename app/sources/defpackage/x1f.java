package defpackage;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x1f {
    public final Context a;
    public final v2y b = myh.b(new de1(this, 9));

    public x1f(Context context) {
        this.a = context;
    }

    public static w1f a(GoogleSignInAccount googleSignInAccount) {
        String strE0 = googleSignInAccount.e0();
        if (strE0 == null) {
            y.c("GoogleSignInManager", "GoogleSignInAccount did not contain an idToken", true);
            return new t1f("idToken was not provided with account");
        }
        y.a("GoogleSignInManager", "Google sign in success: " + googleSignInAccount.Z());
        return new v1f(strE0);
    }
}
