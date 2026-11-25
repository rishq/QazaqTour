package defpackage;

import java.time.ZoneId;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rgo {
    public final tfg a;
    public final LinkedHashMap b;
    public final ZoneId c;
    public final pvp d;

    public rgo(tfg tfgVar, LinkedHashMap linkedHashMap, ZoneId zoneId, pvp pvpVar) {
        pvpVar.getClass();
        this.a = tfgVar;
        this.b = linkedHashMap;
        this.c = zoneId;
        this.d = pvpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rgo)) {
            return false;
        }
        rgo rgoVar = (rgo) obj;
        return this.a.equals(rgoVar.a) && this.b.equals(rgoVar.b) && this.c.equals(rgoVar.c) && Intrinsics.f(this.d, rgoVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.b.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "OverlayAvailableTimes(periods=" + this.a + ", mapping=" + this.b + ", zoneId=" + this.c + ", selectedPeriodItem=" + this.d + ")";
    }
}
