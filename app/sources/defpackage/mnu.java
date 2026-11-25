package defpackage;

import android.content.Intent;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mnu extends bl20 implements mmu, a6x, hxa {
    public final /* synthetic */ b6x c;
    public final /* synthetic */ dl20 d;
    public final ybp e;
    public final zt9 f;
    public final onu g;
    public final yif h;
    public final l4i i;
    public final qmu j;
    public final i51 k;
    public final hz0 l;
    public final tfj m;
    public final e6x n;
    public final g1s o;
    public y1x p;

    public mnu(ybp ybpVar, zt9 zt9Var, onu onuVar, yif yifVar, l4i l4iVar, qmu qmuVar, i51 i51Var, hz0 hz0Var, tfj tfjVar) {
        ybpVar.getClass();
        yifVar.getClass();
        l4iVar.getClass();
        qmuVar.getClass();
        hz0Var.getClass();
        tfjVar.getClass();
        bpy bpyVar = new bpy(R.string.saved_parks_search_hint);
        ymu ymuVar = ymu.RecentlyAdded;
        b6x b6xVar = new b6x(new nnu(new umu("", bpyVar, false, isg.H(new xmu(ymuVar, new bpy(R.string.saved_parks_sort_recently_added)), new xmu(ymu.Name, new bpy(R.string.saved_parks_sort_name))), ymuVar, false), isg.H(new v6p[0]), new anu(false, null, 31), true, fap.a));
        this.c = b6xVar;
        this.d = new dl20(null, 3);
        this.e = ybpVar;
        this.f = zt9Var;
        this.g = onuVar;
        this.h = yifVar;
        this.i = l4iVar;
        this.j = qmuVar;
        this.k = i51Var;
        this.l = hz0Var;
        this.m = tfjVar;
        e6x e6xVarO = al6.O("");
        this.n = e6xVarO;
        g1s g1sVarU = oo3.U(ybpVar.e(), a930.G(this), new t4x(5000L, Long.MAX_VALUE), y9a.b);
        this.o = g1sVarU;
        uq50.O(ut3.f0(g1sVarU, e6xVarO, j740.v(new jnu(b6xVar.d, (byte) 0)), ((zif) yifVar).a(ffe.b), new knu(this, null)), a930.G(this));
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final nnu U4() {
        return (nnu) this.c.U4();
    }

    @Override // defpackage.i2v
    public final void C5() {
        String str = U4().b.a;
        e6x e6xVar = this.n;
        e6xVar.getClass();
        e6xVar.m(null, str);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.d.K2(function0);
    }

    @Override // defpackage.mmu
    public final void L0(long j) {
        ln1.f0(a930.G(this), null, null, new lv8(this, j, null, HttpConstants.CR), 3);
    }

    @Override // defpackage.mmu
    public final void P2(long j) {
        Object value;
        nnu nnuVarU4;
        ln1.f0(a930.G(this), null, null, new lnu(this, j, null, (byte) 1), 3);
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((nnu) b6xVar.U4()).getClass();
            nnuVarU4 = U4();
            this.g.getClass();
        } while (!e6xVar.k(value, onu.j(nnuVarU4)));
    }

    @Override // defpackage.i2v
    public final void T(boolean z) {
        this.c.I4(new le2(this, z, (byte) 11));
    }

    @Override // defpackage.mmu
    public final void T1() {
        dl20 dl20Var = this.d;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        dnu dnuVar = dnu.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(dnuVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) dnuVar, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.mmu
    public final void i1() {
        dl20 dl20Var = this.d;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        cnu cnuVar = cnu.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(cnuVar);
        }
        Continuation continuation = null;
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) cnuVar, continuation, (byte) 29), 3);
        ln1.f0(a930.G(this), null, null, new sno(this, continuation, (byte) 18), 3);
    }

    @Override // defpackage.mmu
    public final void i6(long j) {
        Object value;
        nnu nnuVarU4;
        ln1.f0(a930.G(this), null, null, new lnu(this, j, null, (byte) 0), 3);
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((nnu) b6xVar.U4()).getClass();
            nnuVarU4 = U4();
            this.g.getClass();
        } while (!e6xVar.k(value, onu.j(nnuVarU4)));
    }

    @Override // defpackage.mmu
    public final void s2() {
        Object value;
        nnu nnuVarU4;
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((nnu) b6xVar.U4()).getClass();
            nnuVarU4 = U4();
            this.g.getClass();
        } while (!e6xVar.k(value, onu.j(nnuVarU4)));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.mmu
    public final void w0(long j) {
        Object next;
        iap eapVar;
        iap iapVar;
        nnu nnuVarC;
        b6x b6xVar;
        e6x e6xVar;
        Object value;
        this.l.b(new kcp(yo0.SavedListView, null, null, String.valueOf(j)));
        Iterator it = ((Iterable) this.o.b.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!q6p.b(((e60) next).a.a, j));
        e60 e60Var = (e60) next;
        if (e60Var != null) {
            i9p i9pVar = e60Var.b;
            long j2 = e60Var.a.a;
            nn9 nn9Var = i9pVar.b;
            if (nn9Var != null) {
                if (nn9Var instanceof fn9) {
                    eapVar = new gap(j2, i9pVar.c.a);
                } else {
                    if (!(nn9Var instanceof gn9)) {
                        if ((nn9Var instanceof kn9) || (nn9Var instanceof in9)) {
                            eapVar = new eap(j2);
                        } else if ((nn9Var instanceof ln9) || (nn9Var instanceof mn9)) {
                            iapVar = null;
                        }
                        if (iapVar != null) {
                            tfj.i(this.m, "SavedParksViewModel", u.j("park card download button click: showing dialog ", tos.a.b(iapVar.getClass()).A(), " for park ", q6p.d(j)), null, 12);
                            nnu nnuVarU4 = U4();
                            this.g.getClass();
                            nnuVarU4.getClass();
                            nnuVarC = nnu.c(nnuVarU4, null, null, null, iapVar, 15);
                            b6xVar = this.c;
                            b6xVar.getClass();
                            e6xVar = b6xVar.c;
                            do {
                                value = e6xVar.getValue();
                                ((nnu) b6xVar.U4()).getClass();
                            } while (!e6xVar.k(value, nnuVarC));
                            return;
                        }
                        return;
                    }
                    eapVar = new hap(j2);
                }
                iapVar = eapVar;
                if (iapVar != null) {
                    tfj.i(this.m, "SavedParksViewModel", u.j("park card download button click: showing dialog ", tos.a.b(iapVar.getClass()).A(), " for park ", q6p.d(j)), null, 12);
                    nnu nnuVarU5 = U4();
                    this.g.getClass();
                    nnuVarU5.getClass();
                    nnuVarC = nnu.c(nnuVarU5, null, null, null, iapVar, 15);
                    b6xVar = this.c;
                    b6xVar.getClass();
                    e6xVar = b6xVar.c;
                    do {
                        value = e6xVar.getValue();
                        ((nnu) b6xVar.U4()).getClass();
                    } while (!e6xVar.k(value, nnuVarC));
                    return;
                }
                return;
            }
            k530.a();
        }
    }

    @Override // defpackage.mmu
    public final void y() {
        rmu rmuVar = (rmu) this.j;
        SavedActivity savedActivity = rmuVar.a;
        int i = HomepageActivity.O1;
        f7w f7wVar = ((s5w) rmuVar.c.b.b.getValue()).f;
        Intent intent = new Intent(savedActivity, (Class<?>) HomepageActivity.class);
        if (f7wVar != null) {
            intent.putExtra("RequestedSheetStateKey", f7wVar);
        }
        intent.setFlags(268468224);
        savedActivity.startActivity(intent);
    }

    @Override // defpackage.i2v
    public final void z0() {
        e6x e6xVar = this.n;
        e6xVar.getClass();
        e6xVar.m(null, "");
    }

    @Override // defpackage.i2v
    public final void z2(String str) {
        e6x e6xVar = this.n;
        e6xVar.getClass();
        e6xVar.m(null, str);
        this.c.I4(new lgt(this, str, (byte) 23));
    }

    @Override // defpackage.i2v
    public final void M1() {
    }
}
