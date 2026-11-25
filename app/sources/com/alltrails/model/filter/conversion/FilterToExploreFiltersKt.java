package com.alltrails.model.filter.conversion;

import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.RangeFilter;
import com.alltrails.model.filter.conversion.FilterToExploreFiltersKt;
import defpackage.an;
import defpackage.awc;
import defpackage.bob;
import defpackage.cob;
import defpackage.dob;
import defpackage.ect;
import defpackage.eob;
import defpackage.fct;
import defpackage.fsb;
import defpackage.gct;
import defpackage.gob;
import defpackage.hob;
import defpackage.iob;
import defpackage.job;
import defpackage.jz4;
import defpackage.k530;
import defpackage.kob;
import defpackage.lob;
import defpackage.luv;
import defpackage.mob;
import defpackage.n3l;
import defpackage.nnb;
import defpackage.nob;
import defpackage.nuv;
import defpackage.onb;
import defpackage.oob;
import defpackage.oz4;
import defpackage.pob;
import defpackage.ptv;
import defpackage.r020;
import defpackage.rnb;
import defpackage.rob;
import defpackage.snb;
import defpackage.sob;
import defpackage.tnb;
import defpackage.tob;
import defpackage.uc5;
import defpackage.unb;
import defpackage.uob;
import defpackage.vei;
import defpackage.vnb;
import defpackage.wc5;
import defpackage.wnb;
import defpackage.xnb;
import defpackage.ynb;
import defpackage.znb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a+\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010#\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010'\u001a\u00020&*\u00020%H\u0002¢\u0006\u0004\b'\u0010(\u001a%\u0010.\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002¢\u0006\u0004\b.\u0010/\u001a!\u00102\u001a\b\u0012\u0004\u0012\u0002010\t*\u00020)2\u0006\u00100\u001a\u00020+H\u0002¢\u0006\u0004\b2\u00103\u001a\u001f\u00105\u001a\b\u0012\u0004\u0012\u0002010\t*\b\u0012\u0004\u0012\u0002040*H\u0000¢\u0006\u0004\b5\u00106\u001aM\u0010>\u001a\u00020=\"\u0004\b\u0000\u00107\"\u0004\b\u0001\u00108*\b\u0012\u0004\u0012\u00028\u0001092\f\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000*2\u0018\u0010<\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000*\u0012\u0004\u0012\u00028\u00010;H\u0002¢\u0006\u0004\b>\u0010?\u001aD\u0010@\u001a\u00020=\"\u0004\b\u0000\u00107\"\u0004\b\u0001\u00108*\b\u0012\u0004\u0012\u00028\u0001092\b\u0010:\u001a\u0004\u0018\u00018\u00002\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010;H\u0082\b¢\u0006\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcom/alltrails/model/filter/Filter;", "Lsob;", "viewportContext", "Lwc5;", "systemList", "Lgct;", "Luob;", "toExploreSearchRequestFilters", "(Lcom/alltrails/model/filter/Filter;Lsob;Lwc5;)Ljava/lang/Object;", "", "Ltob;", "buildExploreSearchRequestFilterSet", "(Lcom/alltrails/model/filter/Filter;Lsob;Lwc5;)Ljava/util/Set;", "Lcom/alltrails/model/filter/RangeFilter;", "Leob;", "toMinOrMax", "(Lcom/alltrails/model/filter/RangeFilter;)Leob;", "Lcom/alltrails/model/filter/Filter$Difficulty;", "Lsnb;", "toExploreSearchFilterDifficulty", "(Lcom/alltrails/model/filter/Filter$Difficulty;)Lsnb;", "Lan;", "Lnnb;", "toExploreSearchFilterActivityType", "(Lan;)Lnnb;", "Lcom/alltrails/model/filter/Filter$AttractionType;", "Lynb;", "toExploreSearchFilterAttractionType", "(Lcom/alltrails/model/filter/Filter$AttractionType;)Lynb;", "Lcom/alltrails/model/filter/Filter$SuitabilityType;", "Lmob;", "toExploreSearchFilterSuitabilityType", "(Lcom/alltrails/model/filter/Filter$SuitabilityType;)Lmob;", "Lcom/alltrails/model/filter/Filter$RouteType;", "Lkob;", "toExploreSearchFilterRouteType", "(Lcom/alltrails/model/filter/Filter$RouteType;)Lkob;", "Lcom/alltrails/model/filter/Filter$Traffic;", "Loob;", "toExploreSearchFilterTrailTraffic", "(Lcom/alltrails/model/filter/Filter$Traffic;)Loob;", "Luc5;", "", "Lcom/alltrails/model/filter/Filter$TrailCompletionTypes;", "legacyTypes", "Lxnb;", "createCompletedTrailsFilter", "(Luc5;Ljava/util/List;)Lxnb;", "legacyType", "Lfsb;", "trailIdSet", "(Luc5;Lcom/alltrails/model/filter/Filter$TrailCompletionTypes;)Ljava/util/Set;", "Lr020;", "mapNotNullRemoteIdSet", "(Ljava/util/List;)Ljava/util/Set;", "T", "R", "", "item", "Lkotlin/Function1;", "transform", "", "addIfNotEmpty", "(Ljava/util/Set;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "addIfNotNull", "(Ljava/util/Set;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class FilterToExploreFiltersKt {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;

        static {
            int[] iArr = new int[Filter.Difficulty.values().length];
            try {
                iArr[Filter.Difficulty.Easy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Filter.Difficulty.Moderate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Filter.Difficulty.Hard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Filter.Difficulty.Strenuous.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[an.values().length];
            try {
                iArr2[an.Hiking.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[an.TrailRunning.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[an.Running.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[an.MountainBiking.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[an.Backpacking.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[an.Walking.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[an.RoadBiking.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[an.OffRoadDriving.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[an.Birding.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[an.HorsebackRiding.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[an.Fishing.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[an.Snowshoeing.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[an.ScenicDriving.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[an.RockClimbing.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[an.PaddleSports.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[an.Camping.ordinal()] = 16;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[an.CrossCountrySkiing.ordinal()] = 17;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[an.Skiing.ordinal()] = 18;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[an.BikeTouring.ordinal()] = 19;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[an.ViaFerrata.ordinal()] = 20;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Filter.AttractionType.values().length];
            try {
                iArr3[Filter.AttractionType.Waterfall.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[Filter.AttractionType.Views.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[Filter.AttractionType.Lake.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[Filter.AttractionType.River.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[Filter.AttractionType.Forest.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[Filter.AttractionType.HotSprings.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[Filter.AttractionType.Beach.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr3[Filter.AttractionType.WildFlowers.ordinal()] = 8;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr3[Filter.AttractionType.Wildlife.ordinal()] = 9;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr3[Filter.AttractionType.Cave.ordinal()] = 10;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr3[Filter.AttractionType.HistoricSite.ordinal()] = 11;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr3[Filter.AttractionType.RailsTrails.ordinal()] = 12;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr3[Filter.AttractionType.CityWalk.ordinal()] = 13;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr3[Filter.AttractionType.PubCrawl.ordinal()] = 14;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr3[Filter.AttractionType.Event.ordinal()] = 15;
            } catch (NoSuchFieldError unused39) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[Filter.SuitabilityType.values().length];
            try {
                iArr4[Filter.SuitabilityType.Dogs.ordinal()] = 1;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr4[Filter.SuitabilityType.Kids.ordinal()] = 2;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr4[Filter.SuitabilityType.Ada.ordinal()] = 3;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr4[Filter.SuitabilityType.Strollers.ordinal()] = 4;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr4[Filter.SuitabilityType.Paved.ordinal()] = 5;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr4[Filter.SuitabilityType.PartiallyPaved.ordinal()] = 6;
            } catch (NoSuchFieldError unused45) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[Filter.RouteType.values().length];
            try {
                iArr5[Filter.RouteType.OutAndBack.ordinal()] = 1;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr5[Filter.RouteType.Loop.ordinal()] = 2;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr5[Filter.RouteType.PointToPoint.ordinal()] = 3;
            } catch (NoSuchFieldError unused48) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[Filter.Traffic.values().length];
            try {
                iArr6[Filter.Traffic.Light.ordinal()] = 1;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr6[Filter.Traffic.Moderate.ordinal()] = 2;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr6[Filter.Traffic.Heavy.ordinal()] = 3;
            } catch (NoSuchFieldError unused51) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[Filter.TrailCompletionTypes.values().length];
            try {
                iArr7[Filter.TrailCompletionTypes.NotCompleted.ordinal()] = 1;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr7[Filter.TrailCompletionTypes.Completed.ordinal()] = 2;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr7[Filter.TrailCompletionTypes.VerifiedCompleted.ordinal()] = 3;
            } catch (NoSuchFieldError unused54) {
            }
            $EnumSwitchMapping$6 = iArr7;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T, R> void addIfNotEmpty(Set<R> set, List<? extends T> list, Function1<? super List<? extends T>, ? extends R> function1) {
        if (list.isEmpty()) {
            return;
        }
        set.add(function1.invoke(list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T, R> void addIfNotNull(Set<R> set, T t, Function1<? super T, ? extends R> function1) {
        if (t != null) {
            set.add(function1.invoke(t));
        }
    }

    private static final Set<tob> buildExploreSearchRequestFilterSet(final Filter filter, sob sobVar, wc5 wc5Var) {
        ptv ptvVar = new ptv();
        Integer limit = filter.getLimit();
        if (limit != null) {
            ptvVar.add(hob.a(limit.intValue()));
        }
        RangeFilter elevationGain = filter.getElevationGain();
        if (elevationGain != null) {
            eob minOrMax = toMinOrMax(elevationGain);
            unb.b(minOrMax);
            ptvVar.add(unb.a(minOrMax));
        }
        RangeFilter highestPoint = filter.getHighestPoint();
        if (highestPoint != null) {
            eob minOrMax2 = toMinOrMax(highestPoint);
            bob.b(minOrMax2);
            ptvVar.add(bob.a(minOrMax2));
        }
        RangeFilter length = filter.getLength();
        if (length != null) {
            eob minOrMax3 = toMinOrMax(length);
            cob.b(minOrMax3);
            ptvVar.add(cob.a(minOrMax3));
        }
        Double minimumRating = filter.getMinimumRating();
        if (minimumRating != null) {
            ptvVar.add(gob.a(minimumRating.doubleValue()));
        }
        addIfNotEmpty(ptvVar, filter.getDifficulties(), new awc((byte) 7));
        final byte b = 0;
        addIfNotEmpty(ptvVar, filter.getActivityUids(), new Function1() { // from class: f1d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b2 = b;
                Filter filter2 = filter;
                List list = (List) obj;
                switch (b2) {
                    case 0:
                        return FilterToExploreFiltersKt.buildExploreSearchRequestFilterSet$lambda$0$6(filter2, list);
                    default:
                        return FilterToExploreFiltersKt.buildExploreSearchRequestFilterSet$lambda$0$7(filter2, list);
                }
            }
        });
        final byte b2 = 1;
        addIfNotEmpty(ptvVar, filter.getFeatureUids(), new Function1() { // from class: f1d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b2;
                Filter filter2 = filter;
                List list = (List) obj;
                switch (b3) {
                    case 0:
                        return FilterToExploreFiltersKt.buildExploreSearchRequestFilterSet$lambda$0$6(filter2, list);
                    default:
                        return FilterToExploreFiltersKt.buildExploreSearchRequestFilterSet$lambda$0$7(filter2, list);
                }
            }
        });
        addIfNotEmpty(ptvVar, filter.getSuitabilityUids(), new awc((byte) 8));
        addIfNotEmpty(ptvVar, filter.getRouteTypes(), new awc((byte) 9));
        addIfNotEmpty(ptvVar, filter.getTrailTraffic(), new awc((byte) 10));
        if (!filter.getTrailCompletion().isEmpty() && (wc5Var instanceof uc5)) {
            ptvVar.add(createCompletedTrailsFilter((uc5) wc5Var, filter.getTrailCompletion()));
        }
        if (!filter.getTrailSavedAndCompleted().isEmpty() && (wc5Var instanceof uc5)) {
            ptvVar.add(CreateSavedAndCompletedTrailsFilterKt.createSavedAndCompletedTrailsFilter((uc5) wc5Var, filter.getTrailSavedAndCompleted()));
        }
        if (!(sobVar instanceof rob)) {
            ptvVar.add(sobVar);
        }
        Double minimumRating2 = filter.getMinimumRating();
        if (minimumRating2 != null) {
            ptvVar.add(gob.a(minimumRating2.doubleValue()));
        }
        Boolean boolIsClosed = filter.isClosed();
        if (boolIsClosed != null) {
            ptvVar.add(rnb.a(boolIsClosed.booleanValue()));
        }
        Boolean boolIsPrivateProperty = filter.isPrivateProperty();
        if (boolIsPrivateProperty != null) {
            ptvVar.add(job.a(boolIsPrivateProperty.booleanValue()));
        }
        Integer distanceAway = filter.getDistanceAway();
        if (distanceAway != null) {
            ptvVar.add(dob.a(distanceAway.intValue()));
        }
        ptvVar.add(iob.a(filter.getOnlyPoisWithTrails()));
        return luv.a(ptvVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tob buildExploreSearchRequestFilterSet$lambda$0$10(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oob exploreSearchFilterTrailTraffic = toExploreSearchFilterTrailTraffic((Filter.Traffic) it.next());
            if (exploreSearchFilterTrailTraffic != null) {
                arrayList.add(exploreSearchFilterTrailTraffic);
            }
        }
        return new pob(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tob buildExploreSearchRequestFilterSet$lambda$0$5(List list) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toExploreSearchFilterDifficulty((Filter.Difficulty) it.next()));
        }
        return new tnb(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tob buildExploreSearchRequestFilterSet$lambda$0$6(Filter filter, List list) {
        list.getClass();
        List<String> activityUids = filter.getActivityUids();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = activityUids.iterator();
        while (it.hasNext()) {
            an anVarValueById = an.Companion.valueById((String) it.next());
            nnb exploreSearchFilterActivityType = anVarValueById != null ? toExploreSearchFilterActivityType(anVarValueById) : null;
            if (exploreSearchFilterActivityType != null) {
                arrayList.add(exploreSearchFilterActivityType);
            }
        }
        return new onb(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tob buildExploreSearchRequestFilterSet$lambda$0$7(Filter filter, List list) {
        list.getClass();
        List<String> featureUids = filter.getFeatureUids();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = featureUids.iterator();
        while (it.hasNext()) {
            Filter.AttractionType attractionTypeValueById = Filter.AttractionType.INSTANCE.valueById((String) it.next());
            ynb exploreSearchFilterAttractionType = attractionTypeValueById != null ? toExploreSearchFilterAttractionType(attractionTypeValueById) : null;
            if (exploreSearchFilterAttractionType != null) {
                arrayList.add(exploreSearchFilterAttractionType);
            }
        }
        return new znb(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tob buildExploreSearchRequestFilterSet$lambda$0$8(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Filter.SuitabilityType suitabilityTypeValueById = Filter.SuitabilityType.INSTANCE.valueById((String) it.next());
            mob exploreSearchFilterSuitabilityType = suitabilityTypeValueById != null ? toExploreSearchFilterSuitabilityType(suitabilityTypeValueById) : null;
            if (exploreSearchFilterSuitabilityType != null) {
                arrayList.add(exploreSearchFilterSuitabilityType);
            }
        }
        return new nob(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tob buildExploreSearchRequestFilterSet$lambda$0$9(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kob exploreSearchFilterRouteType = toExploreSearchFilterRouteType((Filter.RouteType) it.next());
            if (exploreSearchFilterRouteType != null) {
                arrayList.add(exploreSearchFilterRouteType);
            }
        }
        return new lob(arrayList);
    }

    private static final xnb createCompletedTrailsFilter(uc5 uc5Var, List<? extends Filter.TrailCompletionTypes> list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        boolean zContains = list.contains(Filter.TrailCompletionTypes.Completed);
        boolean zContains2 = list.contains(Filter.TrailCompletionTypes.VerifiedCompleted);
        boolean zContains3 = list.contains(Filter.TrailCompletionTypes.NotCompleted);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                LinkedHashSet linkedHashSetY = CollectionsKt.Y(linkedHashSet, linkedHashSet2);
                linkedHashSet.removeAll(linkedHashSetY);
                linkedHashSet2.removeAll(linkedHashSetY);
                boolean z = (zContains || zContains2) && !zContains3;
                vei veiVarB = a.b();
                if (!linkedHashSet.isEmpty() || z) {
                    veiVarB.add(new wnb(linkedHashSet, vnb.Include));
                }
                if (!linkedHashSet2.isEmpty()) {
                    veiVarB.add(new wnb(linkedHashSet2, vnb.Exclude));
                }
                return new xnb(a.a(veiVarB));
            }
            Filter.TrailCompletionTypes trailCompletionTypes = (Filter.TrailCompletionTypes) it.next();
            int i = WhenMappings.$EnumSwitchMapping$6[trailCompletionTypes.ordinal()];
            if (i == 1) {
                oz4.w(linkedHashSet2, trailIdSet(uc5Var, trailCompletionTypes));
            } else {
                if (i != 2 && i != 3) {
                    k530.a();
                    return null;
                }
                oz4.w(linkedHashSet, trailIdSet(uc5Var, trailCompletionTypes));
            }
        }
    }

    public static final Set<fsb> mapNotNullRemoteIdSet(List<r020> list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((r020) obj).getType() == r020.b.Trail) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Long itemRemoteId = ((r020) it.next()).getItemRemoteId();
            fsb fsbVar = itemRemoteId != null ? new fsb(itemRemoteId.longValue()) : null;
            if (fsbVar != null) {
                arrayList2.add(fsbVar);
            }
        }
        return CollectionsKt.Q0(arrayList2);
    }

    private static final nnb toExploreSearchFilterActivityType(an anVar) {
        switch (WhenMappings.$EnumSwitchMapping$1[anVar.ordinal()]) {
            case 1:
                return nnb.Hiking;
            case 2:
                return nnb.TrailRunning;
            case 3:
                return nnb.Running;
            case 4:
                return nnb.MountainBiking;
            case 5:
                return nnb.Backpacking;
            case 6:
                return nnb.Walking;
            case 7:
                return nnb.RoadBiking;
            case 8:
                return nnb.OffRoadDriving;
            case 9:
                return nnb.Birding;
            case 10:
                return nnb.HorsebackRiding;
            case 11:
                return nnb.Fishing;
            case 12:
                return nnb.Snowshoeing;
            case 13:
                return nnb.ScenicDriving;
            case 14:
                return nnb.RockClimbing;
            case 15:
                return nnb.PaddleSports;
            case 16:
                return nnb.Camping;
            case 17:
                return nnb.CrossCountrySkiing;
            case 18:
                return nnb.Skiing;
            case 19:
                return nnb.BikeTouring;
            case 20:
                return nnb.ViaFerrata;
            default:
                k530.a();
                return null;
        }
    }

    private static final ynb toExploreSearchFilterAttractionType(Filter.AttractionType attractionType) {
        switch (WhenMappings.$EnumSwitchMapping$2[attractionType.ordinal()]) {
            case 1:
                return ynb.Waterfall;
            case 2:
                return ynb.Views;
            case 3:
                return ynb.Lake;
            case 4:
                return ynb.River;
            case 5:
                return ynb.Forest;
            case 6:
                return ynb.HotSprings;
            case 7:
                return ynb.Beach;
            case 8:
                return ynb.WildFlowers;
            case 9:
                return ynb.Wildlife;
            case 10:
                return ynb.Cave;
            case 11:
                return ynb.HistoricSite;
            case 12:
                return ynb.RailsTrails;
            case 13:
                return ynb.CityWalk;
            case 14:
                return ynb.PubCrawl;
            case 15:
                return ynb.Event;
            default:
                k530.a();
                return null;
        }
    }

    private static final snb toExploreSearchFilterDifficulty(Filter.Difficulty difficulty) {
        int i = WhenMappings.$EnumSwitchMapping$0[difficulty.ordinal()];
        if (i == 1) {
            return snb.Easy;
        }
        if (i == 2) {
            return snb.Moderate;
        }
        if (i == 3) {
            return snb.Hard;
        }
        if (i == 4) {
            return snb.Strenuous;
        }
        k530.a();
        return null;
    }

    private static final kob toExploreSearchFilterRouteType(Filter.RouteType routeType) {
        int i = WhenMappings.$EnumSwitchMapping$4[routeType.ordinal()];
        if (i == 1) {
            return kob.OutAndBack;
        }
        if (i == 2) {
            return kob.Loop;
        }
        if (i == 3) {
            return kob.PointToPoint;
        }
        k530.a();
        return null;
    }

    private static final mob toExploreSearchFilterSuitabilityType(Filter.SuitabilityType suitabilityType) {
        switch (WhenMappings.$EnumSwitchMapping$3[suitabilityType.ordinal()]) {
            case 1:
                return mob.Dogs;
            case 2:
                return mob.Kids;
            case 3:
                return mob.Ada;
            case 4:
                return mob.Strollers;
            case 5:
                return mob.Paved;
            case 6:
                return mob.PartiallyPaved;
            default:
                k530.a();
                return null;
        }
    }

    private static final oob toExploreSearchFilterTrailTraffic(Filter.Traffic traffic) {
        int i = WhenMappings.$EnumSwitchMapping$5[traffic.ordinal()];
        if (i == 1) {
            return oob.Light;
        }
        if (i == 2) {
            return oob.Moderate;
        }
        if (i == 3) {
            return oob.Heavy;
        }
        k530.a();
        return null;
    }

    public static final Object toExploreSearchRequestFilters(Filter filter, sob sobVar, wc5 wc5Var) {
        filter.getClass();
        sobVar.getClass();
        wc5Var.getClass();
        try {
            ect ectVar = gct.c;
            return new uob(buildExploreSearchRequestFilterSet(filter, sobVar, wc5Var));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static /* synthetic */ Object toExploreSearchRequestFilters$default(Filter filter, sob sobVar, wc5 wc5Var, int i, Object obj) {
        if ((i & 1) != 0) {
            sobVar = rob.b;
        }
        return toExploreSearchRequestFilters(filter, sobVar, wc5Var);
    }

    private static final eob toMinOrMax(RangeFilter rangeFilter) {
        Double min = rangeFilter.getMin();
        n3l n3lVar = min != null ? new n3l(min.doubleValue()) : null;
        Double max = rangeFilter.getMax();
        return new eob(n3lVar, max != null ? new n3l(max.doubleValue()) : null);
    }

    private static final Set<fsb> trailIdSet(uc5 uc5Var, Filter.TrailCompletionTypes trailCompletionTypes) {
        int i = WhenMappings.$EnumSwitchMapping$6[trailCompletionTypes.ordinal()];
        if (i == 1) {
            return nuv.h(mapNotNullRemoteIdSet(uc5Var.c.b), mapNotNullRemoteIdSet(uc5Var.d.b));
        }
        if (i == 2) {
            return nuv.f(mapNotNullRemoteIdSet(uc5Var.c.b), mapNotNullRemoteIdSet(uc5Var.d.b));
        }
        if (i == 3) {
            return mapNotNullRemoteIdSet(uc5Var.d.b);
        }
        k530.a();
        return null;
    }
}
