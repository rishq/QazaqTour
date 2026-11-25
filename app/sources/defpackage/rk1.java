package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rk1 extends CheckedTextView {
    public final sk1 b;
    public final ok1 c;
    public final lm1 d;
    public ol1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk1(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        rvy.a(context);
        wpy.a(getContext(), this);
        lm1 lm1Var = new lm1(this);
        this.d = lm1Var;
        lm1Var.f(attributeSet, R.attr.checkedTextViewStyle);
        lm1Var.b();
        ok1 ok1Var = new ok1(this);
        this.c = ok1Var;
        ok1Var.d(attributeSet, R.attr.checkedTextViewStyle);
        this.b = new sk1(this);
        Context context2 = getContext();
        int[] iArr = kwr.l;
        c9j c9jVarQ = c9j.q(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) c9jVarQ.d;
        tj20.n(this, getContext(), iArr, attributeSet, (TypedArray) c9jVarQ.d, R.attr.checkedTextViewStyle, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(cn1.Q(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(cn1.Q(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(cn1.Q(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(c9jVarQ.l(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(ps9.c(typedArray.getInt(3, -1), null));
            }
            c9jVarQ.u();
            getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            c9jVarQ.u();
            throw th;
        }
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

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        lm1 lm1Var = this.d;
        if (lm1Var != null) {
            lm1Var.b();
        }
        ok1 ok1Var = this.c;
        if (ok1Var != null) {
            ok1Var.a();
        }
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            sk1Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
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

    public ColorStateList getSupportCheckMarkTintList() {
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            return (ColorStateList) sk1Var.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        eg4.R(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            if (sk1Var.e) {
                sk1Var.e = false;
            } else {
                sk1Var.e = true;
                sk1Var.b();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            sk1Var.a = colorStateList;
            sk1Var.c = true;
            sk1Var.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        sk1 sk1Var = this.b;
        if (sk1Var != null) {
            sk1Var.b = mode;
            sk1Var.d = true;
            sk1Var.b();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        lm1 lm1Var = this.d;
        if (lm1Var != null) {
            lm1Var.g(i, context);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(cn1.Q(getContext(), i));
    }
}
