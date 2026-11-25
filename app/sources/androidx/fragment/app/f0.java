package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import ch.qos.logback.core.CoreConstants;
import defpackage.iww;
import defpackage.jww;
import defpackage.mww;
import defpackage.nww;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {
    public mww a;
    public jww b;
    public final Fragment c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public final a0 l;

    public f0(mww mwwVar, jww jwwVar, a0 a0Var) {
        mwwVar.getClass();
        jwwVar.getClass();
        Fragment fragment = a0Var.c;
        mwwVar.getClass();
        jwwVar.getClass();
        this.a = mwwVar;
        this.b = jwwVar;
        this.c = fragment;
        this.d = new ArrayList();
        this.i = true;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.k = arrayList;
        this.l = a0Var;
    }

    public final void a(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.h = false;
        if (this.e) {
            return;
        }
        this.e = true;
        if (this.j.isEmpty()) {
            b();
            return;
        }
        Iterator it = CollectionsKt.M0(this.k).iterator();
        while (it.hasNext()) {
            ((iww) it.next()).a(viewGroup);
        }
    }

    public final void b() {
        this.h = false;
        if (!this.f) {
            if (y.P(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.c.mTransitioning = false;
        this.l.k();
    }

    public final void c(iww iwwVar) {
        iwwVar.getClass();
        ArrayList arrayList = this.j;
        if (arrayList.remove(iwwVar) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(mww mwwVar, jww jwwVar) {
        mwwVar.getClass();
        jwwVar.getClass();
        int i = nww.a[jwwVar.ordinal()];
        Fragment fragment = this.c;
        if (i == 1) {
            if (this.a == mww.REMOVED) {
                if (y.P(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.b + " to ADDING.");
                }
                this.a = mww.VISIBLE;
                this.b = jww.ADDING;
                this.i = true;
                return;
            }
            return;
        }
        if (i == 2) {
            if (y.P(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.a + " -> REMOVED. mLifecycleImpact  = " + this.b + " to REMOVING.");
            }
            this.a = mww.REMOVED;
            this.b = jww.REMOVING;
            this.i = true;
            return;
        }
        if (i == 3 && this.a != mww.REMOVED) {
            if (y.P(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.a + " -> " + mwwVar + CoreConstants.DOT);
            }
            this.a = mwwVar;
        }
    }

    public final String toString() {
        StringBuilder sbU = defpackage.u.u("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbU.append(this.a);
        sbU.append(" lifecycleImpact = ");
        sbU.append(this.b);
        sbU.append(" fragment = ");
        sbU.append(this.c);
        sbU.append(CoreConstants.CURLY_RIGHT);
        return sbU.toString();
    }
}
