package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pvp {
    public final String a;
    public final x8g b;
    public final ovp c;
    public final cpy d;

    public pvp(String str, x8g x8gVar, ovp ovpVar, cpy cpyVar) {
        this.a = str;
        this.b = x8gVar;
        this.c = ovpVar;
        this.d = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pvp)) {
            return false;
        }
        pvp pvpVar = (pvp) obj;
        return this.a.equals(pvpVar.a) && Intrinsics.f(this.b, pvpVar.b) && this.c.equals(pvpVar.c) && this.d.equals(pvpVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        x8g x8gVar = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "Item(periodId=" + nvp.a(this.a) + ", icon=" + this.b + ", label=" + this.c + ", description=" + this.d + ")";
    }
}
