package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.StrictMode;
import android.os.Trace;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.runtime.b;
import androidx.compose.ui.node.Owner;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a41 extends ViewGroup implements Owner, wvt, ho8, uco, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, dmd {
    public static Class l2;
    public static Method m2;
    public static Method n2;
    public static final ygl o2 = new ygl();
    public static n p2;
    public static Method q2;
    public final g41 A;
    public final float[] A1;
    public x41 B;
    public final float[] B1;
    public final l21 C;
    public final float[] C1;
    public final k61 D;
    public long D1;
    public final fw2 E;
    public boolean E1;
    public final ygl F;
    public long F1;
    public ygl G;
    public final uhl G1;
    public boolean H;
    public final k49 H1;
    public boolean I;
    public Function1 I1;
    public final cbl J;
    public mmy J1;
    public final xs3 K;
    public jmy K1;
    public final uhl L;
    public final AtomicReference L1;
    public final k49 M;
    public ou8 M1;
    public final t21 N;
    public final zpd N1;
    public final x21 O;
    public final uhl O1;
    public boolean P;
    public final uhl P1;
    public final i31 Q;
    public final kif Q1;
    public final h31 R;
    public final qng R1;
    public final cro S;
    public final u7l S1;
    public boolean T;
    public final w91 T1;
    public za1 U;
    public MotionEvent U1;
    public b96 V;
    public long V1;
    public boolean W;
    public final k930 W1;
    public final ygl X1;
    public float Y1;
    public float Z1;
    public final v31 a2;
    public final uhl b;
    public final j31 b2;
    public long c;
    public boolean c2;
    public final boolean d;
    public final zj3 d2;
    public bjg e;
    public final u31 e2;
    public final dvh f;
    public final sv3 f2;
    public s8i g;
    public boolean g2;
    public t8i h;
    public boolean h2;
    public rct i;
    public final c78 i1;
    public final sb6 i2;
    public final x42 j;
    public View j2;
    public final j31 k;
    public final s31 k2;
    public final uhl l;
    public final View m;
    public final omd n;
    public CoroutineContext o;
    public final p51 p;
    public final i2i q;
    public final uhl r;
    public final k49 s;
    public final n74 t;
    public final ha1 u;
    public final cog v;
    public final bvh w;
    public final jgl x;
    public final bjs y;
    public long y1;
    public final fiv z;
    public final int[] z1;

    public a41(Context context, mk5 mk5Var) {
        super(context);
        vlf vlfVar = vlf.t;
        this.b = b.d(mk5Var, vlfVar);
        this.c = 9205357640488583168L;
        byte b = 1;
        this.d = true;
        this.f = mk5Var.n();
        this.i = ss4.k;
        this.j = new x42();
        byte b2 = 0;
        this.k = new j31(this, b2);
        this.l = b.d(cn3.g(context), ofj.w);
        this.n = new omd(this, this);
        this.o = mk5Var.h().k();
        this.p = new p51();
        this.q = new i2i();
        this.r = b.d(Boolean.FALSE, vlfVar);
        this.s = pqw.b(new p31(this, b2));
        this.t = mk5Var.e();
        this.u = mk5Var.p();
        this.v = new cog();
        bvh bvhVar = new bvh(3);
        bvhVar.g0(yvt.c);
        bvhVar.c0(getDensity());
        bvhVar.i0(getViewConfiguration());
        bvhVar.h0(new w31(this).d(((omd) getFocusOwner()).e).d(getDragAndDropManager().a()));
        this.w = bvhVar;
        jgl jglVar = lug.a;
        this.x = new jgl();
        m8getLayoutNodes();
        this.y = new bjs(this);
        this.z = new fiv(getRoot(), new haa(), m8getLayoutNodes());
        g41 g41Var = new g41(this);
        this.A = g41Var;
        this.B = new x41(this, new ha(this));
        this.C = mk5Var.d();
        this.D = oie.o(this);
        this.E = new fw2();
        this.F = new ygl();
        this.J = new cbl();
        bvh root = getRoot();
        xs3 xs3Var = new xs3();
        xs3Var.c = root;
        xs3Var.d = new wuf((smg) root.G.d);
        xs3Var.e = new c6j((byte) 9);
        xs3Var.f = new bvf();
        this.K = xs3Var;
        this.L = b.d(new Configuration(context.getResources().getConfiguration()), vlfVar);
        this.M = pqw.b(new p31(this, b));
        this.N = new t21(this, getAutofillTree());
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw u.y("Autofill service could not be located.");
        }
        this.O = new x21(new ymg((Object) autofillManager, (byte) 14), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.Q = mk5Var.g();
        this.R = mk5Var.f();
        this.S = new cro(new y31(this, b2));
        this.i1 = new c78(getRoot());
        this.y1 = 9223372034707292159L;
        this.z1 = new int[]{0, 0};
        float[] fArrA = hmk.a();
        this.A1 = fArrA;
        this.B1 = hmk.a();
        this.C1 = hmk.a();
        this.D1 = -1L;
        this.F1 = 9187343241974906880L;
        this.G1 = b.d(null, vlfVar);
        this.H1 = pqw.b(new u31(this, b));
        this.L1 = new AtomicReference(null);
        this.N1 = mk5Var.j();
        this.O1 = mk5Var.i();
        huh huhVarE = bmd.e(context.getResources().getConfiguration().getLayoutDirection());
        this.P1 = b.d(huhVarE == null ? huh.Ltr : huhVarE, vlfVar);
        this.Q1 = mk5Var.k();
        this.R1 = new qng(isInTouchMode() ? 1 : 2);
        u7l u7lVar = new u7l();
        new cil(new jz2[16]);
        new cil(new jq6[16]);
        new cil(new bvh[16]);
        new cil(new jq6[16]);
        this.S1 = u7lVar;
        w91 w91Var = new w91();
        new g7(new v91(w91Var, b2));
        noy noyVar = noy.Shown;
        this.T1 = w91Var;
        this.W1 = new k930((byte) 25);
        this.X1 = new ygl();
        this.a2 = new v31(this, b2);
        this.b2 = new j31(this, b);
        this.d2 = new zj3(context, new r31(this, b2));
        this.e2 = new u31(this, b2);
        int i = Build.VERSION.SDK_INT;
        this.f2 = i < 29 ? new lng(fArrA) : new tv3();
        addOnAttachStateChangeListener(this.B);
        setWillNotDraw(false);
        setFocusable(true);
        n41.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        tj20.o(this, g41Var);
        setOnDragListener(getDragAndDropManager());
        getRoot().c(this);
        if (i >= 29) {
            i41.a.a(this);
        }
        if (n()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.m = view;
            addView(view, -1);
        }
        this.i2 = i >= 31 ? new sb6((byte) 3) : null;
        this.k2 = new s31(this);
    }

    public static void f(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof a41) {
                ((a41) childAt).w();
            } else if (childAt instanceof ViewGroup) {
                f((ViewGroup) childAt);
            }
        }
    }

    public static long g(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            k610 k610Var = l610.c;
            return size;
        }
        if (mode == 0) {
            k610 k610Var2 = l610.c;
            return 2147483647L;
        }
        if (mode != 1073741824) {
            ea20.q();
            return 0L;
        }
        long j = size;
        k610 k610Var3 = l610.c;
        return j | (j << 32);
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    private final mmy getLegacyTextInputServiceAndroid() {
        mmy mmyVar = this.J1;
        if (mmyVar != null) {
            return mmyVar;
        }
        mmy mmyVar2 = new mmy(getView(), this);
        this.J1 = mmyVar2;
        return mmyVar2;
    }

    private final mk5 get_composeViewContext() {
        return (mk5) ((nqw) this.b).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n31 get_viewTreeOwners() {
        fbu.u(((nqw) this.G1).getValue());
        return null;
    }

    public static View i(View view, int i) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (Intrinsics.f(declaredMethod.invoke(view, null), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewI = i(viewGroup.getChildAt(i2), i);
                    if (viewI != null) {
                        return viewI;
                    }
                }
            }
        }
        return null;
    }

    public static void l(bvh bvhVar) {
        bvhVar.E();
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            l((bvh) objArr[i2]);
        }
    }

    public static boolean n() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean o(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !dbl.a.a(motionEvent, i));
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        ((nqw) this.r).setValue(Boolean.valueOf(z));
    }

    private void setDensity(j39 j39Var) {
        ((nqw) this.l).setValue(j39Var);
    }

    private void setFontFamilyResolver(fqd fqdVar) {
        this.O1.setValue(fqdVar);
    }

    private void setLayoutDirection(huh huhVar) {
        ((nqw) this.P1).setValue(huhVar);
    }

    private final void set_composeViewContext(mk5 mk5Var) {
        ((nqw) this.b).setValue(mk5Var);
    }

    private final void set_viewTreeOwners(n31 n31Var) {
        ((nqw) this.G1).setValue(n31Var);
    }

    public final void A() {
        g41 g41Var = this.A;
        g41Var.y = true;
        Handler handler = g41Var.e.getHandler();
        if (g41Var.v() && !g41Var.J && handler != null) {
            g41Var.J = true;
            handler.post(g41Var.L);
        }
        this.B.i();
    }

    public final void B() {
        if (this.E1) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.D1) {
            this.D1 = jCurrentAnimationTimeMillis;
            sv3 sv3Var = this.f2;
            float[] fArr = this.B1;
            sv3Var.b(this, fArr);
            j740.I(fArr, this.C1);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.z1;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.F1 = (((long) Float.floatToRawIntBits(f - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - iArr[1])) & 4294967295L);
        }
    }

    public final void C(MotionEvent motionEvent) {
        this.D1 = AnimationUtils.currentAnimationTimeMillis();
        sv3 sv3Var = this.f2;
        float[] fArr = this.B1;
        sv3Var.b(this, fArr);
        j740.I(fArr, this.C1);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long jB = hmk.b((((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jB >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jB & 4294967295L));
        this.F1 = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    public final boolean D() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void E(bvh bvhVar) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (bvhVar != null) {
            while (bvhVar != null && bvhVar.s() == zuh.InMeasureBlock) {
                if (!this.W) {
                    bvh bvhVarW = bvhVar.w();
                    if (bvhVarW == null) {
                        break;
                    }
                    long j = ((smg) bvhVarW.G.d).e;
                    if (b96.f(j) && b96.e(j)) {
                        break;
                    }
                }
                bvhVar = bvhVar.w();
            }
            if (bvhVar == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long F(long j) {
        B();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.F1 >> 32));
        return hmk.b((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.F1 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.C1);
    }

    public final int G(MotionEvent motionEvent) {
        Object obj;
        if (this.g2) {
            this.g2 = false;
            i2i i2iVarR = getComposeViewContext().r();
            int metaState = motionEvent.getMetaState();
            i2iVarR.getClass();
            i2i.d(metaState);
        }
        cbl cblVar = this.J;
        s39 s39VarC = cblVar.c(this, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        xs3 xs3Var = this.K;
        if (s39VarC == null) {
            if (!xs3Var.b) {
                ((qjj) ((c6j) xs3Var.e).c).a();
                ((wuf) xs3Var.d).c();
            }
            return 0;
        }
        ArrayList arrayList = (ArrayList) s39VarC.c;
        int size = arrayList.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i = size - 1;
            obj = arrayList.get(size);
            if (((usq) obj).e && (actionMasked == 0 || actionMasked == 5)) {
                break;
            }
            if (i < 0) {
                obj = null;
                break;
            }
            size = i;
        }
        usq usqVar = (usq) obj;
        if (usqVar != null) {
            this.c = usqVar.d;
        }
        int iF = xs3Var.f(s39VarC, this, p(motionEvent));
        s39VarC.d = null;
        if ((actionMasked != 0 && actionMasked != 5) || (iF & 1) != 0) {
            return iF;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        cblVar.c.delete(pointerId);
        cblVar.b.delete(pointerId);
        return iF;
    }

    public final void H(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || i4 < actionIndex) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            float f = pointerCoords.x;
            long jS = s((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jS >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jS & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        s39 s39VarC = this.J.c(this, motionEventObtain);
        s39VarC.getClass();
        this.K.f(s39VarC, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final vo6 I(Function2 function2, yk6 yk6Var) {
        z31 z31Var;
        if (yk6Var instanceof z31) {
            z31Var = (z31) yk6Var;
            int i = z31Var.j;
            if ((i & Level.ALL_INT) != 0) {
                z31Var.j = i - Level.ALL_INT;
            } else {
                z31Var = new z31(this, yk6Var);
            }
        } else {
            z31Var = new z31(this, yk6Var);
        }
        Object obj = z31Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z31Var.j;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            r31 r31Var = new r31(this, b);
            z31Var.j = 1;
            if (al6.a0(new yz0(r31Var, this.L1, function2, null, (byte) 27), z31Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    public final void J(Configuration configuration) {
        uhl uhlVar;
        Configuration configuration2 = getConfiguration();
        if (Intrinsics.f(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(cn3.g(getContext()));
        }
        if ((configuration2.diff(configuration) & (-1342235264)) == 0 || (uhlVar = this.q.b) == null) {
            return;
        }
        ((nqw) uhlVar).setValue(iym.s(this));
    }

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
    public final void K() {
        int[] iArr = this.z1;
        getLocationOnScreen(iArr);
        long j = this.y1;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        boolean z = false;
        z = false;
        z = false;
        int i3 = iArr[0];
        if (i != i3 || i2 != iArr[1] || this.D1 < 0) {
            this.y1 = (4294967295L & ((long) iArr[1])) | (((long) i3) << 32);
            if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
                cil cilVarA = getRoot().A();
                Object[] objArr = cilVarA.b;
                int i4 = cilVarA.d;
                for (int i5 = 0; i5 < i4; i5++) {
                    ((bvh) objArr[i5]).H.p.f1();
                }
                z = true;
            }
        }
        B();
        View rootView = this.j2;
        if (rootView == null) {
            rootView = getRootView();
            this.j2 = rootView;
        }
        getRectManager().n(this.y1, szr.P(this.F1), rootView.getWidth(), this.B1, rootView.getHeight());
        this.i1.e(z);
        getRectManager().a();
    }

    public final void L(float f) {
        if (n()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.Y1) || f > this.Y1) {
                    this.Y1 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.Z1) || f < this.Z1) {
                    this.Z1 = f;
                }
            }
        }
    }

    @Override // defpackage.dmd
    public final void a(gnd gndVar, gnd gndVar2) {
        xs2 xs2Var;
        boolean z;
        xs2 xs2Var2;
        boolean z2;
        if (gndVar != null) {
            gnd gndVar3 = gndVar;
            if (!gndVar3.b.o) {
                gmg.b("visitAncestors called on an unattached node");
            }
            n7l n7lVar = gndVar3.b;
            bvh bvhVarY0 = ln1.y0(gndVar);
            ohl ohlVar = null;
            ArrayList arrayList = null;
            while (bvhVarY0 != null) {
                if ((((n7l) bvhVarY0.G.g).e & 2097152) != 0) {
                    while (n7lVar != null) {
                        if ((n7lVar.d & 2097152) != 0) {
                            n7l n7lVarT0 = n7lVar;
                            cil cilVar = null;
                            while (n7lVarT0 != null) {
                                if (n7lVarT0 instanceof jjg) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(n7lVarT0);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (n7lVarT0.d & 2097152) != 0 && (n7lVarT0 instanceof du8)) {
                                    int i = 0;
                                    for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                        if ((n7lVar2.d & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                n7lVarT0 = n7lVar2;
                                            } else {
                                                if (cilVar == null) {
                                                    cilVar = new cil(new n7l[16]);
                                                }
                                                if (n7lVarT0 != null) {
                                                    cilVar.c(n7lVarT0);
                                                    n7lVarT0 = null;
                                                }
                                                cilVar.c(n7lVar2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                n7lVarT0 = ln1.t0(cilVar);
                            }
                        }
                        n7lVar = n7lVar.f;
                    }
                }
                bvhVarY0 = bvhVarY0.w();
                n7lVar = (bvhVarY0 == null || (xs2Var2 = bvhVarY0.G) == null) ? null : (h9y) xs2Var2.f;
            }
            if (arrayList == null) {
                return;
            }
            if (gndVar2 != null) {
                if (!gndVar2.b.o) {
                    gmg.b("visitAncestors called on an unattached node");
                }
                n7l n7lVar3 = gndVar2.b;
                bvh bvhVarY1 = ln1.y0(gndVar2);
                ohl ohlVar2 = null;
                while (bvhVarY1 != null) {
                    if ((((n7l) bvhVarY1.G.g).e & 2097152) != 0) {
                        while (n7lVar3 != null) {
                            if ((n7lVar3.d & 2097152) != 0) {
                                n7l n7lVarT1 = n7lVar3;
                                cil cilVar2 = null;
                                while (n7lVarT1 != null) {
                                    if (n7lVarT1 instanceof jjg) {
                                        if (ohlVar2 == null) {
                                            ohl ohlVar3 = kuu.a;
                                            ohlVar2 = new ohl();
                                        }
                                        ohlVar2.a(n7lVarT1);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (n7lVarT1.d & 2097152) != 0 && (n7lVarT1 instanceof du8)) {
                                        int i2 = 0;
                                        for (n7l n7lVar4 = ((du8) n7lVarT1).q; n7lVar4 != null; n7lVar4 = n7lVar4.g) {
                                            if ((n7lVar4.d & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    n7lVarT1 = n7lVar4;
                                                } else {
                                                    if (cilVar2 == null) {
                                                        cilVar2 = new cil(new n7l[16]);
                                                    }
                                                    if (n7lVarT1 != null) {
                                                        cilVar2.c(n7lVarT1);
                                                        n7lVarT1 = null;
                                                    }
                                                    cilVar2.c(n7lVar4);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    n7lVarT1 = ln1.t0(cilVar2);
                                }
                            }
                            n7lVar3 = n7lVar3.f;
                        }
                    }
                    bvhVarY1 = bvhVarY1.w();
                    n7lVar3 = (bvhVarY1 == null || (xs2Var = bvhVarY1.G) == null) ? null : (h9y) xs2Var.f;
                }
                ohlVar = ohlVar2;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                jjg jjgVar = (jjg) arrayList.get(i3);
                if (!(ohlVar != null ? ohlVar.c(jjgVar) : false)) {
                    jjgVar.y0();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        gnd gndVar = ((omd) getFocusOwner()).c;
        if (!gndVar.o) {
            return;
        }
        if (!gndVar.b.o) {
            gmg.b("visitSubtreeIf called on an unattached node");
        }
        cil cilVar = new cil(new n7l[16]);
        n7l n7lVar = gndVar.b;
        n7l n7lVar2 = n7lVar.g;
        if (n7lVar2 == null) {
            ln1.g(cilVar, n7lVar);
        } else {
            cilVar.c(n7lVar2);
        }
        while (true) {
            int i3 = cilVar.d;
            if (i3 == 0) {
                return;
            }
            n7l n7lVar3 = (n7l) cilVar.n(i3 - 1);
            if ((n7lVar3.e & 1024) != 0) {
                for (n7l n7lVar4 = n7lVar3; n7lVar4 != null && n7lVar4.o; n7lVar4 = n7lVar4.g) {
                    if ((n7lVar4.d & 1024) != 0) {
                        n7l n7lVarT0 = n7lVar4;
                        cil cilVar2 = null;
                        while (n7lVarT0 != null) {
                            int i4 = 0;
                            if (n7lVarT0 instanceof gnd) {
                                gnd gndVar2 = (gnd) n7lVarT0;
                                if (gndVar2.o && gndVar2.e1().a) {
                                    super.addFocusables(arrayList, i, i2);
                                    gnd gndVar3 = ((omd) getFocusOwner()).c;
                                    if (gndVar3.o) {
                                        if (!gndVar3.b.o) {
                                            gmg.b("visitSubtreeIf called on an unattached node");
                                        }
                                        cil cilVar3 = new cil(new n7l[16]);
                                        n7l n7lVar5 = gndVar3.b;
                                        n7l n7lVar6 = n7lVar5.g;
                                        if (n7lVar6 == null) {
                                            ln1.g(cilVar3, n7lVar5);
                                        } else {
                                            cilVar3.c(n7lVar6);
                                        }
                                        while (true) {
                                            int i5 = cilVar3.d;
                                            if (i5 == 0) {
                                                break;
                                            }
                                            n7l n7lVar7 = (n7l) cilVar3.n(i5 - 1);
                                            if ((n7lVar7.e & 1024) != 0) {
                                                for (n7l n7lVar8 = n7lVar7; n7lVar8 != null && n7lVar8.o; n7lVar8 = n7lVar8.g) {
                                                    if ((n7lVar8.d & 1024) != 0) {
                                                        n7l n7lVarT1 = n7lVar8;
                                                        cil cilVar4 = null;
                                                        while (n7lVarT1 != null) {
                                                            if (n7lVarT1 instanceof gnd) {
                                                                gnd gndVar4 = (gnd) n7lVarT1;
                                                                if (gndVar4.o) {
                                                                    rmd rmdVarE1 = gndVar4.e1();
                                                                    if (gndVar4.o && !gndVar4.p && rmdVarE1.a) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((n7lVarT1.d & 1024) != 0 && (n7lVarT1 instanceof du8)) {
                                                                int i6 = 0;
                                                                for (n7l n7lVar9 = ((du8) n7lVarT1).q; n7lVar9 != null; n7lVar9 = n7lVar9.g) {
                                                                    if ((n7lVar9.d & 1024) != 0) {
                                                                        i6++;
                                                                        if (i6 == 1) {
                                                                            n7lVarT1 = n7lVar9;
                                                                        } else {
                                                                            if (cilVar4 == null) {
                                                                                cilVar4 = new cil(new n7l[16]);
                                                                            }
                                                                            if (n7lVarT1 != null) {
                                                                                cilVar4.c(n7lVarT1);
                                                                                n7lVarT1 = null;
                                                                            }
                                                                            cilVar4.c(n7lVar9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i6 == 1) {
                                                                }
                                                            }
                                                            n7lVarT1 = ln1.t0(cilVar4);
                                                        }
                                                    }
                                                }
                                            }
                                            ln1.g(cilVar3, n7lVar7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                for (n7l n7lVar10 = ((du8) n7lVarT0).q; n7lVar10 != null; n7lVar10 = n7lVar10.g) {
                                    if ((n7lVar10.d & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            n7lVarT0 = n7lVar10;
                                        } else {
                                            if (cilVar2 == null) {
                                                cilVar2 = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar2.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar2.c(n7lVar10);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar2);
                        }
                    }
                }
            }
            ln1.g(cilVar, n7lVar3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        x21 x21Var = this.O;
        if (x21Var != null) {
            x21Var.h(sparseArray);
        }
        t21 t21Var = this.N;
        if (t21Var != null) {
            fw2 fw2Var = t21Var.b;
            if (fw2Var.a.isEmpty()) {
                return;
            }
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                if (autofillValue.isText()) {
                    String string = autofillValue.getTextValue().toString();
                    ew2 ew2Var = (ew2) fw2Var.a.get(Integer.valueOf(iKeyAt));
                    if (ew2Var != null) {
                        ew2Var.c.invoke(string);
                        Unit unit = Unit.a;
                    }
                } else {
                    if (autofillValue.isDate()) {
                        throw new v6n("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue.isList()) {
                        throw new v6n("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue.isToggle()) {
                        throw new v6n("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.A.m(i, this.c, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.A.m(i, this.c, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ygl yglVar = this.F;
        if (!isAttachedToWindow()) {
            l(getRoot());
        }
        t(true);
        cqw.h().m();
        this.H = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            n74 n74Var = this.t;
            d31 d31Var = n74Var.a;
            Canvas canvas2 = d31Var.a;
            d31Var.a = canvas;
            getRoot().j(d31Var, null);
            n74Var.a.a = canvas2;
            if (yglVar.k()) {
                int iH = yglVar.h();
                for (int i = 0; i < iH; i++) {
                    ((p4f) ((zqo) yglVar.g(i))).p();
                }
            }
            int i2 = xk20.b;
            yglVar.d();
            this.H = false;
            Unit unit = Unit.a;
            Trace.endSection();
            ygl yglVar2 = this.G;
            if (yglVar2 != null) {
                yglVar.b(yglVar2);
                yglVar2.d();
            }
            if (n()) {
                ei1.a(this, this.Y1);
                View view = this.m;
                if (view != null) {
                    ei1.a(view, this.Z1);
                    if (!Float.isNaN(this.Z1)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.Y1 = Float.NaN;
                this.Z1 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v15 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v18 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v20 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v32 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v32 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v34 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v34 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v20 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v24 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v26 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v38 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v38 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v15 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r37) {
        /*
            Method dump skipped, instruction units count: 1734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a41.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0153  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        boolean z = this.c2;
        j31 j31Var = this.b2;
        if (z) {
            removeCallbacks(j31Var);
            j31Var.run();
        }
        if (!o(motionEvent) && isAttachedToWindow()) {
            g41 g41Var = this.A;
            a41 a41Var = g41Var.e;
            AccessibilityManager accessibilityManager = g41Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    a41Var.t(true);
                    bvf bvfVar = new bvf();
                    bvh root = a41Var.getRoot();
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
                    xs2 xs2Var = root.G;
                    w4n w4nVar = (w4n) xs2Var.e;
                    rdt rdtVar = w4n.O;
                    ((w4n) xs2Var.e).n1(w4n.S, w4nVar.f1(jFloatToRawIntBits), bvfVar, 1, true);
                    ygl yglVar = bvfVar.b;
                    int iH = yglVar.h() - 1;
                    while (true) {
                        if (-1 < iH) {
                            Object objG = yglVar.g(iH);
                            objG.getClass();
                            bvh bvhVarY0 = ln1.y0((n7l) objG);
                            if (a41Var.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(bvhVarY0) == null) {
                                if (bvhVarY0.G.e(8)) {
                                    int iA = g41Var.A(bvhVarY0.c);
                                    civ civVarM = oo3.m(bvhVarY0, false);
                                    if (b0f.y(civVarM) && !mri.M(civVarM)) {
                                        i = iA;
                                        break;
                                    }
                                }
                                iH--;
                            }
                        }
                        i = Level.ALL_INT;
                        break;
                    }
                    a41Var.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    int i2 = g41Var.f;
                    if (i2 != i) {
                        g41Var.f = i;
                        g41.E(g41Var, i, 128, null, 12);
                        g41.E(g41Var, i2, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i3 = g41Var.f;
                    if (i3 == Integer.MIN_VALUE) {
                        a41Var.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    } else if (i3 != Integer.MIN_VALUE) {
                        g41Var.f = Level.ALL_INT;
                        g41.E(g41Var, Level.ALL_INT, 128, null, 12);
                        g41.E(g41Var, i3, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && p(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.U1;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.U1 = MotionEvent.obtainNoHistory(motionEvent);
                        this.c2 = true;
                        postDelayed(j31Var, 8L);
                        return false;
                    }
                } else if ((k(motionEvent) & 1) != 0) {
                    return true;
                }
            } else if (q(motionEvent)) {
                if ((k(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((omd) getFocusOwner()).e(keyEvent, new ge(this, keyEvent, (byte) 4));
        }
        i2i i2iVarR = getComposeViewContext().r();
        int metaState = keyEvent.getMetaState();
        i2iVarR.getClass();
        i2i.d(metaState);
        return ((omd) getFocusOwner()).e(keyEvent, qp.y) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        xs2 xs2Var;
        if (isFocused()) {
            omd omdVar = (omd) getFocusOwner();
            if (omdVar.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                gnd gndVarA = yg8.A(omdVar.c);
                if (gndVarA != null) {
                    if (!gndVarA.b.o) {
                        gmg.b("visitAncestors called on an unattached node");
                    }
                    n7l n7lVar = gndVarA.b;
                    bvh bvhVarY0 = ln1.y0(gndVarA);
                    while (bvhVarY0 != null) {
                        if ((((n7l) bvhVarY0.G.g).e & 131072) != 0) {
                            while (n7lVar != null) {
                                if ((n7lVar.d & 131072) != 0) {
                                    n7l n7lVarT0 = n7lVar;
                                    cil cilVar = null;
                                    while (n7lVarT0 != null) {
                                        if ((n7lVarT0.d & 131072) != 0 && (n7lVarT0 instanceof du8)) {
                                            int i = 0;
                                            for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                                if ((n7lVar2.d & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        Unit unit = Unit.a;
                                                        n7lVarT0 = n7lVar2;
                                                    } else {
                                                        if (cilVar == null) {
                                                            cilVar = new cil(new n7l[16]);
                                                        }
                                                        if (n7lVarT0 != null) {
                                                            cilVar.c(n7lVarT0);
                                                            n7lVarT0 = null;
                                                        }
                                                        cilVar.c(n7lVar2);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        n7lVarT0 = ln1.t0(cilVar);
                                    }
                                }
                                n7lVar = n7lVar.f;
                            }
                        }
                        bvhVarY0 = bvhVarY0.w();
                        n7lVar = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object objA;
        gnd gndVarG;
        if (this.c2) {
            j31 j31Var = this.b2;
            removeCallbacks(j31Var);
            MotionEvent motionEvent2 = this.U1;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.c2 = false;
            } else {
                j31Var.run();
            }
        }
        if (!o(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || q(motionEvent))) {
            int iK = k(motionEvent);
            if ((iK & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (objA = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    objA = tn2.a(1);
                }
                if (objA.equals(tn2.a(1)) && (gndVarG = ((omd) getFocusOwner()).g()) != null) {
                    w4n w4nVarX0 = ln1.x0(gndVarG);
                    if (!szr.t(w4nVarX0).A(w4nVarX0, true).a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        kmd.a(getFocusOwner());
                    }
                }
            }
            if ((iK & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void e(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iD;
        g41 g41Var = this.A;
        if (Intrinsics.f(str, g41Var.E)) {
            int iD2 = g41Var.C.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        if (!Intrinsics.f(str, g41Var.F) || (iD = g41Var.D.d(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iD);
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return i(this, i);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        zis zisVarA;
        if (view == null || this.i1.b) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (viewFindNextFocus == null || !o41.l(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view == this) {
            gnd gndVarA = yg8.A(((omd) getFocusOwner()).c);
            zisVarA = gndVarA != null ? yg8.B(gndVarA) : null;
            if (zisVarA == null) {
                zisVarA = bmd.a(view, this);
            }
        } else {
            zisVarA = bmd.a(view, this);
        }
        sld sldVarD = bmd.d(i);
        int i2 = sldVarD != null ? sldVarD.a : 6;
        els elsVar = new els();
        if (((omd) getFocusOwner()).f(i2, zisVarA, new ta0(elsVar, (byte) 1)) == null) {
            return view;
        }
        if (elsVar.b == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || fos.D(i2) || szi.O(yg8.B((gnd) elsVar.b), bmd.a(viewFindNextFocus, this), zisVarA, i2)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final za1 getAndroidViewsHandler$ui() {
        if (this.U == null) {
            za1 za1Var = new za1(getContext());
            this.U = za1Var;
            addView(za1Var, -1);
            requestLayout();
        }
        za1 za1Var2 = this.U;
        za1Var2.getClass();
        return za1Var2;
    }

    public zv2 getAutofill() {
        return this.N;
    }

    public dw2 getAutofillManager() {
        return this.O;
    }

    public fw2 getAutofillTree() {
        return this.E;
    }

    public final mk5 getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.h2;
    }

    public final Configuration getConfiguration() {
        return (Configuration) ((nqw) this.L).getValue();
    }

    public final x41 getContentCaptureManager$ui() {
        return this.B;
    }

    public CoroutineContext getCoroutineContext() {
        return this.o;
    }

    public j39 getDensity() {
        return (j39) ((nqw) this.l).getValue();
    }

    public zis getEmbeddedViewFocusRect() {
        if (isFocused()) {
            gnd gndVarA = yg8.A(((omd) getFocusOwner()).c);
            if (gndVarA != null) {
                return yg8.B(gndVarA);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return bmd.a(viewFindFocus, this);
        }
        return null;
    }

    public kmd getFocusOwner() {
        return this.n;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        zis embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.c);
            rect.bottom = Math.round(embeddedViewFocusRect.d);
            return;
        }
        if (Intrinsics.f(((omd) getFocusOwner()).f(6, null, qa0.k), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Level.ALL_INT, Level.ALL_INT, Level.ALL_INT, Level.ALL_INT);
        }
    }

    public fqd getFontFamilyResolver() {
        return (fqd) this.O1.getValue();
    }

    public zpd getFontLoader() {
        return this.N1;
    }

    public final s8i getFrameEndScheduler$ui() {
        return this.g;
    }

    public l4f getGraphicsContext() {
        return this.D;
    }

    public kif getHapticFeedBack() {
        return this.Q1;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((rt60) this.i1.e).t() || !this.j.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public png getInputModeManager() {
        return this.R1;
    }

    public final cog getInsetsListener() {
        return this.v;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.D1;
    }

    @Override // android.view.View, android.view.ViewParent
    public huh getLayoutDirection() {
        return (huh) ((nqw) this.P1).getValue();
    }

    public w7j getLocaleList() {
        return (w7j) this.M.getValue();
    }

    public long getMeasureIteration() {
        if (this.i1.b) {
            return 1L;
        }
        gmg.a("measureIteration should be only used during the measure/layout pass");
        return 1L;
    }

    public u7l getModifierLocalManager() {
        return this.S1;
    }

    /* JADX INFO: renamed from: getOutOfFrameExecutor, reason: merged with bridge method [inline-methods] */
    public a41 m9getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public idq getPlacementScope() {
        int i = kdq.b;
        return new dkj(this, (byte) 1);
    }

    public rsq getPointerIconService() {
        return this.k2;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final bjg m2getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.e;
    }

    public bjs getRectManager() {
        return this.y;
    }

    public rct getRetainedValuesStore() {
        return this.i;
    }

    public bvh getRoot() {
        return this.w;
    }

    public final boolean getScrollCaptureInProgress$ui() {
        sb6 sb6Var;
        if (Build.VERSION.SDK_INT < 31 || (sb6Var = this.i2) == null) {
            return false;
        }
        return sb6Var.g();
    }

    public fiv getSemanticsOwner() {
        return this.z;
    }

    public dvh getSharedDrawScope() {
        return this.f;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? yh1.a.a(this) : this.T;
    }

    public cro getSnapshotObserver() {
        return this.S;
    }

    public trw getSoftwareKeyboardController() {
        ou8 ou8Var = this.M1;
        if (ou8Var != null) {
            return ou8Var;
        }
        ou8 ou8Var2 = new ou8(getTextInputService());
        this.M1 = ou8Var2;
        return ou8Var2;
    }

    public jmy getTextInputService() {
        jmy jmyVar = this.K1;
        if (jmyVar != null) {
            return jmyVar;
        }
        jmy jmyVar2 = new jmy(getLegacyTextInputServiceAndroid());
        this.K1 = jmyVar2;
        return jmyVar2;
    }

    public loy getTextToolbar() {
        return this.T1;
    }

    public final vvt getUncaughtExceptionHandler$ui() {
        return null;
    }

    public zj20 getViewConfiguration() {
        return this.u;
    }

    public final n31 getViewTreeOwners() {
        fbu.u(this.H1.getValue());
        return null;
    }

    public e430 getWindowInfo() {
        return getComposeViewContext().r();
    }

    public final x21 get_autofillManager$ui() {
        return this.O;
    }

    public final zqo h(Function2 function2, v91 v91Var, m4f m4fVar) {
        cil cilVar;
        Reference referencePoll;
        Object obj;
        if (m4fVar != null) {
            return new p4f(m4fVar, null, this, function2, v91Var);
        }
        do {
            k930 k930Var = this.W1;
            ReferenceQueue referenceQueue = (ReferenceQueue) k930Var.d;
            cilVar = (cil) k930Var.c;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                cilVar.l(referencePoll);
            }
        } while (referencePoll != null);
        do {
            int i = cilVar.d;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) cilVar.n(i - 1)).get();
        } while (obj == null);
        zqo zqoVar = (zqo) obj;
        if (zqoVar == null) {
            return new p4f(getGraphicsContext().b(), getGraphicsContext(), this, function2, v91Var);
        }
        ((p4f) zqoVar).m(function2, v91Var);
        return zqoVar;
    }

    public final void j(bvh bvhVar, boolean z) {
        this.i1.k(bvhVar, z);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    public final int k(MotionEvent motionEvent) {
        int actionMasked;
        MotionEvent motionEvent2;
        a41 a41Var;
        removeCallbacks(this.a2);
        try {
            C(motionEvent);
            this.E1 = true;
            t(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent3 = this.U1;
                boolean z = motionEvent3 != null && motionEvent3.getToolType(0) == 3;
                xs3 xs3Var = this.K;
                if (motionEvent3 != null) {
                    try {
                        if (!((motionEvent3.getSource() == motionEvent.getSource() && motionEvent3.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                            motionEvent2 = motionEvent3;
                        } else if (motionEvent3.getButtonState() != 0 || (actionMasked = motionEvent3.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            motionEvent2 = motionEvent3;
                            if (!xs3Var.b) {
                                ((qjj) ((c6j) xs3Var.e).c).a();
                                ((wuf) xs3Var.d).c();
                            }
                        } else if (motionEvent3.getActionMasked() == 10 || !z) {
                            motionEvent2 = motionEvent3;
                        } else {
                            H(motionEvent3, 10, motionEvent3.getEventTime(), true);
                            motionEvent2 = motionEvent3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    motionEvent2 = motionEvent3;
                }
                boolean z2 = motionEvent.getToolType(0) == 3;
                if (z || !z2 || actionMasked2 == 3 || actionMasked2 == 9 || !p(motionEvent)) {
                    a41Var = this;
                } else {
                    a41Var = this;
                    a41Var.H(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent4 = a41Var.U1;
                if (motionEvent4 != null && motionEvent4.getAction() == 10) {
                    MotionEvent motionEvent5 = a41Var.U1;
                    int pointerId = motionEvent5 != null ? motionEvent5.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    cbl cblVar = a41Var.J;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            cblVar.c.delete(pointerId);
                            cblVar.b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent6 = a41Var.U1;
                        float x = motionEvent6 != null ? motionEvent6.getX() : Float.NaN;
                        MotionEvent motionEvent7 = a41Var.U1;
                        boolean z3 = (x == motionEvent.getX() && (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent8 = a41Var.U1;
                        boolean z4 = (motionEvent8 != null ? motionEvent8.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z3 || z4) {
                            if (pointerId >= 0) {
                                cblVar.c.delete(pointerId);
                                cblVar.b.delete(pointerId);
                            }
                            wuf wufVar = (wuf) xs3Var.d;
                            if (wufVar.d) {
                                wufVar.d = true;
                            } else {
                                wufVar.g.a.i();
                            }
                        }
                    }
                }
                a41Var.U1 = MotionEvent.obtainNoHistory(motionEvent);
                int iG = G(motionEvent);
                Trace.endSection();
                a41Var.E1 = false;
                return iG;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            this.E1 = false;
            throw th3;
        }
    }

    public final void m(bvh bvhVar) {
        this.i1.B(bvhVar, false);
        cil cilVarA = bvhVar.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            m((bvh) objArr[i2]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        rct rctVarA;
        super.onAttachedToWindow();
        setAttached(true);
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            setShowLayoutBounds(o41.A());
        }
        this.v.onViewAttachedToWindow(this);
        if (i > 28) {
            if (p2 == null) {
                n nVar = new n((byte) 4);
                p2 = nVar;
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                try {
                    if (l2 == null) {
                        l2 = Class.forName("android.os.SystemProperties");
                    }
                    Method declaredMethod = n2;
                    if (declaredMethod == null) {
                        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                        Class cls = l2;
                        declaredMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                        n2 = declaredMethod;
                    }
                    if (declaredMethod != null) {
                        declaredMethod.invoke(null, nVar);
                    }
                } catch (Throwable unused) {
                }
                StrictMode.setVmPolicy(vmPolicy);
            }
            ygl yglVar = o2;
            synchronized (yglVar) {
                yglVar.a(this);
                Unit unit = Unit.a;
            }
        }
        if (!this.h2) {
            getComposeViewContext().s();
        }
        this.h2 = false;
        m(getRoot());
        l(getRoot());
        getSnapshotObserver().a.e();
        t21 t21Var = this.N;
        if (t21Var != null) {
            aw2 aw2Var = aw2.a;
            aw2Var.getClass();
            t21Var.c.registerCallback(aw2Var);
        }
        l8i l8iVarL = getComposeViewContext().l();
        ol20 ol20VarQ = getComposeViewContext().q();
        s8i s8iVar = this.g;
        if (l8iVarL == null || ol20VarQ == null || s8iVar == null) {
            rctVarA = null;
        } else {
            u8i u8iVar = (u8i) euw.m((euw) dbu.c(ol20VarQ.getViewModelStore(), new jl20(), fw6.b).c, tos.a.b(u8i.class));
            Object parent = getParent();
            parent.getClass();
            t8i t8iVarB6 = u8iVar.B6(((View) parent).getId());
            this.h = t8iVarB6;
            rctVarA = t8iVarB6.a();
        }
        if (rctVarA == null) {
            rctVarA = ss4.k;
        }
        this.i = rctVarA;
        Function1 function1 = this.I1;
        if (function1 != null) {
            function1.invoke(getComposeViewContext());
            this.I1 = null;
        }
        m7i lifecycle = getComposeViewContext().l().getLifecycle();
        lifecycle.a(this);
        lifecycle.a(this.B);
        ((nqw) this.R1.a).setValue(new ong(isInTouchMode() ? 1 : 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            l41.a.b(this);
        }
        x21 x21Var = this.O;
        if (x21Var != null) {
            ((omd) getFocusOwner()).g.a(x21Var);
            getSemanticsOwner().d.a(x21Var);
        }
        ((omd) getFocusOwner()).g.a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        hsv hsvVar = (hsv) this.L1.get();
        e81 e81Var = (e81) (hsvVar != null ? hsvVar.b : null);
        if (e81Var == null) {
            return getLegacyTextInputServiceAndroid().d;
        }
        hsv hsvVar2 = (hsv) e81Var.e.get();
        nng nngVar = (nng) (hsvVar2 != null ? hsvVar2.b : null);
        return nngVar != null && nngVar.b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        J(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f5  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        int i2;
        int i3;
        int i4;
        hsv hsvVar = (hsv) this.L1.get();
        e81 e81Var = (e81) (hsvVar != null ? hsvVar.b : null);
        if (e81Var == null) {
            mmy legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
            if (legacyTextInputServiceAndroid.d) {
                yeg yegVar = legacyTextInputServiceAndroid.h;
                vly vlyVar = legacyTextInputServiceAndroid.g;
                int i5 = yegVar.e;
                boolean z = yegVar.a;
                if (i5 == 1) {
                    i = z ? 6 : 0;
                } else if (i5 == 0) {
                    i = 1;
                } else if (i5 == 2) {
                    i = 2;
                } else if (i5 == 6) {
                    i = 5;
                } else if (i5 == 5) {
                    i = 7;
                } else if (i5 == 3) {
                    i = 3;
                } else if (i5 == 4) {
                    i = 4;
                } else {
                    if (i5 != 7) {
                        k530.f("invalid ImeAction");
                        return null;
                    }
                }
                editorInfo.imeOptions = i;
                int i6 = yegVar.d;
                if (i6 != 1) {
                    if (i6 == 2) {
                        editorInfo.inputType = 1;
                        i |= Level.ALL_INT;
                        editorInfo.imeOptions = i;
                    } else if (i6 == 3) {
                        editorInfo.inputType = 2;
                        i2 = 2;
                    } else if (i6 == 4) {
                        editorInfo.inputType = 3;
                        i2 = 3;
                    } else if (i6 == 5) {
                        i2 = 17;
                        editorInfo.inputType = 17;
                    } else if (i6 == 6) {
                        i2 = 33;
                        editorInfo.inputType = 33;
                    } else if (i6 == 7) {
                        i2 = 129;
                        editorInfo.inputType = 129;
                    } else if (i6 == 8) {
                        i2 = 18;
                        editorInfo.inputType = 18;
                    } else {
                        if (i6 != 9) {
                            k530.f("Invalid Keyboard Type");
                            return null;
                        }
                        i2 = 8194;
                        editorInfo.inputType = 8194;
                    }
                    i3 = i2;
                    if (!z && (i2 & 1) == 1) {
                        i3 |= 131072;
                        editorInfo.inputType = i3;
                        if (i5 == 1) {
                            editorInfo.imeOptions = 1073741824 | i;
                        }
                    }
                    if ((i3 & 1) == 1) {
                        i4 = yegVar.b;
                        if (i4 == 1) {
                            i3 |= 4096;
                            editorInfo.inputType = i3;
                        } else if (i4 == 2) {
                            i3 |= 8192;
                            editorInfo.inputType = i3;
                        } else if (i4 == 3) {
                            i3 |= 16384;
                            editorInfo.inputType = i3;
                        }
                        if (yegVar.c) {
                            editorInfo.inputType = 32768 | i3;
                        }
                    }
                    long j = vlyVar.b;
                    int i7 = tny.c;
                    editorInfo.initialSelStart = (int) (j >> 32);
                    editorInfo.initialSelEnd = (int) (j & 4294967295L);
                    a930.Q(editorInfo, vlyVar.a.c);
                    editorInfo.imeOptions |= 33554432;
                    if (r8a.d()) {
                        r8a.a().i(editorInfo);
                    }
                    qgs qgsVar = new qgs(legacyTextInputServiceAndroid.g, new c6j((Object) legacyTextInputServiceAndroid, (byte) 25), legacyTextInputServiceAndroid.h.c);
                    legacyTextInputServiceAndroid.i.add(new WeakReference(qgsVar));
                    return qgsVar;
                }
                editorInfo.inputType = 1;
                i2 = 1;
                i3 = i2;
                if (!z) {
                    i3 |= 131072;
                    editorInfo.inputType = i3;
                    if (i5 == 1) {
                        editorInfo.imeOptions = 1073741824 | i;
                    }
                }
                if ((i3 & 1) == 1) {
                    i4 = yegVar.b;
                    if (i4 == 1) {
                        i3 |= 4096;
                        editorInfo.inputType = i3;
                    } else if (i4 == 2) {
                        i3 |= 8192;
                        editorInfo.inputType = i3;
                    } else if (i4 == 3) {
                        i3 |= 16384;
                        editorInfo.inputType = i3;
                    }
                    if (yegVar.c) {
                        editorInfo.inputType = 32768 | i3;
                    }
                }
                long j2 = vlyVar.b;
                int i8 = tny.c;
                editorInfo.initialSelStart = (int) (j2 >> 32);
                editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
                a930.Q(editorInfo, vlyVar.a.c);
                editorInfo.imeOptions |= 33554432;
                if (r8a.d()) {
                    r8a.a().i(editorInfo);
                }
                qgs qgsVar2 = new qgs(legacyTextInputServiceAndroid.g, new c6j((Object) legacyTextInputServiceAndroid, (byte) 25), legacyTextInputServiceAndroid.h.c);
                legacyTextInputServiceAndroid.i.add(new WeakReference(qgsVar2));
                return qgsVar2;
            }
        } else {
            hsv hsvVar2 = (hsv) e81Var.e.get();
            nng nngVar = (nng) (hsvVar2 != null ? hsvVar2.b : null);
            if (nngVar != null) {
                return nngVar.a(editorInfo);
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        this.B.g(jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        this.v.onViewDetachedFromWindow(this);
        View view = this.m;
        if (n() && view != null) {
            removeView(view);
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            ygl yglVar = o2;
            synchronized (yglVar) {
                yglVar.l(this);
                Unit unit = Unit.a;
            }
        }
        getComposeViewContext().c();
        vqw vqwVar = getSnapshotObserver().a;
        o6s o6sVar = vqwVar.h;
        if (o6sVar != null) {
            o6sVar.d();
        }
        vqwVar.a();
        m7i lifecycle = getComposeViewContext().l().getLifecycle();
        lifecycle.c(this.B);
        lifecycle.c(this);
        t21 t21Var = this.N;
        if (t21Var != null) {
            aw2 aw2Var = aw2.a;
            aw2Var.getClass();
            t21Var.c.unregisterCallback(aw2Var);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        t8i t8iVar = this.h;
        if (t8iVar != null) {
            t8iVar.b();
        }
        this.h = null;
        if (i >= 31) {
            l41.a.a(this);
        }
        x21 x21Var = this.O;
        if (x21Var != null) {
            getSemanticsOwner().d.l(x21Var);
            ((omd) getFocusOwner()).g.l(x21Var);
        }
        getRectManager().k();
        getRectManager().a();
        getRectManager().i();
        ((omd) getFocusOwner()).g.l(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        omd omdVar = (omd) getFocusOwner();
        e78.n(omdVar.c, true);
        if (omdVar.g() != null) {
            gnd gndVarG = omdVar.g();
            omdVar.j(null);
            if (gndVarG != null) {
                gndVarG.d1(and.Active, and.Inactive);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.D1 = 0L;
        K();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        J(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.D1 = 0L;
            this.i1.t(this.e2);
            this.V = null;
            K();
            if (this.U != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                try {
                    getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
                    Unit unit = Unit.a;
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
            Unit unit2 = Unit.a;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        c78 c78Var = this.i1;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m(getRoot());
            }
            long jG = g(i);
            k610 k610Var = l610.c;
            long jG2 = g(i2);
            long jC = a930.C((int) (jG >>> 32), (int) (jG & 4294967295L), (int) (jG2 >>> 32), (int) (4294967295L & jG2));
            b96 b96Var = this.V;
            if (b96Var == null) {
                this.V = new b96(jC);
                this.W = false;
            } else if (!b96.b(b96Var.a, jC)) {
                this.W = true;
            }
            c78Var.C(jC);
            c78Var.v();
            setMeasuredDimension(getRoot().H.p.b, getRoot().H.p.c);
            if (this.U != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                try {
                    getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().H.p.b, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(getRoot().H.p.c, Pow2.MAX_POW2));
                    Unit unit = Unit.a;
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
            Unit unit2 = Unit.a;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure != null) {
            x21 x21Var = this.O;
            if (x21Var != null) {
                x21Var.i(viewStructure);
            }
            t21 t21Var = this.N;
            if (t21Var != null) {
                fw2 fw2Var = t21Var.b;
                LinkedHashMap linkedHashMap = fw2Var.a;
                LinkedHashMap linkedHashMap2 = fw2Var.a;
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                int iAddChildCount = viewStructure.addChildCount(linkedHashMap2.size());
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    ew2 ew2Var = (ew2) entry.getValue();
                    ViewStructure viewStructureNewChild = viewStructure.newChild(iAddChildCount);
                    viewStructureNewChild.setAutofillId(t21Var.d, iIntValue);
                    viewStructureNewChild.setId(iIntValue, t21Var.a.getContext().getPackageName(), null, null);
                    viewStructureNewChild.setAutofillType(1);
                    List list = ew2Var.a;
                    ArrayList arrayList = new ArrayList(list.size());
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        String str = (String) y21.a.get((gw2) list.get(i2));
                        if (str == null) {
                            k530.l("Unsupported autofill type");
                            return;
                        }
                        arrayList.add(str);
                    }
                    viewStructureNewChild.setAutofillHints((String[]) arrayList.toArray(new String[0]));
                    zis zisVar = ew2Var.b;
                    if (zisVar == null) {
                        Log.w("Autofill Warning", "Bounding box not set.\n                        Did you call perform autofillTree before the component was positioned? ");
                    } else {
                        int iRound = Math.round(zisVar.a);
                        int iRound2 = Math.round(zisVar.b);
                        viewStructureNewChild.setDimens(iRound, iRound2, 0, 0, Math.round(zisVar.c) - iRound, Math.round(zisVar.d) - iRound2);
                    }
                    iAddChildCount++;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        qsq qsqVar;
        int toolType = motionEvent.getToolType(i);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (qsqVar = ((s31) getPointerIconService()).a) == null)) {
            return super.onResolvePointerIcon(motionEvent, i);
        }
        Context context = getContext();
        return qsqVar instanceof f81 ? PointerIcon.getSystemIcon(context, ((f81) qsqVar).b) : PointerIcon.getSystemIcon(context, 1000);
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(o41.A());
        }
        t8i t8iVar = this.h;
        if (t8iVar != null) {
            s8i s8iVar = this.g;
            s8iVar.getClass();
            t8iVar.d(s8iVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.d) {
            huh huhVarE = bmd.e(i);
            if (huhVarE == null) {
                huhVarE = huh.Ltr;
            }
            setLayoutDirection(huhVarE);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        sb6 sb6Var;
        if (Build.VERSION.SDK_INT < 31 || (sb6Var = this.i2) == null) {
            return;
        }
        sb6Var.h(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        K();
    }

    @Override // defpackage.ho8
    public final void onStop(l8i l8iVar) {
        t8i t8iVar = this.h;
        if (t8iVar != null) {
            t8iVar.c();
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        ((nqw) this.R1.a).setValue(new ong(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        x41 x41Var = this.B;
        x41Var.getClass();
        x41.j(x41Var, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zA;
        this.g2 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zA = o41.A())) {
            return;
        }
        setShowLayoutBounds(zA);
        l(getRoot());
    }

    public final boolean p(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean q(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.U1) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final void r(float[] fArr) {
        B();
        hmk.e(fArr, this.B1);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.F1 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.F1 & 4294967295L));
        float[] fArr2 = this.A1;
        hmk.d(fArr2);
        hmk.f(fIntBitsToFloat, fIntBitsToFloat2, fArr2);
        o41.Q(fArr, fArr2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (!isFocused()) {
            sld sldVarD = bmd.d(i);
            int i2 = sldVarD != null ? sldVarD.a : 7;
            Boolean boolF = ((omd) getFocusOwner()).f(i2, rect != null ? new zis(rect.left, rect.top, rect.right, rect.bottom) : null, new t31(i2, (byte) 0));
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.f(boolF, bool)) {
                if (!Intrinsics.f(((omd) getFocusOwner()).f(i2, null, new t31(i2, (byte) 1)), bool)) {
                    if (hasFocus() && fos.D(i2)) {
                        return ((omd) getFocusOwner()).i(i2);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final long s(long j) {
        B();
        long jB = hmk.b(j, this.B1);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.F1 >> 32)) + Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.F1 & 4294967295L)) + Float.intBitsToFloat((int) (jB & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.A.i = j;
    }

    public final void setComposeViewContext(mk5 mk5Var) {
        if (getCoroutineContext() != mk5Var.h().k() && !((ail) getRoot().o()).isEmpty()) {
            gmg.a("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            mk5 mk5Var2 = get_composeViewContext();
            eo1.H(wpwVarV, wpwVarC, function1E);
            if (mk5Var != mk5Var2) {
                if (isAttachedToWindow()) {
                    mk5Var2.c();
                    mk5Var.s();
                }
                set_composeViewContext(mk5Var);
                setCoroutineContext(mk5Var.h().k());
            }
        } catch (Throwable th) {
            eo1.H(wpwVarV, wpwVarC, function1E);
            throw th;
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.h2 = z;
    }

    public final void setConfiguration(Configuration configuration) {
        ((nqw) this.L).setValue(configuration);
    }

    public final void setContentCaptureManager$ui(x41 x41Var) {
        this.B = x41Var;
    }

    public void setCoroutineContext(CoroutineContext coroutineContext) {
        this.o = coroutineContext;
    }

    public final void setFrameEndScheduler$ui(s8i s8iVar) {
        this.g = s8iVar;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.D1 = j;
    }

    public final void setOnReadyForComposition(Function1<? super mk5, Unit> function1) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.h2) {
            function1.invoke(getComposeViewContext());
        } else {
            this.I1 = function1;
        }
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m3setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(bjg bjgVar) {
        this.e = bjgVar;
    }

    public void setShowLayoutBounds(boolean z) {
        this.T = z;
    }

    public void setUncaughtExceptionHandler(vvt vvtVar) {
        this.i1.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(boolean z) {
        u31 u31Var;
        c78 c78Var = this.i1;
        if (((rt60) c78Var.e).t() || ((cil) ((fzq) c78Var.f).c).d != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    u31Var = this.e2;
                } finally {
                    Trace.endSection();
                }
            } else {
                u31Var = null;
            }
            if (c78Var.t(u31Var)) {
                requestLayout();
            }
            c78Var.e(false);
            getRectManager().a();
            if (this.I) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.I = false;
            }
            Unit unit = Unit.a;
        }
    }

    public final void u(bvh bvhVar, long j) {
        c78 c78Var = this.i1;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            c78Var.u(bvhVar, j);
            if (!((rt60) c78Var.e).t()) {
                c78Var.e(false);
                getRectManager().a();
                if (this.I) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.I = false;
                }
            }
            Unit unit = Unit.a;
        } finally {
            Trace.endSection();
        }
    }

    public final boolean v(int i) {
        if (i != 7 && i != 8) {
            Integer numC = bmd.c(i);
            if (numC == null) {
                throw u.y("Invalid focus direction");
            }
            int iIntValue = numC.intValue();
            gnd gndVarG = ((omd) getFocusOwner()).g();
            if (gndVarG == null) {
                k530.f("findNextViewInEmbeddedView called when owner does not have anything focused.");
                return false;
            }
            Integer numC2 = bmd.c(i);
            if (numC2 == null) {
                throw u.y("Invalid focus direction");
            }
            int iIntValue2 = numC2.intValue();
            ik20 ik20Var = ln1.y0(gndVarG).p;
            View interopView = ik20Var != null ? ik20Var.getInteropView() : null;
            View viewFindFocus = findFocus();
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            rootView.getClass();
            View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
            if (viewFindNextFocus == null || interopView == null || !o41.l(interopView, viewFindNextFocus)) {
                viewFindNextFocus = null;
            }
            if (viewFindNextFocus != null) {
                return bmd.b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
            }
        }
        return false;
    }

    public final void w() {
        ygl yglVar;
        Object[] objArr;
        if (this.P) {
            vqw vqwVar = getSnapshotObserver().a;
            synchronized (vqwVar.g) {
                try {
                    cil cilVar = vqwVar.f;
                    int i = cilVar.d;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        objArr = cilVar.b;
                        if (i2 >= i) {
                            break;
                        }
                        uqw uqwVar = (uqw) objArr[i2];
                        uqwVar.d();
                        if (!(uqwVar.f.e != 0)) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr2 = cilVar.b;
                            objArr2[i2 - i3] = objArr2[i2];
                        }
                        i2++;
                    }
                    int i4 = i - i3;
                    Arrays.fill(objArr, i4, i, (Object) null);
                    cilVar.d = i4;
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.P = false;
        }
        za1 za1Var = this.U;
        if (za1Var != null) {
            f(za1Var);
        }
        x21 x21Var = this.O;
        if (x21Var != null) {
            x21Var.c();
        }
        while (this.X1.k() && this.X1.g(0) != null) {
            int iH = this.X1.h();
            int i5 = 0;
            while (true) {
                yglVar = this.X1;
                if (i5 < iH) {
                    Function0 function0 = (Function0) yglVar.g(i5);
                    this.X1.p(i5, null);
                    if (function0 != null) {
                        function0.invoke();
                    }
                    i5++;
                }
            }
            yglVar.n(0, iH);
        }
    }

    public final void x(bvh bvhVar) {
        g41 g41Var = this.A;
        g41Var.y = true;
        if (g41Var.v()) {
            g41Var.w(bvhVar);
        }
        this.B.h();
    }

    public final void y(bvh bvhVar, boolean z, boolean z2, boolean z3) {
        bvh bvhVarW;
        bvh bvhVarW2;
        c78 c78Var = this.i1;
        if (!z) {
            if (c78Var.B(bvhVar, z2) && z3) {
                E(bvhVar);
                return;
            }
            return;
        }
        rt60 rt60Var = (rt60) c78Var.e;
        bvh bvhVar2 = bvhVar.i;
        fvh fvhVar = bvhVar.H;
        if (bvhVar2 == null) {
            gmg.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i = fok.a[fvhVar.d.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3 || i == 4) {
                ((cil) c78Var.h).c(new eok(bvhVar, true, z2));
                return;
            }
            if (i != 5) {
                k530.a();
                return;
            }
            if (!fvhVar.e || z2) {
                fvhVar.e = true;
                fvhVar.p.V0();
                if (bvhVar.R) {
                    return;
                }
                if ((Intrinsics.f(bvhVar.K(), Boolean.TRUE) || c78.m(bvhVar)) && ((bvhVarW = bvhVar.w()) == null || !bvhVarW.H.e)) {
                    rt60Var.a(bvhVar, szg.LookaheadMeasurement);
                } else if ((bvhVar.J() || c78.n(bvhVar)) && ((bvhVarW2 = bvhVar.w()) == null || !bvhVarW2.r())) {
                    rt60Var.a(bvhVar, szg.Measurement);
                }
                if (c78Var.c || !z3) {
                    return;
                }
                E(bvhVar);
            }
        }
    }

    public final void z(bvh bvhVar, boolean z, boolean z2) {
        fvh fvhVar = bvhVar.H;
        c78 c78Var = this.i1;
        if (!z) {
            c78Var.getClass();
            int i = fok.a[fvhVar.d.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                return;
            }
            if (i != 5) {
                k530.a();
                return;
            }
            bvh bvhVarW = bvhVar.w();
            boolean z3 = bvhVarW == null || bvhVarW.J();
            if (!z2) {
                if (bvhVar.r()) {
                    return;
                }
                if (bvhVar.q() && bvhVar.J() == z3 && bvhVar.J() == fvhVar.p.T0()) {
                    return;
                }
            }
            fvhVar.p.U0();
            if (!bvhVar.R && fvhVar.p.T0() && z3) {
                if ((bvhVarW == null || !bvhVarW.q()) && (bvhVarW == null || !bvhVarW.r())) {
                    ((rt60) c78Var.e).a(bvhVar, szg.Placement);
                }
                if (c78Var.c) {
                    return;
                }
                E(null);
                return;
            }
            return;
        }
        rt60 rt60Var = (rt60) c78Var.e;
        int i2 = fok.a[fvhVar.d.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    return;
                }
                if (i2 != 4 && i2 != 5) {
                    k530.a();
                    return;
                }
            }
            if ((fvhVar.e || fvhVar.f) && !z2) {
                return;
            }
            fvhVar.f = true;
            fvhVar.g = true;
            fvhVar.p.U0();
            if (bvhVar.R) {
                return;
            }
            bvh bvhVarW2 = bvhVar.w();
            if (Intrinsics.f(bvhVar.K(), Boolean.TRUE) && ((bvhVarW2 == null || !bvhVarW2.H.e) && (bvhVarW2 == null || !bvhVarW2.H.f))) {
                rt60Var.a(bvhVar, szg.LookaheadPlacement);
            } else if (bvhVar.J() && ((bvhVarW2 == null || !bvhVarW2.q()) && (bvhVarW2 == null || !bvhVarW2.r()))) {
                rt60Var.a(bvhVar, szg.Placement);
            }
            if (c78Var.c) {
                return;
            }
            E(null);
        }
    }

    /* JADX INFO: renamed from: getAccessibilityManager, reason: merged with bridge method [inline-methods] */
    public l21 m4getAccessibilityManager() {
        return this.C;
    }

    /* JADX INFO: renamed from: getClipboard, reason: merged with bridge method [inline-methods] */
    public h31 m5getClipboard() {
        return this.R;
    }

    /* JADX INFO: renamed from: getClipboardManager, reason: merged with bridge method [inline-methods] */
    public i31 m6getClipboardManager() {
        return this.Q;
    }

    public p51 getDragAndDropManager() {
        return this.p;
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public jgl m8getLayoutNodes() {
        return this.x;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        Unit unit = Unit.a;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @v39
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m1getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @v39
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    public wvt getRootForTest() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui(vvt vvtVar) {
    }
}
