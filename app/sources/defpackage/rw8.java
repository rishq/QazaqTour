package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rw8 extends AppCompatTextView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw8(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        new zp4(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        compoundDrawablesRelative.getClass();
        for (Drawable drawable : compoundDrawablesRelative) {
            if (drawable != null) {
                drawable.setBounds(0, 0, (int) getTextSize(), (int) getTextSize());
            }
        }
    }

    public final void setDenaliIcon(int i) {
        Drawable drawableQ = cn1.Q(getContext(), i);
        if (drawableQ != null) {
            drawableQ.setBounds(0, 0, (int) getTextSize(), (int) getTextSize());
        } else {
            drawableQ = null;
        }
        setCompoundDrawablesRelative(drawableQ, null, null, null);
    }
}
