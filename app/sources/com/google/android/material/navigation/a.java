package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import defpackage.dh3;
import defpackage.dzk;
import defpackage.f0l;
import defpackage.mz2;
import defpackage.oq2;
import defpackage.ozk;
import defpackage.ppl;
import defpackage.sgx;
import defpackage.xp00;
import defpackage.zi3;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f0l {
    public dh3 b;
    public boolean c;
    public boolean d;

    @Override // defpackage.f0l
    public final boolean c(sgx sgxVar) {
        return false;
    }

    @Override // defpackage.f0l
    public final boolean d(ozk ozkVar) {
        return false;
    }

    @Override // defpackage.f0l
    public final void e(Parcelable parcelable) {
        if (parcelable instanceof NavigationBarPresenter$SavedState) {
            dh3 dh3Var = this.b;
            NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = (NavigationBarPresenter$SavedState) parcelable;
            int i = navigationBarPresenter$SavedState.b;
            int size = dh3Var.C.f.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = dh3Var.C.getItem(i2);
                if (i == item.getItemId()) {
                    dh3Var.h = i;
                    dh3Var.i = i2;
                    item.setChecked(true);
                    break;
                }
            }
            SparseArray sparseArrayP = zi3.p(this.b.getContext(), navigationBarPresenter$SavedState.c);
            dh3 dh3Var2 = this.b;
            SparseArray sparseArray = dh3Var2.r;
            for (int i3 = 0; i3 < sparseArrayP.size(); i3++) {
                int iKeyAt = sparseArrayP.keyAt(i3);
                if (sparseArray.indexOfKey(iKeyAt) < 0) {
                    sparseArray.append(iKeyAt, sparseArrayP.get(iKeyAt));
                }
            }
            ppl[] pplVarArr = dh3Var2.g;
            if (pplVarArr != null) {
                for (ppl pplVar : pplVarArr) {
                    pplVar.setBadge((mz2) sparseArray.get(pplVar.getId()));
                }
            }
        }
    }

    @Override // defpackage.f0l
    public final int getId() {
        return this.d ? 1 : 0;
    }

    @Override // defpackage.f0l
    public final Parcelable h() {
        NavigationBarPresenter$SavedState navigationBarPresenter$SavedState = new NavigationBarPresenter$SavedState();
        navigationBarPresenter$SavedState.b = this.b.getSelectedItemId();
        navigationBarPresenter$SavedState.c = zi3.s(this.b.getBadgeDrawables());
        return navigationBarPresenter$SavedState;
    }

    @Override // defpackage.f0l
    public final void i(boolean z) {
        oq2 oq2Var;
        if (this.c) {
            return;
        }
        dh3 dh3Var = this.b;
        if (z) {
            dh3Var.b();
            return;
        }
        dzk dzkVar = dh3Var.C;
        if (dzkVar == null || dh3Var.g == null) {
            return;
        }
        int size = dzkVar.f.size();
        if (size != dh3Var.g.length) {
            dh3Var.b();
            return;
        }
        int i = dh3Var.h;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = dh3Var.C.getItem(i2);
            if (item.isChecked()) {
                dh3Var.h = item.getItemId();
                dh3Var.i = i2;
            }
        }
        if (i != dh3Var.h && (oq2Var = dh3Var.b) != null) {
            xp00.a(oq2Var, dh3Var);
        }
        int i3 = dh3Var.f;
        boolean z2 = i3 != -1 ? i3 == 0 : dh3Var.C.n().size() > 3;
        for (int i4 = 0; i4 < size; i4++) {
            dh3Var.B.c = true;
            dh3Var.g[i4].setLabelVisibilityMode(dh3Var.f);
            dh3Var.g[i4].setShifting(z2);
            dh3Var.g[i4].b((ozk) dh3Var.C.getItem(i4));
            dh3Var.B.c = false;
        }
    }

    @Override // defpackage.f0l
    public final boolean j() {
        return false;
    }

    @Override // defpackage.f0l
    public final boolean k(ozk ozkVar) {
        return false;
    }

    @Override // defpackage.f0l
    public final void l(Context context, dzk dzkVar) {
        this.b.C = dzkVar;
    }

    @Override // defpackage.f0l
    public final void f(dzk dzkVar, boolean z) {
    }
}
