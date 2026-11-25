package com.qazaqtour.loadingbutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import defpackage.jvr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class LoadingButtonSwitcher extends ConstraintLayout {
    public boolean r;
    public View s;
    public TextView t;
    public ColorStateList u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingButtonSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jvr.a);
            typedArrayObtainStyledAttributes.getClass();
            this.r = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            this.t = textView;
            this.u = textView.getTextColors();
        }
        if (view instanceof ImageView) {
            this.s = view;
        }
        p();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        if (view instanceof TextView) {
            this.t = null;
            this.u = null;
        }
        if (view instanceof ImageView) {
            this.s = null;
        }
        super.onViewRemoved(view);
    }

    public final void p() {
        if (this.r) {
            this.r = true;
            TextView textView = this.t;
            if (textView != null) {
                textView.setTextColor(getContext().getColor(R.color.loading_button_transparent));
            }
            View view = this.s;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        this.r = false;
        TextView textView2 = this.t;
        if (textView2 != null) {
            textView2.setTextColor(this.u);
        }
        View view2 = this.s;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingButtonSwitcher(Context context) {
        super(context);
        context.getClass();
    }
}
