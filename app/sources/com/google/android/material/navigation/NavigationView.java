package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.NavigationMenuView;
import defpackage.amk;
import defpackage.bmk;
import defpackage.c9j;
import defpackage.gsx;
import defpackage.hag;
import defpackage.isg;
import defpackage.j740;
import defpackage.k530;
import defpackage.kvl;
import defpackage.lj20;
import defpackage.mvl;
import defpackage.ozk;
import defpackage.q6s;
import defpackage.rvl;
import defpackage.swl;
import defpackage.swv;
import defpackage.sx5;
import defpackage.szr;
import defpackage.tj20;
import defpackage.twv;
import defpackage.uq50;
import defpackage.uvl;
import defpackage.uvr;
import defpackage.v0;
import defpackage.xl1;
import defpackage.ykg;
import defpackage.yxu;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class NavigationView extends yxu {
    public static final int[] s = {R.attr.state_checked};
    public static final int[] t = {-16842910};
    public final kvl g;
    public final uvl h;
    public final int i;
    public final int[] j;
    public gsx k;
    public final xl1 l;
    public boolean m;
    public boolean n;
    public final int o;
    public final int p;
    public Path q;
    public final RectF r;

    /* JADX WARN: Code duplicated, block: B:55:0x0199 A[PHI: r15
  0x0199: PHI (r15v4 android.graphics.drawable.Drawable) = 
  (r15v3 android.graphics.drawable.Drawable)
  (r15v7 android.graphics.drawable.Drawable)
  (r15v3 android.graphics.drawable.Drawable)
 binds: [B:47:0x0161, B:53:0x0187, B:51:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public NavigationView(Context context, AttributeSet attributeSet) {
        ?? r2;
        ?? r3;
        Context contextF0 = j740.f0(context, attributeSet, com.qazaqtour.qazaqtour.R.attr.navigationViewStyle, com.qazaqtour.qazaqtour.R.style.Widget_Design_NavigationView);
        super(contextF0, attributeSet, com.qazaqtour.qazaqtour.R.attr.navigationViewStyle);
        this.d = new Rect();
        this.e = true;
        this.f = true;
        isg.s(contextF0, attributeSet, com.qazaqtour.qazaqtour.R.attr.navigationViewStyle, com.qazaqtour.qazaqtour.R.style.Widget_Design_ScrimInsetsFrameLayout);
        int[] iArr = uvr.I;
        isg.t(contextF0, attributeSet, iArr, com.qazaqtour.qazaqtour.R.attr.navigationViewStyle, com.qazaqtour.qazaqtour.R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = contextF0.obtainStyledAttributes(attributeSet, iArr, com.qazaqtour.qazaqtour.R.attr.navigationViewStyle, com.qazaqtour.qazaqtour.R.style.Widget_Design_ScrimInsetsFrameLayout);
        this.b = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(true);
        ykg ykgVar = new ykg(this, (byte) 21);
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(this, ykgVar);
        uvl uvlVar = new uvl();
        this.h = uvlVar;
        this.j = new int[2];
        this.m = true;
        this.n = true;
        this.o = 0;
        this.p = 0;
        this.r = new RectF();
        Context context2 = getContext();
        kvl kvlVar = new kvl(context2);
        this.g = kvlVar;
        c9j c9jVarP = isg.P(context2, attributeSet, uvr.G, com.qazaqtour.qazaqtour.R.attr.navigationViewStyle, com.qazaqtour.qazaqtour.R.style.Widget_Design_NavigationView, new int[0]);
        TypedArray typedArray = (TypedArray) c9jVarP.d;
        if (typedArray.hasValue(1)) {
            setBackground(c9jVarP.m(1));
        }
        this.p = typedArray.getDimensionPixelSize(7, 0);
        this.o = typedArray.getInt(0, 0);
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            swv swvVarA = swv.c(context2, attributeSet, com.qazaqtour.qazaqtour.R.attr.navigationViewStyle, com.qazaqtour.qazaqtour.R.style.Widget_Design_NavigationView).a();
            Drawable background = getBackground();
            bmk bmkVar = new bmk(swvVarA);
            if (background instanceof ColorDrawable) {
                bmkVar.m(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            bmkVar.j(context2);
            setBackground(bmkVar);
        }
        if (typedArray.hasValue(8)) {
            setElevation(typedArray.getDimensionPixelSize(8, 0));
        }
        setFitsSystemWindows(typedArray.getBoolean(2, false));
        this.i = typedArray.getDimensionPixelSize(3, 0);
        ColorStateList colorStateListL = typedArray.hasValue(30) ? c9jVarP.l(30) : null;
        int resourceId = typedArray.hasValue(33) ? typedArray.getResourceId(33, 0) : 0;
        if (resourceId == 0 && colorStateListL == null) {
            colorStateListL = a(R.attr.textColorSecondary);
        }
        ColorStateList colorStateListL2 = typedArray.hasValue(14) ? c9jVarP.l(14) : a(R.attr.textColorSecondary);
        int resourceId2 = typedArray.hasValue(24) ? typedArray.getResourceId(24, 0) : 0;
        if (typedArray.hasValue(13)) {
            setItemIconSize(typedArray.getDimensionPixelSize(13, 0));
        }
        ColorStateList colorStateListL3 = typedArray.hasValue(25) ? c9jVarP.l(25) : null;
        if (resourceId2 == 0 && colorStateListL3 == null) {
            colorStateListL3 = a(R.attr.textColorPrimary);
        }
        Drawable drawableM = c9jVarP.m(10);
        if (drawableM == null && (typedArray.hasValue(17) || typedArray.hasValue(18))) {
            drawableM = b(c9jVarP, j740.z(getContext(), c9jVarP, 19));
            ColorStateList colorStateListZ = j740.z(context2, c9jVarP, 16);
            if (colorStateListZ != null) {
                uvlVar.n = new RippleDrawable(colorStateListZ, null, b(c9jVarP, null));
                r2 = 0;
                uvlVar.i(false);
            } else {
                r2 = 0;
            }
        } else {
            r2 = 0;
        }
        if (typedArray.hasValue(11)) {
            setItemHorizontalPadding(typedArray.getDimensionPixelSize(11, r2));
        }
        if (typedArray.hasValue(26)) {
            setItemVerticalPadding(typedArray.getDimensionPixelSize(26, r2));
        }
        setDividerInsetStart(typedArray.getDimensionPixelSize(6, r2));
        setDividerInsetEnd(typedArray.getDimensionPixelSize(5, r2));
        setSubheaderInsetStart(typedArray.getDimensionPixelSize(32, r2));
        setSubheaderInsetEnd(typedArray.getDimensionPixelSize(31, r2));
        setTopInsetScrimEnabled(typedArray.getBoolean(34, this.m));
        setBottomInsetScrimEnabled(typedArray.getBoolean(4, this.n));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(12, r2);
        setItemMaxLines(typedArray.getInt(15, 1));
        kvlVar.e = new sx5();
        uvlVar.e = true;
        uvlVar.l(context2, kvlVar);
        if (resourceId != 0) {
            uvlVar.h = resourceId;
            uvlVar.i(r2);
        }
        uvlVar.i = colorStateListL;
        uvlVar.i(r2);
        uvlVar.l = colorStateListL2;
        uvlVar.i(r2);
        int overScrollMode = getOverScrollMode();
        uvlVar.A = overScrollMode;
        NavigationMenuView navigationMenuView = uvlVar.b;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (resourceId2 != 0) {
            uvlVar.j = resourceId2;
            uvlVar.i(r2);
        }
        uvlVar.k = colorStateListL3;
        uvlVar.i(r2);
        uvlVar.m = drawableM;
        uvlVar.i(r2);
        uvlVar.q = dimensionPixelSize;
        uvlVar.i(r2);
        kvlVar.b(uvlVar, kvlVar.a);
        if (uvlVar.b == null) {
            NavigationMenuView navigationMenuView2 = (NavigationMenuView) uvlVar.g.inflate(com.qazaqtour.qazaqtour.R.layout.design_navigation_menu, this, (boolean) r2);
            uvlVar.b = navigationMenuView2;
            navigationMenuView2.setAccessibilityDelegateCompat(new rvl(uvlVar, uvlVar.b));
            if (uvlVar.f == null) {
                uvlVar.f = new mvl(uvlVar);
            }
            int i = uvlVar.A;
            if (i != -1) {
                uvlVar.b.setOverScrollMode(i);
            }
            uvlVar.c = (LinearLayout) uvlVar.g.inflate(com.qazaqtour.qazaqtour.R.layout.design_navigation_item_header, (ViewGroup) uvlVar.b, false);
            uvlVar.b.setAdapter(uvlVar.f);
        }
        addView(uvlVar.b);
        if (typedArray.hasValue(27)) {
            r3 = 0;
            int resourceId3 = typedArray.getResourceId(27, 0);
            mvl mvlVar = uvlVar.f;
            if (mvlVar != null) {
                mvlVar.d = true;
            }
            getMenuInflater().inflate(resourceId3, kvlVar);
            mvl mvlVar2 = uvlVar.f;
            if (mvlVar2 != null) {
                mvlVar2.d = false;
            }
            uvlVar.i(false);
        } else {
            r3 = 0;
        }
        if (typedArray.hasValue(9)) {
            uvlVar.c.addView(uvlVar.g.inflate(typedArray.getResourceId(9, r3), uvlVar.c, (boolean) r3));
            NavigationMenuView navigationMenuView3 = uvlVar.b;
            navigationMenuView3.setPadding(r3, r3, r3, navigationMenuView3.getPaddingBottom());
        }
        c9jVarP.u();
        this.l = new xl1(this, (byte) 3);
        getViewTreeObserver().addOnGlobalLayoutListener(this.l);
    }

    private MenuInflater getMenuInflater() {
        gsx gsxVar = this.k;
        if (gsxVar != null) {
            return gsxVar;
        }
        gsx gsxVar2 = new gsx(getContext());
        this.k = gsxVar2;
        return gsxVar2;
    }

    public final ColorStateList a(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListV = szr.v(typedValue.resourceId, getContext());
        if (!getContext().getTheme().resolveAttribute(com.qazaqtour.qazaqtour.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateListV.getDefaultColor();
        int[] iArr = s;
        int[] iArr2 = FrameLayout.EMPTY_STATE_SET;
        int[] iArr3 = t;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateListV.getColorForState(iArr3, defaultColor), i2, defaultColor});
    }

    public final InsetDrawable b(c9j c9jVar, ColorStateList colorStateList) {
        TypedArray typedArray = (TypedArray) c9jVar.d;
        bmk bmkVar = new bmk(swv.a(getContext(), typedArray.getResourceId(17, 0), typedArray.getResourceId(18, 0)).a());
        bmkVar.m(colorStateList);
        return new InsetDrawable((Drawable) bmkVar, typedArray.getDimensionPixelSize(22, 0), typedArray.getDimensionPixelSize(23, 0), typedArray.getDimensionPixelSize(21, 0), typedArray.getDimensionPixelSize(20, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.q == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.q);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public MenuItem getCheckedItem() {
        return this.h.f.c;
    }

    public int getDividerInsetEnd() {
        return this.h.t;
    }

    public int getDividerInsetStart() {
        return this.h.s;
    }

    public int getHeaderCount() {
        return this.h.c.getChildCount();
    }

    public Drawable getItemBackground() {
        return this.h.m;
    }

    public int getItemHorizontalPadding() {
        return this.h.o;
    }

    public int getItemIconPadding() {
        return this.h.q;
    }

    public ColorStateList getItemIconTintList() {
        return this.h.l;
    }

    public int getItemMaxLines() {
        return this.h.x;
    }

    public ColorStateList getItemTextColor() {
        return this.h.k;
    }

    public int getItemVerticalPadding() {
        return this.h.p;
    }

    public Menu getMenu() {
        return this.g;
    }

    public int getSubheaderInsetEnd() {
        this.h.getClass();
        return 0;
    }

    public int getSubheaderInsetStart() {
        return this.h.u;
    }

    @Override // defpackage.yxu, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq50.Y(this);
    }

    @Override // defpackage.yxu, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.l);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.i;
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), i3), Pow2.MAX_POW2);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, Pow2.MAX_POW2);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b);
        this.g.f(savedState.d);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.d = bundle;
        this.g.g(bundle);
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        boolean z = getParent() instanceof DrawerLayout;
        RectF rectF = this.r;
        if (!z || (i5 = this.p) <= 0 || !(getBackground() instanceof bmk)) {
            this.q = null;
            rectF.setEmpty();
            return;
        }
        bmk bmkVar = (bmk) getBackground();
        q6s q6sVarG = bmkVar.b.a.g();
        WeakHashMap weakHashMap = tj20.a;
        if (Gravity.getAbsoluteGravity(this.o, getLayoutDirection()) == 3) {
            float f = i5;
            q6sVarG.f = new v0(f);
            q6sVarG.g = new v0(f);
        } else {
            float f2 = i5;
            q6sVarG.e = new v0(f2);
            q6sVarG.h = new v0(f2);
        }
        bmkVar.setShapeAppearanceModel(q6sVarG.a());
        Path path = this.q;
        if (path == null) {
            path = new Path();
            this.q = path;
        }
        path.reset();
        rectF.set(0.0f, 0.0f, i, i2);
        hag hagVar = twv.a;
        amk amkVar = bmkVar.b;
        hagVar.a(amkVar.a, amkVar.i, rectF, null, this.q);
        invalidate();
    }

    public void setBottomInsetScrimEnabled(boolean z) {
        this.n = z;
    }

    public void setCheckedItem(MenuItem menuItem) {
        MenuItem menuItemFindItem = this.g.findItem(menuItem.getItemId());
        if (menuItemFindItem == null) {
            k530.l("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
        } else {
            this.h.f.g((ozk) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(int i) {
        uvl uvlVar = this.h;
        uvlVar.t = i;
        uvlVar.i(false);
    }

    public void setDividerInsetStart(int i) {
        uvl uvlVar = this.h;
        uvlVar.s = i;
        uvlVar.i(false);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        uq50.W(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        uvl uvlVar = this.h;
        uvlVar.m = drawable;
        uvlVar.i(false);
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(getContext().getDrawable(i));
    }

    public void setItemHorizontalPadding(int i) {
        uvl uvlVar = this.h;
        uvlVar.o = i;
        uvlVar.i(false);
    }

    public void setItemHorizontalPaddingResource(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        uvl uvlVar = this.h;
        uvlVar.o = dimensionPixelSize;
        uvlVar.i(false);
    }

    public void setItemIconPadding(int i) {
        uvl uvlVar = this.h;
        uvlVar.q = i;
        uvlVar.i(false);
    }

    public void setItemIconPaddingResource(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        uvl uvlVar = this.h;
        uvlVar.q = dimensionPixelSize;
        uvlVar.i(false);
    }

    public void setItemIconSize(int i) {
        uvl uvlVar = this.h;
        if (uvlVar.r != i) {
            uvlVar.r = i;
            uvlVar.v = true;
            uvlVar.i(false);
        }
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        uvl uvlVar = this.h;
        uvlVar.l = colorStateList;
        uvlVar.i(false);
    }

    public void setItemMaxLines(int i) {
        uvl uvlVar = this.h;
        uvlVar.x = i;
        uvlVar.i(false);
    }

    public void setItemTextAppearance(int i) {
        uvl uvlVar = this.h;
        uvlVar.j = i;
        uvlVar.i(false);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        uvl uvlVar = this.h;
        uvlVar.k = colorStateList;
        uvlVar.i(false);
    }

    public void setItemVerticalPadding(int i) {
        uvl uvlVar = this.h;
        uvlVar.p = i;
        uvlVar.i(false);
    }

    public void setItemVerticalPaddingResource(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        uvl uvlVar = this.h;
        uvlVar.p = dimensionPixelSize;
        uvlVar.i(false);
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        super.setOverScrollMode(i);
        uvl uvlVar = this.h;
        if (uvlVar != null) {
            uvlVar.A = i;
            NavigationMenuView navigationMenuView = uvlVar.b;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i);
            }
        }
    }

    public void setSubheaderInsetEnd(int i) {
        uvl uvlVar = this.h;
        uvlVar.u = i;
        uvlVar.i(false);
    }

    public void setSubheaderInsetStart(int i) {
        uvl uvlVar = this.h;
        uvlVar.u = i;
        uvlVar.i(false);
    }

    public void setTopInsetScrimEnabled(boolean z) {
        this.m = z;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public Bundle d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.d);
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }
    }

    public void setNavigationItemSelectedListener(swl swlVar) {
    }

    public void setCheckedItem(int i) {
        MenuItem menuItemFindItem = this.g.findItem(i);
        if (menuItemFindItem != null) {
            this.h.f.g((ozk) menuItemFindItem);
        }
    }

    public NavigationView(Context context) {
        this(context, null);
    }
}
