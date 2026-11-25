package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d1n extends hsi {
    public final String b;
    public final rpt c;

    public d1n(String str, rpt rptVar) {
        super(new pit(str, qri.T(rptVar), null, 21));
        this.b = str;
        this.c = rptVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1n)) {
            return false;
        }
        d1n d1nVar = (d1n) obj;
        return Intrinsics.f(this.b, d1nVar.b) && Intrinsics.f(this.c, d1nVar.c);
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        rpt rptVar = this.c;
        return iHashCode + (rptVar != null ? rptVar.hashCode() : 0);
    }

    public final String toString() {
        return "DrawerDismissedEvent(activityClientUid=" + this.b + ", currentStep=" + this.c + ")";
    }
}
