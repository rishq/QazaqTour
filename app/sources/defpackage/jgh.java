package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jgh extends igh implements z210, v310 {
    public final lgh d;
    public final String e;
    public final rgh f;
    public final t310 g;
    public volatile List h;

    /* JADX WARN: Illegal instructions before constructor call */
    public jgh(lgh lghVar, t310 t310Var) {
        rgh rghVar;
        lghVar.getClass();
        String strB = t310Var.getName().b();
        strB.getClass();
        sc20 sc20VarS = t310Var.s();
        sc20VarS.getClass();
        int i = kgh.a[sc20VarS.ordinal()];
        if (i == 1) {
            rghVar = rgh.INVARIANT;
        } else if (i == 2) {
            rghVar = rgh.IN;
        } else {
            if (i != 3) {
                k530.a();
                throw null;
            }
            rghVar = rgh.OUT;
        }
        t310Var.p();
        this(t310Var, lghVar, strB, rghVar);
        List upperBounds = t310Var.getUpperBounds();
        upperBounds.getClass();
        List list = upperBounds;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new b69((vmh) it.next(), null));
        }
        this.h = arrayList;
    }

    @Override // defpackage.igh
    public final String b() {
        return this.e;
    }

    @Override // defpackage.igh
    public final List getUpperBounds() {
        List list = this.h;
        if (list != null) {
            return list;
        }
        Intrinsics.l("upperBounds");
        throw null;
    }

    @Override // defpackage.igh
    public final rgh k() {
        return this.f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jgh(lgh lghVar, String str, rgh rghVar) {
        this(null, lghVar, str, rghVar);
        str.getClass();
        rghVar.getClass();
    }

    public jgh(t310 t310Var, lgh lghVar, String str, rgh rghVar) {
        super(lghVar);
        this.d = lghVar;
        this.e = str;
        this.f = rghVar;
        this.g = t310Var;
    }
}
