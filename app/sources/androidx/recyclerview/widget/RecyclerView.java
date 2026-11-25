package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.aks;
import defpackage.bks;
import defpackage.bvr;
import defpackage.bwm;
import defpackage.cks;
import defpackage.cq;
import defpackage.d8j;
import defpackage.dq;
import defpackage.ea20;
import defpackage.eks;
import defpackage.eo8;
import defpackage.f6j;
import defpackage.fbu;
import defpackage.fks;
import defpackage.fos;
import defpackage.gks;
import defpackage.hks;
import defpackage.i1f;
import defpackage.iks;
import defpackage.jjs;
import defpackage.k530;
import defpackage.kjs;
import defpackage.kks;
import defpackage.ljs;
import defpackage.lk20;
import defpackage.mpw;
import defpackage.nbc;
import defpackage.o41;
import defpackage.obw;
import defpackage.oj20;
import defpackage.qjj;
import defpackage.qjs;
import defpackage.rjs;
import defpackage.sce;
import defpackage.sjs;
import defpackage.tj20;
import defpackage.tk20;
import defpackage.vj20;
import defpackage.vjs;
import defpackage.vk4;
import defpackage.w9z;
import defpackage.wci;
import defpackage.wg3;
import defpackage.wjs;
import defpackage.xjs;
import defpackage.xm;
import defpackage.xvm;
import defpackage.yjs;
import defpackage.yvm;
import defpackage.z930;
import defpackage.zjs;
import io.ktor.sse.ServerSentEventKt;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements xvm {
    public static boolean Y1 = false;
    public static boolean Z1 = false;
    public static final int[] a2 = {R.attr.nestedScrollingEnabled};
    public static final float b2 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean c2 = true;
    public static final boolean d2 = true;
    public static final boolean e2 = true;
    public static final Class[] f2;
    public static final kjs g2;
    public static final gks h2;
    public int A;
    public final float A1;
    public boolean B;
    public boolean B1;
    public final AccessibilityManager C;
    public final iks C1;
    public ArrayList D;
    public a D1;
    public boolean E;
    public final sce E1;
    public boolean F;
    public final fks F1;
    public int G;
    public zjs G1;
    public int H;
    public ArrayList H1;
    public rjs I;
    public boolean I1;
    public EdgeEffect J;
    public boolean J1;
    public EdgeEffect K;
    public final ljs K1;
    public EdgeEffect L;
    public boolean L1;
    public EdgeEffect M;
    public kks M1;
    public d N;
    public final int[] N1;
    public int O;
    public yvm O1;
    public int P;
    public final int[] P1;
    public VelocityTracker Q;
    public final int[] Q1;
    public int R;
    public final int[] R1;
    public int S;
    public final ArrayList S1;
    public int T;
    public final jjs T1;
    public int U;
    public boolean U1;
    public int V;
    public int V1;
    public xjs W;
    public int W1;
    public final ljs X1;
    public final float b;
    public final g c;
    public final f d;
    public SavedState e;
    public final dq f;
    public final vk4 g;
    public final z930 h;
    public boolean i;
    public final int i1;
    public final jjs j;
    public final Rect k;
    public final Rect l;
    public final RectF m;
    public c n;
    public e o;
    public final ArrayList p;
    public final ArrayList q;
    public final ArrayList r;
    public yjs s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public final int y1;
    public boolean z;
    public final float z1;

    static {
        Class cls = Integer.TYPE;
        f2 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        g2 = new kjs((byte) 0);
        h2 = new gks();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        int i2;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i);
        this.c = new g(this);
        this.d = new f(this);
        this.h = new z930((byte) 24);
        this.j = new jjs(this, (byte) 0);
        this.k = new Rect();
        this.l = new Rect();
        this.m = new RectF();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.w = 0;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        this.I = h2;
        eo8 eo8Var = new eo8();
        eo8Var.a = null;
        eo8Var.b = new ArrayList();
        eo8Var.c = (byte) 120;
        eo8Var.d = (byte) 120;
        eo8Var.e = (short) 250;
        eo8Var.f = (short) 250;
        byte b = 1;
        eo8Var.g = true;
        eo8Var.h = new ArrayList();
        eo8Var.i = new ArrayList();
        eo8Var.j = new ArrayList();
        eo8Var.k = new ArrayList();
        eo8Var.l = new ArrayList();
        eo8Var.m = new ArrayList();
        eo8Var.n = new ArrayList();
        eo8Var.o = new ArrayList();
        eo8Var.p = new ArrayList();
        eo8Var.q = new ArrayList();
        eo8Var.r = new ArrayList();
        this.N = eo8Var;
        this.O = 0;
        this.P = -1;
        this.z1 = Float.MIN_VALUE;
        this.A1 = Float.MIN_VALUE;
        this.B1 = true;
        this.C1 = new iks(this);
        this.E1 = e2 ? new sce(b) : null;
        fks fksVar = new fks();
        fksVar.a = -1;
        fksVar.b = 0;
        fksVar.c = 0;
        fksVar.d = (byte) 1;
        fksVar.e = 0;
        fksVar.f = false;
        fksVar.g = false;
        fksVar.h = false;
        fksVar.i = false;
        fksVar.j = false;
        fksVar.k = false;
        this.F1 = fksVar;
        this.I1 = false;
        this.J1 = false;
        ljs ljsVar = new ljs(this);
        this.K1 = ljsVar;
        this.L1 = false;
        this.N1 = new int[2];
        this.P1 = new int[2];
        this.Q1 = new int[2];
        this.R1 = new int[2];
        this.S1 = new ArrayList();
        this.T1 = new jjs(this, b);
        this.V1 = 0;
        this.W1 = 0;
        this.X1 = new ljs(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.V = viewConfiguration.getScaledTouchSlop();
        this.z1 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.A1 = viewConfiguration.getScaledVerticalScrollFactor();
        this.i1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.y1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.b = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.N.a = ljsVar;
        this.f = new dq(new b(this));
        this.g = new vk4(new ljs(this));
        WeakHashMap weakHashMap = tj20.a;
        if (oj20.a(this) == 0) {
            oj20.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.C = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new kks(this));
        int[] iArr = bvr.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        tj20.n(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.i = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                k530.l("Trying to set fast scroller without both required drawables.".concat(C()));
                throw null;
            }
            Resources resources = getContext().getResources();
            i2 = 4;
            new nbc(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.qazaqtour.qazaqtour.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.qazaqtour.qazaqtour.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.qazaqtour.qazaqtour.R.dimen.fastscroll_margin));
        } else {
            i2 = 4;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + CoreConstants.DOT + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(e.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(f2);
                        objArr = new Object[i2];
                        objArr[0] = context;
                        objArr[b] = attributeSet;
                        objArr[2] = Integer.valueOf(i);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e3) {
                            e3.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e3);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((e) constructor.newInstance(objArr));
                } catch (ClassCastException e4) {
                    bwm.l(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", str, e4);
                    throw null;
                } catch (ClassNotFoundException e5) {
                    bwm.l(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", str, e5);
                    throw null;
                } catch (IllegalAccessException e6) {
                    bwm.l(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", str, e6);
                    throw null;
                } catch (InstantiationException e7) {
                    bwm.l(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                } catch (InvocationTargetException e8) {
                    bwm.l(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e8);
                    throw null;
                }
            }
        }
        int[] iArr2 = a2;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        tj20.n(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(com.qazaqtour.qazaqtour.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    public static RecyclerView H(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewH = H(viewGroup.getChildAt(i));
            if (recyclerViewH != null) {
                return recyclerViewH;
            }
        }
        return null;
    }

    public static int L(View view) {
        h hVarN = N(view);
        if (hVarN != null) {
            return hVarN.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    public static h N(View view) {
        if (view == null) {
            return null;
        }
        return ((vjs) view.getLayoutParams()).b;
    }

    public static void O(Rect rect, View view) {
        vjs vjsVar = (vjs) view.getLayoutParams();
        Rect rect2 = vjsVar.c;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) vjsVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) vjsVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) vjsVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) vjsVar).bottomMargin);
    }

    private yvm getScrollingChildHelper() {
        yvm yvmVar = this.O1;
        if (yvmVar != null) {
            return yvmVar;
        }
        yvm yvmVar2 = new yvm(this);
        this.O1 = yvmVar2;
        return yvmVar2;
    }

    public static void l(h hVar) {
        WeakReference<RecyclerView> weakReference = hVar.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == hVar.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            hVar.mNestedRecyclerView = null;
        }
    }

    public static int o(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && fos.z(edgeEffect) != 0.0f) {
            int iRound = Math.round(fos.K(edgeEffect, ((-i) * 4.0f) / i2, 0.5f) * ((-i2) / 4.0f));
            if (iRound != i) {
                edgeEffect.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || edgeEffect2 == null || fos.z(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int iRound2 = Math.round(fos.K(edgeEffect2, (i * 4.0f) / f, 0.5f) * (f / 4.0f));
        if (iRound2 != i) {
            edgeEffect2.finish();
        }
        return i - iRound2;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        Y1 = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        Z1 = z;
    }

    public final void A() {
        if (this.L != null) {
            return;
        }
        ((gks) this.I).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.L = edgeEffect;
        if (this.i) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void B() {
        if (this.K != null) {
            return;
        }
        ((gks) this.I).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.K = edgeEffect;
        if (this.i) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String C() {
        return ServerSentEventKt.SPACE + super.toString() + ", adapter:" + this.n + ", layout:" + this.o + ", context:" + getContext();
    }

    public final void D(fks fksVar) {
        if (getScrollState() != 2) {
            fksVar.getClass();
            return;
        }
        OverScroller overScroller = this.C1.d;
        overScroller.getFinalX();
        overScroller.getCurrX();
        fksVar.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View E(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean F(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            yjs yjsVar = (yjs) arrayList.get(i);
            if (yjsVar.d(motionEvent) && action != 3) {
                this.s = yjsVar;
                return true;
            }
        }
        return false;
    }

    public final void G(int[] iArr) {
        vk4 vk4Var = this.g;
        int iE = vk4Var.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Level.ALL_INT;
        for (int i3 = 0; i3 < iE; i3++) {
            h hVarN = N(vk4Var.d(i3));
            if (!hVarN.shouldIgnore()) {
                int layoutPosition = hVarN.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final h I(int i) {
        h hVar = null;
        if (this.E) {
            return null;
        }
        vk4 vk4Var = this.g;
        int iH = vk4Var.h();
        for (int i2 = 0; i2 < iH; i2++) {
            h hVarN = N(vk4Var.g(i2));
            if (hVarN != null && !hVarN.isRemoved() && J(hVarN) == i) {
                if (!vk4Var.c.contains(hVarN.itemView)) {
                    return hVarN;
                }
                hVar = hVarN;
            }
        }
        return hVar;
    }

    public final int J(h hVar) {
        if (hVar.hasAnyOfTheFlags(524) || !hVar.isBound()) {
            return -1;
        }
        int i = hVar.mPosition;
        ArrayList arrayList = this.f.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            cq cqVar = (cq) arrayList.get(i2);
            byte b = cqVar.a;
            if (b != 1) {
                if (b == 2) {
                    int i3 = cqVar.b;
                    if (i3 <= i) {
                        int i4 = cqVar.d;
                        if (i3 + i4 > i) {
                            return -1;
                        }
                        i -= i4;
                    } else {
                        continue;
                    }
                } else if (b == 8) {
                    int i5 = cqVar.b;
                    if (i5 == i) {
                        i = cqVar.d;
                    } else {
                        if (i5 < i) {
                            i--;
                        }
                        if (cqVar.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (cqVar.b <= i) {
                i += cqVar.d;
            }
        }
        return i;
    }

    public final long K(h hVar) {
        return this.n.hasStableIds() ? hVar.getItemId() : hVar.mPosition;
    }

    public final h M(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return N(view);
        }
        ea20.i("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final Rect P(View view) {
        vjs vjsVar = (vjs) view.getLayoutParams();
        boolean z = vjsVar.d;
        Rect rect = vjsVar.c;
        if (z) {
            fks fksVar = this.F1;
            if (!fksVar.g || (!vjsVar.b.isUpdated() && !vjsVar.b.isInvalid())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.q;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Rect rect2 = this.k;
                    rect2.set(0, 0, 0, 0);
                    ((sjs) arrayList.get(i)).getItemOffsets(rect2, view, this, fksVar);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                vjsVar.d = false;
                return rect;
            }
        }
        return rect;
    }

    public final sjs Q(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return (sjs) this.q.get(i);
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public final boolean R() {
        return !this.v || this.E || this.f.g();
    }

    public final void S() {
        if (this.q.size() == 0) {
            return;
        }
        e eVar = this.o;
        if (eVar != null) {
            eVar.m("Cannot invalidate item decorations during a scroll or layout");
        }
        V();
        requestLayout();
    }

    public final boolean T() {
        return this.G > 0;
    }

    public final void U(int i) {
        if (this.o == null) {
            return;
        }
        setScrollState(2);
        this.o.y0(i);
        awakenScrollBars();
    }

    public final void V() {
        vk4 vk4Var = this.g;
        int iH = vk4Var.h();
        for (int i = 0; i < iH; i++) {
            ((vjs) vk4Var.g(i).getLayoutParams()).d = true;
        }
        ArrayList arrayList = this.d.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vjs vjsVar = (vjs) ((h) arrayList.get(i2)).itemView.getLayoutParams();
            if (vjsVar != null) {
                vjsVar.d = true;
            }
        }
    }

    public final void W(int i, int i2, boolean z) {
        int i3 = i + i2;
        vk4 vk4Var = this.g;
        int iH = vk4Var.h();
        for (int i4 = 0; i4 < iH; i4++) {
            h hVarN = N(vk4Var.g(i4));
            if (hVarN != null && !hVarN.shouldIgnore()) {
                int i5 = hVarN.mPosition;
                fks fksVar = this.F1;
                if (i5 >= i3) {
                    if (Z1) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i4 + " holder " + hVarN + " now at position " + (hVarN.mPosition - i2));
                    }
                    hVarN.offsetPosition(-i2, z);
                    fksVar.f = true;
                } else if (i5 >= i) {
                    if (Z1) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i4 + " holder " + hVarN + " now REMOVED");
                    }
                    hVarN.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                    fksVar.f = true;
                }
            }
        }
        f fVar = this.d;
        ArrayList arrayList = fVar.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h hVar = (h) arrayList.get(size);
            if (hVar != null) {
                int i6 = hVar.mPosition;
                if (i6 >= i3) {
                    if (Z1) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + hVar + " now at position " + (hVar.mPosition - i2));
                    }
                    hVar.offsetPosition(-i2, z);
                } else if (i6 >= i) {
                    hVar.addFlags(8);
                    fVar.g(size);
                }
            }
        }
        requestLayout();
    }

    public final void X() {
        this.G++;
    }

    public final void Y(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.G - 1;
        this.G = i2;
        if (i2 < 1) {
            if (Y1 && i2 < 0) {
                k530.f("layout or scroll counter cannot go below zero.Some calls are not matching".concat(C()));
                return;
            }
            this.G = 0;
            if (z) {
                int i3 = this.A;
                this.A = 0;
                if (i3 != 0 && (accessibilityManager = this.C) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.S1;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    h hVar = (h) arrayList.get(size);
                    if (hVar.itemView.getParent() == this && !hVar.shouldIgnore() && (i = hVar.mPendingAccessibilityState) != -1) {
                        View view = hVar.itemView;
                        WeakHashMap weakHashMap = tj20.a;
                        view.setImportantForAccessibility(i);
                        hVar.mPendingAccessibilityState = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void Z(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.P) {
            int i = actionIndex == 0 ? 1 : 0;
            this.P = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.T = x;
            this.R = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.U = y;
            this.S = y;
        }
    }

    public final void a0() {
        if (this.L1 || !this.t) {
            return;
        }
        WeakHashMap weakHashMap = tj20.a;
        postOnAnimation(this.T1);
        this.L1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        e eVar = this.o;
        if (eVar != null) {
            eVar.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0() {
        boolean z;
        boolean z2 = this.E;
        dq dqVar = this.f;
        boolean z3 = false;
        if (z2) {
            dqVar.k(dqVar.b);
            dqVar.k(dqVar.c);
            dqVar.f = 0;
            if (this.F) {
                this.o.g0();
            }
        }
        if (this.N != null && this.o.K0()) {
            dqVar.j();
        } else {
            dqVar.c();
        }
        boolean z4 = this.I1 || this.J1;
        boolean z5 = this.v && this.N != null && ((z = this.E) || z4 || this.o.g) && (!z || this.n.hasStableIds());
        fks fksVar = this.F1;
        fksVar.j = z5;
        if (z5 && z4 && !this.E && this.N != null && this.o.K0()) {
            z3 = true;
        }
        fksVar.k = z3;
    }

    public final void c0(boolean z) {
        this.F = z | this.F;
        this.E = true;
        vk4 vk4Var = this.g;
        int iH = vk4Var.h();
        for (int i = 0; i < iH; i++) {
            h hVarN = N(vk4Var.g(i));
            if (hVarN != null && !hVarN.shouldIgnore()) {
                hVarN.addFlags(6);
            }
        }
        V();
        f fVar = this.d;
        ArrayList arrayList = fVar.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            h hVar = (h) arrayList.get(i2);
            if (hVar != null) {
                hVar.addFlags(6);
                hVar.addChangePayload(null);
            }
        }
        c cVar = fVar.h.n;
        if (cVar == null || !cVar.hasStableIds()) {
            fVar.f();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof vjs) && this.o.q((vjs) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        e eVar = this.o;
        if (eVar != null && eVar.o()) {
            return this.o.u(this.F1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        e eVar = this.o;
        if (eVar != null && eVar.o()) {
            return this.o.v(this.F1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        e eVar = this.o;
        if (eVar != null && eVar.o()) {
            return this.o.w(this.F1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        e eVar = this.o;
        if (eVar != null && eVar.p()) {
            return this.o.x(this.F1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        e eVar = this.o;
        if (eVar != null && eVar.p()) {
            return this.o.y(this.F1);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        e eVar = this.o;
        if (eVar != null && eVar.p()) {
            return this.o.z(this.F1);
        }
        return 0;
    }

    public final void d0(h hVar, xm xmVar) {
        hVar.setFlags(0, 8192);
        boolean z = this.F1.h;
        z930 z930Var = this.h;
        if (z && hVar.isUpdated() && !hVar.isRemoved() && !hVar.shouldIgnore()) {
            ((qjj) z930Var.d).g(K(hVar), hVar);
        }
        obw obwVar = (obw) z930Var.c;
        tk20 tk20VarA = (tk20) obwVar.get(hVar);
        if (tk20VarA == null) {
            tk20VarA = tk20.a();
            obwVar.put(hVar, tk20VarA);
        }
        tk20VarA.b = xmVar;
        tk20VarA.a |= 4;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f3, boolean z) {
        return getScrollingChildHelper().a(f, f3, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f3) {
        return getScrollingChildHelper().b(f, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(iArr, i, i2, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((sjs) arrayList.get(i)).onDrawOver(canvas, this, this.F1);
        }
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.i ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.J;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.i) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.K;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.L;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.i ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.L;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.M;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.i) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.M;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.N == null || arrayList.size() <= 0 || !this.N.f()) ? z : true) {
            WeakHashMap weakHashMap = tj20.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final int e0(int i, float f) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.J;
        float f3 = 0.0f;
        if (edgeEffect == null || fos.z(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.L;
            if (edgeEffect2 != null && fos.z(edgeEffect2) != 0.0f) {
                boolean zCanScrollHorizontally = canScrollHorizontally(1);
                EdgeEffect edgeEffect3 = this.L;
                if (zCanScrollHorizontally) {
                    edgeEffect3.onRelease();
                } else {
                    float fK = fos.K(edgeEffect3, width, height);
                    if (fos.z(this.L) == 0.0f) {
                        this.L.onRelease();
                    }
                    f3 = fK;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollHorizontally2 = canScrollHorizontally(-1);
            EdgeEffect edgeEffect4 = this.J;
            if (zCanScrollHorizontally2) {
                edgeEffect4.onRelease();
            } else {
                float f4 = -fos.K(edgeEffect4, -width, 1.0f - height);
                if (fos.z(this.J) == 0.0f) {
                    this.J.onRelease();
                }
                f3 = f4;
            }
            invalidate();
        }
        return Math.round(f3 * getWidth());
    }

    public final int f0(int i, float f) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.K;
        float f3 = 0.0f;
        if (edgeEffect == null || fos.z(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.M;
            if (edgeEffect2 != null && fos.z(edgeEffect2) != 0.0f) {
                boolean zCanScrollVertically = canScrollVertically(1);
                EdgeEffect edgeEffect3 = this.M;
                if (zCanScrollVertically) {
                    edgeEffect3.onRelease();
                } else {
                    float fK = fos.K(edgeEffect3, height, 1.0f - width);
                    if (fos.z(this.M) == 0.0f) {
                        this.M.onRelease();
                    }
                    f3 = fK;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollVertically2 = canScrollVertically(-1);
            EdgeEffect edgeEffect4 = this.K;
            if (zCanScrollVertically2) {
                edgeEffect4.onRelease();
            } else {
                float f4 = -fos.K(edgeEffect4, -height, width);
                if (fos.z(this.K) == 0.0f) {
                    this.K.onRelease();
                }
                f3 = f4;
            }
            invalidate();
        }
        return Math.round(f3 * getHeight());
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x015b  */
    /* JADX WARN: Code duplicated, block: B:115:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0162  */
    /* JADX WARN: Code duplicated, block: B:119:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0175  */
    /* JADX WARN: Code duplicated, block: B:126:0x0177  */
    /* JADX WARN: Code duplicated, block: B:127:0x0179  */
    /* JADX WARN: Code duplicated, block: B:130:0x017d  */
    /* JADX WARN: Code duplicated, block: B:131:0x017f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0181  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:80:0x010f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x015f, code lost:
    
        if (r16 > 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x016c, code lost:
    
        if (r5 > 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x016f, code lost:
    
        if (r16 < 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0172, code lost:
    
        if (r5 < 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x017a, code lost:
    
        if ((r5 * r6) <= 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0182, code lost:
    
        if ((r5 * r6) >= 0) goto L135;
     */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r19, int r20) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g0(sjs sjsVar) {
        e eVar = this.o;
        if (eVar != null) {
            eVar.m("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.q;
        arrayList.remove(sjsVar);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        V();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        e eVar = this.o;
        if (eVar != null) {
            return eVar.C();
        }
        k530.f("RecyclerView has no LayoutManager".concat(C()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        e eVar = this.o;
        if (eVar != null) {
            return eVar.D(getContext(), attributeSet);
        }
        k530.f("RecyclerView has no LayoutManager".concat(C()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public c getAdapter() {
        return this.n;
    }

    @Override // android.view.View
    public int getBaseline() {
        e eVar = this.o;
        if (eVar == null) {
            return super.getBaseline();
        }
        eVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.i;
    }

    public kks getCompatAccessibilityDelegate() {
        return this.M1;
    }

    public rjs getEdgeEffectFactory() {
        return this.I;
    }

    public d getItemAnimator() {
        return this.N;
    }

    public int getItemDecorationCount() {
        return this.q.size();
    }

    public e getLayoutManager() {
        return this.o;
    }

    public int getMaxFlingVelocity() {
        return this.y1;
    }

    public int getMinFlingVelocity() {
        return this.i1;
    }

    public long getNanoTime() {
        if (e2) {
            return System.nanoTime();
        }
        return 0L;
    }

    public xjs getOnFlingListener() {
        return this.W;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.B1;
    }

    public bks getRecycledViewPool() {
        return this.d.c();
    }

    public int getScrollState() {
        return this.O;
    }

    public final void h(h hVar) {
        View view = hVar.itemView;
        boolean z = view.getParent() == this;
        this.d.l(M(view));
        boolean zIsTmpDetached = hVar.isTmpDetached();
        vk4 vk4Var = this.g;
        if (zIsTmpDetached) {
            vk4Var.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            vk4Var.a(view, -1, true);
            return;
        }
        int iIndexOfChild = vk4Var.a.a.indexOfChild(view);
        if (iIndexOfChild < 0) {
            i1f.i(view, "view is not a child, cannot hide ");
        } else {
            vk4Var.b.h(iIndexOfChild);
            vk4Var.i(view);
        }
    }

    public final void h0(zjs zjsVar) {
        ArrayList arrayList = this.H1;
        if (arrayList != null) {
            arrayList.remove(zjsVar);
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(sjs sjsVar) {
        e eVar = this.o;
        if (eVar != null) {
            eVar.m("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.q;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(sjsVar);
        V();
        requestLayout();
    }

    public final void i0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.k;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof vjs) {
            vjs vjsVar = (vjs) layoutParams;
            if (!vjsVar.d) {
                Rect rect2 = vjsVar.c;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.o.v0(this, view, this.k, !this.v, view2 == null);
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.t;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.y;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j(zjs zjsVar) {
        ArrayList arrayList = this.H1;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.H1 = arrayList;
        }
        arrayList.add(zjsVar);
    }

    public final void j0() {
        VelocityTracker velocityTracker = this.Q;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        s0(0);
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = tj20.a;
            postInvalidateOnAnimation();
        }
    }

    public final void k(String str) {
        if (!T()) {
            if (this.H > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(C()));
            }
        } else if (str == null) {
            k530.f("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(C()));
        } else {
            k530.f(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f7 A[DONT_INVERT, PHI: r7
  0x00f7: PHI (r7v9 boolean) = (r7v7 boolean), (r7v10 boolean) binds: [B:33:0x00de, B:31:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    public final boolean k0(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        boolean z;
        p();
        c cVar = this.n;
        int[] iArr = this.R1;
        if (cVar != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            l0(i, i2, iArr);
            i4 = iArr[0];
            i5 = iArr[1];
            i6 = i - i4;
            i7 = i2 - i5;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.q.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        w(i4, i5, i6, i7, this.P1, i3, iArr);
        int i8 = iArr[0];
        int i9 = i6 - i8;
        int i10 = iArr[1];
        int i11 = i7 - i10;
        boolean z2 = (i8 == 0 && i10 == 0) ? false : true;
        int i12 = this.T;
        int[] iArr2 = this.P1;
        int i13 = iArr2[0];
        this.T = i12 - i13;
        int i14 = this.U;
        int i15 = iArr2[1];
        this.U = i14 - i15;
        int[] iArr3 = this.Q1;
        iArr3[0] = iArr3[0] + i13;
        iArr3[1] = iArr3[1] + i15;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !f6j.P(motionEvent, 8194)) {
                float x = motionEvent.getX();
                float f3 = i9;
                float y = motionEvent.getY();
                float f4 = i11;
                if (f3 < 0.0f) {
                    z();
                    f = 0.0f;
                    fos.K(this.J, (-f3) / getWidth(), 1.0f - (y / getHeight()));
                } else {
                    f = 0.0f;
                    if (f3 > 0.0f) {
                        A();
                        fos.K(this.L, f3 / getWidth(), y / getHeight());
                    } else {
                        z = false;
                    }
                    if (f4 < f) {
                        B();
                        fos.K(this.K, (-f4) / getHeight(), x / getWidth());
                    } else if (f4 > f) {
                        y();
                        fos.K(this.M, f4 / getHeight(), 1.0f - (x / getWidth()));
                    } else if (z || f3 != f || f4 != f) {
                        WeakHashMap weakHashMap = tj20.a;
                        postInvalidateOnAnimation();
                    }
                    z = true;
                    if (z) {
                        WeakHashMap weakHashMap2 = tj20.a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap weakHashMap3 = tj20.a;
                        postInvalidateOnAnimation();
                    }
                }
                z = true;
                if (f4 < f) {
                    B();
                    fos.K(this.K, (-f4) / getHeight(), x / getWidth());
                } else if (f4 > f) {
                    y();
                    fos.K(this.M, f4 / getHeight(), 1.0f - (x / getWidth()));
                } else if (z) {
                    WeakHashMap weakHashMap4 = tj20.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap5 = tj20.a;
                    postInvalidateOnAnimation();
                }
                z = true;
                if (z) {
                    WeakHashMap weakHashMap6 = tj20.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap7 = tj20.a;
                    postInvalidateOnAnimation();
                }
            }
            n(i, i2);
        }
        if (i4 != 0 || i5 != 0) {
            x(i4, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z2 && i4 == 0 && i5 == 0) ? false : true;
    }

    public final void l0(int i, int i2, int[] iArr) {
        h hVar;
        q0();
        X();
        int i3 = w9z.a;
        Trace.beginSection("RV Scroll");
        fks fksVar = this.F1;
        D(fksVar);
        f fVar = this.d;
        int iX0 = i != 0 ? this.o.x0(i, fksVar, fVar) : 0;
        int iZ0 = i2 != 0 ? this.o.z0(i2, fksVar, fVar) : 0;
        Trace.endSection();
        vk4 vk4Var = this.g;
        int iE = vk4Var.e();
        for (int i4 = 0; i4 < iE; i4++) {
            View viewD = vk4Var.d(i4);
            h hVarM = M(viewD);
            if (hVarM != null && (hVar = hVarM.mShadowingHolder) != null) {
                View view = hVar.itemView;
                int left = viewD.getLeft();
                int top = viewD.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        Y(true);
        r0(false);
        if (iArr != null) {
            iArr[0] = iX0;
            iArr[1] = iZ0;
        }
    }

    public final void m() {
        vk4 vk4Var = this.g;
        int iH = vk4Var.h();
        for (int i = 0; i < iH; i++) {
            h hVarN = N(vk4Var.g(i));
            if (!hVarN.shouldIgnore()) {
                hVarN.clearOldPosition();
            }
        }
        f fVar = this.d;
        ArrayList arrayList = fVar.a;
        ArrayList arrayList2 = fVar.c;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((h) arrayList2.get(i2)).clearOldPosition();
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((h) arrayList.get(i3)).clearOldPosition();
        }
        ArrayList arrayList3 = fVar.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ((h) fVar.b.get(i4)).clearOldPosition();
            }
        }
    }

    public final void m0(int i) {
        wci wciVar;
        if (this.y) {
            return;
        }
        setScrollState(0);
        iks iksVar = this.C1;
        iksVar.h.removeCallbacks(iksVar);
        iksVar.d.abortAnimation();
        e eVar = this.o;
        if (eVar != null && (wciVar = eVar.f) != null) {
            wciVar.o();
        }
        e eVar2 = this.o;
        if (eVar2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            eVar2.y0(i);
            awakenScrollBars();
        }
    }

    public final void n(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.J.onRelease();
            zIsFinished = this.J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.M.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = tj20.a;
            postInvalidateOnAnimation();
        }
    }

    public final boolean n0(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float fZ = fos.z(edgeEffect) * i2;
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.b * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = b2;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f))) < fZ;
    }

    public final void o0(int i, int i2, boolean z) {
        e eVar = this.o;
        if (eVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        if (!eVar.o()) {
            i = 0;
        }
        if (!this.o.p()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().h(i3, 1);
        }
        this.C1.c(i, i2, Level.ALL_INT, null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.G = 0;
        this.t = true;
        this.v = this.v && !isLayoutRequested();
        this.d.d();
        e eVar = this.o;
        if (eVar != null) {
            eVar.h = true;
            eVar.Y(this);
        }
        this.L1 = false;
        if (e2) {
            ThreadLocal threadLocal = a.f;
            a aVar = (a) threadLocal.get();
            this.D1 = aVar;
            if (aVar == null) {
                a aVar2 = new a();
                aVar2.b = new ArrayList();
                aVar2.e = new ArrayList();
                this.D1 = aVar2;
                WeakHashMap weakHashMap = tj20.a;
                Display display = getDisplay();
                if (isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                a aVar3 = this.D1;
                aVar3.d = (long) (1.0E9f / refreshRate);
                threadLocal.set(aVar3);
            }
            ArrayList arrayList = this.D1.b;
            if (Y1 && arrayList.contains(this)) {
                k530.f("RecyclerView already present in worker list!");
            } else {
                arrayList.add(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a aVar;
        wci wciVar;
        super.onDetachedFromWindow();
        d dVar = this.N;
        if (dVar != null) {
            dVar.e();
        }
        setScrollState(0);
        iks iksVar = this.C1;
        iksVar.h.removeCallbacks(iksVar);
        iksVar.d.abortAnimation();
        e eVar = this.o;
        if (eVar != null && (wciVar = eVar.f) != null) {
            wciVar.o();
        }
        this.t = false;
        e eVar2 = this.o;
        if (eVar2 != null) {
            eVar2.h = false;
            eVar2.Z(this);
        }
        this.S1.clear();
        removeCallbacks(this.T1);
        this.h.getClass();
        while (tk20.d.acquire() != null) {
        }
        f fVar = this.d;
        ArrayList arrayList = fVar.c;
        for (int i = 0; i < arrayList.size(); i++) {
            o41.g(((h) arrayList.get(i)).itemView);
        }
        fVar.e(fVar.h.n, false);
        Iterator it = d8j.I(this).iterator();
        while (true) {
            lk20 lk20Var = (lk20) it;
            if (!lk20Var.hasNext()) {
                break;
            }
            ArrayList arrayList2 = o41.F((View) lk20Var.next()).a;
            int size = arrayList2.size();
            while (true) {
                size--;
                if (-1 < size) {
                    ((vj20) arrayList2.get(size)).a.e();
                }
            }
        }
        if (!e2 || (aVar = this.D1) == null) {
            return;
        }
        boolean zRemove = aVar.b.remove(this);
        if (!Y1 || zRemove) {
            this.D1 = null;
        } else {
            k530.f("RecyclerView removal failed!");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((sjs) arrayList.get(i)).onDraw(canvas, this, this.F1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.o != null && !this.y && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.o.p() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.o.o() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.o.p()) {
                    f = -axisValue2;
                } else if (this.o.o()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                int i = (int) (axisValue * this.z1);
                int i2 = (int) (f * this.A1);
                e eVar = this.o;
                if (eVar == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    return false;
                }
                if (!this.y) {
                    int[] iArr = this.R1;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zO = eVar.o();
                    boolean zP = this.o.p();
                    int i3 = zP ? (zO ? 1 : 0) | 2 : zO ? 1 : 0;
                    float y = motionEvent.getY();
                    float x = motionEvent.getX();
                    int iE0 = i - e0(i, y);
                    int iF0 = i2 - f0(i2, x);
                    getScrollingChildHelper().h(i3, 1);
                    if (v(this.R1, zO ? iE0 : 0, zP ? iF0 : 0, this.P1, 1)) {
                        iE0 -= iArr[0];
                        iF0 -= iArr[1];
                    }
                    k0(zO ? iE0 : 0, zP ? iF0 : 0, motionEvent, 1);
                    a aVar = this.D1;
                    if (aVar != null && (iE0 != 0 || iF0 != 0)) {
                        aVar.a(this, iE0, iF0);
                    }
                    s0(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.y) {
            this.s = null;
            if (F(motionEvent)) {
                j0();
                setScrollState(0);
                return true;
            }
            e eVar = this.o;
            if (eVar != null) {
                boolean zO = eVar.o();
                boolean zP = this.o.p();
                VelocityTracker velocityTrackerObtain = this.Q;
                if (velocityTrackerObtain == null) {
                    velocityTrackerObtain = VelocityTracker.obtain();
                    this.Q = velocityTrackerObtain;
                }
                velocityTrackerObtain.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.z) {
                        this.z = false;
                    }
                    this.P = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.T = x;
                    this.R = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.U = y;
                    this.S = y;
                    EdgeEffect edgeEffect = this.J;
                    if (edgeEffect == null || fos.z(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z = false;
                    } else {
                        fos.K(this.J, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z = true;
                    }
                    EdgeEffect edgeEffect2 = this.L;
                    boolean z3 = z;
                    if (edgeEffect2 != null) {
                        z3 = z;
                        if (fos.z(edgeEffect2) != 0.0f) {
                            z3 = z;
                            if (!canScrollHorizontally(1)) {
                                fos.K(this.L, 0.0f, motionEvent.getY() / getHeight());
                                z3 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect3 = this.K;
                    boolean z4 = z3;
                    if (edgeEffect3 != null) {
                        z4 = z3;
                        if (fos.z(edgeEffect3) != 0.0f) {
                            z4 = z3;
                            if (!canScrollVertically(-1)) {
                                fos.K(this.K, 0.0f, motionEvent.getX() / getWidth());
                                z4 = true;
                            }
                        }
                    }
                    EdgeEffect edgeEffect4 = this.M;
                    boolean z5 = z4;
                    if (edgeEffect4 != null) {
                        z5 = z4;
                        if (fos.z(edgeEffect4) != 0.0f) {
                            z5 = z4;
                            if (!canScrollVertically(1)) {
                                fos.K(this.M, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                                z5 = true;
                            }
                        }
                    }
                    if (z5 || this.O == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        s0(1);
                    }
                    int[] iArr = this.Q1;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = zO;
                    if (zP) {
                        i = (zO ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().h(i, 0);
                } else if (actionMasked == 1) {
                    this.Q.clear();
                    s0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.P);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.P + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.O != 1) {
                        int i2 = x2 - this.R;
                        int i3 = y2 - this.S;
                        if (!zO || Math.abs(i2) <= this.V) {
                            z2 = false;
                        } else {
                            this.T = x2;
                            z2 = true;
                        }
                        if (zP && Math.abs(i3) > this.V) {
                            this.U = y2;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    j0();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.P = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.T = x3;
                    this.R = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.U = y3;
                    this.S = y3;
                } else if (actionMasked == 6) {
                    Z(motionEvent);
                }
                if (this.O == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = w9z.a;
        Trace.beginSection("RV OnLayout");
        s();
        Trace.endSection();
        this.v = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        e eVar = this.o;
        if (eVar == null) {
            q(i, i2);
            return;
        }
        boolean zS = eVar.S();
        boolean z = false;
        fks fksVar = this.F1;
        if (zS) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.o.c.q(i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.U1 = z;
            if (z || this.n == null) {
                return;
            }
            if (fksVar.d == 1) {
                t();
            }
            this.o.B0(i, i2);
            fksVar.i = true;
            u();
            this.o.D0(i, i2);
            if (this.o.G0()) {
                this.o.B0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Pow2.MAX_POW2));
                fksVar.i = true;
                u();
                this.o.D0(i, i2);
            }
            this.V1 = getMeasuredWidth();
            this.W1 = getMeasuredHeight();
            return;
        }
        if (this.u) {
            this.o.c.q(i, i2);
            return;
        }
        if (this.B) {
            q0();
            X();
            b0();
            Y(true);
            if (fksVar.k) {
                fksVar.g = true;
            } else {
                this.f.c();
                fksVar.g = false;
            }
            this.B = false;
            r0(false);
        } else if (fksVar.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        c cVar = this.n;
        if (cVar != null) {
            fksVar.e = cVar.getItemCount();
        } else {
            fksVar.e = 0;
        }
        q0();
        this.o.c.q(i, i2);
        r0(false);
        fksVar.g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (T()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.e = savedState;
        super.onRestoreInstanceState(savedState.a());
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.e;
        if (savedState2 != null) {
            savedState.b(savedState2);
            return savedState;
        }
        e eVar = this.o;
        if (eVar != null) {
            savedState.d = eVar.o0();
            return savedState;
        }
        savedState.d = null;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.M = null;
        this.K = null;
        this.L = null;
        this.J = null;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0246  */
    /* JADX WARN: Code duplicated, block: B:159:0x0288  */
    /* JADX WARN: Code duplicated, block: B:198:0x0306 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x0308 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x030a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb A[PHI: r1
  0x00fb: PHI (r1v54 int) = (r1v40 int), (r1v58 int) binds: [B:51:0x00e6, B:56:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zF;
        int iMax;
        int i;
        int minFlingVelocity;
        wci wciVarC;
        int iE;
        boolean z;
        if (!this.y && !this.z) {
            yjs yjsVar = this.s;
            if (yjsVar == null) {
                zF = motionEvent.getAction() == 0 ? false : F(motionEvent);
            } else {
                yjsVar.onTouchEvent(motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.s = null;
                }
                zF = true;
            }
            if (zF) {
                j0();
                setScrollState(0);
                return true;
            }
            e eVar = this.o;
            if (eVar != null) {
                boolean zO = eVar.o();
                boolean zP = this.o.p();
                if (this.Q == null) {
                    this.Q = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.Q1;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.Q.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker = this.Q;
                        int i2 = this.y1;
                        velocityTracker.computeCurrentVelocity(1000, i2);
                        float f = zO ? -this.Q.getXVelocity(this.P) : 0.0f;
                        float f3 = zP ? -this.Q.getYVelocity(this.P) : 0.0f;
                        if (f == 0.0f && f3 == 0.0f) {
                            setScrollState(0);
                        } else {
                            int i3 = (int) f;
                            int iMax2 = (int) f3;
                            e eVar2 = this.o;
                            if (eVar2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.y) {
                                int iO = eVar2.o();
                                boolean zP2 = this.o.p();
                                int i4 = this.i1;
                                if (iO == 0 || Math.abs(i3) < i4) {
                                    i3 = 0;
                                }
                                if (!zP2 || Math.abs(iMax2) < i4) {
                                    iMax2 = 0;
                                }
                                if (i3 != 0 || iMax2 != 0) {
                                    if (i3 == 0) {
                                        iMax = 0;
                                    } else {
                                        EdgeEffect edgeEffect = this.J;
                                        if (edgeEffect == null || fos.z(edgeEffect) == 0.0f) {
                                            EdgeEffect edgeEffect2 = this.L;
                                            if (edgeEffect2 == null || fos.z(edgeEffect2) == 0.0f) {
                                                iMax = 0;
                                            } else if (n0(this.L, i3, getWidth())) {
                                                this.L.onAbsorb(i3);
                                                i3 = 0;
                                            }
                                        } else {
                                            int i5 = -i3;
                                            if (n0(this.J, i5, getWidth())) {
                                                this.J.onAbsorb(i5);
                                                i3 = 0;
                                            }
                                        }
                                        iMax = i3;
                                        i3 = 0;
                                    }
                                    if (iMax2 == 0) {
                                        i = iMax2;
                                        iMax2 = 0;
                                    } else {
                                        EdgeEffect edgeEffect3 = this.K;
                                        if (edgeEffect3 == null || fos.z(edgeEffect3) == 0.0f) {
                                            EdgeEffect edgeEffect4 = this.M;
                                            if (edgeEffect4 == null || fos.z(edgeEffect4) == 0.0f) {
                                                i = iMax2;
                                                iMax2 = 0;
                                            } else if (n0(this.M, iMax2, getHeight())) {
                                                this.M.onAbsorb(iMax2);
                                                iMax2 = 0;
                                            }
                                        } else {
                                            int i6 = -iMax2;
                                            if (n0(this.K, i6, getHeight())) {
                                                this.K.onAbsorb(i6);
                                                iMax2 = 0;
                                            }
                                        }
                                        i = 0;
                                    }
                                    iks iksVar = this.C1;
                                    if (iMax != 0 || iMax2 != 0) {
                                        int i7 = -i2;
                                        iMax = Math.max(i7, Math.min(iMax, i2));
                                        iMax2 = Math.max(i7, Math.min(iMax2, i2));
                                        iksVar.a(iMax, iMax2);
                                    }
                                    if (i3 != 0 || i != 0) {
                                        float f4 = i3;
                                        float f5 = i;
                                        if (!dispatchNestedPreFling(f4, f5)) {
                                            boolean z2 = iO != 0 || zP2;
                                            dispatchNestedFling(f4, f5, z2);
                                            xjs xjsVar = this.W;
                                            if (xjsVar != null) {
                                                mpw mpwVar = (mpw) xjsVar;
                                                e layoutManager = mpwVar.a.getLayoutManager();
                                                if (layoutManager != null && mpwVar.a.getAdapter() != null && ((Math.abs(i) > (minFlingVelocity = mpwVar.a.getMinFlingVelocity()) || Math.abs(i3) > minFlingVelocity) && (layoutManager instanceof eks) && (wciVarC = mpwVar.c(layoutManager)) != null && (iE = mpwVar.e(layoutManager, i3, i)) != -1)) {
                                                    wciVarC.m(iE);
                                                    layoutManager.J0(wciVarC);
                                                } else if (z2) {
                                                    if (zP2) {
                                                        iO = (iO == true ? 1 : 0) | 2;
                                                    }
                                                    getScrollingChildHelper().h(iO, 1);
                                                    int i8 = -i2;
                                                    iksVar.a(Math.max(i8, Math.min(i3, i2)), Math.max(i8, Math.min(i, i2)));
                                                }
                                            } else if (z2) {
                                                if (zP2) {
                                                    iO = (iO == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().h(iO, 1);
                                                int i9 = -i2;
                                                iksVar.a(Math.max(i9, Math.min(i3, i2)), Math.max(i9, Math.min(i, i2)));
                                            }
                                        }
                                    } else if (iMax == 0 && iMax2 == 0) {
                                    }
                                }
                            }
                            setScrollState(0);
                        }
                        j0();
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.P);
                        if (iFindPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.P + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        int iMax3 = this.T - x;
                        int iMax4 = this.U - y;
                        if (this.O != 1) {
                            if (zO) {
                                int i10 = this.V;
                                iMax3 = iMax3 > 0 ? Math.max(0, iMax3 - i10) : Math.min(0, iMax3 + i10);
                                if (iMax3 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            if (zP) {
                                int i11 = this.V;
                                iMax4 = iMax4 > 0 ? Math.max(0, iMax4 - i11) : Math.min(0, iMax4 + i11);
                                if (iMax4 != 0) {
                                    z = true;
                                }
                            }
                            if (z) {
                                setScrollState(1);
                            }
                        }
                        if (this.O == 1) {
                            int[] iArr2 = this.R1;
                            iArr2[0] = 0;
                            iArr2[1] = 0;
                            int iE0 = iMax3 - e0(iMax3, motionEvent.getY());
                            int iF0 = iMax4 - f0(iMax4, motionEvent.getX());
                            boolean zV = v(this.R1, zO ? iE0 : 0, zP ? iF0 : 0, this.P1, 0);
                            int[] iArr3 = this.P1;
                            if (zV) {
                                iE0 -= iArr2[0];
                                iF0 -= iArr2[1];
                                iArr[0] = iArr[0] + iArr3[0];
                                iArr[1] = iArr[1] + iArr3[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int i12 = iE0;
                            int i13 = iF0;
                            this.T = x - iArr3[0];
                            this.U = y - iArr3[1];
                            if (k0(zO ? i12 : 0, zP ? i13 : 0, motionEvent, 0)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            a aVar = this.D1;
                            if (aVar != null && (i12 != 0 || i13 != 0)) {
                                aVar.a(this, i12, i13);
                            }
                        }
                    } else if (actionMasked == 3) {
                        j0();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.P = motionEvent.getPointerId(actionIndex);
                        int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.T = x2;
                        this.R = x2;
                        int y2 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.U = y2;
                        this.S = y2;
                    } else if (actionMasked == 6) {
                        Z(motionEvent);
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.P = motionEvent.getPointerId(0);
                int x3 = (int) (motionEvent.getX() + 0.5f);
                this.T = x3;
                this.R = x3;
                int y3 = (int) (motionEvent.getY() + 0.5f);
                this.U = y3;
                this.S = y3;
                int i14 = zO;
                if (zP) {
                    i14 = (zO ? 1 : 0) | 2;
                }
                getScrollingChildHelper().h(i14, 0);
                this.Q.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        if (!this.v || this.E) {
            int i = w9z.a;
            Trace.beginSection("RV FullInvalidate");
            s();
            Trace.endSection();
            return;
        }
        dq dqVar = this.f;
        if (dqVar.g()) {
            int i2 = dqVar.f;
            if ((i2 & 4) == 0 || (i2 & 11) != 0) {
                if (dqVar.g()) {
                    int i3 = w9z.a;
                    Trace.beginSection("RV FullInvalidate");
                    s();
                    Trace.endSection();
                    return;
                }
                return;
            }
            int i4 = w9z.a;
            Trace.beginSection("RV PartialInvalidate");
            q0();
            X();
            dqVar.j();
            if (!this.x) {
                vk4 vk4Var = this.g;
                int iE = vk4Var.e();
                for (int i5 = 0; i5 < iE; i5++) {
                    h hVarN = N(vk4Var.d(i5));
                    if (hVarN != null && !hVarN.shouldIgnore() && hVarN.isUpdated()) {
                        s();
                    }
                }
                dqVar.b();
            }
            r0(true);
            Y(true);
            Trace.endSection();
        }
    }

    public final void p0(int i) {
        if (this.y) {
            return;
        }
        e eVar = this.o;
        if (eVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            eVar.I0(this, i);
        }
    }

    public final void q(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = tj20.a;
        setMeasuredDimension(e.r(i, paddingRight, getMinimumWidth()), e.r(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void q0() {
        int i = this.w + 1;
        this.w = i;
        if (i != 1 || this.y) {
            return;
        }
        this.x = false;
    }

    public final void r(View view) {
        h hVarN = N(view);
        c cVar = this.n;
        if (cVar != null && hVarN != null) {
            cVar.onViewDetachedFromWindow(hVarN);
        }
        ArrayList arrayList = this.D;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((wjs) this.D.get(size)).a(view);
            }
        }
    }

    public final void r0(boolean z) {
        int i = this.w;
        if (i < 1) {
            if (Y1) {
                k530.f("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.".concat(C()));
                return;
            } else {
                this.w = 1;
                i = 1;
            }
        }
        if (!z && !this.y) {
            this.x = false;
        }
        if (i == 1) {
            if (z && this.x && !this.y && this.o != null && this.n != null) {
                s();
            }
            if (!this.y) {
                this.x = false;
            }
        }
        this.w--;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        h hVarN = N(view);
        if (hVarN != null) {
            if (hVarN.isTmpDetached()) {
                hVarN.clearTmpDetachFlag();
            } else if (!hVarN.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(hVarN);
                wg3.q(sb, C());
                return;
            }
        } else if (Y1) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            wg3.q(sb2, C());
            return;
        }
        view.clearAnimation();
        r(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        wci wciVar = this.o.f;
        if ((wciVar == null || !wciVar.i()) && !T() && view2 != null) {
            i0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.o.v0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((yjs) arrayList.get(i)).c(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.w != 0 || this.y) {
            this.x = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0275  */
    /* JADX WARN: Code duplicated, block: B:163:0x0342  */
    /* JADX WARN: Code duplicated, block: B:185:0x038e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0391  */
    /* JADX WARN: Code duplicated, block: B:193:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:195:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:198:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:201:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:207:0x03cc A[LOOP:4: B:200:0x03b8->B:207:0x03cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:213:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:216:0x03eb A[LOOP:5: B:209:0x03d7->B:216:0x03eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:218:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:246:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x03ee A[EDGE_INSN: B:250:0x03ee->B:217:0x03ee BREAK  A[LOOP:5: B:209:0x03d7->B:216:0x03eb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x03e8 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        boolean z;
        h hVar;
        int i;
        int iB;
        int i2;
        int iMin;
        h hVarI;
        h hVarI2;
        int i3;
        View viewFindViewById;
        obw obwVar;
        xm xmVar;
        boolean zG;
        boolean z2;
        if (this.n == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.o == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        fks fksVar = this.F1;
        boolean z3 = false;
        fksVar.i = false;
        boolean z4 = true;
        Object[] objArr = this.U1 && !(this.V1 == getWidth() && this.W1 == getHeight());
        this.V1 = 0;
        this.W1 = 0;
        this.U1 = false;
        if (fksVar.d == 1) {
            t();
            this.o.A0(this);
            u();
        } else {
            dq dqVar = this.f;
            if ((dqVar.c.isEmpty() || dqVar.b.isEmpty()) && !objArr == true && this.o.o == getWidth() && this.o.p == getHeight()) {
                this.o.A0(this);
            } else {
                this.o.A0(this);
                u();
            }
        }
        fksVar.a(4);
        q0();
        X();
        fksVar.d = (byte) 1;
        boolean z5 = fksVar.j;
        vk4 vk4Var = this.g;
        f fVar = this.d;
        z930 z930Var = this.h;
        if (z5) {
            int iE = vk4Var.e() - 1;
            while (iE >= 0) {
                h hVarN = N(vk4Var.d(iE));
                if (hVarN.shouldIgnore()) {
                    z2 = z4;
                } else {
                    long jK = K(hVarN);
                    this.N.getClass();
                    xm xmVar2 = new xm((byte) 4);
                    xmVar2.e(hVarN);
                    qjj qjjVar = (qjj) z930Var.d;
                    z2 = z4;
                    obw obwVar2 = (obw) z930Var.c;
                    h hVar2 = (h) qjjVar.c(jK);
                    if (hVar2 == null || hVar2.shouldIgnore()) {
                        z930Var.h(hVarN, xmVar2);
                    } else {
                        tk20 tk20Var = (tk20) obwVar2.get(hVar2);
                        boolean z6 = (tk20Var == null || (tk20Var.a & 1) == 0) ? z3 : z2;
                        tk20 tk20Var2 = (tk20) obwVar2.get(hVarN);
                        boolean z7 = (tk20Var2 == null || (tk20Var2.a & 1) == 0) ? z3 : z2;
                        if (z6 && hVar2 == hVarN) {
                            z930Var.h(hVarN, xmVar2);
                        } else {
                            xm xmVarT = z930Var.t(hVar2, 4);
                            z930Var.h(hVarN, xmVar2);
                            xm xmVarT2 = z930Var.t(hVarN, 8);
                            if (xmVarT == null) {
                                int iE2 = vk4Var.e();
                                for (int i4 = 0; i4 < iE2; i4++) {
                                    h hVarN2 = N(vk4Var.d(i4));
                                    if (hVarN2 != hVarN && K(hVarN2) == jK) {
                                        c cVar = this.n;
                                        if (cVar == null || !cVar.hasStableIds()) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(hVarN2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(hVarN);
                                            ea20.l(sb, C());
                                            return;
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(hVarN2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(hVarN);
                                        ea20.l(sb2, C());
                                        return;
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + hVar2 + " cannot be found but it is necessary for " + hVarN + C());
                            } else {
                                hVar2.setIsRecyclable(false);
                                if (z6) {
                                    h(hVar2);
                                }
                                if (hVar2 != hVarN) {
                                    if (z7) {
                                        h(hVarN);
                                    }
                                    hVar2.mShadowedHolder = hVarN;
                                    h(hVar2);
                                    fVar.l(hVar2);
                                    hVarN.setIsRecyclable(false);
                                    hVarN.mShadowingHolder = hVar2;
                                }
                                if (this.N.a(hVar2, hVarN, xmVarT, xmVarT2)) {
                                    a0();
                                }
                            }
                        }
                    }
                }
                iE--;
                z4 = z2;
                z3 = false;
            }
            z = z4;
            obw obwVar3 = (obw) z930Var.c;
            int i5 = obwVar3.d - 1;
            while (i5 >= 0) {
                h hVar3 = (h) obwVar3.h(i5);
                tk20 tk20Var3 = (tk20) obwVar3.j(i5);
                int i6 = tk20Var3.a;
                int i7 = i6 & 3;
                ljs ljsVar = this.X1;
                if (i7 == 3) {
                    RecyclerView recyclerView = ljsVar.a;
                    recyclerView.o.u0(hVar3.itemView, recyclerView.d);
                } else if ((i6 & 1) != 0) {
                    xm xmVar3 = tk20Var3.b;
                    if (xmVar3 == null) {
                        RecyclerView recyclerView2 = ljsVar.a;
                        recyclerView2.o.u0(hVar3.itemView, recyclerView2.d);
                    } else {
                        ljsVar.b(hVar3, xmVar3, tk20Var3.c);
                    }
                } else if ((i6 & 14) == 14) {
                    ljsVar.a(hVar3, tk20Var3.b, tk20Var3.c);
                } else {
                    if ((i6 & 12) == 12) {
                        xm xmVar4 = tk20Var3.b;
                        xm xmVar5 = tk20Var3.c;
                        ljsVar.getClass();
                        hVar3.setIsRecyclable(false);
                        RecyclerView recyclerView3 = ljsVar.a;
                        boolean z8 = recyclerView3.E;
                        d dVar = recyclerView3.N;
                        if (!z8) {
                            eo8 eo8Var = (eo8) dVar;
                            eo8Var.getClass();
                            int i8 = xmVar4.a;
                            int i9 = xmVar5.a;
                            if (i8 == i9) {
                                obwVar = obwVar3;
                                if (xmVar4.b == xmVar5.b) {
                                    eo8Var.c(hVar3);
                                    zG = false;
                                }
                                if (zG) {
                                    recyclerView3.a0();
                                }
                            } else {
                                obwVar = obwVar3;
                            }
                            zG = eo8Var.g(hVar3, i8, xmVar4.b, i9, xmVar5.b);
                            if (zG) {
                                recyclerView3.a0();
                            }
                        } else if (dVar.a(hVar3, hVar3, xmVar4, xmVar5)) {
                            recyclerView3.a0();
                        }
                        xmVar = null;
                    } else {
                        obwVar = obwVar3;
                        if ((i6 & 4) != 0) {
                            xmVar = null;
                            ljsVar.b(hVar3, tk20Var3.b, null);
                        } else {
                            xmVar = null;
                            if ((i6 & 8) != 0) {
                                ljsVar.a(hVar3, tk20Var3.b, tk20Var3.c);
                            }
                        }
                    }
                    tk20Var3.a = 0;
                    tk20Var3.b = xmVar;
                    tk20Var3.c = xmVar;
                    tk20.d.a(tk20Var3);
                    i5--;
                    obwVar3 = obwVar;
                }
                obwVar = obwVar3;
                xmVar = null;
                tk20Var3.a = 0;
                tk20Var3.b = xmVar;
                tk20Var3.c = xmVar;
                tk20.d.a(tk20Var3);
                i5--;
                obwVar3 = obwVar;
            }
        } else {
            z = true;
        }
        View view = null;
        this.o.t0(fVar);
        fksVar.b = fksVar.e;
        this.E = false;
        this.F = false;
        fksVar.j = false;
        fksVar.k = false;
        this.o.g = false;
        ArrayList arrayList = fVar.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        e eVar = this.o;
        if (eVar.l) {
            eVar.k = 0;
            eVar.l = false;
            fVar.m();
        }
        this.o.m0(fksVar);
        boolean z9 = z;
        Y(z9);
        r0(false);
        ((obw) z930Var.c).clear();
        ((qjj) z930Var.d).a();
        int[] iArr = this.N1;
        int i10 = iArr[0];
        int i11 = iArr[z9 ? 1 : 0];
        G(iArr);
        if (iArr[0] != i10 || iArr[z9 ? 1 : 0] != i11) {
            x(0, 0);
        }
        if (this.B1 && this.n != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                if (fksVar.m == -1) {
                    hVar = null;
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    if (vk4Var.e() > 0) {
                        i = fksVar.l;
                        if (i == -1) {
                            i = 0;
                        }
                        iB = fksVar.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                hVarI2 = I(i2);
                                if (hVarI2 != null) {
                                    if (hVarI2.itemView.hasFocusable()) {
                                        view = hVarI2.itemView;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            for (iMin = Math.min(iB, i) - 1; iMin >= 0; iMin--) {
                                hVarI = I(iMin);
                                if (hVarI == null) {
                                    break;
                                    break;
                                } else {
                                    if (hVarI.itemView.hasFocusable()) {
                                        view = hVarI.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (vk4Var.c.contains(hVar.itemView)) {
                    if (vk4Var.e() > 0) {
                        i = fksVar.l;
                        if (i == -1) {
                            i = 0;
                        }
                        iB = fksVar.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                hVarI2 = I(i2);
                                if (hVarI2 != null) {
                                    if (hVarI2.itemView.hasFocusable()) {
                                        view = hVarI2.itemView;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                hVarI = I(iMin);
                                if (hVarI == null) {
                                    break;
                                    break;
                                } else {
                                    if (hVarI.itemView.hasFocusable()) {
                                        view = hVarI.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (vk4Var.e() > 0) {
                    i = fksVar.l;
                    if (i == -1) {
                        i = 0;
                    }
                    iB = fksVar.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            hVarI2 = I(i2);
                            if (hVarI2 != null) {
                                if (hVarI2.itemView.hasFocusable()) {
                                    view = hVarI2.itemView;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            hVarI = I(iMin);
                            if (hVarI == null) {
                                break;
                                break;
                            } else {
                                if (hVarI.itemView.hasFocusable()) {
                                    view = hVarI.itemView;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (view != null) {
                    i3 = fksVar.n;
                    if (i3 != -1) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            } else if (vk4Var.c.contains(getFocusedChild())) {
                if (fksVar.m == -1 && this.n.hasStableIds()) {
                    long j = fksVar.m;
                    c cVar2 = this.n;
                    if (cVar2 == null || !cVar2.hasStableIds()) {
                        hVar = null;
                    } else {
                        int iH = vk4Var.h();
                        hVar = null;
                        for (int i12 = 0; i12 < iH; i12++) {
                            h hVarN3 = N(vk4Var.g(i12));
                            if (hVarN3 != null && !hVarN3.isRemoved() && hVarN3.getItemId() == j) {
                                if (!vk4Var.c.contains(hVarN3.itemView)) {
                                    hVar = hVarN3;
                                    break;
                                }
                                hVar = hVarN3;
                            }
                        }
                    }
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    if (vk4Var.e() > 0) {
                        i = fksVar.l;
                        if (i == -1) {
                            i = 0;
                        }
                        iB = fksVar.b();
                        i2 = i;
                        while (true) {
                            if (i2 < iB) {
                                hVarI2 = I(i2);
                                if (hVarI2 != null) {
                                    if (hVarI2.itemView.hasFocusable()) {
                                        view = hVarI2.itemView;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                hVarI = I(iMin);
                                if (hVarI == null) {
                                    break;
                                    break;
                                } else {
                                    if (hVarI.itemView.hasFocusable()) {
                                        view = hVarI.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (vk4Var.c.contains(hVar.itemView) && hVar.itemView.hasFocusable()) {
                    view = hVar.itemView;
                } else if (vk4Var.e() > 0) {
                    i = fksVar.l;
                    if (i == -1) {
                        i = 0;
                    }
                    iB = fksVar.b();
                    i2 = i;
                    while (true) {
                        if (i2 < iB) {
                            hVarI2 = I(i2);
                            if (hVarI2 != null) {
                                if (hVarI2.itemView.hasFocusable()) {
                                    view = hVarI2.itemView;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            hVarI = I(iMin);
                            if (hVarI == null) {
                                break;
                            }
                            if (hVarI.itemView.hasFocusable()) {
                                view = hVarI.itemView;
                                break;
                            }
                        }
                    }
                }
                if (view != null) {
                    i3 = fksVar.n;
                    if (i3 != -1 && (viewFindViewById = view.findViewById(i3)) != null && viewFindViewById.isFocusable()) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            }
        }
        fksVar.m = -1L;
        fksVar.l = -1;
        fksVar.n = -1;
    }

    public final void s0(int i) {
        getScrollingChildHelper().i(i);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        e eVar = this.o;
        if (eVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.y) {
            return;
        }
        boolean zO = eVar.o();
        boolean zP = this.o.p();
        if (zO || zP) {
            if (!zO) {
                i = 0;
            }
            if (!zP) {
                i2 = 0;
            }
            k0(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!T()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.A |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(kks kksVar) {
        this.M1 = kksVar;
        tj20.o(this, kksVar);
    }

    public void setAdapter(c cVar) {
        setLayoutFrozen(false);
        c cVar2 = this.n;
        g gVar = this.c;
        if (cVar2 != null) {
            cVar2.unregisterAdapterDataObserver(gVar);
            this.n.onDetachedFromRecyclerView(this);
        }
        d dVar = this.N;
        if (dVar != null) {
            dVar.e();
        }
        e eVar = this.o;
        f fVar = this.d;
        if (eVar != null) {
            eVar.s0(fVar);
            this.o.t0(fVar);
        }
        fVar.a.clear();
        fVar.f();
        dq dqVar = this.f;
        dqVar.k(dqVar.b);
        dqVar.k(dqVar.c);
        dqVar.f = 0;
        c cVar3 = this.n;
        this.n = cVar;
        if (cVar != null) {
            cVar.registerAdapterDataObserver(gVar);
            cVar.onAttachedToRecyclerView(this);
        }
        e eVar2 = this.o;
        if (eVar2 != null) {
            eVar2.X();
        }
        c cVar4 = this.n;
        fVar.a.clear();
        fVar.f();
        fVar.e(cVar3, true);
        bks bksVarC = fVar.c();
        if (cVar3 != null) {
            bksVarC.b--;
        }
        if (bksVarC.b == 0) {
            SparseArray sparseArray = bksVarC.a;
            for (int i = 0; i < sparseArray.size(); i++) {
                aks aksVar = (aks) sparseArray.valueAt(i);
                Iterator it = aksVar.a.iterator();
                while (it.hasNext()) {
                    o41.g(((h) it.next()).itemView);
                }
                aksVar.a.clear();
            }
        }
        if (cVar4 != null) {
            bksVarC.b++;
        }
        fVar.d();
        this.F1.f = true;
        c0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(qjs qjsVar) {
        if (qjsVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.i) {
            this.M = null;
            this.K = null;
            this.L = null;
            this.J = null;
        }
        this.i = z;
        super.setClipToPadding(z);
        if (this.v) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(rjs rjsVar) {
        rjsVar.getClass();
        this.I = rjsVar;
        this.M = null;
        this.K = null;
        this.L = null;
        this.J = null;
    }

    public void setHasFixedSize(boolean z) {
        this.u = z;
    }

    public void setItemAnimator(d dVar) {
        d dVar2 = this.N;
        if (dVar2 != null) {
            dVar2.e();
            this.N.a = null;
        }
        this.N = dVar;
        if (dVar != null) {
            dVar.a = this.K1;
        }
    }

    public void setItemViewCacheSize(int i) {
        f fVar = this.d;
        fVar.e = i;
        fVar.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(e eVar) {
        RecyclerView recyclerView;
        wci wciVar;
        if (eVar == this.o) {
            return;
        }
        setScrollState(0);
        iks iksVar = this.C1;
        iksVar.h.removeCallbacks(iksVar);
        iksVar.d.abortAnimation();
        e eVar2 = this.o;
        if (eVar2 != null && (wciVar = eVar2.f) != null) {
            wciVar.o();
        }
        e eVar3 = this.o;
        f fVar = this.d;
        if (eVar3 != null) {
            d dVar = this.N;
            if (dVar != null) {
                dVar.e();
            }
            this.o.s0(fVar);
            this.o.t0(fVar);
            fVar.a.clear();
            fVar.f();
            if (this.t) {
                e eVar4 = this.o;
                eVar4.h = false;
                eVar4.Z(this);
            }
            this.o.E0(null);
            this.o = null;
        } else {
            fVar.a.clear();
            fVar.f();
        }
        vk4 vk4Var = this.g;
        vk4Var.b.g();
        ArrayList arrayList = vk4Var.c;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = vk4Var.a.a;
            if (size < 0) {
                break;
            }
            h hVarN = N((View) arrayList.get(size));
            if (hVarN != null) {
                hVarN.onLeftHiddenState(recyclerView);
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.o = eVar;
        if (eVar != null) {
            if (eVar.c != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(eVar);
                ea20.m(sb, " is already attached to a RecyclerView:", eVar.c.C());
                return;
            } else {
                eVar.E0(this);
                if (this.t) {
                    e eVar5 = this.o;
                    eVar5.h = true;
                    eVar5.Y(this);
                }
            }
        }
        fVar.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            k530.l("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().g(z);
    }

    public void setOnFlingListener(xjs xjsVar) {
        this.W = xjsVar;
    }

    @Deprecated
    public void setOnScrollListener(zjs zjsVar) {
        this.G1 = zjsVar;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.B1 = z;
    }

    public void setRecycledViewPool(bks bksVar) {
        f fVar = this.d;
        RecyclerView recyclerView = fVar.h;
        fVar.e(recyclerView.n, false);
        bks bksVar2 = fVar.g;
        if (bksVar2 != null) {
            bksVar2.b--;
        }
        fVar.g = bksVar;
        if (bksVar != null && recyclerView.getAdapter() != null) {
            fVar.g.b++;
        }
        fVar.d();
    }

    public void setScrollState(int i) {
        wci wciVar;
        if (i == this.O) {
            return;
        }
        if (Z1) {
            StringBuilder sbO = fbu.o(i, "setting scroll state to ", " from ");
            sbO.append(this.O);
            Log.d("RecyclerView", sbO.toString(), new Exception());
        }
        this.O = i;
        if (i != 2) {
            iks iksVar = this.C1;
            iksVar.h.removeCallbacks(iksVar);
            iksVar.d.abortAnimation();
            e eVar = this.o;
            if (eVar != null && (wciVar = eVar.f) != null) {
                wciVar.o();
            }
        }
        e eVar2 = this.o;
        if (eVar2 != null) {
            eVar2.p0(i);
        }
        zjs zjsVar = this.G1;
        if (zjsVar != null) {
            zjsVar.a(this, i);
        }
        ArrayList arrayList = this.H1;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((zjs) this.H1.get(size)).a(this, i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.V = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.V = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(hks hksVar) {
        this.d.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().h(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        wci wciVar;
        if (z != this.y) {
            k("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.y = false;
                if (this.x && this.o != null && this.n != null) {
                    requestLayout();
                }
                this.x = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.y = true;
            this.z = true;
            setScrollState(0);
            iks iksVar = this.C1;
            iksVar.h.removeCallbacks(iksVar);
            iksVar.d.abortAnimation();
            e eVar = this.o;
            if (eVar == null || (wciVar = eVar.f) == null) {
                return;
            }
            wciVar.o();
        }
    }

    public final void t() {
        tk20 tk20Var;
        View viewE;
        fks fksVar = this.F1;
        fksVar.a(1);
        D(fksVar);
        fksVar.i = false;
        q0();
        z930 z930Var = this.h;
        obw obwVar = (obw) z930Var.c;
        obw obwVar2 = (obw) z930Var.c;
        obwVar.clear();
        qjj qjjVar = (qjj) z930Var.d;
        qjjVar.a();
        X();
        b0();
        h hVarM = null;
        View focusedChild = (this.B1 && hasFocus() && this.n != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewE = E(focusedChild)) != null) {
            hVarM = M(viewE);
        }
        if (hVarM == null) {
            fksVar.m = -1L;
            fksVar.l = -1;
            fksVar.n = -1;
        } else {
            fksVar.m = this.n.hasStableIds() ? hVarM.getItemId() : -1L;
            fksVar.l = this.E ? -1 : hVarM.isRemoved() ? hVarM.mOldPosition : hVarM.getAbsoluteAdapterPosition();
            View focusedChild2 = hVarM.itemView;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            fksVar.n = id;
        }
        fksVar.h = fksVar.j && this.J1;
        this.J1 = false;
        this.I1 = false;
        fksVar.g = fksVar.k;
        fksVar.e = this.n.getItemCount();
        G(this.N1);
        boolean z = fksVar.j;
        vk4 vk4Var = this.g;
        if (z) {
            int iE = vk4Var.e();
            for (int i = 0; i < iE; i++) {
                h hVarN = N(vk4Var.d(i));
                if (!hVarN.shouldIgnore() && (!hVarN.isInvalid() || this.n.hasStableIds())) {
                    d dVar = this.N;
                    d.b(hVarN);
                    hVarN.getUnmodifiedPayloads();
                    dVar.getClass();
                    xm xmVar = new xm((byte) 4);
                    xmVar.e(hVarN);
                    tk20 tk20VarA = (tk20) obwVar2.get(hVarN);
                    if (tk20VarA == null) {
                        tk20VarA = tk20.a();
                        obwVar2.put(hVarN, tk20VarA);
                    }
                    tk20VarA.b = xmVar;
                    tk20VarA.a |= 4;
                    if (fksVar.h && hVarN.isUpdated() && !hVarN.isRemoved() && !hVarN.shouldIgnore() && !hVarN.isInvalid()) {
                        qjjVar.g(K(hVarN), hVarN);
                    }
                }
            }
        }
        if (fksVar.k) {
            int iH = vk4Var.h();
            for (int i2 = 0; i2 < iH; i2++) {
                h hVarN2 = N(vk4Var.g(i2));
                if (Y1 && hVarN2.mPosition == -1 && !hVarN2.isRemoved()) {
                    k530.f("view holder cannot have position -1 unless it is removed".concat(C()));
                    return;
                } else {
                    if (!hVarN2.shouldIgnore()) {
                        hVarN2.saveOldPosition();
                    }
                }
            }
            boolean z2 = fksVar.f;
            fksVar.f = false;
            this.o.l0(this.d, fksVar);
            fksVar.f = z2;
            for (int i3 = 0; i3 < vk4Var.e(); i3++) {
                h hVarN3 = N(vk4Var.d(i3));
                if (!hVarN3.shouldIgnore() && ((tk20Var = (tk20) obwVar2.get(hVarN3)) == null || (tk20Var.a & 4) == 0)) {
                    d.b(hVarN3);
                    boolean zHasAnyOfTheFlags = hVarN3.hasAnyOfTheFlags(8192);
                    d dVar2 = this.N;
                    hVarN3.getUnmodifiedPayloads();
                    dVar2.getClass();
                    xm xmVar2 = new xm((byte) 4);
                    xmVar2.e(hVarN3);
                    if (zHasAnyOfTheFlags) {
                        d0(hVarN3, xmVar2);
                    } else {
                        tk20 tk20VarA2 = (tk20) obwVar2.get(hVarN3);
                        if (tk20VarA2 == null) {
                            tk20VarA2 = tk20.a();
                            obwVar2.put(hVarN3, tk20VarA2);
                        }
                        tk20VarA2.a |= 2;
                        tk20VarA2.b = xmVar2;
                    }
                }
            }
            m();
        } else {
            m();
        }
        Y(true);
        r0(false);
        fksVar.d = (byte) 2;
    }

    public final void u() {
        q0();
        X();
        fks fksVar = this.F1;
        fksVar.a(6);
        this.f.c();
        fksVar.e = this.n.getItemCount();
        fksVar.c = 0;
        if (this.e != null && this.n.canRestoreState()) {
            Parcelable parcelable = this.e.d;
            if (parcelable != null) {
                this.o.n0(parcelable);
            }
            this.e = null;
        }
        fksVar.g = false;
        this.o.l0(this.d, fksVar);
        fksVar.f = false;
        fksVar.j = fksVar.j && this.N != null;
        fksVar.d = (byte) 4;
        Y(true);
        r0(false);
    }

    public final boolean v(int[] iArr, int i, int i2, int[] iArr2, int i3) {
        return getScrollingChildHelper().c(iArr, i, i2, iArr2, i3);
    }

    public final void w(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void x(int i, int i2) {
        this.H++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        zjs zjsVar = this.G1;
        if (zjsVar != null) {
            zjsVar.b(this, i, i2);
        }
        ArrayList arrayList = this.H1;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((zjs) this.H1.get(size)).b(this, i, i2);
            }
        }
        this.H--;
    }

    public final void y() {
        if (this.M != null) {
            return;
        }
        ((gks) this.I).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.M = edgeEffect;
        if (this.i) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void z() {
        if (this.J != null) {
            return;
        }
        ((gks) this.I).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.J = edgeEffect;
        if (this.i) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public Parcelable d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = parcel.readParcelable(classLoader == null ? e.class.getClassLoader() : classLoader);
        }

        public final void b(SavedState savedState) {
            this.d = savedState.d;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.d, 0);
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        e eVar = this.o;
        if (eVar != null) {
            return eVar.E(layoutParams);
        }
        k530.f("RecyclerView has no LayoutManager".concat(C()));
        return null;
    }

    @Deprecated
    public void setRecyclerListener(cks cksVar) {
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.qazaqtour.qazaqtour.R.attr.recyclerViewStyle);
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
