package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ggj extends o7 {
    public final i1r c;
    public final z4r d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ggj(i1r i1rVar) {
        super((byte) 5);
        i1rVar.getClass();
        this.c = i1rVar;
        this.d = new z4r(new bpy(R.string.observation_logbook_get_unlimited_scans_cta), new bpy(R.string.observation_logbook_get_unlimited_scans_cta), chj.S(i1rVar), false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ggj) && this.c == ((ggj) obj).c;
    }

    @Override // defpackage.o7
    public final i1r h() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.o7
    public final z4r i() {
        return this.d;
    }

    public final String toString() {
        return "NonPeakHardUpsell(premiumBadge=" + this.c + ")";
    }
}
