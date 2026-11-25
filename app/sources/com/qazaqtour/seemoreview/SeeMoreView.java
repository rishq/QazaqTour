package com.qazaqtour.seemoreview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.seemoreview.SeeMoreView;
import defpackage.edq;
import defpackage.hpr;
import defpackage.lvr;
import defpackage.nhn;
import defpackage.qgn;
import defpackage.w0v;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class SeeMoreView extends ConstraintLayout {
    public static final /* synthetic */ int C = 0;
    public final hpr A;
    public final nhn B;
    public String r;
    public String s;
    public boolean t;
    public Boolean u;
    public final boolean v;
    public int w;
    public boolean x;
    public TextView y;
    public TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeeMoreView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.r = "";
        this.s = "";
        this.v = true;
        this.w = 1;
        hpr hprVar = new hpr();
        this.A = hprVar;
        this.B = new nhn(hprVar, (byte) 1);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lvr.b);
            typedArrayObtainStyledAttributes.getClass();
            String string = typedArrayObtainStyledAttributes.getString(0);
            setExpandedButtonText(string == null ? this.r : string);
            String string2 = typedArrayObtainStyledAttributes.getString(1);
            setShortenedButtonText(string2 == null ? this.s : string2);
            setExpanded(typedArrayObtainStyledAttributes.getBoolean(4, this.t));
            this.v = typedArrayObtainStyledAttributes.getBoolean(5, true);
            setShortenedLineCount(typedArrayObtainStyledAttributes.getInteger(2, this.w));
            setShowSeeLess(typedArrayObtainStyledAttributes.getBoolean(3, this.x));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final boolean getExpanded() {
        return this.t;
    }

    public final String getExpandedButtonText() {
        return this.r;
    }

    public final Boolean getExpandedOverride() {
        return this.u;
    }

    public final String getShortenedButtonText() {
        return this.s;
    }

    public final int getShortenedLineCount() {
        return this.w;
    }

    public final boolean getShowSeeLess() {
        return this.x;
    }

    public final qgn<Boolean> getSizeChanged() {
        return this.B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        TextView textView;
        super.onAttachedToWindow();
        if (getChildCount() != 3) {
            return;
        }
        View childAt = getChildAt(0);
        this.z = childAt instanceof TextView ? (TextView) childAt : null;
        View childAt2 = getChildAt(2);
        this.y = childAt2 instanceof TextView ? (TextView) childAt2 : null;
        p();
        if (!this.v || (textView = this.y) == null) {
            return;
        }
        textView.setOnClickListener(new edq(this, (byte) 16));
    }

    public final void p() {
        final TextView textView;
        TextView textView2 = this.z;
        if (textView2 != null) {
            Boolean bool = this.u;
            if (bool != null ? bool.booleanValue() : this.t) {
                textView2.setMaxLines(Integer.MAX_VALUE);
                textView2.setEllipsize(null);
            } else {
                textView2.setMaxLines(this.w);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        TextView textView3 = this.y;
        if (textView3 != null) {
            Boolean bool2 = this.u;
            if (bool2 != null ? bool2.booleanValue() : this.t) {
                textView3.setText(this.r);
            } else {
                textView3.setText(this.s);
            }
            TextView textView4 = this.y;
            if (textView4 != null) {
                SpannableString spannableString = new SpannableString(textView4.getText());
                spannableString.setSpan(new UnderlineSpan(), 0, textView4.getText().length(), 0);
                textView4.setText(spannableString);
            }
        }
        final TextView textView5 = this.z;
        if (textView5 == null || (textView = this.y) == null) {
            return;
        }
        Boolean bool3 = this.u;
        final boolean zBooleanValue = bool3 != null ? bool3.booleanValue() : this.t;
        if (zBooleanValue) {
            textView5.post(new Runnable() { // from class: rav
                @Override // java.lang.Runnable
                public final void run() {
                    int i = SeeMoreView.C;
                    int lineCount = textView5.getLineCount();
                    SeeMoreView seeMoreView = this;
                    int i2 = seeMoreView.w;
                    TextView textView6 = textView;
                    if (lineCount < i2) {
                        textView6.setVisibility(8);
                    } else {
                        textView6.setVisibility(0);
                    }
                    if (!zBooleanValue || seeMoreView.x) {
                        return;
                    }
                    textView6.setVisibility(8);
                }
            });
        } else {
            textView5.post(new w0v(textView5, textView, (byte) 1));
        }
    }

    public final void setExpanded(boolean z) {
        this.t = z;
        p();
    }

    public final void setExpandedButtonText(String str) {
        str.getClass();
        this.r = str;
        p();
    }

    public final void setExpandedOverride(boolean z) {
        this.u = Boolean.valueOf(z);
        p();
    }

    public final void setShortenedButtonText(String str) {
        str.getClass();
        this.s = str;
        p();
    }

    public final void setShortenedLineCount(int i) {
        this.w = i;
        p();
    }

    public final void setShowSeeLess(boolean z) {
        this.x = z;
        p();
    }

    public final void setExpandedOverride(Boolean bool) {
        this.u = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeeMoreView(Context context) {
        super(context);
        context.getClass();
        this.r = "";
        this.s = "";
        this.v = true;
        this.w = 1;
        hpr hprVar = new hpr();
        this.A = hprVar;
        this.B = new nhn(hprVar, (byte) 1);
    }
}
