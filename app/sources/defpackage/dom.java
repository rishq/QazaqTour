package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dom implements hhm, eum {
    public final ecf b;
    public final und c;
    public final wv d;
    public final swf e;
    public final e6x f;
    public final g1s g;
    public final e6x h;
    public final e6x i;
    public final ycd j;

    public dom(vs5 vs5Var, ecf ecfVar, und undVar, x7s x7sVar, wv wvVar, io6 io6Var, mr4 mr4Var, swf swfVar) {
        undVar.getClass();
        x7sVar.getClass();
        io6Var.getClass();
        this.b = ecfVar;
        this.c = undVar;
        this.d = wvVar;
        this.e = swfVar;
        e6x e6xVarO = al6.O(gom.a);
        this.f = e6xVarO;
        this.g = oo3.s(e6xVarO);
        Continuation continuation = null;
        this.h = al6.O(null);
        this.i = al6.O(null);
        this.j = j740.v(new a90(oo3.r(((pcz) x7sVar).H), (byte) 16));
        ln1.f0(mr4Var, io6Var, null, new wnm(this, continuation, (byte) 0), 2);
        ln1.f0(mr4Var, io6Var, null, new wnm(this, continuation, (byte) 1), 2);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        if (fhmVar instanceof e68) {
            this.h.l(((e68) fhmVar).b);
        } else if (fhmVar instanceof rkm) {
            this.i.l(((rkm) fhmVar).b.a());
        }
    }

    @Override // defpackage.eum
    public final bum a(bum bumVar, Object obj) {
        jom jomVar = (jom) obj;
        jomVar.getClass();
        return bum.a(bumVar, null, null, jomVar, false, null, 27);
    }

    @Override // defpackage.eum
    public final ycd b() {
        return this.g;
    }
}
