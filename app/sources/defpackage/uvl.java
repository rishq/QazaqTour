package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ParcelableSparseArray;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uvl implements f0l {
    public NavigationMenuView b;
    public LinearLayout c;
    public dzk d;
    public boolean e;
    public mvl f;
    public LayoutInflater g;
    public ColorStateList i;
    public ColorStateList k;
    public ColorStateList l;
    public Drawable m;
    public RippleDrawable n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public int x;
    public int y;
    public int z;
    public int h = 0;
    public int j = 0;
    public boolean w = true;
    public int A = -1;
    public final zb B = new zb(this, 9);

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
        ozk ozkVar;
        View actionView;
        ParcelableSparseArray parcelableSparseArray;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.b.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                mvl mvlVar = this.f;
                ArrayList arrayList = mvlVar.b;
                int i = bundle2.getInt("android:menu:checked", 0);
                if (i != 0) {
                    mvlVar.d = true;
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ovl ovlVar = (ovl) arrayList.get(i2);
                        if (ovlVar instanceof qvl) {
                            ozk ozkVar2 = ((qvl) ovlVar).a;
                            if (ozkVar2.a == i) {
                                mvlVar.g(ozkVar2);
                                break;
                            }
                        }
                    }
                    mvlVar.d = false;
                    mvlVar.a();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ovl ovlVar2 = (ovl) arrayList.get(i3);
                        if ((ovlVar2 instanceof qvl) && (actionView = (ozkVar = ((qvl) ovlVar2).a).getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray2.get(ozkVar.a)) != null) {
                            actionView.restoreHierarchyState(parcelableSparseArray);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.c.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // defpackage.f0l
    public final int getId() {
        return this.e ? 1 : 0;
    }

    @Override // defpackage.f0l
    public final Parcelable h() {
        ozk ozkVar;
        View actionView;
        Bundle bundle = new Bundle();
        if (this.b != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.b.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        mvl mvlVar = this.f;
        if (mvlVar != null) {
            ArrayList arrayList = mvlVar.b;
            Bundle bundle2 = new Bundle();
            ozk ozkVar2 = mvlVar.c;
            if (ozkVar2 != null) {
                bundle2.putInt("android:menu:checked", ozkVar2.a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ovl ovlVar = (ovl) arrayList.get(i);
                if ((ovlVar instanceof qvl) && (actionView = (ozkVar = ((qvl) ovlVar).a).getActionView()) != null) {
                    ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                    actionView.saveHierarchyState(parcelableSparseArray);
                    sparseArray2.put(ozkVar.a, parcelableSparseArray);
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.c != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.c.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // defpackage.f0l
    public final void i(boolean z) {
        mvl mvlVar = this.f;
        if (mvlVar != null) {
            mvlVar.a();
            mvlVar.notifyDataSetChanged();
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
        this.g = LayoutInflater.from(context);
        this.d = dzkVar;
        this.z = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // defpackage.f0l
    public final void f(dzk dzkVar, boolean z) {
    }
}
