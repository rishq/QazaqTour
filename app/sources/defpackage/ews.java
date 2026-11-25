package defpackage;

import java.time.ZonedDateTime;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ews {
    public final bpy a;
    public final bpy b;
    public final ZonedDateTime c;

    public ews(bpy bpyVar, bpy bpyVar2, ZonedDateTime zonedDateTime) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = zonedDateTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ews)) {
            return false;
        }
        ews ewsVar = (ews) obj;
        return this.a.equals(ewsVar.a) && this.b.equals(ewsVar.b) && this.c.equals(ewsVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        return "RenewalReminder(title=" + this.a + ", description=" + this.b + ", date=" + this.c + ")";
    }
}
