package defpackage;

import androidx.media3.common.a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wd2 {
    public final a a;
    public final lfg b;
    public final avy c;
    public final ark d;

    public wd2(n640 n640Var) {
        this.a = (a) n640Var.c;
        this.b = (lfg) n640Var.d;
        this.c = (avy) n640Var.e;
        this.d = (ark) n640Var.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wd2)) {
            return false;
        }
        wd2 wd2Var = (wd2) obj;
        return this.a.equals(wd2Var.a) && Objects.equals(this.b, wd2Var.b) && this.c.equals(wd2Var.c) && Objects.equals(this.d, wd2Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 961;
        lfg lfgVar = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (lfgVar == null ? 0 : lfgVar.hashCode())) * 31)) * 31;
        ark arkVar = this.d;
        return iHashCode2 + (arkVar != null ? arkVar.hashCode() : 0);
    }
}
