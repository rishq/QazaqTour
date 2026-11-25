package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.userleap.internal.data.SdkConfig;
import com.userleap.internal.ui.SprigNestedScrollView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xh30 extends unh implements Function0 {
    public static final xh30 i;
    public static final xh30 j;
    public static final xh30 k;
    public static final xh30 l;
    public static final xh30 m;
    public static final xh30 n;
    public static final xh30 o;
    public static final xh30 p;
    public final /* synthetic */ byte h;

    static {
        int i2 = 0;
        i = new xh30(i2, (byte) 0);
        j = new xh30(i2, (byte) 1);
        k = new xh30(i2, (byte) 2);
        l = new xh30(i2, (byte) 3);
        m = new xh30(i2, (byte) 4);
        n = new xh30(i2, (byte) 5);
        o = new xh30(i2, (byte) 6);
        p = new xh30(i2, (byte) 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh30(Object obj, byte b) {
        super(0);
        this.h = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        float f;
        Resources resources;
        DisplayMetrics displayMetrics;
        oi30 oi30Var;
        FrameLayout frameLayout;
        switch (this.h) {
            case 0:
                try {
                    Method declaredMethod = ViewGroup.class.getDeclaredMethod("isChildrenDrawingOrderEnabled", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Exception unused) {
                    return null;
                }
            case 1:
                return Unit.a;
            case 2:
                zk30.b.getClass();
                zk30.z();
                return Unit.a;
            case 3:
                zk30.b.getClass();
                zk30.z();
                return Unit.a;
            case 4:
                try {
                    if (zk30.m) {
                        si30 si30Var = si30.a;
                        si30.c("Resetting " + tos.a.b(nl30.class).A() + " on activity resume", null, 0, 6);
                        zk30.N.run();
                        zk30.m = false;
                    }
                    if (!zk30.v && (oi30Var = zk30.q) != null && oi30Var.j()) {
                        si30 si30Var2 = si30.a;
                        si30.c("Survey successfully restored after config change", null, 0, 6);
                    }
                    break;
                } catch (Exception e) {
                    si30 si30Var3 = si30.a;
                    si30.c(rr4.l("Error in onActivityResumed: ", e.getMessage()), ezw.ERROR, 0, 4);
                    zk30.m = false;
                    zk30.v = false;
                }
                return Unit.a;
            case 5:
                zk30.B = true;
                si30 si30Var4 = si30.a;
                SdkConfig.Companion.getClass();
                si30.c(rr4.n("Network restored, running resetWebView (isReady=", ")", SdkConfig._isReady), null, 0, 6);
                zk30.N.run();
                return Unit.a;
            case 6:
                oi30 oi30Var2 = zk30.q;
                if (oi30Var2 != null) {
                    si30 si30Var5 = si30.a;
                    si30.c("Text field blurred", null, 0, 6);
                    oi30Var2.i = null;
                    zk30.b.getClass();
                    if (zk30.c != null) {
                        si30.c("Text field blurred - resetting keyboard adjustment (override mode)", ezw.INFO, 0, 4);
                        oi30Var2.j = false;
                        oi30Var2.q = 0;
                        WeakReference weakReference = oi30Var2.n;
                        if (weakReference != null && (frameLayout = (FrameLayout) weakReference.get()) != null) {
                            ViewParent parent = frameLayout.getParent();
                            CoordinatorLayout coordinatorLayout = parent instanceof CoordinatorLayout ? (CoordinatorLayout) parent : null;
                            if (coordinatorLayout != null) {
                                coordinatorLayout.setTranslationY(0.0f);
                            }
                            frameLayout.setTranslationY(-oi30Var2.g());
                            SprigNestedScrollView sprigNestedScrollView = oi30Var2.f;
                            if (sprigNestedScrollView != null) {
                                oi30Var2.b(sprigNestedScrollView.getScrollY());
                            }
                        }
                    }
                }
                return Unit.a;
            case 7:
                return new Handler(Looper.getMainLooper());
            case 8:
                return new wa0();
            case 9:
                return new obk();
            case 10:
                obk obkVar = new obk();
                Unit unit = Unit.a;
                return obkVar;
            case 11:
                rek rekVar = new rek();
                Unit unit2 = Unit.a;
                return rekVar;
            case 12:
                return new z2s(null, 1);
            default:
                try {
                    View viewN = pi30.n();
                    Context context = viewN != null ? viewN.getContext() : null;
                    f = (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) ? displayMetrics.density : 1.0f;
                    break;
                } catch (Exception unused2) {
                }
                return Float.valueOf(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh30(int i2, byte b) {
        super(i2);
        this.h = b;
    }
}
