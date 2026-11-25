package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.db.database.content.DatabaseContent;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i6i extends c5q {
    public final DatabaseContent k;
    public final ofy l;

    public i6i(DatabaseContent databaseContent, ofy ofyVar) {
        databaseContent.getClass();
        ofyVar.getClass();
        this.k = databaseContent;
        this.l = ofyVar;
    }

    public static void Q(nfz nfzVar, i8h i8hVar, dc8 dc8Var, long j, long j2) {
        Long lValueOf;
        Object fctVar;
        k8h k8hVar;
        k8h k8hVar2;
        k8h k8hVar3;
        k8h k8hVar4;
        ma8 ma8Var;
        l6p parkArea = nfzVar.getParkArea();
        if (parkArea != null) {
            m6p location = parkArea.getLocation();
            String str = null;
            if (location != null) {
                Long lValueOf2 = (i8hVar == null || (k8hVar4 = i8hVar.c) == null || (ma8Var = (ma8) CollectionsKt.firstOrNull(dc8Var.G(k8hVar4.b.a))) == null) ? null : Long.valueOf(ma8Var.a);
                Double latitude = location.getLatitude();
                Double longitude = location.getLongitude();
                lValueOf = (latitude == null || longitude == null) ? null : (Long) dc8Var.N(new ma8(c5q.G(lValueOf2), latitude.doubleValue(), longitude.doubleValue())).get(0);
            } else {
                lValueOf = Long.valueOf(j);
            }
            Long l = lValueOf;
            try {
                ect ectVar = gct.c;
                if (l != null) {
                    long jLongValue = l.longValue();
                    long jG = c5q.G((i8hVar == null || (k8hVar3 = i8hVar.c) == null) ? null : Long.valueOf(k8hVar3.c.a));
                    Long cityId = parkArea.getCityId();
                    Long countryId = parkArea.getCountryId();
                    String strValueOf = countryId != null ? String.valueOf(countryId.longValue()) : null;
                    Long stateId = parkArea.getStateId();
                    fctVar = Long.valueOf(((Number) dc8Var.M(new la8(jG, jLongValue, cityId, null, strValueOf, null, stateId != null ? String.valueOf(stateId.longValue()) : null, null, null, null, null)).get(0)).longValue());
                } else {
                    fctVar = null;
                }
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            Long l2 = (Long) fctVar;
            if (l != null) {
                long jLongValue2 = l.longValue();
                long jG2 = c5q.G((i8hVar == null || (k8hVar2 = i8hVar.c) == null) ? null : Long.valueOf(k8hVar2.a.a));
                long areaId = parkArea.getAreaId();
                String type = parkArea.getType();
                String areaName = parkArea.getAreaName();
                String slug = parkArea.getSlug();
                String mapUrl = parkArea.getMapUrl();
                Double popularity = parkArea.getPopularity();
                Long trailCount = parkArea.getTrailCount();
                Long reviewCount = parkArea.getReviewCount();
                Long photoCount = parkArea.getPhotoCount();
                Long trackCount = parkArea.getTrackCount();
                if (i8hVar != null && (k8hVar = i8hVar.c) != null) {
                    str = k8hVar.a.o;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object R(nfz nfzVar, yk6 yk6Var) {
        g6i g6iVar;
        if (yk6Var instanceof g6i) {
            g6iVar = (g6i) yk6Var;
            int i = g6iVar.j;
            if ((i & Level.ALL_INT) != 0) {
                g6iVar.j = i - Level.ALL_INT;
            } else {
                g6iVar = new g6i(this, yk6Var);
            }
        } else {
            g6iVar = new g6i(this, yk6Var);
        }
        Object obj = g6iVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = g6iVar.j;
        byte b = 1;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            h6i h6iVar = new h6i(this, nfzVar, continuation, (byte) 0);
            g6iVar.j = 1;
            DatabaseContent databaseContent = this.k;
            if (cvt.G(databaseContent, new ax7(b, databaseContent, continuation, h6iVar), g6iVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
