package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o31 extends m7 {
    public final /* synthetic */ a41 e;
    public final /* synthetic */ bvh f;
    public final /* synthetic */ a41 g;

    public o31(a41 a41Var, bvh bvhVar, a41 a41Var2) {
        this.e = a41Var;
        this.f = bvhVar;
        this.g = a41Var2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // defpackage.m7
    public final void d(View view, b8 b8Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b8Var.a;
        this.b.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        a41 a41Var = this.e;
        g41 g41Var = a41Var.A;
        if (g41Var.v()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        bvh bvhVar = this.f;
        bvh bvhVarW = bvhVar.w();
        while (true) {
            if (bvhVarW == null) {
                bvhVarW = null;
                break;
            } else if (bvhVarW.G.e(8)) {
                break;
            } else {
                bvhVarW = bvhVarW.w();
            }
        }
        Integer numValueOf = bvhVarW != null ? Integer.valueOf(bvhVarW.c) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == a41Var.getSemanticsOwner().a().f) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        b8Var.b = iIntValue;
        a41 a41Var2 = this.g;
        accessibilityNodeInfo.setParent(a41Var2, iIntValue);
        int i = bvhVar.c;
        int iD = g41Var.C.d(i);
        if (iD != -1) {
            ra1 ra1VarV = qri.V(a41Var.getAndroidViewsHandler$ui(), iD);
            if (ra1VarV != null) {
                accessibilityNodeInfo.setTraversalBefore(ra1VarV);
            } else {
                accessibilityNodeInfo.setTraversalBefore(a41Var2, iD);
            }
            a41Var.e(i, accessibilityNodeInfo, g41Var.E);
        }
        int iD2 = g41Var.D.d(i);
        if (iD2 != -1) {
            ra1 ra1VarV2 = qri.V(a41Var.getAndroidViewsHandler$ui(), iD2);
            if (ra1VarV2 != null) {
                accessibilityNodeInfo.setTraversalAfter(ra1VarV2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(a41Var2, iD2);
            }
            a41Var.e(i, accessibilityNodeInfo, g41Var.F);
        }
    }
}
