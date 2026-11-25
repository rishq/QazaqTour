package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r7a {
    public final eaz a;
    public nh60 b;
    public final Map c;
    public final List d;

    public r7a(eaz eazVar, q7a q7aVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        eazVar.getClass();
        this.a = eazVar;
        this.b = q7aVar;
        this.c = linkedHashMap;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r7a)) {
            return false;
        }
        r7a r7aVar = (r7a) obj;
        return Intrinsics.f(this.a, r7aVar.a) && this.b.equals(r7aVar.b) && this.c.equals(r7aVar.c) && this.d.equals(r7aVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + yjx.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "TraceRecord(traceIdentifier=" + this.a + ", state=" + this.b + ", attributes=" + this.c + ", events=" + this.d + ")";
    }
}
