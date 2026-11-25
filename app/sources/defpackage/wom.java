package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wom implements kol {
    public final iim a;
    public final f7w b;

    public wom(iim iimVar, f7w f7wVar) {
        iimVar.getClass();
        this.a = iimVar;
        this.b = f7wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wom)) {
            return false;
        }
        wom womVar = (wom) obj;
        return Intrinsics.f(this.a, womVar.a) && this.b == womVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        f7w f7wVar = this.b;
        return iHashCode + (f7wVar == null ? 0 : f7wVar.hashCode());
    }

    public final String toString() {
        return "NavigatorSheetEntry(key=" + this.a + ", detent=" + this.b + ")";
    }
}
