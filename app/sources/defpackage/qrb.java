package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qrb {
    public static final msb a(orb.a aVar) {
        fnb[] fnbVarArr = {aVar.getTopLeft(), aVar.getTopRight(), aVar.getBottomRight(), aVar.getBottomLeft()};
        int i = 0;
        while (true) {
            if (i >= 4) {
                fnb topLeft = aVar.getTopLeft();
                if (topLeft == null) {
                    k530.f("Null coordinate after explicit check");
                    return null;
                }
                vie vieVarE = e(topLeft);
                fnb topRight = aVar.getTopRight();
                if (topRight == null) {
                    k530.f("Null coordinate after explicit check");
                    return null;
                }
                vie vieVarE2 = e(topRight);
                fnb bottomRight = aVar.getBottomRight();
                if (bottomRight == null) {
                    k530.f("Null coordinate after explicit check");
                    return null;
                }
                vie vieVarE3 = e(bottomRight);
                fnb bottomLeft = aVar.getBottomLeft();
                if (bottomLeft != null) {
                    return new ksb(vieVarE, vieVarE2, vieVarE3, e(bottomLeft));
                }
                k530.f("Null coordinate after explicit check");
                return null;
            }
            fnb fnbVar = fnbVarArr[i];
            if ((fnbVar != null ? fnbVar.getLat() : null) == null || fnbVar.getLng() == null) {
                return lsb.a;
            }
            i++;
        }
    }

    public static final bqj b(orb.c cVar) {
        bqj bqjVar = new bqj();
        Double durationMinutesHiking = cVar.getDurationMinutesHiking();
        if (durationMinutesHiking != null) {
            double dDoubleValue = durationMinutesHiking.doubleValue();
            xrb xrbVar = xrb.Hiking;
            vu9 vu9Var = wu9.c;
            cv9 cv9Var = cv9.MINUTES;
            bqjVar.put(xrbVar, new wu9(bb20.F0(dDoubleValue, cv9Var)));
            bqjVar.put(xrb.Walking, new wu9(bb20.F0(dDoubleValue, cv9Var)));
        }
        Double durationMinutesTrailRunning = cVar.getDurationMinutesTrailRunning();
        if (durationMinutesTrailRunning != null) {
            double dDoubleValue2 = durationMinutesTrailRunning.doubleValue();
            xrb xrbVar2 = xrb.Running;
            vu9 vu9Var2 = wu9.c;
        }
        Double durationMinutesMountainBiking = cVar.getDurationMinutesMountainBiking();
        if (durationMinutesMountainBiking != null) {
            double dDoubleValue3 = durationMinutesMountainBiking.doubleValue();
            xrb xrbVar3 = xrb.MountainBiking;
            vu9 vu9Var3 = wu9.c;
        }
        Double durationMinutesCycling = cVar.getDurationMinutesCycling();
        if (durationMinutesCycling != null) {
            double dDoubleValue4 = durationMinutesCycling.doubleValue();
            xrb xrbVar4 = xrb.RoadBiking;
            vu9 vu9Var4 = wu9.c;
            cv9 cv9Var2 = cv9.MINUTES;
            bqjVar.put(xrbVar4, new wu9(bb20.F0(dDoubleValue4, cv9Var2)));
            bqjVar.put(xrb.BikeTouring, new wu9(bb20.F0(dDoubleValue4, cv9Var2)));
        }
        return bqjVar.b();
    }

    public static final ArrayList c(orb.c cVar) {
        rrb rrbVar;
        List displayLocations = cVar.getDisplayLocations();
        if (displayLocations == null) {
            k530.f("Display locations is required");
            return null;
        }
        List list = displayLocations;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i = prb.b[((orb.c.EnumC0087c) it.next()).ordinal()];
            if (i == 1) {
                rrbVar = rrb.List;
            } else {
                if (i != 2) {
                    k530.a();
                    return null;
                }
                rrbVar = rrb.Map;
            }
            arrayList.add(rrbVar);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [psb] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [psb] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [psb] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [psb] */
    /* JADX WARN: Type inference failed for: r2v2, types: [psb] */
    /* JADX WARN: Type inference failed for: r2v21, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [psb] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v9, types: [y9a] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    public static final w2v d(orb.b bVar) {
        w2v w2vVar;
        u2v u2vVar;
        ?? r2;
        v2v v2vVar;
        v2v v2vVar2;
        v2v v2vVar3;
        ?? arrayList;
        ?? arrayList2;
        ?? arrayList3;
        ?? arrayList4;
        ?? arrayList5;
        ?? arrayList6;
        oob oobVar;
        kob kobVar;
        mob mobVar;
        ynb ynbVar;
        nnb nnbVar;
        snb snbVar;
        enb filters = bVar.getFilters();
        if (filters != null) {
            Double minRating = filters.getMinRating();
            enb.c elevationGain = filters.getElevationGain();
            if (elevationGain != null) {
                Double minMeters = elevationGain.getMinMeters();
                n3l n3lVar = minMeters != null ? new n3l(minMeters.doubleValue()) : null;
                Double maxMeters = elevationGain.getMaxMeters();
                v2vVar = new v2v(n3lVar, maxMeters != null ? new n3l(maxMeters.doubleValue()) : null);
            } else {
                v2vVar = null;
            }
            enb.c highestPoint = filters.getHighestPoint();
            if (highestPoint != null) {
                Double minMeters2 = highestPoint.getMinMeters();
                n3l n3lVar2 = minMeters2 != null ? new n3l(minMeters2.doubleValue()) : null;
                Double maxMeters2 = highestPoint.getMaxMeters();
                v2vVar2 = new v2v(n3lVar2, maxMeters2 != null ? new n3l(maxMeters2.doubleValue()) : null);
            } else {
                v2vVar2 = null;
            }
            enb.c length = filters.getLength();
            if (length != null) {
                Double minMeters3 = length.getMinMeters();
                n3l n3lVar3 = minMeters3 != null ? new n3l(minMeters3.doubleValue()) : null;
                Double maxMeters3 = length.getMaxMeters();
                v2vVar3 = new v2v(n3lVar3, maxMeters3 != null ? new n3l(maxMeters3.doubleValue()) : null);
            } else {
                v2vVar3 = null;
            }
            Set difficulty = filters.getDifficulty();
            int i = 2;
            if (difficulty != null) {
                Set set = difficulty;
                arrayList = new ArrayList(jz4.q(10, set));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    int i2 = prb.e[((cnb) it.next()).ordinal()];
                    if (i2 == 1) {
                        snbVar = snb.Easy;
                    } else if (i2 == 2) {
                        snbVar = snb.Moderate;
                    } else if (i2 == 3) {
                        snbVar = snb.Hard;
                    } else {
                        if (i2 != 4) {
                            k530.a();
                            return null;
                        }
                        snbVar = snb.Strenuous;
                    }
                    arrayList.add(snbVar);
                }
            } else {
                arrayList = y9a.b;
            }
            Set set2 = filters.getGgz.ACTIVITY java.lang.String();
            if (set2 != null) {
                Set set3 = set2;
                arrayList2 = new ArrayList(jz4.q(10, set3));
                Iterator it2 = set3.iterator();
                while (it2.hasNext()) {
                    switch (prb.f[((anb) it2.next()).ordinal()]) {
                        case 1:
                            nnbVar = nnb.Birding;
                            break;
                        case 2:
                            nnbVar = nnb.Camping;
                            break;
                        case 3:
                            nnbVar = nnb.CrossCountrySkiing;
                            break;
                        case 4:
                            nnbVar = nnb.Fishing;
                            break;
                        case 5:
                            nnbVar = nnb.Hiking;
                            break;
                        case 6:
                            nnbVar = nnb.MountainBiking;
                            break;
                        case 7:
                            nnbVar = nnb.OffRoadDriving;
                            break;
                        case 8:
                            nnbVar = nnb.RoadBiking;
                            break;
                        case 9:
                            nnbVar = nnb.RockClimbing;
                            break;
                        case 10:
                            nnbVar = nnb.ScenicDriving;
                            break;
                        case 11:
                            nnbVar = nnb.Skiing;
                            break;
                        case 12:
                            nnbVar = nnb.Snowshoeing;
                            break;
                        case 13:
                            nnbVar = nnb.TrailRunning;
                            break;
                        case 14:
                            nnbVar = nnb.Running;
                            break;
                        case 15:
                            nnbVar = nnb.Walking;
                            break;
                        case 16:
                            nnbVar = nnb.HorsebackRiding;
                            break;
                        case 17:
                            nnbVar = nnb.Backpacking;
                            break;
                        case 18:
                            nnbVar = nnb.PaddleSports;
                            break;
                        case 19:
                            nnbVar = nnb.BikeTouring;
                            break;
                        case 20:
                            nnbVar = nnb.ViaFerrata;
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    arrayList2.add(nnbVar);
                }
            } else {
                arrayList2 = y9a.b;
            }
            Set set4 = filters.getGgz.FEATURE java.lang.String();
            if (set4 != null) {
                Set set5 = set4;
                arrayList3 = new ArrayList(jz4.q(10, set5));
                Iterator it3 = set5.iterator();
                while (it3.hasNext()) {
                    switch (prb.g[((dnb) it3.next()).ordinal()]) {
                        case 1:
                            ynbVar = ynb.Ada;
                            break;
                        case 2:
                            ynbVar = ynb.Beach;
                            break;
                        case 3:
                            ynbVar = ynb.Cave;
                            break;
                        case 4:
                            ynbVar = ynb.Dogs;
                            break;
                        case 5:
                            ynbVar = ynb.DogsLeash;
                            break;
                        case 6:
                            ynbVar = ynb.Forest;
                            break;
                        case 7:
                            ynbVar = ynb.Lake;
                            break;
                        case 8:
                            ynbVar = ynb.Kids;
                            break;
                        case 9:
                            ynbVar = ynb.HotSprings;
                            break;
                        case 10:
                            ynbVar = ynb.River;
                            break;
                        case 11:
                            ynbVar = ynb.Views;
                            break;
                        case 12:
                            ynbVar = ynb.Waterfall;
                            break;
                        case 13:
                            ynbVar = ynb.WildFlowers;
                            break;
                        case 14:
                            ynbVar = ynb.Wildlife;
                            break;
                        case 15:
                            ynbVar = ynb.RailsTrails;
                            break;
                        case 16:
                            ynbVar = ynb.DogsNo;
                            break;
                        case 17:
                            ynbVar = ynb.CityWalk;
                            break;
                        case 18:
                            ynbVar = ynb.HistoricSite;
                            break;
                        case 19:
                            ynbVar = ynb.Paved;
                            break;
                        case 20:
                            ynbVar = ynb.PartiallyPaved;
                            break;
                        case 21:
                            ynbVar = ynb.Strollers;
                            break;
                        case 22:
                            ynbVar = ynb.PubCrawl;
                            break;
                        case 23:
                            ynbVar = ynb.Event;
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    arrayList3.add(ynbVar);
                }
            } else {
                arrayList3 = y9a.b;
            }
            Set suitability = filters.getSuitability();
            if (suitability != null) {
                Set set6 = suitability;
                w2vVar = null;
                arrayList4 = new ArrayList(jz4.q(10, set6));
                Iterator it4 = set6.iterator();
                while (it4.hasNext()) {
                    switch (prb.h[((enb.e) it4.next()).ordinal()]) {
                        case 1:
                            mobVar = mob.Dogs;
                            break;
                        case 2:
                            mobVar = mob.Kids;
                            break;
                        case 3:
                            mobVar = mob.Ada;
                            break;
                        case 4:
                            mobVar = mob.Strollers;
                            break;
                        case 5:
                            mobVar = mob.Paved;
                            break;
                        case 6:
                            mobVar = mob.PartiallyPaved;
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    arrayList4.add(mobVar);
                }
            } else {
                w2vVar = null;
                arrayList4 = y9a.b;
            }
            Set routeType = filters.getRouteType();
            if (routeType != null) {
                Set set7 = routeType;
                arrayList5 = new ArrayList(jz4.q(10, set7));
                Iterator it5 = set7.iterator();
                while (it5.hasNext()) {
                    int i3 = prb.c[((enb.d) it5.next()).ordinal()];
                    if (i3 == 1) {
                        kobVar = kob.OutAndBack;
                    } else if (i3 == i) {
                        kobVar = kob.Loop;
                    } else {
                        if (i3 != 3) {
                            k530.a();
                            return w2vVar;
                        }
                        kobVar = kob.PointToPoint;
                    }
                    arrayList5.add(kobVar);
                    i = 2;
                }
            } else {
                arrayList5 = y9a.b;
            }
            Set trailTraffic = filters.getTrailTraffic();
            if (trailTraffic != null) {
                Set set8 = trailTraffic;
                arrayList6 = new ArrayList(jz4.q(10, set8));
                Iterator it6 = set8.iterator();
                while (it6.hasNext()) {
                    int i4 = prb.i[((enb.f) it6.next()).ordinal()];
                    if (i4 == 1) {
                        oobVar = oob.Light;
                    } else if (i4 == 2) {
                        oobVar = oob.Moderate;
                    } else {
                        if (i4 != 3) {
                            k530.a();
                            return w2vVar;
                        }
                        oobVar = oob.Heavy;
                    }
                    arrayList6.add(oobVar);
                }
            } else {
                arrayList6 = y9a.b;
            }
            u2vVar = new u2v(minRating, v2vVar, v2vVar2, v2vVar3, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6);
        } else {
            w2vVar = null;
            u2vVar = null;
        }
        String sort = bVar.getSort();
        if (sort != null) {
            switch (sort) {
                case "newly_added":
                    r2 = psb.NewlyAdded;
                    break;
                case "closest":
                    r2 = psb.Closest;
                    break;
                case "seasonal":
                    r2 = psb.Seasonal;
                    break;
                case "most_popular":
                    r2 = psb.MostPopular;
                    break;
                case "best_match":
                    r2 = psb.BestMatch;
                    break;
                default:
                    r2 = w2vVar;
                    break;
            }
        } else {
            r2 = w2vVar;
        }
        List recordTypesToReturn = bVar.getRecordTypesToReturn();
        if (recordTypesToReturn == null) {
            recordTypesToReturn = y9a.b;
        }
        return new w2v(u2vVar, r2, recordTypesToReturn);
    }

    public static final vie e(fnb fnbVar) {
        Double lat = fnbVar.getLat();
        if (lat == null) {
            k530.f("Missing latitude, should have already verified before this step");
            return null;
        }
        double dDoubleValue = lat.doubleValue();
        Double lng = fnbVar.getLng();
        if (lng != null) {
            return new vie(dDoubleValue, lng.doubleValue(), (n3l) null);
        }
        k530.f("Missing longitude, should have already verified before this step");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.util.List] */
    public static final Object f(orb.c cVar) {
        Double lat;
        urb urbVar;
        trb trbVar;
        ?? arrayList;
        try {
            ect ectVar = gct.c;
            Long id = cVar.getId();
            long jLongValue = id != null ? id.longValue() : 0L;
            String name = cVar.getName();
            if (name == null) {
                throw new IllegalStateException("name is required");
            }
            String shortName = cVar.getShortName();
            orb.c.d geoLocation = cVar.getGeoLocation();
            if (geoLocation == null || (lat = geoLocation.getLat()) == null) {
                throw new IllegalStateException("latitude is required");
            }
            double dDoubleValue = lat.doubleValue();
            Double lng = cVar.getGeoLocation().getLng();
            if (lng == null) {
                throw new IllegalStateException("longitude is required");
            }
            vie vieVar = new vie(dDoubleValue, lng.doubleValue(), (n3l) null);
            Boolean isInteractive = cVar.getIsInteractive();
            if (isInteractive == null) {
                throw new IllegalStateException("isInteractive is required");
            }
            boolean zBooleanValue = isInteractive.booleanValue();
            Boolean hasApplicableTrails = cVar.getHasApplicableTrails();
            if (hasApplicableTrails == null) {
                throw new IllegalStateException("hasApplicableTrails is required");
            }
            boolean zBooleanValue2 = hasApplicableTrails.booleanValue();
            orb.c.a areaType = cVar.getAreaType();
            int i = areaType == null ? -1 : prb.d[areaType.ordinal()];
            if (i == -1) {
                urbVar = urb.Other;
            } else {
                if (i != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                urbVar = urb.National;
            }
            urb urbVar2 = urbVar;
            String objectId = cVar.getObjectId();
            if (objectId == null) {
                throw new IllegalStateException("object ID is required");
            }
            Double popularity = cVar.getPopularity();
            double dDoubleValue2 = popularity != null ? popularity.doubleValue() : 0.0d;
            ArrayList arrayListC = c(cVar);
            Integer trailsCount = cVar.getTrailsCount();
            if (trailsCount == null) {
                throw new IllegalStateException("trail count is required");
            }
            int iIntValue = trailsCount.intValue();
            String cityName = cVar.getCityName();
            String stateName = cVar.getStateName();
            String locationLabel = cVar.getLocationLabel();
            if (locationLabel == null) {
                throw new IllegalStateException("location label is required");
            }
            orb.c.f parkDownload = cVar.getParkDownload();
            if (parkDownload != null) {
                Long serverDownloadEstimate = parkDownload.getServerDownloadEstimate();
                uih uihVar = serverDownloadEstimate != null ? new uih(serverDownloadEstimate.longValue()) : null;
                Long boundaryLastUpdatedTimestamp = parkDownload.getBoundaryLastUpdatedTimestamp();
                trbVar = new trb(uihVar, boundaryLastUpdatedTimestamp != null ? xty.a(aij.D(boundaryLastUpdatedTimestamp.longValue())) : null, parkDownload.getDownloadTrailsCount(), Intrinsics.f(parkDownload.getIsInteractive(), Boolean.TRUE));
            } else {
                trbVar = null;
            }
            List<orb.c.e> guides = cVar.getGuides();
            if (guides != null) {
                arrayList = new ArrayList();
                for (orb.c.e eVar : guides) {
                    Long id2 = eVar.getId();
                    srb srbVar = id2 != null ? new srb(id2.longValue(), eVar.getSlug(), eVar.getName(), eVar.getNameWithFormatting(), eVar.getBackgroundColor(), eVar.getPhotoUrl(), eVar.getTrailCount()) : null;
                    if (srbVar != null) {
                        arrayList.add(srbVar);
                    }
                }
            } else {
                arrayList = y9a.b;
            }
            return new vrb(jLongValue, name, shortName, vieVar, zBooleanValue, zBooleanValue2, urbVar2, objectId, dDoubleValue2, arrayListC, iIntValue, locationLabel, cityName, stateName, trbVar, arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Object g(orb.c cVar) {
        try {
            ect ectVar = gct.c;
            String name = cVar.getName();
            if (name == null) {
                throw new IllegalStateException("name is required");
            }
            Long id = cVar.getId();
            long jLongValue = id != null ? id.longValue() : 0L;
            String stateName = cVar.getStateName();
            String str = (stateName == null || stateName.equals(name)) ? null : stateName;
            String countryName = cVar.getCountryName();
            return new wpb(jLongValue, name, str, (countryName == null || countryName.equals(name)) ? null : countryName);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final Object h(orb.c cVar) {
        Double lat;
        try {
            ect ectVar = gct.c;
            Long id = cVar.getId();
            if (id == null) {
                throw new IllegalStateException("ID is required");
            }
            long jLongValue = id.longValue();
            String name = cVar.getName();
            if (name == null) {
                throw new IllegalStateException("name is required");
            }
            String objectId = cVar.getObjectId();
            if (objectId == null) {
                throw new IllegalStateException("object ID is required");
            }
            orb.c.d geoLocation = cVar.getGeoLocation();
            if (geoLocation == null || (lat = geoLocation.getLat()) == null) {
                throw new IllegalStateException("latitude is required");
            }
            double dDoubleValue = lat.doubleValue();
            Double lng = cVar.getGeoLocation().getLng();
            if (lng == null) {
                throw new IllegalStateException("longitude is required");
            }
            double dDoubleValue2 = lng.doubleValue();
            Double elevationMeters = cVar.getElevationMeters();
            vie vieVar = new vie(dDoubleValue, dDoubleValue2, elevationMeters != null ? new n3l(elevationMeters.doubleValue()) : null);
            Integer photosCount = cVar.getPhotosCount();
            boolean z = false;
            if (photosCount != null && photosCount.intValue() > 0) {
                z = true;
            }
            boolean z2 = z;
            String subType = cVar.getSubType();
            if (subType != null) {
                lqq.Companion.getClass();
                lqq lqqVarA = kqq.a(subType);
                if (lqqVarA != null) {
                    String typeLabel = cVar.getTypeLabel();
                    Double popularity = cVar.getPopularity();
                    return new wrb(jLongValue, vieVar, name, objectId, z2, lqqVarA, typeLabel, popularity != null ? popularity.doubleValue() : 0.0d);
                }
            }
            throw new IllegalStateException("type is required");
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0180  */
    /* JADX WARN: Code duplicated, block: B:103:0x0183  */
    /* JADX WARN: Code duplicated, block: B:106:0x018b  */
    /* JADX WARN: Code duplicated, block: B:107:0x018e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0196  */
    /* JADX WARN: Code duplicated, block: B:111:0x0199  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:119:0x01af  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:123:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01db  */
    /* JADX WARN: Code duplicated, block: B:135:0x01de  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:146:0x01fc A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0204  */
    /* JADX WARN: Code duplicated, block: B:150:0x0211 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0216  */
    /* JADX WARN: Code duplicated, block: B:154:0x021e A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0223  */
    /* JADX WARN: Code duplicated, block: B:158:0x022b A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0232  */
    /* JADX WARN: Code duplicated, block: B:162:0x023c A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0243  */
    /* JADX WARN: Code duplicated, block: B:166:0x0255  */
    /* JADX WARN: Code duplicated, block: B:167:0x0258  */
    /* JADX WARN: Code duplicated, block: B:170:0x0264 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x026b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0273 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0279 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0287 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x028d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0293  */
    /* JADX WARN: Code duplicated, block: B:185:0x029d A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:44:0x00a0, B:46:0x00a8, B:50:0x00b4, B:52:0x00ba, B:54:0x00c0, B:56:0x00c9, B:58:0x00cf, B:60:0x00d5, B:64:0x00e3, B:73:0x00fa, B:77:0x0111, B:81:0x0124, B:83:0x012a, B:85:0x0130, B:87:0x013e, B:91:0x0155, B:93:0x015b, B:95:0x0161, B:97:0x016b, B:99:0x0176, B:104:0x0185, B:108:0x0190, B:112:0x019b, B:116:0x01a6, B:120:0x01b1, B:124:0x01bf, B:128:0x01ca, B:132:0x01d5, B:136:0x01e0, B:140:0x01eb, B:144:0x01f6, B:146:0x01fc, B:148:0x0206, B:150:0x0211, B:152:0x0218, B:154:0x021e, B:156:0x0225, B:158:0x022b, B:160:0x0234, B:162:0x023c, B:164:0x0245, B:168:0x025a, B:170:0x0264, B:172:0x026d, B:174:0x0273, B:176:0x0279, B:178:0x0287, B:179:0x0289, B:183:0x0297, B:185:0x029d, B:188:0x02b2, B:88:0x0148, B:90:0x014f, B:80:0x011a, B:76:0x0107, B:65:0x00e6, B:66:0x00eb, B:67:0x00ec, B:68:0x00ef, B:72:0x00f7), top: B:227:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:196:0x02d0 A[Catch: all -> 0x02e7, TryCatch #0 {all -> 0x02e7, blocks: (B:190:0x02b8, B:194:0x02ca, B:196:0x02d0, B:201:0x02f2, B:202:0x02fc, B:203:0x0305, B:204:0x0306, B:205:0x030f), top: B:226:0x02b8 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:209:0x031d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0328  */
    /* JADX WARN: Code duplicated, block: B:216:0x033c  */
    /* JADX WARN: Code duplicated, block: B:217:0x033e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0175  */
    public static final List i(orb orbVar, ofy ofyVar) {
        Iterator it;
        jsb jsbVar;
        Object fctVar;
        Throwable thB;
        Object obj;
        gsb gsbVar;
        csb csbVar;
        orb.c.d clusterGeoLocation;
        csb csbVar2;
        String cityName;
        String str;
        String stateName;
        String str2;
        String stateName2;
        String str3;
        String countryName;
        String str4;
        String countryName2;
        String str5;
        String areaName;
        String str6;
        String cityName2;
        String str7;
        String stateName3;
        String str8;
        String stateName4;
        String str9;
        String countryName3;
        String str10;
        String countryName4;
        String str11;
        Integer areaId;
        long jIntValue;
        Long verifiedMapId;
        long jLongValue;
        Double lengthInMeters;
        double dDoubleValue;
        Double elevationGainMeters;
        double dDoubleValue2;
        Double durationMinutes;
        double dDoubleValue3;
        String profilePhotoUrl;
        String str12;
        Boolean isClosed;
        boolean zBooleanValue;
        orb.c.h ugcLabel;
        hsb hsbVar;
        orb.c.b badge;
        yrb yrbVar;
        Double popularity;
        double d;
        double dDoubleValue4;
        asb asbVarA;
        yrb yrbVar2;
        hsb hsbVar2;
        List userIds;
        Double lat;
        Double lat2;
        List searchResults = orbVar.getSearchResults();
        if (searchResults == null) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = searchResults.iterator();
        while (it2.hasNext()) {
            orb.c cVar = (orb.c) it2.next();
            orb.c.g type = cVar.getType();
            int i = type == null ? -1 : prb.a[type.ordinal()];
            if (i != -1) {
                if (i != 1) {
                    if (i == 2) {
                        Object objF = f(cVar);
                        Throwable thB2 = gct.b(objF);
                        if (thB2 != null) {
                            tfj tfjVarA = ofyVar.a();
                            Long id = cVar.getId();
                            tfj.h(tfjVarA, "ExploreSearchResponseApiModelToDomain", rr4.j(id != null ? id : "UNKNOWN", "Couldn't convert park search result, remote ID "), thB2, null, null, 24);
                        }
                        jsbVar = (jsb) (objF instanceof fct ? null : objF);
                    } else {
                        if (i != 3) {
                            k530.a();
                            return null;
                        }
                        Object objH = h(cVar);
                        Throwable thB3 = gct.b(objH);
                        if (thB3 != null) {
                            tfj tfjVarA2 = ofyVar.a();
                            Long id2 = cVar.getId();
                            tfj.h(tfjVarA2, "ExploreSearchResponseApiModelToDomain", rr4.j(id2 != null ? id2 : "UNKNOWN", "Couldn't convert poi search result, remote ID "), thB3, null, null, 24);
                        }
                        jsbVar = (jsb) (objH instanceof fct ? null : objH);
                    }
                    it = it2;
                } else {
                    try {
                        ect ectVar = gct.c;
                        Long id3 = cVar.getId();
                        long jLongValue2 = id3 != null ? id3.longValue() : 0L;
                        String objectId = cVar.getObjectId();
                        if (objectId == null) {
                            throw new IllegalStateException("object ID is required");
                        }
                        Integer numPhotos = cVar.getNumPhotos();
                        int iIntValue = numPhotos != null ? numPhotos.intValue() : 0;
                        String name = cVar.getName();
                        if (name == null) {
                            throw new IllegalStateException("name is required");
                        }
                        enb.d routeType = cVar.getRouteType();
                        if (routeType == null) {
                            gsbVar = gsb.Unknown;
                        } else {
                            int i2 = prb.c[routeType.ordinal()];
                            if (i2 == 1) {
                                gsbVar = gsb.OutAndBack;
                            } else if (i2 == 2) {
                                gsbVar = gsb.Loop;
                            } else {
                                if (i2 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                gsbVar = gsb.PointToPoint;
                            }
                            if (gsbVar == null) {
                                gsbVar = gsb.Unknown;
                            }
                        }
                        gsb gsbVar2 = gsbVar;
                        bsb bsbVarA = lrb.a(cVar);
                        double dDoubleValue5 = cVar.getAvgRating() == null ? 0.0d : cVar.getAvgRating().doubleValue();
                        int iIntValue2 = cVar.getNumReviews() == null ? 0 : cVar.getNumReviews().intValue();
                        orb.c.d geoLocation = cVar.getGeoLocation();
                        if (geoLocation == null || (lat2 = geoLocation.getLat()) == null) {
                            k530.f("latitude is required");
                        } else {
                            double dDoubleValue6 = lat2.doubleValue();
                            Double lng = cVar.getGeoLocation().getLng();
                            if (lng != null) {
                                csbVar = new csb(dDoubleValue6, lng.doubleValue());
                            } else {
                                k530.f("longitude is required");
                            }
                            clusterGeoLocation = cVar.getClusterGeoLocation();
                            if (clusterGeoLocation != null || (lat = clusterGeoLocation.getLat()) == null) {
                                csbVar2 = null;
                            } else {
                                double dDoubleValue7 = lat.doubleValue();
                                Double lng2 = clusterGeoLocation.getLng();
                                if (lng2 != null) {
                                    csbVar2 = new csb(dDoubleValue7, lng2.doubleValue());
                                } else {
                                    csbVar2 = null;
                                }
                            }
                            cityName = cVar.getCityName();
                            if (cityName == null) {
                                str = "";
                            } else {
                                str = cityName;
                            }
                            stateName = cVar.getStateName();
                            if (stateName == null) {
                                str2 = "";
                            } else {
                                str2 = stateName;
                            }
                            stateName2 = cVar.getStateName();
                            if (stateName2 == null) {
                                str3 = "";
                            } else {
                                str3 = stateName2;
                            }
                            countryName = cVar.getCountryName();
                            if (countryName == null) {
                                str4 = "";
                            } else {
                                str4 = countryName;
                            }
                            countryName2 = cVar.getCountryName();
                            if (countryName2 == null) {
                                str5 = "";
                            } else {
                                str5 = countryName2;
                            }
                            dsb dsbVar = new dsb(str, str2, str3, str4, str5);
                            areaName = cVar.getAreaName();
                            if (areaName == null) {
                                str6 = "";
                            } else {
                                str6 = areaName;
                            }
                            cityName2 = cVar.getCityName();
                            if (cityName2 == null) {
                                str7 = "";
                            } else {
                                str7 = cityName2;
                            }
                            stateName3 = cVar.getStateName();
                            if (stateName3 == null) {
                                str8 = "";
                            } else {
                                str8 = stateName3;
                            }
                            stateName4 = cVar.getStateName();
                            if (stateName4 == null) {
                                str9 = "";
                            } else {
                                str9 = stateName4;
                            }
                            countryName3 = cVar.getCountryName();
                            if (countryName3 == null) {
                                str10 = "";
                            } else {
                                str10 = countryName3;
                            }
                            countryName4 = cVar.getCountryName();
                            if (countryName4 == null) {
                                str11 = "";
                            } else {
                                str11 = countryName4;
                            }
                            areaId = cVar.getAreaId();
                            if (areaId != null) {
                                jIntValue = areaId.intValue();
                            } else {
                                jIntValue = 0;
                            }
                            esb esbVar = new esb(jIntValue, str6, str7, str8, str9, str10, str11);
                            verifiedMapId = cVar.getVerifiedMapId();
                            if (verifiedMapId != null) {
                                jLongValue = verifiedMapId.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            lengthInMeters = cVar.getLengthInMeters();
                            if (lengthInMeters != null) {
                                dDoubleValue = lengthInMeters.doubleValue();
                            } else {
                                dDoubleValue = 0.0d;
                            }
                            elevationGainMeters = cVar.getElevationGainMeters();
                            if (elevationGainMeters != null) {
                                dDoubleValue2 = elevationGainMeters.doubleValue();
                            } else {
                                dDoubleValue2 = 0.0d;
                            }
                            vu9 vu9Var = wu9.c;
                            durationMinutes = cVar.getDurationMinutes();
                            if (durationMinutes != null) {
                                dDoubleValue3 = durationMinutes.doubleValue();
                            } else {
                                dDoubleValue3 = 0.0d;
                            }
                            long jF0 = bb20.F0(dDoubleValue3, cv9.MINUTES);
                            bqj bqjVarB = b(cVar);
                            profilePhotoUrl = cVar.getProfilePhotoUrl();
                            if (profilePhotoUrl == null) {
                                str12 = "";
                            } else {
                                str12 = profilePhotoUrl;
                            }
                            String encodedPolyline = cVar.getEncodedPolyline();
                            isClosed = cVar.getIsClosed();
                            if (isClosed != null) {
                                zBooleanValue = isClosed.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            ugcLabel = cVar.getUgcLabel();
                            if (ugcLabel != null) {
                                if (ugcLabel.getDisplayName() != null) {
                                    String displayName = ugcLabel.getDisplayName();
                                    userIds = ugcLabel.getUserIds();
                                    if (userIds == null) {
                                        userIds = y9a.b;
                                    }
                                    hsbVar2 = new hsb(displayName, userIds);
                                } else {
                                    hsbVar2 = null;
                                }
                                hsbVar = hsbVar2;
                            } else {
                                objectId = objectId;
                                hsbVar = null;
                            }
                            badge = cVar.getBadge();
                            if (badge != null) {
                                zrb zrbVar = asb.Companion;
                                String ugcType = badge.getUgcType();
                                zrbVar.getClass();
                                asbVarA = zrb.a(ugcType);
                                String displayName2 = badge.getDisplayName();
                                if (asbVarA != null || displayName2 == null) {
                                    it = it2;
                                    yrbVar2 = null;
                                } else {
                                    it = it2;
                                    try {
                                        yrbVar2 = new yrb(asbVarA, displayName2, badge.getCount());
                                    } catch (Throwable th) {
                                        th = th;
                                        ect ectVar2 = gct.c;
                                        fctVar = new fct(th);
                                    }
                                }
                                yrbVar = yrbVar2;
                            } else {
                                it = it2;
                                yrbVar = null;
                            }
                            popularity = cVar.getPopularity();
                            if (popularity != null) {
                                d = dDoubleValue;
                                dDoubleValue4 = popularity.doubleValue();
                            } else {
                                d = dDoubleValue;
                                dDoubleValue4 = 0.0d;
                            }
                            fctVar = new isb(jLongValue2, objectId, name, csbVar, csbVar2, dsbVar, gsbVar2, bsbVarA, dDoubleValue5, iIntValue, iIntValue2, esbVar, jLongValue, d, dDoubleValue2, jF0, bqjVarB, str12, encodedPolyline, zBooleanValue, hsbVar, yrbVar, dDoubleValue4);
                            thB = gct.b(fctVar);
                            if (thB != null) {
                                tfj tfjVarA3 = ofyVar.a();
                                Long id4 = cVar.getId();
                                tfj.h(tfjVarA3, "ExploreSearchResponseApiModelToDomain", rr4.j(id4 != null ? id4 : "UNKNOWN", "Couldn't convert trail search result, remote ID "), thB, null, null, 24);
                            }
                            if (fctVar instanceof fct) {
                                obj = null;
                            } else {
                                obj = fctVar;
                            }
                            jsbVar = (jsb) obj;
                        }
                        csbVar = null;
                        clusterGeoLocation = cVar.getClusterGeoLocation();
                        if (clusterGeoLocation != null) {
                            csbVar2 = null;
                        } else {
                            csbVar2 = null;
                        }
                        cityName = cVar.getCityName();
                        if (cityName == null) {
                            str = "";
                        } else {
                            str = cityName;
                        }
                        stateName = cVar.getStateName();
                        if (stateName == null) {
                            str2 = "";
                        } else {
                            str2 = stateName;
                        }
                        stateName2 = cVar.getStateName();
                        if (stateName2 == null) {
                            str3 = "";
                        } else {
                            str3 = stateName2;
                        }
                        countryName = cVar.getCountryName();
                        if (countryName == null) {
                            str4 = "";
                        } else {
                            str4 = countryName;
                        }
                        countryName2 = cVar.getCountryName();
                        if (countryName2 == null) {
                            str5 = "";
                        } else {
                            str5 = countryName2;
                        }
                        dsb dsbVar2 = new dsb(str, str2, str3, str4, str5);
                        areaName = cVar.getAreaName();
                        if (areaName == null) {
                            str6 = "";
                        } else {
                            str6 = areaName;
                        }
                        cityName2 = cVar.getCityName();
                        if (cityName2 == null) {
                            str7 = "";
                        } else {
                            str7 = cityName2;
                        }
                        stateName3 = cVar.getStateName();
                        if (stateName3 == null) {
                            str8 = "";
                        } else {
                            str8 = stateName3;
                        }
                        stateName4 = cVar.getStateName();
                        if (stateName4 == null) {
                            str9 = "";
                        } else {
                            str9 = stateName4;
                        }
                        countryName3 = cVar.getCountryName();
                        if (countryName3 == null) {
                            str10 = "";
                        } else {
                            str10 = countryName3;
                        }
                        countryName4 = cVar.getCountryName();
                        if (countryName4 == null) {
                            str11 = "";
                        } else {
                            str11 = countryName4;
                        }
                        areaId = cVar.getAreaId();
                        if (areaId != null) {
                            jIntValue = areaId.intValue();
                        } else {
                            jIntValue = 0;
                        }
                        esb esbVar2 = new esb(jIntValue, str6, str7, str8, str9, str10, str11);
                        verifiedMapId = cVar.getVerifiedMapId();
                        if (verifiedMapId != null) {
                            jLongValue = verifiedMapId.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        lengthInMeters = cVar.getLengthInMeters();
                        if (lengthInMeters != null) {
                            dDoubleValue = lengthInMeters.doubleValue();
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        elevationGainMeters = cVar.getElevationGainMeters();
                        if (elevationGainMeters != null) {
                            dDoubleValue2 = elevationGainMeters.doubleValue();
                        } else {
                            dDoubleValue2 = 0.0d;
                        }
                        vu9 vu9Var2 = wu9.c;
                        durationMinutes = cVar.getDurationMinutes();
                        if (durationMinutes != null) {
                            dDoubleValue3 = durationMinutes.doubleValue();
                        } else {
                            dDoubleValue3 = 0.0d;
                        }
                        long jF1 = bb20.F0(dDoubleValue3, cv9.MINUTES);
                        bqj bqjVarB2 = b(cVar);
                        profilePhotoUrl = cVar.getProfilePhotoUrl();
                        if (profilePhotoUrl == null) {
                            str12 = "";
                        } else {
                            str12 = profilePhotoUrl;
                        }
                        String encodedPolyline2 = cVar.getEncodedPolyline();
                        isClosed = cVar.getIsClosed();
                        if (isClosed != null) {
                            zBooleanValue = isClosed.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        ugcLabel = cVar.getUgcLabel();
                        if (ugcLabel != null) {
                            if (ugcLabel.getDisplayName() != null) {
                                String displayName3 = ugcLabel.getDisplayName();
                                userIds = ugcLabel.getUserIds();
                                if (userIds == null) {
                                    userIds = y9a.b;
                                }
                                hsbVar2 = new hsb(displayName3, userIds);
                            } else {
                                hsbVar2 = null;
                            }
                            hsbVar = hsbVar2;
                        } else {
                            objectId = objectId;
                            hsbVar = null;
                        }
                        badge = cVar.getBadge();
                        if (badge != null) {
                            zrb zrbVar2 = asb.Companion;
                            String ugcType2 = badge.getUgcType();
                            zrbVar2.getClass();
                            asbVarA = zrb.a(ugcType2);
                            String displayName4 = badge.getDisplayName();
                            if (asbVarA != null) {
                                it = it2;
                                yrbVar2 = null;
                            } else {
                                it = it2;
                                yrbVar2 = null;
                            }
                            yrbVar = yrbVar2;
                        } else {
                            it = it2;
                            yrbVar = null;
                        }
                        popularity = cVar.getPopularity();
                        if (popularity != null) {
                            d = dDoubleValue;
                            dDoubleValue4 = popularity.doubleValue();
                        } else {
                            d = dDoubleValue;
                            dDoubleValue4 = 0.0d;
                        }
                        fctVar = new isb(jLongValue2, objectId, name, csbVar, csbVar2, dsbVar2, gsbVar2, bsbVarA, dDoubleValue5, iIntValue, iIntValue2, esbVar2, jLongValue, d, dDoubleValue2, jF1, bqjVarB2, str12, encodedPolyline2, zBooleanValue, hsbVar, yrbVar, dDoubleValue4);
                        thB = gct.b(fctVar);
                        if (thB != null) {
                            tfj tfjVarA4 = ofyVar.a();
                            Long id5 = cVar.getId();
                            tfj.h(tfjVarA4, "ExploreSearchResponseApiModelToDomain", rr4.j(id5 != null ? id5 : "UNKNOWN", "Couldn't convert trail search result, remote ID "), thB, null, null, 24);
                        }
                        if (fctVar instanceof fct) {
                            obj = null;
                        } else {
                            obj = fctVar;
                        }
                        jsbVar = (jsb) obj;
                    } catch (Throwable th2) {
                        th = th2;
                        it = it2;
                    }
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                    thB = gct.b(fctVar);
                    if (thB != null) {
                        tfj tfjVarA5 = ofyVar.a();
                        Long id6 = cVar.getId();
                        tfj.h(tfjVarA5, "ExploreSearchResponseApiModelToDomain", rr4.j(id6 != null ? id6 : "UNKNOWN", "Couldn't convert trail search result, remote ID "), thB, null, null, 24);
                    }
                    if (fctVar instanceof fct) {
                        obj = null;
                    } else {
                        obj = fctVar;
                    }
                    jsbVar = (jsb) obj;
                }
            } else {
                it = it2;
                jsbVar = null;
            }
            if (jsbVar != null) {
                arrayList.add(jsbVar);
            }
            it2 = it;
        }
        return arrayList;
    }
}
