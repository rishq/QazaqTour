package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rdv {
    public final cpy a;
    public final List b;
    public final int c;

    public rdv(cpy cpyVar, vei veiVar, int i) {
        cpyVar.getClass();
        veiVar.getClass();
        this.a = cpyVar;
        this.b = veiVar;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rdv)) {
            return false;
        }
        rdv rdvVar = (rdv) obj;
        return Intrinsics.f(this.a, rdvVar.a) && Intrinsics.f(this.b, rdvVar.b) && this.c == rdvVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fbu.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SegmentedRow(label=");
        sb.append(this.a);
        sb.append(", options=");
        sb.append(this.b);
        sb.append(", selectedIndex=");
        return d6e.q(sb, ")", this.c);
    }
}
