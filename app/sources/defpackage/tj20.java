package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.alltrails.alltrails.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class tj20 {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final int[] d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final gj20 e = new gj20();
    public static final ij20 f = new ij20();

    public static void a(View view, ViewGroup viewGroup) {
        viewGroup.getOverlay().add(view);
        gfj.f0((View) view.getParent(), viewGroup);
    }

    public static om20 b(View view) {
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            a = weakHashMap;
        }
        om20 om20Var = (om20) weakHashMap.get(view);
        if (om20Var != null) {
            return om20Var;
        }
        om20 om20Var2 = new om20(view);
        a.put(view, om20Var2);
        return om20Var2;
    }

    public static i530 c(i530 i530Var, View view) {
        WindowInsets windowInsetsG = i530Var.g();
        if (windowInsetsG == null) {
            return i530Var;
        }
        WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? rj20.a(view, windowInsetsG) : jj20.a(view, windowInsetsG);
        return !windowInsetsA.equals(windowInsetsG) ? i530.h(windowInsetsA, view) : i530Var;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return qj20.a(view);
        }
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] f(nl1 nl1Var) {
        return Build.VERSION.SDK_INT >= 31 ? sj20.a(nl1Var) : (String[]) nl1Var.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static n530 g(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return rj20.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new n530(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void h(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = pj20.a(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(pj20.a(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(pj20.a(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static i530 i(i530 i530Var, View view) {
        WindowInsets windowInsetsG = i530Var.g();
        if (windowInsetsG == null) {
            return i530Var;
        }
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsG);
        return !windowInsetsOnApplyWindowInsets.equals(windowInsetsG) ? i530.h(windowInsetsOnApplyWindowInsets, view) : i530Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wb6 j(View view, wb6 wb6Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + wb6Var + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return sj20.b(view, wb6Var);
        }
        mpy mpyVar = (mpy) view.getTag(R.id.tag_on_receive_content_listener);
        h6o h6oVar = e;
        if (mpyVar == null) {
            if (view instanceof h6o) {
                h6oVar = (h6o) view;
            }
            return h6oVar.a(wb6Var);
        }
        wb6 wb6VarA = mpy.a(view, wb6Var);
        if (wb6VarA == null) {
            return null;
        }
        if (view instanceof h6o) {
            h6oVar = (h6o) view;
        }
        return h6oVar.a(wb6VarA);
    }

    public static void k(View view, int i) {
        l(view, i);
        h(view, 0);
    }

    public static void l(View view, int i) {
        ArrayList arrayListE = e(view);
        for (int i2 = 0; i2 < arrayListE.size(); i2++) {
            if (((v7) arrayListE.get(i2)).a() == i) {
                arrayListE.remove(i2);
                return;
            }
        }
    }

    public static void m(View view, v7 v7Var, String str, t8 t8Var) {
        m7 m7Var;
        if (t8Var == null && str == null) {
            k(view, v7Var.a());
            return;
        }
        v7 v7Var2 = new v7(null, v7Var.b, str, t8Var, v7Var.c);
        View.AccessibilityDelegate accessibilityDelegateD = d(view);
        if (accessibilityDelegateD == null) {
            m7Var = null;
        } else {
            m7Var = accessibilityDelegateD instanceof l7 ? ((l7) accessibilityDelegateD).a : new m7(accessibilityDelegateD);
        }
        if (m7Var == null) {
            m7Var = new m7();
        }
        o(view, m7Var);
        l(view, v7Var2.a());
        e(view).add(v7Var2);
        h(view, 0);
    }

    public static void n(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            qj20.b(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    public static void o(View view, m7 m7Var) {
        if (m7Var == null && (d(view) instanceof l7)) {
            m7Var = new m7();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(m7Var == null ? null : m7Var.c);
    }

    public static void p(View view, CharSequence charSequence) {
        new hj20(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, (byte) 1).a(view, charSequence);
        ij20 ij20Var = f;
        if (charSequence == null) {
            ij20Var.b.remove(view);
            view.removeOnAttachStateChangeListener(ij20Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(ij20Var);
        } else {
            ij20Var.b.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(ij20Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(ij20Var);
            }
        }
    }
}
