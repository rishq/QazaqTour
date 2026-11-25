package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.alltrails.alltrails.R;
import defpackage.cn1;
import defpackage.lm1;
import defpackage.ok1;
import defpackage.ol1;
import defpackage.rvy;
import defpackage.sk1;
import defpackage.wpy;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class AppCompatRadioButton extends RadioButton {
    public final sk1 b;
    public final ok1 c;
    public final lm1 d;
    public ol1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        rvy.a(context);
        wpy.a(getContext(), this);
        sk1 sk1Var = new sk1(this);
        this.b = sk1Var;
        sk1Var.c(attributeSet, R.attr.radioButtonStyle);
        ok1 ok1Var = new ok1(this);
        this.c = ok1Var;
        ok1Var.d(attributeSet, R.attr.radioButtonStyle);
        lm1 lm1Var = new lm1(this);
        this.d = lm1Var;
        lm1Var.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private ol1 getEmojiTextViewHelper() {
        ol1 ol1Var = this.e;
        if (ol1Var != null) {
            return ol1Var;
        }
        ol1 ol1Var2 = new ol1(this);
        this.e = ol1Var2;
        return ol1Var2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ok1 ok1Var = this.c;
        if (ok1Var != null) {
            ok1Var.a();
        }
        lm1 lm1Var = this.d;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ok1 ok1Var = this.c;
        if (ok1Var != null) {
            return ok1Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ok1 ok1Var = this.c;
        if (ok1Var != null) {
            return ok1Var.c();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            return (ColorStateList) sk1Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            return (PorterDuff.Mode) sk1Var.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.d.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.d.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ok1 ok1Var = this.c;
        if (ok1Var != null) {
            ok1Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ok1 ok1Var = this.c;
        if (ok1Var != null) {
            ok1Var.f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            if (sk1Var.e) {
                sk1Var.e = false;
            } else {
                sk1Var.e = true;
                sk1Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        lm1 lm1Var = this.d;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        lm1 lm1Var = this.d;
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
        ok1 ok1Var = this.c;
        if (ok1Var != null) {
            ok1Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ok1 ok1Var = this.c;
        if (ok1Var != null) {
            ok1Var.i(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            sk1Var.a = colorStateList;
            sk1Var.c = true;
            sk1Var.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            sk1Var.b = mode;
            sk1Var.d = true;
            sk1Var.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        lm1 lm1Var = this.d;
        lm1Var.h(colorStateList);
        lm1Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        lm1 lm1Var = this.d;
        lm1Var.i(mode);
        lm1Var.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(cn1.Q(getContext(), i));
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }
}
