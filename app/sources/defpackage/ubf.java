package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ubf extends bcf {
    public final int a;
    public final zbf b;
    public final List c;

    public ubf(int i, zbf zbfVar, List list) {
        list.getClass();
        this.a = i;
        this.b = zbfVar;
        this.c = list;
    }

    @Override // defpackage.bcf
    public final zbf a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ubf)) {
            return false;
        }
        ubf ubfVar = (ubf) obj;
        return this.a == ubfVar.a && this.b == ubfVar.b && Intrinsics.f(this.c, ubfVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentSection(order=");
        sb.append(this.a);
        sb.append(", sectionType=");
        sb.append(this.b);
        sb.append(", subsections=");
        return u.l(")", sb, this.c);
    }
}
