package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xu2 {
    public final l1v a;
    public final List b;
    public final List c;
    public final pb2 d;
    public final int e;
    public final int f;
    public final int g;
    public final e9x h;
    public final String i;
    public final long j;
    public final boolean k;

    public xu2(l1v l1vVar, List list, List list2, pb2 pb2Var, int i, int i2, int i3, e9x e9xVar, String str, long j, boolean z) {
        this.a = l1vVar;
        if (list == null) {
            k530.j("Null resolvedLinks");
            throw null;
        }
        this.b = list;
        if (list2 == null) {
            k530.j("Null resolvedEvents");
            throw null;
        }
        this.c = list2;
        if (pb2Var == null) {
            k530.j("Null attributes");
            throw null;
        }
        this.d = pb2Var;
        this.e = i;
        this.f = i2;
        this.g = i3;
        if (e9xVar == null) {
            k530.j("Null status");
            throw null;
        }
        this.h = e9xVar;
        if (str == null) {
            k530.j("Null name");
            throw null;
        }
        this.i = str;
        this.j = j;
        this.k = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xu2) {
            xu2 xu2Var = (xu2) obj;
            if (this.a == xu2Var.a && this.b.equals(xu2Var.b) && this.c.equals(xu2Var.c) && this.d.equals(xu2Var.d) && this.e == xu2Var.e && this.f == xu2Var.f && this.g == xu2Var.g && this.h.equals(xu2Var.h) && this.i.equals(xu2Var.i) && this.j == xu2Var.j && this.k == xu2Var.k) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode()) * 1000003;
        long j = this.j;
        return (this.k ? 1231 : 1237) ^ ((iHashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanData{spanContext=");
        l1v l1vVar = this.a;
        sb.append(l1vVar.b);
        sb.append(", parentSpanContext=");
        sb.append(l1vVar.c);
        sb.append(", resource=");
        sb.append(l1vVar.g);
        sb.append(", instrumentationScopeInfo=");
        sb.append(l1vVar.h);
        sb.append(", name=");
        sb.append(this.i);
        sb.append(", kind=");
        sb.append(l1vVar.e);
        sb.append(", startEpochNanos=");
        sb.append(l1vVar.i);
        sb.append(", endEpochNanos=");
        sb.append(this.j);
        sb.append(", attributes=");
        sb.append(this.d);
        sb.append(", totalAttributeCount=");
        sb.append(this.e);
        sb.append(", events=");
        sb.append(this.c);
        sb.append(", totalRecordedEvents=");
        sb.append(this.f);
        sb.append(", links=");
        sb.append(this.b);
        sb.append(", totalRecordedLinks=");
        sb.append(this.g);
        sb.append(", status=");
        sb.append(this.h);
        sb.append(", hasEnded=");
        return u.m("}", sb, this.k);
    }
}
