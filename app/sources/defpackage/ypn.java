package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ypn extends aqn {
    public final cpn a;
    public final i1r b;

    public ypn(cpn cpnVar, i1r i1rVar) {
        i1rVar.getClass();
        this.a = cpnVar;
        this.b = i1rVar;
    }

    @Override // defpackage.aqn
    public final cpn a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ypn)) {
            return false;
        }
        ypn ypnVar = (ypn) obj;
        return Intrinsics.f(this.a, ypnVar.a) && this.b == ypnVar.b;
    }

    public final int hashCode() {
        cpn cpnVar = this.a;
        return this.b.hashCode() + ((cpnVar == null ? 0 : cpnVar.hashCode()) * 31);
    }

    public final String toString() {
        return "LogbookItemsNoScansAvailable(logbookTopBar=" + this.a + ", premiumBadge=" + this.b + ")";
    }
}
