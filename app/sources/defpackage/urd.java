package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class urd implements hso {
    public final hz0 b;

    public urd(hz0 hz0Var) {
        hz0Var.getClass();
        this.b = hz0Var;
    }

    @Override // defpackage.hso
    public final void R2(p3h p3hVar) {
        String str = p3hVar.a;
        Long l = p3hVar.b;
        this.b.b(new dsd(p3hVar.c, p3hVar.f, p3hVar.e, p3hVar.d, str, l));
    }

    @Override // defpackage.hso
    public final void g2(long j) {
        ae0 ae0Var = ae0.ForYouPageMainPage;
        kl0 kl0Var = kl0.ForYouPage;
        this.b.b(new fhu(ae0Var, null, Long.valueOf(j), ol0.Trail, null, null, kl0Var, null, 834));
    }

    @Override // defpackage.hso
    public final void t6(long j) {
        this.b.b(new chz(ov0.ForYouPage, ae0.ForYouPageMainPage, null, null, null, null, null, null, null, cv0.Card, String.valueOf(j), 1703929));
    }
}
