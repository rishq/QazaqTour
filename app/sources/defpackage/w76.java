package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w76 extends mog implements u3p {
    public final g76 c;
    public final Function1 d;

    public w76(g76 g76Var, Function1 function1) {
        this.c = g76Var;
        this.d = function1;
    }

    public final boolean equals(Object obj) {
        w76 w76Var = obj instanceof w76 ? (w76) obj : null;
        return this.d == (w76Var != null ? w76Var.d : null);
    }

    @Override // defpackage.u3p
    public final Object h() {
        return new v76(this.c, this.d);
    }

    public final int hashCode() {
        return this.d.hashCode();
    }
}
