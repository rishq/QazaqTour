package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class rbb {
    public static final Map a = sjk.e(new Pair(g1d.DIFFICULTY, 0), new Pair(g1d.LENGTH, 1), new Pair(g1d.ELEVATION_GAIN, 2), new Pair(g1d.HIGHEST_POINT, 3), new Pair(g1d.DISTANCE_AWAY, 4), new Pair(g1d.SUITABILITY, 5), new Pair(g1d.ACTIVITY, 6), new Pair(g1d.ATTRACTIONS, 7), new Pair(g1d.ROUTE_TYPE, 8), new Pair(g1d.TRAIL_TRAFFIC, 9), new Pair(g1d.RATING, 10), new Pair(g1d.SAVED_AND_COMPLETED, 11));
    public static final Map b;
    public static final Map c;
    public static final Map d;
    public static final Map e;

    static {
        String id = an.Hiking.getId();
        mx8 mx8Var = mx8.a;
        Pair pair = new Pair(id, fx8.j);
        Pair pair2 = new Pair(an.TrailRunning.getId(), hx8.r);
        Pair pair3 = new Pair(an.Running.getId(), gx8.w);
        Pair pair4 = new Pair(an.MountainBiking.getId(), fx8.A);
        Pair pair5 = new Pair(an.RoadBiking.getId(), gx8.s);
        Pair pair6 = new Pair(an.Backpacking.getId(), bx8.m);
        Pair pair7 = new Pair(an.Walking.getId(), hx8.u);
        Pair pair8 = new Pair(an.OffRoadDriving.getId(), fx8.E);
        Pair pair9 = new Pair(an.ScenicDriving.getId(), gx8.x);
        String id2 = an.BikeTouring.getId();
        ax8 ax8Var = ax8.n;
        b = sjk.e(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(id2, ax8Var), new Pair(an.Snowshoeing.getId(), gx8.F), new Pair(an.CrossCountrySkiing.getId(), dx8.g), new Pair(an.Skiing.getId(), gx8.D), new Pair(an.PaddleSports.getId(), fx8.H), new Pair(an.Camping.getId(), ax8.t), new Pair(an.Fishing.getId(), dx8.F), new Pair(an.Birding.getId(), ax8.p), new Pair(an.HorsebackRiding.getId(), fx8.l), new Pair(an.RockClimbing.getId(), gx8.t), new Pair(an.ViaFerrata.getId(), hx8.t));
        c = sjk.e(new Pair(Filter.AttractionType.Views.getId(), ex8.G), new Pair(Filter.AttractionType.Forest.getId(), cx8.y), new Pair(Filter.AttractionType.WildFlowers.getId(), kx8.w), new Pair(Filter.AttractionType.Lake.getId(), fx8.q), new Pair(Filter.AttractionType.River.getId(), gx8.r), new Pair(Filter.AttractionType.Waterfall.getId(), hx8.v), new Pair(Filter.AttractionType.Wildlife.getId(), lx8.l), new Pair(Filter.AttractionType.Beach.getId(), bx8.n), new Pair(Filter.AttractionType.Cave.getId(), ax8.v), new Pair(Filter.AttractionType.HotSprings.getId(), fx8.m), new Pair(Filter.AttractionType.HistoricSite.getId(), fx8.k), new Pair(Filter.AttractionType.RailsTrails.getId(), ax8Var), new Pair(Filter.AttractionType.Event.getId(), dx8.y), new Pair(Filter.AttractionType.CityWalk.getId(), ax8.C), new Pair(Filter.AttractionType.PubCrawl.getId(), gx8.n));
        mx8 mx8Var2 = zfx.a;
        mx8 mx8Var3 = zfx.a;
        mx8Var3.getClass();
        Pair pair10 = new Pair("Easy", dx8.j);
        mx8Var3.getClass();
        Pair pair11 = new Pair("Moderate", dx8.l);
        mx8Var3.getClass();
        Pair pair12 = new Pair("Hard", dx8.k);
        mx8Var3.getClass();
        d = sjk.e(pair10, pair11, pair12, new Pair("Strenuous", dx8.m));
        e = sjk.e(new Pair("Easy", qz8.d), new Pair("Moderate", sz8.d), new Pair("Hard", rz8.d), new Pair("Strenuous", tz8.d));
    }

    public static final uoy a(gxr gxrVar, double d2, double d3, boolean z) {
        NumberFormat integerInstance = NumberFormat.getIntegerInstance();
        int i = z ? R.string.explore_filter_range_label_max : R.string.explore_filter_range_label;
        String str = integerInstance.format(Integer.valueOf(gmk.a(d2)));
        str.getClass();
        apy apyVar = new apy(str);
        String str2 = integerInstance.format(Integer.valueOf(gmk.a(d3)));
        str2.getClass();
        apy apyVar2 = new apy(str2);
        g1d g1dVarI = gxrVar.i();
        boolean z2 = gxrVar.g;
        int i2 = qbb.b[g1dVarI.ordinal()];
        int i3 = R.string.distance_miles_unit_only_ultra_short;
        if (i2 != 5) {
            if (i2 == 6 || i2 == 7) {
                i3 = z2 ? R.string.elevation_meters_unit_only_ultra_short : R.string.elevation_feet_unit_only_ultra_short;
            }
        } else if (z2) {
            i3 = R.string.distance_kilometers_unit_only_ultra_short;
        }
        return new uoy(i, apyVar, apyVar2, new bpy(i3));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    public static final cpy b(boolean z, Integer num, boolean z2) {
        int i;
        if (z2 || num == null) {
            return new bpy(R.string.explore_filter_rating_any);
        }
        int i2 = 10;
        if (z) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                i2 = 0;
            } else if (iIntValue != 1) {
                i = iIntValue - 1;
                i2 = i * 20;
            }
        } else {
            int iIntValue2 = num.intValue();
            if (iIntValue2 == 0) {
                i2 = 0;
            } else if (iIntValue2 == 1) {
                i2 = 5;
            } else if (iIntValue2 != 2) {
                i = iIntValue2 - 2;
                i2 = i * 20;
            }
        }
        int i3 = z ? R.string.distance_kilometers_unit_only_ultra_short : R.string.distance_miles_unit_only_ultra_short;
        String strValueOf = String.valueOf(i2);
        return new uoy(R.string.explore_filter_distance_away_value, yjx.g(strValueOf, strValueOf), new bpy(i3));
    }

    public static final cpy c(hyr hyrVar) {
        int i = qbb.c[hyrVar.ordinal()];
        if (i == 1) {
            return new bpy(R.string.explore_filter_rating_any);
        }
        if (i != 2) {
            String string = hyrVar.toString();
            return new uoy(R.string.explore_filter_rating_value, yjx.g(string, string));
        }
        String string2 = hyrVar.toString();
        return yjx.g(string2, string2);
    }

    public static final String d(kw2 kw2Var) {
        String lowerCase = kw2Var.i().name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return d6e.o(lowerCase, "_", kw2Var.a);
    }

    public static final vei e(kw2 kw2Var) {
        List list = kw2Var.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            vzc vzcVar = (vzc) obj;
            if (Intrinsics.f(vzcVar.b(), "Saved") || Intrinsics.f(vzcVar.b(), "NotSaved")) {
                arrayList.add(obj);
            }
        }
        List list2 = kw2Var.d;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            vzc vzcVar2 = (vzc) obj2;
            if (Intrinsics.f(vzcVar2.b(), "Completed") || Intrinsics.f(vzcVar2.b(), "NotCompleted")) {
                arrayList2.add(obj2);
            }
        }
        vei veiVarB = a.b();
        if (!arrayList.isEmpty()) {
            veiVarB.add(new Pair(new bpy(((vzc) CollectionsKt.U(arrayList)).a()), arrayList));
        }
        if (!arrayList2.isEmpty()) {
            veiVarB.add(new Pair(new bpy(((vzc) CollectionsKt.U(arrayList2)).a()), arrayList2));
        }
        return a.a(veiVarB);
    }
}
