package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ma1 implements mok {
    public final /* synthetic */ ik20 a;
    public final /* synthetic */ bvh b;

    public ma1(ik20 ik20Var, bvh bvhVar) {
        this.a = ik20Var;
        this.b = bvhVar;
    }

    @Override // defpackage.mok
    public final int a(azg azgVar, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ik20 ik20Var = this.a;
        ViewGroup.LayoutParams layoutParams = ik20Var.getLayoutParams();
        layoutParams.getClass();
        ik20Var.measure(iMakeMeasureSpec, ra1.m(0, i, layoutParams.height));
        return ik20Var.getMeasuredWidth();
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        ik20 ik20Var = this.a;
        if (ik20Var.getChildCount() == 0) {
            return ook.w0(ookVar, b96.j(j), b96.i(j), qa0.t);
        }
        if (b96.j(j) != 0) {
            ik20Var.getChildAt(0).setMinimumWidth(b96.j(j));
        }
        if (b96.i(j) != 0) {
            ik20Var.getChildAt(0).setMinimumHeight(b96.i(j));
        }
        int iJ = b96.j(j);
        int iH = b96.h(j);
        ViewGroup.LayoutParams layoutParams = ik20Var.getLayoutParams();
        layoutParams.getClass();
        int iM = ra1.m(iJ, iH, layoutParams.width);
        int i = b96.i(j);
        int iG = b96.g(j);
        ViewGroup.LayoutParams layoutParams2 = ik20Var.getLayoutParams();
        layoutParams2.getClass();
        ik20Var.measure(iM, ra1.m(i, iG, layoutParams2.height));
        return ook.w0(ookVar, ik20Var.getMeasuredWidth(), ik20Var.getMeasuredHeight(), new ka1(ik20Var, this.b, (byte) 1));
    }

    @Override // defpackage.mok
    public final int c(azg azgVar, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ik20 ik20Var = this.a;
        ViewGroup.LayoutParams layoutParams = ik20Var.getLayoutParams();
        layoutParams.getClass();
        ik20Var.measure(iMakeMeasureSpec, ra1.m(0, i, layoutParams.height));
        return ik20Var.getMeasuredWidth();
    }

    @Override // defpackage.mok
    public final int d(azg azgVar, List list, int i) {
        ik20 ik20Var = this.a;
        ViewGroup.LayoutParams layoutParams = ik20Var.getLayoutParams();
        layoutParams.getClass();
        ik20Var.measure(ra1.m(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return ik20Var.getMeasuredHeight();
    }

    @Override // defpackage.mok
    public final int e(azg azgVar, List list, int i) {
        ik20 ik20Var = this.a;
        ViewGroup.LayoutParams layoutParams = ik20Var.getLayoutParams();
        layoutParams.getClass();
        ik20Var.measure(ra1.m(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return ik20Var.getMeasuredHeight();
    }
}
