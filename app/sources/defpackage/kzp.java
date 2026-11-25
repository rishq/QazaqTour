package defpackage;

import java.time.LocalDate;
import java.time.ZonedDateTime;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kzp {
    public final LocalDate a;
    public final ZonedDateTime b;
    public final boolean c;

    public kzp(LocalDate localDate, ZonedDateTime zonedDateTime, boolean z) {
        this.a = localDate;
        this.b = zonedDateTime;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kzp)) {
            return false;
        }
        kzp kzpVar = (kzp) obj;
        return this.a.equals(kzpVar.a) && this.b.equals(kzpVar.b) && this.c == kzpVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PermitLotteryWindow(tripDate=");
        sb.append(this.a);
        sb.append(", opensAt=");
        sb.append(this.b);
        sb.append(", isPermitZoneKnown=");
        return u.m(")", sb, this.c);
    }
}
