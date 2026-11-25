package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eee {
    public final String a;
    public final hfn b;

    public eee(hfn hfnVar, String str) {
        this.a = str;
        this.b = hfnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eee)) {
            return false;
        }
        eee eeeVar = (eee) obj;
        return Intrinsics.f(this.a, eeeVar.a) && Intrinsics.f(this.b, eeeVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        hfn hfnVar = this.b;
        return iHashCode + (hfnVar != null ? hfnVar.hashCode() : 0);
    }

    public final String toString() {
        return "Params(authUrl=" + this.a + ", requestToken=" + this.b + ")";
    }
}
