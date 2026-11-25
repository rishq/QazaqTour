package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tq00 implements sq00 {
    public final Set a;
    public final qv2 b;
    public final br00 c;

    public tq00(Set set, qv2 qv2Var, br00 br00Var) {
        this.a = set;
        this.b = qv2Var;
        this.c = br00Var;
    }

    public final g7 a(String str, zaa zaaVar, vo00 vo00Var) {
        Set set = this.a;
        if (set.contains(zaaVar)) {
            return new g7(this.b, str, zaaVar, vo00Var, this.c);
        }
        i1f.o("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{zaaVar, set});
        return null;
    }
}
