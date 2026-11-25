package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class opc extends tpc {
    public final long b;
    public final String c;
    public final List d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opc(String str, List list, long j) {
        super(j);
        str.getClass();
        list.getClass();
        this.b = j;
        this.c = str;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof opc)) {
            return false;
        }
        opc opcVar = (opc) obj;
        return this.b == opcVar.b && Intrinsics.f(this.c, opcVar.c) && Intrinsics.f(this.d, opcVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(Long.hashCode(this.b) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "ReviewTitleModel(id=", ", title=", this.c);
        sbS.append(", subtitleItems=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
