package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bwq extends b2 {
    public bi1 A;
    public final uhl B;
    public boolean C;
    public final int[] D;
    public Function0 k;
    public fwq l;
    public String m;
    public final View n;
    public final boolean o;
    public final ir5 p;
    public final WindowManager q;
    public final WindowManager.LayoutParams r;
    public ewq s;
    public huh t;
    public final uhl u;
    public final uhl v;
    public qug w;
    public final k49 x;
    public final Rect y;
    public final vqw z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwq(Function0 function0, fwq fwqVar, String str, View view, j39 j39Var, ewq ewqVar, UUID uuid, boolean z) {
        super(view.getContext(), null);
        int i = Build.VERSION.SDK_INT;
        ir5 dwqVar = i >= 30 ? new dwq() : i >= 29 ? new cwq() : new ir5();
        this.k = function0;
        this.l = fwqVar;
        this.m = str;
        this.n = view;
        this.o = z;
        this.p = dwqVar;
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        this.q = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        fwq fwqVar2 = this.l;
        boolean zC = o81.c(view);
        boolean z2 = fwqVar2.b;
        int i2 = fwqVar2.a;
        if (z2 && zC) {
            i2 |= 8192;
        } else if (z2 && !zC) {
            i2 &= -8193;
        }
        layoutParams.flags = i2;
        layoutParams.type = this.l.f;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.r = layoutParams;
        this.s = ewqVar;
        this.t = huh.Ltr;
        vlf vlfVar = vlf.t;
        this.u = b.d(null, vlfVar);
        this.v = b.d(null, vlfVar);
        this.x = pqw.b(new dni(this, (byte) 22));
        this.y = new Rect();
        this.z = new vqw(new k81(this, (byte) 2));
        setId(android.R.id.content);
        setTag(R.id.view_tree_lifecycle_owner, jiz.c(view));
        setTag(R.id.view_tree_view_model_store_owner, gr00.b(view));
        setTag(R.id.view_tree_saved_state_registry_owner, go00.b(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(j39Var.x0(8.0f));
        setOutlineProvider(new x13((byte) 2));
        this.B = b.d(jh5.a, vlfVar);
        this.D = new int[2];
    }

    private final Function2<rk5, Integer, Unit> getContent() {
        return (Function2) ((nqw) this.B).getValue();
    }

    private final qug getDisplayBounds() {
        int i = this.l.a & 512;
        View view = this.n;
        Rect rect = this.y;
        ir5 ir5Var = this.p;
        if (i == 0) {
            ir5Var.getClass();
            view.getWindowVisibleDisplayFrame(rect);
        } else {
            ir5Var.f(rect, view);
        }
        return new qug(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final guh getParentLayoutCoordinates() {
        return (guh) ((nqw) this.v).getValue();
    }

    private final void setContent(Function2<? super rk5, ? super Integer, Unit> function2) {
        ((nqw) this.B).setValue(function2);
    }

    private final void setParentLayoutCoordinates(guh guhVar) {
        ((nqw) this.v).setValue(guhVar);
    }

    @Override // defpackage.b2
    public final void a(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-857613600);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            getContent().invoke(wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a2(this, i, (byte) 8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.l.c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                Function0 function0 = this.k;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.b2
    public final void g(int i, int i2, int i3, int i4, boolean z) {
        super.g(i, i2, i3, i4, z);
        this.l.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.r;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.p.getClass();
        this.q.updateViewLayout(this, layoutParams);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.x.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.r;
    }

    public final huh getParentLayoutDirection() {
        return this.t;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final uug m40getPopupContentSizebOM6tXw() {
        return (uug) ((nqw) this.u).getValue();
    }

    public final ewq getPositionProvider() {
        return this.s;
    }

    @Override // defpackage.b2
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.C;
    }

    public final String getTestTag() {
        return this.m;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // defpackage.b2
    public final void h(int i, int i2) {
        this.l.getClass();
        qug displayBounds = getDisplayBounds();
        super.h(View.MeasureSpec.makeMeasureSpec(displayBounds.g(), Level.ALL_INT), View.MeasureSpec.makeMeasureSpec(displayBounds.b(), Level.ALL_INT));
    }

    public final void m(wl5 wl5Var, Function2 function2) {
        setParentCompositionContext(wl5Var);
        setContent(function2);
        this.C = true;
    }

    public final void n(Function0 function0, fwq fwqVar, String str, huh huhVar) {
        this.k = function0;
        this.m = str;
        if (!Intrinsics.f(this.l, fwqVar)) {
            fwqVar.getClass();
            this.l = fwqVar;
            boolean zC = o81.c(this.n);
            boolean z = fwqVar.b;
            int i = fwqVar.a;
            if (z && zC) {
                i |= 8192;
            } else if (z && !zC) {
                i &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.r;
            layoutParams.flags = i;
            this.p.getClass();
            this.q.updateViewLayout(this, layoutParams);
        }
        int i2 = zvq.a[huhVar.ordinal()];
        int i3 = 1;
        if (i2 == 1) {
            i3 = 0;
        } else if (i2 != 2) {
            k530.a();
            return;
        }
        super.setLayoutDirection(i3);
    }

    public final void o() {
        guh parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.h()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jG = parentLayoutCoordinates.g();
            long jO = this.o ? parentLayoutCoordinates.O(0L) : parentLayoutCoordinates.C(0L);
            long jRound = (((long) Math.round(Float.intBitsToFloat((int) (jO >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (jO & 4294967295L)))) & 4294967295L);
            int i = (int) (jRound >> 32);
            int i2 = (int) (jRound & 4294967295L);
            qug qugVar = new qug(i, i2, ((int) (jG >> 32)) + i, ((int) (jG & 4294967295L)) + i2);
            if (qugVar.equals(this.w)) {
                return;
            }
            this.w = qugVar;
            q();
        }
    }

    @Override // defpackage.b2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.z.e();
        if (!this.l.c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        bi1 bi1Var = this.A;
        if (bi1Var == null) {
            bi1 bi1Var2 = new bi1(this.k, (byte) 0);
            this.A = bi1Var2;
            bi1Var = bi1Var2;
        }
        w7.u(this, bi1Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vqw vqwVar = this.z;
        o6s o6sVar = vqwVar.h;
        if (o6sVar != null) {
            o6sVar.d();
        }
        vqwVar.a();
        if (Build.VERSION.SDK_INT >= 33) {
            w7.v(this, this.A);
        }
        this.A = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.l.d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            Function0 function0 = this.k;
            if (function0 != null) {
                function0.invoke();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            Function0 function1 = this.k;
            if (function1 != null) {
                function1.invoke();
            }
        }
        return true;
    }

    public final void p(guh guhVar) {
        setParentLayoutCoordinates(guhVar);
        o();
    }

    public final void q() {
        uug uugVarM40getPopupContentSizebOM6tXw;
        qug qugVar = this.w;
        if (qugVar == null || (uugVarM40getPopupContentSizebOM6tXw = m40getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long j = uugVarM40getPopupContentSizebOM6tXw.a;
        qug displayBounds = getDisplayBounds();
        long jB = (((long) displayBounds.b()) & 4294967295L) | (((long) displayBounds.g()) << 32);
        dls dlsVar = new dls();
        dlsVar.b = 0L;
        this.z.d(this, zoa.K, new awq(dlsVar, this, qugVar, jB, j));
        long j2 = dlsVar.b;
        WindowManager.LayoutParams layoutParams = this.r;
        layoutParams.x = (int) (j2 >> 32);
        layoutParams.y = (int) (j2 & 4294967295L);
        boolean z = this.l.e;
        ir5 ir5Var = this.p;
        if (z) {
            ir5Var.q(this, (int) (jB >> 32), (int) (jB & 4294967295L));
        }
        ir5Var.getClass();
        this.q.updateViewLayout(this, layoutParams);
    }

    public final void setParentLayoutDirection(huh huhVar) {
        this.t = huhVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m41setPopupContentSizefhxjrPA(uug uugVar) {
        ((nqw) this.u).setValue(uugVar);
    }

    public final void setPositionProvider(ewq ewqVar) {
        this.s = ewqVar;
    }

    public final void setTestTag(String str) {
        this.m = str;
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public b2 getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }
}
