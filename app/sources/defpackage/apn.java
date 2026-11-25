package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class apn implements cpn {
    public final i1r a;
    public final cpy b;
    public final cpy c;

    public apn(i1r i1rVar, bpy bpyVar, int i) {
        bpy bpyVar2 = new bpy(R.string.observation_auto_scan_stats_title);
        bpyVar = (i & 4) != 0 ? new bpy(R.string.observation_auto_scan_stats_subtitle) : bpyVar;
        this.a = i1rVar;
        this.b = bpyVar2;
        this.c = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof apn)) {
            return false;
        }
        apn apnVar = (apn) obj;
        return this.a == apnVar.a && this.b.equals(apnVar.b) && this.c.equals(apnVar.c);
    }

    public final int hashCode() {
        i1r i1rVar = this.a;
        return this.c.hashCode() + rr4.b(this.b, (i1rVar == null ? 0 : i1rVar.hashCode()) * 31, 31);
    }

    public final String toString() {
        return "ObservationAutoScans(premiumBadge=" + this.a + ", title=" + this.b + ", subtitle=" + this.c + ")";
    }
}
