package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r9v {
    public final String a;
    public final List b;
    public final ArrayList c;

    public r9v(String str, List list, ArrayList arrayList) {
        list.getClass();
        this.a = str;
        this.b = list;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9v)) {
            return false;
        }
        r9v r9vVar = (r9v) obj;
        return Intrinsics.f(this.a, r9vVar.a) && Intrinsics.f(this.b, r9vVar.b) && this.c.equals(r9vVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        return this.c.hashCode() + fbu.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SectionPage(title=");
        sb.append(this.a);
        sb.append(", serverAssignedExperiments=");
        sb.append(this.b);
        sb.append(", sections=");
        return jwo.k(")", sb, this.c);
    }
}
