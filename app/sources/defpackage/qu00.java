package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qu00 {
    public final guy a;
    public final List b;
    public final List c;
    public final String d;

    public qu00(guy guyVar, List list, List list2, String str) {
        list.getClass();
        list2.getClass();
        this.a = guyVar;
        this.b = list;
        this.c = list2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qu00)) {
            return false;
        }
        qu00 qu00Var = (qu00) obj;
        return Intrinsics.f(this.a, qu00Var.a) && Intrinsics.f(this.b, qu00Var.b) && Intrinsics.f(this.c, qu00Var.c) && Intrinsics.f(this.d, qu00Var.d);
    }

    public final int hashCode() {
        guy guyVar = this.a;
        int iB = fbu.b(fbu.b((guyVar == null ? 0 : guyVar.hashCode()) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "TripAssistantIntakeSelections(timeOfYear=" + this.a + ", difficulties=" + this.b + ", features=" + this.c + ", additionalNotes=" + this.d + ")";
    }
}
