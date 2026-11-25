package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import com.alltrails.alltrails.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dp4 extends kba {
    public final xo4 e;
    public final yo4 f;
    public final zo4 g;
    public final ap4 h;
    public AnimatorSet i;
    public ValueAnimator j;

    public dp4(TextInputLayout textInputLayout, int i) {
        super(textInputLayout, i);
        byte b = 0;
        this.e = new xo4(this, (byte) 0);
        this.f = new yo4(this, b);
        this.g = new zo4(this, b);
        this.h = new ap4(this, (byte) 0);
    }

    @Override // defpackage.kba
    public final void a() {
        int i = this.d;
        if (i == 0) {
            i = R.drawable.mtrl_ic_cancel;
        }
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setEndIconDrawable(i);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.clear_text_end_icon_content_description));
        byte b = 0;
        textInputLayout.setEndIconCheckable(false);
        textInputLayout.setEndIconOnClickListener(new zb(this, (byte) 3));
        LinkedHashSet linkedHashSet = textInputLayout.z1;
        zo4 zo4Var = this.g;
        linkedHashSet.add(zo4Var);
        if (textInputLayout.f != null) {
            zo4Var.a(textInputLayout);
        }
        textInputLayout.D1.add(this.h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(ve1.d);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new cp4(this, (byte) 1));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        LinearInterpolator linearInterpolator = ve1.a;
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new cp4(this, (byte) 0));
        AnimatorSet animatorSet = new AnimatorSet();
        this.i = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.i.addListener(new bp4(this, b));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat3.setDuration(100L);
        valueAnimatorOfFloat3.addUpdateListener(new cp4(this, (byte) 0));
        this.j = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new bp4(this, (byte) 1));
    }

    @Override // defpackage.kba
    public final void c(boolean z) {
        if (this.a.getSuffixText() == null) {
            return;
        }
        d(z);
    }

    public final void d(boolean z) {
        boolean z2 = this.a.g() == z;
        if (z && !this.i.isRunning()) {
            this.j.cancel();
            this.i.start();
            if (z2) {
                this.i.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.i.cancel();
        this.j.start();
        if (z2) {
            this.j.end();
        }
    }

    public final boolean e() {
        EditText editText = this.a.getEditText();
        if (editText != null) {
            return (editText.hasFocus() || this.c.hasFocus()) && editText.getText().length() > 0;
        }
        return false;
    }
}
