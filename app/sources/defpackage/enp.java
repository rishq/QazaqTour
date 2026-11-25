package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class enp implements jnp {
    public final gnp a;
    public final String b;
    public final String c;
    public final ArrayList d;

    public enp(String str, String str2, ArrayList arrayList) {
        gnp gnpVar = gnp.HoursWeekly;
        gnpVar.getClass();
        this.a = gnpVar;
        this.b = str;
        this.c = str2;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof enp)) {
            return false;
        }
        enp enpVar = (enp) obj;
        return this.a == enpVar.a && this.b.equals(enpVar.b) && this.c.equals(enpVar.c) && this.d.equals(enpVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "HoursWeekly(sectionType=" + this.a + ", title=" + tsi.S(this.b) + ", description=" + ml6.S(this.c) + ", dailyHours=" + this.d + ")";
    }
}
