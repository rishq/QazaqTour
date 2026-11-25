package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vak extends rak {
    public final String b;
    public final zq20 c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vak(String str, zq20 zq20Var, String str2) {
        super(str);
        str.getClass();
        str2.getClass();
        this.b = str;
        this.c = zq20Var;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vak)) {
            return false;
        }
        vak vakVar = (vak) obj;
        return Intrinsics.f(this.b, vakVar.b) && this.c.equals(vakVar.c) && Intrinsics.f(this.d, vakVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WaypointSelection(source=");
        sb.append(this.b);
        sb.append(", waypoint=");
        sb.append(this.c);
        sb.append(", orderText=");
        return u.p(sb, this.d, ")");
    }
}
