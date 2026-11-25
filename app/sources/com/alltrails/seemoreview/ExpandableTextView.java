package com.alltrails.seemoreview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.hpr;
import defpackage.hug;
import defpackage.ixr;
import defpackage.iz4;
import defpackage.k530;
import defpackage.lvr;
import defpackage.ndx;
import defpackage.nhn;
import defpackage.oug;
import defpackage.qgn;
import defpackage.z15;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ExpandableTextView extends AppCompatTextView {
    public static final /* synthetic */ int o = 0;
    public final hpr b;
    public final nhn c;
    public String d;
    public String e;
    public int f;
    public int g;
    public boolean h;
    public int i;
    public ValueAnimator j;
    public SpannableString k;
    public StaticLayout l;
    public CharSequence m;
    public Function0 n;

    /* JADX WARN: Illegal instructions before constructor call */
    public ExpandableTextView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        context.getClass();
        super(context, attributeSet, 0);
        hpr hprVar = new hpr();
        this.b = hprVar;
        this.c = new nhn(hprVar, (byte) 1);
        this.d = "";
        this.e = "";
        this.f = 4;
        this.g = getTextColors().getDefaultColor();
        this.h = true;
        this.k = new SpannableString("");
        setMovementMethod(LinkMovementMethod.getInstance());
        setEllipsize(TextUtils.TruncateAt.END);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lvr.a);
        typedArrayObtainStyledAttributes.getClass();
        String string = typedArrayObtainStyledAttributes.getString(2);
        setShortenedButtonText(string == null ? this.e : string);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(1);
        setActionTextColor(colorStateList != null ? colorStateList.getDefaultColor() : this.g);
        String string2 = typedArrayObtainStyledAttributes.getString(0);
        setOriginalText(string2 == null ? this.d : string2);
        setLimitedMaxLines(typedArrayObtainStyledAttributes.getInt(3, this.f));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void k(ExpandableTextView expandableTextView, boolean z) {
        expandableTextView.i((expandableTextView.getMeasuredWidth() - expandableTextView.getCompoundPaddingStart()) - expandableTextView.getCompoundPaddingEnd(), z);
    }

    public final StaticLayout g(int i, int i2, CharSequence charSequence) {
        if (i2 < 0) {
            i2 = 0;
        }
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), getPaint(), i2).setIncludePad(false).setEllipsize(TextUtils.TruncateAt.END).setMaxLines(i).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).build();
        staticLayoutBuild.getClass();
        return staticLayoutBuild;
    }

    public final int getActionTextColor() {
        return this.g;
    }

    public final int getLimitedMaxLines() {
        return this.f;
    }

    public final String getOriginalText() {
        return this.d;
    }

    public final String getShortenedButtonText() {
        return this.e;
    }

    public final qgn<Boolean> getSizeChanged() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.widget.TextView, com.alltrails.seemoreview.ExpandableTextView] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.text.SpannableStringBuilder, java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.CharSequence] */
    public final void i(int i, boolean z) {
        if (i <= 0) {
            return;
        }
        StaticLayout staticLayoutG = g(this.f, i, this.d);
        if (z) {
            this.l = g(1, i, this.k);
        }
        ?? text = staticLayoutG.getText();
        text.getClass();
        if (Intrinsics.f(text.toString(), this.d)) {
            text = this.d;
        } else {
            Iterator it = ixr.l(0, staticLayoutG.getLineCount()).iterator();
            int lineWidth = 0;
            while (((oug) it).d) {
                lineWidth += (int) staticLayoutG.getLineWidth(((hug) it).nextInt());
            }
            float f = lineWidth;
            StaticLayout staticLayout = this.l;
            staticLayout.getClass();
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.d, getPaint(), f - staticLayout.getLineWidth(0), TextUtils.TruncateAt.END);
            charSequenceEllipsize.getClass();
            int iQ = StringsKt.Q(charSequenceEllipsize, (char) 8230, 0, 6);
            if (charSequenceEllipsize.equals("")) {
                StaticLayout staticLayout2 = this.l;
                staticLayout2.getClass();
                text = staticLayout2.getText();
            } else if (iQ != -1) {
                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(charSequenceEllipsize);
                StaticLayout staticLayout3 = this.l;
                staticLayout3.getClass();
                text = spannableStringBuilderAppend.replace(iQ, iQ + 1, staticLayout3.getText());
                text.getClass();
                DynamicLayout dynamicLayoutBuild = DynamicLayout.Builder.obtain(text, getPaint(), staticLayoutG.getWidth()).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).build();
                dynamicLayoutBuild.getClass();
                StaticLayout staticLayout4 = this.l;
                staticLayout4.getClass();
                for (int iR = StringsKt.R(text, staticLayout4.getText().toString(), 0, false, 6) - 1; iR >= 0 && dynamicLayoutBuild.getLineCount() > this.f; iR--) {
                    text.delete(iR, iR + 1);
                }
            }
        }
        this.m = text;
        ?? r7 = text;
        if (!this.h) {
            r7 = this.d;
        }
        setText(r7);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        ValueAnimator valueAnimator;
        int size = (View.MeasureSpec.getSize(i) - getCompoundPaddingStart()) - getCompoundPaddingEnd();
        if (size == this.i || ((valueAnimator = this.j) != null && valueAnimator.isRunning())) {
            super.onMeasure(i, i2);
            return;
        }
        this.i = size;
        i(size, true);
        super.onMeasure(i, i2);
    }

    public final void setActionTextColor(int i) {
        this.g = i;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
        int length = String.valueOf((char) 8230).length();
        SpannableString spannableString = this.k;
        spannableString.setSpan(foregroundColorSpan, length, spannableString.length(), 33);
        k(this, true);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        super.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void setLimitedMaxLines(int i) {
        if (getMaxLines() == -1 || i <= getMaxLines()) {
            this.f = i;
            k(this, false);
            return;
        }
        k530.d(ndx.c("\n                    maxLines (" + getMaxLines() + ") must be greater than or equal to limitedMaxLines (" + i + "). \n                    maxLines can be -1 if there is no upper limit for lineCount.\n                "));
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        int i2;
        if (i == -1 || (i2 = this.f) <= i) {
            super.setMaxLines(i);
            k(this, false);
            return;
        }
        k530.d(ndx.c("\n                maxLines (" + i + ") must be greater than or equal to limitedMaxLines (" + i2 + "). \n                maxLines can be -1 if there is no upper limit for lineCount.\n            "));
    }

    public final void setOnSeeMoreClicked(Function0<Unit> function0) {
        function0.getClass();
        this.n = function0;
    }

    public final void setOriginalText(String str) {
        str.getClass();
        this.d = str;
        k(this, false);
    }

    public final void setShortenedButtonText(String str) {
        str.getClass();
        this.e = str;
        int length = String.valueOf((char) 8230).length() + 1;
        this.k = new SpannableString("… ".concat(str));
        for (Object obj : iz4.j(new ForegroundColorSpan(this.g), new StyleSpan(1), new UnderlineSpan(), new z15(this, (byte) 2))) {
            SpannableString spannableString = this.k;
            spannableString.setSpan(obj, length, spannableString.length(), 33);
        }
        k(this, true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(Context context) {
        this(context, null, 6);
        context.getClass();
    }
}
