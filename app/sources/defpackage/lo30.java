package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lo30 extends pn30 {
    public final gey b;
    public final hey c;
    public final f9x d;

    public lo30(int i, gey geyVar, hey heyVar, f9x f9xVar) {
        super(i);
        this.c = heyVar;
        this.b = geyVar;
        this.d = f9xVar;
        if (i == 2 && geyVar.shouldAutoResolveMissingFeatures()) {
            k530.l("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // defpackage.po30
    public final void a(Status status) {
        ((jy9) this.d).getClass();
        this.c.c(p510.Q(status));
    }

    @Override // defpackage.po30
    public final void b(Exception exc) {
        this.c.c(exc);
    }

    @Override // defpackage.po30
    public final void c(ym30 ym30Var, boolean z) {
        ym30Var.b(this.c, z);
    }

    @Override // defpackage.po30
    public final void d(hn30 hn30Var) throws DeadObjectException {
        hey heyVar = this.c;
        try {
            this.b.doExecute(hn30Var.c, heyVar);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(po30.e(e2));
        } catch (RuntimeException e3) {
            heyVar.c(e3);
        }
    }

    @Override // defpackage.pn30
    public final Feature[] f(hn30 hn30Var) {
        return this.b.zaa();
    }

    @Override // defpackage.pn30
    public final boolean g(hn30 hn30Var) {
        return this.b.shouldAutoResolveMissingFeatures();
    }

    @Override // defpackage.pn30
    public final int h(hn30 hn30Var) {
        return this.b.zab();
    }
}
