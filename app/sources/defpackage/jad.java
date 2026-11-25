package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jad implements lad {
    public final qac b;
    public final e6x c;
    public final g1s d;
    public final g1s e;
    public final ycd f;
    public final ycd g;

    public jad(xac xacVar, qac qacVar, lhg lhgVar, gmf gmfVar) {
        xacVar.getClass();
        qacVar.getClass();
        lhgVar.getClass();
        gmfVar.getClass();
        this.b = qacVar;
        e6x e6xVarO = al6.O(new p7k());
        this.c = e6xVarO;
        this.d = xacVar.b;
        this.e = ((hmf) gmfVar).b;
        Continuation continuation = null;
        this.f = j740.v(ued.c(j740.v(new ku5(e6xVarO, (byte) 19)), new v8(continuation, (Object) this, (byte) 24)));
        this.g = j740.v(new nfd(j740.v(new ku5(e6xVarO, (byte) 20)), new cgu(new ia((Object) lhgVar, continuation, (byte) 23)), new ead(3, continuation, (byte) 0)));
    }

    @Override // defpackage.m8d
    public final void J4(l7d l7dVar) {
        Object value;
        p7k p7kVar;
        ArrayList arrayList;
        List list;
        Object next;
        Object value2;
        Object value3;
        p7k p7kVar2;
        ArrayList arrayList2;
        o7k o7kVar;
        l7dVar.getClass();
        if (!(l7dVar instanceof kad)) {
            return;
        }
        kad kadVar = (kad) l7dVar;
        boolean z = kadVar instanceof u7d;
        e6x e6xVar = this.c;
        if (z) {
            List list2 = ((u7d) l7dVar).a;
            do {
                value3 = e6xVar.getValue();
                p7kVar2 = (p7k) value3;
                List list3 = list2;
                arrayList2 = new ArrayList(jz4.q(10, list3));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    switch (dad.a[((qlo) it.next()).ordinal()]) {
                        case 1:
                            o7kVar = o7k.LegacyHeatmapOverlay;
                            break;
                        case 2:
                            o7kVar = o7k.HeatmapOverlay;
                            break;
                        case 3:
                            o7kVar = o7k.WaypointOverlay;
                            break;
                        case 4:
                            o7kVar = o7k.YourWaypointsOverlay;
                            break;
                        case 5:
                            o7kVar = o7k.CommunityWaypointsOverlay;
                            break;
                        case 6:
                            o7kVar = o7k.CommunityWaypointsOvernightSpotsOverlay;
                            break;
                        case 7:
                            o7kVar = o7k.CommunityWaypointsWaterSourcesOverlay;
                            break;
                        case 8:
                            o7kVar = o7k.CommunityWaypointsLandmarksOverlay;
                            break;
                        case 9:
                            o7kVar = o7k.PhotosOverlay;
                            break;
                        case 10:
                            o7kVar = o7k.NearbyTrailsOverlay;
                            break;
                        case 11:
                            o7kVar = o7k.TemperatureOverlay;
                            break;
                        case 12:
                            o7kVar = o7k.SnowDepthOverlay;
                            break;
                        case 13:
                            o7kVar = o7k.PrecipitationOverlay;
                            break;
                        case 14:
                            o7kVar = o7k.GroundConditionsOverlay;
                            break;
                        case 15:
                            o7kVar = o7k.SurfaceTypeOverlay;
                            break;
                        case 16:
                            o7kVar = o7k.PoiOverlay;
                            break;
                        case 17:
                            o7kVar = o7k.PublicLandsOverlay;
                            break;
                        case 18:
                            o7kVar = o7k.PrivateLands;
                            break;
                        case 19:
                            o7kVar = o7k.SlopeAngleOverlay;
                            break;
                        case 20:
                            o7kVar = o7k.HillshadeOverlay;
                            break;
                        case 21:
                            o7kVar = o7k.LastSavedRouteOverlay;
                            break;
                        case 22:
                            o7kVar = o7k.ActiveWildfireOverlay;
                            break;
                        case 23:
                            o7kVar = o7k.FallFoliageOverlay;
                            break;
                        case 24:
                            o7kVar = o7k.ConditionReportsOverlay;
                            break;
                        default:
                            k530.a();
                            return;
                    }
                    arrayList2.add(o7kVar);
                }
            } while (!e6xVar.k(value3, p7k.a(p7kVar2, arrayList2, false, null, null, false, 30)));
            return;
        }
        if (kadVar instanceof k8d) {
            k8d k8dVar = (k8d) l7dVar;
            a(k8dVar.a, k8dVar.b);
            return;
        }
        if (kadVar instanceof j8d) {
            a("baseLayer.ign", ((j8d) l7dVar).a);
            return;
        }
        if (kadVar instanceof qko) {
            do {
                value2 = e6xVar.getValue();
            } while (!e6xVar.k(value2, p7k.a((p7k) value2, null, false, null, null, ((qko) l7dVar).a, 15)));
            return;
        }
        xty xtyVar = null;
        if (kadVar instanceof tko) {
            do {
                value = e6xVar.getValue();
                p7kVar = (p7k) value;
                List list4 = p7kVar.d;
                tko tkoVar = (tko) l7dVar;
                list4.getClass();
                if (tkoVar instanceof pko) {
                    pko pkoVar = (pko) tkoVar;
                    String str = pkoVar.a;
                    int i = pkoVar.b;
                    List list5 = list4;
                    Iterator it2 = list5.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!((mko) next).a.equals(str));
                    mko mkoVar = (mko) next;
                    if (mkoVar == null) {
                        list = list4;
                    } else {
                        ArrayList arrayListO0 = CollectionsKt.o0(mkoVar, list5);
                        arrayList = new ArrayList(arrayListO0);
                        arrayList.add(ixr.d(i, 0, arrayListO0.size()), mkoVar);
                        list = arrayList;
                    }
                } else if (tkoVar instanceof rko) {
                    rko rkoVar = (rko) tkoVar;
                    String str2 = rkoVar.a;
                    List<mko> list6 = list4;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list6));
                    for (mko mkoVarA : list6) {
                        if (mkoVarA.a.equals(str2)) {
                            mkoVarA = mko.a(mkoVarA, rkoVar.b, null, 5);
                        }
                        arrayList3.add(mkoVarA);
                    }
                    list = arrayList3;
                } else if (tkoVar instanceof sko) {
                    sko skoVar = (sko) tkoVar;
                    String str3 = skoVar.a;
                    List<mko> list7 = list4;
                    arrayList = new ArrayList(jz4.q(10, list7));
                    for (mko mkoVarA2 : list7) {
                        if (mkoVarA2.a.equals(str3)) {
                            mkoVarA2 = mko.a(mkoVarA2, 0.0d, skoVar.b, 3);
                        }
                        arrayList.add(mkoVarA2);
                    }
                    list = arrayList;
                } else {
                    if (!(tkoVar instanceof qko)) {
                        k530.a();
                        return;
                    }
                    list = list4;
                }
            } while (!e6xVar.k(value, p7k.a(p7kVar, null, false, null, list, false, 23)));
            return;
        }
        if (!(kadVar instanceof gko)) {
            k530.a();
            return;
        }
        while (true) {
            Object value4 = e6xVar.getValue();
            p7k p7kVar3 = (p7k) value4;
            List list8 = hko.a;
            List list9 = p7kVar3.d;
            gko gkoVar = (gko) l7dVar;
            list9.getClass();
            List list10 = hko.a;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : list10) {
                if (gkoVar.a.contains((qlo) obj)) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                arrayList5.add(new iho(hko.a((qlo) it3.next())));
            }
            Set setQ0 = CollectionsKt.Q0(arrayList5);
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : list9) {
                if (setQ0.contains(new iho(((mko) obj2).a))) {
                    arrayList6.add(obj2);
                }
            }
            ArrayList arrayList7 = new ArrayList(jz4.q(10, arrayList6));
            Iterator it4 = arrayList6.iterator();
            while (it4.hasNext()) {
                arrayList7.add(new iho(((mko) it4.next()).a));
            }
            Set setQ1 = CollectionsKt.Q0(arrayList7);
            ArrayList<qlo> arrayList8 = new ArrayList();
            for (Object obj3 : arrayList4) {
                if (!setQ1.contains(new iho(hko.a((qlo) obj3)))) {
                    arrayList8.add(obj3);
                }
            }
            ArrayList arrayList9 = new ArrayList(jz4.q(10, arrayList8));
            for (qlo qloVar : arrayList8) {
                String strA = hko.a(qloVar);
                qlo.Companion.getClass();
                p7k p7kVar4 = p7kVar3;
                arrayList9.add(new mko(strA, 1.0d, qlo.c.contains(qloVar) ? new zio(xtyVar) : bjo.a));
                p7kVar3 = p7kVar4;
                xtyVar = null;
            }
            p7k p7kVar5 = p7kVar3;
            ArrayList<mko> arrayListS0 = CollectionsKt.s0(arrayList6, arrayList9);
            ArrayList arrayList10 = new ArrayList(jz4.q(10, arrayListS0));
            for (mko mkoVarA3 : arrayListS0) {
                String str4 = mkoVarA3.a;
                if (str4.equals(hko.a(qlo.LandBoundariesOverlay))) {
                    mkoVarA3 = mko.a(mkoVarA3, 0.0d, new cjo(gkoVar.b), 3);
                } else if (str4.equals(hko.a(qlo.FallFoliageOverlay))) {
                    mkoVarA3 = mko.a(mkoVarA3, 0.0d, new yio(gkoVar.c), 3);
                } else if (str4.equals(hko.a(qlo.HeatmapOverlay))) {
                    mkoVarA3 = mko.a(mkoVarA3, 0.0d, new ajo(gkoVar.d), 3);
                }
                arrayList10.add(mkoVarA3);
            }
            if (e6xVar.k(value4, p7k.a(p7kVar5, null, false, null, arrayList10, false, 23))) {
                return;
            } else {
                xtyVar = null;
            }
        }
    }

    public final void a(String str, boolean z) {
        e6x e6xVar;
        Object value;
        p7k p7kVar;
        LinkedHashSet linkedHashSetG;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
            p7kVar = (p7k) value;
            linkedHashSetG = z ? nuv.g(str, p7kVar.c) : nuv.e(str, p7kVar.c);
        } while (!e6xVar.k(value, p7k.a(p7kVar, null, !linkedHashSetG.isEmpty(), linkedHashSetG, null, false, 25)));
    }

    @Override // defpackage.lad
    public final c6x p4() {
        return this.c;
    }

    @Override // defpackage.lad
    public final ycd x() {
        return this.g;
    }
}
