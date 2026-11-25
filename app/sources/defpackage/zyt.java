package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zyt implements hhm, uo6 {
    public static final long j;
    public static final /* synthetic */ int k = 0;
    public final p9b b;
    public final zt9 c;
    public final x66 d;
    public mr4 e;
    public final e6x f;
    public final e6x g;
    public g1s h;
    public y1x i;

    static {
        vu9 vu9Var = wu9.c;
        j = bb20.G0(5, cv9.SECONDS);
    }

    public zyt(p9b p9bVar, zt9 zt9Var, x66 x66Var) {
        this.b = p9bVar;
        this.c = zt9Var;
        this.d = x66Var;
        Boolean bool = Boolean.FALSE;
        this.f = al6.O(bool);
        this.g = al6.O(bool);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        Continuation continuation = null;
        if (fhmVar.equals(xyt.b)) {
            this.f.m(null, Boolean.TRUE);
            return;
        }
        if (!fhmVar.equals(yyt.b)) {
            if (fhmVar.equals(wyt.b)) {
                a();
                return;
            } else {
                if (fhmVar instanceof qkm) {
                    this.g.m(null, Boolean.valueOf(((qkm) fhmVar).b instanceof tkm));
                    return;
                }
                return;
            }
        }
        if (((Boolean) ((ozq) this.b.c).a(ikm.b, Boolean.FALSE, kzq.Apply)).booleanValue() || this.i != null) {
            return;
        }
        mr4 mr4Var = this.e;
        if (mr4Var != null) {
            this.i = ln1.f0(mr4Var, null, null, new egt(this, continuation, (byte) 5), 3);
        } else {
            Intrinsics.l("coroutineScope");
            throw null;
        }
    }

    public final void a() {
        g1s g1sVar = this.h;
        if (g1sVar == null) {
            Intrinsics.l("shouldShowRouteDetailsIndicator");
            throw null;
        }
        if (((Boolean) g1sVar.b.getValue()).booleanValue()) {
            ((ozq) this.b.c).f(ikm.b, Boolean.TRUE, kzq.Commit);
            y1x y1xVar = this.i;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            this.i = null;
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        this.e = mr4Var;
        this.h = oo3.U(ued.c(this.d.a.a(ggc.NavigatorSwipeIndicator), new k1g((Continuation) null, (Object) this, (byte) 25)), mr4Var, new t4x(5000L, Long.MAX_VALUE), Boolean.FALSE);
    }
}
