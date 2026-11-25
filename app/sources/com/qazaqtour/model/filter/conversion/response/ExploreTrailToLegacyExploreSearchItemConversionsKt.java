package com.qazaqtour.model.filter.conversion.response;

import defpackage.bsb;
import defpackage.c900;
import defpackage.csb;
import defpackage.cv9;
import defpackage.dpb;
import defpackage.dsb;
import defpackage.esb;
import defpackage.gsb;
import defpackage.h70;
import defpackage.h80;
import defpackage.i600;
import defpackage.i70;
import defpackage.isb;
import defpackage.j60;
import defpackage.k530;
import defpackage.k60;
import defpackage.k600;
import defpackage.k70;
import defpackage.m60;
import defpackage.n3l;
import defpackage.o60;
import defpackage.p60;
import defpackage.q60;
import defpackage.q6p;
import defpackage.r60;
import defpackage.s60;
import defpackage.vie;
import defpackage.vu9;
import defpackage.wu9;
import defpackage.x60;
import defpackage.xrb;
import defpackage.y60;
import defpackage.yob;
import defpackage.ysb;
import defpackage.z70;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\n\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lisb;", "", "queryId", "Lyob;", "toLegacyExploreSearchItem-s6hngqI", "(Lisb;Ljava/lang/String;)Lyob;", "toLegacyExploreSearchItem", "Lysb;", "toLegacyTrail-s6hngqI", "(Lisb;Ljava/lang/String;)Lysb;", "toLegacyTrail", "Li70;", "toLocation", "(Lisb;)Li70;", "Lbsb;", "Lh80;", "toQazaqTourDifficulty", "(Lbsb;)Lh80;", "Lc900;", "toLegacyGeoStats", "(Lisb;)Lc900;", "Lxrb;", LinkHeader.Parameters.Type, "", "minutesForActivityType", "(Lisb;Lxrb;)D", "Lr60;", "toQazaqTourTrailRouteType", "(Lisb;)Lr60;", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ExploreTrailToLegacyExploreSearchItemConversionsKt {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[bsb.values().length];
            try {
                iArr[bsb.Easy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bsb.Moderate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bsb.Hard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[bsb.Strenuous.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[gsb.values().length];
            try {
                iArr2[gsb.Loop.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[gsb.OutAndBack.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[gsb.PointToPoint.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[gsb.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final double minutesForActivityType(isb isbVar, xrb xrbVar) {
        wu9 wu9Var = (wu9) isbVar.q.get(xrbVar);
        if (wu9Var != null) {
            return wu9.q(wu9Var.b, cv9.MINUTES);
        }
        return 0.0d;
    }

    private static final h80 toQazaqTourDifficulty(bsb bsbVar) {
        int i = WhenMappings.$EnumSwitchMapping$0[bsbVar.ordinal()];
        if (i == 1) {
            return i600.toActivityDifficulty(Integer.valueOf(k600.Easy.getFirstValueInRange()));
        }
        if (i == 2) {
            return i600.toActivityDifficulty(Integer.valueOf(k600.Moderate.getFirstValueInRange()));
        }
        if (i == 3) {
            return i600.toActivityDifficulty(Integer.valueOf(k600.Hard.getFirstValueInRange()));
        }
        if (i == 4) {
            return i600.toActivityDifficulty(Integer.valueOf(k600.Strenuous.getFirstValueInRange()));
        }
        k530.a();
        return null;
    }

    private static final r60 toQazaqTourTrailRouteType(isb isbVar) {
        int i = WhenMappings.$EnumSwitchMapping$1[isbVar.g.ordinal()];
        if (i == 1) {
            return m60.b;
        }
        if (i == 2) {
            return o60.b;
        }
        if (i == 3) {
            return p60.b;
        }
        if (i == 4) {
            return q60.b;
        }
        k530.a();
        return null;
    }

    /* JADX INFO: renamed from: toLegacyExploreSearchItem-s6hngqI, reason: not valid java name */
    public static final yob m62toLegacyExploreSearchItems6hngqI(isb isbVar, String str) {
        isbVar.getClass();
        String str2 = isbVar.c;
        dpb dpbVar = dpb.TRAIL;
        ysb ysbVarM63toLegacyTrails6hngqI = m63toLegacyTrails6hngqI(isbVar, str);
        String str3 = isbVar.b;
        long j = isbVar.l.a;
        return new yob(str2, dpbVar, str3, ysbVarM63toLegacyTrails6hngqI, null, str2, null, null, null, null, null, null, null, null, null, q6p.a(j), isbVar.s, isbVar.t, isbVar.n, isbVar.u, isbVar.v, null, null, null, null, 130088912);
    }

    private static final c900 toLegacyGeoStats(isb isbVar) {
        c900 c900Var = new c900();
        c900Var.setLength(isbVar.n);
        c900Var.setElevationGain(isbVar.o);
        long j = isbVar.p;
        vu9 vu9Var = wu9.c;
        c900Var.setDurationMinutes(wu9.q(j, cv9.MINUTES));
        c900Var.setAverageTimeValue("");
        c900Var.setAverageTimeUnit("");
        c900Var.setDurationMinutesHiking(minutesForActivityType(isbVar, xrb.Hiking));
        c900Var.setDurationMinutesRunning(minutesForActivityType(isbVar, xrb.Running));
        c900Var.setDurationMinutesMountainBiking(minutesForActivityType(isbVar, xrb.MountainBiking));
        c900Var.setDurationMinutesCycling(minutesForActivityType(isbVar, xrb.RoadBiking));
        return c900Var;
    }

    /* JADX INFO: renamed from: toLegacyTrail-s6hngqI, reason: not valid java name */
    private static final ysb m63toLegacyTrails6hngqI(isb isbVar, String str) {
        j60 j60Var = new j60();
        esb esbVar = isbVar.l;
        long j = esbVar.a;
        h70 h70Var = new h70(null, esbVar.c, esbVar.g, esbVar.f, esbVar.e, esbVar.d, null, null, null);
        csb csbVar = isbVar.d;
        k60 k60Var = new k60(j60Var, j, new i70(h70Var, new vie(csbVar.a, csbVar.b, (n3l) null)), esbVar.b);
        s60 s60Var = new s60(isbVar.c, new k70(isbVar.r), toQazaqTourTrailRouteType(isbVar));
        csb csbVar2 = isbVar.e;
        return new ysb(k60Var, s60Var, new y60(isbVar.a, new x60(isbVar.b, str == null ? null : str), isbVar.m), toLegacyGeoStats(isbVar), toLocation(isbVar), new vie(csbVar2 != null ? csbVar2.a : Double.MIN_VALUE, csbVar2 != null ? csbVar2.b : Double.MIN_VALUE, (n3l) null), isbVar.w, new z70(isbVar.k, isbVar.j), toQazaqTourDifficulty(isbVar.h), isbVar.i, 0);
    }

    private static final i70 toLocation(isb isbVar) {
        dsb dsbVar = isbVar.f;
        h70 h70Var = new h70(null, dsbVar.a, dsbVar.e, dsbVar.d, dsbVar.c, dsbVar.b, null, null, null);
        csb csbVar = isbVar.d;
        return new i70(h70Var, new vie(csbVar.a, csbVar.b, (n3l) null));
    }
}
