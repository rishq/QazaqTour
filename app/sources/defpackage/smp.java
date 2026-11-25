package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class smp {
    public final List a;
    public final String b;

    public smp(List list, String str) {
        str.getClass();
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof smp)) {
            return false;
        }
        smp smpVar = (smp) obj;
        return Intrinsics.f(this.a, smpVar.a) && Intrinsics.f(this.b, smpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkVisitorInfoModel(sections=" + this.a + ", metadata=" + d6e.B("Metadata(title=", this.b, ")") + ")";
    }

    public /* synthetic */ smp(int i, String str, List list) {
        this(list, str);
    }
}
