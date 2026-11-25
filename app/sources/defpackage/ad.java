package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ad extends cd {
    public final int a;
    public final z8v b;
    public final List c;
    public final boolean d;
    public final int e;

    public ad(int i, z8v z8vVar, List list, boolean z, int i2) {
        z8vVar.getClass();
        list.getClass();
        this.a = i;
        this.b = z8vVar;
        this.c = list;
        this.d = z;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad)) {
            return false;
        }
        ad adVar = (ad) obj;
        return this.a == adVar.a && this.b == adVar.b && Intrinsics.f(this.c, adVar.c) && this.d == adVar.d && this.e == adVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + jg3.b(fbu.b((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SectionHeader(nameResId=");
        sb.append(this.a);
        sb.append(", sectionHeaderType=");
        sb.append(this.b);
        sb.append(", items=");
        sb.append(this.c);
        sb.append(", showShowAll=");
        sb.append(this.d);
        sb.append(", dataCount=");
        return d6e.q(sb, ")", this.e);
    }
}
