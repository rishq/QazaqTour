package defpackage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001\u0006¨\u0006\u0007"}, d2 = {"Lanj;", "Lbl20;", "Lhxa;", "Lymj;", "La6x;", "Ldnj;", "e38", "trails-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class anj extends bl20 implements hxa, a6x {
    public final /* synthetic */ dl20 c;
    public final /* synthetic */ b6x d;
    public final ti00 e;
    public final om9 f;
    public final kpe g;
    public final s9 h;
    public final xib i;
    public final dpe j;
    public final io6 k;
    public final long l;

    public anj(ti00 ti00Var, spu spuVar, om9 om9Var, kpe kpeVar, s9 s9Var, xib xibVar, dpe dpeVar, io6 io6Var) {
        ti00Var.getClass();
        spuVar.getClass();
        om9Var.getClass();
        kpeVar.getClass();
        s9Var.getClass();
        dpeVar.getClass();
        io6Var.getClass();
        Continuation continuation = null;
        this.c = new dl20(null, 3);
        this.d = new b6x(new dnj(false, false, false, bnj.c, pm9.c));
        this.e = ti00Var;
        this.f = om9Var;
        this.g = kpeVar;
        this.h = s9Var;
        this.i = xibVar;
        this.j = dpeVar;
        this.k = io6Var;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.l = ((Number) objH).longValue();
        ln1.f0(a930.G(this), null, null, new a47((bl20) this, continuation, (byte) 6), 3);
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final dnj U4() {
        return (dnj) this.d.U4();
    }

    public final void C6() {
        Object value;
        b6x b6xVar = this.d;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((dnj) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, dnj.c(U4(), false, false, false, null, null, 27)));
        this.i.a.b(new ic4(null, Long.valueOf(this.l), 1));
    }

    public final void D6() {
        E6(sw0.CellCoverageCallout);
    }

    public final void E6(sw0 sw0Var) {
        dl20 dl20Var = this.c;
        dl20Var.getClass();
        xmj xmjVar = new xmj(sw0Var);
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(xmjVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) xmjVar, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
