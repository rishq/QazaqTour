package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class nk1 extends AutoCompleteTextView {
    public static final int[] e = {R.attr.popupBackground};
    public final ok1 b;
    public final lm1 c;
    public final z930 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, com.qazaqtour.qazaqtour.R.attr.autoCompleteTextViewStyle);
        rvy.a(context);
        wpy.a(getContext(), this);
        c9j c9jVarQ = c9j.q(getContext(), attributeSet, e, com.qazaqtour.qazaqtour.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) c9jVarQ.d).hasValue(0)) {
            setDropDownBackgroundDrawable(c9jVarQ.m(0));
        }
        c9jVarQ.u();
        ok1 ok1Var = new ok1(this);
        this.b = ok1Var;
        ok1Var.d(attributeSet, com.qazaqtour.qazaqtour.R.attr.autoCompleteTextViewStyle);
        lm1 lm1Var = new lm1(this);
        this.c = lm1Var;
        lm1Var.f(attributeSet, com.qazaqtour.qazaqtour.R.attr.autoCompleteTextViewStyle);
        lm1Var.b();
        z930 z930Var = new z930(this);
        this.d = z930Var;
        z930Var.r(attributeSet, com.qazaqtour.qazaqtour.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerL = z930Var.l(keyListener);
        if (keyListenerL == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerL);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        eg4.R(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.d.s(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(cn1.Q(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.d.z(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.d.l(keyListener));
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        lm1 lm1Var = this.c;
        if (lm1Var != null) {
            lm1Var.g(i, context);
        }
    }

    public nk1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
