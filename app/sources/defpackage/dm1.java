package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import androidx.appcompat.widget.AppCompatSpinner;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dm1 extends tmi implements em1 {
    public CharSequence C;
    public am1 D;
    public final Rect E;
    public int F;
    public final /* synthetic */ AppCompatSpinner G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm1(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.G = appCompatSpinner;
        this.E = new Rect();
        this.p = appCompatSpinner;
        this.y = true;
        this.z.setFocusable(true);
        this.q = new bm1(this, (byte) 0);
    }

    @Override // defpackage.em1
    public final CharSequence f() {
        return this.C;
    }

    @Override // defpackage.em1
    public final void h(CharSequence charSequence) {
        this.C = charSequence;
    }

    @Override // defpackage.em1
    public final void j(int i) {
        this.F = i;
    }

    @Override // defpackage.em1
    public final void k(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        rl1 rl1Var = this.z;
        boolean zIsShowing = rl1Var.isShowing();
        s();
        rl1Var.setInputMethodMode(2);
        a();
        ut9 ut9Var = this.d;
        ut9Var.setChoiceMode(1);
        ut9Var.setTextDirection(i);
        ut9Var.setTextAlignment(i2);
        AppCompatSpinner appCompatSpinner = this.G;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        ut9 ut9Var2 = this.d;
        if (rl1Var.isShowing() && ut9Var2 != null) {
            ut9Var2.setListSelectionHidden(false);
            ut9Var2.setSelection(selectedItemPosition);
            if (ut9Var2.getChoiceMode() != 0) {
                ut9Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        xl1 xl1Var = new xl1(this, (byte) 1);
        viewTreeObserver.addOnGlobalLayoutListener(xl1Var);
        rl1Var.setOnDismissListener(new cm1(this, xl1Var));
    }

    @Override // defpackage.tmi, defpackage.em1
    public final void n(ListAdapter listAdapter) {
        super.n(listAdapter);
        this.D = (am1) listAdapter;
    }

    public final void s() {
        int i;
        rl1 rl1Var = this.z;
        Drawable background = rl1Var.getBackground();
        AppCompatSpinner appCompatSpinner = this.G;
        Rect rect = appCompatSpinner.i;
        if (background != null) {
            background.getPadding(rect);
            i = appCompatSpinner.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i2 = appCompatSpinner.h;
        if (i2 == -2) {
            int iA = appCompatSpinner.a(this.D, rl1Var.getBackground());
            int i3 = (appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i2);
        }
        this.g = appCompatSpinner.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f) - this.F) + i : paddingLeft + this.F + i;
    }
}
