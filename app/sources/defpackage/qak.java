package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qak extends rak {
    public final String b;
    public final long c;
    public final String d;
    public final lqq e;
    public final double f;
    public final i43 g;
    public final List h;
    public final boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qak(String str, long j, String str2, lqq lqqVar, double d, i43 i43Var, List list, boolean z) {
        super(str);
        str.getClass();
        str2.getClass();
        lqqVar.getClass();
        i43Var.getClass();
        this.b = str;
        this.c = j;
        this.d = str2;
        this.e = lqqVar;
        this.f = d;
        this.g = i43Var;
        this.h = list;
        this.i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qak)) {
            return false;
        }
        qak qakVar = (qak) obj;
        return Intrinsics.f(this.b, qakVar.b) && this.c == qakVar.c && Intrinsics.f(this.d, qakVar.d) && this.e == qakVar.e && Double.compare(this.f, qakVar.f) == 0 && this.g == qakVar.g && Intrinsics.f(this.h, qakVar.h) && this.i == qakVar.i;
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + jg3.a(this.f, (this.e.hashCode() + fbu.a(u.b(this.b.hashCode() * 31, 31, this.c), 31, this.d)) * 31, 31)) * 31;
        List list = this.h;
        return Boolean.hashCode(this.i) + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.c, "Selected(source=", this.b, ", remoteId=");
        sbT.append(", name=");
        sbT.append(this.d);
        sbT.append(", type=");
        sbT.append(this.e);
        jg3.o(sbT, ", popularity=", this.f, ", mapBaseLayer=");
        sbT.append(this.g);
        sbT.append(", mapOverlays=");
        sbT.append(this.h);
        sbT.append(", fromPinTap=");
        return u.m(")", sbT, this.i);
    }
}
