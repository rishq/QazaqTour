package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jo30 extends pn30 {
    public final hey b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jo30(rpi rpiVar, hey heyVar) {
        this(4, heyVar);
        this.c = (byte) 1;
        this.d = rpiVar;
    }

    @Override // defpackage.po30
    public final void a(Status status) {
        this.b.c(new ApiException(status));
    }

    @Override // defpackage.po30
    public final void b(Exception exc) {
        this.b.c(exc);
    }

    @Override // defpackage.po30
    public final /* bridge */ /* synthetic */ void c(ym30 ym30Var, boolean z) {
        byte b = this.c;
    }

    @Override // defpackage.po30
    public final void d(hn30 hn30Var) throws DeadObjectException {
        try {
            k(hn30Var);
        } catch (DeadObjectException e) {
            a(po30.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(po30.e(e2));
        } catch (RuntimeException e3) {
            this.b.c(e3);
        }
    }

    @Override // defpackage.pn30
    public final Feature[] f(hn30 hn30Var) {
        switch (this.c) {
            default:
            case 0:
                return null;
        }
    }

    @Override // defpackage.pn30
    public final boolean g(hn30 hn30Var) {
        switch (this.c) {
            case 0:
                return true;
            default:
                return ((tn30) hn30Var.g.get((rpi) this.d)) != null;
        }
    }

    @Override // defpackage.pn30
    public final int h(hn30 hn30Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((tn30) obj).a.b;
            default:
                tn30 tn30Var = (tn30) hn30Var.g.get((rpi) obj);
                if (tn30Var != null) {
                    return tn30Var.a.b;
                }
                return -1;
        }
    }

    public final void k(hn30 hn30Var) {
        switch (this.c) {
            case 0:
                tn30 tn30Var = (tn30) this.d;
                jps jpsVar = tn30Var.a;
                jpsVar.a(hn30Var.c, this.b);
                rpi rpiVar = jpsVar.a.b;
                if (rpiVar != null) {
                    hn30Var.g.put(rpiVar, tn30Var);
                }
                break;
            default:
                tn30 tn30Var2 = (tn30) hn30Var.g.remove((rpi) this.d);
                if (tn30Var2 == null) {
                    this.b.d(Boolean.FALSE);
                } else {
                    tn30Var2.b.a(hn30Var.c, this.b);
                    tn30Var2.a.a.b = null;
                }
                break;
        }
    }

    public jo30(int i, hey heyVar) {
        super(i);
        this.b = heyVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jo30(tn30 tn30Var, hey heyVar) {
        this(3, heyVar);
        this.c = (byte) 0;
        this.d = tn30Var;
    }

    private final /* bridge */ /* synthetic */ void i(ym30 ym30Var, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(ym30 ym30Var, boolean z) {
    }
}
