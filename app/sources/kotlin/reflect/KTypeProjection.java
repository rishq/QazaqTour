package kotlin.reflect;

import defpackage.fgh;
import defpackage.k530;
import defpackage.mgh;
import defpackage.ngh;
import defpackage.rgh;
import defpackage.wg3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/reflect/KTypeProjection;", "", "c", "mgh", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class KTypeProjection {
    public static final mgh c = new mgh(null);
    public static final KTypeProjection d = new KTypeProjection(null, null);
    public final rgh a;
    public final fgh b;

    public KTypeProjection(fgh fghVar, rgh rghVar) {
        String str;
        this.a = rghVar;
        this.b = fghVar;
        if ((rghVar == null) == (fghVar == null)) {
            return;
        }
        if (rghVar == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + rghVar + " requires type to be specified.";
        }
        wg3.l(str);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KTypeProjection)) {
            return false;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) obj;
        return this.a == kTypeProjection.a && Intrinsics.f(this.b, kTypeProjection.b);
    }

    public final int hashCode() {
        rgh rghVar = this.a;
        int iHashCode = (rghVar == null ? 0 : rghVar.hashCode()) * 31;
        fgh fghVar = this.b;
        return iHashCode + (fghVar != null ? fghVar.hashCode() : 0);
    }

    public final String toString() {
        rgh rghVar = this.a;
        int i = rghVar == null ? -1 : ngh.a[rghVar.ordinal()];
        if (i == -1) {
            return "*";
        }
        fgh fghVar = this.b;
        if (i == 1) {
            return String.valueOf(fghVar);
        }
        if (i == 2) {
            return "in " + fghVar;
        }
        if (i != 3) {
            k530.a();
            return null;
        }
        return "out " + fghVar;
    }
}
