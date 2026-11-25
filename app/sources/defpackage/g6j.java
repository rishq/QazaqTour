package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g6j {
    public final t60 a;

    public g6j(t60 t60Var) {
        this.a = t60Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:34:0x0055  */
    public final f6j a(kpc kpcVar, thj thjVar) {
        boolean z;
        l0u l0uVarV;
        gtq gtqVar;
        int i = f8w.b;
        azt aztVar = null;
        t60 t60Var = this.a;
        boolean zA = f8w.a(t60Var != null ? t60Var.h : null, kpcVar, thjVar);
        boolean z2 = thjVar instanceof ci00;
        boolean z3 = false;
        if (z2) {
            if (t60Var == null) {
                gtqVar = null;
                break;
            }
            Iterator it = t60Var.m.iterator();
            do {
                if (!it.hasNext()) {
                    gtqVar = null;
                    break;
                }
                b80 b80Var = (b80) it.next();
                gtqVar = b80Var instanceof gtq ? (gtq) b80Var : null;
            } while (gtqVar == null);
            if (gtqVar == null) {
                z = true;
            } else {
                z = false;
            }
        } else if (thjVar instanceof bi00) {
            z = true;
        } else {
            if (!(thjVar instanceof di00)) {
                k530.a();
                return null;
            }
            z = false;
        }
        if (z2) {
            if (t60Var != null && (l0uVarV = baj.V(t60Var)) != null) {
                aztVar = l0uVarV.a;
            }
            if (aztVar == null) {
                z3 = true;
            }
        } else if (thjVar instanceof bi00) {
            z3 = true;
        } else if (!(thjVar instanceof di00)) {
            k530.a();
            return null;
        }
        return (zA || z || z3) ? new d6j(this, zA, z, z3) : new e6j(this);
    }
}
