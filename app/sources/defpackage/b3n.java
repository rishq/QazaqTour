package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b3n {
    public final Integer a;
    public final Integer b;
    public final List c;

    public b3n(Integer num, Integer num2, List list) {
        list.getClass();
        this.a = num;
        this.b = num2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3n)) {
            return false;
        }
        b3n b3nVar = (b3n) obj;
        return Intrinsics.f(this.a, b3nVar.a) && Intrinsics.f(this.b, b3nVar.b) && Intrinsics.f(this.c, b3nVar.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return this.c.hashCode() + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NigelTaskProgress(schemaVersion=");
        sb.append(this.a);
        sb.append(", progress=");
        sb.append(this.b);
        sb.append(", messages=");
        return u.l(")", sb, this.c);
    }
}
