package com.alltrails.model.filter.conversion;

import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.RangeFilter;
import defpackage.an;
import defpackage.jz4;
import defpackage.k530;
import defpackage.kob;
import defpackage.mob;
import defpackage.n3l;
import defpackage.nnb;
import defpackage.oob;
import defpackage.snb;
import defpackage.u2v;
import defpackage.v2v;
import defpackage.ynb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000e*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u000e*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lu2v;", "Lcom/alltrails/model/filter/Filter;", "existingFilter", "applyToFilter", "(Lu2v;Lcom/alltrails/model/filter/Filter;)Lcom/alltrails/model/filter/Filter;", "Lv2v;", "Lcom/alltrails/model/filter/RangeFilter;", "toRangeFilter", "(Lv2v;)Lcom/alltrails/model/filter/RangeFilter;", "Lsnb;", "Lcom/alltrails/model/filter/Filter$Difficulty;", "toFilterDifficulty", "(Lsnb;)Lcom/alltrails/model/filter/Filter$Difficulty;", "Lnnb;", "", "toActivityId", "(Lnnb;)Ljava/lang/String;", "Lynb;", "toFeatureId", "(Lynb;)Ljava/lang/String;", "Lmob;", "toSuitabilityId", "(Lmob;)Ljava/lang/String;", "Lkob;", "Lcom/alltrails/model/filter/Filter$RouteType;", "toFilterRouteType", "(Lkob;)Lcom/alltrails/model/filter/Filter$RouteType;", "Loob;", "Lcom/alltrails/model/filter/Filter$Traffic;", "toFilterTraffic", "(Loob;)Lcom/alltrails/model/filter/Filter$Traffic;", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class SearchConfigToFilterKt {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[snb.values().length];
            try {
                iArr[snb.Easy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[snb.Moderate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[snb.Hard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[snb.Strenuous.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[nnb.values().length];
            try {
                iArr2[nnb.Hiking.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[nnb.TrailRunning.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[nnb.Running.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[nnb.MountainBiking.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[nnb.Backpacking.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[nnb.Walking.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[nnb.RoadBiking.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[nnb.OffRoadDriving.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[nnb.Birding.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[nnb.HorsebackRiding.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[nnb.Fishing.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[nnb.Snowshoeing.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[nnb.ScenicDriving.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[nnb.RockClimbing.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[nnb.PaddleSports.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[nnb.Camping.ordinal()] = 16;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[nnb.CrossCountrySkiing.ordinal()] = 17;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[nnb.Skiing.ordinal()] = 18;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[nnb.BikeTouring.ordinal()] = 19;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[nnb.ViaFerrata.ordinal()] = 20;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ynb.values().length];
            try {
                iArr3[ynb.Waterfall.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[ynb.Views.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[ynb.Lake.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[ynb.River.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[ynb.Forest.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[ynb.HotSprings.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[ynb.Beach.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr3[ynb.WildFlowers.ordinal()] = 8;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr3[ynb.Wildlife.ordinal()] = 9;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr3[ynb.Cave.ordinal()] = 10;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr3[ynb.HistoricSite.ordinal()] = 11;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr3[ynb.RailsTrails.ordinal()] = 12;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr3[ynb.CityWalk.ordinal()] = 13;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr3[ynb.PubCrawl.ordinal()] = 14;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr3[ynb.Event.ordinal()] = 15;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr3[ynb.Ada.ordinal()] = 16;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr3[ynb.Dogs.ordinal()] = 17;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr3[ynb.DogsLeash.ordinal()] = 18;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr3[ynb.DogsNo.ordinal()] = 19;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr3[ynb.Kids.ordinal()] = 20;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr3[ynb.Paved.ordinal()] = 21;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr3[ynb.PartiallyPaved.ordinal()] = 22;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr3[ynb.Strollers.ordinal()] = 23;
            } catch (NoSuchFieldError unused47) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[mob.values().length];
            try {
                iArr4[mob.Dogs.ordinal()] = 1;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr4[mob.Kids.ordinal()] = 2;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr4[mob.Ada.ordinal()] = 3;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr4[mob.Strollers.ordinal()] = 4;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr4[mob.Paved.ordinal()] = 5;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr4[mob.PartiallyPaved.ordinal()] = 6;
            } catch (NoSuchFieldError unused53) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[kob.values().length];
            try {
                iArr5[kob.OutAndBack.ordinal()] = 1;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr5[kob.Loop.ordinal()] = 2;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr5[kob.PointToPoint.ordinal()] = 3;
            } catch (NoSuchFieldError unused56) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[oob.values().length];
            try {
                iArr6[oob.Light.ordinal()] = 1;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr6[oob.Moderate.ordinal()] = 2;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr6[oob.Heavy.ordinal()] = 3;
            } catch (NoSuchFieldError unused59) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    public static final Filter applyToFilter(u2v u2vVar, Filter filter) {
        u2vVar.getClass();
        filter.getClass();
        Double d = u2vVar.a;
        v2v v2vVar = u2vVar.b;
        RangeFilter rangeFilter = v2vVar != null ? toRangeFilter(v2vVar) : null;
        v2v v2vVar2 = u2vVar.c;
        RangeFilter rangeFilter2 = v2vVar2 != null ? toRangeFilter(v2vVar2) : null;
        v2v v2vVar3 = u2vVar.d;
        RangeFilter rangeFilter3 = v2vVar3 != null ? toRangeFilter(v2vVar3) : null;
        List list = u2vVar.e;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toFilterDifficulty((snb) it.next()));
        }
        List list2 = u2vVar.f;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(toActivityId((nnb) it2.next()));
        }
        List list3 = u2vVar.g;
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            String featureId = toFeatureId((ynb) it3.next());
            if (featureId != null) {
                arrayList3.add(featureId);
            }
        }
        List list4 = u2vVar.h;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            arrayList4.add(toSuitabilityId((mob) it4.next()));
        }
        List list5 = u2vVar.i;
        ArrayList arrayList5 = new ArrayList(jz4.q(10, list5));
        Iterator it5 = list5.iterator();
        while (it5.hasNext()) {
            arrayList5.add(toFilterRouteType((kob) it5.next()));
        }
        List list6 = u2vVar.j;
        ArrayList arrayList6 = new ArrayList(jz4.q(10, list6));
        Iterator it6 = list6.iterator();
        while (it6.hasNext()) {
            arrayList6.add(toFilterTraffic((oob) it6.next()));
        }
        return Filter.copy$default(filter, null, null, false, null, rangeFilter, rangeFilter2, rangeFilter3, d, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, null, null, null, null, null, null, null, null, null, false, false, 33538063, null);
    }

    private static final String toActivityId(nnb nnbVar) {
        switch (WhenMappings.$EnumSwitchMapping$1[nnbVar.ordinal()]) {
            case 1:
                return an.Hiking.getId();
            case 2:
                return an.TrailRunning.getId();
            case 3:
                return an.Running.getId();
            case 4:
                return an.MountainBiking.getId();
            case 5:
                return an.Backpacking.getId();
            case 6:
                return an.Walking.getId();
            case 7:
                return an.RoadBiking.getId();
            case 8:
                return an.OffRoadDriving.getId();
            case 9:
                return an.Birding.getId();
            case 10:
                return an.HorsebackRiding.getId();
            case 11:
                return an.Fishing.getId();
            case 12:
                return an.Snowshoeing.getId();
            case 13:
                return an.ScenicDriving.getId();
            case 14:
                return an.RockClimbing.getId();
            case 15:
                return an.PaddleSports.getId();
            case 16:
                return an.Camping.getId();
            case 17:
                return an.CrossCountrySkiing.getId();
            case 18:
                return an.Skiing.getId();
            case 19:
                return an.BikeTouring.getId();
            case 20:
                return an.ViaFerrata.getId();
            default:
                k530.a();
                return null;
        }
    }

    private static final String toFeatureId(ynb ynbVar) {
        switch (WhenMappings.$EnumSwitchMapping$2[ynbVar.ordinal()]) {
            case 1:
                return Filter.AttractionType.Waterfall.getId();
            case 2:
                return Filter.AttractionType.Views.getId();
            case 3:
                return Filter.AttractionType.Lake.getId();
            case 4:
                return Filter.AttractionType.River.getId();
            case 5:
                return Filter.AttractionType.Forest.getId();
            case 6:
                return Filter.AttractionType.HotSprings.getId();
            case 7:
                return Filter.AttractionType.Beach.getId();
            case 8:
                return Filter.AttractionType.WildFlowers.getId();
            case 9:
                return Filter.AttractionType.Wildlife.getId();
            case 10:
                return Filter.AttractionType.Cave.getId();
            case 11:
                return Filter.AttractionType.HistoricSite.getId();
            case 12:
                return Filter.AttractionType.RailsTrails.getId();
            case 13:
                return Filter.AttractionType.CityWalk.getId();
            case 14:
                return Filter.AttractionType.PubCrawl.getId();
            case 15:
                return Filter.AttractionType.Event.getId();
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                return null;
            default:
                k530.a();
                return null;
        }
    }

    private static final Filter.Difficulty toFilterDifficulty(snb snbVar) {
        int i = WhenMappings.$EnumSwitchMapping$0[snbVar.ordinal()];
        if (i == 1) {
            return Filter.Difficulty.Easy;
        }
        if (i == 2) {
            return Filter.Difficulty.Moderate;
        }
        if (i == 3) {
            return Filter.Difficulty.Hard;
        }
        if (i == 4) {
            return Filter.Difficulty.Strenuous;
        }
        k530.a();
        return null;
    }

    private static final Filter.RouteType toFilterRouteType(kob kobVar) {
        int i = WhenMappings.$EnumSwitchMapping$4[kobVar.ordinal()];
        if (i == 1) {
            return Filter.RouteType.OutAndBack;
        }
        if (i == 2) {
            return Filter.RouteType.Loop;
        }
        if (i == 3) {
            return Filter.RouteType.PointToPoint;
        }
        k530.a();
        return null;
    }

    private static final Filter.Traffic toFilterTraffic(oob oobVar) {
        int i = WhenMappings.$EnumSwitchMapping$5[oobVar.ordinal()];
        if (i == 1) {
            return Filter.Traffic.Light;
        }
        if (i == 2) {
            return Filter.Traffic.Moderate;
        }
        if (i == 3) {
            return Filter.Traffic.Heavy;
        }
        k530.a();
        return null;
    }

    private static final RangeFilter toRangeFilter(v2v v2vVar) {
        n3l n3lVar = v2vVar.a;
        Double dValueOf = n3lVar != null ? Double.valueOf(n3lVar.a) : null;
        n3l n3lVar2 = v2vVar.b;
        return new RangeFilter(dValueOf, n3lVar2 != null ? Double.valueOf(n3lVar2.a) : null);
    }

    private static final String toSuitabilityId(mob mobVar) {
        switch (WhenMappings.$EnumSwitchMapping$3[mobVar.ordinal()]) {
            case 1:
                return Filter.SuitabilityType.Dogs.getId();
            case 2:
                return Filter.SuitabilityType.Kids.getId();
            case 3:
                return Filter.SuitabilityType.Ada.getId();
            case 4:
                return Filter.SuitabilityType.Strollers.getId();
            case 5:
                return Filter.SuitabilityType.Paved.getId();
            case 6:
                return Filter.SuitabilityType.PartiallyPaved.getId();
            default:
                k530.a();
                return null;
        }
    }
}
