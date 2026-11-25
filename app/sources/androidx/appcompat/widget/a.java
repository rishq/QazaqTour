package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.qazaqtour.qazaqtour.R;
import defpackage.a6e;
import defpackage.dzk;
import defpackage.e0l;
import defpackage.f0l;
import defpackage.jc;
import defpackage.kc;
import defpackage.m0l;
import defpackage.mc;
import defpackage.n0l;
import defpackage.oc;
import defpackage.ozk;
import defpackage.s0f;
import defpackage.sc;
import defpackage.sgx;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f0l {
    public final Context b;
    public Context c;
    public dzk d;
    public final LayoutInflater e;
    public e0l f;
    public n0l i;
    public int j;
    public mc k;
    public Drawable l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public jc u;
    public jc v;
    public a6e w;
    public kc x;
    public int z;
    public final int g = R.layout.abc_action_menu_layout;
    public final int h = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray t = new SparseBooleanArray();
    public final s0f y = new s0f((Object) this, (byte) 6);

    public a(Context context) {
        this.b = context;
        this.e = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(ozk ozkVar, View view, ViewGroup viewGroup) {
        View actionView = ozkVar.getActionView();
        if (actionView == null || ozkVar.e()) {
            m0l m0lVar = view instanceof m0l ? (m0l) view : (m0l) this.e.inflate(this.h, viewGroup, false);
            m0lVar.b(ozkVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) m0lVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.i);
            kc kcVar = this.x;
            if (kcVar == null) {
                kcVar = new kc(this);
                this.x = kcVar;
            }
            actionMenuItemView.setPopupCallback(kcVar);
            actionView = (View) m0lVar;
        }
        actionView.setVisibility(ozkVar.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof oc)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    public final boolean b() {
        Object obj;
        a6e a6eVar = this.w;
        if (a6eVar != null && (obj = this.i) != null) {
            ((View) obj).removeCallbacks(a6eVar);
            this.w = null;
            return true;
        }
        jc jcVar = this.u;
        if (jcVar == null) {
            return false;
        }
        jcVar.a();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f0l
    public final boolean c(sgx sgxVar) {
        boolean z = false;
        if (sgxVar.hasVisibleItems()) {
            sgx sgxVar2 = sgxVar;
            while (sgxVar2.z() != this.d) {
                sgxVar2 = (sgx) sgxVar2.z();
            }
            MenuItem item = sgxVar2.getItem();
            ViewGroup viewGroup = (ViewGroup) this.i;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof m0l) && ((m0l) childAt).getItemData() == item) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.z = ((ozk) sgxVar.getItem()).a;
                int size = sgxVar.f.size();
                for (int i2 = 0; i2 < size; i2++) {
                    MenuItem item2 = sgxVar.getItem(i2);
                    if (item2.isVisible() && item2.getIcon() != null) {
                        z = true;
                        break;
                    }
                }
                jc jcVar = new jc(this, this.c, sgxVar, view);
                this.v = jcVar;
                jcVar.e(z);
                this.v.f();
                e0l e0lVar = this.f;
                if (e0lVar != null) {
                    e0lVar.l(sgxVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f0l
    public final boolean d(ozk ozkVar) {
        return false;
    }

    @Override // defpackage.f0l
    public final void e(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof ActionMenuPresenter$SavedState) && (i = ((ActionMenuPresenter$SavedState) parcelable).b) > 0 && (menuItemFindItem = this.d.findItem(i)) != null) {
            c((sgx) menuItemFindItem.getSubMenu());
        }
    }

    @Override // defpackage.f0l
    public final void f(dzk dzkVar, boolean z) {
        b();
        jc jcVar = this.v;
        if (jcVar != null) {
            jcVar.a();
        }
        e0l e0lVar = this.f;
        if (e0lVar != null) {
            e0lVar.f(dzkVar, z);
        }
    }

    @Override // defpackage.f0l
    public final void g(e0l e0lVar) {
        throw null;
    }

    @Override // defpackage.f0l
    public final int getId() {
        return this.j;
    }

    @Override // defpackage.f0l
    public final Parcelable h() {
        ActionMenuPresenter$SavedState actionMenuPresenter$SavedState = new ActionMenuPresenter$SavedState();
        actionMenuPresenter$SavedState.b = this.z;
        return actionMenuPresenter$SavedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f0l
    public final void i(boolean z) {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.i;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            dzk dzkVar = this.d;
            if (dzkVar != null) {
                dzkVar.k();
                ArrayList arrayListN = this.d.n();
                int size = arrayListN.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    ozk ozkVar = (ozk) arrayListN.get(i2);
                    if ((ozkVar.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        ozk itemData = childAt instanceof m0l ? ((m0l) childAt).getItemData() : null;
                        View viewA = a(ozkVar, childAt, viewGroup);
                        if (ozkVar != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.i).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.k) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.i).requestLayout();
        dzk dzkVar2 = this.d;
        if (dzkVar2 != null) {
            dzkVar2.k();
            ArrayList arrayList2 = dzkVar2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                sc scVar = ((ozk) arrayList2.get(i3)).A;
            }
        }
        dzk dzkVar3 = this.d;
        if (dzkVar3 != null) {
            dzkVar3.k();
            arrayList = dzkVar3.j;
        }
        if (this.n && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((ozk) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        mc mcVar = this.k;
        if (z2) {
            if (mcVar == null) {
                mcVar = new mc(this, this.b);
                this.k = mcVar;
            }
            ViewGroup viewGroup3 = (ViewGroup) mcVar.getParent();
            if (viewGroup3 != this.i) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.i;
                mc mcVar2 = this.k;
                actionMenuView.getClass();
                oc ocVar = new oc();
                ((LinearLayout.LayoutParams) ocVar).gravity = 16;
                ocVar.a = true;
                actionMenuView.addView(mcVar2, ocVar);
            }
        } else if (mcVar != null) {
            Object parent = mcVar.getParent();
            Object obj = this.i;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.k);
            }
        }
        ((ActionMenuView) this.i).setOverflowReserved(this.n);
    }

    @Override // defpackage.f0l
    public final boolean j() {
        int size;
        ArrayList arrayListN;
        int i;
        boolean z;
        a aVar = this;
        dzk dzkVar = aVar.d;
        if (dzkVar != null) {
            arrayListN = dzkVar.n();
            size = arrayListN.size();
        } else {
            size = 0;
            arrayListN = null;
        }
        int i2 = aVar.r;
        int i3 = aVar.q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) aVar.i;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            ozk ozkVar = (ozk) arrayListN.get(i4);
            int i7 = ozkVar.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (aVar.s && ozkVar.C) {
                i2 = 0;
            }
            i4++;
        }
        if (aVar.n && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = aVar.t;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            ozk ozkVar2 = (ozk) arrayListN.get(i9);
            int i11 = ozkVar2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = ozkVar2.b;
            if (z3) {
                View viewA = aVar.a(ozkVar2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                ozkVar2.g(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewA2 = aVar.a(ozkVar2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            ozk ozkVar3 = (ozk) arrayListN.get(i13);
                            if (ozkVar3.b == i12) {
                                if ((ozkVar3.x & 32) == 32) {
                                    i8++;
                                }
                                ozkVar3.g(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    ozkVar2.g(z5);
                } else {
                    ozkVar2.g(false);
                }
                i9++;
                i = 2;
                aVar = this;
                z = true;
            }
            i9++;
            i = 2;
            aVar = this;
            z = true;
        }
        return z;
    }

    @Override // defpackage.f0l
    public final boolean k(ozk ozkVar) {
        return false;
    }

    @Override // defpackage.f0l
    public final void l(Context context, dzk dzkVar) {
        this.c = context;
        LayoutInflater.from(context);
        this.d = dzkVar;
        Resources resources = context.getResources();
        if (!this.o) {
            this.n = true;
        }
        int i = 2;
        this.p = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.r = i;
        int measuredWidth = this.p;
        if (this.n) {
            if (this.k == null) {
                mc mcVar = new mc(this, this.b);
                this.k = mcVar;
                if (this.m) {
                    mcVar.setImageDrawable(this.l);
                    this.l = null;
                    this.m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.k.getMeasuredWidth();
        } else {
            this.k = null;
        }
        this.q = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean m() {
        jc jcVar = this.u;
        return jcVar != null && jcVar.c();
    }

    public final boolean n() {
        dzk dzkVar;
        boolean z = false;
        if (this.n && !m() && (dzkVar = this.d) != null && this.i != null && this.w == null) {
            dzkVar.k();
            if (!dzkVar.j.isEmpty()) {
                a6e a6eVar = new a6e(this, new jc(this, this.c, this.d, this.k), z, (byte) 1);
                this.w = a6eVar;
                ((View) this.i).post(a6eVar);
                return true;
            }
        }
        return false;
    }
}
