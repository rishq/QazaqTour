package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bvg implements y210 {
    public final LinkedHashSet b;
    public final v2y c;

    public bvg(LinkedHashSet linkedHashSet) {
        t210.c.getClass();
        t210 t210Var = t210.d;
        t210Var.getClass();
        isg.a0(oua.a(gua.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), t210Var, this, y9a.b, false);
        this.c = myh.b(new bw2(this, (byte) 21));
        this.b = linkedHashSet;
    }

    @Override // defpackage.y210
    public final do4 C() {
        return null;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return false;
    }

    @Override // defpackage.y210
    public final Collection c() {
        return (List) this.c.getValue();
    }

    @Override // defpackage.y210
    public final zkh d() {
        throw null;
    }

    @Override // defpackage.y210
    public final List getParameters() {
        return y9a.b;
    }

    public final String toString() {
        return "IntegerLiteralType".concat("[" + CollectionsKt.b0(this.b, ",", null, null, a29.E, 30) + ']');
    }
}
