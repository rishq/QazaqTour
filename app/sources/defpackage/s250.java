package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s250 extends y350 {
    @Override // defpackage.y350
    public final void a(long j, Object obj) {
        l240 l240Var = (l240) ((ay40) xo50.g(j, obj));
        if (l240Var.b) {
            l240Var.b = false;
        }
    }

    @Override // defpackage.y350
    public final void b(Object obj, long j, Object obj2) {
        ay40 ay40VarM = (ay40) xo50.g(j, obj);
        ay40 ay40Var = (ay40) xo50.g(j, obj2);
        int size = ay40VarM.size();
        int size2 = ay40Var.size();
        if (size > 0 && size2 > 0) {
            if (!((l240) ay40VarM).b) {
                ay40VarM = ay40VarM.m(size2 + size);
            }
            ay40VarM.addAll(ay40Var);
        }
        if (size > 0) {
            ay40Var = ay40VarM;
        }
        xo50.i(obj, j, ay40Var);
    }
}
