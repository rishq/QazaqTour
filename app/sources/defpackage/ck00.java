package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ck00 {
    public final boolean a;
    public final tsi b;

    public ck00(boolean z, tsi tsiVar) {
        this.a = z;
        this.b = tsiVar;
    }

    public final List a() {
        olv olvVarA = slv.a(new r51(this, null, (byte) 3));
        if (!olvVarA.hasNext()) {
            return y9a.b;
        }
        Object next = olvVarA.next();
        if (!olvVarA.hasNext()) {
            return a.c(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (olvVarA.hasNext()) {
            arrayList.add(olvVarA.next());
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck00)) {
            return false;
        }
        ck00 ck00Var = (ck00) obj;
        return this.a == ck00Var.a && this.b.equals(ck00Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TrailShareItemModel(selected=" + this.a + ", image=" + this.b + ")";
    }
}
