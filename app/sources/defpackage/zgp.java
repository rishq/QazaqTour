package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zgp implements ehp {
    public final String a;
    public final ArrayList b;
    public final pip c;

    public zgp(String str, ArrayList arrayList, pip pipVar) {
        this.a = str;
        this.b = arrayList;
        this.c = pipVar;
        bhp bhpVar = bhp.Gallery;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zgp)) {
            return false;
        }
        zgp zgpVar = (zgp) obj;
        return this.a.equals(zgpVar.a) && this.b.equals(zgpVar.b) && Intrinsics.f(this.c, zgpVar.c);
    }

    public final int hashCode() {
        int iC = jwo.c(this.b, this.a.hashCode() * 31, 31);
        pip pipVar = this.c;
        return iC + (pipVar == null ? 0 : pipVar.hashCode());
    }

    public final String toString() {
        return "PlanYourVisit(title=" + tsi.S(this.a) + ", links=" + this.b + ", photo=" + this.c + ")";
    }
}
