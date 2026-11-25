package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ex2 implements m64 {
    public final dx2[] b;

    public ex2(dx2[] dx2VarArr) {
        this.b = dx2VarArr;
    }

    @Override // defpackage.m64
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (dx2 dx2Var : this.b) {
            ij9 ij9Var = dx2Var.i;
            if (ij9Var == null) {
                Intrinsics.l("handle");
                throw null;
            }
            ij9Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.b + ']';
    }
}
