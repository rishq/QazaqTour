package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class kl1 extends pg5 implements qk1 {
    public il1 f;
    public final jl1 g;

    public kl1(Context context, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(context, i2);
        this.g = new jl1(this);
        xk1 xk1VarD = d();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((il1) xk1VarD).U = i;
        xk1VarD.d();
    }

    @Override // defpackage.pg5, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        il1 il1Var = (il1) d();
        il1Var.x();
        ((ViewGroup) il1Var.B.findViewById(android.R.id.content)).addView(view, layoutParams);
        il1Var.n.b(il1Var.m.getCallback());
    }

    public final xk1 d() {
        il1 il1Var = this.f;
        if (il1Var != null) {
            return il1Var;
        }
        wk1 wk1Var = xk1.b;
        il1 il1Var2 = new il1(getContext(), getWindow(), this, this);
        this.f = il1Var2;
        return il1Var2;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        d().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        jl1 jl1Var = this.g;
        if (jl1Var == null) {
            return false;
        }
        return jl1Var.b.e(keyEvent);
    }

    public final boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        il1 il1Var = (il1) d();
        il1Var.x();
        return il1Var.m.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        d().b();
    }

    @Override // defpackage.pg5, android.app.Dialog
    public void onCreate(Bundle bundle) {
        d().a();
        super.onCreate(bundle);
        d().d();
    }

    @Override // defpackage.pg5, android.app.Dialog
    public final void onStop() {
        super.onStop();
        il1 il1Var = (il1) d();
        il1Var.A();
        xb xbVar = il1Var.p;
        if (xbVar != null) {
            xbVar.x(false);
        }
    }

    @Override // defpackage.qk1
    public final rc onWindowStartingSupportActionMode(qc qcVar) {
        return null;
    }

    @Override // defpackage.pg5, android.app.Dialog
    public void setContentView(int i) {
        b();
        d().h(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        d().l(getContext().getString(i));
    }

    @Override // defpackage.pg5, android.app.Dialog
    public void setContentView(View view) {
        b();
        d().i(view);
    }

    @Override // defpackage.pg5, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        d().k(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        d().l(charSequence);
    }

    @Override // defpackage.qk1
    public final void onSupportActionModeFinished(rc rcVar) {
    }

    @Override // defpackage.qk1
    public final void onSupportActionModeStarted(rc rcVar) {
    }
}
