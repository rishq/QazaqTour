package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.compose.ui.node.Owner;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wld extends n7l implements tmd, ViewTreeObserver.OnGlobalFocusChangeListener {
    public View p;
    public ViewTreeObserver q;
    public final vld r = new vld(this, (byte) 0);
    public final vld s = new vld(this, (byte) 1);

    @Override // defpackage.n7l
    public final void U0() {
        ViewTreeObserver viewTreeObserver = dl5.K(this).getViewTreeObserver();
        this.q = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // defpackage.n7l
    public final void V0() {
        ViewTreeObserver viewTreeObserver = this.q;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.q = null;
        dl5.K(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.p = null;
    }

    public final gnd c1() {
        boolean z;
        if (!this.b.o) {
            gmg.b("visitLocalDescendants called on an unattached node");
        }
        n7l n7lVar = this.b;
        if ((n7lVar.e & 1024) != 0) {
            boolean z2 = false;
            for (n7l n7lVar2 = n7lVar.g; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                if ((n7lVar2.d & 1024) != 0) {
                    n7l n7lVarT0 = n7lVar2;
                    cil cilVar = null;
                    while (n7lVarT0 != null) {
                        if (n7lVarT0 instanceof gnd) {
                            gnd gndVar = (gnd) n7lVarT0;
                            if (z2) {
                                return gndVar;
                            }
                            z = false;
                            z2 = true;
                        } else {
                            z = true;
                        }
                        if (z && (n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                            int i = 0;
                            for (n7l n7lVar3 = ((du8) n7lVarT0).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                if ((n7lVar3.d & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        n7lVarT0 = n7lVar3;
                                    } else {
                                        if (cilVar == null) {
                                            cilVar = new cil(new n7l[16]);
                                        }
                                        if (n7lVarT0 != null) {
                                            cilVar.c(n7lVarT0);
                                            n7lVarT0 = null;
                                        }
                                        cilVar.c(n7lVar3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        n7lVarT0 = ln1.t0(cilVar);
                    }
                }
            }
        }
        k530.f("Could not find focus target of embedded view wrapper");
        return null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        if (ln1.y0(this).o == null) {
            return;
        }
        View viewO = sao.O(this);
        kmd focusOwner = ((a41) ln1.z0(this)).getFocusOwner();
        Owner ownerZ0 = ln1.z0(this);
        boolean z2 = true;
        if (view != null && !view.equals(ownerZ0)) {
            ViewParent parent = view.getParent();
            while (true) {
                if (parent == null) {
                    z = false;
                    break;
                } else {
                    if (parent == viewO.getParent()) {
                        z = true;
                        break;
                    }
                    parent = parent.getParent();
                }
            }
        } else {
            z = false;
            break;
        }
        if (view2 != null && !view2.equals(ownerZ0)) {
            ViewParent parent2 = view2.getParent();
            while (true) {
                if (parent2 == null) {
                    z2 = false;
                    break;
                } else if (parent2 == viewO.getParent()) {
                    break;
                } else {
                    parent2 = parent2.getParent();
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (z && z2) {
            this.p = view2;
            return;
        }
        if (z2) {
            this.p = view2;
            gnd gndVarC1 = c1();
            if (gndVarC1.h1().getHasFocus()) {
                return;
            }
            e78.L(gndVarC1);
            return;
        }
        if (!z) {
            this.p = null;
            return;
        }
        this.p = null;
        if (c1().h1().isFocused()) {
            ((omd) focusOwner).c(8, false, false);
        }
    }

    @Override // defpackage.tmd
    public final void w(pmd pmdVar) {
        pmdVar.b(false);
        pmdVar.a(this.r);
        pmdVar.d(this.s);
    }
}
