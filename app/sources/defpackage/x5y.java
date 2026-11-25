package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x5y implements y5y {
    public final x8g a;
    public final e9g b;
    public final o7l c;
    public final o8g d;
    public final ufx e;

    public x5y(x8g x8gVar, e9g e9gVar, o7l o7lVar, m8g m8gVar, ufx ufxVar, int i) {
        e9gVar = (i & 2) != 0 ? c9g.b : e9gVar;
        o7lVar = (i & 4) != 0 ? l7l.b : o7lVar;
        m8gVar = (i & 8) != 0 ? m8g.Medium : m8gVar;
        ufxVar = (i & 16) != 0 ? null : ufxVar;
        x8gVar.getClass();
        e9gVar.getClass();
        o7lVar.getClass();
        m8gVar.getClass();
        this.a = x8gVar;
        this.b = e9gVar;
        this.c = o7lVar;
        this.d = m8gVar;
        this.e = ufxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x5y)) {
            return false;
        }
        x5y x5yVar = (x5y) obj;
        return Intrinsics.f(this.a, x5yVar.a) && this.b.equals(x5yVar.b) && this.c.equals(x5yVar.c) && this.d.equals(x5yVar.d) && Intrinsics.f(this.e, x5yVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        ufx ufxVar = this.e;
        return (iHashCode + (ufxVar == null ? 0 : ufxVar.hashCode())) * 31;
    }

    public final String toString() {
        return "ImageIconSource(iconSource=" + this.a + ", iconStyle=" + this.b + ", modifier=" + this.c + ", iconSize=" + this.d + ", iconTint=" + this.e + ", contentDescription=null)";
    }
}
