package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rnv {
    public final ArrayList a;
    public final nnv b;

    public rnv(ArrayList arrayList, nnv nnvVar) {
        this.a = arrayList;
        this.b = nnvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rnv)) {
            return false;
        }
        rnv rnvVar = (rnv) obj;
        return this.a.equals(rnvVar.a) && Intrinsics.f(this.b, rnvVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        nnv nnvVar = this.b;
        return iHashCode + (nnvVar == null ? 0 : nnvVar.hashCode());
    }

    public final String toString() {
        return "ServerDrivenUpsellContent(components=" + this.a + ", footer=" + this.b + ")";
    }
}
