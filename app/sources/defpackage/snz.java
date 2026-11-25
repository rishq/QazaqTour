package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lsnz;", "Lbl20;", "h38", "enz", "trails-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class snz extends bl20 {
    public final om9 c;
    public final s9 d;
    public final ybp e;
    public final ene f;
    public final vhi g;
    public final x7s h;
    public final s0o i;
    public final yif j;
    public final long k;
    public final e6x l;
    public final g1s m;
    public final e6x n;
    public final g1s o;
    public final e6x p;
    public final g1s q;
    public final e6x r;
    public final g1s s;
    public final vpn t;
    public final bps u;

    public snz(cl00 cl00Var, spu spuVar, om9 om9Var, s9 s9Var, ybp ybpVar, ene eneVar, vhi vhiVar, x7s x7sVar, s0o s0oVar, yif yifVar, euw euwVar) {
        cl00Var.getClass();
        spuVar.getClass();
        om9Var.getClass();
        s9Var.getClass();
        ybpVar.getClass();
        eneVar.getClass();
        x7sVar.getClass();
        s0oVar.getClass();
        yifVar.getClass();
        this.c = om9Var;
        this.d = s9Var;
        this.e = ybpVar;
        this.f = eneVar;
        this.g = vhiVar;
        this.h = x7sVar;
        this.i = s0oVar;
        this.j = yifVar;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.k = ((Number) objH).longValue();
        e6x e6xVarO = al6.O(tnz.a);
        this.l = e6xVarO;
        g1s g1sVarS = oo3.s(e6xVarO);
        this.m = g1sVarS;
        e6x e6xVarO2 = al6.O(xey.a);
        this.n = e6xVarO2;
        this.o = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(un9.a);
        this.p = e6xVarO3;
        g1s g1sVarS2 = oo3.s(e6xVarO3);
        this.q = g1sVarS2;
        e6x e6xVarO4 = al6.O(Boolean.TRUE);
        this.r = e6xVarO4;
        this.s = oo3.s(e6xVarO4);
        jnu jnuVar = new jnu(g1sVarS, (byte) 7);
        byte b = HttpConstants.CR;
        this.t = new vpn(jnuVar, b);
        this.u = new bps();
        g1s g1sVar = cl00Var.g;
        byte b2 = 21;
        ycd ycdVarV = j740.v(new m7x(new vpn(new jnu(g1sVar, b), b2), (byte) 3));
        byte b3 = 6;
        Continuation continuation = null;
        byte b4 = 0;
        ln1.f0(a930.G(this), null, null, new s1z(this, ycdVarV, oo3.T(ued.c(new atu(ycdVarV, b3), new jnz(continuation, this, b4)), a930.G(this), i5w.a), continuation, (byte) 2), 3);
        vpn vpnVar = new vpn(new jnu(g1sVar, b), b2);
        ycd ycdVarV2 = j740.v(new vpn(new jnu(g1sVarS2, b3), (byte) 14));
        oh4 oh4VarA = ued.a(j740.v(new m7x(vpnVar, (byte) 1)), new sey(euwVar, continuation, b4));
        ws10 ws10Var = ((s9) euwVar.e).a.k;
        ws10Var.getClass();
        ced cedVar = new ced(j740.v(ued.c(((r8f) euwVar.d).a.g(ghu.h), new pey(null, ycdVarV2, j740.v(new nfd(vpnVar, j740.v(new vog(((p320) ((o220) euwVar.f)).d(ws10Var.p()), (byte) 3)), new e6m(3, continuation, (byte) 22))), oh4VarA, euwVar))), new egt(euwVar, continuation, (byte) 27));
        byte b5 = 2;
        uq50.O(new ced(cedVar, new zmz(this, continuation, b5), b5), a930.G(this));
    }

    public static vn9 B6(vn9 vn9Var, k9p k9pVar, List list) {
        nn9 nn9Var;
        ArrayList arrayListL = iz4.l(vn9Var);
        Object obj = null;
        i9p i9pVar = k9pVar instanceof i9p ? (i9p) k9pVar : null;
        if (i9pVar != null && (nn9Var = i9pVar.b) != null) {
            arrayListL.add(yg8.e0(nn9Var));
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(yg8.e0(((l22) it.next()).b));
        }
        arrayListL.addAll(arrayList);
        for (Object obj2 : arrayListL) {
            vn9 vn9Var2 = (vn9) obj2;
            if ((vn9Var2 instanceof rn9) || (vn9Var2 instanceof sn9)) {
                obj = obj2;
                break;
            }
        }
        vn9 vn9Var3 = (vn9) obj;
        if (vn9Var3 != null) {
            return vn9Var3;
        }
        pn9 pn9Var = pn9.a;
        return arrayListL.contains(pn9Var) ? pn9Var : vn9Var;
    }
}
