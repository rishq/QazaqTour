package defpackage;

import com.alltrails.invalid.localmunity.service.feed.models.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ofw {
    public final hz0 a;
    public final rz0 b;
    public final hm2 c;
    public final a5j d;

    public ofw(hz0 hz0Var, rz0 rz0Var, hm2 hm2Var, a5j a5jVar) {
        hz0Var.getClass();
        rz0Var.getClass();
        hm2Var.getClass();
        a5jVar.getClass();
        this.a = hz0Var;
        this.b = rz0Var;
        this.c = hm2Var;
        this.d = a5jVar;
    }

    public final pz0 a(a aVar) {
        blc feedItemData;
        wq10 user;
        a.b bVar = aVar instanceof a.b ? (a.b) aVar : null;
        return this.b.a(new pc0((Long) null, 0, aVar, this.c.k.r((bVar == null || (feedItemData = bVar.getFeedItemData()) == null || (user = feedItemData.getUser()) == null) ? 0L : user.getRemoteId()) ? af0.IndividualFirstPartyPost : af0.IndividualThirdPartyPost, (of0) null, 49));
    }

    public final void b(pz0 pz0Var, q15 q15Var) {
        q15Var.getClass();
        vlc.a.C0099a c0099aA = this.d.a();
        String strM556toStringimpl = jys.m556toStringimpl(q15Var.m626getIdDKY8Xjw());
        String strValueOf = String.valueOf(q15Var.getAuthor().getRemoteId());
        String text = q15Var.getText();
        af0 af0Var = pz0Var.l;
        long j = pz0Var.d;
        long j2 = pz0Var.f;
        long j3 = pz0Var.e;
        boolean zR = this.c.k.r(q15Var.getAuthor().getRemoteId());
        String str = pz0Var.c;
        qf0 qf0Var = pz0Var.j;
        long j4 = pz0Var.m;
        long j5 = pz0Var.i;
        this.a.b(new a65(strM556toStringimpl, strValueOf, text, af0Var, j, c0099aA != null ? c0099aA.getName() : null, c0099aA != null ? c0099aA.getId() : null, c0099aA != null ? c0099aA.getType() : null, j2, j3, zR, Long.valueOf(j5), str, qf0Var, j4));
    }

    public final void c(pz0 pz0Var, q15 q15Var) {
        q15Var.getClass();
        vlc.a.C0099a c0099aA = this.d.a();
        String strM556toStringimpl = jys.m556toStringimpl(q15Var.m626getIdDKY8Xjw());
        String text = q15Var.getText();
        af0 af0Var = pz0Var.l;
        long j = pz0Var.d;
        long j2 = pz0Var.f;
        long j3 = pz0Var.e;
        String str = pz0Var.c;
        qf0 qf0Var = pz0Var.j;
        long j4 = pz0Var.m;
        long j5 = pz0Var.i;
        this.a.b(new c65(strM556toStringimpl, text, af0Var, j, c0099aA != null ? c0099aA.getName() : null, c0099aA != null ? c0099aA.getId() : null, c0099aA != null ? c0099aA.getType() : null, j2, j3, Long.valueOf(j5), str, qf0Var, j4));
    }
}
