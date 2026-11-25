package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r5y {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public r5y(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public static final r5y a(q0e q0eVar, String str) {
        return scj.P(new isx(q0eVar), str);
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5y)) {
            return false;
        }
        r5y r5yVar = (r5y) obj;
        if (!this.a.equals(r5yVar.a) || !this.b.equals(r5yVar.b) || !Intrinsics.f(this.c, r5yVar.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = r5yVar.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + yjx.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        Collection collectionB0;
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(qej.N(CollectionsKt.B0(this.b.values(), new lsw((byte) 6))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(qej.N(this.c));
        sb.append("\n            |    indices = {");
        Set set = this.d;
        if (set == null || (collectionB0 = CollectionsKt.B0(set, new lsw((byte) 7))) == null) {
            collectionB0 = y9a.b;
        }
        sb.append(qej.N(collectionB0));
        sb.append("\n            |}\n        ");
        return ndx.d(sb.toString());
    }
}
