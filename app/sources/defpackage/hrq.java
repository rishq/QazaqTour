package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hrq {
    public final Long a;
    public final x8g b;
    public final String c;

    public hrq(Long l, x8g x8gVar, String str) {
        this.a = l;
        this.b = x8gVar;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hrq)) {
            return false;
        }
        hrq hrqVar = (hrq) obj;
        return Intrinsics.f(this.a, hrqVar.a) && this.b.equals(hrqVar.b) && this.c.equals(hrqVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = l == null ? 0 : l.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverFlowContent(idForUrl=");
        sb.append(this.a);
        sb.append(", backupIconSource=");
        sb.append(this.b);
        sb.append(", overflowText=");
        return u.p(sb, this.c, ")");
    }
}
