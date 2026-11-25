package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ctb implements btb {
    public final wrb a;
    public final List b;

    public ctb(wrb wrbVar, List list) {
        list.getClass();
        this.a = wrbVar;
        this.b = list;
    }

    @Override // defpackage.etb
    public final List a() {
        return this.b;
    }

    @Override // defpackage.btb
    public final ftb b(List list) {
        list.getClass();
        return new ctb(this.a, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctb)) {
            return false;
        }
        ctb ctbVar = (ctb) obj;
        return this.a.equals(ctbVar.a) && Intrinsics.f(this.b, ctbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Poi(poi=" + this.a + ", trailIds=" + this.b + ")";
    }
}
