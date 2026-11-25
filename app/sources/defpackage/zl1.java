package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zl1 implements em1, DialogInterface.OnClickListener {
    public sx b;
    public am1 c;
    public CharSequence d;
    public final /* synthetic */ AppCompatSpinner e;

    public zl1(AppCompatSpinner appCompatSpinner) {
        this.e = appCompatSpinner;
    }

    @Override // defpackage.em1
    public final boolean b() {
        sx sxVar = this.b;
        if (sxVar != null) {
            return sxVar.isShowing();
        }
        return false;
    }

    @Override // defpackage.em1
    public final int c() {
        return 0;
    }

    @Override // defpackage.em1
    public final void d(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.em1
    public final void dismiss() {
        sx sxVar = this.b;
        if (sxVar != null) {
            sxVar.dismiss();
            this.b = null;
        }
    }

    @Override // defpackage.em1
    public final CharSequence f() {
        return this.d;
    }

    @Override // defpackage.em1
    public final Drawable g() {
        return null;
    }

    @Override // defpackage.em1
    public final void h(CharSequence charSequence) {
        this.d = charSequence;
    }

    @Override // defpackage.em1
    public final void i(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.em1
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.em1
    public final void k(int i, int i2) {
        if (this.c == null) {
            return;
        }
        AppCompatSpinner appCompatSpinner = this.e;
        rx rxVar = new rx(appCompatSpinner.getPopupContext());
        CharSequence charSequence = this.d;
        if (charSequence != null) {
            rxVar.setTitle(charSequence);
        }
        am1 am1Var = this.c;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        nx nxVar = rxVar.a;
        nxVar.p = am1Var;
        nxVar.q = this;
        nxVar.v = selectedItemPosition;
        nxVar.u = true;
        sx sxVarCreate = rxVar.create();
        this.b = sxVarCreate;
        AlertController$RecycleListView alertController$RecycleListView = sxVarCreate.h.f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.b.show();
    }

    @Override // defpackage.em1
    public final int m() {
        return 0;
    }

    @Override // defpackage.em1
    public final void n(ListAdapter listAdapter) {
        this.c = (am1) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AppCompatSpinner appCompatSpinner = this.e;
        appCompatSpinner.setSelection(i);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i, this.c.getItemId(i));
        }
        dismiss();
    }

    @Override // defpackage.em1
    public final void p(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }
}
