package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s4p implements w4p {
    public final String a;
    public final v4p b;
    public final List c;

    public s4p(String str, v4p v4pVar, List list) {
        v4pVar.getClass();
        list.getClass();
        this.a = str;
        this.b = v4pVar;
        this.c = list;
    }

    @Override // defpackage.w4p
    public final v4p a() {
        return this.b;
    }

    @Override // defpackage.w4p
    public final String b() {
        return this.a;
    }

    @Override // defpackage.w4p
    public final List c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s4p)) {
            return false;
        }
        s4p s4pVar = (s4p) obj;
        return this.a.equals(s4pVar.a) && this.b == s4pVar.b && Intrinsics.f(this.c, s4pVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String strS = tsi.S(this.a);
        StringBuilder sb = new StringBuilder("Closure(sectionTitle=");
        sb.append(strS);
        sb.append(", sectionType=");
        sb.append(this.b);
        sb.append(", alerts=");
        return u.l(")", sb, this.c);
    }
}
