package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a6u {
    public final ArrayList a;
    public final xxw b;

    public a6u(ArrayList arrayList, xxw xxwVar) {
        this.a = arrayList;
        this.b = xxwVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a6u)) {
            return false;
        }
        a6u a6uVar = (a6u) obj;
        return this.a.equals(a6uVar.a) && Intrinsics.f(this.b, a6uVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        xxw xxwVar = this.b;
        return iHashCode + (xxwVar == null ? 0 : xxwVar.hashCode());
    }

    public final String toString() {
        return "RouteSummaryData(itinerary=" + this.a + ", splitResult=" + this.b + ")";
    }
}
