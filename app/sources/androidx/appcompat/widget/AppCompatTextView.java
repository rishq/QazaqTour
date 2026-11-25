package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import defpackage.a930;
import defpackage.baj;
import defpackage.c510;
import defpackage.cn1;
import defpackage.dyq;
import defpackage.eg4;
import defpackage.eyq;
import defpackage.fm1;
import defpackage.k530;
import defpackage.lm1;
import defpackage.lpy;
import defpackage.mm1;
import defpackage.n7;
import defpackage.nm1;
import defpackage.o41;
import defpackage.ok1;
import defpackage.ol1;
import defpackage.roy;
import defpackage.rvy;
import defpackage.wpy;
import defpackage.zk60;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView {
    private final ok1 mBackgroundTintHelper;
    private ol1 mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future<eyq> mPrecomputedTextFuture;
    private mm1 mSuperCaller;
    private final fm1 mTextClassifierHelper;
    private final lm1 mTextHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        rvy.a(context);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        wpy.a(getContext(), this);
        ok1 ok1Var = new ok1(this);
        this.mBackgroundTintHelper = ok1Var;
        ok1Var.d(attributeSet, i);
        lm1 lm1Var = new lm1(this);
        this.mTextHelper = lm1Var;
        lm1Var.f(attributeSet, i);
        lm1Var.b();
        this.mTextClassifierHelper = new fm1();
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    private ol1 getEmojiTextViewHelper() {
        ol1 ol1Var = this.mEmojiTextViewHelper;
        if (ol1Var != null) {
            return ol1Var;
        }
        ol1 ol1Var2 = new ol1(this);
        this.mEmojiTextViewHelper = ol1Var2;
        return ol1Var2;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        ok1 ok1Var = this.mBackgroundTintHelper;
        if (ok1Var != null) {
            ok1Var.a();
        }
        lm1 lm1Var = this.mTextHelper;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        return ((zk60) getSuperCaller()).h();
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        return ((zk60) getSuperCaller()).m();
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        return ((zk60) getSuperCaller()).n();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        return ((zk60) getSuperCaller()).o();
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        return ((zk60) getSuperCaller()).p() == 1 ? 1 : 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public mm1 getSuperCaller() {
        mm1 mm1Var = this.mSuperCaller;
        if (mm1Var != null) {
            return mm1Var;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            nm1 nm1Var = new nm1(this);
            this.mSuperCaller = nm1Var;
            return nm1Var;
        }
        zk60 zk60Var = new zk60(this);
        this.mSuperCaller = zk60Var;
        return zk60Var;
    }

    public ColorStateList getSupportBackgroundTintList() {
        ok1 ok1Var = this.mBackgroundTintHelper;
        if (ok1Var != null) {
            return ok1Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ok1 ok1Var = this.mBackgroundTintHelper;
        if (ok1Var != null) {
            return ok1Var.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future<eyq> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                PrecomputedText.Params paramsW = baj.W(this);
                paramsW.getTextPaint();
                paramsW.getTextDirection();
                paramsW.getBreakStrategy();
                paramsW.getHyphenationFrequency();
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return ((zk60) getSuperCaller()).r();
    }

    public dyq getTextMetricsParamsCompat() {
        return new dyq(baj.W(this));
    }

    public boolean isEmojiCompatEnabled() {
        return ((o41) getEmojiTextViewHelper().b.c).L();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.getClass();
        if (Build.VERSION.SDK_INT < 30 && inputConnectionOnCreateInputConnection != null) {
            a930.Q(editorInfo, getText());
        }
        eg4.R(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        lm1 lm1Var = this.mTextHelper;
        if (lm1Var != null) {
            lm1Var.getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future<eyq> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                PrecomputedText.Params paramsW = baj.W(this);
                paramsW.getTextPaint();
                paramsW.getTextDirection();
                paramsW.getBreakStrategy();
                paramsW.getHyphenationFrequency();
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        ((zk60) getSuperCaller()).w(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) throws IllegalArgumentException {
        ((zk60) getSuperCaller()).x(iArr, i);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        ((zk60) getSuperCaller()).y(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ok1 ok1Var = this.mBackgroundTintHelper;
        if (ok1Var != null) {
            ok1Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ok1 ok1Var = this.mBackgroundTintHelper;
        if (ok1Var != null) {
            ok1Var.f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        lm1 lm1Var = this.mTextHelper;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        lm1 lm1Var = this.mTextHelper;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? cn1.Q(context, i) : null, i2 != 0 ? cn1.Q(context, i2) : null, i3 != 0 ? cn1.Q(context, i3) : null, i4 != 0 ? cn1.Q(context, i4) : null);
        lm1 lm1Var = this.mTextHelper;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? cn1.Q(context, i) : null, i2 != 0 ? cn1.Q(context, i2) : null, i3 != 0 ? cn1.Q(context, i3) : null, i4 != 0 ? cn1.Q(context, i4) : null);
        lm1 lm1Var = this.mTextHelper;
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

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        ((zk60) getSuperCaller()).z(i);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        ((zk60) getSuperCaller()).A(i);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i, float f) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            getSuperCaller().b(i, f);
        } else if (i2 >= 34) {
            n7.v(this, i, f);
        } else {
            lpy.d(this, Math.round(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(eyq eyqVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        PrecomputedText.Params paramsW = baj.W(this);
        paramsW.getTextPaint();
        paramsW.getTextDirection();
        paramsW.getBreakStrategy();
        paramsW.getHyphenationFrequency();
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ok1 ok1Var = this.mBackgroundTintHelper;
        if (ok1Var != null) {
            ok1Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ok1 ok1Var = this.mBackgroundTintHelper;
        if (ok1Var != null) {
            ok1Var.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.h(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.i(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        lm1 lm1Var = this.mTextHelper;
        if (lm1Var != null) {
            lm1Var.g(i, context);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        ((zk60) getSuperCaller()).D(textClassifier);
    }

    public void setTextFuture(Future<eyq> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(dyq dyqVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristicC = dyqVar.c();
        TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristicC != textDirectionHeuristic2 && textDirectionHeuristicC != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristicC == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristicC == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristicC == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristicC == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristicC == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristicC == textDirectionHeuristic2) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(dyqVar.d());
        setBreakStrategy(dyqVar.a());
        setHyphenationFrequency(dyqVar.b());
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        if (this.mIsSetTypefaceProcessing) {
            return;
        }
        if (typeface == null || i <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            roy royVar = c510.a;
            if (context == null) {
                k530.l("Context cannot be null");
                return;
            }
            typefaceCreate = Typeface.create(typeface, i);
        }
        this.mIsSetTypefaceProcessing = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.mIsSetTypefaceProcessing = false;
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        lpy.d(this, i);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        lm1 lm1Var = this.mTextHelper;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        lm1 lm1Var = this.mTextHelper;
        if (lm1Var != null) {
            lm1Var.b();
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }
}
