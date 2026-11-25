package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import defpackage.bmk;
import defpackage.c6j;
import defpackage.c9j;
import defpackage.dh3;
import defpackage.gsx;
import defpackage.isg;
import defpackage.j740;
import defpackage.n0l;
import defpackage.qpl;
import defpackage.spl;
import defpackage.swv;
import defpackage.tj20;
import defpackage.tpl;
import defpackage.uq50;
import defpackage.uvr;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends FrameLayout {
    public final qpl b;
    public final dh3 c;
    public final a d;
    public ColorStateList e;
    public gsx f;
    public tpl g;

    public b(Context context, AttributeSet attributeSet) {
        super(j740.f0(context, attributeSet, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView), attributeSet, R.attr.bottomNavigationStyle);
        a aVar = new a();
        aVar.c = false;
        this.d = aVar;
        Context context2 = getContext();
        c9j c9jVarP = isg.P(context2, attributeSet, uvr.F, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, 10, 9);
        qpl qplVar = new qpl(context2, getClass(), getMaxItemCount());
        this.b = qplVar;
        dh3 dh3Var = new dh3(context2);
        this.c = dh3Var;
        aVar.b = dh3Var;
        aVar.d = true;
        dh3Var.setPresenter(aVar);
        qplVar.b(aVar, qplVar.a);
        getContext();
        aVar.b.C = qplVar;
        TypedArray typedArray = (TypedArray) c9jVarP.d;
        if (typedArray.hasValue(5)) {
            dh3Var.setIconTintList(c9jVarP.l(5));
        } else {
            dh3Var.setIconTintList(dh3Var.c());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(4, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (typedArray.hasValue(10)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(10, 0));
        }
        if (typedArray.hasValue(9)) {
            setItemTextAppearanceActive(typedArray.getResourceId(9, 0));
        }
        if (typedArray.hasValue(11)) {
            setItemTextColor(c9jVarP.l(11));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            bmk bmkVar = new bmk();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                bmkVar.m(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            bmkVar.j(context2);
            WeakHashMap weakHashMap = tj20.a;
            setBackground(bmkVar);
        }
        if (typedArray.hasValue(7)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(7, 0));
        }
        if (typedArray.hasValue(6)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(6, 0));
        }
        if (typedArray.hasValue(1)) {
            setElevation(typedArray.getDimensionPixelSize(1, 0));
        }
        getBackground().mutate().setTintList(j740.z(context2, c9jVarP, 0));
        setLabelVisibilityMode(typedArray.getInteger(12, -1));
        byte b = 3;
        int resourceId = typedArray.getResourceId(3, 0);
        if (resourceId != 0) {
            dh3Var.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(j740.z(context2, c9jVarP, 8));
        }
        int resourceId2 = typedArray.getResourceId(2, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, uvr.E);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
            setItemActiveIndicatorColor(j740.A(context2, typedArrayObtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(swv.a(context2, typedArrayObtainStyledAttributes.getResourceId(4, 0), 0).a());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (typedArray.hasValue(13)) {
            a(typedArray.getResourceId(13, 0));
        }
        c9jVarP.u();
        addView(dh3Var);
        qplVar.e = new c6j((BottomNavigationView) this, b);
    }

    private MenuInflater getMenuInflater() {
        gsx gsxVar = this.f;
        if (gsxVar != null) {
            return gsxVar;
        }
        gsx gsxVar2 = new gsx(getContext());
        this.f = gsxVar2;
        return gsxVar2;
    }

    public final void a(int i) {
        a aVar = this.d;
        aVar.c = true;
        getMenuInflater().inflate(i, this.b);
        aVar.c = false;
        aVar.i(true);
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.c.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.c.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.c.getItemActiveIndicatorMarginHorizontal();
    }

    public swv getItemActiveIndicatorShapeAppearance() {
        return this.c.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.c.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.c.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.c.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.c.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.c.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.c.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.c.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.e;
    }

    public int getItemTextAppearanceActive() {
        return this.c.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.c.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.c.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.c.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.b;
    }

    public n0l getMenuView() {
        return this.c;
    }

    public a getPresenter() {
        return this.d;
    }

    public int getSelectedItemId() {
        return this.c.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq50.Y(this);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof NavigationBarView$SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        NavigationBarView$SavedState navigationBarView$SavedState = (NavigationBarView$SavedState) parcelable;
        super.onRestoreInstanceState(navigationBarView$SavedState.a());
        this.b.f(navigationBarView$SavedState.d);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        NavigationBarView$SavedState navigationBarView$SavedState = new NavigationBarView$SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        navigationBarView$SavedState.d = bundle;
        this.b.g(bundle);
        return navigationBarView$SavedState;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        uq50.W(this, f);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.c.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.c.setItemActiveIndicatorEnabled(z);
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.c.setItemActiveIndicatorHeight(i);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.c.setItemActiveIndicatorMarginHorizontal(i);
    }

    public void setItemActiveIndicatorShapeAppearance(swv swvVar) {
        this.c.setItemActiveIndicatorShapeAppearance(swvVar);
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.c.setItemActiveIndicatorWidth(i);
    }

    public void setItemBackground(Drawable drawable) {
        this.c.setItemBackground(drawable);
        this.e = null;
    }

    public void setItemBackgroundResource(int i) {
        this.c.setItemBackgroundRes(i);
        this.e = null;
    }

    public void setItemIconSize(int i) {
        this.c.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.c.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i) {
        this.c.setItemPaddingBottom(i);
    }

    public void setItemPaddingTop(int i) {
        this.c.setItemPaddingTop(i);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        ColorStateList colorStateList2 = this.e;
        dh3 dh3Var = this.c;
        if (colorStateList2 == colorStateList) {
            if (colorStateList != null || dh3Var.getItemBackground() == null) {
                return;
            }
            dh3Var.setItemBackground(null);
            return;
        }
        this.e = colorStateList;
        if (colorStateList == null) {
            dh3Var.setItemBackground(null);
        } else {
            dh3Var.setItemBackground(new RippleDrawable(j740.u(colorStateList), null, null));
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.c.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.c.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.c.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        dh3 dh3Var = this.c;
        if (dh3Var.getLabelVisibilityMode() != i) {
            dh3Var.setLabelVisibilityMode(i);
            this.d.i(false);
        }
    }

    public void setOnItemSelectedListener(tpl tplVar) {
        this.g = tplVar;
    }

    public void setSelectedItemId(int i) {
        qpl qplVar = this.b;
        MenuItem menuItemFindItem = qplVar.findItem(i);
        if (menuItemFindItem == null || qplVar.s(menuItemFindItem, this.d, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    public void setOnItemReselectedListener(spl splVar) {
    }
}
