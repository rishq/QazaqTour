package defpackage;

import com.alltrails.model.filter.AroundPointFilter;
import com.alltrails.model.filter.BoundingBoxFilter;
import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.FilterKt;
import com.alltrails.model.filter.LocationFilter;
import com.alltrails.model.filter.RangeFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nyc {
    public static final Integer a(Double d, boolean z) {
        int iDoubleValue;
        if (d == null) {
            return null;
        }
        if (z) {
            int iDoubleValue2 = (int) d.doubleValue();
            if (iDoubleValue2 > 40) {
                iDoubleValue2 = ((iDoubleValue2 - 40) * 8) + 40;
            }
            iDoubleValue = (int) (((double) iDoubleValue2) * 0.621371d);
        } else {
            iDoubleValue = (int) d.doubleValue();
            if (iDoubleValue > 30) {
                iDoubleValue = ((iDoubleValue - 30) * 5) + 30;
            }
        }
        return Integer.valueOf(iDoubleValue);
    }

    public static final Integer b(Double d) {
        if (d != null) {
            return Integer.valueOf((int) new n3l(d.doubleValue()).c());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:108:0x020c  */
    /* JADX WARN: Code duplicated, block: B:110:0x020f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0212  */
    /* JADX WARN: Code duplicated, block: B:115:0x0219  */
    /* JADX WARN: Code duplicated, block: B:116:0x021c  */
    /* JADX WARN: Code duplicated, block: B:117:0x021f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0227  */
    /* JADX WARN: Code duplicated, block: B:123:0x0234  */
    /* JADX WARN: Code duplicated, block: B:125:0x0239  */
    /* JADX WARN: Code duplicated, block: B:127:0x0244  */
    /* JADX WARN: Code duplicated, block: B:129:0x0247  */
    /* JADX WARN: Code duplicated, block: B:131:0x024a  */
    /* JADX WARN: Code duplicated, block: B:133:0x024d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0250  */
    /* JADX WARN: Code duplicated, block: B:136:0x0253  */
    /* JADX WARN: Code duplicated, block: B:138:0x0257  */
    /* JADX WARN: Code duplicated, block: B:139:0x025a  */
    /* JADX WARN: Code duplicated, block: B:140:0x025d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0260  */
    /* JADX WARN: Code duplicated, block: B:143:0x0265  */
    /* JADX WARN: Code duplicated, block: B:146:0x0271  */
    /* JADX WARN: Code duplicated, block: B:149:0x0282  */
    /* JADX WARN: Code duplicated, block: B:151:0x028a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0295  */
    /* JADX WARN: Code duplicated, block: B:155:0x0298  */
    /* JADX WARN: Code duplicated, block: B:157:0x029b  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:161:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:166:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:169:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:172:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:174:0x02d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:179:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:181:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:185:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:186:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:188:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:190:0x0302  */
    /* JADX WARN: Code duplicated, block: B:192:0x0305  */
    /* JADX WARN: Code duplicated, block: B:195:0x030c  */
    /* JADX WARN: Code duplicated, block: B:196:0x030f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0312  */
    /* JADX WARN: Code duplicated, block: B:201:0x031d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0321  */
    /* JADX WARN: Code duplicated, block: B:205:0x032c  */
    /* JADX WARN: Code duplicated, block: B:207:0x032f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0332  */
    /* JADX WARN: Code duplicated, block: B:210:0x0335  */
    /* JADX WARN: Code duplicated, block: B:212:0x0339  */
    /* JADX WARN: Code duplicated, block: B:213:0x033c  */
    /* JADX WARN: Code duplicated, block: B:214:0x033f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0343  */
    /* JADX WARN: Code duplicated, block: B:218:0x034e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0351  */
    /* JADX WARN: Code duplicated, block: B:222:0x0354  */
    /* JADX WARN: Code duplicated, block: B:223:0x0357  */
    /* JADX WARN: Code duplicated, block: B:225:0x035b  */
    /* JADX WARN: Code duplicated, block: B:226:0x035e  */
    /* JADX WARN: Code duplicated, block: B:228:0x0365  */
    /* JADX WARN: Code duplicated, block: B:238:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x029e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x02c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0193  */
    /* JADX WARN: Code duplicated, block: B:91:0x0199  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01dc  */
    public static ubb c(Filter filter, long j, es0 es0Var, boolean z, ovb ovbVar, ibb ibbVar, aab aabVar, int i) {
        ArrayList arrayList;
        Double dValueOf;
        BoundingBoxFilter boundingBox;
        double northEastLatitude;
        LocationFilter location;
        LocationFilter location2;
        Double dValueOf2;
        BoundingBoxFilter boundingBox2;
        double northEastLongitude;
        Double minimumRating;
        ovb ovbVar2;
        Long lValueOf;
        List<Filter.RouteType> routeTypes;
        ArrayList arrayList2;
        is0 is0Var;
        List<Filter.TrailCompletionTypes> trailCompletion;
        ArrayList arrayList3;
        List<Filter.Traffic> trailTraffic;
        ArrayList arrayList4;
        qi0 qi0Var;
        List listC;
        int i2;
        ki0 ki0Var;
        int i3;
        ArrayList arrayList5;
        os0 os0Var;
        int i4;
        int i5;
        ArrayList arrayList6;
        ms0 ms0Var;
        int i6;
        int i7;
        is0 is0Var2;
        ArrayList arrayList7;
        Iterator it;
        Filter.RouteType routeType;
        Iterator it2;
        String str;
        gs0 gs0Var;
        int i8;
        AroundPointFilter aroundPoint;
        AroundPointFilter aroundPoint2;
        as0 as0Var;
        ovb ovbVar3 = (i & 8) != 0 ? null : ovbVar;
        ibb ibbVar2 = (i & 16) != 0 ? null : ibbVar;
        aab aabVar2 = (i & 32) != 0 ? null : aabVar;
        boolean z2 = (i & 64) == 0;
        filter.getClass();
        es0Var.getClass();
        String str2 = (String) CollectionsKt.firstOrNull(filter.getActivityUids());
        List<String> featureUids = filter.getFeatureUids();
        List<Filter.Difficulty> difficulties = filter.getDifficulties();
        if (difficulties != null) {
            arrayList = new ArrayList();
            for (Filter.Difficulty difficulty : difficulties) {
                if (difficulty != null) {
                    int i9 = myc.f[difficulty.ordinal()];
                    if (i9 == 1) {
                        as0Var = as0.Easy;
                    } else if (i9 == 2) {
                        as0Var = as0.Moderate;
                    } else if (i9 == 3) {
                        as0Var = as0.Hard;
                    } else {
                        if (i9 != 4) {
                            k530.a();
                            return null;
                        }
                        as0Var = as0.Strenuous;
                    }
                } else {
                    as0Var = null;
                }
                if (as0Var != null) {
                    arrayList.add(as0Var);
                }
            }
        } else {
            arrayList = null;
        }
        Integer distanceAway = filter.getDistanceAway();
        w3l w3lVar = distanceAway != null ? new w3l(new n3l(distanceAway.intValue()).b()) : null;
        Long lValueOf2 = w3lVar != null ? Long.valueOf(gmk.c(w3lVar.a)) : null;
        RangeFilter elevationGain = filter.getElevationGain();
        Integer numB = b(elevationGain != null ? elevationGain.getMin() : null);
        RangeFilter elevationGain2 = filter.getElevationGain();
        String str3 = "{'min':" + numB + ", 'max':" + b(elevationGain2 != null ? elevationGain2.getMax() : null) + "}";
        RangeFilter highestPoint = filter.getHighestPoint();
        Integer numB2 = b(highestPoint != null ? highestPoint.getMin() : null);
        RangeFilter highestPoint2 = filter.getHighestPoint();
        String str4 = "{'min':" + numB2 + ", 'max':" + b(highestPoint2 != null ? highestPoint2.getMax() : null) + "}";
        RangeFilter length = filter.getLength();
        Integer numA = a(length != null ? length.getMin() : null, z);
        RangeFilter length2 = filter.getLength();
        String str5 = "{'min':" + numA + ", 'max':" + a(length2 != null ? length2.getMax() : null, z) + "}";
        LocationFilter location3 = filter.getLocation();
        if (location3 == null || (aroundPoint2 = location3.getAroundPoint()) == null) {
            LocationFilter location4 = filter.getLocation();
            if (location4 == null || (boundingBox = location4.getBoundingBox()) == null) {
                dValueOf = null;
            } else {
                northEastLatitude = boundingBox.getNorthEastLatitude();
            }
            location = filter.getLocation();
            if (location != null || (aroundPoint = location.getAroundPoint()) == null) {
                location2 = filter.getLocation();
                if (location2 != null || (boundingBox2 = location2.getBoundingBox()) == null) {
                    dValueOf2 = null;
                } else {
                    northEastLongitude = boundingBox2.getNorthEastLongitude();
                }
                String str6 = "{'lat':" + dValueOf + ", 'lng':" + dValueOf2 + "}";
                long jAppliedFilterCountByGroup = FilterKt.appliedFilterCountByGroup(filter);
                long jAppliedFilterCount = FilterKt.appliedFilterCount(filter);
                minimumRating = filter.getMinimumRating();
                ovbVar2 = ovbVar3;
                if (minimumRating != null) {
                    lValueOf = Long.valueOf((long) minimumRating.doubleValue());
                } else {
                    lValueOf = null;
                }
                routeTypes = filter.getRouteTypes();
                if (routeTypes != null) {
                    arrayList7 = new ArrayList();
                    it = routeTypes.iterator();
                    while (it.hasNext()) {
                        routeType = (Filter.RouteType) it.next();
                        if (routeType != null) {
                            it2 = it;
                            i8 = myc.a[routeType.ordinal()];
                            str = str3;
                            if (i8 == 1) {
                                gs0Var = gs0.L;
                            } else if (i8 == 2) {
                                gs0Var = gs0.O;
                            } else {
                                if (i8 != 3) {
                                    k530.a();
                                    return null;
                                }
                                gs0Var = gs0.P;
                            }
                        } else {
                            it2 = it;
                            str = str3;
                            gs0Var = null;
                        }
                        if (gs0Var != null) {
                            arrayList7.add(gs0Var);
                        }
                        str3 = str;
                        it = it2;
                    }
                    arrayList2 = arrayList7;
                } else {
                    arrayList2 = null;
                }
                String str7 = str3;
                if (ovbVar2 != null) {
                    i7 = myc.c[ovbVar2.ordinal()];
                    if (i7 == 1) {
                        is0Var2 = is0.bestMatch;
                    } else if (i7 == 2) {
                        is0Var2 = is0.Closest;
                    } else if (i7 == 3) {
                        is0Var2 = is0.mostPopular;
                    } else if (i7 == 4) {
                        is0Var2 = is0.newlyAdded;
                    } else {
                        if (i7 != 5) {
                            k530.a();
                            return null;
                        }
                        is0Var2 = is0.Seasonal;
                    }
                    is0Var = is0Var2;
                } else {
                    is0Var = null;
                }
                List<String> suitabilityUids = filter.getSuitabilityUids();
                trailCompletion = filter.getTrailCompletion();
                if (trailCompletion != null) {
                    arrayList6 = new ArrayList();
                    for (Filter.TrailCompletionTypes trailCompletionTypes : trailCompletion) {
                        if (trailCompletionTypes != null) {
                            i6 = myc.b[trailCompletionTypes.ordinal()];
                            if (i6 == 1) {
                                ms0Var = ms0.Completed;
                            } else if (i6 == 2) {
                                ms0Var = ms0.NotCompleted;
                            } else {
                                if (i6 != 3) {
                                    k530.a();
                                    return null;
                                }
                                ms0Var = ms0.VerifiedCompleted;
                            }
                        } else {
                            ms0Var = null;
                        }
                        if (ms0Var != null) {
                            arrayList6.add(ms0Var);
                        }
                    }
                    arrayList3 = arrayList6;
                } else {
                    arrayList3 = null;
                }
                trailTraffic = filter.getTrailTraffic();
                if (trailTraffic != null) {
                    arrayList5 = new ArrayList();
                    for (Filter.Traffic traffic : trailTraffic) {
                        if (traffic == null) {
                            os0Var = null;
                        } else if (z2) {
                            i5 = myc.g[traffic.ordinal()];
                            if (i5 == 1) {
                                os0Var = os0.NotVeryBusy;
                            } else if (i5 == 2) {
                                os0Var = os0.SomewhatBusy;
                            } else {
                                if (i5 != 3) {
                                    k530.a();
                                    return null;
                                }
                                os0Var = os0.Busy;
                            }
                        } else {
                            i4 = myc.g[traffic.ordinal()];
                            if (i4 == 1) {
                                os0Var = os0.Light;
                            } else if (i4 == 2) {
                                os0Var = os0.Moderate;
                            } else {
                                if (i4 != 3) {
                                    k530.a();
                                    return null;
                                }
                                os0Var = os0.Heavy;
                            }
                        }
                        if (os0Var != null) {
                            arrayList5.add(os0Var);
                        }
                    }
                    arrayList4 = arrayList5;
                } else {
                    arrayList4 = null;
                }
                if (ibbVar2 != null) {
                    i3 = myc.d[ibbVar2.ordinal()];
                    if (i3 == 1) {
                        qi0Var = qi0.FullFilterSheet;
                    } else if (i3 == 2) {
                        qi0Var = qi0.MinFilterSheet;
                    } else {
                        if (i3 != 3) {
                            k530.a();
                            return null;
                        }
                        qi0Var = qi0.Unknown;
                    }
                } else {
                    qi0Var = null;
                }
                if (aabVar2 != null) {
                    i2 = myc.e[aabVar2.ordinal()];
                    if (i2 == 1) {
                        ki0Var = ki0.SwipeDown;
                    } else if (i2 == 2) {
                        ki0Var = ki0.TapCta;
                    } else {
                        if (i2 != 3) {
                            k530.a();
                            return null;
                        }
                        ki0Var = ki0.Unknown;
                    }
                    listC = a.c(ki0Var);
                } else {
                    listC = null;
                }
                return new ubb(str2, featureUids, arrayList, lValueOf2, str7, listC, qi0Var, str4, Boolean.valueOf(z), str5, str6, Long.valueOf(jAppliedFilterCount), jAppliedFilterCountByGroup, j, lValueOf, arrayList2, es0Var, is0Var, suitabilityUids, arrayList3, arrayList4);
            }
            northEastLongitude = aroundPoint.getLongitude();
            dValueOf2 = Double.valueOf(northEastLongitude);
            String str8 = "{'lat':" + dValueOf + ", 'lng':" + dValueOf2 + "}";
            long jAppliedFilterCountByGroup2 = FilterKt.appliedFilterCountByGroup(filter);
            long jAppliedFilterCount2 = FilterKt.appliedFilterCount(filter);
            minimumRating = filter.getMinimumRating();
            ovbVar2 = ovbVar3;
            if (minimumRating != null) {
                lValueOf = Long.valueOf((long) minimumRating.doubleValue());
            } else {
                lValueOf = null;
            }
            routeTypes = filter.getRouteTypes();
            if (routeTypes != null) {
                arrayList7 = new ArrayList();
                it = routeTypes.iterator();
                while (it.hasNext()) {
                    routeType = (Filter.RouteType) it.next();
                    if (routeType != null) {
                        it2 = it;
                        i8 = myc.a[routeType.ordinal()];
                        str = str3;
                        if (i8 == 1) {
                            gs0Var = gs0.L;
                        } else if (i8 == 2) {
                            gs0Var = gs0.O;
                        } else {
                            if (i8 != 3) {
                                k530.a();
                                return null;
                            }
                            gs0Var = gs0.P;
                        }
                    } else {
                        it2 = it;
                        str = str3;
                        gs0Var = null;
                    }
                    if (gs0Var != null) {
                        arrayList7.add(gs0Var);
                    }
                    str3 = str;
                    it = it2;
                }
                arrayList2 = arrayList7;
            } else {
                arrayList2 = null;
            }
            String str9 = str3;
            if (ovbVar2 != null) {
                i7 = myc.c[ovbVar2.ordinal()];
                if (i7 == 1) {
                    is0Var2 = is0.bestMatch;
                } else if (i7 == 2) {
                    is0Var2 = is0.Closest;
                } else if (i7 == 3) {
                    is0Var2 = is0.mostPopular;
                } else if (i7 == 4) {
                    is0Var2 = is0.newlyAdded;
                } else {
                    if (i7 != 5) {
                        k530.a();
                        return null;
                    }
                    is0Var2 = is0.Seasonal;
                }
                is0Var = is0Var2;
            } else {
                is0Var = null;
            }
            List<String> suitabilityUids2 = filter.getSuitabilityUids();
            trailCompletion = filter.getTrailCompletion();
            if (trailCompletion != null) {
                arrayList6 = new ArrayList();
                while (r0.hasNext()) {
                    if (trailCompletionTypes != null) {
                        i6 = myc.b[trailCompletionTypes.ordinal()];
                        if (i6 == 1) {
                            ms0Var = ms0.Completed;
                        } else if (i6 == 2) {
                            ms0Var = ms0.NotCompleted;
                        } else {
                            if (i6 != 3) {
                                k530.a();
                                return null;
                            }
                            ms0Var = ms0.VerifiedCompleted;
                        }
                    } else {
                        ms0Var = null;
                    }
                    if (ms0Var != null) {
                        arrayList6.add(ms0Var);
                    }
                }
                arrayList3 = arrayList6;
            } else {
                arrayList3 = null;
            }
            trailTraffic = filter.getTrailTraffic();
            if (trailTraffic != null) {
                arrayList5 = new ArrayList();
                while (r0.hasNext()) {
                    if (traffic == null) {
                        os0Var = null;
                    } else if (z2) {
                        i5 = myc.g[traffic.ordinal()];
                        if (i5 == 1) {
                            os0Var = os0.NotVeryBusy;
                        } else if (i5 == 2) {
                            os0Var = os0.SomewhatBusy;
                        } else {
                            if (i5 != 3) {
                                k530.a();
                                return null;
                            }
                            os0Var = os0.Busy;
                        }
                    } else {
                        i4 = myc.g[traffic.ordinal()];
                        if (i4 == 1) {
                            os0Var = os0.Light;
                        } else if (i4 == 2) {
                            os0Var = os0.Moderate;
                        } else {
                            if (i4 != 3) {
                                k530.a();
                                return null;
                            }
                            os0Var = os0.Heavy;
                        }
                    }
                    if (os0Var != null) {
                        arrayList5.add(os0Var);
                    }
                }
                arrayList4 = arrayList5;
            } else {
                arrayList4 = null;
            }
            if (ibbVar2 != null) {
                i3 = myc.d[ibbVar2.ordinal()];
                if (i3 == 1) {
                    qi0Var = qi0.FullFilterSheet;
                } else if (i3 == 2) {
                    qi0Var = qi0.MinFilterSheet;
                } else {
                    if (i3 != 3) {
                        k530.a();
                        return null;
                    }
                    qi0Var = qi0.Unknown;
                }
            } else {
                qi0Var = null;
            }
            if (aabVar2 != null) {
                i2 = myc.e[aabVar2.ordinal()];
                if (i2 == 1) {
                    ki0Var = ki0.SwipeDown;
                } else if (i2 == 2) {
                    ki0Var = ki0.TapCta;
                } else {
                    if (i2 != 3) {
                        k530.a();
                        return null;
                    }
                    ki0Var = ki0.Unknown;
                }
                listC = a.c(ki0Var);
            } else {
                listC = null;
            }
            return new ubb(str2, featureUids, arrayList, lValueOf2, str9, listC, qi0Var, str4, Boolean.valueOf(z), str5, str8, Long.valueOf(jAppliedFilterCount2), jAppliedFilterCountByGroup2, j, lValueOf, arrayList2, es0Var, is0Var, suitabilityUids2, arrayList3, arrayList4);
        }
        northEastLatitude = aroundPoint2.getLatitude();
        dValueOf = Double.valueOf(northEastLatitude);
        location = filter.getLocation();
        if (location != null) {
            location2 = filter.getLocation();
            if (location2 != null) {
            }
            dValueOf2 = null;
        } else {
            location2 = filter.getLocation();
            if (location2 != null) {
            }
            dValueOf2 = null;
        }
        String str10 = "{'lat':" + dValueOf + ", 'lng':" + dValueOf2 + "}";
        long jAppliedFilterCountByGroup3 = FilterKt.appliedFilterCountByGroup(filter);
        long jAppliedFilterCount3 = FilterKt.appliedFilterCount(filter);
        minimumRating = filter.getMinimumRating();
        ovbVar2 = ovbVar3;
        if (minimumRating != null) {
            lValueOf = Long.valueOf((long) minimumRating.doubleValue());
        } else {
            lValueOf = null;
        }
        routeTypes = filter.getRouteTypes();
        if (routeTypes != null) {
            arrayList7 = new ArrayList();
            it = routeTypes.iterator();
            while (it.hasNext()) {
                routeType = (Filter.RouteType) it.next();
                if (routeType != null) {
                    it2 = it;
                    i8 = myc.a[routeType.ordinal()];
                    str = str3;
                    if (i8 == 1) {
                        gs0Var = gs0.L;
                    } else if (i8 == 2) {
                        gs0Var = gs0.O;
                    } else {
                        if (i8 != 3) {
                            k530.a();
                            return null;
                        }
                        gs0Var = gs0.P;
                    }
                } else {
                    it2 = it;
                    str = str3;
                    gs0Var = null;
                }
                if (gs0Var != null) {
                    arrayList7.add(gs0Var);
                }
                str3 = str;
                it = it2;
            }
            arrayList2 = arrayList7;
        } else {
            arrayList2 = null;
        }
        String str11 = str3;
        if (ovbVar2 != null) {
            i7 = myc.c[ovbVar2.ordinal()];
            if (i7 == 1) {
                is0Var2 = is0.bestMatch;
            } else if (i7 == 2) {
                is0Var2 = is0.Closest;
            } else if (i7 == 3) {
                is0Var2 = is0.mostPopular;
            } else if (i7 == 4) {
                is0Var2 = is0.newlyAdded;
            } else {
                if (i7 != 5) {
                    k530.a();
                    return null;
                }
                is0Var2 = is0.Seasonal;
            }
            is0Var = is0Var2;
        } else {
            is0Var = null;
        }
        List<String> suitabilityUids3 = filter.getSuitabilityUids();
        trailCompletion = filter.getTrailCompletion();
        if (trailCompletion != null) {
            arrayList6 = new ArrayList();
            while (r0.hasNext()) {
                if (trailCompletionTypes != null) {
                    i6 = myc.b[trailCompletionTypes.ordinal()];
                    if (i6 == 1) {
                        ms0Var = ms0.Completed;
                    } else if (i6 == 2) {
                        ms0Var = ms0.NotCompleted;
                    } else {
                        if (i6 != 3) {
                            k530.a();
                            return null;
                        }
                        ms0Var = ms0.VerifiedCompleted;
                    }
                } else {
                    ms0Var = null;
                }
                if (ms0Var != null) {
                    arrayList6.add(ms0Var);
                }
            }
            arrayList3 = arrayList6;
        } else {
            arrayList3 = null;
        }
        trailTraffic = filter.getTrailTraffic();
        if (trailTraffic != null) {
            arrayList5 = new ArrayList();
            while (r0.hasNext()) {
                if (traffic == null) {
                    os0Var = null;
                } else if (z2) {
                    i5 = myc.g[traffic.ordinal()];
                    if (i5 == 1) {
                        os0Var = os0.NotVeryBusy;
                    } else if (i5 == 2) {
                        os0Var = os0.SomewhatBusy;
                    } else {
                        if (i5 != 3) {
                            k530.a();
                            return null;
                        }
                        os0Var = os0.Busy;
                    }
                } else {
                    i4 = myc.g[traffic.ordinal()];
                    if (i4 == 1) {
                        os0Var = os0.Light;
                    } else if (i4 == 2) {
                        os0Var = os0.Moderate;
                    } else {
                        if (i4 != 3) {
                            k530.a();
                            return null;
                        }
                        os0Var = os0.Heavy;
                    }
                }
                if (os0Var != null) {
                    arrayList5.add(os0Var);
                }
            }
            arrayList4 = arrayList5;
        } else {
            arrayList4 = null;
        }
        if (ibbVar2 != null) {
            i3 = myc.d[ibbVar2.ordinal()];
            if (i3 == 1) {
                qi0Var = qi0.FullFilterSheet;
            } else if (i3 == 2) {
                qi0Var = qi0.MinFilterSheet;
            } else {
                if (i3 != 3) {
                    k530.a();
                    return null;
                }
                qi0Var = qi0.Unknown;
            }
        } else {
            qi0Var = null;
        }
        if (aabVar2 != null) {
            i2 = myc.e[aabVar2.ordinal()];
            if (i2 == 1) {
                ki0Var = ki0.SwipeDown;
            } else if (i2 == 2) {
                ki0Var = ki0.TapCta;
            } else {
                if (i2 != 3) {
                    k530.a();
                    return null;
                }
                ki0Var = ki0.Unknown;
            }
            listC = a.c(ki0Var);
        } else {
            listC = null;
        }
        return new ubb(str2, featureUids, arrayList, lValueOf2, str11, listC, qi0Var, str4, Boolean.valueOf(z), str5, str10, Long.valueOf(jAppliedFilterCount3), jAppliedFilterCountByGroup3, j, lValueOf, arrayList2, es0Var, is0Var, suitabilityUids3, arrayList3, arrayList4);
    }

    public static final ArrayList d(Filter filter) {
        Filter filter2 = new Filter(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554431, null);
        ArrayList arrayList = new ArrayList();
        boolean zF = Intrinsics.f(filter.getElevationGain(), filter2.getElevationGain());
        oi0 oi0Var = oi0.ElevationGain;
        if (!zF) {
            arrayList = CollectionsKt.t0(arrayList, oi0Var);
        }
        boolean zF2 = Intrinsics.f(filter.getLength(), filter2.getLength());
        oi0 oi0Var2 = oi0.Length;
        if (!zF2) {
            arrayList = CollectionsKt.t0(arrayList, oi0Var2);
        }
        boolean zC = Intrinsics.c(filter.getMinimumRating(), filter2.getMinimumRating());
        oi0 oi0Var3 = oi0.Rating;
        if (!zC) {
            arrayList = CollectionsKt.t0(arrayList, oi0Var3);
        }
        boolean zF3 = Intrinsics.f(filter.getDifficulties(), filter2.getDifficulties());
        oi0 oi0Var4 = oi0.Difficulty;
        if (!zF3) {
            arrayList = CollectionsKt.t0(arrayList, oi0Var4);
        }
        boolean zF4 = Intrinsics.f(filter.getActivityUids(), filter2.getActivityUids());
        oi0 oi0Var5 = oi0.Activity;
        if (!zF4) {
            arrayList = CollectionsKt.t0(arrayList, oi0Var5);
        }
        boolean zF5 = Intrinsics.f(filter.getFeatureUids(), filter2.getFeatureUids());
        oi0 oi0Var6 = oi0.Attractions;
        if (!zF5) {
            arrayList = CollectionsKt.t0(arrayList, oi0Var6);
        }
        boolean zF6 = Intrinsics.f(filter.getSuitabilityUids(), filter2.getSuitabilityUids());
        oi0 oi0Var7 = oi0.Suitability;
        if (!zF6) {
            arrayList = CollectionsKt.t0(arrayList, oi0Var7);
        }
        boolean zF7 = Intrinsics.f(filter.getRouteTypes(), filter2.getRouteTypes());
        oi0 oi0Var8 = oi0.RouteType;
        if (!zF7) {
            arrayList = CollectionsKt.t0(arrayList, oi0Var8);
        }
        boolean zF8 = Intrinsics.f(filter.getTrailTraffic(), filter2.getTrailTraffic());
        oi0 oi0Var9 = oi0.TrailTraffic;
        if (!zF8) {
            arrayList = CollectionsKt.t0(arrayList, oi0Var9);
        }
        return !Intrinsics.f(filter.getTrailCompletion(), filter2.getTrailCompletion()) ? CollectionsKt.t0(arrayList, oi0.TrailCompletion) : arrayList;
    }
}
