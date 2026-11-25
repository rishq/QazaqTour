package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jj00 extends bl20 {
    public final aot c;
    public final kgt d;
    public final iet e;
    public final mgt f;
    public final long g;
    public final eit h;
    public final ast i;
    public final sfk j;
    public final jht k;
    public final q0b l;
    public final gif m;
    public final shs n;
    public final xst o;
    public final mgl p;
    public final mgl q;
    public final mgl r;
    public final mgl s;
    public final mgl t;
    public final mgl u;
    public fet v;
    public final al5 w;
    public final hpr x;
    public final nhn y;

    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, yo6] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public jj00(yy3 yy3Var, aot aotVar, kgt kgtVar, iet ietVar, mgt mgtVar, long j, eit eitVar, hm2 hm2Var, ast astVar, sfk sfkVar, jht jhtVar, q0b q0bVar, gif gifVar, shs shsVar, xst xstVar) {
        ?? r2;
        aotVar.getClass();
        kgtVar.getClass();
        ietVar.getClass();
        mgtVar.getClass();
        eitVar.getClass();
        hm2Var.getClass();
        astVar.getClass();
        sfkVar.getClass();
        jhtVar.getClass();
        shsVar.getClass();
        xstVar.getClass();
        this.c = aotVar;
        this.d = kgtVar;
        this.e = ietVar;
        this.f = mgtVar;
        this.g = j;
        this.h = eitVar;
        this.i = astVar;
        this.j = sfkVar;
        this.k = jhtVar;
        this.l = q0bVar;
        this.m = gifVar;
        this.n = shsVar;
        this.o = xstVar;
        Continuation continuation = null;
        new mgl(null);
        mgl mglVar = new mgl();
        this.p = mglVar;
        this.q = mglVar;
        mgl mglVar2 = new mgl(Boolean.FALSE);
        this.r = mglVar2;
        this.s = mglVar2;
        mgl mglVar3 = new mgl();
        this.t = mglVar3;
        this.u = mglVar3;
        al5 al5Var = new al5();
        this.w = al5Var;
        hpr hprVar = new hpr();
        this.x = hprVar;
        byte b = 1;
        this.y = new nhn(hprVar, (byte) 1);
        long j2 = yy3Var.b;
        long j3 = yy3Var.c;
        pjt pjtVar = (pjt) yy3Var.d;
        byte b2 = 0;
        if (hzg.J(Long.valueOf(j2))) {
            r2 = 0;
            al5Var.a(new pin(cn1.j(new cgu(new yrt(astVar, j2, continuation, (byte) 0)), h.b), b2).l(q0bVar).g(gifVar).h(new qbz(new zd00(this, pjtVar, (byte) 4), (byte) 6), new qbz(new cj00(this, b), (byte) 7)));
        } else {
            r2 = 0;
            ln1.f0(a930.G(this), null, null, new ji1((Object) this, j3, (Object) pjtVar, (Continuation) null, (byte) 27), 3);
        }
        ln1.f0(a930.G(this), r2, r2, new ij00(this, r2, b2), 3);
        ln1.f0(a930.G(this), r2, r2, new ij00(this, r2, b), 3);
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.w.dispose();
    }

    public final mgl B6() {
        return this.s;
    }

    public final qgn C6() {
        return this.y;
    }

    public final mgl D6() {
        return this.u;
    }

    public final void E6(fet fetVar, pjt pjtVar) {
        this.v = fetVar;
        float rating = fetVar.getRating();
        aot aotVar = this.c;
        aotVar.h = false;
        aotVar.e.k(Float.valueOf(rating));
        String commentOriginal = fetVar.getCommentOriginal();
        if (commentOriginal == null) {
            commentOriginal = fetVar.getComment();
        }
        mgl mglVar = this.d.g;
        if (commentOriginal == null) {
            commentOriginal = "";
        }
        mglVar.k(commentOriginal);
        this.e.C6(fetVar);
        this.f.C6(fetVar);
        Long lValueOf = Long.valueOf(fetVar.getRemoteId());
        Long lValueOf2 = Long.valueOf(fetVar.getAssociatedRecordingRemoteId());
        pjtVar.getClass();
        this.h.a(pjtVar, lValueOf, lValueOf2, Long.valueOf(this.g), null, null, qr0.TrailDetails);
    }
}
