package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class atb implements btb {
    public final vrb a;
    public final cj3 b;
    public final List c;

    public atb(vrb vrbVar, cj3 cj3Var, List list) {
        list.getClass();
        this.a = vrbVar;
        this.b = cj3Var;
        this.c = list;
    }

    @Override // defpackage.etb
    public final List a() {
        return this.c;
    }

    @Override // defpackage.btb
    public final ftb b(List list) {
        list.getClass();
        return new atb(this.a, this.b, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof atb)) {
            return false;
        }
        atb atbVar = (atb) obj;
        return this.a.equals(atbVar.a) && Intrinsics.f(this.b, atbVar.b) && Intrinsics.f(this.c, atbVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cj3 cj3Var = this.b;
        return this.c.hashCode() + ((iHashCode + (cj3Var == null ? 0 : cj3Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Park(park=");
        sb.append(this.a);
        sb.append(", bounds=");
        sb.append(this.b);
        sb.append(", trailIds=");
        return u.l(")", sb, this.c);
    }
}
