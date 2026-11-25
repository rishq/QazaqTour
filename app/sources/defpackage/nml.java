package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nml implements l8i, ol20, ijf, iqu {
    public final gn3 b;
    public enl c;
    public final Bundle d;
    public k7i e;
    public final wml f;
    public final String g;
    public final Bundle h;
    public final ivf i = new ivf(this);
    public final v2y j = myh.b(new dae(this, 1));

    public nml(gn3 gn3Var, enl enlVar, Bundle bundle, k7i k7iVar, wml wmlVar, String str, Bundle bundle2) {
        this.b = gn3Var;
        this.c = enlVar;
        this.d = bundle;
        this.e = k7iVar;
        this.f = wmlVar;
        this.g = str;
        this.h = bundle2;
    }

    public final spu a() {
        return (spu) this.j.getValue();
    }

    public final void b(k7i k7iVar) {
        k7iVar.getClass();
        this.i.l(k7iVar);
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof nml)) {
            nml nmlVar = (nml) obj;
            Bundle bundle = nmlVar.d;
            ivf ivfVar = nmlVar.i;
            if (this.g.equals(nmlVar.g) && Intrinsics.f(this.c, nmlVar.c)) {
                ivf ivfVar2 = this.i;
                if (ivfVar2.e() != ivfVar.e() || ivfVar2.f() != ivfVar.f()) {
                    return false;
                }
                Bundle bundle2 = this.d;
                if (Intrinsics.f(bundle2, bundle)) {
                    return true;
                }
                if (bundle2 != null && (setKeySet = bundle2.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        if (!Intrinsics.f(bundle2.get(str), bundle != null ? bundle.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ijf
    public final hw6 getDefaultViewModelCreationExtras() {
        fgl fglVarC = this.i.c();
        gn3 gn3Var = this.b;
        Application applicationA = gn3Var != null ? gn3Var.a() : null;
        Application application = applicationA != null ? applicationA : null;
        if (application != null) {
            fglVarC.a.put(hl20.d, application);
        }
        return fglVarC;
    }

    @Override // defpackage.ijf
    public final il20 getDefaultViewModelProviderFactory() {
        return this.i.d();
    }

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        return this.i.e();
    }

    @Override // defpackage.iqu
    public final fqu getSavedStateRegistry() {
        return this.i.f();
    }

    @Override // defpackage.ol20
    public final ll20 getViewModelStore() {
        return this.i.h();
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.c.hashCode() + (this.g.hashCode() * 31);
        Bundle bundle = this.d;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        ivf ivfVar = this.i;
        return ivfVar.f().hashCode() + ((ivfVar.e().hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return this.i.toString();
    }
}
