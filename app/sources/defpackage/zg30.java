package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zg30 extends jm30 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zg30(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // defpackage.jm30
    public final void b() {
        switch (this.c) {
            case 0:
                ah30 ah30Var = (ah30) ((csv) this.d).c;
                ah30Var.b.a("unlinkToDeath", new Object[0]);
                ((xl30) ah30Var.n).b.unlinkToDeath(ah30Var.k, 0);
                ah30Var.n = null;
                ah30Var.g = false;
                return;
            default:
                synchronized (((ah30) this.d).f) {
                    try {
                        if (((ah30) this.d).l.get() > 0 && ((ah30) this.d).l.decrementAndGet() > 0) {
                            ((ah30) this.d).b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        ah30 ah30Var2 = (ah30) this.d;
                        if (ah30Var2.n != null) {
                            ah30Var2.b.a("Unbind from service.", new Object[0]);
                            ah30 ah30Var3 = (ah30) this.d;
                            ah30Var3.a.unbindService(ah30Var3.m);
                            ah30Var2 = (ah30) this.d;
                            ah30Var2.g = false;
                            ah30Var2.n = null;
                            ah30Var2.m = null;
                        }
                        ah30Var2.c();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
