package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sm1 extends ToggleButton {
    public final ok1 b;
    public final lm1 c;
    public ol1 d;

    public sm1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        wpy.a(getContext(), this);
        ok1 ok1Var = new ok1(this);
        this.b = ok1Var;
        ok1Var.d(attributeSet, R.attr.buttonStyleToggle);
        lm1 lm1Var = new lm1(this);
        this.c = lm1Var;
        lm1Var.f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.buttonStyleToggle);
    }

    private ol1 getEmojiTextViewHelper() {
        ol1 ol1Var = this.d;
        if (ol1Var != null) {
            return ol1Var;
        }
        ol1 ol1Var2 = new ol1(this);
        this.d = ol1Var2;
        return ol1Var2;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.a();
        }
        lm1 lm1Var = this.c;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            return ok1Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            return ok1Var.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        lm1 lm1Var = this.c;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        lm1 lm1Var = this.c;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ok1 ok1Var = this.b;
        if (ok1Var != null) {
            ok1Var.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        lm1 lm1Var = this.c;
        lm1Var.h(colorStateList);
        lm1Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        lm1 lm1Var = this.c;
        lm1Var.i(mode);
        lm1Var.b();
    }
}
