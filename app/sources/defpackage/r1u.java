package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r1u {
    public final String a;
    public final String b;
    public final String c;

    public r1u(String str, String str2) {
        this.a = str;
        this.b = str2;
        List<String> listJ = iz4.j(str, str2);
        ArrayList arrayList = new ArrayList();
        for (String str3 : listJ) {
            if (str3 != null) {
                arrayList.add(str3);
            }
        }
        String strB0 = CollectionsKt.b0(arrayList, null, null, null, null, 63);
        this.c = StringsKt.T(strB0) ? null : strB0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1u)) {
            return false;
        }
        r1u r1uVar = (r1u) obj;
        return Intrinsics.f(this.a, r1uVar.a) && Intrinsics.f(this.b, r1uVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return u.k("RouteLocation(city=", this.a, ", region=", this.b, ")");
    }
}
