package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gli implements f0l, AdapterView.OnItemClickListener {
    public Context b;
    public LayoutInflater c;
    public dzk d;
    public ExpandedMenuView e;
    public e0l f;
    public fli g;

    public gli(Context context) {
        this.b = context;
        this.c = LayoutInflater.from(context);
    }

    public final fli a() {
        fli fliVar = this.g;
        if (fliVar != null) {
            return fliVar;
        }
        fli fliVar2 = new fli(this);
        this.g = fliVar2;
        return fliVar2;
    }

    public final n0l b(ViewGroup viewGroup) {
        if (this.e == null) {
            this.e = (ExpandedMenuView) this.c.inflate(R.layout.abc_expanded_menu_layout, viewGroup, false);
            fli fliVar = this.g;
            if (fliVar == null) {
                fliVar = new fli(this);
                this.g = fliVar;
            }
            this.e.setAdapter((ListAdapter) fliVar);
            this.e.setOnItemClickListener(this);
        }
        return this.e;
    }

    @Override // defpackage.f0l
    public final boolean c(sgx sgxVar) {
        boolean zHasVisibleItems = sgxVar.hasVisibleItems();
        Context context = sgxVar.a;
        if (!zHasVisibleItems) {
            return false;
        }
        fzk fzkVar = new fzk();
        fzkVar.b = sgxVar;
        rx rxVar = new rx(context);
        gli gliVar = new gli(rxVar.getContext());
        fzkVar.d = gliVar;
        gliVar.f = fzkVar;
        sgxVar.b(gliVar, context);
        rxVar.a(fzkVar.d.a(), fzkVar);
        View view = sgxVar.o;
        nx nxVar = rxVar.a;
        if (view != null) {
            nxVar.e = view;
        } else {
            nxVar.c = sgxVar.n;
            rxVar.setTitle(sgxVar.m);
        }
        nxVar.n = fzkVar;
        sx sxVarCreate = rxVar.create();
        fzkVar.c = sxVarCreate;
        sxVarCreate.setOnDismissListener(fzkVar);
        WindowManager.LayoutParams attributes = fzkVar.c.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        fzkVar.c.show();
        e0l e0lVar = this.f;
        if (e0lVar == null) {
            return true;
        }
        e0lVar.l(sgxVar);
        return true;
    }

    @Override // defpackage.f0l
    public final boolean d(ozk ozkVar) {
        return false;
    }

    @Override // defpackage.f0l
    public final void e(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.e.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // defpackage.f0l
    public final void f(dzk dzkVar, boolean z) {
        e0l e0lVar = this.f;
        if (e0lVar != null) {
            e0lVar.f(dzkVar, z);
        }
    }

    @Override // defpackage.f0l
    public final void g(e0l e0lVar) {
        this.f = e0lVar;
    }

    @Override // defpackage.f0l
    public final int getId() {
        return 0;
    }

    @Override // defpackage.f0l
    public final Parcelable h() {
        if (this.e == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.e;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // defpackage.f0l
    public final void i(boolean z) {
        fli fliVar = this.g;
        if (fliVar != null) {
            fliVar.notifyDataSetChanged();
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
        if (this.b != null) {
            this.b = context;
            if (this.c == null) {
                this.c = LayoutInflater.from(context);
            }
        }
        this.d = dzkVar;
        fli fliVar = this.g;
        if (fliVar != null) {
            fliVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.d.s(this.g.getItem(i), this, 0);
    }
}
