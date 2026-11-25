package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class akw {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;

    public akw() {
        jaa jaaVar = jaa.b;
        jaaVar.getClass();
        jaaVar.getClass();
        jaaVar.getClass();
        jaaVar.getClass();
        this.a = jaaVar;
        this.b = jaaVar;
        this.c = jaaVar;
        this.d = jaaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof akw)) {
            return false;
        }
        akw akwVar = (akw) obj;
        return this.a.equals(akwVar.a) && this.b.equals(akwVar.b) && this.c.equals(akwVar.c) && this.d.equals(akwVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.c(this.c, fbu.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "SlotState(availableSlots=" + this.a + ", top=" + this.b + ", middle=" + this.c + ", bottom=" + this.d + ")";
    }
}
