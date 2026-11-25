package defpackage;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xp00 {
    public static final oq2 a = new oq2();
    public static final ThreadLocal b = new ThreadLocal();
    public static final ArrayList c = new ArrayList();

    public static void a(lp00 lp00Var, ViewGroup viewGroup) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (lp00Var == null) {
            lp00Var = a;
        }
        lp00 lp00VarClone = lp00Var.clone();
        e(lp00VarClone, viewGroup);
        muu.e(viewGroup);
        d(lp00VarClone, viewGroup);
    }

    public static j52 b() {
        j52 j52Var;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (j52Var = (j52) weakReference.get()) != null) {
            return j52Var;
        }
        j52 j52Var2 = new j52(0);
        threadLocal.set(new WeakReference(j52Var2));
        return j52Var2;
    }

    public static void c(muu muuVar) {
        ViewGroup viewGroupD = muuVar.d();
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroupD)) {
            return;
        }
        muu muuVarC = muu.c(viewGroupD);
        oq2 oq2Var = a;
        if (oq2Var == null) {
            if (muuVarC != null) {
                muuVarC.b();
            }
            muuVar.a();
        } else {
            arrayList.add(viewGroupD);
            lp00 lp00VarClone = oq2Var.clone();
            e(lp00VarClone, viewGroupD);
            muuVar.a();
            d(lp00VarClone, viewGroupD);
        }
    }

    public static void d(lp00 lp00Var, ViewGroup viewGroup) {
        if (lp00Var == null || viewGroup == null) {
            return;
        }
        wp00 wp00Var = new wp00(lp00Var, viewGroup);
        viewGroup.addOnAttachStateChangeListener(wp00Var);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(wp00Var);
    }

    public static void e(lp00 lp00Var, ViewGroup viewGroup) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((lp00) it.next()).A(viewGroup);
            }
        }
        if (lp00Var != null) {
            lp00Var.h(viewGroup, true);
        }
        muu muuVarC = muu.c(viewGroup);
        if (muuVarC != null) {
            muuVarC.b();
        }
    }
}
