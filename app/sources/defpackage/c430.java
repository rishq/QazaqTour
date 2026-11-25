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
public final class c430 extends rc implements bzk {
    public final Context d;
    public final dzk e;
    public tb60 f;
    public WeakReference g;
    public final /* synthetic */ d430 h;

    public c430(d430 d430Var, Context context, tb60 tb60Var) {
        this.h = d430Var;
        this.d = context;
        this.f = tb60Var;
        dzk dzkVar = new dzk(context);
        dzkVar.l = true;
        this.e = dzkVar;
        dzkVar.e = this;
    }

    @Override // defpackage.rc
    public final void a() {
        d430 d430Var = this.h;
        if (d430Var.i != this) {
            return;
        }
        boolean z = d430Var.p;
        boolean z2 = d430Var.q;
        if (z || z2) {
            d430Var.j = this;
            d430Var.k = this.f;
        } else {
            this.f.q(this);
        }
        this.f = null;
        d430Var.C(false);
        ActionBarContextView actionBarContextView = d430Var.f;
        if (actionBarContextView.l == null) {
            actionBarContextView.e();
        }
        d430Var.c.setHideOnContentScrollEnabled(d430Var.v);
        d430Var.i = null;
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
        return this.e;
    }

    @Override // defpackage.rc
    public final MenuInflater d() {
        return new gsx(this.d);
    }

    @Override // defpackage.rc
    public final CharSequence e() {
        return this.h.f.getSubtitle();
    }

    @Override // defpackage.rc
    public final CharSequence f() {
        return this.h.f.getTitle();
    }

    @Override // defpackage.rc
    public final void g() {
        if (this.h.i != this) {
            return;
        }
        dzk dzkVar = this.e;
        dzkVar.y();
        try {
            this.f.x(this, dzkVar);
        } finally {
            dzkVar.x();
        }
    }

    @Override // defpackage.rc
    public final boolean h() {
        return this.h.f.t;
    }

    @Override // defpackage.rc
    public final void i(View view) {
        this.h.f.setCustomView(view);
        this.g = new WeakReference(view);
    }

    @Override // defpackage.bzk
    public final void j(dzk dzkVar) {
        if (this.f == null) {
            return;
        }
        g();
        a aVar = this.h.f.e;
        if (aVar != null) {
            aVar.n();
        }
    }

    @Override // defpackage.rc
    public final void k(int i) {
        l(this.h.a.getResources().getString(i));
    }

    @Override // defpackage.rc
    public final void l(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override // defpackage.rc
    public final void m(int i) {
        o(this.h.a.getResources().getString(i));
    }

    @Override // defpackage.bzk
    public final boolean n(dzk dzkVar, MenuItem menuItem) {
        tb60 tb60Var = this.f;
        if (tb60Var != null) {
            return ((qc) tb60Var.c).o(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.rc
    public final void o(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override // defpackage.rc
    public final void p(boolean z) {
        this.c = z;
        this.h.f.setTitleOptional(z);
    }

    public final boolean q() {
        dzk dzkVar = this.e;
        dzkVar.y();
        try {
            return ((qc) this.f.c).v(this, dzkVar);
        } finally {
            dzkVar.x();
        }
    }
}
