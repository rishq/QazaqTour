package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.Violation;
import androidx.fragment.app.y;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hzd {
    public static final gzd a = gzd.c;

    public static gzd a(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                fragment.getParentFragmentManager().getClass();
            }
            fragment = fragment.getParentFragment();
        }
        return a;
    }

    public static void b(gzd gzdVar, Violation violation) {
        Fragment fragment = violation.b;
        String name = fragment.getClass().getName();
        Set set = gzdVar.a;
        if (set.contains(fzd.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in ".concat(name), violation);
        }
        if (set.contains(fzd.PENALTY_DEATH)) {
            om8 om8Var = new om8(name, violation, (byte) 20);
            if (!fragment.isAdded()) {
                om8Var.run();
                throw null;
            }
            Handler handler = fragment.getParentFragmentManager().x.d;
            if (Intrinsics.f(handler.getLooper(), Looper.myLooper())) {
                om8Var.run();
                throw null;
            }
            handler.post(om8Var);
        }
    }

    public static void c(Violation violation) {
        if (y.P(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(violation.b.getClass().getName()), violation);
        }
    }

    public static final void d(Fragment fragment, String str) {
        fragment.getClass();
        str.getClass();
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, str);
        c(fragmentReuseViolation);
        gzd gzdVarA = a(fragment);
        if (gzdVarA.a.contains(fzd.DETECT_FRAGMENT_REUSE) && e(gzdVarA, fragment.getClass(), FragmentReuseViolation.class)) {
            b(gzdVarA, fragmentReuseViolation);
        }
    }

    public static boolean e(gzd gzdVar, Class cls, Class cls2) {
        Set set = (Set) gzdVar.b.get(cls.getName());
        if (set == null) {
            return true;
        }
        if (!Intrinsics.f(cls2.getSuperclass(), Violation.class)) {
            if (CollectionsKt.O(cls2.getSuperclass(), set)) {
                return false;
            }
        }
        return !set.contains(cls2);
    }
}
