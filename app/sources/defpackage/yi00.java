package defpackage;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class yi00 {
    public static final bsb a(vi00 vi00Var) {
        bsb bsbVar;
        vi00.c difficulty = vi00Var.getDifficulty();
        if (difficulty != null) {
            int i = xi00.b[difficulty.ordinal()];
            if (i == 1) {
                bsbVar = bsb.Easy;
            } else if (i == 2) {
                bsbVar = bsb.Moderate;
            } else if (i == 3) {
                bsbVar = bsb.Hard;
            } else {
                if (i != 4) {
                    k530.a();
                    return null;
                }
                bsbVar = bsb.Strenuous;
            }
            if (bsbVar != null) {
                return bsbVar;
            }
        }
        Integer difficultyRating = vi00Var.getDifficultyRating();
        if (difficultyRating == null) {
            return bsb.Hard;
        }
        int i2 = xi00.c[k600.Companion.parseFromRating(difficultyRating.intValue()).ordinal()];
        if (i2 == 1) {
            return bsb.Easy;
        }
        if (i2 == 2) {
            return bsb.Moderate;
        }
        if (i2 == 3) {
            return bsb.Hard;
        }
        if (i2 == 4) {
            return bsb.Strenuous;
        }
        k530.a();
        return null;
    }

    public static final bqj b(vi00 vi00Var) {
        bqj bqjVar = new bqj();
        Double durationMinutesHiking = vi00Var.getDurationMinutesHiking();
        if (durationMinutesHiking != null) {
            double dDoubleValue = durationMinutesHiking.doubleValue();
            xrb xrbVar = xrb.Hiking;
            vu9 vu9Var = wu9.c;
            cv9 cv9Var = cv9.MINUTES;
            bqjVar.put(xrbVar, new wu9(bb20.F0(dDoubleValue, cv9Var)));
            bqjVar.put(xrb.Walking, new wu9(bb20.F0(dDoubleValue, cv9Var)));
        }
        Double durationMinutesTrailRunning = vi00Var.getDurationMinutesTrailRunning();
        if (durationMinutesTrailRunning != null) {
            double dDoubleValue2 = durationMinutesTrailRunning.doubleValue();
            xrb xrbVar2 = xrb.Running;
            vu9 vu9Var2 = wu9.c;
        }
        Double durationMinutesMountainBiking = vi00Var.getDurationMinutesMountainBiking();
        if (durationMinutesMountainBiking != null) {
            double dDoubleValue3 = durationMinutesMountainBiking.doubleValue();
            xrb xrbVar3 = xrb.MountainBiking;
            vu9 vu9Var3 = wu9.c;
        }
        Double durationMinutesCycling = vi00Var.getDurationMinutesCycling();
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

    /* JADX WARN: Code duplicated, block: B:100:0x0147  */
    /* JADX WARN: Code duplicated, block: B:103:0x014f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:107:0x015a A[Catch: all -> 0x022d, TryCatch #0 {all -> 0x022d, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x000f, B:8:0x0015, B:10:0x001b, B:12:0x0022, B:14:0x0028, B:25:0x0044, B:32:0x0057, B:34:0x0061, B:36:0x0068, B:38:0x006e, B:40:0x0074, B:42:0x007c, B:44:0x0082, B:46:0x008c, B:48:0x0092, B:52:0x00b1, B:54:0x00b7, B:56:0x00bd, B:58:0x00c7, B:60:0x00d4, B:65:0x00e3, B:69:0x00ee, B:73:0x00f9, B:77:0x0104, B:81:0x010f, B:85:0x011d, B:89:0x0128, B:93:0x0133, B:97:0x013e, B:101:0x0149, B:105:0x0154, B:107:0x015a, B:109:0x0164, B:111:0x0173, B:113:0x017c, B:115:0x0182, B:117:0x0189, B:119:0x018f, B:121:0x0196, B:123:0x019e, B:126:0x01ac, B:130:0x01cb, B:132:0x01d5, B:133:0x01d9, B:135:0x01e1, B:137:0x01e7, B:139:0x01f1, B:140:0x01f3, B:142:0x01fd, B:144:0x0203, B:146:0x020a, B:49:0x009f, B:51:0x00a9, B:27:0x0048, B:28:0x004d, B:29:0x004e, B:30:0x0051, B:31:0x0054, B:17:0x0031, B:148:0x021d, B:149:0x0224, B:150:0x0225, B:151:0x022c), top: B:155:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0162  */
    /* JADX WARN: Code duplicated, block: B:111:0x0173 A[Catch: all -> 0x022d, TryCatch #0 {all -> 0x022d, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x000f, B:8:0x0015, B:10:0x001b, B:12:0x0022, B:14:0x0028, B:25:0x0044, B:32:0x0057, B:34:0x0061, B:36:0x0068, B:38:0x006e, B:40:0x0074, B:42:0x007c, B:44:0x0082, B:46:0x008c, B:48:0x0092, B:52:0x00b1, B:54:0x00b7, B:56:0x00bd, B:58:0x00c7, B:60:0x00d4, B:65:0x00e3, B:69:0x00ee, B:73:0x00f9, B:77:0x0104, B:81:0x010f, B:85:0x011d, B:89:0x0128, B:93:0x0133, B:97:0x013e, B:101:0x0149, B:105:0x0154, B:107:0x015a, B:109:0x0164, B:111:0x0173, B:113:0x017c, B:115:0x0182, B:117:0x0189, B:119:0x018f, B:121:0x0196, B:123:0x019e, B:126:0x01ac, B:130:0x01cb, B:132:0x01d5, B:133:0x01d9, B:135:0x01e1, B:137:0x01e7, B:139:0x01f1, B:140:0x01f3, B:142:0x01fd, B:144:0x0203, B:146:0x020a, B:49:0x009f, B:51:0x00a9, B:27:0x0048, B:28:0x004d, B:29:0x004e, B:30:0x0051, B:31:0x0054, B:17:0x0031, B:148:0x021d, B:149:0x0224, B:150:0x0225, B:151:0x022c), top: B:155:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x017a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0182 A[Catch: all -> 0x022d, TryCatch #0 {all -> 0x022d, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x000f, B:8:0x0015, B:10:0x001b, B:12:0x0022, B:14:0x0028, B:25:0x0044, B:32:0x0057, B:34:0x0061, B:36:0x0068, B:38:0x006e, B:40:0x0074, B:42:0x007c, B:44:0x0082, B:46:0x008c, B:48:0x0092, B:52:0x00b1, B:54:0x00b7, B:56:0x00bd, B:58:0x00c7, B:60:0x00d4, B:65:0x00e3, B:69:0x00ee, B:73:0x00f9, B:77:0x0104, B:81:0x010f, B:85:0x011d, B:89:0x0128, B:93:0x0133, B:97:0x013e, B:101:0x0149, B:105:0x0154, B:107:0x015a, B:109:0x0164, B:111:0x0173, B:113:0x017c, B:115:0x0182, B:117:0x0189, B:119:0x018f, B:121:0x0196, B:123:0x019e, B:126:0x01ac, B:130:0x01cb, B:132:0x01d5, B:133:0x01d9, B:135:0x01e1, B:137:0x01e7, B:139:0x01f1, B:140:0x01f3, B:142:0x01fd, B:144:0x0203, B:146:0x020a, B:49:0x009f, B:51:0x00a9, B:27:0x0048, B:28:0x004d, B:29:0x004e, B:30:0x0051, B:31:0x0054, B:17:0x0031, B:148:0x021d, B:149:0x0224, B:150:0x0225, B:151:0x022c), top: B:155:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0187  */
    /* JADX WARN: Code duplicated, block: B:119:0x018f A[Catch: all -> 0x022d, TryCatch #0 {all -> 0x022d, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x000f, B:8:0x0015, B:10:0x001b, B:12:0x0022, B:14:0x0028, B:25:0x0044, B:32:0x0057, B:34:0x0061, B:36:0x0068, B:38:0x006e, B:40:0x0074, B:42:0x007c, B:44:0x0082, B:46:0x008c, B:48:0x0092, B:52:0x00b1, B:54:0x00b7, B:56:0x00bd, B:58:0x00c7, B:60:0x00d4, B:65:0x00e3, B:69:0x00ee, B:73:0x00f9, B:77:0x0104, B:81:0x010f, B:85:0x011d, B:89:0x0128, B:93:0x0133, B:97:0x013e, B:101:0x0149, B:105:0x0154, B:107:0x015a, B:109:0x0164, B:111:0x0173, B:113:0x017c, B:115:0x0182, B:117:0x0189, B:119:0x018f, B:121:0x0196, B:123:0x019e, B:126:0x01ac, B:130:0x01cb, B:132:0x01d5, B:133:0x01d9, B:135:0x01e1, B:137:0x01e7, B:139:0x01f1, B:140:0x01f3, B:142:0x01fd, B:144:0x0203, B:146:0x020a, B:49:0x009f, B:51:0x00a9, B:27:0x0048, B:28:0x004d, B:29:0x004e, B:30:0x0051, B:31:0x0054, B:17:0x0031, B:148:0x021d, B:149:0x0224, B:150:0x0225, B:151:0x022c), top: B:155:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0194  */
    /* JADX WARN: Code duplicated, block: B:123:0x019e A[Catch: all -> 0x022d, TryCatch #0 {all -> 0x022d, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x000f, B:8:0x0015, B:10:0x001b, B:12:0x0022, B:14:0x0028, B:25:0x0044, B:32:0x0057, B:34:0x0061, B:36:0x0068, B:38:0x006e, B:40:0x0074, B:42:0x007c, B:44:0x0082, B:46:0x008c, B:48:0x0092, B:52:0x00b1, B:54:0x00b7, B:56:0x00bd, B:58:0x00c7, B:60:0x00d4, B:65:0x00e3, B:69:0x00ee, B:73:0x00f9, B:77:0x0104, B:81:0x010f, B:85:0x011d, B:89:0x0128, B:93:0x0133, B:97:0x013e, B:101:0x0149, B:105:0x0154, B:107:0x015a, B:109:0x0164, B:111:0x0173, B:113:0x017c, B:115:0x0182, B:117:0x0189, B:119:0x018f, B:121:0x0196, B:123:0x019e, B:126:0x01ac, B:130:0x01cb, B:132:0x01d5, B:133:0x01d9, B:135:0x01e1, B:137:0x01e7, B:139:0x01f1, B:140:0x01f3, B:142:0x01fd, B:144:0x0203, B:146:0x020a, B:49:0x009f, B:51:0x00a9, B:27:0x0048, B:28:0x004d, B:29:0x004e, B:30:0x0051, B:31:0x0054, B:17:0x0031, B:148:0x021d, B:149:0x0224, B:150:0x0225, B:151:0x022c), top: B:155:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d5 A[Catch: all -> 0x022d, TryCatch #0 {all -> 0x022d, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x000f, B:8:0x0015, B:10:0x001b, B:12:0x0022, B:14:0x0028, B:25:0x0044, B:32:0x0057, B:34:0x0061, B:36:0x0068, B:38:0x006e, B:40:0x0074, B:42:0x007c, B:44:0x0082, B:46:0x008c, B:48:0x0092, B:52:0x00b1, B:54:0x00b7, B:56:0x00bd, B:58:0x00c7, B:60:0x00d4, B:65:0x00e3, B:69:0x00ee, B:73:0x00f9, B:77:0x0104, B:81:0x010f, B:85:0x011d, B:89:0x0128, B:93:0x0133, B:97:0x013e, B:101:0x0149, B:105:0x0154, B:107:0x015a, B:109:0x0164, B:111:0x0173, B:113:0x017c, B:115:0x0182, B:117:0x0189, B:119:0x018f, B:121:0x0196, B:123:0x019e, B:126:0x01ac, B:130:0x01cb, B:132:0x01d5, B:133:0x01d9, B:135:0x01e1, B:137:0x01e7, B:139:0x01f1, B:140:0x01f3, B:142:0x01fd, B:144:0x0203, B:146:0x020a, B:49:0x009f, B:51:0x00a9, B:27:0x0048, B:28:0x004d, B:29:0x004e, B:30:0x0051, B:31:0x0054, B:17:0x0031, B:148:0x021d, B:149:0x0224, B:150:0x0225, B:151:0x022c), top: B:155:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:144:0x0203 A[Catch: all -> 0x022d, TryCatch #0 {all -> 0x022d, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x000f, B:8:0x0015, B:10:0x001b, B:12:0x0022, B:14:0x0028, B:25:0x0044, B:32:0x0057, B:34:0x0061, B:36:0x0068, B:38:0x006e, B:40:0x0074, B:42:0x007c, B:44:0x0082, B:46:0x008c, B:48:0x0092, B:52:0x00b1, B:54:0x00b7, B:56:0x00bd, B:58:0x00c7, B:60:0x00d4, B:65:0x00e3, B:69:0x00ee, B:73:0x00f9, B:77:0x0104, B:81:0x010f, B:85:0x011d, B:89:0x0128, B:93:0x0133, B:97:0x013e, B:101:0x0149, B:105:0x0154, B:107:0x015a, B:109:0x0164, B:111:0x0173, B:113:0x017c, B:115:0x0182, B:117:0x0189, B:119:0x018f, B:121:0x0196, B:123:0x019e, B:126:0x01ac, B:130:0x01cb, B:132:0x01d5, B:133:0x01d9, B:135:0x01e1, B:137:0x01e7, B:139:0x01f1, B:140:0x01f3, B:142:0x01fd, B:144:0x0203, B:146:0x020a, B:49:0x009f, B:51:0x00a9, B:27:0x0048, B:28:0x004d, B:29:0x004e, B:30:0x0051, B:31:0x0054, B:17:0x0031, B:148:0x021d, B:149:0x0224, B:150:0x0225, B:151:0x022c), top: B:155:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0208  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00de  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:79:0x010a  */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0118  */
    /* JADX WARN: Code duplicated, block: B:84:0x011b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0123  */
    /* JADX WARN: Code duplicated, block: B:88:0x0126  */
    /* JADX WARN: Code duplicated, block: B:91:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0131  */
    /* JADX WARN: Code duplicated, block: B:95:0x0139  */
    /* JADX WARN: Code duplicated, block: B:96:0x013c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0144  */
    public static final Object c(vi00 vi00Var) {
        gsb gsbVar;
        csb csbVar;
        vi00.d clusterGeoLocation;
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
        String str12;
        String profilePhotoUrl;
        vi00.g ugcLabel;
        hsb hsbVar;
        Double popularity;
        double dDoubleValue4;
        String displayName;
        Double lat;
        Double lat2;
        Double lng;
        try {
            ect ectVar = gct.c;
            Long id = vi00Var.getId();
            long jLongValue2 = id != null ? id.longValue() : 0L;
            String objectId = vi00Var.getObjectId();
            if (objectId == null) {
                throw new IllegalStateException("object ID is required");
            }
            Integer numPhotos = vi00Var.getNumPhotos();
            int iIntValue = numPhotos != null ? numPhotos.intValue() : 0;
            String name = vi00Var.getName();
            if (name == null) {
                throw new IllegalStateException("name is required");
            }
            vi00.f routeType = vi00Var.getRouteType();
            int i = routeType == null ? -1 : xi00.a[routeType.ordinal()];
            if (i == -1) {
                gsbVar = gsb.Unknown;
            } else if (i == 1) {
                gsbVar = gsb.OutAndBack;
            } else if (i == 2) {
                gsbVar = gsb.Loop;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                gsbVar = gsb.PointToPoint;
            }
            gsb gsbVar2 = gsbVar;
            bsb bsbVarA = a(vi00Var);
            Double avgRating = vi00Var.getAvgRating();
            double dDoubleValue5 = avgRating != null ? avgRating.doubleValue() : 0.0d;
            Integer numReviews = vi00Var.getNumReviews();
            int iIntValue2 = numReviews != null ? numReviews.intValue() : 0;
            vi00.d geoLocation = vi00Var.getGeoLocation();
            if (geoLocation != null && (lat2 = geoLocation.getLat()) != null) {
                double dDoubleValue6 = lat2.doubleValue();
                vi00.d geoLocation2 = vi00Var.getGeoLocation();
                if (geoLocation2 == null || (lng = geoLocation2.getLng()) == null) {
                    k530.f("longitude is required");
                } else {
                    dDoubleValue5 = dDoubleValue5;
                    csbVar = new csb(dDoubleValue6, lng.doubleValue());
                }
                clusterGeoLocation = vi00Var.getClusterGeoLocation();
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
                cityName = vi00Var.getCityName();
                if (cityName == null) {
                    str = "";
                } else {
                    str = cityName;
                }
                stateName = vi00Var.getStateName();
                if (stateName == null) {
                    str2 = "";
                } else {
                    str2 = stateName;
                }
                stateName2 = vi00Var.getStateName();
                if (stateName2 == null) {
                    str3 = "";
                } else {
                    str3 = stateName2;
                }
                countryName = vi00Var.getCountryName();
                if (countryName == null) {
                    str4 = "";
                } else {
                    str4 = countryName;
                }
                countryName2 = vi00Var.getCountryName();
                if (countryName2 == null) {
                    str5 = "";
                } else {
                    str5 = countryName2;
                }
                dsb dsbVar = new dsb(str, str2, str3, str4, str5);
                areaName = vi00Var.getAreaName();
                if (areaName == null) {
                    str6 = "";
                } else {
                    str6 = areaName;
                }
                cityName2 = vi00Var.getCityName();
                if (cityName2 == null) {
                    str7 = "";
                } else {
                    str7 = cityName2;
                }
                stateName3 = vi00Var.getStateName();
                if (stateName3 == null) {
                    str8 = "";
                } else {
                    str8 = stateName3;
                }
                stateName4 = vi00Var.getStateName();
                if (stateName4 == null) {
                    str9 = "";
                } else {
                    str9 = stateName4;
                }
                countryName3 = vi00Var.getCountryName();
                if (countryName3 == null) {
                    str10 = "";
                } else {
                    str10 = countryName3;
                }
                countryName4 = vi00Var.getCountryName();
                if (countryName4 == null) {
                    str11 = "";
                } else {
                    str11 = countryName4;
                }
                areaId = vi00Var.getAreaId();
                if (areaId != null) {
                    jIntValue = areaId.intValue();
                } else {
                    jIntValue = 0;
                }
                esb esbVar = new esb(jIntValue, str6, str7, str8, str9, str10, str11);
                verifiedMapId = vi00Var.getVerifiedMapId();
                if (verifiedMapId != null) {
                    jLongValue = verifiedMapId.longValue();
                } else {
                    jLongValue = 0;
                }
                lengthInMeters = vi00Var.getLengthInMeters();
                if (lengthInMeters != null) {
                    dDoubleValue = lengthInMeters.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                elevationGainMeters = vi00Var.getElevationGainMeters();
                if (elevationGainMeters != null) {
                    dDoubleValue2 = elevationGainMeters.doubleValue();
                } else {
                    dDoubleValue2 = 0.0d;
                }
                vu9 vu9Var = wu9.c;
                durationMinutes = vi00Var.getDurationMinutes();
                if (durationMinutes != null) {
                    dDoubleValue3 = durationMinutes.doubleValue();
                } else {
                    dDoubleValue3 = 0.0d;
                }
                str12 = "";
                long jF0 = bb20.F0(dDoubleValue3, cv9.MINUTES);
                long j = jLongValue;
                double d = dDoubleValue;
                double d2 = dDoubleValue5;
                double d3 = dDoubleValue2;
                bqj bqjVarB = b(vi00Var);
                profilePhotoUrl = vi00Var.getProfilePhotoUrl();
                if (profilePhotoUrl == null) {
                    str12 = profilePhotoUrl;
                }
                String encodedPolyline = vi00Var.getEncodedPolyline();
                Boolean boolIsClosed = vi00Var.isClosed();
                boolean zBooleanValue = boolIsClosed != null ? boolIsClosed.booleanValue() : false;
                ugcLabel = vi00Var.getUgcLabel();
                if (ugcLabel != null || (displayName = ugcLabel.getDisplayName()) == null) {
                    hsbVar = null;
                } else {
                    List<Long> userIds = ugcLabel.getUserIds();
                    if (userIds == null) {
                        userIds = y9a.b;
                    }
                    hsbVar = new hsb(displayName, userIds);
                }
                popularity = vi00Var.getPopularity();
                if (popularity != null) {
                    dDoubleValue4 = popularity.doubleValue();
                } else {
                    dDoubleValue4 = 0.0d;
                }
                return new isb(jLongValue2, objectId, name, csbVar, csbVar2, dsbVar, gsbVar2, bsbVarA, d2, iIntValue, iIntValue2, esbVar, j, d, d3, jF0, bqjVarB, str12, encodedPolyline, zBooleanValue, hsbVar, null, dDoubleValue4);
            }
            k530.f("latitude is required");
            csbVar = null;
            clusterGeoLocation = vi00Var.getClusterGeoLocation();
            if (clusterGeoLocation != null) {
                csbVar2 = null;
            } else {
                csbVar2 = null;
            }
            cityName = vi00Var.getCityName();
            if (cityName == null) {
                str = "";
            } else {
                str = cityName;
            }
            stateName = vi00Var.getStateName();
            if (stateName == null) {
                str2 = "";
            } else {
                str2 = stateName;
            }
            stateName2 = vi00Var.getStateName();
            if (stateName2 == null) {
                str3 = "";
            } else {
                str3 = stateName2;
            }
            countryName = vi00Var.getCountryName();
            if (countryName == null) {
                str4 = "";
            } else {
                str4 = countryName;
            }
            countryName2 = vi00Var.getCountryName();
            if (countryName2 == null) {
                str5 = "";
            } else {
                str5 = countryName2;
            }
            dsb dsbVar2 = new dsb(str, str2, str3, str4, str5);
            areaName = vi00Var.getAreaName();
            if (areaName == null) {
                str6 = "";
            } else {
                str6 = areaName;
            }
            cityName2 = vi00Var.getCityName();
            if (cityName2 == null) {
                str7 = "";
            } else {
                str7 = cityName2;
            }
            stateName3 = vi00Var.getStateName();
            if (stateName3 == null) {
                str8 = "";
            } else {
                str8 = stateName3;
            }
            stateName4 = vi00Var.getStateName();
            if (stateName4 == null) {
                str9 = "";
            } else {
                str9 = stateName4;
            }
            countryName3 = vi00Var.getCountryName();
            if (countryName3 == null) {
                str10 = "";
            } else {
                str10 = countryName3;
            }
            countryName4 = vi00Var.getCountryName();
            if (countryName4 == null) {
                str11 = "";
            } else {
                str11 = countryName4;
            }
            areaId = vi00Var.getAreaId();
            if (areaId != null) {
                jIntValue = areaId.intValue();
            } else {
                jIntValue = 0;
            }
            esb esbVar2 = new esb(jIntValue, str6, str7, str8, str9, str10, str11);
            verifiedMapId = vi00Var.getVerifiedMapId();
            if (verifiedMapId != null) {
                jLongValue = verifiedMapId.longValue();
            } else {
                jLongValue = 0;
            }
            lengthInMeters = vi00Var.getLengthInMeters();
            if (lengthInMeters != null) {
                dDoubleValue = lengthInMeters.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            elevationGainMeters = vi00Var.getElevationGainMeters();
            if (elevationGainMeters != null) {
                dDoubleValue2 = elevationGainMeters.doubleValue();
            } else {
                dDoubleValue2 = 0.0d;
            }
            vu9 vu9Var2 = wu9.c;
            durationMinutes = vi00Var.getDurationMinutes();
            if (durationMinutes != null) {
                dDoubleValue3 = durationMinutes.doubleValue();
            } else {
                dDoubleValue3 = 0.0d;
            }
            str12 = "";
            long jF1 = bb20.F0(dDoubleValue3, cv9.MINUTES);
            long j2 = jLongValue;
            double d4 = dDoubleValue;
            double d5 = dDoubleValue5;
            double d6 = dDoubleValue2;
            bqj bqjVarB2 = b(vi00Var);
            profilePhotoUrl = vi00Var.getProfilePhotoUrl();
            if (profilePhotoUrl == null) {
                str12 = profilePhotoUrl;
            }
            String encodedPolyline2 = vi00Var.getEncodedPolyline();
            Boolean boolIsClosed2 = vi00Var.isClosed();
            boolean zBooleanValue2 = boolIsClosed2 != null ? boolIsClosed2.booleanValue() : false;
            ugcLabel = vi00Var.getUgcLabel();
            if (ugcLabel != null) {
                hsbVar = null;
            } else {
                hsbVar = null;
            }
            popularity = vi00Var.getPopularity();
            if (popularity != null) {
                dDoubleValue4 = popularity.doubleValue();
            } else {
                dDoubleValue4 = 0.0d;
            }
            return new isb(jLongValue2, objectId, name, csbVar, csbVar2, dsbVar2, gsbVar2, bsbVarA, d5, iIntValue, iIntValue2, esbVar2, j2, d4, d6, jF1, bqjVarB2, str12, encodedPolyline2, zBooleanValue2, hsbVar, null, dDoubleValue4);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
