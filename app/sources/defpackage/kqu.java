package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kqu extends kl20 implements il20 {
    public final Application a;
    public final hl20 b;
    public final Bundle c;
    public final m7i d;
    public final fqu e;

    public kqu(Application application, iqu iquVar, Bundle bundle) {
        hl20 hl20Var;
        this.e = iquVar.getSavedStateRegistry();
        this.d = iquVar.getLifecycle();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            hl20Var = hl20.c;
            if (hl20Var == null) {
                hl20Var = new hl20(application);
                hl20.c = hl20Var;
            }
        } else {
            hl20Var = new hl20(null);
        }
        this.b = hl20Var;
    }

    @Override // defpackage.il20
    public final bl20 a(Class cls, fgl fglVar) {
        igu iguVar = s0f.g;
        LinkedHashMap linkedHashMap = fglVar.a;
        String str = (String) linkedHashMap.get(iguVar);
        if (str == null) {
            k530.f("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(uq50.c) == null || linkedHashMap.get(uq50.d) == null) {
            if (this.d != null) {
                return e(cls, str);
            }
            k530.f("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(hl20.d);
        boolean zIsAssignableFrom = ta1.class.isAssignableFrom(cls);
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? lqu.c(lqu.b, cls) : lqu.c(lqu.a, cls);
        if (constructorC == null) {
            return this.b.a(cls, fglVar);
        }
        return (!zIsAssignableFrom || application == null) ? lqu.d(cls, constructorC, uq50.z(fglVar)) : lqu.d(cls, constructorC, application, uq50.z(fglVar));
    }

    @Override // defpackage.il20
    public final bl20 b(ceh cehVar, fgl fglVar) {
        cehVar.getClass();
        return a(vbh.E(cehVar), fglVar);
    }

    @Override // defpackage.il20
    public final bl20 c(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(cls, canonicalName);
        }
        k530.l("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.kl20
    public final void d(bl20 bl20Var) {
        m7i m7iVar = this.d;
        if (m7iVar != null) {
            fqu fquVar = this.e;
            fquVar.getClass();
            isg.q(bl20Var, fquVar, m7iVar);
        }
    }

    public final bl20 e(Class cls, String str) {
        m7i m7iVar = this.d;
        if (m7iVar == null) {
            k530.o("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = ta1.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorC = (!zIsAssignableFrom || application == null) ? lqu.c(lqu.b, cls) : lqu.c(lqu.a, cls);
        if (constructorC == null) {
            if (application != null) {
                return this.b.c(cls);
            }
            jl20 jl20Var = jl20.a;
            if (jl20Var == null) {
                jl20Var = new jl20();
                jl20.a = jl20Var;
            }
            return jl20Var.c(cls);
        }
        fqu fquVar = this.e;
        fquVar.getClass();
        tpu tpuVarX = isg.x(fquVar, m7iVar, str, this.c);
        spu spuVar = tpuVarX.c;
        bl20 bl20VarD = (!zIsAssignableFrom || application == null) ? lqu.d(cls, constructorC, spuVar) : lqu.d(cls, constructorC, application, spuVar);
        bl20VarD.b.a("androidx.lifecycle.savedstate.vm.tag", tpuVarX);
        return bl20VarD;
    }

    public kqu() {
        this.b = new hl20(null);
    }
}
