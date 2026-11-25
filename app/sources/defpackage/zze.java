package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zze extends iyi {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ a0f b;

    public zze(ArrayList arrayList, a0f a0fVar) {
        this.a = arrayList;
        this.b = a0fVar;
    }

    @Override // defpackage.iyi
    public final void m(fw3 fw3Var) {
        fw3Var.getClass();
        rqo.r(fw3Var, null);
        this.a.add(fw3Var);
    }

    @Override // defpackage.iyi
    public final void p(fw3 fw3Var, fw3 fw3Var2) {
        throw new IllegalStateException(("Conflict in scope of " + this.b.b + ": " + fw3Var + " vs " + fw3Var2).toString());
    }
}
