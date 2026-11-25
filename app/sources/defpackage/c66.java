package defpackage;

import android.graphics.Typeface;
import android.os.Bundle;
import com.mapbox.bindgen.Value;
import com.mapbox.common.SettingsService;
import com.mapbox.common.SettingsServiceFactory;
import com.mapbox.common.SettingsServiceStorageType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c66 implements g, f3s, x3e, s4g, e2o, j5w {
    public final /* synthetic */ byte b;

    public c66(hz0 hz0Var) {
        this.b = (byte) 14;
        hz0Var.getClass();
    }

    public static nml b(gn3 gn3Var, enl enlVar, Bundle bundle, k7i k7iVar, wml wmlVar) {
        String string = UUID.randomUUID().toString();
        string.getClass();
        enlVar.getClass();
        k7iVar.getClass();
        return new nml(gn3Var, enlVar, bundle, k7iVar, wmlVar, string, null);
    }

    public static Typeface c(String str, grd grdVar, int i) {
        if (i == 0 && Intrinsics.f(grdVar, grd.h) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), grdVar.b, i == 1);
    }

    public static void h() {
        SettingsService settingsServiceFactory = SettingsServiceFactory.getInstance(SettingsServiceStorageType.NON_PERSISTENT);
        for (ngk ngkVar : iz4.j(new ngk(2L, 8L, "information_-58_72_-180_180_2-35b9mq", "alltrails.c1jujkgd", "latest.json"), new ngk(0L, 7L, "park-center-20141212-btxlfy", "alltrails.5lf03nyg", "park-center-2014.json"), new ngk(0L, 9L, "light_pollution_v1_20190331_0-95gbn8", "alltrails.06vhgmq8", "light_pollution_bn8.json"), new ngk(2L, 8L, "toilets_-58_72_-180_180_20180-dxi5ps", "alltrails.2a54nuiz", "toilets.json"), new ngk(13L, 15L, "OSM_AT_lines-2019-04-blacklis-95gs4j", "alltrails.02ccbf7e", "osm_At_lines_s4j.json"), new ngk(11L, 16L, "osm_segments", "alltrails.osm_segments", "osm_segments.json"), new ngk(0L, 8L, "light_pollution_v1_20190331_7-1owhfk", "alltrails.c46rlaah", "light_pollution_hfk.json"), new ngk(3L, 9L, "poi-drinking-water-alpha", "alltrails.poi-drinking-water-alpha", "alltrails.poi-drinking-water-alpha.json"), new ngk(0L, 8L, "camp_site_-58_72_-180_180_201-6zkf1k", "alltrails.dpxqqqh6", "campsite.json"), new ngk(0L, 15L, "NH-from-trimmed-co-small-1tsrwf", "alltrails.abhyikxq", "Nh-from-trimmed.json"), new ngk(0L, 15L, "CA_San_Francisco_North_201809-4j8ch5", "alltrails.0onvsvwq", "ca_Sanfrancisco.json"), new ngk(0L, 15L, "CA_Oakland_West_102315_1993_2-697qsg", "alltrails.4uibgneb", "Ca_Oakland_west.json"), new ngk(4L, 10L, "doc-6u4uo9", "alltrails.2awvrvun", "Doc_uo9.json"), new ngk(14L, 15L, "OSM_AT_points-aafl6f", "alltrails.ah56xbk0", "osm_at-points.json"), new ngk(5L, 10L, "park-area-20141212-bvk21j", "alltrails.2t6qe43a", "park-area-2022.json"), new ngk(4L, 9L, "parking_-58_72_-180_180_20180-59r2ki", "alltrails.5xfhqyuo", "parking.json"), new ngk(4L, 10L, "doc-59bimp", "alltrails.78m2xok2", "Doc_imp.json"), new ngk(0L, 7L, "poi-caravan-site-alpha-api", "alltrails.poi-caravan-site-alpha-api", "alltrails.poi-caravan-site-alpha-api.json"), new ngk(0L, 9L, "doc-8s4dus", "alltrails.4abnmmga", "Docs-8s.json"), new ngk(5L, 13L, "park-centerpoints-alpha", "alltrails.park-centerpoints-alpha", "alltrails.park-centerpoints-alpha.json"), new ngk(3L, 9L, "poi-drinking-water-alpha-api", "alltrails.poi-drinking-water-alpha-api", "alltrails.poi-drinking-water-alpha-api.json"), new ngk(13L, 15L, "OSM_AT_lines-2019-04-b2-cj59hm", "alltrails.dqcfvkkp", "osm_at_lines.json"), new ngk(0L, 8L, "poi-hunting-stand-alpha", "alltrails.poi-hunting-stand-alpha", "alltrails.poi-hunting-stand-alpha.json"), new ngk(9L, 15L, "california_trails-6ejm57", "alltrails.dicdtho3", "California_trails6ejm57.json"), new ngk(0L, 15L, "CA_Richmond_294665_1993_24000-b3jpff", "alltrails.2h9uwsh5", "alltrails.2h9uwsh5.json"), new ngk(5L, 13L, "park-center-2022", "alltrails.park-center-2022", "alltrails.park-center-2022.json"), new ngk(0L, 8L, "poi-hunting-stand-alpha-api", "alltrails.poi-hunting-stand-alpha-api", "alltrails.poi-hunting-stand-alpha-api.json"), new ngk(11L, 15L, "OSM_AT_Lines_2020_04_17", "alltrails.osm_at_lines", "alltrails.osm_at_lines.json"), new ngk(2L, 8L, "shelter_-58_72_-180_180_20180-87wrcs", "alltrails.2ken5rln", "shelter.json"), new ngk(2L, 8L, "poi-toilets-alpha-api", "alltrails.poi-toilets-alpha-api", "alltrails.poi-toilets-alpha-api.json"), new ngk(5L, 13L, "park-areas-alpha", "alltrails.park-areas-alpha", "alltrails.park-areas-alpha.json"), new ngk(0L, 15L, "CA_Briones_Valley_300007_1993-dyrbqz", "alltrails.10vxkz4u", "ca_briones.json"), new ngk(0L, 8L, "light_pollution_v1_20190331_7-8fkp3z", "alltrails.35b2ujbw", "light_pollution_3z.json"), new ngk(2L, 8L, "information_-58_72_-180_180_2-35b9mq", "alltrails.c1jujkgd", "information.json"), new ngk(5L, 13L, "park-area-2022", "alltrails.park-area-2022", "alltrails.park-area-2022.json"), new ngk(0L, 16L, "fire_kml-3sc2bt", "alltrails.3lesl67c", "Fire-kml.json"), new ngk(2L, 8L, "poi-shelter-alpha", "alltrails.poi-shelter-alpha", "alltrails.poi-shelter-alpha.json"), new ngk(0L, 9L, "light_pollution_v1_20190331_0-2wty74", "alltrails.cx7n5dj6", "light_pollution_y74.json"), new ngk(0L, 8L, "light_pollution_v2_20190430_7-ab1qbt", "alltrails.c0rjvpv4", "light_pollution.json"), new ngk(0L, 15L, "CA_Richmond_294665_1993_24000-b3jpff", "alltrails.2h9uwsh5", "ca_richmond_pff.json"), new ngk(5L, 13L, "park-area-aug-2022", "alltrails.park-area-aug-2022", "Park-are-aug-2-22.json"), new ngk(13L, 15L, "OSM_AT_lines-2019-04-590rpf", "alltrails.cro9ka9x", "osm_at_lines_rpf.json"), new ngk(2L, 8L, "hostel-acf6u0", "alltrails.csh9oo4n", "Hostel.json"), new ngk(0L, 8L, "poi-campsite-alpha-api", "alltrails.poi-campsite-alpha-api", "alltrails.poi-campsite-alpha-api.json"), new ngk(5L, 13L, "park-center-aug-2022", "alltrails.park-center-aug-2022", "alltrails.park-center-aug-2022.json"), new ngk(0L, 15L, "CA_Richmond_101896_1995_24000-0i5m2u", "alltrails.55cxvm97", "ca_richmond_m2u.json"), new ngk(0L, 15L, "CA_Oakland_East_102314_1997_2-6jpqq8", "alltrails.2m7fr2z9", "ca_oakland_East.json"), new ngk(3L, 8L, "poi-picnic-site-alpha", "alltrails.poi-picnic-site-alpha", "alltrails.poi-picnic-site-alpha.json"), new ngk(2L, 8L, "poi-information-alpha-api", "alltrails.poi-information-alpha-api", "alltrails.poi-information-alpha-api.json"), new ngk(2L, 8L, "poi-shelter-alpha-api", "alltrails.poi-shelter-alpha-api", "alltrails.poi-shelter-alpha-api.json"), new ngk(5L, 13L, "park-areas-production", "alltrails.park-areas-production", "park-areas-production.json"), new ngk(0L, 15L, "VT-from-trimmed-co-small-7i2ux8", "alltrails.1h9zg0dw", "Vt-from-trimmed.json"), new ngk(3L, 8L, "poi-picnic-site-alpha-api", "alltrails.poi-picnic-site-alpha-api", "alltrails.poi-picnic-site-alpha-api.json"), new ngk(3L, 9L, "drinking_water-7j6x9l", "alltrails.ahx8exyx", "drinkingwater.json"), new ngk(7L, 13L, "california_simple_trails-106815", "alltrails.94qm9b7v", "California_simple_trails.json"), new ngk(0L, 7L, "caravan_site_-58_72_-180_180_-bmhmaj", "alltrails.86sfqzu9", "caravansite.json"), new ngk(0L, 10L, "MODIS_C6_USA_contiguous_and_Hawa", "alltrails.ckccnc08f0ght23pgykfs64ua-7r66i", "Modis.json"), new ngk(3L, 8L, "picnic_site-5eo69g", "alltrails.6o73ur9w", "picnic_site.json"), new ngk(4L, 9L, "poi-parking-alpha-api", "alltrails.poi-parking-alpha-api", "alltrails.poi-parking-alpha-api.json"), new ngk(3L, 8L, "picnic_site-21u7ix", "alltrails.bay75saq", "Picnic_site_ix.json"), new ngk(0L, 8L, "light_pollution_v1_20190331_0-2sf905", "alltrails.115oblid", "light_pollution_05.json"), new ngk(0L, 6L, "shower_-58_72_-180_180_201806-16tdsh", "alltrails.1zyba9xk", "Shower.json"), new ngk(0L, 8L, "hunting_stand_-58_72_-180_180-0prya2", "alltrails.6ejp62vc", "huntingstand.json"), new ngk(0L, 8L, "light_pollution_v1_20190331_7-6wmose", "alltrails.7slffyz8", "light_pollution_se.json"), new ngk(5L, 13L, "park-centerpoints-production", "alltrails.park-centerpoints-production", "alltrails.park-centerpoints-production.json"), new ngk(0L, 7L, "waterfall-cvdfcf", "alltrails.auhqxsuk", "Waterfall_cf.json"))) {
            settingsServiceFactory.set("com.mapbox.maps.experimental.tileset.maxzoom.".concat(ngkVar.b), new Value(ngkVar.d));
        }
        settingsServiceFactory.set("com.mapbox.maps.experimental.tileset.maxzoom.mapbox.mapbox-streets-v8", new Value(16L));
        settingsServiceFactory.set("com.mapbox.maps.experimental.tileset.maxzoom.mapbox.mapbox-streets-v7", new Value(16L));
        settingsServiceFactory.set("com.mapbox.maps.experimental.tileset.maxzoom.mapbox.mapbox-terrain-v2", new Value(15L));
        settingsServiceFactory.set("com.mapbox.maps.experimental.tileset.maxzoom.mapbox.satellite", new Value(22L));
    }

    @Override // defpackage.j5w
    public ycd a(ojx ojxVar) {
        return new akt(ojxVar, (byte) 1);
    }

    public vmh f(e5h e5hVar, cw3 cw3Var, boolean z, opv opvVar, rg1 rg1Var, f310 f310Var, boolean z2, Function1 function1) {
        kbw kbwVar = new kbw(cw3Var, z, opvVar, rg1Var);
        vmh vmhVar = (vmh) function1.invoke(e5hVar);
        Collection collectionI = e5hVar.i();
        collectionI.getClass();
        Collection<fw3> collection = collectionI;
        ArrayList arrayList = new ArrayList(jz4.q(10, collection));
        for (fw3 fw3Var : collection) {
            fw3Var.getClass();
            arrayList.add((vmh) function1.invoke(fw3Var));
        }
        return ug5.j(vmhVar.g0(), kbwVar.A(vmhVar, arrayList, f310Var, z2), 0, kbwVar.b0()).g();
    }

    /* JADX WARN: Code duplicated, block: B:136:0x028e  */
    /* JADX WARN: Code duplicated, block: B:150:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:80:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [cw3] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r25v0, types: [c66] */
    /* JADX WARN: Type inference failed for: r5v3, types: [cw3, eh8, fw3] */
    /* JADX WARN: Type inference failed for: r5v4, types: [e5h] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    public ArrayList g(opv opvVar, Collection collection) {
        zg1 annotations;
        ?? r12;
        vmh type;
        myq myqVarD;
        Pair pair;
        int i;
        List listB;
        String strA;
        fkr fkrVar;
        hkr hkrVar;
        hbw hbwVar = hbw.e;
        opvVar.getClass();
        collection.getClass();
        Collection<??> collection2 = collection;
        int i2 = 10;
        ArrayList arrayList = new ArrayList(jz4.q(10, collection2));
        for (?? E0 : collection2) {
            if (!(E0 instanceof e5h)) {
                i = i2;
            } else if (E0.b() == ew3.FAKE_OVERRIDE && E0.q0().i().size() == 1) {
                i = 10;
            } else {
                do4 do4VarE = coj.E(E0);
                int i3 = 0;
                ?? r7 = 0;
                if (do4VarE == null) {
                    annotations = ((df1) E0).getAnnotations();
                } else {
                    kxh kxhVar = do4VarE instanceof kxh ? (kxh) do4VarE : null;
                    List listS0 = kxhVar != null ? kxhVar.s0() : null;
                    List list = listS0;
                    if (list == null || list.isEmpty()) {
                        annotations = ((df1) E0).getAnnotations();
                    } else {
                        List list2 = listS0;
                        ArrayList arrayList2 = new ArrayList(jz4.q(i2, list2));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new gxh((ans) it.next(), opvVar, true));
                        }
                        ArrayList arrayListQ0 = CollectionsKt.q0(((df1) E0).getAnnotations(), arrayList2);
                        annotations = arrayListQ0.isEmpty() ? ofj.d : new bh1(arrayListQ0, (byte) 0);
                    }
                }
                opv opvVarG = cn1.G(opvVar, annotations);
                if (!(E0 instanceof q6h) || (hkrVar = (fkrVar = (fkr) E0).y) == null || hkrVar.t0()) {
                    r12 = E0;
                } else {
                    hkr hkrVar2 = fkrVar.y;
                    hkrVar2.getClass();
                    r12 = hkrVar2;
                }
                if (E0.E() != null) {
                    q4e q4eVar = r12 instanceof q4e ? (q4e) r12 : null;
                    lc20 lc20Var = q4eVar != null ? (lc20) q4eVar.o(n6h.H) : null;
                    type = f((e5h) E0, lc20Var, false, lc20Var != null ? cn1.G(opvVarG, lc20Var.getAnnotations()) : opvVarG, rg1.VALUE_PARAMETER, null, false, mxn.F);
                } else {
                    type = null;
                }
                n6h n6hVar = E0 instanceof n6h ? (n6h) E0 : null;
                if (n6hVar != null) {
                    eh8 eh8VarH = n6hVar.h();
                    eh8VarH.getClass();
                    myqVarD = (myq) lyq.a().get(syi.P((x9l) eh8VarH, rzi.F(n6hVar, 3)));
                    if (myqVarD == null) {
                        myqVarD = null;
                    } else {
                        if (myqVarD.a() != null && ((strA = myqVarD.a()) == null || !c.t(strA, "2.", false))) {
                            k530.f("Check failed.");
                            return null;
                        }
                        if (myqVarD.a() != null) {
                            myqVarD = myqVarD.d();
                        }
                    }
                } else {
                    myqVarD = null;
                }
                if (myqVarD != null) {
                    myqVarD.b().size();
                    ((n6h) E0).x().size();
                }
                boolean z = qri.Q((dyg) ((b00) opvVar.b).m) && qri.P((e5h) E0);
                List listX = r12.x();
                listX.getClass();
                List<lc20> list3 = listX;
                ArrayList arrayList3 = new ArrayList(jz4.q(i2, list3));
                for (lc20 lc20Var2 : list3) {
                    arrayList3.add(f((e5h) E0, lc20Var2, false, lc20Var2 != null ? cn1.G(opvVarG, lc20Var2.getAnnotations()) : opvVarG, rg1.VALUE_PARAMETER, (myqVarD == null || (listB = myqVarD.b()) == null) ? null : (f310) CollectionsKt.W(lc20Var2.getIndex(), listB), z, new gbw(lc20Var2, r7 == true ? 1 : 0)));
                }
                ekr ekrVar = E0 instanceof ekr ? (ekr) E0 : null;
                e5h e5hVar = (e5h) E0;
                vmh vmhVarF = f(e5hVar, r12, true, opvVarG, (ekrVar == null || !dl5.I(ekrVar)) ? rg1.METHOD_RETURN_TYPE : rg1.FIELD, myqVarD != null ? myqVarD.c() : null, false, hbw.c);
                vmh returnType = E0.getReturnType();
                returnType.getClass();
                if (t410.c(returnType, hbwVar, null)) {
                    pair = new Pair(c0f.g, new a49(e5hVar));
                } else {
                    e3s e3sVarE = E0.E();
                    if (e3sVarE != null ? t410.c(((awh) e3sVarE).getType(), hbwVar, null) : false) {
                        pair = new Pair(c0f.g, new a49(e5hVar));
                    } else {
                        List listX2 = E0.x();
                        listX2.getClass();
                        List list4 = listX2;
                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                            Iterator it2 = list4.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    vmh type2 = ((lc20) it2.next()).getType();
                                    type2.getClass();
                                    if (t410.c(type2, hbwVar, null)) {
                                        pair = new Pair(c0f.g, new a49(e5hVar));
                                    }
                                }
                            }
                        }
                        pair = null;
                    }
                }
                if (type == null && vmhVarF == null) {
                    if (!arrayList3.isEmpty()) {
                        Iterator it3 = arrayList3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((vmh) it3.next()) != null) {
                                }
                            } else if (pair != null) {
                                i = 10;
                            }
                        }
                    } else if (pair != null) {
                        i = 10;
                    }
                }
                if (type == null) {
                    e3s e3sVarE2 = E0.E();
                    type = e3sVarE2 != null ? ((awh) e3sVarE2).getType() : null;
                }
                i = 10;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                for (Object obj : arrayList3) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    vmh type3 = (vmh) obj;
                    if (type3 == null) {
                        type3 = ((lc20) E0.x().get(i3)).getType();
                        type3.getClass();
                    }
                    arrayList4.add(type3);
                    i3 = i4;
                }
                if (vmhVarF == null) {
                    vmhVarF = E0.getReturnType();
                    vmhVarF.getClass();
                }
                E0 = e5hVar.e0(type, arrayList4, vmhVarF, pair);
            }
            arrayList.add(E0);
            i2 = i;
        }
        return arrayList;
    }

    @Override // defpackage.f3s
    public vmh getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // defpackage.s4g
    public void log(String str) {
        yeq yeqVar = yeq.a;
        yeq.j(yeq.a, str, 6);
    }

    public String toString() {
        switch (this.b) {
            case 8:
                return "IdentityFunction";
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c66(byte b) {
        this.b = b;
    }

    public c66(ug5 ug5Var) {
        this.b = (byte) 28;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        return obj;
    }

    @Override // defpackage.e2o
    public int d(int i) {
        return i;
    }

    @Override // defpackage.e2o
    public int e(int i) {
        return i;
    }
}
