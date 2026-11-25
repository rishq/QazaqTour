package com.alltrails.privacylineitem;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import defpackage.i94;
import defpackage.j740;
import defpackage.kk20;
import defpackage.kvr;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class PrivacyLineItem extends FrameLayout {
    public final i94 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyLineItem(Context context, AttributeSet attributeSet) {
        super(j740.f0(context, attributeSet, R.attr.privacyLineItemStyle, R.style.Denali_PrivacyLineItem), attributeSet);
        context.getClass();
        this.b = i94.d(LayoutInflater.from(getContext()), this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kvr.a, R.attr.privacyLineItemStyle, R.style.Denali_PrivacyLineItem);
            typedArrayObtainStyledAttributes.getClass();
            setLabel(typedArrayObtainStyledAttributes.getText(0));
            setValue(typedArrayObtainStyledAttributes.getText(3));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final CharSequence getLabel() {
        return ((TextView) this.b.d).getText();
    }

    public final CharSequence getValue() {
        return ((TextView) this.b.c).getText();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        i94 i94Var = this.b;
        ((ConstraintLayout) i94Var.b).setEnabled(z);
        ConstraintLayout constraintLayout = (ConstraintLayout) i94Var.b;
        constraintLayout.getClass();
        Iterator it = new kk20(constraintLayout).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setEnabled(z);
        }
    }

    public final void setLabel(CharSequence charSequence) {
        ((TextView) this.b.d).setText(charSequence);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        ((ConstraintLayout) this.b.b).setOnClickListener(onClickListener);
    }

    public final void setValue(CharSequence charSequence) {
        ((TextView) this.b.c).setText(charSequence);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyLineItem(Context context) {
        super(context, null);
        context.getClass();
        this.b = i94.d(LayoutInflater.from(getContext()), this);
    }
}
