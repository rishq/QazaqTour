package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class r5 extends kl20 implements il20 {
    public final fqu a;
    public final m7i b;
    public final Bundle c;

    public r5(iqu iquVar, Bundle bundle) {
        iquVar.getClass();
        this.a = iquVar.getSavedStateRegistry();
        this.b = iquVar.getLifecycle();
        this.c = bundle;
    }

    @Override // defpackage.il20
    public final bl20 a(Class cls, fgl fglVar) {
        String str = (String) fglVar.a.get(s0f.g);
        if (str == null) {
            k530.f("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        fqu fquVar = this.a;
        if (fquVar == null) {
            return e(str, cls, uq50.z(fglVar));
        }
        fquVar.getClass();
        m7i m7iVar = this.b;
        m7iVar.getClass();
        tpu tpuVarX = isg.x(fquVar, m7iVar, str, this.c);
        bl20 bl20VarE = e(str, cls, tpuVarX.c);
        bl20VarE.b.a("androidx.lifecycle.savedstate.vm.tag", tpuVarX);
        return bl20VarE;
    }

    @Override // defpackage.il20
    public final bl20 c(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            k530.l("Local and anonymous classes can not be ViewModels");
            return null;
        }
        m7i m7iVar = this.b;
        if (m7iVar == null) {
            k530.o("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        fqu fquVar = this.a;
        fquVar.getClass();
        m7iVar.getClass();
        tpu tpuVarX = isg.x(fquVar, m7iVar, canonicalName, this.c);
        bl20 bl20VarE = e(canonicalName, cls, tpuVarX.c);
        bl20VarE.b.a("androidx.lifecycle.savedstate.vm.tag", tpuVarX);
        return bl20VarE;
    }

    @Override // defpackage.kl20
    public final void d(bl20 bl20Var) {
        fqu fquVar = this.a;
        if (fquVar != null) {
            m7i m7iVar = this.b;
            m7iVar.getClass();
            isg.q(bl20Var, fquVar, m7iVar);
        }
    }

    public abstract bl20 e(String str, Class cls, spu spuVar);
}
