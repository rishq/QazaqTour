package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class om30 extends jm30 {
    public final /* synthetic */ hey c;
    public final /* synthetic */ bh30 d;
    public final /* synthetic */ ah30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om30(ah30 ah30Var, hey heyVar, hey heyVar2, bh30 bh30Var) {
        super(heyVar);
        this.e = ah30Var;
        this.c = heyVar2;
        this.d = bh30Var;
    }

    @Override // defpackage.jm30
    public final void b() {
        synchronized (this.e.f) {
            try {
                ah30 ah30Var = this.e;
                hey heyVar = this.c;
                ah30Var.e.add(heyVar);
                heyVar.a.addOnCompleteListener(new g620((Object) ah30Var, (Object) heyVar, (byte) 4));
                if (this.e.l.getAndIncrement() > 0) {
                    this.e.b.a("Already connected to the service.", new Object[0]);
                }
                ah30.b(this.e, this.d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
