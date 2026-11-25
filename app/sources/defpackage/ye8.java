package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ye8 extends b2 {
    public final ig5 A;
    public boolean B;
    public final uhl k;
    public Function0 l;
    public Function1 m;
    public Function0 n;
    public boolean o;
    public rs9 p;
    public float q;
    public float r;
    public float s;
    public Float t;
    public VelocityTracker u;
    public final v2y v;
    public final v2y w;
    public final v2y x;
    public final v2y y;
    public final v2y z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye8(Activity activity) {
        super(activity, null);
        activity.getClass();
        this.k = b.d(null, vlf.t);
        this.l = new b97((byte) 24);
        this.m = new xb8((byte) 19);
        this.n = new b97((byte) 24);
        final byte b = 0;
        this.v = myh.b(new Function0(this) { // from class: we8
            public final /* synthetic */ ye8 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                ye8 ye8Var = this.c;
                switch (b2) {
                    case 0:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    case 1:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    case 2:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    default:
                        return Float.valueOf(400.0f * ye8Var.getResources().getDisplayMetrics().density);
                }
            }
        });
        final byte b2 = 1;
        this.w = myh.b(new Function0(this) { // from class: we8
            public final /* synthetic */ ye8 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                ye8 ye8Var = this.c;
                switch (b3) {
                    case 0:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    case 1:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    case 2:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    default:
                        return Float.valueOf(400.0f * ye8Var.getResources().getDisplayMetrics().density);
                }
            }
        });
        final byte b3 = 2;
        this.x = myh.b(new Function0(this) { // from class: we8
            public final /* synthetic */ ye8 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                ye8 ye8Var = this.c;
                switch (b4) {
                    case 0:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    case 1:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    case 2:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    default:
                        return Float.valueOf(400.0f * ye8Var.getResources().getDisplayMetrics().density);
                }
            }
        });
        final byte b4 = 3;
        this.y = myh.b(new Function0(this) { // from class: we8
            public final /* synthetic */ ye8 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                ye8 ye8Var = this.c;
                switch (b5) {
                    case 0:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    case 1:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    case 2:
                        return Float.valueOf(20.0f * ye8Var.getResources().getDisplayMetrics().density);
                    default:
                        return Float.valueOf(400.0f * ye8Var.getResources().getDisplayMetrics().density);
                }
            }
        });
        this.z = myh.b(new zs4(activity, (byte) 3));
        this.A = new ig5(this, (byte) 6);
    }

    private final float getEdgeThreshold() {
        return ((Number) this.v.getValue()).floatValue();
    }

    private final float getMinFlingVelocity() {
        return ((Number) this.y.getValue()).floatValue();
    }

    private final float getPeekWidth() {
        return ((Number) this.x.getValue()).floatValue();
    }

    private final float getSwipeThreshold() {
        return ((Number) this.w.getValue()).floatValue();
    }

    private final int getTouchSlop() {
        return ((Number) this.z.getValue()).intValue();
    }

    public static final void o(ye8 ye8Var) {
        rs9 rs9Var = ye8Var.p;
        if (rs9Var != null) {
            float peekWidth = ye8Var.getPeekWidth() - ye8Var.l(rs9Var, ye8Var.s);
            ye8Var.t = Float.valueOf(peekWidth);
            ye8Var.m.invoke(new zs9(rs9Var, ye8Var.n(rs9Var, ye8Var.s, peekWidth)));
        }
    }

    @Override // defpackage.b2
    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1145806275);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Function2 function2 = (Function2) ((nqw) this.k).getValue();
            if (function2 == null) {
                wceVar.F0(-1685291146);
            } else {
                wceVar.F0(1608203755);
                function2.invoke(wceVar, 0);
            }
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(this, i, (byte) 4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float xVelocity;
        rs9 rs9Var;
        motionEvent.getClass();
        if (((Boolean) this.l.invoke()).booleanValue()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        boolean z2 = false;
        if (motionEvent.getActionMasked() == 0) {
            boolean z3 = ((Boolean) this.n.invoke()).booleanValue() && super.dispatchTouchEvent(motionEvent);
            this.o = z3;
            if (!z3 && ((Boolean) this.n.invoke()).booleanValue()) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                super.dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
            z = this.o;
        } else if (this.o) {
            super.dispatchTouchEvent(motionEvent);
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                this.o = false;
            }
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            int actionMasked = motionEvent.getActionMasked();
            ig5 ig5Var = this.A;
            if (actionMasked == 0) {
                float x = motionEvent.getX();
                if (x <= getEdgeThreshold()) {
                    rs9Var = rs9.Left;
                } else {
                    rs9Var = x >= ((float) getWidth()) - getEdgeThreshold() ? rs9.Right : null;
                }
                this.p = rs9Var;
                this.q = motionEvent.getX();
                this.r = motionEvent.getY();
                this.s = motionEvent.getX();
                this.t = null;
                if (this.p != null) {
                    this.u = VelocityTracker.obtain();
                    postDelayed(ig5Var, 160L);
                }
            }
            rs9 rs9Var2 = this.p;
            if (rs9Var2 == null) {
                return false;
            }
            VelocityTracker velocityTracker = this.u;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 1) {
                Float f = this.t;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    VelocityTracker velocityTracker2 = this.u;
                    if (velocityTracker2 != null) {
                        velocityTracker2.computeCurrentVelocity(1000);
                        int i = xe8.a[rs9Var2.ordinal()];
                        if (i == 1) {
                            xVelocity = velocityTracker2.getXVelocity();
                        } else {
                            if (i != 2) {
                                k530.a();
                                return false;
                            }
                            xVelocity = -velocityTracker2.getXVelocity();
                        }
                        if (xVelocity > getMinFlingVelocity() || (xVelocity >= (-getMinFlingVelocity()) && n(rs9Var2, this.s, fFloatValue) >= 0.5f)) {
                            z2 = true;
                        }
                    }
                }
                m(rs9Var2, z2);
                return true;
            }
            if (actionMasked2 == 2) {
                this.s = motionEvent.getX();
                if (((float) Math.hypot(motionEvent.getX() - this.q, motionEvent.getY() - this.r)) > getTouchSlop()) {
                    removeCallbacks(ig5Var);
                }
                Float f2 = this.t;
                if (f2 != null) {
                    this.m.invoke(new zs9(rs9Var2, n(rs9Var2, motionEvent.getX(), f2.floatValue())));
                    return true;
                }
                if (l(rs9Var2, motionEvent.getX()) - l(rs9Var2, this.q) > getSwipeThreshold()) {
                    this.t = Float.valueOf(0.0f);
                    this.m.invoke(new zs9(rs9Var2, n(rs9Var2, this.s, 0.0f)));
                }
            } else if (actionMasked2 == 3) {
                m(rs9Var2, false);
                return true;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ye8.class.getName();
    }

    public final Function0<Boolean> getHasVisibleOverlayAccessor() {
        return this.n;
    }

    @Override // defpackage.b2
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.B;
    }

    public final Function1<bt9, Unit> getUpdatePosition() {
        return this.m;
    }

    public final float l(rs9 rs9Var, float f) {
        int i = xe8.a[rs9Var.ordinal()];
        if (i == 1) {
            return f;
        }
        if (i == 2) {
            return getWidth() - f;
        }
        k530.a();
        return 0.0f;
    }

    public final void m(rs9 rs9Var, boolean z) {
        removeCallbacks(this.A);
        if (this.t != null) {
            this.m.invoke(z ? new at9(rs9Var) : new ys9(rs9Var));
        }
        this.p = null;
        this.t = null;
        VelocityTracker velocityTracker = this.u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.u = null;
    }

    public final float n(rs9 rs9Var, float f, float f2) {
        return ixr.c((l(rs9Var, f) + f2) / (getWidth() * 0.7f), 0.0f, 1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.A);
        super.onDetachedFromWindow();
    }

    public final void setContent(Function2<? super rk5, ? super Integer, Unit> function2) {
        function2.getClass();
        this.B = true;
        ((nqw) this.k).setValue(function2);
        if (isAttachedToWindow()) {
            d();
        }
    }

    public final void setDrawerOpenAccessor(Function0<Boolean> function0) {
        function0.getClass();
        this.l = function0;
    }

    public final void setHasVisibleOverlayAccessor(Function0<Boolean> function0) {
        function0.getClass();
        this.n = function0;
    }

    public final void setUpdatePosition(Function1<? super bt9, Unit> function1) {
        function1.getClass();
        this.m = function1;
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
