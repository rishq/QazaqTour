package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class nrb {
    public static final crb a(arb arbVar) {
        crb.a.C0044a c0044a;
        jrb hrbVar;
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        HashSet hashSet4;
        HashSet hashSet5;
        HashSet hashSet6;
        HashSet hashSet7;
        int i;
        enb.a aVar;
        crb.e eVar;
        crb.e eVar2;
        crb.d dVar;
        gnb gnbVar;
        crb.b bVar;
        enb.a.EnumC0047a enumC0047a;
        enb.b.a aVar2;
        enb.f fVar;
        enb.d dVar2;
        enb.e eVar3;
        dnb dnbVar;
        anb anbVar;
        cnb cnbVar;
        arbVar.getClass();
        uob uobVar = arbVar.c;
        sob sobVarD = uobVar.D();
        if (sobVarD instanceof qob) {
            qob qobVar = (qob) sobVarD;
            c0044a = new crb.a.C0044a(qobVar.c(), qobVar.b());
        } else {
            if (!(sobVarD instanceof rob)) {
                k530.a();
                return null;
            }
            c0044a = crb.a.C0044a.c;
        }
        pqb pqbVar = arbVar.n;
        crb.a aVar3 = new crb.a(c0044a, pqbVar != null ? ipb.a(pqbVar) : null);
        sqb sqbVar = arbVar.b;
        sqbVar.getClass();
        if (sqbVar instanceof rqb) {
            rqb rqbVar = (rqb) sqbVar;
            List listE = rqbVar.e();
            ArrayList arrayList = new ArrayList(jz4.q(10, listE));
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                arrayList.add(ipb.c((tqb) it.next()));
            }
            fnb fnbVarA = ipb.a(rqbVar.h());
            fnb fnbVarA2 = ipb.a(rqbVar.a());
            pqb pqbVarG = rqbVar.g();
            fnb fnbVarA3 = pqbVarG != null ? ipb.a(pqbVarG) : null;
            pqb pqbVarB = rqbVar.b();
            hrbVar = new irb(arrayList, fnbVarA, fnbVarA2, fnbVarA3, pqbVarB != null ? ipb.a(pqbVarB) : null, (float) rqbVar.c().a());
        } else if (sqbVar instanceof jqb) {
            jqb jqbVar = (jqb) sqbVar;
            oqb oqbVar = jqbVar.b;
            kqb kqbVar = jqbVar.c;
            Long lValueOf = Long.valueOf(oqbVar.b);
            grb.a aVarB = ipb.b(oqbVar.c);
            fnb fnbVarA4 = ipb.a(kqbVar.b);
            fnb fnbVarA5 = ipb.a(kqbVar.d);
            pqb pqbVar2 = kqbVar.c;
            fnb fnbVarA6 = pqbVar2 != null ? ipb.a(pqbVar2) : null;
            pqb pqbVar3 = kqbVar.e;
            hrbVar = new drb(lValueOf, aVarB, fnbVarA4, fnbVarA5, fnbVarA6, pqbVar3 != null ? ipb.a(pqbVar3) : null, (float) kqbVar.f.a);
        } else if (sqbVar instanceof kqb) {
            kqb kqbVar2 = (kqb) sqbVar;
            fnb fnbVarA7 = ipb.a(kqbVar2.b);
            fnb fnbVarA8 = ipb.a(kqbVar2.d);
            pqb pqbVar4 = kqbVar2.c;
            fnb fnbVarA9 = pqbVar4 != null ? ipb.a(pqbVar4) : null;
            pqb pqbVar5 = kqbVar2.e;
            hrbVar = new erb(fnbVarA7, fnbVarA8, fnbVarA9, pqbVar5 != null ? ipb.a(pqbVar5) : null, (float) kqbVar2.f.a);
        } else if (sqbVar instanceof lqb) {
            hrbVar = new frb(ipb.a(((lqb) sqbVar).b));
        } else if (sqbVar instanceof oqb) {
            oqb oqbVar2 = (oqb) sqbVar;
            hrbVar = new grb(Long.valueOf(oqbVar2.b), ipb.b(oqbVar2.c));
        } else if (sqbVar instanceof qqb) {
            Iterable iterable = (Iterable) sqbVar;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, iterable));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(ipb.c((tqb) it2.next()));
            }
            hrbVar = new hrb(arrayList2);
        } else {
            if (!(sqbVar instanceof mqb)) {
                k530.a();
                return null;
            }
            hrbVar = null;
        }
        Integer numValueOf = Integer.valueOf(uobVar.y());
        gob gobVarV = uobVar.v();
        Double dValueOf = gobVarV != null ? Double.valueOf(gobVarV.b()) : null;
        eob eobVarL = uobVar.l();
        enb.c cVarA = eobVarL != null ? wob.a(eobVarL) : null;
        eob eobVarR = uobVar.r();
        enb.c cVarA2 = eobVarR != null ? wob.a(eobVarR) : null;
        eob eobVarT = uobVar.t();
        enb.c cVarA3 = eobVarT != null ? wob.a(eobVarT) : null;
        tnb tnbVarK = uobVar.k();
        if (tnbVarK != null) {
            hashSet = new HashSet(tnbVarK.size());
            Iterator it3 = tnbVarK.iterator();
            while (it3.hasNext()) {
                int i2 = vob.a[((snb) it3.next()).ordinal()];
                if (i2 == 1) {
                    cnbVar = cnb.Easy;
                } else if (i2 == 2) {
                    cnbVar = cnb.Moderate;
                } else if (i2 == 3) {
                    cnbVar = cnb.Hard;
                } else {
                    if (i2 != 4) {
                        k530.a();
                        return null;
                    }
                    cnbVar = cnb.Strenuous;
                }
                hashSet.add(cnbVar);
            }
        } else {
            hashSet = null;
        }
        onb onbVarD = uobVar.d();
        if (onbVarD != null) {
            hashSet2 = new HashSet(onbVarD.size());
            Iterator it4 = onbVarD.iterator();
            while (it4.hasNext()) {
                switch (vob.b[((nnb) it4.next()).ordinal()]) {
                    case 1:
                        anbVar = anb.Birding;
                        break;
                    case 2:
                        anbVar = anb.Camping;
                        break;
                    case 3:
                        anbVar = anb.CrossCountrySkiing;
                        break;
                    case 4:
                        anbVar = anb.Fishing;
                        break;
                    case 5:
                        anbVar = anb.Hiking;
                        break;
                    case 6:
                        anbVar = anb.MountainBiking;
                        break;
                    case 7:
                        anbVar = anb.OffRoadDriving;
                        break;
                    case 8:
                        anbVar = anb.RoadBiking;
                        break;
                    case 9:
                        anbVar = anb.RockClimbing;
                        break;
                    case 10:
                        anbVar = anb.ScenicDriving;
                        break;
                    case 11:
                        anbVar = anb.Skiing;
                        break;
                    case 12:
                        anbVar = anb.Snowshoeing;
                        break;
                    case 13:
                        anbVar = anb.TrailRunning;
                        break;
                    case 14:
                        anbVar = anb.Running;
                        break;
                    case 15:
                        anbVar = anb.Walking;
                        break;
                    case 16:
                        anbVar = anb.HorsebackRiding;
                        break;
                    case 17:
                        anbVar = anb.Backpacking;
                        break;
                    case 18:
                        anbVar = anb.PaddleSports;
                        break;
                    case 19:
                        anbVar = anb.BikeTouring;
                        break;
                    case 20:
                        anbVar = anb.ViaFerrata;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                hashSet2.add(anbVar);
            }
        } else {
            hashSet2 = null;
        }
        znb znbVarP = uobVar.p();
        if (znbVarP != null) {
            hashSet3 = new HashSet(znbVarP.size());
            Iterator it5 = znbVarP.iterator();
            while (it5.hasNext()) {
                switch (vob.c[((ynb) it5.next()).ordinal()]) {
                    case 1:
                        dnbVar = dnb.Ada;
                        break;
                    case 2:
                        dnbVar = dnb.Beach;
                        break;
                    case 3:
                        dnbVar = dnb.Cave;
                        break;
                    case 4:
                        dnbVar = dnb.Dogs;
                        break;
                    case 5:
                        dnbVar = dnb.DogsLeash;
                        break;
                    case 6:
                        dnbVar = dnb.Forest;
                        break;
                    case 7:
                        dnbVar = dnb.Lake;
                        break;
                    case 8:
                        dnbVar = dnb.Kids;
                        break;
                    case 9:
                        dnbVar = dnb.HotSprings;
                        break;
                    case 10:
                        dnbVar = dnb.River;
                        break;
                    case 11:
                        dnbVar = dnb.Views;
                        break;
                    case 12:
                        dnbVar = dnb.Waterfall;
                        break;
                    case 13:
                        dnbVar = dnb.WildFlowers;
                        break;
                    case 14:
                        dnbVar = dnb.Wildlife;
                        break;
                    case 15:
                        dnbVar = dnb.RailsTrails;
                        break;
                    case 16:
                        dnbVar = dnb.DogsNo;
                        break;
                    case 17:
                        dnbVar = dnb.CityWalk;
                        break;
                    case 18:
                        dnbVar = dnb.HistoricSite;
                        break;
                    case 19:
                        dnbVar = dnb.Paved;
                        break;
                    case 20:
                        dnbVar = dnb.PartiallyPaved;
                        break;
                    case 21:
                        dnbVar = dnb.Strollers;
                        break;
                    case 22:
                        dnbVar = dnb.PubCrawl;
                        break;
                    case 23:
                        dnbVar = dnb.Event;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                hashSet3.add(dnbVar);
            }
        } else {
            hashSet3 = null;
        }
        nob nobVarB = uobVar.B();
        if (nobVarB != null) {
            hashSet4 = new HashSet(nobVarB.size());
            Iterator it6 = nobVarB.iterator();
            while (it6.hasNext()) {
                switch (vob.d[((mob) it6.next()).ordinal()]) {
                    case 1:
                        eVar3 = enb.e.Dogs;
                        break;
                    case 2:
                        eVar3 = enb.e.Kids;
                        break;
                    case 3:
                        eVar3 = enb.e.Ada;
                        break;
                    case 4:
                        eVar3 = enb.e.Strollers;
                        break;
                    case 5:
                        eVar3 = enb.e.Paved;
                        break;
                    case 6:
                        eVar3 = enb.e.PartiallyPaved;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                hashSet4.add(eVar3);
            }
        } else {
            hashSet4 = null;
        }
        lob lobVarA = uobVar.A();
        if (lobVarA != null) {
            hashSet5 = new HashSet(lobVarA.size());
            Iterator it7 = lobVarA.iterator();
            while (it7.hasNext()) {
                int i3 = vob.e[((kob) it7.next()).ordinal()];
                uob uobVar2 = uobVar;
                if (i3 == 1) {
                    dVar2 = enb.d.Loop;
                } else if (i3 == 2) {
                    dVar2 = enb.d.OutAndBack;
                } else {
                    if (i3 != 3) {
                        k530.a();
                        return null;
                    }
                    dVar2 = enb.d.PointToPoint;
                }
                hashSet5.add(dVar2);
                uobVar = uobVar2;
            }
        } else {
            hashSet5 = null;
        }
        uob uobVar3 = uobVar;
        pob pobVarC = uobVar3.C();
        if (pobVarC != null) {
            HashSet hashSet8 = new HashSet(pobVarC.size());
            Iterator it8 = pobVarC.iterator();
            while (it8.hasNext()) {
                int i4 = vob.f[((oob) it8.next()).ordinal()];
                Iterator it9 = it8;
                if (i4 == 1) {
                    fVar = enb.f.Light;
                } else if (i4 == 2) {
                    fVar = enb.f.Moderate;
                } else {
                    if (i4 != 3) {
                        k530.a();
                        return null;
                    }
                    fVar = enb.f.Heavy;
                }
                hashSet8.add(fVar);
                it8 = it9;
            }
            hashSet6 = hashSet8;
        } else {
            hashSet6 = null;
        }
        xnb xnbVarN = uobVar3.n();
        if (xnbVarN != null) {
            hashSet7 = new HashSet(xnbVarN.size());
            Iterator it10 = xnbVarN.iterator();
            while (it10.hasNext()) {
                wnb wnbVar = (wnb) it10.next();
                Set setF = wnbVar.f();
                Iterator it11 = it10;
                HashSet hashSet9 = new HashSet(setF.size());
                for (Iterator it12 = setF.iterator(); it12.hasNext(); it12 = it12) {
                    hashSet9.add(Long.valueOf(((fsb) it12.next()).a));
                    hashSet3 = hashSet3;
                }
                HashSet hashSet10 = hashSet3;
                gnb gnbVar2 = gnb.Trail;
                int i5 = vob.g[wnbVar.d().ordinal()];
                HashSet hashSet11 = hashSet;
                if (i5 == 1) {
                    aVar2 = enb.b.a.Include;
                } else {
                    if (i5 != 2) {
                        k530.a();
                        return null;
                    }
                    aVar2 = enb.b.a.Exclude;
                }
                hashSet7.add(new enb.b(hashSet9, gnbVar2, aVar2));
                hashSet3 = hashSet10;
                hashSet = hashSet11;
                it10 = it11;
            }
        } else {
            hashSet7 = null;
        }
        HashSet hashSet12 = hashSet3;
        HashSet hashSet13 = hashSet;
        qnb qnbVarF = uobVar3.f();
        if (qnbVarF != null) {
            Set setD = qnbVarF.d();
            HashSet hashSet14 = new HashSet(setD.size());
            for (Iterator it13 = setD.iterator(); it13.hasNext(); it13 = it13) {
                hashSet14.add(Long.valueOf(((fsb) it13.next()).a));
                qnbVarF = qnbVarF;
            }
            int i6 = vob.h[qnbVarF.f().ordinal()];
            if (i6 != 1) {
                i = 2;
                if (i6 != 2) {
                    k530.a();
                    return null;
                }
                enumC0047a = enb.a.EnumC0047a.Exclude;
            } else {
                i = 2;
                enumC0047a = enb.a.EnumC0047a.Include;
            }
            aVar = new enb.a(hashSet14, enumC0047a);
        } else {
            i = 2;
            aVar = null;
        }
        iob iobVarZ = uobVar3.z();
        enb enbVar = new enb(numValueOf, dValueOf, cVarA, cVarA2, cVarA3, hashSet13, hashSet2, hashSet12, hashSet4, hashSet5, hashSet6, hashSet7, aVar, iobVarZ != null ? iobVarZ.b() : false, uobVar3.q() != null ? Boolean.TRUE : null);
        if (Intrinsics.f(arbVar.m, Boolean.TRUE)) {
            eVar2 = null;
        } else {
            psb psbVar = arbVar.a;
            psbVar.getClass();
            int i7 = mrb.a[psbVar.ordinal()];
            if (i7 == 1) {
                eVar = crb.e.BestMatch;
            } else if (i7 == i) {
                eVar = crb.e.Closest;
            } else if (i7 == 3) {
                eVar = crb.e.MostPopular;
            } else if (i7 == 4) {
                eVar = crb.e.NewlyAdded;
            } else {
                if (i7 != 5) {
                    k530.a();
                    return null;
                }
                eVar = crb.e.Seasonal;
            }
            eVar2 = eVar;
        }
        Set<uqb> set = arbVar.f;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, set));
        for (uqb uqbVar : set) {
            uqbVar.getClass();
            switch (mrb.d[uqbVar.ordinal()]) {
                case 1:
                    bVar = crb.b.Polyline;
                    break;
                case 2:
                    bVar = crb.b.Geoloc;
                    break;
                case 3:
                    bVar = crb.b.ClusterGeoloc;
                    break;
                case 4:
                    bVar = crb.b.Activities;
                    break;
                case 5:
                    bVar = crb.b.AreaId;
                    break;
                case 6:
                    bVar = crb.b.AreaName;
                    break;
                case 7:
                    bVar = crb.b.AreaType;
                    break;
                case 8:
                    bVar = crb.b.AssociatedAreaIds;
                    break;
                case 9:
                    bVar = crb.b.AvgRating;
                    break;
                case 10:
                    bVar = crb.b.BackgroundColor;
                    break;
                case 11:
                    bVar = crb.b.CityName;
                    break;
                case 12:
                    bVar = crb.b.CountryName;
                    break;
                case 13:
                    bVar = crb.b.CreatedAt;
                    break;
                case 14:
                    bVar = crb.b.DifficultyRating;
                    break;
                case 15:
                    bVar = crb.b.DurationMins;
                    break;
                case 16:
                    bVar = crb.b.DurationMinsHiking;
                    break;
                case 17:
                    bVar = crb.b.DurationMinsTrailRunning;
                    break;
                case 18:
                    bVar = crb.b.DurationMinsMountainBiking;
                    break;
                case 19:
                    bVar = crb.b.DurationMinsCycling;
                    break;
                case 20:
                    bVar = crb.b.ElevationGain;
                    break;
                case 21:
                    bVar = crb.b.ElevationMeters;
                    break;
                case 22:
                    bVar = crb.b.Exclude;
                    break;
                case 23:
                    bVar = crb.b.Features;
                    break;
                case 24:
                    bVar = crb.b.Filters;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    bVar = crb.b.Guides;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    bVar = crb.b.HasGuides;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    bVar = crb.b.Id;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    bVar = crb.b.IndexedAt;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    bVar = crb.b.IsClosed;
                    break;
                case 30:
                    bVar = crb.b.Lat;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    bVar = crb.b.Length;
                    break;
                case 32:
                    bVar = crb.b.LocationType;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    bVar = crb.b.Lng;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    bVar = crb.b.Name;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    bVar = crb.b.NumPhotos;
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    bVar = crb.b.NumReviews;
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    bVar = crb.b.ObjectId;
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    bVar = crb.b.Overview;
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    bVar = crb.b.PhotoUrl;
                    break;
                case 40:
                    bVar = crb.b.PoiCount;
                    break;
                case 41:
                    bVar = crb.b.Popularity;
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    bVar = crb.b.RouteType;
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    bVar = crb.b.TrailCount;
                    break;
                case 44:
                    bVar = crb.b.TrailIds;
                    break;
                case 45:
                    bVar = crb.b.Type;
                    break;
                case 46:
                    bVar = crb.b.VerifiedMapId;
                    break;
                case 47:
                    bVar = crb.b.ShortName;
                    break;
                case 48:
                    bVar = crb.b.Source;
                    break;
                case 49:
                    bVar = crb.b.Slug;
                    break;
                case 50:
                    bVar = crb.b.StateName;
                    break;
                case 51:
                    bVar = crb.b.Subtype;
                    break;
                case 52:
                    bVar = crb.b.LocationLabel;
                    break;
                case 53:
                    bVar = crb.b.TypeLabel;
                    break;
                case 54:
                    bVar = crb.b.BoundaryPath;
                    break;
                case 55:
                    bVar = crb.b.TrailsCount;
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    bVar = crb.b.ParkDownload;
                    break;
                case 57:
                    bVar = crb.b.IsInteractive;
                    break;
                case 58:
                    bVar = crb.b.Description;
                    break;
                case 59:
                    bVar = crb.b.PhotosCount;
                    break;
                default:
                    k530.a();
                    return null;
            }
            arrayList3.add(bVar);
        }
        dob dobVarU = uobVar3.u();
        Integer numValueOf2 = dobVarU != null ? Integer.valueOf((int) dobVarU.b()) : null;
        uobVar3.x();
        Set<vqb> set2 = arbVar.e;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, set2));
        for (vqb vqbVar : set2) {
            vqbVar.getClass();
            int i8 = mrb.c[vqbVar.ordinal()];
            if (i8 == 1) {
                gnbVar = gnb.Trail;
            } else if (i8 == i) {
                gnbVar = gnb.Area;
            } else {
                if (i8 != 3) {
                    k530.a();
                    return null;
                }
                gnbVar = gnb.Poi;
            }
            arrayList4.add(gnbVar);
        }
        Set<zqb> set3 = arbVar.g;
        ArrayList arrayList5 = new ArrayList(jz4.q(10, set3));
        for (zqb zqbVar : set3) {
            zqbVar.getClass();
            switch (mrb.b[zqbVar.ordinal()]) {
                case 1:
                    dVar = crb.d.SearchResults;
                    break;
                case 2:
                    dVar = crb.d.BoundingBox;
                    break;
                case 3:
                    dVar = crb.d.Summary;
                    break;
                case 4:
                    dVar = crb.d.PlaceGeometry;
                    break;
                case 5:
                    dVar = crb.d.Place;
                    break;
                case 6:
                    dVar = crb.d.SearchConfig;
                    break;
                default:
                    k530.a();
                    return null;
            }
            arrayList5.add(dVar);
        }
        yqb yqbVar = arbVar.h;
        yqbVar.getClass();
        crb.c cVar = new crb.c(yqbVar.c(), yqbVar.a(), yqbVar.b());
        Set set4 = arbVar.i;
        ArrayList arrayList6 = new ArrayList(jz4.q(10, set4));
        Iterator it14 = set4.iterator();
        if (it14.hasNext()) {
            throw u.e(it14);
        }
        return new crb(aVar3, hrbVar, enbVar, eVar2, arrayList3, numValueOf2, null, arrayList4, cVar, arrayList5, arrayList6, Boolean.valueOf(arbVar.j), arbVar.d, arbVar.k, arbVar.l, arbVar.m);
    }
}
