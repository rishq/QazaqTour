package defpackage;

import kotlin.Unit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class n7h extends u7h implements le5 {
    public final boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7h(m7h m7hVar) {
        super(true);
        boolean z = true;
        P(m7hVar);
        Unsafe unsafe = rp.a;
        long j = u7h.c;
        sk4 sk4Var = (sk4) unsafe.getObjectVolatile(this, j);
        tk4 tk4Var = sk4Var instanceof tk4 ? (tk4) sk4Var : null;
        if (tk4Var == null) {
            z = false;
            break;
        }
        u7h u7hVarI = tk4Var.i();
        while (!u7hVarI.J()) {
            sk4 sk4Var2 = (sk4) rp.a.getObjectVolatile(u7hVarI, j);
            tk4 tk4Var2 = sk4Var2 instanceof tk4 ? (tk4) sk4Var2 : null;
            if (tk4Var2 == null) {
                z = false;
                break;
            }
            u7hVarI = tk4Var2.i();
        }
        this.e = z;
    }

    @Override // defpackage.u7h
    public final boolean J() {
        return this.e;
    }

    @Override // defpackage.u7h
    public final boolean K() {
        return true;
    }

    public final boolean f0() {
        return S(Unit.a);
    }

    public final boolean g0(Throwable th) {
        return S(new gf5(th, false));
    }
}
