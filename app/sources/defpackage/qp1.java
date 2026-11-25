package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.Hilt_TrailDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qp1 implements ehe {
    public final /* synthetic */ byte b = 1;
    public final Object c = new Object();
    public volatile dhe d;
    public final Object e;

    public qp1(owm owmVar) {
        this.e = owmVar;
    }

    @Override // defpackage.ehe
    public final Object C() {
        switch (this.b) {
            case 0:
                if (((p28) this.d) == null) {
                    synchronized (this.c) {
                        try {
                            if (((p28) this.d) == null) {
                                this.d = ((owm) this.e).d0();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return (p28) this.d;
            default:
                if (((wz7) this.d) == null) {
                    synchronized (this.c) {
                        try {
                            if (((wz7) this.d) == null) {
                                this.d = a();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return (wz7) this.d;
        }
    }

    public wz7 a() {
        Hilt_TrailDetailsFragment hilt_TrailDetailsFragment = (Hilt_TrailDetailsFragment) this.e;
        if (hilt_TrailDetailsFragment.getHost() == null) {
            k530.j("Hilt Fragments must be attached before creating the component.");
            return null;
        }
        qej.J(hilt_TrailDetailsFragment.getHost() instanceof fhe, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", hilt_TrailDetailsFragment.getHost().getClass());
        lx7 lx7Var = (lx7) ((qvd) ml6.D(qvd.class, hilt_TrailDetailsFragment.getHost()));
        return new wz7(lx7Var.c, lx7Var.d, lx7Var.e);
    }

    public qp1(Hilt_TrailDetailsFragment hilt_TrailDetailsFragment) {
        this.e = hilt_TrailDetailsFragment;
    }
}
