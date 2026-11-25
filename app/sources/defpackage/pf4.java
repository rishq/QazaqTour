package defpackage;

import com.alltrails.infra.deeplink.navtypes.CameraEntryPoint;
import com.mapbox.common.MapboxServices;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pf4 implements oj8 {
    public final /* synthetic */ byte a;
    public final List b;
    public final Map c;
    public final List d;

    public pf4(byte b) {
        this.a = b;
        oi8 oi8Var = oi8.a;
        switch (b) {
            case 1:
                ArrayList arrayList = new ArrayList();
                List listX = w52.X(new mj8[]{new cj8("screen"), new cj8("explore"), new cj8("filter")});
                h18.v(arrayList, listX, listX);
                Unit unit = Unit.a;
                this.b = CollectionsKt.M0(arrayList);
                this.c = sjk.m(new LinkedHashMap());
                this.d = a.c("alltrails://screen/explore/filter");
                break;
            case 2:
                ArrayList arrayList2 = new ArrayList();
                List listX2 = w52.X(new mj8[]{new cj8("screen"), new cj8("explore"), new cj8("list")});
                h18.v(arrayList2, listX2, listX2);
                Unit unit2 = Unit.a;
                this.b = CollectionsKt.M0(arrayList2);
                si8 si8Var = new si8();
                nie.n(si8Var);
                this.c = sjk.m(si8Var.a);
                this.d = iz4.j("alltrails://screen/explore/list", "alltrails://screen/explore/list?activity=hiking&suitability=dogs&feature=waterfall");
                break;
            case 3:
                ArrayList arrayList3 = new ArrayList();
                List listX3 = w52.X(new mj8[]{new cj8("screen"), new cj8("explore"), new cj8(b40.PRESENTATION_TYPE_MAP)});
                h18.v(arrayList3, listX3, listX3);
                Unit unit3 = Unit.a;
                this.b = CollectionsKt.M0(arrayList3);
                si8 si8Var2 = new si8();
                nie.n(si8Var2);
                wq60.o(si8Var2);
                wq60.n(si8Var2);
                this.c = sjk.m(si8Var2.a);
                this.d = iz4.j("alltrails://screen/explore/map", "alltrails://screen/explore/map?activity=hiking&suitability=dogs&feature=waterfall");
                break;
            case 4:
                this.b = wv7.F(this, new rjb((byte) 3));
                si8 si8Var3 = new si8();
                nie.n(si8Var3);
                wq60.n(si8Var3);
                wq60.o(si8Var3);
                si8Var3.a("view", "Set to map to open the map view", new mi8(b40.PRESENTATION_TYPE_MAP));
                Unit unit4 = Unit.a;
                this.c = sjk.m(si8Var3.a);
                this.d = iz4.j("alltrails://screen/explore", "alltrails://screen/explore?view=map", "https://www.invalid.local/explore", "https://www.invalid.local/fr/explore");
                break;
            case 5:
                ArrayList arrayList4 = new ArrayList();
                List listX4 = w52.X(new mj8[]{new cj8("guides-landing")});
                h18.v(arrayList4, listX4, listX4);
                Unit unit5 = Unit.a;
                this.b = CollectionsKt.M0(arrayList4);
                this.c = sjk.m(new LinkedHashMap());
                this.d = a.c("alltrails://guides-landing");
                break;
            case 6:
                this.b = a.c("alltrails://screen/plant_lens");
                ArrayList arrayList5 = new ArrayList();
                List listX5 = w52.X(new mj8[]{new cj8("screen"), new cj8("plant_lens")});
                h18.v(arrayList5, listX5, listX5);
                Unit unit6 = Unit.a;
                this.d = CollectionsKt.M0(arrayList5);
                this.c = sjk.m(new LinkedHashMap());
                break;
            case 7:
                this.b = wv7.F(this, new c4p((byte) 23));
                si8 si8Var4 = new si8();
                wq60.n(si8Var4);
                wq60.o(si8Var4);
                nie.n(si8Var4);
                Unit unit7 = Unit.a;
                this.c = sjk.m(si8Var4.a);
                this.d = iz4.j("alltrails://parks/10106838", "alltrails://parks/us/california/yosemite-national-park", "https://www.invalid.local/parks/us/california/yosemite-national-park", "https://www.invalid.local/parks/us/califormia/yosemite-national-park?activity=backpacking", "https://www.invalid.local/fr/parcs/spain/lanzarote/parque-nacional-del-teide", "https://www.invalid.local/pl-pl/parki/spain/lanzarote/parque-nacional-del-teide");
                break;
            case 8:
                this.b = wv7.F(this, new jtr((byte) 10));
                this.c = wq60.M(this, new jtr((byte) 11));
                this.d = iz4.j("alltrails://screen/recorder", "alltrails://screen/recorder?action=start", "alltrails://screen/recorder?action=pause", "alltrails://screen/recorder?trailID=12345", "alltrails://screen/recorder?action=start&trailID=12345", "alltrails://screen/recorder/route-directions", "alltrails://screen/recorder/audio-alerts");
                break;
            case 9:
                ArrayList arrayList6 = new ArrayList();
                List listX6 = w52.X(new mj8[]{new cj8(MapboxServices.SEARCH)});
                h18.v(arrayList6, listX6, listX6);
                Unit unit8 = Unit.a;
                this.b = CollectionsKt.M0(arrayList6);
                si8 si8Var5 = new si8();
                ri8 ri8Var = new ri8(oi8Var, "Text to pre-fill the search input with", false);
                LinkedHashMap linkedHashMap = si8Var5.a;
                linkedHashMap.put("query", ri8Var);
                nie.n(si8Var5);
                this.c = sjk.m(linkedHashMap);
                this.d = iz4.j("alltrails://search?query=waterfall", "alltrails://search?query=lands+end&activity=hiking");
                break;
            case 10:
                this.b = a.c("alltrails://screen/signup");
                ArrayList arrayList7 = new ArrayList();
                List listX7 = w52.X(new mj8[]{new cj8("screen"), new cj8("signup")});
                h18.v(arrayList7, listX7, listX7);
                Unit unit9 = Unit.a;
                this.d = CollectionsKt.M0(arrayList7);
                this.c = sjk.m(new LinkedHashMap());
                break;
            case 11:
            default:
                ArrayList arrayList8 = new ArrayList();
                List listX8 = w52.X(new mj8[]{new cj8("challenges"), new ej8("challenge_id")});
                h18.v(arrayList8, listX8, listX8);
                Unit unit10 = Unit.a;
                this.b = CollectionsKt.M0(arrayList8);
                si8 si8Var6 = new si8();
                si8Var6.a("auto-join", "whether or not to auto join the challenge when entering the detail screen,", wq60.q(si8Var6));
                si8Var6.a("share", "whether or not the share screen should show on challenge detail startup", wq60.q(si8Var6));
                Unit unit11 = Unit.a;
                this.c = sjk.m(si8Var6.a);
                this.d = iz4.j("alltrails://challenges/1?auto-join=false", "alltrails://challenges/1?auto-join=true", "alltrails://challenges/1?share=false", "alltrails://challenges/1?share=true", "alltrails://challenges/september_get_outside_2026");
                break;
            case 12:
                ArrayList arrayList9 = new ArrayList();
                List listX9 = w52.X(new mj8[]{new cj8("screen"), new cj8(ggz.ACTIVITY), new cj8("nationalparkstampbook")});
                h18.v(arrayList9, listX9, listX9);
                Unit unit12 = Unit.a;
                this.b = CollectionsKt.M0(arrayList9);
                this.d = a.c("alltrails://screen/activity/nationalparkstampbook");
                this.c = sjk.m(new LinkedHashMap());
                break;
            case 13:
                ArrayList arrayList10 = new ArrayList();
                List listX10 = w52.X(new mj8[]{new cj8("automation"), new cj8("start_navigation")});
                h18.v(arrayList10, listX10, listX10);
                Unit unit13 = Unit.a;
                this.b = CollectionsKt.M0(arrayList10);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("trailID", new ri8(ni8.a, "Optional trail ID to follow, so repeated arms measure the same route", true));
                linkedHashMap2.put("nonce", new ri8(oi8Var, "Ignored. A Unix timestamp, present only so repeated invocations are not identical intents: `am start` refuses to start an activity when the intent matches one already delivered to the top-most running instance, and the app never sees it. Without a varying value only the first automation run of a session has any effect.", true));
                this.c = sjk.m(linkedHashMap2);
                this.d = iz4.j("alltrailsalpha://automation/start_navigation?nonce=1787946226", "alltrailsalpha://automation/start_navigation?nonce=1787946227&trailID=10036088", "alltrails://automation/start_navigation?nonce=1787946228");
                break;
            case 14:
                ArrayList arrayList11 = new ArrayList();
                List listX11 = w52.X(new mj8[]{new cj8("screen"), new cj8("trails")});
                h18.v(arrayList11, listX11, listX11);
                Unit unit14 = Unit.a;
                this.b = CollectionsKt.M0(arrayList11);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("filters", new ri8(new mi8("true"), "Setting to true opens the filters screen", true));
                linkedHashMap3.put("overlays", new ri8(new mi8("true"), "Settings to true does the same thing as the filters param", true));
                this.c = sjk.m(linkedHashMap3);
                this.d = iz4.j("alltrails://screen/trails", "alltrails://screen/trails?filters=true", "alltrails://screen/trails?overlays=true");
                break;
            case 15:
                this.b = wv7.F(this, new gl00((byte) 7));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("taskId", new ri8(oi8Var, "Id of a shared itinerary to open", true));
                Unit unit15 = Unit.a;
                this.c = sjk.m(linkedHashMap4);
                this.d = iz4.j("alltrails://screen/trip-assistant", "alltrails://screen/trip-assistant?taskId=abc123", "https://www.invalid.local/trip-assistant", "https://www.invalid.local/trip-assistant?taskId=abc123", "https://www.invalid.local/fr/trip-assistant");
                break;
        }
    }

    public static t7s d(ji8 ji8Var) {
        String strB = ji8Var.b("action");
        Object obj = null;
        if (strB != null) {
            for (Object obj2 : t7s.getEntries()) {
                if (Intrinsics.f(((ii8) ((Enum) obj2)).getValue(), strB)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (Enum) obj;
        }
        return (t7s) obj;
    }

    public static String e(String str) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            fctVar = URLDecoder.decode(str, StandardCharsets.UTF_8.name());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Object obj = str;
        if (!(fctVar instanceof fct)) {
            obj = fctVar;
        }
        return (String) obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:56:0x0185  */
    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        qsl qslVar;
        jsl jslVar;
        jsl jslVar2;
        String strE;
        vib uibVar;
        vib oibVar;
        String str = null;
        switch (this.a) {
            case 0:
                String strB = ji8Var.b("challenge_id");
                if (strB == null) {
                    k530.l("Could not resolve challenge id or slug: ".concat(ji8Var.d.a()));
                    return null;
                }
                String strB2 = ji8Var.b("auto-join");
                Boolean boolO0 = strB2 != null ? StringsKt.o0(strB2) : null;
                boolean zBooleanValue = boolO0 != null ? boolO0.booleanValue() : false;
                String strB3 = ji8Var.b("share");
                Boolean boolO1 = strB3 != null ? StringsKt.o0(strB3) : null;
                return new rol(w52.X(new oul[]{new drl(sb5.INSTANCE, null), new arl(strB, zBooleanValue, boolO1 != null ? boolO1.booleanValue() : false)}));
            case 1:
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, lib.INSTANCE, true)}));
            case 2:
                ezf ezfVar = ezf.Default;
                LinkedHashMap linkedHashMap = ji8Var.c;
                return new rol(w52.X(new oul[]{new srl(null, ezfVar, new oib((String) linkedHashMap.get(ggz.ACTIVITY), (String) linkedHashMap.get(ggz.FEATURE), (String) linkedHashMap.get("suitability"), null), true)}));
            case 3:
                ezf ezfVar2 = ezf.Default;
                LinkedHashMap linkedHashMap2 = ji8Var.c;
                return new rol(w52.X(new oul[]{new srl(null, ezfVar2, new rib((String) linkedHashMap2.get("iam"), wq60.z(ji8Var), (String) linkedHashMap2.get(ggz.ACTIVITY), (String) linkedHashMap2.get(ggz.FEATURE), (String) linkedHashMap2.get("suitability"), null, null), true)}));
            case 4:
                ezf ezfVar3 = ezf.Default;
                LinkedHashMap linkedHashMap3 = ji8Var.c;
                return new rol(w52.X(new oul[]{new srl(null, ezfVar3, Intrinsics.f((String) linkedHashMap3.get("view"), b40.PRESENTATION_TYPE_MAP) ? new rib((String) linkedHashMap3.get("iam"), wq60.z(ji8Var), (String) linkedHashMap3.get(ggz.ACTIVITY), (String) linkedHashMap3.get(ggz.FEATURE), (String) linkedHashMap3.get("suitability"), null, null) : kib.INSTANCE, true)}));
            case 5:
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, false), asl.INSTANCE}));
            case 6:
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, true), new nsl(new mwn(CameraEntryPoint.Deeplink))}));
            case 7:
                LinkedHashMap linkedHashMap4 = ji8Var.c;
                Long lA = ji8Var.a("parkId");
                Map map = ji8Var.b;
                String str2 = (String) map.get("<park_slug>");
                if (lA != null) {
                    qslVar = new qsl(new iep(lA.longValue()));
                } else {
                    if (str2 == null) {
                        k530.l("No park found for ".concat(ji8Var.d.a()));
                        return null;
                    }
                    qslVar = new qsl(new lep(str2));
                }
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, new rib((String) linkedHashMap4.get("iam"), wq60.z(ji8Var), (String) linkedHashMap4.get(ggz.ACTIVITY), (String) linkedHashMap4.get(ggz.FEATURE), (String) linkedHashMap4.get("suitability"), (String) map.get("<park_slug>"), ji8Var.a("parkId")), false), qslVar}));
            case 8:
                Long lA2 = ji8Var.a("trailID");
                xi8 xi8Var = ji8Var.a;
                Object objF0 = CollectionsKt.f0(xi8Var.b());
                cj8 cj8Var = objF0 instanceof cj8 ? (cj8) objF0 : null;
                if (Intrinsics.f(cj8Var != null ? cj8Var.a : null, "route-directions")) {
                    jslVar2 = jsl.SHOW_ROUTE_DIRECTIONS_UPSELL_ON_LANDING;
                } else {
                    Object objF1 = CollectionsKt.f0(xi8Var.b());
                    cj8 cj8Var2 = objF1 instanceof cj8 ? (cj8) objF1 : null;
                    if (Intrinsics.f(cj8Var2 != null ? cj8Var2.a : null, "audio-alerts")) {
                        jslVar2 = jsl.SHOW_AUDIO_ALERTS_UPSELL_ON_LANDING;
                    } else if (d(ji8Var) == t7s.Start) {
                        jslVar2 = jsl.START_ON_LANDING;
                    } else {
                        if (d(ji8Var) != t7s.Pause) {
                            if (lA2 != null) {
                                jslVar2 = jsl.TRAIL_LOADED;
                            } else {
                                jslVar = null;
                            }
                            return new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, true), new ksl(jslVar, lA2, mm0.DeepLinked, wq60.z(ji8Var), null)}));
                        }
                        jslVar2 = jsl.PAUSE_ON_LANDING;
                    }
                }
                jslVar = jslVar2;
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, true), new ksl(jslVar, lA2, mm0.DeepLinked, wq60.z(ji8Var), null)}));
            case 9:
                LinkedHashMap linkedHashMap5 = ji8Var.c;
                String strI0 = StringsKt.i0('?', ji8Var.d.a(), "");
                Iterator it = StringsKt__StringsKt.split$default(StringsKt.m0('#', strI0, strI0), new String[]{"&"}, false, 0, 6, null).iterator();
                do {
                    if (it.hasNext()) {
                        String str3 = (String) it.next();
                        int iQ = StringsKt.Q(str3, '=', 0, 6);
                        strE = (iQ >= 0 && Intrinsics.f(e(sdx.J(iQ, str3)), "query")) ? e(str3.substring(iQ + 1)) : null;
                    } else {
                        strE = null;
                    }
                    ezf ezfVar4 = ezf.Default;
                    if (strE != null || StringsKt.T(strE)) {
                        uibVar = kib.INSTANCE;
                    } else {
                        uibVar = new uib(strE, (String) linkedHashMap5.get(ggz.ACTIVITY), (String) linkedHashMap5.get(ggz.FEATURE), (String) linkedHashMap5.get("suitability"));
                    }
                    return new rol(w52.X(new oul[]{new srl(null, ezfVar4, uibVar, true)}));
                } while (strE == null);
                ezf ezfVar5 = ezf.Default;
                if (strE != null) {
                    uibVar = kib.INSTANCE;
                } else {
                    uibVar = kib.INSTANCE;
                }
                return new rol(w52.X(new oul[]{new srl(null, ezfVar5, uibVar, true)}));
            case 10:
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, true)}));
            case 11:
                pjf.T(ji8Var, "gpx_url");
                String strB4 = ji8Var.b("oscillate_gps");
                if (strB4 != null) {
                    StringsKt.o0(strB4);
                }
                rol.Companion.getClass();
                return new rol(y9a.b);
            case 12:
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, true), ptl.INSTANCE}));
            case 13:
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, true), new ksl(jsl.ENSURE_RECORDING_ON_LANDING, ji8Var.a("trailID"), mm0.DeepLinked, null, null)}));
            case 14:
                LinkedHashMap linkedHashMap6 = ji8Var.c;
                String str4 = (String) linkedHashMap6.get("filters");
                if (str4 != null ? Boolean.parseBoolean(str4) : false) {
                    oibVar = lib.INSTANCE;
                } else {
                    String str5 = (String) linkedHashMap6.get("overlays");
                    if (str5 != null ? Boolean.parseBoolean(str5) : false) {
                        oibVar = lib.INSTANCE;
                    } else {
                        oibVar = new oib(null, null, null, null);
                    }
                }
                return new rol(w52.X(new oul[]{new srl(null, ezf.Default, oibVar, true)}));
            default:
                srl srlVar = new srl(null, ezf.Default, kib.INSTANCE, false);
                String str6 = (String) ji8Var.c.get("taskId");
                if (str6 != null && !StringsKt.T(str6)) {
                    str = str6;
                }
                return new rol(w52.X(new oul[]{srlVar, new gul(str)}));
        }
    }

    @Override // defpackage.oj8
    public final List b() {
        switch (this.a) {
            case 0:
                return this.d;
            case 1:
                return this.d;
            case 2:
                return this.d;
            case 3:
                return this.d;
            case 4:
                return this.d;
            case 5:
                return this.d;
            case 6:
                return this.b;
            case 7:
                return this.d;
            case 8:
                return this.d;
            case 9:
                return this.d;
            case 10:
                return this.b;
            case 11:
                return this.d;
            case 12:
                return this.d;
            case 13:
                return this.d;
            case 14:
                return this.d;
            default:
                return this.d;
        }
    }

    @Override // defpackage.oj8
    public final List c() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            case 3:
                return this.b;
            case 4:
                return this.b;
            case 5:
                return this.b;
            case 6:
                return this.d;
            case 7:
                return this.b;
            case 8:
                return this.b;
            case 9:
                return this.b;
            case 10:
                return this.d;
            case 11:
                return this.b;
            case 12:
                return this.b;
            case 13:
                return this.b;
            case 14:
                return this.b;
            default:
                return this.b;
        }
    }

    @Override // defpackage.oj8
    public final String getName() {
        switch (this.a) {
            case 0:
                return "ChallengesDeepLinkStrategy";
            case 1:
                return "ExploreScreenFilterStrategy";
            case 2:
                return "ExploreScreenListStrategy";
            case 3:
                return "ExploreScreenMapStrategy";
            case 4:
                return "ExploreScreenStrategy";
            case 5:
                return "GuideLandingPageStrategy";
            case 6:
                return "ObservationsActivityDeepLinkStrategy";
            case 7:
                return "ParkStrategy";
            case 8:
                return "RecorderScreenStrategy";
            case 9:
                return "SearchStrategy";
            case 10:
                return "SignupStrategy";
            case 11:
                return "SimulateLocationsDeepLink";
            case 12:
                return "StampBookDeepLinkStrategy";
            case 13:
                return "StartNavigationDeepLink";
            case 14:
                return "TrailScreenStrategy";
            default:
                return "TripAssistantDeepLinkStrategy";
        }
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
        }
        return this.c;
    }

    public pf4(us5 us5Var) {
        this.a = (byte) 11;
        ArrayList arrayList = new ArrayList();
        List listX = w52.X(new mj8[]{new cj8("automation"), new cj8("simulate_locations")});
        h18.v(arrayList, listX, listX);
        Unit unit = Unit.a;
        this.b = CollectionsKt.M0(arrayList);
        si8 si8Var = new si8();
        si8Var.a("gpx_url", "Url to a text file containing the gps coordinates for the simulation", oi8.a);
        si8Var.a("oscillate_gps", "When true, cycles simulated GPS accuracy through strong/weak/no-signal to exercise the GPS status badge", wq60.q(si8Var));
        Unit unit2 = Unit.a;
        this.c = sjk.m(si8Var.a);
        this.d = a.c("alltrailsalpha://automation/simulate_locations?gpx_url=https://gpxbucketfordevicefarm.s3-us-west-1.amazonaws.com/Tam+Road+Biking.gpx&restart_on_record=true&oscillate_gps=true");
    }
}
