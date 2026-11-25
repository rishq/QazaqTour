package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xt8 implements dor {
    public dor a;

    public static void a(dor dorVar, dor dorVar2) {
        xt8 xt8Var = (xt8) dorVar;
        if (xt8Var.a == null) {
            xt8Var.a = dorVar2;
        } else {
            ea20.q();
        }
    }

    @Override // defpackage.eor
    public final Object get() {
        dor dorVar = this.a;
        if (dorVar != null) {
            return dorVar.get();
        }
        ea20.q();
        return null;
    }
}
