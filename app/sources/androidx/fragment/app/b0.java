package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import defpackage.qfu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public z d;

    public final void a(Fragment fragment) {
        if (this.a.contains(fragment)) {
            qfu.h(fragment, "Fragment already added: ");
            return;
        }
        synchronized (this.a) {
            this.a.add(fragment);
        }
        fragment.mAdded = true;
    }

    public final Fragment b(String str) {
        a0 a0Var = (a0) this.b.get(str);
        if (a0Var != null) {
            return a0Var.c;
        }
        return null;
    }

    public final Fragment c(String str) {
        Fragment fragmentFindFragmentByWho;
        for (a0 a0Var : this.b.values()) {
            if (a0Var != null && (fragmentFindFragmentByWho = a0Var.c.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (a0 a0Var : this.b.values()) {
            if (a0Var != null) {
                arrayList.add(a0Var);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (a0 a0Var : this.b.values()) {
            if (a0Var != null) {
                arrayList.add(a0Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList;
        if (this.a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.a) {
            arrayList = new ArrayList(this.a);
        }
        return arrayList;
    }

    public final void g(a0 a0Var) {
        Fragment fragment = a0Var.c;
        String str = fragment.mWho;
        HashMap map = this.b;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.mWho, a0Var);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            boolean z = fragment.mRetainInstance;
            z zVar = this.d;
            if (z) {
                zVar.B6(fragment);
            } else {
                zVar.F6(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (y.P(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public final void h(a0 a0Var) {
        Fragment fragment = a0Var.c;
        if (fragment.mRetainInstance) {
            this.d.F6(fragment);
        }
        String str = fragment.mWho;
        HashMap map = this.b;
        if (map.get(str) == a0Var && ((a0) map.put(fragment.mWho, null)) != null && y.P(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    public final Bundle i(Bundle bundle, String str) {
        HashMap map = this.c;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }
}
