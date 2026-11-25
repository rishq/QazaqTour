package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zp30 extends ri30 {
    public final RevocationBoundService c;

    public zp30(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 1);
        this.c = revocationBoundService;
    }

    public final void E1() {
        if (!mcj.W(Binder.getCallingUid(), this.c)) {
            throw new SecurityException(d6e.h(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // defpackage.ri30
    public final boolean i1(int i, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResultDoWrite;
        String strE;
        RevocationBoundService revocationBoundService = this.c;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            E1();
            xp30.G(revocationBoundService).H();
            return true;
        }
        E1();
        eax eaxVarA = eax.a(revocationBoundService);
        GoogleSignInAccount googleSignInAccountB = eaxVarA.b();
        GoogleSignInOptions googleSignInOptionsZ = GoogleSignInOptions.l;
        if (googleSignInAccountB != null) {
            String strE2 = eaxVarA.e("defaultGoogleSignInAccount");
            if (TextUtils.isEmpty(strE2) || (strE = eaxVarA.e(eax.f("googleSignInOptions", strE2))) == null) {
                googleSignInOptionsZ = null;
            } else {
                try {
                    googleSignInOptionsZ = GoogleSignInOptions.Z(strE);
                } catch (JSONException unused) {
                    googleSignInOptionsZ = null;
                }
            }
        }
        q1f q1fVarC = zi3.C(revocationBoundService, googleSignInOptionsZ);
        if (googleSignInAccountB != null) {
            n1f n1fVarAsGoogleApiClient = q1fVarC.asGoogleApiClient();
            Context applicationContext = q1fVarC.getApplicationContext();
            boolean z = q1fVarC.d() == 3;
            wp30.a.j("Revoking access", new Object[0]);
            String strE3 = eax.a(applicationContext).e("refreshToken");
            wp30.b(applicationContext);
            if (!z) {
                basePendingResultDoWrite = ((jn30) n1fVarAsGoogleApiClient).b.doWrite(new vp30(n1fVarAsGoogleApiClient, (byte) 1));
            } else if (strE3 == null) {
                t040 t040Var = mp30.d;
                Status status = new Status(4, null, null, null);
                cn1.o("Status code must not be SUCCESS", !status.isSuccess());
                basePendingResultDoWrite = new ao30(status);
                basePendingResultDoWrite.j(status);
            } else {
                mp30 mp30Var = new mp30(strE3);
                new Thread(mp30Var).start();
                basePendingResultDoWrite = mp30Var.c;
            }
            jq6.r0(basePendingResultDoWrite, new w5u((byte) 11));
        } else {
            q1fVarC.c();
        }
        return true;
    }
}
