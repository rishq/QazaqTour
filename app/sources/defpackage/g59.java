package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class g59 extends hos {
    public static final /* synthetic */ dgh[] f = {new lkr(g59.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0), new lkr(g59.class, "annotations", "getAnnotations()Ljava/util/List;", 0)};
    public final t49 b;
    public final int c;
    public final ufh d;
    public final mos e;

    public g59(t49 t49Var, int i, ufh ufhVar, Function0 function0) {
        ufhVar.getClass();
        this.b = t49Var;
        this.c = i;
        this.d = ufhVar;
        this.e = oo3.N(null, function0);
        oo3.N(null, new f59(this, (byte) 0));
    }

    @Override // defpackage.vfh
    public final boolean D() {
        u2p u2pVarS = s();
        return (u2pVarS instanceof lc20) && ((lc20) u2pVarS).l != null;
    }

    @Override // defpackage.vfh
    public final boolean G() {
        u2p u2pVarS = s();
        lc20 lc20Var = u2pVarS instanceof lc20 ? (lc20) u2pVarS : null;
        if (lc20Var != null) {
            return y69.a(lc20Var);
        }
        return false;
    }

    @Override // defpackage.vfh
    public final ufh b() {
        return this.d;
    }

    @Override // defpackage.hos
    public final dos d() {
        return this.b;
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        throw null;
    }

    @Override // defpackage.vfh
    public final int getIndex() {
        return this.c;
    }

    @Override // defpackage.vfh
    public final String getName() {
        u2p u2pVarS = s();
        lc20 lc20Var = u2pVarS instanceof lc20 ? (lc20) u2pVarS : null;
        if (lc20Var != null && !lc20Var.h().N()) {
            ckl name = lc20Var.getName();
            name.getClass();
            if (!name.c) {
                return name.b();
            }
        }
        return null;
    }

    @Override // defpackage.vfh
    public final fgh getType() {
        vmh type = s().getType();
        type.getClass();
        b69 b69Var = new b69(type, new f59(this, (byte) 1), false);
        return this.d == ufh.INSTANCE ? b69Var : fos.Q(this.b, b69Var);
    }

    @Override // defpackage.hos
    public final boolean n() {
        u2p u2pVarS = s();
        lc20 lc20Var = u2pVarS instanceof lc20 ? (lc20) u2pVarS : null;
        return lc20Var != null && lc20Var.t0();
    }

    public final u2p s() {
        dgh dghVar = f[0];
        Object objInvoke = this.e.invoke();
        objInvoke.getClass();
        return (u2p) objInvoke;
    }
}
