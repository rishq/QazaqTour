package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.node.Owner;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class b2 extends ViewGroup {
    public WeakReference b;
    public IBinder c;
    public qa30 d;
    public wl5 e;
    public mk5 f;
    public Function0 g;
    public boolean h;
    public boolean i;
    public boolean j;

    public b2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        czd czdVar = new czd(this, (byte) 1);
        addOnAttachStateChangeListener(czdVar);
        vj20 vj20Var = new vj20(this);
        o41.F(this).a.add(vj20Var);
        this.g = new xc4(this, czdVar, vj20Var, (byte) 3);
    }

    private final void setParentContext(wl5 wl5Var) {
        if (this.e != wl5Var) {
            this.e = wl5Var;
            if (wl5Var != null) {
                this.b = null;
            }
            qa30 qa30Var = this.d;
            if (qa30Var != null) {
                qa30Var.dispose();
                this.d = null;
                if (isAttachedToWindow()) {
                    f();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.c != iBinder) {
            this.c = iBinder;
            this.b = null;
        }
    }

    public abstract void a(rk5 rk5Var, int i);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.f == null) {
                a41 a41Var = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof a41) {
                        a41Var = (a41) childAt;
                    }
                }
                if (a41Var != null) {
                    a41Var.setComposeViewContext(k(nw4.t(this), a41Var.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                f();
            }
        }
    }

    public final void c() {
        if (this.i) {
            return;
        }
        i1f.u("Cannot add views to ", getClass().getSimpleName(), "; only Compose content is supported");
    }

    public final void d() {
        mk5 mk5Var;
        View viewO;
        if (this.e == null && !isAttachedToWindow() && ((mk5Var = this.f) == null || (viewO = mk5Var.o()) == null || !viewO.isAttachedToWindow())) {
            k530.f("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        } else {
            f();
        }
    }

    public final void e() {
        View childAt = getChildAt(0);
        a41 a41Var = childAt instanceof a41 ? (a41) childAt : null;
        if (a41Var != null && a41Var.h2) {
            a41Var.getComposeViewContext().c();
            a41Var.h2 = false;
        }
        qa30 qa30Var = this.d;
        if (qa30Var != null) {
            qa30Var.dispose();
        }
        this.d = null;
        requestLayout();
    }

    public final void f() {
        if (this.d == null) {
            byte b = 0;
            try {
                this.i = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    mk5 mk5VarI = this.f;
                    if (mk5VarI == null) {
                        mk5VarI = i();
                    }
                    this.d = ua30.a(this, mk5VarI, new gh5(true, 1003123809, new a2(this, b)));
                    Unit unit = Unit.a;
                    Trace.endSection();
                    this.i = false;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                this.i = false;
                throw th2;
            }
        }
    }

    public void g(int i, int i2, int i3, int i4, boolean z) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m20getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        tn2 tn2Var = tag instanceof tn2 ? (tn2) tag : null;
        if (tn2Var != null) {
            return tn2Var.b();
        }
        return 1;
    }

    public final mk5 getComposeViewContext$ui() {
        return this.f;
    }

    public final boolean getHasComposition() {
        return this.d != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.h;
    }

    public void h(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public final mk5 i() {
        mk5 composeViewContext;
        ol20 ol20VarQ;
        if (getChildCount() == 0) {
            composeViewContext = null;
        } else {
            View childAt = getChildAt(0);
            a41 a41Var = childAt instanceof a41 ? (a41) childAt : null;
            if (a41Var != null) {
                composeViewContext = a41Var.getComposeViewContext();
            } else {
                composeViewContext = null;
            }
        }
        View viewT = nw4.t(this);
        mk5 mk5VarV = nw4.v(viewT);
        if (mk5VarV != null) {
            return k(viewT, mk5VarV);
        }
        wl5 wl5VarJ = j();
        l8i l8iVarC = jiz.c(viewT);
        if (l8iVarC == null) {
            l8iVarC = composeViewContext != null ? composeViewContext.l() : null;
            if (l8iVarC == null) {
                k530.f("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        l8i l8iVar = l8iVarC;
        iqu iquVarB = go00.b(viewT);
        if (iquVarB == null) {
            iquVarB = composeViewContext != null ? composeViewContext.m() : null;
            if (iquVarB == null) {
                k530.f("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        iqu iquVar = iquVarB;
        ol20 ol20VarB = gr00.b(viewT);
        if (ol20VarB == null) {
            ol20VarQ = composeViewContext != null ? composeViewContext.q() : null;
        } else {
            ol20VarQ = ol20VarB;
        }
        mk5 mk5Var = new mk5(viewT, wl5VarJ, l8iVar, iquVar, ol20VarQ);
        nw4.B(viewT, mk5Var);
        return mk5Var;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.j || super.isTransitionGroup();
    }

    public final wl5 j() {
        m6s m6sVar;
        CoroutineContext coroutineContext;
        yrp yrpVar;
        byte b;
        wl5 wl5VarA = this.e;
        if (wl5VarA == null) {
            wl5VarA = f630.a(this);
            if (wl5VarA == null) {
                Object parent = getParent();
                while (wl5VarA == null && (parent instanceof View)) {
                    View view = (View) parent;
                    wl5VarA = f630.a(view);
                    parent = gfj.c0(view);
                }
            }
            boolean z = false;
            if (wl5VarA != null) {
                wl5 wl5Var = (!(wl5VarA instanceof m6s) || ((j6s) ((m6s) wl5VarA).u.getValue()).compareTo(j6s.ShuttingDown) > 0) ? wl5VarA : null;
                if (wl5Var != null) {
                    this.b = new WeakReference(wl5Var);
                }
            } else {
                wl5VarA = null;
            }
            if (wl5VarA == null) {
                WeakReference weakReference = this.b;
                if (weakReference == null || (wl5VarA = (wl5) weakReference.get()) == null || ((wl5VarA instanceof m6s) && ((j6s) ((m6s) wl5VarA).u.getValue()).compareTo(j6s.ShuttingDown) <= 0)) {
                    wl5VarA = null;
                }
                if (wl5VarA == null) {
                    if (!isAttachedToWindow()) {
                        gmg.b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    View view2 = this;
                    Object parent2 = gfj.c0(this);
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    wl5 wl5VarA2 = f630.a(view2);
                    if (wl5VarA2 == null) {
                        ((a630) b630.a.get()).getClass();
                        CoroutineContext coroutineContext2 = h.b;
                        zk6 zk6Var = e.m1;
                        coroutineContext2.getClass();
                        zk6Var.getClass();
                        v2y v2yVar = aa1.l;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            coroutineContext = (CoroutineContext) aa1.l.getValue();
                        } else {
                            coroutineContext = (CoroutineContext) aa1.m.get();
                            if (coroutineContext == null) {
                                k530.f("no AndroidUiDispatcher for this thread");
                                return null;
                            }
                        }
                        CoroutineContext coroutineContextPlus = coroutineContext.plus(coroutineContext2);
                        lal lalVar = (lal) coroutineContextPlus.get(vlf.n);
                        if (lalVar != null) {
                            yrpVar = new yrp(lalVar);
                            oh9 oh9Var = yrpVar.c;
                            synchronized (oh9Var.c) {
                                oh9Var.a = false;
                                Unit unit = Unit.a;
                            }
                        } else {
                            yrpVar = null;
                        }
                        els elsVar = new els();
                        CoroutineContext ablVar = (zal) coroutineContextPlus.get(ofj.t);
                        if (ablVar == null) {
                            ablVar = new abl(view2.getContext().getApplicationContext());
                            elsVar.b = ablVar;
                        }
                        if (yrpVar != null) {
                            coroutineContext2 = yrpVar;
                        }
                        CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(coroutineContext2).plus(ablVar);
                        m6sVar = new m6s(coroutineContextPlus2);
                        synchronized (m6sVar.c) {
                            b = 1;
                            m6sVar.t = true;
                            Unit unit2 = Unit.a;
                        }
                        mj6 mj6VarJ = al6.J(coroutineContextPlus2);
                        l8i l8iVarC = jiz.c(view2);
                        m7i lifecycle = l8iVarC != null ? l8iVarC.getLifecycle() : null;
                        if (lifecycle == null) {
                            gmg.c("ViewTreeLifecycleOwner not found from " + view2);
                            lr6.f();
                            return null;
                        }
                        view2.addOnAttachStateChangeListener(new wj20(b, view2, m6sVar));
                        lifecycle.a(new d630(mj6VarJ, yrpVar, m6sVar, elsVar));
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, m6sVar);
                        z0f z0fVar = z0f.b;
                        Handler handler = view2.getHandler();
                        int i = aif.a;
                        view2.addOnAttachStateChangeListener(new czd(ln1.f0(z0fVar, new zhf(handler, "windowRecomposer cleanup", false).e, null, new ocz(m6sVar, view2, z ? 1 : 0, (byte) 5), 2), (byte) 3));
                    } else {
                        if (!(wl5VarA2 instanceof m6s)) {
                            k530.f("root viewTreeParentCompositionContext is not a Recomposer");
                            return null;
                        }
                        m6sVar = (m6s) wl5VarA2;
                    }
                    m6s m6sVar2 = ((j6s) m6sVar.u.getValue()).compareTo(j6s.ShuttingDown) > 0 ? m6sVar : null;
                    if (m6sVar2 != null) {
                        this.b = new WeakReference(m6sVar2);
                    }
                    return m6sVar;
                }
            }
        }
        return wl5VarA;
    }

    public final mk5 k(View view, mk5 mk5Var) {
        wl5 wl5VarJ = j();
        l8i l8iVarC = jiz.c(view);
        ol20 ol20VarB = gr00.b(view);
        iqu iquVarB = go00.b(view);
        if (wl5VarJ == mk5Var.h() && l8iVarC == mk5Var.l() && ol20VarB == mk5Var.q() && iquVarB == mk5Var.m()) {
            return mk5Var;
        }
        if (wl5VarJ.k() != mk5Var.h().k()) {
            e();
        }
        if (l8iVarC == null) {
            l8iVarC = mk5Var.l();
        }
        l8i l8iVar = l8iVarC;
        if (iquVarB == null) {
            iquVarB = mk5Var.m();
        }
        mk5 mk5VarB = mk5Var.b(view, wl5VarJ, l8iVar, iquVarB, ol20VarB);
        nw4.B(view, mk5VarB);
        return mk5VarB;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        nhl nhlVar = f630.a;
        Object objC0 = gfj.c0(this);
        View view = this;
        while (objC0 instanceof View) {
            View view2 = (View) objC0;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            objC0 = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new z1(this, (byte) 0));
        } else {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g(i, i2, i3, i4, z);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        f();
        h(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m21setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(R.id.auto_clear_focus_behavior_tag, tn2.a(i));
    }

    public final void setComposeViewContext$ui(mk5 mk5Var) {
        if (this.f != mk5Var) {
            if (mk5Var == null) {
                e();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                a41 a41Var = childAt instanceof a41 ? (a41) childAt : null;
                if (a41Var != null) {
                    if (a41Var.getCoroutineContext() != mk5Var.h().k()) {
                        e();
                    }
                    a41Var.setComposeViewContext(mk5Var);
                }
            }
            this.f = mk5Var;
        }
    }

    public final void setParentCompositionContext(wl5 wl5Var) {
        setParentContext(wl5Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.h = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((a41) ((Owner) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.j = true;
    }

    public final void setViewCompositionStrategy(xj20 xj20Var) {
        Function0 function0 = this.g;
        if (function0 != null) {
            function0.invoke();
        }
        this.g = xj20Var.v(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        c();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        c();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        c();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, i, layoutParams);
    }

    public static /* synthetic */ void getComposeViewContext$ui$annotations() {
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
