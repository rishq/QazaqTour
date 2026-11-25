package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class sgx extends dzk implements SubMenu {
    public final ozk A;
    public final dzk z;

    public sgx(Context context, dzk dzkVar, ozk ozkVar) {
        super(context);
        this.z = dzkVar;
        this.A = ozkVar;
    }

    @Override // defpackage.dzk
    public final boolean d(ozk ozkVar) {
        return this.z.d(ozkVar);
    }

    @Override // defpackage.dzk
    public final boolean e(dzk dzkVar, MenuItem menuItem) {
        return super.e(dzkVar, menuItem) || this.z.e(dzkVar, menuItem);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.dzk
    public final boolean h(ozk ozkVar) {
        return this.z.h(ozkVar);
    }

    @Override // defpackage.dzk
    public final String l() {
        ozk ozkVar = this.A;
        int i = ozkVar != null ? ozkVar.a : 0;
        if (i == 0) {
            return null;
        }
        return fbu.f(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.dzk
    public final dzk m() {
        return this.z.m();
    }

    @Override // defpackage.dzk
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.dzk
    public final boolean p() {
        return this.z.p();
    }

    @Override // defpackage.dzk
    public final boolean q() {
        return this.z.q();
    }

    @Override // defpackage.dzk, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        w(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        w(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        w(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.dzk, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    public final dzk z() {
        return this.z;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        w(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        w(i, null, 0, null, null);
        return this;
    }
}
