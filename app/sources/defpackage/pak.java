package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pak extends rak {
    public final String b;
    public final long c;
    public final lqq d;
    public final i43 e;
    public final List f;
    public final boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pak(String str, long j, lqq lqqVar, i43 i43Var, List list, boolean z) {
        super(str);
        str.getClass();
        lqqVar.getClass();
        i43Var.getClass();
        this.b = str;
        this.c = j;
        this.d = lqqVar;
        this.e = i43Var;
        this.f = list;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pak)) {
            return false;
        }
        pak pakVar = (pak) obj;
        return Intrinsics.f(this.b, pakVar.b) && this.c == pakVar.c && this.d == pakVar.d && this.e == pakVar.e && Intrinsics.f(this.f, pakVar.f) && this.g == pakVar.g;
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + u.b(this.b.hashCode() * 31, 31, this.c)) * 31)) * 31;
        List list = this.f;
        return Boolean.hashCode(this.g) + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.c, "Deselected(source=", this.b, ", remoteId=");
        sbT.append(", type=");
        sbT.append(this.d);
        sbT.append(", mapBaseLayer=");
        sbT.append(this.e);
        sbT.append(", mapOverlays=");
        sbT.append(this.f);
        sbT.append(", fromPinTap=");
        sbT.append(this.g);
        sbT.append(")");
        return sbT.toString();
    }
}
