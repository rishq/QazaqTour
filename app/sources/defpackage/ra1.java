package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.node.Owner;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ra1 extends ViewGroup implements awm, sj5, aro, x3o {
    public final bvh A;
    public final qvm b;
    public final View c;
    public final Owner d;
    public Function0 e;
    public boolean f;
    public Function0 g;
    public Function0 h;
    public o7l i;
    public Function1 j;
    public j39 k;
    public Function1 l;
    public l8i m;
    public iqu n;
    public final int[] o;
    public long p;
    public i530 q;
    public Function1 r;
    public final qa1 s;
    public final qa1 t;
    public Function1 u;
    public final int[] v;
    public int w;
    public int x;
    public final cur y;
    public boolean z;

    public ra1(Context context, wl5 wl5Var, int i, qvm qvmVar, View view, Owner owner) {
        super(context);
        this.b = qvmVar;
        this.c = view;
        this.d = owner;
        if (wl5Var != null) {
            nhl nhlVar = f630.a;
            setTag(R.id.androidx_compose_ui_view_composition_context, wl5Var);
        }
        byte b = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        ik20 ik20Var = (ik20) this;
        ia1 ia1Var = new ia1(ik20Var, b);
        WeakHashMap weakHashMap = tj20.a;
        o430.a(this, ia1Var);
        lj20.c(this, this);
        this.e = p41.q;
        this.g = p41.p;
        this.h = p41.o;
        l7l l7lVar = l7l.b;
        this.i = l7lVar;
        this.k = eo1.e();
        byte b2 = 2;
        this.o = new int[2];
        this.p = 0L;
        byte b3 = 1;
        this.s = new qa1(ik20Var, b3);
        this.t = new qa1(ik20Var, b);
        this.v = new int[2];
        this.w = Level.ALL_INT;
        this.x = Level.ALL_INT;
        this.y = new cur();
        bvh bvhVar = new bvh(3);
        bvhVar.p = ik20Var;
        o7l o7lVarC = yhv.c(p45.X(l7lVar, eo1.a, qvmVar), true, ja1.j);
        atq atqVar = new atq();
        atqVar.b = new la1(ik20Var, (byte) 1);
        j1 j1Var = new j1();
        j1 j1Var2 = atqVar.c;
        if (j1Var2 != null) {
            j1Var2.c = null;
        }
        atqVar.c = j1Var;
        j1Var.c = atqVar;
        setOnRequestDisallowInterceptTouchEvent$ui(j1Var);
        o7l o7lVarD = eo1.F(yg8.x(o7lVarC.d(atqVar), new na1(ik20Var, bvhVar, ik20Var)), new ka1(ik20Var, bvhVar, b2)).d(new fl3(new gp(ik20Var, (byte) 7)));
        bvhVar.h0(this.i.d(o7lVarD));
        this.j = new ba1(bvhVar, o7lVarD, b3);
        bvhVar.c0(this.k);
        this.l = new y31(bvhVar, (byte) 1);
        bvhVar.N = new ka1(ik20Var, bvhVar, b);
        bvhVar.O = new la1(ik20Var, (byte) 0);
        bvhVar.g0(new ma1(ik20Var, bvhVar));
        this.A = bvhVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final cro getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            gmg.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return ((a41) this.d).getSnapshotObserver();
    }

    public static zng k(zng zngVar, int i, int i2, int i3, int i4) {
        int i5 = zngVar.a - i;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = zngVar.b - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = zngVar.c - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = zngVar.d - i4;
        return zng.c(i5, i6, i7, i8 >= 0 ? i8 : 0);
    }

    public static int m(int i, int i2, int i3) {
        if (i3 >= 0 || i == i2) {
            return View.MeasureSpec.makeMeasureSpec(ixr.d(i3, i, i2), Pow2.MAX_POW2);
        }
        if (i3 != -2 || i2 == Integer.MAX_VALUE) {
            return (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, Pow2.MAX_POW2);
        }
        return View.MeasureSpec.makeMeasureSpec(i2, Level.ALL_INT);
    }

    @Override // defpackage.x3o
    public final i530 K(i530 i530Var, View view) {
        this.q = new i530(i530Var);
        return l(i530Var);
    }

    @Override // defpackage.sj5
    public final void a() {
        this.g.invoke();
        removeAllViewsInLayout();
    }

    @Override // defpackage.zvm
    public final void b(View view, View view2, int i, int i2) {
        cur curVar = this.y;
        if (i2 == 1) {
            curVar.c = i;
        } else {
            curVar.b = i;
        }
    }

    @Override // defpackage.zvm
    public final void c(View view, int i) {
        cur curVar = this.y;
        if (i == 1) {
            curVar.c = 0;
        } else {
            curVar.b = 0;
        }
    }

    @Override // defpackage.zvm
    public final void d(View view, int i, int i2, int[] iArr, int i3) {
        if (this.c.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            int i4 = i3 == 0 ? 1 : 2;
            vvm vvmVar = this.b.a;
            vvm vvmVarD1 = vvmVar != null ? vvmVar.d1() : null;
            long jA = vvmVarD1 != null ? vvmVarD1.A(i4, jFloatToRawIntBits) : 0L;
            iArr[0] = ln1.K(Float.intBitsToFloat((int) (jA >> 32)));
            iArr[1] = ln1.K(Float.intBitsToFloat((int) (jA & 4294967295L)));
        }
    }

    @Override // defpackage.sj5
    public final void e() {
        View view = this.c;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.g.invoke();
        }
    }

    @Override // defpackage.aro
    public final boolean e0() {
        return isAttachedToWindow();
    }

    @Override // defpackage.sj5
    public final void f() {
        this.h.invoke();
    }

    @Override // defpackage.awm
    public final void g(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.c.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            vvm vvmVar = this.b.a;
            vvm vvmVarD1 = vvmVar != null ? vvmVar.d1() : null;
            long jH0 = vvmVarD1 != null ? vvmVarD1.h0(jFloatToRawIntBits, i6, jFloatToRawIntBits2) : 0L;
            iArr[0] = ln1.K(Float.intBitsToFloat((int) (jH0 >> 32)));
            iArr[1] = ln1.K(Float.intBitsToFloat((int) (jH0 & 4294967295L)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.v;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final j39 getDensity() {
        return this.k;
    }

    public final View getInteropView() {
        return this.c;
    }

    public final bvh getLayoutNode() {
        return this.A;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final l8i getLifecycleOwner() {
        return this.m;
    }

    public final o7l getModifier() {
        return this.i;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        cur curVar = this.y;
        return curVar.c | curVar.b;
    }

    public final Function1<j39, Unit> getOnDensityChanged$ui() {
        return this.l;
    }

    public final Function1<o7l, Unit> getOnModifierChanged$ui() {
        return this.j;
    }

    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.u;
    }

    public final Function0<Unit> getRelease() {
        return this.h;
    }

    public final Function0<Unit> getReset() {
        return this.g;
    }

    public final iqu getSavedStateRegistryOwner() {
        return this.n;
    }

    public final Function0<Unit> getUpdate() {
        return this.e;
    }

    public final View getView() {
        return this.c;
    }

    @Override // defpackage.zvm
    public final void h(View view, int i, int i2, int i3, int i4, int i5) {
        if (this.c.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            vvm vvmVar = this.b.a;
            vvm vvmVarD1 = vvmVar != null ? vvmVar.d1() : null;
            if (vvmVarD1 != null) {
                vvmVarD1.h0(jFloatToRawIntBits, i6, jFloatToRawIntBits2);
            }
        }
    }

    @Override // defpackage.zvm
    public final boolean i(View view, View view2, int i, int i2) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.z) {
            this.A.D();
            return null;
        }
        this.c.postOnAnimation(new x31(this.t, (byte) 1));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.c.isNestedScrollingEnabled();
    }

    public final i530 l(i530 i530Var) {
        f530 f530Var = i530Var.a;
        zng zngVarI = f530Var.i(-1);
        zng zngVar = zng.e;
        if (!zngVarI.equals(zngVar) || !f530Var.j(-9).equals(zngVar) || f530Var.h() != null) {
            smg smgVar = (smg) this.A.G.d;
            if (smgVar.T.o) {
                long jP = szr.P(smgVar.V(0L));
                int i = (int) (jP >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (jP & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jG = szr.t(smgVar).g();
                int i3 = (int) (jG >> 32);
                int i4 = (int) (jG & 4294967295L);
                long j = smgVar.d;
                long jP2 = szr.P(smgVar.V((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i5 = i3 - ((int) (jP2 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (4294967295L & jP2));
                int i7 = i6 >= 0 ? i6 : 0;
                if (i != 0 || i2 != 0 || i5 != 0 || i7 != 0) {
                    return i530Var.a.r(i, i2, i5, i7);
                }
            }
        }
        return i530Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.z) {
            this.A.D();
        } else {
            this.c.postOnAnimation(new x31(this.t, (byte) 1));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().a.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.c.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.c;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.w = i;
        this.x = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.c.isNestedScrollingEnabled()) {
            return false;
        }
        byte b = 0;
        ln1.f0(this.b.c(), null, null, new oa1(b, p2j.D(f * (-1.0f), f2 * (-1.0f)), this, null, z), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.c.isNestedScrollingEnabled()) {
            return false;
        }
        ln1.f0(this.b.c(), null, null, new pa1(this, p2j.D(f * (-1.0f), f2 * (-1.0f)), null, (byte) 0), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Function1 function1 = this.r;
        if (function1 == null) {
            return true;
        }
        function1.invoke(rect != null ? new zis(rect.left, rect.top, rect.right, rect.bottom) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        Function1 function1 = this.u;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(j39 j39Var) {
        if (j39Var != this.k) {
            this.k = j39Var;
            Function1 function1 = this.l;
            if (function1 != null) {
                function1.invoke(j39Var);
            }
        }
    }

    public final void setLifecycleOwner(l8i l8iVar) {
        if (l8iVar != this.m) {
            this.m = l8iVar;
            setTag(R.id.view_tree_lifecycle_owner, l8iVar);
        }
    }

    public final void setModifier(o7l o7lVar) {
        if (o7lVar != this.i) {
            this.i = o7lVar;
            Function1 function1 = this.j;
            if (function1 != null) {
                function1.invoke(o7lVar);
            }
        }
    }

    public final void setOnDensityChanged$ui(Function1<? super j39, Unit> function1) {
        this.l = function1;
    }

    public final void setOnModifierChanged$ui(Function1<? super o7l, Unit> function1) {
        this.j = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(Function1<? super Boolean, Unit> function1) {
        this.u = function1;
    }

    public final void setRelease(Function0<Unit> function0) {
        this.h = function0;
    }

    public final void setReset(Function0<Unit> function0) {
        this.g = function0;
    }

    public final void setSavedStateRegistryOwner(iqu iquVar) {
        if (iquVar != this.n) {
            this.n = iquVar;
            setTag(R.id.view_tree_saved_state_registry_owner, iquVar);
        }
    }

    public final void setUpdate(Function0<Unit> function0) {
        this.e = function0;
        this.f = true;
        this.s.invoke();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
