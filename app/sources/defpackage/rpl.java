package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import com.google.android.material.navigation.a;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rpl extends ViewGroup implements n0l {
    public static final int[] D = {R.attr.state_checked};
    public static final int[] E = {-16842910};
    public ColorStateList A;
    public a B;
    public dzk C;
    public final oq2 b;
    public final vh3 c;
    public final tvq d;
    public final SparseArray e;
    public int f;
    public ppl[] g;
    public int h;
    public int i;
    public ColorStateList j;
    public int k;
    public ColorStateList l;
    public final ColorStateList m;
    public int n;
    public int o;
    public Drawable p;
    public int q;
    public final SparseArray r;
    public int s;
    public int t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public swv y;
    public boolean z;

    public rpl(Context context) {
        super(context);
        this.d = new tvq(5);
        this.e = new SparseArray(5);
        this.h = 0;
        this.i = 0;
        this.r = new SparseArray(5);
        this.s = -1;
        this.t = -1;
        this.z = false;
        this.m = c();
        if (isInEditMode()) {
            this.b = null;
        } else {
            oq2 oq2Var = new oq2();
            this.b = oq2Var;
            oq2Var.T(0);
            Context context2 = getContext();
            int integer = getResources().getInteger(com.alltrails.alltrails.R.integer.material_motion_duration_long_1);
            TypedValue typedValueV0 = bb20.v0(com.alltrails.alltrails.R.attr.motionDurationLong1, context2);
            if (typedValueV0 != null && typedValueV0.type == 16) {
                integer = typedValueV0.data;
            }
            oq2Var.H(integer);
            oq2Var.J(hzg.S(getContext(), ve1.b));
            oq2Var.P(new zny());
        }
        this.c = new vh3((dh3) this, (byte) 1);
        WeakHashMap weakHashMap = tj20.a;
        setImportantForAccessibility(1);
    }

    private ppl getNewItem() {
        ppl pplVar = (ppl) this.d.acquire();
        return pplVar == null ? new ch3(getContext()) : pplVar;
    }

    private void setBadgeIfNeeded(ppl pplVar) {
        mz2 mz2Var;
        int id = pplVar.getId();
        if (id == -1 || (mz2Var = (mz2) this.r.get(id)) == null) {
            return;
        }
        pplVar.setBadge(mz2Var);
    }

    @Override // defpackage.n0l
    public final void a(dzk dzkVar) {
        this.C = dzkVar;
    }

    public final void b() {
        removeAllViews();
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                if (pplVar != null) {
                    this.d.a(pplVar);
                    ImageView imageView = pplVar.l;
                    if (pplVar.C != null) {
                        if (imageView != null) {
                            pplVar.setClipChildren(true);
                            pplVar.setClipToPadding(true);
                            zi3.v(pplVar.C, imageView);
                        }
                        pplVar.C = null;
                    }
                    pplVar.q = null;
                    pplVar.w = 0.0f;
                    pplVar.b = false;
                }
            }
        }
        if (this.C.f.size() == 0) {
            this.h = 0;
            this.i = 0;
            this.g = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.C.f.size(); i++) {
            hashSet.add(Integer.valueOf(this.C.getItem(i).getItemId()));
        }
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.r;
            if (i2 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i2++;
        }
        this.g = new ppl[this.C.f.size()];
        int i3 = this.f;
        boolean z = i3 != -1 ? i3 == 0 : this.C.n().size() > 3;
        for (int i4 = 0; i4 < this.C.f.size(); i4++) {
            this.B.c = true;
            this.C.getItem(i4).setCheckable(true);
            this.B.c = false;
            ppl newItem = getNewItem();
            this.g[i4] = newItem;
            newItem.setIconTintList(this.j);
            newItem.setIconSize(this.k);
            newItem.setTextColor(this.m);
            newItem.setTextAppearanceInactive(this.n);
            newItem.setTextAppearanceActive(this.o);
            newItem.setTextColor(this.l);
            int i5 = this.s;
            if (i5 != -1) {
                newItem.setItemPaddingTop(i5);
            }
            int i6 = this.t;
            if (i6 != -1) {
                newItem.setItemPaddingBottom(i6);
            }
            newItem.setActiveIndicatorWidth(this.v);
            newItem.setActiveIndicatorHeight(this.w);
            newItem.setActiveIndicatorMarginHorizontal(this.x);
            newItem.setActiveIndicatorDrawable(d());
            newItem.setActiveIndicatorResizeable(this.z);
            newItem.setActiveIndicatorEnabled(this.u);
            Drawable drawable = this.p;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.q);
            }
            newItem.setShifting(z);
            newItem.setLabelVisibilityMode(this.f);
            ozk ozkVar = (ozk) this.C.getItem(i4);
            newItem.b(ozkVar);
            newItem.setItemPosition(i4);
            int i7 = ozkVar.a;
            newItem.setOnTouchListener((View.OnTouchListener) this.e.get(i7));
            newItem.setOnClickListener(this.c);
            int i8 = this.h;
            if (i8 != 0 && i7 == i8) {
                this.i = i4;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.C.f.size() - 1, this.i);
        this.i = iMin;
        this.C.getItem(iMin).setChecked(true);
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListV = szr.v(typedValue.resourceId, getContext());
        if (!getContext().getTheme().resolveAttribute(com.alltrails.alltrails.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i = typedValue.data;
        int defaultColor = colorStateListV.getDefaultColor();
        int[] iArr = D;
        int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
        int[] iArr3 = E;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListV.getColorForState(iArr3, defaultColor), i, defaultColor});
    }

    public final bmk d() {
        if (this.y == null || this.A == null) {
            return null;
        }
        bmk bmkVar = new bmk(this.y);
        bmkVar.m(this.A);
        return bmkVar;
    }

    public SparseArray<mz2> getBadgeDrawables() {
        return this.r;
    }

    public ColorStateList getIconTintList() {
        return this.j;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.A;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.u;
    }

    public int getItemActiveIndicatorHeight() {
        return this.w;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.x;
    }

    public swv getItemActiveIndicatorShapeAppearance() {
        return this.y;
    }

    public int getItemActiveIndicatorWidth() {
        return this.v;
    }

    public Drawable getItemBackground() {
        ppl[] pplVarArr = this.g;
        return (pplVarArr == null || pplVarArr.length <= 0) ? this.p : pplVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.q;
    }

    public int getItemIconSize() {
        return this.k;
    }

    public int getItemPaddingBottom() {
        return this.t;
    }

    public int getItemPaddingTop() {
        return this.s;
    }

    public int getItemTextAppearanceActive() {
        return this.o;
    }

    public int getItemTextAppearanceInactive() {
        return this.n;
    }

    public ColorStateList getItemTextColor() {
        return this.l;
    }

    public int getLabelVisibilityMode() {
        return this.f;
    }

    public dzk getMenu() {
        return this.C;
    }

    public int getSelectedItemId() {
        return this.h;
    }

    public int getSelectedItemPosition() {
        return this.i;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a8.a(1, this.C.n().size(), 1).a);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.u = z;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setActiveIndicatorEnabled(z);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.w = i;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setActiveIndicatorHeight(i);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.x = i;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setActiveIndicatorMarginHorizontal(i);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z) {
        this.z = z;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setActiveIndicatorResizeable(z);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(swv swvVar) {
        this.y = swvVar;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.v = i;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setActiveIndicatorWidth(i);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.p = drawable;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.q = i;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setItemBackground(i);
            }
        }
    }

    public void setItemIconSize(int i) {
        this.k = i;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setIconSize(i);
            }
        }
    }

    public void setItemPaddingBottom(int i) {
        this.t = i;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setItemPaddingBottom(i);
            }
        }
    }

    public void setItemPaddingTop(int i) {
        this.s = i;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setItemPaddingTop(i);
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.o = i;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.l;
                if (colorStateList != null) {
                    pplVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.n = i;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.l;
                if (colorStateList != null) {
                    pplVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.l = colorStateList;
        ppl[] pplVarArr = this.g;
        if (pplVarArr != null) {
            for (ppl pplVar : pplVarArr) {
                pplVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.f = i;
    }

    public void setPresenter(a aVar) {
        this.B = aVar;
    }
}
