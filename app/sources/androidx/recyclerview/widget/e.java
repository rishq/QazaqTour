package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import ch.qos.logback.classic.Level;
import defpackage.a8;
import defpackage.b8;
import defpackage.bvr;
import defpackage.fks;
import defpackage.k530;
import defpackage.k930;
import defpackage.ljs;
import defpackage.obw;
import defpackage.sce;
import defpackage.tj20;
import defpackage.tjs;
import defpackage.tk20;
import defpackage.ujs;
import defpackage.uk4;
import defpackage.vjs;
import defpackage.vk4;
import defpackage.wci;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public vk4 b;
    public RecyclerView c;
    public final k930 d;
    public final k930 e;
    public wci f;
    public boolean g;
    public boolean h;
    public final boolean i;
    public final boolean j;
    public int k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public int p;

    public e() {
        tjs tjsVar = new tjs(this, (byte) 0);
        tjs tjsVar2 = new tjs(this, (byte) 1);
        this.d = new k930(tjsVar);
        this.e = new k930(tjsVar2);
        this.g = false;
        this.h = false;
        this.i = true;
        this.j = true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int H(int i, int i2, int i3, int i4, boolean z) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                i2 = 0;
                i4 = 0;
            } else {
                i4 = iMax;
            }
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 == -1) {
            i4 = iMax;
        } else if (i4 != -2) {
            i2 = 0;
            i4 = 0;
        } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
            i4 = iMax;
            i2 = Integer.MIN_VALUE;
        } else {
            i4 = iMax;
            i2 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static int J(View view) {
        return view.getBottom() + ((vjs) view.getLayoutParams()).c.bottom;
    }

    public static int K(View view) {
        return view.getLeft() - ((vjs) view.getLayoutParams()).c.left;
    }

    public static int L(View view) {
        return view.getRight() + ((vjs) view.getLayoutParams()).c.right;
    }

    public static int M(View view) {
        return view.getTop() - ((vjs) view.getLayoutParams()).c.top;
    }

    public static int O(View view) {
        return ((vjs) view.getLayoutParams()).b.getLayoutPosition();
    }

    public static ujs P(Context context, AttributeSet attributeSet, int i, int i2) {
        ujs ujsVar = new ujs();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bvr.a, i, i2);
        ujsVar.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        ujsVar.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        ujsVar.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        ujsVar.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return ujsVar;
    }

    public static boolean T(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void U(View view, int i, int i2, int i3, int i4) {
        vjs vjsVar = (vjs) view.getLayoutParams();
        Rect rect = vjsVar.c;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) vjsVar).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) vjsVar).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) vjsVar).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) vjsVar).bottomMargin);
    }

    public static int r(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i2, i3) : size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    public final void A(f fVar) {
        for (int iG = G() - 1; iG >= 0; iG--) {
            View viewF = F(iG);
            h hVarN = RecyclerView.N(viewF);
            if (hVarN.shouldIgnore()) {
                if (RecyclerView.Z1) {
                    Log.d("RecyclerView", "ignoring view " + hVarN);
                }
            } else if (!hVarN.isInvalid() || hVarN.isRemoved() || this.c.n.hasStableIds()) {
                F(iG);
                this.b.c(iG);
                fVar.j(viewF);
                this.c.h.v(hVarN);
            } else {
                if (F(iG) != null) {
                    this.b.j(iG);
                }
                fVar.i(hVarN);
            }
        }
    }

    public final void A0(RecyclerView recyclerView) {
        B0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), Pow2.MAX_POW2));
    }

    public View B(int i) {
        int iG = G();
        for (int i2 = 0; i2 < iG; i2++) {
            View viewF = F(i2);
            h hVarN = RecyclerView.N(viewF);
            if (hVarN != null && hVarN.getLayoutPosition() == i && !hVarN.shouldIgnore() && (this.c.F1.g || !hVarN.isRemoved())) {
                return viewF;
            }
        }
        return null;
    }

    public final void B0(int i, int i2) {
        this.o = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.m = mode;
        if (mode == 0 && !RecyclerView.c2) {
            this.o = 0;
        }
        this.p = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.n = mode2;
        if (mode2 != 0 || RecyclerView.c2) {
            return;
        }
        this.p = 0;
    }

    public vjs C() {
        return new vjs(-2, -2);
    }

    public void C0(Rect rect, int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft() + rect.width();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + rect.height();
        RecyclerView recyclerView = this.c;
        WeakHashMap weakHashMap = tj20.a;
        this.c.setMeasuredDimension(r(i, paddingRight, recyclerView.getMinimumWidth()), r(i2, paddingBottom, this.c.getMinimumHeight()));
    }

    public vjs D(Context context, AttributeSet attributeSet) {
        return new vjs(context, attributeSet);
    }

    public final void D0(int i, int i2) {
        int iG = G();
        if (iG == 0) {
            this.c.q(i, i2);
            return;
        }
        int i3 = Level.ALL_INT;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iG; i7++) {
            View viewF = F(i7);
            Rect rect = this.c.k;
            RecyclerView.O(rect, viewF);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.c.k.set(i6, i4, i3, i5);
        C0(this.c.k, i, i2);
    }

    public vjs E(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof vjs) {
            return new vjs((vjs) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new vjs((ViewGroup.MarginLayoutParams) layoutParams) : new vjs(layoutParams);
    }

    public final void E0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.c = null;
            this.b = null;
            this.o = 0;
            this.p = 0;
        } else {
            this.c = recyclerView;
            this.b = recyclerView.g;
            this.o = recyclerView.getWidth();
            this.p = recyclerView.getHeight();
        }
        this.m = Pow2.MAX_POW2;
        this.n = Pow2.MAX_POW2;
    }

    public final View F(int i) {
        vk4 vk4Var = this.b;
        if (vk4Var != null) {
            return vk4Var.d(i);
        }
        return null;
    }

    final boolean F0(View view, int i, int i2, vjs vjsVar) {
        return (!view.isLayoutRequested() && this.i && T(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) vjsVar).width) && T(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) vjsVar).height)) ? false : true;
    }

    public final int G() {
        vk4 vk4Var = this.b;
        if (vk4Var != null) {
            return vk4Var.e();
        }
        return 0;
    }

    public boolean G0() {
        return false;
    }

    public final boolean H0(View view, int i, int i2, vjs vjsVar) {
        return (this.i && T(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) vjsVar).width) && T(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) vjsVar).height)) ? false : true;
    }

    public int I(f fVar, fks fksVar) {
        return -1;
    }

    public void I0(RecyclerView recyclerView, int i) {
        wci wciVar = new wci(recyclerView.getContext());
        wciVar.m(i);
        J0(wciVar);
    }

    public final void J0(wci wciVar) {
        wci wciVar2 = this.f;
        if (wciVar2 != null && wciVar != wciVar2 && wciVar2.i()) {
            this.f.o();
        }
        this.f = wciVar;
        wciVar.n(this.c, this);
    }

    public boolean K0() {
        return false;
    }

    public final int N() {
        RecyclerView recyclerView = this.c;
        WeakHashMap weakHashMap = tj20.a;
        return recyclerView.getLayoutDirection();
    }

    public int Q(f fVar, fks fksVar) {
        return -1;
    }

    public final void R(Rect rect, View view) {
        Matrix matrix;
        Rect rect2 = ((vjs) view.getLayoutParams()).c;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.c != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.c.m;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public boolean S() {
        return true;
    }

    public void V(int i) {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            int iE = recyclerView.g.e();
            for (int i2 = 0; i2 < iE; i2++) {
                recyclerView.g.d(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void W(int i) {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            int iE = recyclerView.g.e();
            for (int i2 = 0; i2 < iE; i2++) {
                recyclerView.g.d(i2).offsetTopAndBottom(i);
            }
        }
    }

    public View a0(View view, int i, f fVar, fks fksVar) {
        return null;
    }

    public void b0(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.c;
        f fVar = recyclerView.d;
        if (accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.c.canScrollVertically(-1) && !this.c.canScrollHorizontally(-1) && !this.c.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        c cVar = this.c.n;
        if (cVar != null) {
            accessibilityEvent.setItemCount(cVar.getItemCount());
        }
    }

    public void c0(f fVar, fks fksVar, b8 b8Var) {
        if (this.c.canScrollVertically(-1) || this.c.canScrollHorizontally(-1)) {
            b8Var.a(8192);
            b8Var.l(true);
        }
        if (this.c.canScrollVertically(1) || this.c.canScrollHorizontally(1)) {
            b8Var.a(4096);
            b8Var.l(true);
        }
        b8Var.i(a8.a(Q(fVar, fksVar), I(fVar, fksVar), 0));
    }

    public final void d0(View view, b8 b8Var) {
        h hVarN = RecyclerView.N(view);
        if (hVarN == null || hVarN.isRemoved()) {
            return;
        }
        vk4 vk4Var = this.b;
        if (vk4Var.c.contains(hVarN.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.c;
        e0(recyclerView.d, recyclerView.F1, view, b8Var);
    }

    public final int getPaddingBottom() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int getPaddingEnd() {
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = tj20.a;
        return recyclerView.getPaddingEnd();
    }

    public final int getPaddingLeft() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int getPaddingRight() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int getPaddingStart() {
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = tj20.a;
        return recyclerView.getPaddingStart();
    }

    public final int getPaddingTop() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public void k0(RecyclerView recyclerView, int i, int i2) {
        j0(i);
    }

    public final void l(View view, int i, boolean z) {
        h hVarN = RecyclerView.N(view);
        if (z || hVarN.isRemoved()) {
            obw obwVar = (obw) this.c.h.c;
            tk20 tk20VarA = (tk20) obwVar.get(hVarN);
            if (tk20VarA == null) {
                tk20VarA = tk20.a();
                obwVar.put(hVarN, tk20VarA);
            }
            tk20VarA.a |= 1;
        } else {
            this.c.h.v(hVarN);
        }
        vjs vjsVar = (vjs) view.getLayoutParams();
        if (hVarN.wasReturnedFromScrap() || hVarN.isScrap()) {
            if (hVarN.isScrap()) {
                hVarN.unScrap();
            } else {
                hVarN.clearReturnedFromScrapFlag();
            }
            this.b.b(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.c;
            vk4 vk4Var = this.b;
            if (parent == recyclerView) {
                uk4 uk4Var = vk4Var.b;
                int iIndexOfChild = vk4Var.a.a.indexOfChild(view);
                int iB = (iIndexOfChild == -1 || uk4Var.d(iIndexOfChild)) ? -1 : iIndexOfChild - uk4Var.b(iIndexOfChild);
                if (i == -1) {
                    i = this.b.e();
                }
                if (iB == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.c.indexOfChild(view) + this.c.C());
                }
                if (iB != i) {
                    e eVar = this.c.o;
                    View viewF = eVar.F(iB);
                    if (viewF == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + eVar.c.toString());
                    }
                    eVar.F(iB);
                    eVar.b.c(iB);
                    vjs vjsVar2 = (vjs) viewF.getLayoutParams();
                    h hVarN2 = RecyclerView.N(viewF);
                    boolean zIsRemoved = hVarN2.isRemoved();
                    RecyclerView recyclerView2 = eVar.c;
                    if (zIsRemoved) {
                        obw obwVar2 = (obw) recyclerView2.h.c;
                        tk20 tk20VarA2 = (tk20) obwVar2.get(hVarN2);
                        if (tk20VarA2 == null) {
                            tk20VarA2 = tk20.a();
                            obwVar2.put(hVarN2, tk20VarA2);
                        }
                        tk20VarA2.a = 1 | tk20VarA2.a;
                    } else {
                        recyclerView2.h.v(hVarN2);
                    }
                    eVar.b.b(viewF, i, vjsVar2, hVarN2.isRemoved());
                }
            } else {
                vk4Var.a(view, i, false);
                vjsVar.d = true;
                wci wciVar = this.f;
                if (wciVar != null && wciVar.i()) {
                    this.f.k(view);
                }
            }
        }
        if (vjsVar.e) {
            if (RecyclerView.Z1) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + vjsVar.b);
            }
            hVarN.itemView.invalidate();
            vjsVar.e = false;
        }
    }

    public abstract void l0(f fVar, fks fksVar);

    public void m(String str) {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.k(str);
        }
    }

    public abstract void m0(fks fksVar);

    public final void n(Rect rect, View view) {
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.P(view));
        }
    }

    public abstract void n0(Parcelable parcelable);

    public abstract boolean o();

    public abstract Parcelable o0();

    public abstract boolean p();

    public boolean q(vjs vjsVar) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062 A[PHI: r3
  0x0062: PHI (r3v8 int) = (r3v5 int), (r3v11 int) binds: [B:28:0x007e, B:20:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean q0(f fVar, fks fksVar, int i, Bundle bundle) {
        int paddingTop;
        int paddingLeft;
        if (this.c != null) {
            int iHeight = this.p;
            int iWidth = this.o;
            Rect rect = new Rect();
            if (this.c.getMatrix().isIdentity() && this.c.getGlobalVisibleRect(rect)) {
                iHeight = rect.height();
                iWidth = rect.width();
            }
            if (i == 4096) {
                paddingTop = this.c.canScrollVertically(1) ? (iHeight - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.c.canScrollHorizontally(1)) {
                    paddingLeft = (iWidth - getPaddingLeft()) - getPaddingRight();
                } else {
                    paddingLeft = 0;
                }
            } else if (i != 8192) {
                paddingTop = 0;
                paddingLeft = 0;
            } else {
                paddingTop = this.c.canScrollVertically(-1) ? -((iHeight - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.c.canScrollHorizontally(-1)) {
                    paddingLeft = -((iWidth - getPaddingLeft()) - getPaddingRight());
                } else {
                    paddingLeft = 0;
                }
            }
            if (paddingTop != 0 || paddingLeft != 0) {
                this.c.o0(paddingLeft, paddingTop, true);
                return true;
            }
        }
        return false;
    }

    public final void r0() {
        for (int iG = G() - 1; iG >= 0; iG--) {
            this.b.j(iG);
        }
    }

    public final void s0(f fVar) {
        for (int iG = G() - 1; iG >= 0; iG--) {
            if (!RecyclerView.N(F(iG)).shouldIgnore()) {
                View viewF = F(iG);
                if (F(iG) != null) {
                    this.b.j(iG);
                }
                fVar.h(viewF);
            }
        }
    }

    public final void t0(f fVar) {
        ArrayList arrayList;
        int size = fVar.a.size();
        int i = size - 1;
        while (true) {
            arrayList = fVar.a;
            if (i < 0) {
                break;
            }
            View view = ((h) arrayList.get(i)).itemView;
            h hVarN = RecyclerView.N(view);
            if (!hVarN.shouldIgnore()) {
                hVarN.setIsRecyclable(false);
                if (hVarN.isTmpDetached()) {
                    this.c.removeDetachedView(view, false);
                }
                d dVar = this.c.N;
                if (dVar != null) {
                    dVar.d(hVarN);
                }
                hVarN.setIsRecyclable(true);
                h hVarN2 = RecyclerView.N(view);
                hVarN2.mScrapContainer = null;
                hVarN2.mInChangeScrap = false;
                hVarN2.clearReturnedFromScrapFlag();
                fVar.i(hVarN2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = fVar.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.c.invalidate();
        }
    }

    public abstract int u(fks fksVar);

    public final void u0(View view, f fVar) {
        vk4 vk4Var = this.b;
        ljs ljsVar = vk4Var.a;
        byte b = vk4Var.d;
        if (b == 1) {
            k530.f("Cannot call removeView(At) within removeView(At)");
            return;
        }
        if (b == 2) {
            k530.f("Cannot call removeView(At) within removeViewIfHidden");
            return;
        }
        try {
            vk4Var.d = (byte) 1;
            vk4Var.e = view;
            int iIndexOfChild = ljsVar.a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (vk4Var.b.f(iIndexOfChild)) {
                    vk4Var.k(view);
                }
                ljsVar.c(iIndexOfChild);
            }
            vk4Var.d = (byte) 0;
            vk4Var.e = null;
            fVar.h(view);
        } catch (Throwable th) {
            vk4Var.d = (byte) 0;
            vk4Var.e = null;
            throw th;
        }
    }

    public abstract int v(fks fksVar);

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    public boolean v0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = this.o - getPaddingRight();
        int paddingBottom = this.p - getPaddingBottom();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - paddingLeft;
        int iMin = Math.min(0, i);
        int i2 = top - paddingTop;
        int iMin2 = Math.min(0, i2);
        int i3 = iWidth - paddingRight;
        int iMax = Math.max(0, i3);
        int iMax2 = Math.max(0, iHeight - paddingBottom);
        if (N() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i3);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int paddingLeft2 = getPaddingLeft();
                int paddingTop2 = getPaddingTop();
                int paddingRight2 = this.o - getPaddingRight();
                int paddingBottom2 = this.p - getPaddingBottom();
                Rect rect2 = this.c.k;
                RecyclerView.O(rect2, focusedChild);
                if (rect2.left - i4 < paddingRight2 && rect2.right - i4 > paddingLeft2 && rect2.top - i5 < paddingBottom2 && rect2.bottom - i5 > paddingTop2) {
                    if (i4 == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(i4, i5);
                        return true;
                    }
                    recyclerView.o0(i4, i5, false);
                    return true;
                }
            }
        } else if (i4 == 0 || i5 != 0) {
            if (z) {
                recyclerView.scrollBy(i4, i5);
                return true;
            }
            recyclerView.o0(i4, i5, false);
            return true;
        }
        return false;
    }

    public abstract int w(fks fksVar);

    public final void w0() {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int x(fks fksVar);

    public abstract int x0(int i, fks fksVar, f fVar);

    public abstract int y(fks fksVar);

    public abstract void y0(int i);

    public abstract int z(fks fksVar);

    public abstract int z0(int i, fks fksVar, f fVar);

    public void X() {
    }

    public void g0() {
    }

    public void Y(RecyclerView recyclerView) {
    }

    public void Z(RecyclerView recyclerView) {
    }

    public void j0(int i) {
    }

    public void p0(int i) {
    }

    public void f0(int i, int i2) {
    }

    public void h0(int i, int i2) {
    }

    public void i0(int i, int i2) {
    }

    public void t(int i, sce sceVar) {
    }

    public void e0(f fVar, fks fksVar, View view, b8 b8Var) {
    }

    public void s(int i, int i2, fks fksVar, sce sceVar) {
    }
}
