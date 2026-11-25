package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Lfvz;", "Lbl20;", "La6x;", "Lda00;", "", "vuz", "trails-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class fvz extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final /* synthetic */ hys d;
    public final mxt e;
    public final pdf f;
    public final lmz g;
    public final g1s h;
    public List i;
    public Long j;
    public List k;
    public y1x l;

    public fvz(cl00 cl00Var, mxt mxtVar, pdf pdfVar, r53 r53Var, s0o s0oVar, lmz lmzVar, hys hysVar) {
        cl00Var.getClass();
        pdfVar.getClass();
        s0oVar.getClass();
        lmzVar.getClass();
        y9a y9aVar = y9a.b;
        this.c = new b6x(new da00(y9aVar));
        this.d = hysVar;
        this.e = mxtVar;
        this.f = pdfVar;
        this.g = lmzVar;
        g1s g1sVar = cl00Var.g;
        byte b = HttpConstants.CR;
        byte b2 = 21;
        Continuation continuation = null;
        byte b3 = 3;
        byte b4 = 1;
        g1s g1sVarU = oo3.U(j740.v(new nfd(ued.c(j740.v(new m7x(new vpn(new jnu(g1sVar, b), b2), (byte) 4)), new avz(continuation, this, (byte) 0)), s0oVar.b(0L), new n1c(b3, continuation, b4))), a930.G(this), i5w.a, vuz.Hidden);
        this.h = g1sVarU;
        this.i = y9aVar;
        this.k = y9aVar;
        oh4 oh4VarC = ued.c(new vpn(new vpn(ut3.g0(j740.v(new p2d(r53Var.a.g(pqf.h), (byte) 8)), j740.v(s0oVar.b(0L)), new vpn(new jnu(g1sVar, b), b2), new gp2(4, continuation, b3)), (byte) 15), (byte) 16), new avz(continuation, this, b4));
        y61 y61Var = new y61(2, this, fvz.class, "processHighlights", "processHighlights(Lcom/alltrails/base/data/Load;)V", 4, (byte) 23);
        byte b5 = 2;
        uq50.O(new ced(oh4VarC, y61Var, b5), a930.G(this));
        uq50.O(new ced(g1sVarU, new sno(this, continuation, (byte) 26), b5), a930.G(this));
    }

    public final void B6(int i, long j) {
        String value;
        r900 r900Var;
        if (i < 0 || i >= this.k.size()) {
            return;
        }
        s900 s900Var = (s900) this.k.get(i);
        if (s900Var == null || (r900Var = s900Var.a) == null || (value = r900Var.getValue()) == null) {
            value = r900.InfoPermitRequired.getValue();
        }
        String str = value;
        String str2 = s900Var != null ? s900Var.d : null;
        String str3 = s900Var != null ? s900Var.b : null;
        String str4 = s900Var != null ? s900Var.c : null;
        lmz lmzVar = this.g;
        lmzVar.getClass();
        str.getClass();
        lmzVar.a.b(new suz(str, Long.valueOf(i), str2, str4, str3, j));
    }

    public final void C6() {
        List list = this.i;
        if (this.h.b.getValue() != vuz.Hidden) {
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (((s900) it.next()).a == r900.InfoLowCellService) {
                    break;
                } else {
                    i++;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (i < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : list.size();
            ArrayList arrayList = new ArrayList(list);
            arrayList.add(iIntValue, null);
            list = arrayList;
        }
        this.k = list;
        this.c.I4(new lqw((Object) this, (byte) 22));
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (da00) this.c.U4();
    }
}
