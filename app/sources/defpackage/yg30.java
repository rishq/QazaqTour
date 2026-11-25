package defpackage;

import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityServiceException;
import com.google.android.play.core.integrity.IntegrityTokenRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yg30 implements IntegrityManager {
    public final fh30 a;

    public yg30(fh30 fh30Var) {
        this.a = fh30Var;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        fh30 fh30Var = this.a;
        ah30 ah30Var = fh30Var.d;
        if (ah30Var == null) {
            return Tasks.c(new IntegrityServiceException(null, -2));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.b(), 10);
            Long lA = integrityTokenRequest.a();
            fh30Var.a.a("requestIntegrityToken(%s)", integrityTokenRequest);
            hey heyVar = new hey();
            ah30Var.a().post(new om30(ah30Var, heyVar, heyVar, new bh30(fh30Var, heyVar, bArrDecode, lA, heyVar, integrityTokenRequest)));
            return heyVar.a;
        } catch (IllegalArgumentException e) {
            return Tasks.c(new IntegrityServiceException(e, -13));
        }
    }
}
