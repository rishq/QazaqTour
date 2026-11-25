package defpackage;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mmy implements wfq {
    public final View a;
    public final rt60 b;
    public final nmy c;
    public boolean d;
    public Function1 e;
    public Function1 f;
    public vly g;
    public yeg h;
    public final ArrayList i;
    public final xvh j;
    public Rect k;
    public final l47 l;
    public final cil m;
    public z1 n;

    public mmy(View view, a41 a41Var) {
        rt60 rt60Var = new rt60();
        rt60Var.b = view;
        rt60Var.c = myh.a(f2i.NONE, new v91(rt60Var, (byte) 9));
        rt60Var.d = new c6j(view);
        nmy nmyVar = new nmy(Choreographer.getInstance());
        this.a = view;
        this.b = rt60Var;
        this.c = nmyVar;
        this.e = bro.q;
        this.f = bro.r;
        this.g = new vly(4, tny.b, "");
        this.h = yeg.g;
        this.i = new ArrayList();
        this.j = myh.a(f2i.NONE, new v91(this, (byte) 17));
        this.l = new l47(a41Var, rt60Var);
        this.m = new cil(new kmy[16]);
    }

    @Override // defpackage.wfq
    public final void a() {
        i(kmy.StartInput);
    }

    @Override // defpackage.wfq
    public final void b() {
        this.d = false;
        this.e = bro.s;
        this.f = bro.t;
        this.k = null;
        i(kmy.StopInput);
    }

    @Override // defpackage.wfq
    public final void c(vly vlyVar, vly vlyVar2) {
        boolean z = (tny.b(this.g.b, vlyVar2.b) && Intrinsics.f(this.g.c, vlyVar2.c)) ? false : true;
        this.g = vlyVar2;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            qgs qgsVar = (qgs) ((WeakReference) this.i.get(i)).get();
            if (qgsVar != null) {
                qgsVar.d = vlyVar2;
            }
        }
        l47 l47Var = this.l;
        synchronized (l47Var.c) {
            l47Var.j = null;
            l47Var.l = null;
            l47Var.k = null;
            l47Var.m = ja1.u;
            l47Var.n = null;
            l47Var.o = null;
            Unit unit = Unit.a;
        }
        if (Intrinsics.f(vlyVar, vlyVar2)) {
            if (z) {
                rt60 rt60Var = this.b;
                int iF = tny.f(vlyVar2.b);
                int iE = tny.e(vlyVar2.b);
                tny tnyVar = this.g.c;
                int iF2 = tnyVar != null ? tny.f(tnyVar.a) : -1;
                tny tnyVar2 = this.g.c;
                ((InputMethodManager) ((xvh) rt60Var.c).getValue()).updateSelection((View) rt60Var.b, iF, iE, iF2, tnyVar2 != null ? tny.e(tnyVar2.a) : -1);
                return;
            }
            return;
        }
        if (vlyVar != null && (!Intrinsics.f(vlyVar.a.c, vlyVar2.a.c) || (tny.b(vlyVar.b, vlyVar2.b) && !Intrinsics.f(vlyVar.c, vlyVar2.c)))) {
            rt60 rt60Var2 = this.b;
            ((InputMethodManager) ((xvh) rt60Var2.c).getValue()).restartInput((View) rt60Var2.b);
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            qgs qgsVar2 = (qgs) ((WeakReference) this.i.get(i2)).get();
            if (qgsVar2 != null) {
                vly vlyVar3 = this.g;
                rt60 rt60Var3 = this.b;
                if (qgsVar2.h) {
                    qgsVar2.d = vlyVar3;
                    if (qgsVar2.f) {
                        ((InputMethodManager) ((xvh) rt60Var3.c).getValue()).updateExtractedText((View) rt60Var3.b, qgsVar2.e, vbh.h0(vlyVar3));
                    }
                    tny tnyVar3 = vlyVar3.c;
                    long j = vlyVar3.b;
                    int iF3 = tnyVar3 != null ? tny.f(tnyVar3.a) : -1;
                    tny tnyVar4 = vlyVar3.c;
                    ((InputMethodManager) ((xvh) rt60Var3.c).getValue()).updateSelection((View) rt60Var3.b, tny.f(j), tny.e(j), iF3, tnyVar4 != null ? tny.e(tnyVar4.a) : -1);
                }
            }
        }
    }

    @Override // defpackage.wfq
    public final void d() {
        i(kmy.HideKeyboard);
    }

    @Override // defpackage.wfq
    public final void e(zis zisVar) {
        Rect rect;
        this.k = new Rect(gmk.b(zisVar.a), gmk.b(zisVar.b), gmk.b(zisVar.c), gmk.b(zisVar.d));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // defpackage.wfq
    public final void f(vly vlyVar, e2o e2oVar, eny enyVar, j1 j1Var, zis zisVar, zis zisVar2) {
        l47 l47Var = this.l;
        synchronized (l47Var.c) {
            try {
                l47Var.j = vlyVar;
                l47Var.l = e2oVar;
                l47Var.k = enyVar;
                l47Var.m = j1Var;
                l47Var.n = zisVar;
                l47Var.o = zisVar2;
                if (l47Var.e || l47Var.d) {
                    l47Var.a();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wfq
    public final void g(vly vlyVar, yeg yegVar, qks qksVar, dn6 dn6Var) {
        this.d = true;
        this.g = vlyVar;
        this.h = yegVar;
        this.e = qksVar;
        this.f = dn6Var;
        i(kmy.StartInput);
    }

    @Override // defpackage.wfq
    public final void h() {
        i(kmy.ShowKeyboard);
    }

    public final void i(kmy kmyVar) {
        this.m.c(kmyVar);
        if (this.n == null) {
            z1 z1Var = new z1(this, (byte) 16);
            this.c.execute(z1Var);
            this.n = z1Var;
        }
    }
}
