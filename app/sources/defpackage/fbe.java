package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fbe implements ki00 {
    public final ebe a;

    public fbe(ebe ebeVar) {
        ebeVar.getClass();
        this.a = ebeVar;
    }

    @Override // defpackage.ki00
    public final Object a(b80 b80Var, oi00 oi00Var) {
        jc00 jc00Var = (jc00) b80Var;
        Long canonicalId = jc00Var.a.getCanonicalId();
        if (canonicalId == null) {
            k530.f("Gallery Sections Component Writer - Trail Canonical Id MUST NOT be null.");
            return null;
        }
        long jLongValue = canonicalId.longValue();
        ec00.o photoGallerySectionPresence = jc00Var.a.getPhotoGallerySectionPresence();
        if (photoGallerySectionPresence != null) {
            Boolean tour = photoGallerySectionPresence.getTour();
            boolean zBooleanValue = tour != null ? tour.booleanValue() : false;
            Boolean sights = photoGallerySectionPresence.getSights();
            boolean zBooleanValue2 = sights != null ? sights.booleanValue() : false;
            Boolean months = photoGallerySectionPresence.getMonths();
            boolean zBooleanValue3 = months != null ? months.booleanValue() : false;
            Boolean latest = photoGallerySectionPresence.getLatest();
            boolean zBooleanValue4 = latest != null ? latest.booleanValue() : false;
            ebe ebeVar = this.a;
            ebeVar.getClass();
            x700 x700Var = ebeVar.a;
            y700 y700Var = new y700(jLongValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue);
            x700Var.getClass();
            khg.x0(x700Var.a, false, true, new mdw(x700Var, y700Var, (byte) 27));
        }
        return Unit.a;
    }

    @Override // defpackage.ki00
    public final String getName() {
        return "GallerySectionsAvailabilityTrailComponent";
    }
}
