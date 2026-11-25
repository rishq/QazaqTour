package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.a;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x1x extends rc implements bzk {
    public final Context d;
    public final ActionBarContextView e;
    public final tb60 f;
    public WeakReference g;
    public boolean h;
    public final dzk i;

    public x1x(Context context, ActionBarContextView actionBarContextView, tb60 tb60Var) {
        this.d = context;
        this.e = actionBarContextView;
        this.f = tb60Var;
        dzk dzkVar = new dzk(actionBarContextView.getContext());
        dzkVar.l = true;
        this.i = dzkVar;
        dzkVar.e = this;
    }

    @Override // defpackage.rc
    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.f.q(this);
    }

    @Override // defpackage.rc
    public final View b() {
        WeakReference weakReference = this.g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.rc
    public final dzk c() {
        return this.i;
    }

    @Override // defpackage.rc
    public final MenuInflater d() {
        return new gsx(this.e.getContext());
    }

    @Override // defpackage.rc
    public final CharSequence e() {
        return this.e.getSubtitle();
    }

    @Override // defpackage.rc
    public final CharSequence f() {
        return this.e.getTitle();
    }

    @Override // defpackage.rc
    public final void g() {
        this.f.x(this, this.i);
    }

    @Override // defpackage.rc
    public final boolean h() {
        return this.e.t;
    }

    @Override // defpackage.rc
    public final void i(View view) {
        this.e.setCustomView(view);
        this.g = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.bzk
    public final void j(dzk dzkVar) {
        g();
        a aVar = this.e.e;
        if (aVar != null) {
            aVar.n();
        }
    }

    @Override // defpackage.rc
    public final void k(int i) {
        l(this.d.getString(i));
    }

    @Override // defpackage.rc
    public final void l(CharSequence charSequence) {
        this.e.setSubtitle(charSequence);
    }

    @Override // defpackage.rc
    public final void m(int i) {
        o(this.d.getString(i));
    }

    @Override // defpackage.bzk
    public final boolean n(dzk dzkVar, MenuItem menuItem) {
        return ((qc) this.f.c).o(this, menuItem);
    }

    @Override // defpackage.rc
    public final void o(CharSequence charSequence) {
        this.e.setTitle(charSequence);
    }

    @Override // defpackage.rc
    public final void p(boolean z) {
        this.c = z;
        this.e.setTitleOptional(z);
    }
}
