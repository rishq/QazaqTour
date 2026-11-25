package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.community.service.privacy.a;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a6r {
    public final hz0 a;
    public final k8r b;

    public a6r(hz0 hz0Var, k8r k8rVar) {
        hz0Var.getClass();
        k8rVar.getClass();
        this.a = hz0Var;
        this.b = k8rVar;
    }

    public static ag0 a(a aVar) {
        a.b bVar = a.Companion;
        if (Intrinsics.f(aVar, bVar.getPUBLIC())) {
            return ag0.PublicVisibility;
        }
        if (Intrinsics.f(aVar, bVar.getFOLLOWERS_ONLY())) {
            return ag0.FollowersOnlyVisibility;
        }
        if (Intrinsics.f(aVar, bVar.getONLY_ME())) {
            return ag0.PrivateVisibility;
        }
        aVar.getClass();
        d6e.C("Failed to match privacy level for analytics. Was: ", l7r.a(aVar), "logChangeToYourCommunityLevel");
        return ag0.Unknown;
    }

    public static final ui0 c(a aVar) {
        a.b bVar = a.Companion;
        if (Intrinsics.f(aVar, bVar.getON())) {
            return ui0.On;
        }
        if (Intrinsics.f(aVar, bVar.getOFF())) {
            return ui0.Off;
        }
        aVar.getClass();
        d6e.C("Failed to match privacy level for analytics. Was: ", l7r.a(aVar), "logChangeToFollowerRequestsLevel");
        return ui0.Unknown;
    }

    public static final ox0 e(a aVar) {
        a.b bVar = a.Companion;
        if (Intrinsics.f(aVar, bVar.getPUBLIC())) {
            return ox0.PublicVisibility;
        }
        if (Intrinsics.f(aVar, bVar.getFOLLOWERS_ONLY())) {
            return ox0.FollowersOnlyVisibility;
        }
        if (Intrinsics.f(aVar, bVar.getONLY_ME())) {
            return ox0.PrivateVisibility;
        }
        aVar.getClass();
        d6e.C("Failed to match privacy level for analytics. Was: ", l7r.a(aVar), "logChangeToYourCommunityLevel");
        return ox0.Unknown;
    }

    public static yp0 f(PrivacyPreferenceType privacyPreferenceType) {
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.RecordingsDefault.INSTANCE) || (privacyPreferenceType instanceof PrivacyPreferenceType.Recording)) {
            return yp0.Activities;
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE)) {
            return yp0.CompletedTrails;
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.MapsDefault.INSTANCE) || (privacyPreferenceType instanceof PrivacyPreferenceType.Map)) {
            return yp0.CustomMaps;
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.ListsDefault.INSTANCE) || (privacyPreferenceType instanceof PrivacyPreferenceType.List) || (privacyPreferenceType instanceof PrivacyPreferenceType.FavoritesList)) {
            return yp0.Lists;
        }
        y.a("logChangeToDefaultPrivacyLevel", "Failed to match privacy type for analytics. No match for default type " + privacyPreferenceType);
        return yp0.Unknown;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(PrivacyPreferenceType privacyPreferenceType, a aVar, a aVar2, Long l, yk6 yk6Var) {
        y5r y5rVar;
        if (yk6Var instanceof y5r) {
            y5rVar = (y5r) yk6Var;
            int i = y5rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                y5rVar.j = i - Level.ALL_INT;
            } else {
                y5rVar = new y5r(this, yk6Var);
            }
        } else {
            y5rVar = new y5r(this, yk6Var);
        }
        y5r y5rVar2 = y5rVar;
        Object obj = y5rVar2.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = y5rVar2.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                boolean z = privacyPreferenceType instanceof PrivacyPreferenceType.CommunityFollowerRequests;
                hz0 hz0Var = this.a;
                if (z) {
                    hz0Var.b(new vpd(c(aVar2), c(aVar)));
                } else if (privacyPreferenceType instanceof PrivacyPreferenceType.YourCommunity) {
                    hz0Var.b(new c520(e(aVar2), e(aVar)));
                } else if (privacyPreferenceType.isUserDefaultType()) {
                    hz0Var.b(new yl8(f(privacyPreferenceType), a(aVar2), a(aVar)));
                } else {
                    if (l == null) {
                        throw new IllegalArgumentException("Expected non-null contentId for individual privacy types");
                    }
                    long jLongValue = l.longValue();
                    y5rVar2.j = 1;
                    if (d(privacyPreferenceType, aVar, aVar2, jLongValue, y5rVar2) == obj2) {
                        return obj2;
                    }
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
        } catch (Exception e) {
            y.b("PrivacyChangeAnalyticsMapper", "Unable to log individual privacy level change", e);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(PrivacyPreferenceType privacyPreferenceType, a aVar, a aVar2, long j, yk6 yk6Var) {
        z5r z5rVar;
        a aVar3;
        if (yk6Var instanceof z5r) {
            z5rVar = (z5r) yk6Var;
            int i = z5rVar.n;
            if ((i & Level.ALL_INT) != 0) {
                z5rVar.n = i - Level.ALL_INT;
            } else {
                z5rVar = new z5r(this, yk6Var);
            }
        } else {
            z5rVar = new z5r(this, yk6Var);
        }
        Object objB = z5rVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z5rVar.n;
        if (i2 == 0) {
            hzg.W(objB);
            z5rVar.h = privacyPreferenceType;
            z5rVar.i = aVar;
            z5rVar.j = aVar2;
            z5rVar.k = j;
            z5rVar.n = 1;
            objB = this.b.b(z5rVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = z5rVar.k;
            aVar2 = z5rVar.j;
            aVar = z5rVar.i;
            privacyPreferenceType = z5rVar.h;
            hzg.W(objB);
        }
        long j2 = j;
        s7r s7rVar = (s7r) ((Map) objB).get(privacyPreferenceType.mapToDefaultType());
        if (s7rVar == null || (aVar3 = s7rVar.a) == null) {
            aVar3 = a.d.INSTANCE;
        }
        this.a.b(new ljg(a(aVar3), j2, f(privacyPreferenceType), a(aVar2), a(aVar)));
        return Unit.a;
    }
}
