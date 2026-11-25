package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.ui.guides.GuideActivity;
import com.qazaqtour.qazaqtour.ui.hiketogether.HikeTogetherEventActivity;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageFragment;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.cache.HttpCacheEntryKt;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.HeadersUtilsKt;
import io.ktor.http.HttpHeaderValueParserKt;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a7f implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ a7f(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01db  */
    /* JADX WARN: Code duplicated, block: B:56:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:62:0x0203  */
    /* JADX WARN: Code duplicated, block: B:63:0x020b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0213  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String str2;
        String str3;
        wsx wsxVar;
        char c;
        ash yrhVar;
        String str4;
        ti9 ti9Var;
        ti9 ti9Var2;
        ti9 ti9Var3;
        ti9 ti9VarJ;
        int[] iArr;
        npa npaVar;
        int i;
        jge jgeVar;
        int i2 = 10;
        npa npaVar2 = null;
        switch (this.b) {
            case 0:
                return nie.v("com.qazaqtour.report.conditions.data.network.GroundReportReportedByType", c7f.values(), new String[]{"public_land_partner"}, new Annotation[][]{null});
            case 1:
                return j7f.Companion.serializer();
            case 2:
                return c7f.Companion.serializer();
            case 3:
                return nie.v("com.qazaqtour.report.conditions.data.network.GroundReportSource", j7f.values(), new String[]{"ground_report", "ds_ground_report"}, new Annotation[][]{null, null});
            case 4:
                return new a52(d7f.a, (byte) 0);
            case 5:
                return new a52(rxo.Companion.serializer(), (byte) 0);
            case 6:
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                int i3 = GuideActivity.C;
                return Unit.a;
            case 12:
                return new a52(ggf.a, (byte) 0);
            case 13:
                y7g y7gVar = y7g.b;
                mx8 mx8Var = zfx.a;
                return new kkf(y7gVar, true, d19.d, false, true);
            case 14:
                return HeadersUtilsKt.dropCompressionHeaders$lambda$0();
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                int i4 = HikeTogetherEventActivity.t;
                return Unit.a;
            case 18:
                c56 c56Var = HomepageFragment.G;
                return new ExploreFragment();
            case 19:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 20:
                return HttpCacheEntryKt.cacheExpires$lambda$0();
            case 21:
                return HttpCacheStorage.Unlimited$lambda$0();
            case 22:
                return HttpClientConfig.install$lambda$5$lambda$4();
            case 23:
                return HttpHeaderValueParserKt.parseHeaderValue$lambda$4();
            case 24:
                return HttpHeaderValueParserKt.parseHeaderValueItem$lambda$6();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return HttpRequestBuilder.setCapability$lambda$0();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return b.d(Boolean.FALSE, vlf.t);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                wra<y50> entries = y50.getEntries();
                ArrayList arrayList = new ArrayList(jz4.q(10, entries));
                for (y50 y50Var : entries) {
                    String strName = y50Var.name();
                    strName.getClass();
                    String uid = y50Var.getUid();
                    uid.getClass();
                    List<String> historicalUIDList = y50Var.getHistoricalUIDList();
                    ArrayList arrayList2 = new ArrayList(jz4.q(i2, historicalUIDList));
                    for (String str5 : historicalUIDList) {
                        str5.getClass();
                        arrayList2.add(new c60(str5));
                    }
                    t50 supportLevel = y50Var.getSupportLevel();
                    boolean zIs3dAvailable = y50Var.is3dAvailable();
                    int[] iArr2 = y33.a;
                    switch (iArr2[y50Var.ordinal()]) {
                        case 1:
                            str = "tile_type_qazaqtour_title";
                            break;
                        case 2:
                            str = "tile_type_satellite_title";
                            break;
                        case 3:
                            str = "tile_type_map_title";
                            break;
                        case 4:
                            str = "tile_type_world_parks";
                            break;
                        case 5:
                            str = "tile_type_world_topo_title";
                            break;
                        case 6:
                            str = "tile_type_topo_title";
                            break;
                        case 7:
                            str = "tile_type_osm_title";
                            break;
                        case 8:
                            str = "tile_type_ocm_title";
                            break;
                        case 9:
                            str = "tile_type_ign_plan_title";
                            break;
                        case 10:
                            str = "tile_type_ign_scan25_title";
                            break;
                        case 11:
                            str = "tile_type_os_gb_title";
                            break;
                        default:
                            k530.a();
                            return npaVar2;
                    }
                    String str6 = str;
                    switch (iArr2[y50Var.ordinal()]) {
                        case 1:
                            str2 = "map_layer_menu_option_base_layer_qazaqtour_subtitle";
                            break;
                        case 2:
                            str2 = "map_layer_menu_option_base_layer_satellite_subtitle";
                            break;
                        case 3:
                            str2 = "map_layer_menu_option_base_layer_road_subtitle";
                            break;
                        case 4:
                            str2 = "map_layer_menu_option_base_layer_terrain_subtitle";
                            break;
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            str2 = "nav_unsupported_maptype_title";
                            break;
                        case 9:
                            str2 = "map_layer_menu_option_base_layer_ign_plan_subtitle";
                            break;
                        case 10:
                            str2 = "map_layer_menu_option_base_layer_ign_scan25_subtitle";
                            break;
                        case 11:
                            str2 = "map_layer_menu_option_base_layer_os_gb_subtitle";
                            break;
                        default:
                            k530.a();
                            return npaVar2;
                    }
                    String str7 = str2;
                    switch (iArr2[y50Var.ordinal()]) {
                        case 1:
                            str3 = "icon_map_layer_qazaqtour2";
                            break;
                        case 2:
                            str3 = "icon_map_layer_satellite";
                            break;
                        case 3:
                            str3 = "icon_map_layer_road";
                            break;
                        case 4:
                            str3 = "icon_map_layer_world_parks";
                            break;
                        case 5:
                            str3 = "icon_map_layer_world_topo";
                            break;
                        case 6:
                            str3 = "icon_map_layer_topo";
                            break;
                        case 7:
                            str3 = "icon_map_layer_osm";
                            break;
                        case 8:
                            str3 = "icon_map_layer_ocm";
                            break;
                        case 9:
                            str3 = "icon_map_layer_ign_plan";
                            break;
                        case 10:
                            str3 = "icon_map_layer_ign_scan";
                            break;
                        case 11:
                            str3 = "icon_map_layer_os_gb";
                            break;
                        default:
                            k530.a();
                            return npaVar2;
                    }
                    ti9 ti9Var4 = new ti9(108, str6, str7, null, str3, false);
                    int[] iArr3 = w33.b;
                    npa npaVar3 = iArr3[y50Var.ordinal()] == 1 ? new npa(efe.b, UpsellTrigger.Feature.Paywall.MapLayerSheetOsGreatBritainLayer) : npaVar2;
                    ggc ggcVar = y50Var == y50.OsGreatBritain ? ggc.GreatBritainOsMaps : npaVar2;
                    boolean requireAuthentication = y50Var.getRequireAuthentication();
                    int i5 = w33.a[y50Var.getSupportedRegionLimitations().ordinal()];
                    if (i5 == 1) {
                        wsxVar = wsx.OnlyUS;
                    } else {
                        if (i5 != 2) {
                            k530.a();
                            return null;
                        }
                        wsxVar = wsx.All;
                    }
                    jge jgeVar2 = new jge(ggcVar, requireAuthentication, wsxVar, 8);
                    c43 c43VarA = x33.a(y50Var);
                    int i6 = iArr3[y50Var.ordinal()];
                    if (i6 != 1) {
                        c = 7;
                        yrhVar = i6 != 7 ? new yrh(x33.a(y50Var)) : new yrh(new a43("topo_download.json"));
                    } else {
                        c = 7;
                        yrhVar = zrh.a;
                    }
                    arrayList.add(new urh(strName, uid, arrayList2, supportLevel, zIs3dAvailable, ti9Var4, npaVar3, jgeVar2, c43VarA, yrhVar));
                    i2 = 10;
                    npaVar2 = null;
                }
                return arrayList;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ArrayList<qlo> arrayList3 = cho.a;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                for (qlo qloVar : arrayList3) {
                    String strName2 = qloVar.name();
                    strName2.getClass();
                    qlo parentOverlayType = qloVar.getParentOverlayType();
                    if (parentOverlayType != null) {
                        String strName3 = parentOverlayType.name();
                        strName3.getClass();
                        str4 = strName3;
                    } else {
                        str4 = null;
                    }
                    switch (dho.a[qloVar.ordinal()]) {
                        case 1:
                            ti9Var = new ti9(76, "map_layer_menu_option_extra_community_heatmap_title", "map_layer_menu_option_extra_community_heatmap_subtitle", null, "overlay_heatmap", true);
                            ti9Var3 = ti9Var;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 2:
                            ti9Var2 = new ti9(76, "map_detail_tile_precipitation_name", "map_layer_menu_option_conditions_precipitation_subtitle", null, "overlay_precipitation_icon", false);
                            ti9Var3 = ti9Var2;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 3:
                            ti9Var3 = new ti9(76, "map_detail_tile_temperature_name", "map_layer_menu_option_conditions_temperature_subtitle", null, "overlay_temperature_icon", false);
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 4:
                            ti9Var3 = new ti9(76, "map_detail_tile_ground_conditions_name", "map_layer_menu_option_conditions_ground_conditions_subtitle", null, "overlay_terrain_background", false);
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 5:
                            ti9Var3 = new ti9(76, "map_detail_tile_snow_depth_name", "map_layer_menu_option_conditions_snow_depth_subtitle", null, "overlay_snow_depth_icon", false);
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 6:
                            ti9Var3 = new ti9(76, "map_layer_menu_option_fall_foliage_title", "map_layer_menu_option_fall_foliage_subtitle", null, "overlay_fall_foliage_icon", false);
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 7:
                            ti9Var3 = new ti9(76, "map_layer_menu_option_wildfire_title", "map_layer_menu_option_wildfire_subtitle", null, "overlay_type_active_wildfires_icon", false);
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 8:
                            ti9Var3 = new ti9(76, "map_layer_menu_option_land_boundaries_title", "map_layer_menu_option_land_boundaries_subtitle", null, "overlay_public_lands_icon", false);
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 9:
                            ti9Var = new ti9(76, "map_layer_menu_option_private_lands_title", "map_layer_menu_option_private_lands_subtitle", null, "overlay_private_lands_icon", false);
                            ti9Var3 = ti9Var;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 10:
                            ti9Var2 = new ti9(76, "map_layer_menu_option_slope_angle_title", "map_layer_menu_option_slope_angle_subtitle", null, "overlay_slope_angle_background", false);
                            ti9Var3 = ti9Var2;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 11:
                            ti9Var3 = new ti9(76, "map_layer_menu_option_lidar_hillshade_title", "map_layer_menu_option_lidar_hillshade_subtitle", null, "overlay_lidar_hillshade", false);
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 12:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_photos_along_trail_title", "Image");
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 13:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_waypoints_title", "Message");
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 14:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_surface_type_title", "TrailPartiallyPaved");
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 15:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_nearby_trails_title", "PlaceTrail");
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 16:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_points_of_interest_title", "Views");
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 17:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_your_waypoints_title", "Place");
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 18:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_community_waypoints_title", "Place");
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 19:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_condition_reports_title", "Caution");
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 20:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_community_waypoints_overnight_spots_title", null);
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 21:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_community_waypoints_water_sources_title", null);
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 22:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_community_waypoints_landmarks_title", null);
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 23:
                            ti9VarJ = e9j.J("map_layer_menu_option_extra_last_saved_route_title", "PlaceTrail");
                            ti9Var3 = ti9VarJ;
                            iArr = mho.a;
                            switch (iArr[qloVar.ordinal()]) {
                                case 1:
                                    npaVar = new npa(ree.b, null);
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                    npaVar = new npa(mee.b, null);
                                    break;
                                case 6:
                                    npaVar = new npa(zfe.b, null);
                                    break;
                                case 7:
                                    npaVar = new npa(kfe.b, null);
                                    break;
                                case 8:
                                    npaVar = new npa(qfe.b, null);
                                    break;
                                case 9:
                                    npaVar = new npa(yee.b, null);
                                    break;
                                case 10:
                                    npaVar = new npa(vee.b, null);
                                    break;
                                case 11:
                                    npaVar = new npa(wee.b, null);
                                    break;
                                default:
                                    npaVar = null;
                                    break;
                            }
                            i = iArr[qloVar.ordinal()];
                            if (i == 5) {
                                jgeVar = new jge(null, false, null, 7);
                            } else if (i != 10) {
                                switch (i) {
                                    case 12:
                                        jgeVar = new jge(ggc.ActiveWildfire, false, null, 14);
                                        break;
                                    case 13:
                                        jgeVar = new jge(null, false, null, 7);
                                        break;
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        jgeVar = new jge(ggc.WaypointCommunity, false, null, 14);
                                        break;
                                    default:
                                        jgeVar = new jge(null, false, null, 15);
                                        break;
                                }
                            } else {
                                jgeVar = new jge(ggc.FallFoliage, false, null, 14);
                            }
                            arrayList4.add(new bho(strName2, qloVar, str4, ti9Var3, npaVar, jgeVar, new vgo(ujo.a.contains(qloVar), Intrinsics.f(ujo.a(qloVar), mjo.a)), ujo.a(qloVar)));
                            break;
                        case 24:
                            k530.f("LegacyHeatmapOverlay is not a menu-relevant overlay");
                            return null;
                        default:
                            k530.a();
                            return null;
                    }
                }
                return arrayList4;
            default:
                return f8j.Companion.serializer();
        }
    }
}
