package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.e;
import defpackage.a8;
import defpackage.d6e;
import defpackage.dm20;
import defpackage.dvr;
import defpackage.dyu;
import defpackage.ea20;
import defpackage.em20;
import defpackage.euw;
import defpackage.eyu;
import defpackage.fm20;
import defpackage.gm20;
import defpackage.hm20;
import defpackage.im20;
import defpackage.jm20;
import defpackage.k530;
import defpackage.kl5;
import defpackage.km20;
import defpackage.mpd;
import defpackage.mwo;
import defpackage.pp;
import defpackage.qjj;
import defpackage.tj20;
import defpackage.u;
import defpackage.u6x;
import defpackage.vd;
import defpackage.xw3;
import defpackage.zyd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewPager2 extends ViewGroup {
    public final Rect b;
    public final Rect c;
    public final kl5 d;
    public int e;
    public boolean f;
    public final dm20 g;
    public gm20 h;
    public int i;
    public Parcelable j;
    public km20 k;
    public jm20 l;
    public eyu m;
    public kl5 n;
    public mpd o;
    public mwo p;
    public d q;
    public boolean r;
    public boolean s;
    public int t;
    public euw u;

    public ViewPager2(Context context) {
        super(context);
        this.b = new Rect();
        this.c = new Rect();
        this.d = new kl5();
        this.f = false;
        this.g = new dm20(this, (byte) 0);
        this.i = -1;
        this.q = null;
        this.r = false;
        this.s = true;
        this.t = -1;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.u = new euw(this);
        km20 km20Var = new km20(this, context);
        this.k = km20Var;
        WeakHashMap weakHashMap = tj20.a;
        km20Var.setId(View.generateViewId());
        this.k.setDescendantFocusability(131072);
        gm20 gm20Var = new gm20(this, context);
        this.h = gm20Var;
        this.k.setLayoutManager(gm20Var);
        byte b = 1;
        this.k.setScrollingTouchSlop(1);
        int[] iArr = dvr.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        tj20.n(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        byte b2 = 0;
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            km20 km20Var2 = this.k;
            fm20 fm20Var = new fm20();
            ArrayList arrayList = km20Var2.D;
            if (arrayList == null) {
                arrayList = new ArrayList();
                km20Var2.D = arrayList;
            }
            arrayList.add(fm20Var);
            eyu eyuVar = new eyu(this);
            this.m = eyuVar;
            this.o = new mpd((Object) eyuVar, (byte) 20);
            jm20 jm20Var = new jm20(this);
            this.l = jm20Var;
            jm20Var.a(this.k);
            this.k.j(this.m);
            kl5 kl5Var = new kl5();
            this.n = kl5Var;
            this.m.a = kl5Var;
            em20 em20Var = new em20(this, b2);
            em20 em20Var2 = new em20(this, b);
            ((ArrayList) kl5Var.b).add(em20Var);
            ((ArrayList) this.n.b).add(em20Var2);
            euw euwVar = this.u;
            km20 km20Var3 = this.k;
            euwVar.getClass();
            km20Var3.setImportantForAccessibility(2);
            euwVar.e = new dm20(euwVar, b);
            ViewPager2 viewPager2 = (ViewPager2) euwVar.f;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.n.b).add(this.d);
            mwo mwoVar = new mwo();
            this.p = mwoVar;
            ((ArrayList) this.n.b).add(mwoVar);
            km20 km20Var4 = this.k;
            attachViewToParent(km20Var4, 0, km20Var4.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(hm20 hm20Var) {
        ((ArrayList) this.d.b).add(hm20Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        c adapter;
        Fragment fragmentB;
        if (this.i == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.j;
        if (parcelable != null) {
            if (adapter instanceof u6x) {
                zyd zydVar = (zyd) ((u6x) adapter);
                qjj qjjVar = zydVar.d;
                qjj qjjVar2 = zydVar.e;
                if (!qjjVar2.e() || !qjjVar.e()) {
                    k530.f("Expected the adapter to be 'fresh' while restoring state.");
                    return;
                }
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(zydVar.getClass().getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    byte b = 2;
                    if (!it.hasNext()) {
                        if (!qjjVar.e()) {
                            zydVar.j = true;
                            zydVar.i = true;
                            zydVar.k();
                            Handler handler = new Handler(Looper.getMainLooper());
                            vd vdVar = new vd(zydVar, (byte) 10);
                            zydVar.b.a(new pp(handler, vdVar, b));
                            handler.postDelayed(vdVar, 10000L);
                            break;
                        }
                        break;
                    }
                    String next = it.next();
                    if (next.startsWith("f#") && next.length() > 2) {
                        long j = Long.parseLong(next.substring(2));
                        y yVar = zydVar.c;
                        yVar.getClass();
                        String string = bundle.getString(next);
                        if (string == null) {
                            fragmentB = null;
                        } else {
                            fragmentB = yVar.c.b(string);
                            if (fragmentB == null) {
                                yVar.p0(new IllegalStateException(u.j("Fragment no longer exists for key ", next, ": unique id ", string)));
                                throw null;
                            }
                        }
                        qjjVar.g(j, fragmentB);
                    } else {
                        if (!next.startsWith("s#") || next.length() <= 2) {
                            k530.l("Unexpected key in savedState: ".concat(next));
                            return;
                        }
                        long j2 = Long.parseLong(next.substring(2));
                        Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(next);
                        if (zydVar.g(j2)) {
                            qjjVar2.g(j2, savedState);
                        }
                    }
                }
            }
            this.j = null;
        }
        int iMax = Math.max(0, Math.min(this.i, adapter.getItemCount() - 1));
        this.e = iMax;
        this.i = -1;
        this.k.m0(iMax);
        this.u.A();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.k.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.k.canScrollVertically(i);
    }

    public final void d(int i, boolean z) {
        Object obj = this.o.c;
        e(i, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).b;
            sparseArray.put(this.k.getId(), (Parcelable) sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        c();
    }

    public final void e(int i, boolean z) {
        c adapter = getAdapter();
        if (adapter == null) {
            if (this.i != -1) {
                this.i = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        int i2 = this.e;
        if (iMin == i2 && this.m.f == 0) {
            return;
        }
        if (iMin == i2 && z) {
            return;
        }
        double d = i2;
        this.e = iMin;
        this.u.A();
        eyu eyuVar = this.m;
        if (eyuVar.f != 0) {
            eyuVar.f();
            dyu dyuVar = eyuVar.g;
            d = ((double) dyuVar.b) + ((double) dyuVar.a);
        }
        eyu eyuVar2 = this.m;
        eyuVar2.getClass();
        eyuVar2.e = z ? 2 : 3;
        boolean z2 = eyuVar2.i != iMin;
        eyuVar2.i = iMin;
        eyuVar2.d(2);
        if (z2) {
            eyuVar2.c(iMin);
        }
        if (!z) {
            this.k.m0(iMin);
            return;
        }
        double d2 = iMin;
        double dAbs = Math.abs(d2 - d);
        km20 km20Var = this.k;
        if (dAbs <= 3.0d) {
            km20Var.p0(iMin);
            return;
        }
        km20Var.m0(d2 > d ? iMin - 3 : iMin + 3);
        km20 km20Var2 = this.k;
        km20Var2.post(new xw3(iMin, km20Var2));
    }

    public final void f() {
        jm20 jm20Var = this.l;
        if (jm20Var == null) {
            k530.f("Design assumption violated.");
            return;
        }
        View viewD = jm20Var.d(this.h);
        if (viewD == null) {
            return;
        }
        this.h.getClass();
        int iO = e.O(viewD);
        if (iO != this.e && getScrollState() == 0) {
            this.n.c(iO);
        }
        this.f = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.u.getClass();
        this.u.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public c getAdapter() {
        return this.k.getAdapter();
    }

    public int getCurrentItem() {
        return this.e;
    }

    public int getItemDecorationCount() {
        return this.k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.t;
    }

    public int getOrientation() {
        return this.h.q == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        km20 km20Var = this.k;
        if (getOrientation() == 0) {
            height = km20Var.getWidth() - km20Var.getPaddingLeft();
            paddingBottom = km20Var.getPaddingRight();
        } else {
            height = km20Var.getHeight() - km20Var.getPaddingTop();
            paddingBottom = km20Var.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.m.f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.u.f;
        if (viewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            itemCount = viewPager2.getAdapter().getItemCount();
            itemCount2 = 1;
        } else {
            itemCount2 = viewPager2.getAdapter().getItemCount();
            itemCount = 1;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a8.a(itemCount, itemCount2, 0).a);
        c adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.s) {
            return;
        }
        if (viewPager2.e > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.e < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.k.getMeasuredWidth();
        int measuredHeight = this.k.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.b;
        rect.left = paddingLeft;
        rect.right = (i3 - i) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i4 - i2) - getPaddingBottom();
        Rect rect2 = this.c;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.k.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f) {
            f();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChild(this.k, i, i2);
        int measuredWidth = this.k.getMeasuredWidth();
        int measuredHeight = this.k.getMeasuredHeight();
        int measuredState = this.k.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.i = savedState.c;
        this.j = savedState.d;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.b = this.k.getId();
        int i = this.i;
        if (i == -1) {
            i = this.e;
        }
        savedState.c = i;
        Parcelable parcelable = this.j;
        if (parcelable != null) {
            savedState.d = parcelable;
            return savedState;
        }
        Object adapter = this.k.getAdapter();
        if (adapter instanceof u6x) {
            zyd zydVar = (zyd) ((u6x) adapter);
            zydVar.getClass();
            qjj qjjVar = zydVar.d;
            int i2 = qjjVar.i();
            qjj qjjVar2 = zydVar.e;
            Bundle bundle = new Bundle(qjjVar2.i() + i2);
            for (int i3 = 0; i3 < qjjVar.i(); i3++) {
                long jF = qjjVar.f(i3);
                Fragment fragment = (Fragment) qjjVar.c(jF);
                if (fragment != null && fragment.isAdded()) {
                    zydVar.c.b0(bundle, fragment, d6e.i(jF, "f#"));
                }
            }
            for (int i4 = 0; i4 < qjjVar2.i(); i4++) {
                long jF2 = qjjVar2.f(i4);
                if (zydVar.g(jF2)) {
                    bundle.putParcelable(d6e.i(jF2, "s#"), (Parcelable) qjjVar2.c(jF2));
                }
            }
            savedState.d = bundle;
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        this.u.getClass();
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        euw euwVar = this.u;
        euwVar.getClass();
        ViewPager2 viewPager2 = (ViewPager2) euwVar.f;
        if (i != 8192 && i != 4096) {
            ea20.q();
            return false;
        }
        int currentItem = i == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.s) {
            viewPager2.e(currentItem, true);
        }
        return true;
    }

    public void setAdapter(c cVar) {
        c adapter = this.k.getAdapter();
        euw euwVar = this.u;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((dm20) euwVar.e);
        } else {
            euwVar.getClass();
        }
        dm20 dm20Var = this.g;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(dm20Var);
        }
        this.k.setAdapter(cVar);
        this.e = 0;
        c();
        euw euwVar2 = this.u;
        euwVar2.A();
        if (cVar != null) {
            cVar.registerAdapterDataObserver((dm20) euwVar2.e);
        }
        if (cVar != null) {
            cVar.registerAdapterDataObserver(dm20Var);
        }
    }

    public void setCurrentItem(int i) {
        d(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.u.A();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            k530.l("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        } else {
            this.t = i;
            this.k.requestLayout();
        }
    }

    public void setOrientation(int i) {
        this.h.m1(i);
        this.u.A();
    }

    public void setPageTransformer(im20 im20Var) {
        boolean z = this.r;
        if (im20Var != null) {
            if (!z) {
                this.q = this.k.getItemAnimator();
                this.r = true;
            }
            this.k.setItemAnimator(null);
        } else if (z) {
            this.k.setItemAnimator(this.q);
            this.q = null;
            this.r = false;
        }
        this.p.getClass();
        if (im20Var == null) {
            return;
        }
        this.p.getClass();
        this.p.getClass();
    }

    public void setUserInputEnabled(boolean z) {
        this.s = z;
        this.u.A();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int b;
        public int c;
        public Parcelable d;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeParcelable(this.d, i);
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel, null);
                savedState.b = parcel.readInt();
                savedState.c = parcel.readInt();
                savedState.d = parcel.readParcelable(null);
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState(parcel, classLoader);
                savedState.b = parcel.readInt();
                savedState.c = parcel.readInt();
                savedState.d = parcel.readParcelable(classLoader);
                return savedState;
            }
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = new Rect();
        this.d = new kl5();
        this.f = false;
        this.g = new dm20(this, (byte) 0);
        this.i = -1;
        this.q = null;
        this.r = false;
        this.s = true;
        this.t = -1;
        a(context, attributeSet);
    }
}
