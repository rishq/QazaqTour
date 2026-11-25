package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pg8 implements s0o {
    public final rz a;
    public final g1s b;
    public final qhn c;

    public pg8(rz rzVar, ozq ozqVar, to6 to6Var, q0b q0bVar) {
        lxm lxmVar;
        Object next;
        ozqVar.getClass();
        to6Var.getClass();
        this.a = rzVar;
        hg8 hg8Var = hg8.b;
        wn7 wn7Var = new wn7(ozqVar.b(hg8Var, ""), (byte) 14);
        String str = (String) ozqVar.a(hg8Var, "", kzq.Apply);
        str.getClass();
        Continuation continuation = null;
        str = str.equals("") ? null : str;
        int i = 3;
        if (str != null) {
            Iterator it = iz4.j(hxm.c, ixm.c, kxm.c, gxm.c, jxm.c).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((lxm) next).a.equals(str));
            lxmVar = (lxm) next;
        } else {
            lxmVar = null;
        }
        c56 c56Var = i5w.a;
        g1s g1sVarU = oo3.U(wn7Var, to6Var, c56Var, lxmVar);
        ycd ycdVarV = j740.v(new nfd(rzVar.c(), g1sVarU, new fd(i, continuation, (byte) 9)));
        Object obj = (lxm) g1sVarU.b.getValue();
        g1s g1sVarU2 = oo3.U(ycdVarV, to6Var, c56Var, obj == null ? jxm.c : obj);
        this.b = g1sVarU2;
        this.c = cn1.j(j740.v(new qz(g1sVarU2, (byte) 21)), h.b).E(q0bVar);
    }

    @Override // defpackage.s0o
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.s0o
    public final ycd b(long j) {
        return j740.v(new ced(o41.t(new qz(this.b, (byte) 20), j), new ig8(this, null, (byte) 1)));
    }

    @Override // defpackage.s0o
    public final ycd c() {
        return j740.v(new ced(o41.t(this.b, 0L), new ig8(this, null, (byte) 0)));
    }

    @Override // defpackage.s0o
    public final qhn d() {
        return this.c;
    }

    @Override // defpackage.s0o
    public final boolean isConnected() {
        return ((lxm) this.b.b.getValue()).c();
    }

    @Override // defpackage.s0o
    public final void start() {
        this.a.start();
    }
}
