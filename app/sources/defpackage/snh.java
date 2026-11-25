package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class snh {
    public final apy a;
    public final jdq b;

    public snh(apy apyVar, jdq jdqVar) {
        jdqVar.getClass();
        this.a = apyVar;
        this.b = jdqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof snh)) {
            return false;
        }
        snh snhVar = (snh) obj;
        return this.a.equals(snhVar.a) && Intrinsics.f(this.b, snhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "LabelPlaceable(label=" + this.a + ", placeable=" + this.b + ")";
    }
}
