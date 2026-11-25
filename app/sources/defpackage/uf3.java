package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.a;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import io.reactivex.exceptions.CompositeException;
import retrofit2.adapter.rxjava2.HttpException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class uf3 implements mzn, rn20, e0l {
    public boolean b;
    public Object c;

    public uf3(vxg vxgVar) {
        this.c = vxgVar;
        this.b = true;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        if (this.b) {
            return;
        }
        ((mzn) this.c).a();
    }

    public void b() {
        this.b = true;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        ((mzn) this.c).c(cj9Var);
    }

    public void d() {
        this.b = false;
    }

    public void e() {
        this.b = false;
    }

    @Override // defpackage.e0l
    public void f(dzk dzkVar, boolean z) {
        a aVar;
        z0z z0zVar = (z0z) this.c;
        if (this.b) {
            return;
        }
        this.b = true;
        ActionMenuView actionMenuView = z0zVar.a.a.b;
        if (actionMenuView != null && (aVar = actionMenuView.u) != null) {
            aVar.b();
            jc jcVar = aVar.v;
            if (jcVar != null) {
                jcVar.a();
            }
        }
        z0zVar.b.onPanelClosed(108, dzkVar);
        this.b = false;
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        lbt lbtVar = (lbt) obj;
        mzn mznVar = (mzn) this.c;
        if (lbtVar.a.b()) {
            mznVar.g(lbtVar.b);
            return;
        }
        this.b = true;
        HttpException httpException = new HttpException(lbtVar);
        try {
            mznVar.onError(httpException);
        } catch (Throwable th) {
            hvo.K(th);
            eo1.E(new CompositeException(httpException, th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    @Override // defpackage.rn20
    public i530 h(View view, i530 i530Var, sn20 sn20Var) {
        boolean z;
        f530 f530Var = i530Var.a;
        zng zngVarI = f530Var.i(519);
        zng zngVarI2 = f530Var.i(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.c;
        int i = zngVarI.b;
        int i2 = zngVarI.c;
        int i3 = zngVarI.a;
        bottomSheetBehavior.v = i;
        boolean zF = ga20.f(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z2 = bottomSheetBehavior.n;
        if (z2) {
            int iA = i530Var.a();
            bottomSheetBehavior.u = iA;
            paddingBottom = iA + sn20Var.d;
        }
        if (bottomSheetBehavior.o) {
            paddingLeft = (zF ? sn20Var.c : sn20Var.a) + i3;
        }
        if (bottomSheetBehavior.p) {
            paddingRight = (zF ? sn20Var.a : sn20Var.c) + i2;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z3 = true;
        if (!bottomSheetBehavior.r || marginLayoutParams.leftMargin == i3) {
            z = false;
        } else {
            marginLayoutParams.leftMargin = i3;
            z = true;
        }
        if (bottomSheetBehavior.s && marginLayoutParams.rightMargin != i2) {
            marginLayoutParams.rightMargin = i2;
            z = true;
        }
        if (bottomSheetBehavior.t) {
            int i4 = marginLayoutParams.topMargin;
            int i5 = zngVarI.b;
            if (i4 != i5) {
                marginLayoutParams.topMargin = i5;
            } else {
                z3 = z;
            }
        } else {
            z3 = z;
        }
        if (z3) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z4 = this.b;
        if (z4) {
            bottomSheetBehavior.l = zngVarI2.d;
        }
        if (!z2 && !z4) {
            return i530Var;
        }
        bottomSheetBehavior.M();
        return i530Var;
    }

    public void i(byte b) {
        ((vxg) this.c).writeLong(b);
    }

    public void j(char c) {
        ((vxg) this.c).d(c);
    }

    public void k(int i) {
        ((vxg) this.c).writeLong(i);
    }

    @Override // defpackage.e0l
    public boolean l(dzk dzkVar) {
        ((z0z) this.c).b.onMenuOpened(108, dzkVar);
        return true;
    }

    public void m(long j) {
        ((vxg) this.c).writeLong(j);
    }

    public void n(String str) {
        str.getClass();
        ((vxg) this.c).f(str);
    }

    public void o(short s) {
        ((vxg) this.c).writeLong(s);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        if (!this.b) {
            ((mzn) this.c).onError(th);
            return;
        }
        AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
        assertionError.initCause(th);
        eo1.E(assertionError);
    }

    public void p(String str) {
        str.getClass();
        ((vxg) this.c).e(str);
    }

    public /* synthetic */ uf3(Object obj) {
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uf3(zr00 zr00Var, int i) {
        this.c = zr00Var;
        this.b = i;
    }

    public void q() {
    }

    public void r() {
    }
}
