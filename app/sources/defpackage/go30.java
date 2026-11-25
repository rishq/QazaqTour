package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class go30 extends po30 {
    public final n33 b;

    public go30(int i, n33 n33Var) {
        super(i);
        cn1.y(n33Var, "Null methods are not runnable.");
        this.b = n33Var;
    }

    @Override // defpackage.po30
    public final void a(Status status) {
        try {
            this.b.i(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.po30
    public final void b(Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        try {
            this.b.i(new Status(10, u.q(new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length()), simpleName, ": ", localizedMessage), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.po30
    public final void c(ym30 ym30Var, boolean z) {
        ym30Var.a(this.b, z);
    }

    @Override // defpackage.po30
    public final void d(hn30 hn30Var) throws DeadObjectException {
        try {
            n33 n33Var = this.b;
            qh1 qh1Var = hn30Var.c;
            n33Var.getClass();
            try {
                n33Var.h(qh1Var);
            } catch (DeadObjectException e) {
                n33Var.i(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                n33Var.i(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
