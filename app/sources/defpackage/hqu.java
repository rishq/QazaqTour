package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hqu {
    public final iqu a;
    public final de1 b;
    public boolean e;
    public Bundle f;
    public boolean g;
    public final dbu c = new dbu(4);
    public final LinkedHashMap d = new LinkedHashMap();
    public boolean h = true;

    public hqu(iqu iquVar, de1 de1Var) {
        this.a = iquVar;
        this.b = de1Var;
    }

    public final Bundle a(String str) {
        if (!this.g) {
            k530.f("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = this.f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleL = bundle.containsKey(str) ? x9j.L(bundle, str) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            this.f = null;
        }
        return bundleL;
    }

    public final equ b(String str) {
        equ equVar;
        synchronized (this.c) {
            Iterator it = this.d.entrySet().iterator();
            do {
                equVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                equ equVar2 = (equ) entry.getValue();
                if (Intrinsics.f(str2, str)) {
                    equVar = equVar2;
                }
            } while (equVar == null);
        }
        return equVar;
    }

    public final boolean c() {
        return this.h;
    }

    public final void d() {
        iqu iquVar = this.a;
        if (iquVar.getLifecycle().b() != k7i.INITIALIZED) {
            k530.f("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                k530.f("SavedStateRegistry was already attached.");
                return;
            }
            this.b.invoke();
            iquVar.getLifecycle().a(new cxd(this, (byte) 5));
            this.e = true;
        }
    }

    public final void e(Bundle bundle) {
        if (!this.e) {
            d();
        }
        iqu iquVar = this.a;
        if (iquVar.getLifecycle().b().isAtLeast(k7i.STARTED)) {
            bwm.m(iquVar.getLifecycle().b(), "performRestore cannot be called when owner is ");
            return;
        }
        if (this.g) {
            k530.f("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleL = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleL = x9j.L(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        this.f = bundleL;
        this.g = true;
    }

    public final void f(Bundle bundle) {
        bundle.getClass();
        aaa.b.getClass();
        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            bundleX.putAll(bundle2);
        }
        synchronized (this.c) {
            try {
                for (Map.Entry entry : this.d.entrySet()) {
                    waj.e0(bundleX, (String) entry.getKey(), ((equ) entry.getValue()).a());
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bundleX.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleX);
    }

    public final void g(String str, equ equVar) {
        equVar.getClass();
        synchronized (this.c) {
            if (this.d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.d.put(str, equVar);
            Unit unit = Unit.a;
        }
    }

    public final void h(String str) {
        synchronized (this.c) {
        }
    }
}
