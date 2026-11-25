package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.text.LineBreakConfig;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.StartActivity;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class q6c {
    public static final bk a = new bk(15);

    public static final void a(c4o c4oVar, h4o h4oVar) throws Exception {
        c4oVar.getClass();
        h4oVar.getClass();
        c4oVar.e();
        h4oVar.c();
    }

    public static final void b(View view, a4e a4eVar) {
        Rect rect = new Rect(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        v90 v90Var = new v90(a4eVar, rect, marginLayoutParams != null ? new ViewGroup.MarginLayoutParams(marginLayoutParams) : null, (byte) 9);
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(view, v90Var);
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new n6c());
        }
    }

    public static void c(StartActivity startActivity) {
        qpy l530Var;
        roy.n(startActivity.getWindow(), false);
        Window window = startActivity.getWindow();
        c6j c6jVar = new c6j(startActivity.getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            l530Var = new m530(window, c6jVar);
        } else {
            l530Var = i >= 30 ? new l530(window, c6jVar) : new j530(window, c6jVar);
        }
        l530Var.g(false);
        Window window2 = startActivity.getWindow();
        window2.setStatusBarColor(0);
        window2.setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            window2.setNavigationBarContrastEnforced(false);
        }
    }

    public static ArrayList d(Context context) {
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService(ggz.ACTIVITY);
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = y9a.b;
        }
        ArrayList arrayListS = CollectionsKt.S(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : arrayListS) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList2.add(new nar(str2, runningAppProcessInfo.pid, runningAppProcessInfo.importance, Intrinsics.f(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    public static PackageInfo e(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }

    public static Object f(Bundle bundle, String str, Class cls) {
        return bundle.getParcelable(str, cls);
    }

    public static Object[] g(Bundle bundle, String str, Class cls) {
        return bundle.getParcelableArray(str, cls);
    }

    public static ArrayList h(Bundle bundle, String str, Class cls) {
        return bundle.getParcelableArrayList(str, cls);
    }

    public static String i() {
        if (Build.VERSION.SDK_INT >= 33) {
            String strMyProcessName = Process.myProcessName();
            strMyProcessName.getClass();
            return strMyProcessName;
        }
        String processName = Application.getProcessName();
        if (processName != null) {
            return processName;
        }
        String processName2 = isg.i;
        if (processName2 == null) {
            processName2 = Application.getProcessName();
            isg.i = processName2;
        }
        return processName2 != null ? processName2 : "";
    }

    public static Serializable j(Bundle bundle, String str, Class cls) {
        return bundle.getSerializable(str, cls);
    }

    public static final Serializable k(Bundle bundle, String str, Class cls) {
        bundle.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            return bundle.getSerializable(str, cls);
        }
        Serializable serializable = bundle.getSerializable(str);
        if (serializable != null) {
            return serializable;
        }
        return null;
    }

    public static SparseArray l(Bundle bundle, String str, Class cls) {
        return bundle.getSparseParcelableArray(str, cls);
    }

    public static final Pair m(i530 i530Var, f6t f6tVar) {
        zng zngVarN;
        int i = Build.VERSION.SDK_INT;
        f530 f530Var = i530Var.a;
        if (i >= 30) {
            zngVarN = f530Var.j(519);
            zngVarN.getClass();
        } else {
            zngVarN = f530Var.n();
            zngVarN.getClass();
        }
        return new Pair(Integer.valueOf(f6tVar == f6t.TOP ? zngVarN.b : 0), Integer.valueOf(f6tVar == f6t.BOTTOM ? zngVarN.d : 0));
    }

    public static final LayoutInflater n(View view) {
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.getClass();
        return layoutInflaterFrom;
    }

    public static final BoringLayout.Metrics o(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        return BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristic, true, null);
    }

    public static final boolean p(BoringLayout boringLayout) {
        return boringLayout.isFallbackLineSpacingEnabled();
    }

    public static final boolean q(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final boolean r(String str) {
        return !(str == null || StringsKt.T(str));
    }

    public static final boolean s(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect.intersect(new Rect(0, 0, view.getResources().getDisplayMetrics().widthPixels, view.getResources().getDisplayMetrics().heightPixels));
    }

    public static final double t(double d) {
        return new BigDecimal(String.valueOf(d)).setScale(1, RoundingMode.HALF_EVEN).doubleValue();
    }

    public static final void u(CursorAnchorInfo.Builder builder, zis zisVar) {
        builder.setEditorBoundsInfo(k47.a().setEditorBounds(o41.c0(zisVar)).setHandwritingBounds(o41.c0(zisVar)).build());
    }

    public static final void v(StaticLayout.Builder builder, int i, int i2) {
        builder.setLineBreakConfig(new LineBreakConfig.Builder().setLineBreakStyle(i).setLineBreakWordStyle(i2).build());
    }

    public static void w(Fragment fragment, ppy ppyVar, Function0 function0, int i) {
        int i2 = i & 4;
        bk bkVar = a;
        if (i2 != 0) {
            function0 = bkVar;
        }
        fragment.getClass();
        if (fragment.getView() == null) {
            return;
        }
        Context contextRequireContext = fragment.requireContext();
        contextRequireContext.getClass();
        CharSequence charSequenceJ = ppyVar.j(contextRequireContext);
        View view = fragment.getView();
        view.getClass();
        gow gowVarO = gow.o(view, charSequenceJ, -1);
        l73 l73VarF = gowVarO.f();
        l73VarF.getClass();
        l73VarF.setBackgroundResource(R.drawable.snackbar_background);
        if (function0 != bkVar) {
            gowVarO.p(new i6c(function0, (byte) 0));
        }
        Context contextRequireContext2 = fragment.requireContext();
        contextRequireContext2.getClass();
        TypedArray typedArrayObtainStyledAttributes = contextRequireContext2.obtainStyledAttributes(new int[]{R.attr.denaliColorTextPrimaryInverse});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, -65281);
        typedArrayObtainStyledAttributes.recycle();
        gowVarO.r(color);
        gowVarO.s();
        gowVarO.q(fragment.getResources().getDimensionPixelSize(R.dimen.snackbar_max_inline_action_width));
        gowVarO.k();
    }
}
