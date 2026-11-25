package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tp30 extends e1f {
    public final GoogleSignInOptions a;

    public tp30(Context context, Looper looper, jq4 jq4Var, GoogleSignInOptions googleSignInOptions, l1f l1fVar, m1f m1fVar) {
        super(context, looper, 91, jq4Var, l1fVar, m1fVar);
        Set<Scope> set = jq4Var.b;
        y1f y1fVar = googleSignInOptions != null ? new y1f(googleSignInOptions) : new y1f();
        byte[] bArr = new byte[16];
        lp30.a.nextBytes(bArr);
        y1fVar.i = Base64.encodeToString(bArr, 11);
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = y1fVar.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        this.a = y1fVar.a();
    }

    @Override // defpackage.m33
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof yp30 ? (yp30) iInterfaceQueryLocalInterface : new yp30(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 1);
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // defpackage.m33
    public final Intent getSignInIntent() {
        return wp30.a(getContext(), this.a);
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // defpackage.m33
    public final boolean providesSignIn() {
        return true;
    }
}
