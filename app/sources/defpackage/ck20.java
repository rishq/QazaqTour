package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ck20 implements nzn, win {
    public final tv20 b;
    public WeakReference c = null;

    public ck20(ek20 ek20Var, int i, ReferenceQueue referenceQueue) {
        this.b = new tv20(ek20Var, i, this, referenceQueue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nzn
    public final void a(Object obj) {
        tv20 tv20Var = this.b;
        ek20 ek20Var = (ek20) tv20Var.get();
        if (ek20Var == null) {
            tv20Var.a();
        }
        if (ek20Var != null) {
            ek20Var.g(tv20Var.b, 0, tv20Var.c);
        }
    }

    @Override // defpackage.win
    public final void b(l8i l8iVar) {
        WeakReference weakReference = this.c;
        l8i l8iVar2 = weakReference == null ? null : (l8i) weakReference.get();
        xqi xqiVar = (xqi) this.b.c;
        if (xqiVar != null) {
            if (l8iVar2 != null) {
                xqiVar.j(this);
            }
            if (l8iVar != null) {
                xqiVar.e(l8iVar, this);
            }
        }
        if (l8iVar != null) {
            this.c = new WeakReference(l8iVar);
        }
    }

    @Override // defpackage.win
    public final void f(Object obj) {
        ((xqi) obj).j(this);
    }

    @Override // defpackage.win
    public final void h(Object obj) {
        xqi xqiVar = (xqi) obj;
        WeakReference weakReference = this.c;
        l8i l8iVar = weakReference == null ? null : (l8i) weakReference.get();
        if (l8iVar != null) {
            xqiVar.e(l8iVar, this);
        }
    }
}
