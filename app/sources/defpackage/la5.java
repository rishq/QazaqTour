package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class la5 extends bl20 implements a6x, hxa {
    public final /* synthetic */ b6x c;
    public final /* synthetic */ dl20 d;
    public final chg e;
    public final anc f;
    public final ox50 g;
    public final i710 h;
    public final hz0 i;
    public final c06 j;
    public final e6x k;
    public final m4w l;
    public final sb60 m;
    public String n;
    public final e6x o;
    public final e1s p;

    public la5(chg chgVar, anc ancVar, ox50 ox50Var, i710 i710Var, hz0 hz0Var, c06 c06Var) {
        i710Var.getClass();
        hz0Var.getClass();
        this.c = new b6x(new f45(false, false, false, false));
        Continuation continuation = null;
        this.d = new dl20(null, 3);
        this.e = chgVar;
        this.f = ancVar;
        this.g = ox50Var;
        this.h = i710Var;
        this.i = hz0Var;
        this.j = c06Var;
        e6x e6xVarO = al6.O(null);
        this.k = e6xVarO;
        m4w m4wVarC = cn1.c(1, 0, null, 6);
        this.l = m4wVarC;
        sb60 sb60Var = new sb60(new ft4(1, this, la5.class, "onCommentSummaryUpdated", "onCommentSummaryUpdated(Lcom/qazaqtour/qazaqtour/community/reactions/model/comments/CommentSummary;)V", 0, (byte) 6));
        this.m = sb60Var;
        e6x e6xVarO2 = al6.O(jaa.b);
        this.o = e6xVarO2;
        this.p = oo3.T(new nfd(new a9(ued.c(new w8b(m4wVarC, (byte) 1), new v8(continuation, this, HttpConstants.CR)), this, (byte) 14), e6xVarO2, new d90(this, continuation, (byte) 4)), a930.G(this), i5w.b);
        uq50.O(new ced(new nfd((e1s) sb60Var.e, (e1s) sb60Var.g, ha5.b), new ga5(this, continuation, (byte) 1), (byte) 2), a930.G(this));
        uq50.O(new ced(e6xVarO, new ga5(this, continuation, (byte) 0), (byte) 2), a930.G(this));
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final f45 U4() {
        return (f45) this.c.U4();
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.d.K2(function0);
    }
}
