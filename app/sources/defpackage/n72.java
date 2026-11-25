package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n72 extends b2p implements txs {
    public static final ij u = new ij((byte) 3);
    public mj6 f;
    public final e6x g = al6.O(new bhw(0));
    public final uhl h;
    public final fqw i;
    public final uhl j;
    public l72 k;
    public b2p l;
    public Function1 m;
    public Function1 n;
    public zh6 o;
    public int p;
    public boolean q;
    public final uhl r;
    public final uhl s;
    public final uhl t;

    public n72(rcg rcgVar, u1s u1sVar) {
        vlf vlfVar = vlf.t;
        this.h = b.d(null, vlfVar);
        this.i = b.a(1.0f);
        this.j = b.d(null, vlfVar);
        h72 h72Var = h72.a;
        this.k = h72Var;
        this.m = u;
        this.o = ofj.h;
        this.p = 1;
        this.r = b.d(h72Var, vlfVar);
        this.s = b.d(rcgVar, vlfVar);
        this.t = b.d(u1sVar, vlfVar);
    }

    @Override // defpackage.b2p
    public final void a(float f) {
        this.i.h(f);
    }

    @Override // defpackage.b2p
    public final void b(wz4 wz4Var) {
        ((nqw) this.j).setValue(wz4Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.txs
    public final void d() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            if (this.f == null) {
                yrx yrxVarF = ln1.f();
                pi9 pi9Var = pi9.a;
                mj6 mj6VarJ = al6.J(f.d(yrxVarF, boj.a.e));
                this.f = mj6VarJ;
                b2p b2pVar = this.l;
                Object[] objArr = 0;
                txs txsVar = b2pVar instanceof txs ? (txs) b2pVar : null;
                if (txsVar != null) {
                    txsVar.d();
                }
                if (this.q) {
                    pcg pcgVarA = rcg.a((rcg) ((nqw) this.s).getValue());
                    pcgVarA.b = ((u1s) ((nqw) this.t).getValue()).b;
                    pcgVarA.x = null;
                    rcg rcgVarA = pcgVarA.a();
                    Drawable drawableB = g.b(rcgVarA, rcgVarA.z, rcgVarA.D.j);
                    l(new j72(drawableB != null ? j(drawableB) : null));
                } else {
                    ln1.f0(mj6VarJ, null, null, new ra0((Object) this, (Continuation) (objArr == true ? 1 : 0), (byte) 2), 3);
                }
            }
            Unit unit = Unit.a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.b2p
    public final long g() {
        b2p b2pVar = (b2p) ((nqw) this.h).getValue();
        if (b2pVar != null) {
            return b2pVar.g();
        }
        return 9205357640488583168L;
    }

    @Override // defpackage.b2p
    public final void h(yr9 yr9Var) {
        bhw bhwVar = new bhw(yr9Var.e());
        e6x e6xVar = this.g;
        e6xVar.getClass();
        e6xVar.m(null, bhwVar);
        b2p b2pVar = (b2p) ((nqw) this.h).getValue();
        if (b2pVar != null) {
            b2pVar.e(yr9Var, yr9Var.e(), this.i.g(), (wz4) ((nqw) this.j).getValue());
        }
    }

    @Override // defpackage.txs
    public final void i() {
        mj6 mj6Var = this.f;
        if (mj6Var != null) {
            al6.Z(mj6Var, null);
        }
        this.f = null;
        Object obj = this.l;
        txs txsVar = obj instanceof txs ? (txs) obj : null;
        if (txsVar != null) {
            txsVar.i();
        }
    }

    public final b2p j(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? a930.b(new l61(((BitmapDrawable) drawable).getBitmap()), this.p) : new gs9(drawable.mutate());
    }

    @Override // defpackage.txs
    public final void k() {
        mj6 mj6Var = this.f;
        if (mj6Var != null) {
            al6.Z(mj6Var, null);
        }
        this.f = null;
        Object obj = this.l;
        txs txsVar = obj instanceof txs ? (txs) obj : null;
        if (txsVar != null) {
            txsVar.k();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    public final void l(l72 l72Var) {
        wcg wcgVar;
        b2p b2pVarA;
        Function1 function1;
        Object objA;
        txs txsVar;
        txs txsVar2;
        l72 l72Var2 = this.k;
        l72 l72Var3 = (l72) this.m.invoke(l72Var);
        this.k = l72Var3;
        ((nqw) this.r).setValue(l72Var3);
        if (!(l72Var3 instanceof k72)) {
            if (l72Var3 instanceof i72) {
                wcgVar = ((i72) l72Var3).b;
            } else {
                b2pVarA = null;
            }
            if (b2pVarA == null) {
                b2pVarA = l72Var3.a();
            }
            this.l = b2pVarA;
            ((nqw) this.h).setValue(b2pVarA);
            if (this.f != null && l72Var2.a() != l72Var3.a()) {
                objA = l72Var2.a();
                if (objA instanceof txs) {
                    txsVar = (txs) objA;
                } else {
                    txsVar = null;
                }
                if (txsVar != null) {
                    txsVar.k();
                }
                Object objA2 = l72Var3.a();
                txsVar2 = objA2 instanceof txs ? (txs) objA2 : null;
                if (txsVar2 != null) {
                    txsVar2.d();
                }
            }
            function1 = this.n;
            if (function1 != null) {
                function1.invoke(l72Var3);
            }
        }
        wcgVar = ((k72) l72Var3).b;
        mp00 mp00VarA = wcgVar.b().j.a(e78.a, wcgVar);
        if (mp00VarA instanceof mz6) {
            b2pVarA = new kz6(l72Var2 instanceof j72 ? l72Var2.a() : null, l72Var3.a(), this.o, ((mz6) mp00VarA).b, ((wcgVar instanceof rox) && ((rox) wcgVar).g) ? false : true);
        } else {
            b2pVarA = null;
        }
        if (b2pVarA == null) {
            b2pVarA = l72Var3.a();
        }
        this.l = b2pVarA;
        ((nqw) this.h).setValue(b2pVarA);
        if (this.f != null) {
            objA = l72Var2.a();
            if (objA instanceof txs) {
                txsVar = (txs) objA;
            } else {
                txsVar = null;
            }
            if (txsVar != null) {
                txsVar.k();
            }
            Object objA3 = l72Var3.a();
            if (objA3 instanceof txs) {
            }
            if (txsVar2 != null) {
                txsVar2.d();
            }
        }
        function1 = this.n;
        if (function1 != null) {
            function1.invoke(l72Var3);
        }
    }
}
