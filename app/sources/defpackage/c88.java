package defpackage;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class c88 {
    public static c42 a(nz1 nz1Var) {
        if (nz1Var == null) {
            return null;
        }
        c42 c42Var = new c42();
        c42Var.a = nz1Var.getLocalId();
        c42Var.b = nz1Var.getRemoteId();
        c42Var.c = nz1Var.getName();
        if (nz1Var.getPolyline() != null) {
            c42Var.h = nz1Var.getPolyline().getPointsData();
        }
        rtq geoStats = nz1Var.getGeoStats();
        if (geoStats != null) {
            c42Var.i = geoStats.getPerimeter();
            c42Var.j = geoStats.getArea();
        }
        c42Var.k = 0L;
        return c42Var;
    }

    public static gci b(lci lciVar, b40 b40Var) {
        if (lciVar == null) {
            return null;
        }
        gci gciVar = new gci();
        gciVar.a = lciVar.getLocalId();
        gciVar.b = lciVar.getRemoteId();
        gciVar.c = b40Var.getLocalId();
        gciVar.i = lciVar.getSequenceNum();
        return gciVar;
    }

    public static ubj c(k8j k8jVar) {
        if (k8jVar == null) {
            return null;
        }
        ubj ubjVar = new ubj();
        ubjVar.a = k8jVar.getLocalId();
        ubjVar.b = k8jVar.getLat();
        ubjVar.c = k8jVar.getLng();
        ubjVar.d = Math.cos(k8jVar.getLat());
        ubjVar.e = Math.sin(k8jVar.getLat());
        ubjVar.f = Math.cos(k8jVar.getLng());
        ubjVar.g = Math.sin(k8jVar.getLng());
        ubjVar.h = k8jVar.getCity();
        ubjVar.i = k8jVar.getRegion();
        ubjVar.j = k8jVar.getCountry();
        ubjVar.k = k8jVar.getPostalCode();
        ubjVar.l = k8jVar.getAddress1();
        ubjVar.m = k8jVar.getAddress2();
        ubjVar.o = k8jVar.getRegionName();
        ubjVar.p = k8jVar.getCountryName();
        ubjVar.q = k8jVar.getCityId();
        return ubjVar;
    }

    public static k8j d(ubj ubjVar) {
        if (ubjVar == null) {
            return null;
        }
        k8j k8jVar = new k8j();
        k8jVar.setLocalId(ubjVar.a);
        k8jVar.setLat(ubjVar.b);
        k8jVar.setLng(ubjVar.c);
        k8jVar.setCity(ubjVar.h);
        k8jVar.setRegion(ubjVar.i);
        k8jVar.setCountry(ubjVar.j);
        k8jVar.setPostalCode(ubjVar.k);
        k8jVar.setAddress1(ubjVar.l);
        k8jVar.setAddress2(ubjVar.m);
        k8jVar.setRegionName(ubjVar.o);
        k8jVar.setCountryName(ubjVar.p);
        k8jVar.setCityId(ubjVar.q);
        return k8jVar;
    }

    public static ekk e(b40 b40Var, Gson gson) {
        if (b40Var == null) {
            return null;
        }
        ekk ekkVar = new ekk();
        ekkVar.a = b40Var.getLocalId();
        ekkVar.b = b40Var.getRemoteId();
        if (b40Var.getMetadata() != null) {
            String createdAt = b40Var.getMetadata().getCreatedAt();
            String timezone = b40Var.getMetadata().getTimezone();
            if (createdAt != null) {
                ekkVar.c = mri.L(createdAt, timezone).toString();
                ekkVar.d = b40Var.getMetadata().getUpdatedAt();
            }
        }
        ekkVar.g = b40Var.getName();
        ekkVar.h = b40Var.getDescription();
        ekkVar.i = b40Var.getDescriptionSource();
        ekkVar.f = b40Var.getSlug();
        ekkVar.e = b40Var.getPresentationType();
        if (b40Var.getLocation() != null) {
            ekkVar.k = b40Var.getLocation().getLocalId();
        }
        if (b40Var.getBounds() != null) {
            ekkVar.l = b40Var.getBounds().getLocalId();
        }
        if (b40Var.getUser() != null) {
            ekkVar.j = b40Var.getUser().getLocalId();
        }
        ekkVar.m = b40Var.getTrailId();
        ekkVar.s = b40Var.getOriginalMapId();
        ekkVar.t = b40Var.getDetailLevel();
        if (b40Var.getSplits() != null) {
            ekkVar.u = gson.toJson(b40Var.getSplits());
        } else {
            ekkVar.u = null;
        }
        ekkVar.v = b40Var.getRating();
        if (b40Var.getActivity() != null) {
            ekkVar.w = Long.valueOf(b40Var.getActivity().getLocalId());
        }
        ekkVar.x = b40Var.getReviewComment();
        ekkVar.r = b40Var.getMarkedForSync();
        ekkVar.n = b40Var.getMarkedForDeletion();
        ekkVar.o = b40Var.getDoNotDelete();
        ekkVar.p = b40Var.getNavigatorDoNotDelete();
        if (b40Var.getRatingReasonUids() != null) {
            ekkVar.q = gson.toJson(b40Var.getRatingReasonUids());
        } else if (b40Var.getCombinedRatingReasonUids() != null) {
            ekkVar.q = gson.toJson(b40Var.getCombinedRatingReasonUids());
        } else {
            ekkVar.q = null;
        }
        if (b40Var.getTrailInfoUids() != null) {
            ekkVar.E = gson.toJson(b40Var.getTrailInfoUids());
        } else if (b40Var.getCombinedParkingConditionUids() != null) {
            ekkVar.E = gson.toJson(b40Var.getCombinedParkingConditionUids());
        } else {
            ekkVar.E = null;
        }
        if (b40Var.getDifficulty() == null) {
            ekkVar.D = 0;
        } else {
            ekkVar.D = b40Var.getDifficulty().intValue();
        }
        if (b40Var.getDataUid() != null) {
            ekkVar.y = b40Var.getDataUid();
        } else {
            ekkVar.y = UUID.randomUUID().toString();
        }
        if (b40Var.getMapSummaryStats() != null) {
            ekkVar.z = gson.toJson(b40Var.getMapSummaryStats());
        } else {
            ekkVar.z = null;
        }
        ekkVar.A = b40Var.getPhotoCount();
        ekkVar.B = l7r.a(b40Var.getPrivacyLevel());
        ekkVar.C = b40Var.getProfilePhotoId();
        ekkVar.F = b40Var.getAttribution();
        return ekkVar;
    }

    public static b40 f(ekk ekkVar, Gson gson) {
        List<String> list;
        List<String> list2;
        if (ekkVar == null) {
            return null;
        }
        b40 b40Var = new b40();
        b40Var.setLocalId(ekkVar.a);
        b40Var.setRemoteId(ekkVar.b);
        i2l i2lVar = new i2l();
        i2lVar.setCreatedAt(ekkVar.c);
        i2lVar.setUpdatedAt(ekkVar.d);
        b40Var.setMetadata(i2lVar);
        b40Var.setName(ekkVar.g);
        b40Var.setDescription(ekkVar.h);
        b40Var.setDescriptionSource(ekkVar.i);
        b40Var.setSlug(ekkVar.f);
        b40Var.setPresentationType(ekkVar.e);
        b40Var.setTrailId(ekkVar.m);
        b40Var.setOriginalMapId(ekkVar.s);
        b40Var.setDetailLevel(ekkVar.t);
        b40Var.setRating(ekkVar.v);
        String str = ekkVar.u;
        b40Var.setSplits(str != null ? (yxw) gson.fromJson(str, yxw.class) : null);
        b40Var.setReviewComment(ekkVar.x);
        b40Var.setMarkedForSync(ekkVar.r);
        b40Var.setMarkedForDeletion(ekkVar.n);
        b40Var.setDoNotDelete(ekkVar.o);
        b40Var.setNavigatorDoNotDelete(ekkVar.p);
        Type type = new b88().getType();
        String str2 = ekkVar.q;
        if (str2 == null || str2.isEmpty() || ekkVar.q.equals("0")) {
            list = null;
        } else {
            try {
                list = (List) gson.fromJson(ekkVar.q, type);
            } catch (JsonSyntaxException e) {
                y.c("DataModelUtil", "Error parsing ratingReasonUids: " + e.getMessage(), true);
                list = null;
            }
        }
        b40Var.setRatingReasonUids(list);
        String str3 = ekkVar.E;
        if (str3 == null || str3.isEmpty()) {
            list2 = null;
        } else {
            try {
                list2 = (List) gson.fromJson(ekkVar.E, type);
            } catch (JsonSyntaxException e2) {
                y.c("DataModelUtil", "Error parsing parkingConditionUids: " + e2.getMessage(), true);
                list2 = null;
            }
        }
        b40Var.setTrailInfoUids(list2);
        int i = ekkVar.D;
        if (i == 0) {
            b40Var.setDifficulty(null);
        } else {
            b40Var.setDifficulty(Integer.valueOf(i));
        }
        b40Var.setDataUid(ekkVar.y);
        String str4 = ekkVar.z;
        b40Var.setMapSummaryStats(str4 != null ? (cck) gson.fromJson(str4, cck.class) : null);
        b40Var.setPhotoCount(ekkVar.A);
        b40Var.setPrivacyLevel(l7r.b(ekkVar.B));
        b40Var.setProfilePhotoId(ekkVar.C);
        b40Var.setAttribution(ekkVar.F);
        return b40Var;
    }

    public static a8k g(w8k w8kVar) {
        if (w8kVar == null) {
            return null;
        }
        a8k a8kVar = new a8k();
        a8kVar.setLocalId(w8kVar.a);
        a8kVar.setRemoteId(w8kVar.c);
        a8kVar.setMapLocalId(w8kVar.d);
        a8kVar.setMarkedForDeletion(w8kVar.o);
        a8kVar.setMarkedForSync(w8kVar.n);
        a8kVar.setCreatedDate(w8kVar.e);
        pd00 pd00Var = new pd00();
        pd00Var.setDescription(w8kVar.h);
        pd00Var.setLocalId(w8kVar.a);
        pd00Var.setLocalPath(w8kVar.k);
        pd00Var.setRemoteId(w8kVar.b);
        pd00Var.getMetadata().setCreatedAt(w8kVar.e);
        pd00Var.getMetadata().setUpdatedAt(w8kVar.f);
        pd00Var.setTitle(w8kVar.g);
        pd00Var.setLikeCount(w8kVar.l);
        pd00Var.setUploadAttemptCount(w8kVar.m);
        a8kVar.setTrailPhoto(pd00Var);
        return a8kVar;
    }

    public static adi h(abz abzVar, b40 b40Var) {
        if (abzVar == null) {
            return null;
        }
        adi adiVar = new adi();
        adiVar.a = abzVar.getLocalId();
        adiVar.b = abzVar.getRemoteId();
        adiVar.d = "track";
        adiVar.e = abzVar.getName();
        adiVar.f = abzVar.getDescription();
        adiVar.g = abzVar.getRating();
        if (abzVar.getActivity() != null) {
            adiVar.k = abzVar.getActivity().getLocalId();
        }
        adiVar.l = abzVar.getTrailId();
        adiVar.c = b40Var.getLocalId();
        return adiVar;
    }

    public static af00 i(pd00 pd00Var) {
        if (pd00Var == null) {
            return null;
        }
        af00 af00Var = new af00();
        af00Var.a = pd00Var.getLocalId();
        af00Var.b = pd00Var.getRemoteId();
        af00Var.c = pd00Var.getTrailLocalId();
        if (pd00Var.getMetadata() != null) {
            af00Var.d = pd00Var.getMetadata().getCreatedAt();
            af00Var.e = pd00Var.getMetadata().getUpdatedAt();
        }
        if (pd00Var.getTitle() != null) {
            af00Var.f = pd00Var.getTitle();
        }
        if (pd00Var.getDescription() != null) {
            af00Var.g = pd00Var.getDescription();
        }
        if (pd00Var.getLocation() != null) {
            af00Var.h = pd00Var.getLocation().getLocalId();
        }
        if (pd00Var.getUser() != null) {
            af00Var.i = pd00Var.getUser().getLocalId();
        }
        if (pd00Var.getLocalPath() != null) {
            af00Var.j = pd00Var.getLocalPath();
        }
        af00Var.k = pd00Var.getLikeCount();
        af00Var.l = pd00Var.getUploadAttemptCount();
        af00Var.m = pd00Var.isMarkedForSync();
        af00Var.n = pd00Var.isMarkedForDeletion();
        return af00Var;
    }

    public static pd00 j(af00 af00Var) {
        if (af00Var == null) {
            return null;
        }
        pd00 pd00Var = new pd00();
        pd00Var.setLocalId(af00Var.a);
        pd00Var.setRemoteId(af00Var.b);
        pd00Var.getMetadata().setCreatedAt(af00Var.d);
        pd00Var.getMetadata().setUpdatedAt(af00Var.e);
        pd00Var.setTitle(af00Var.f);
        pd00Var.setDescription(af00Var.g);
        pd00Var.setLocalPath(af00Var.j);
        pd00Var.setLikeCount(af00Var.k);
        pd00Var.setUploadAttemptCount(af00Var.l);
        pd00Var.setMarkedForDeletion(af00Var.n);
        pd00Var.setMarkedForSync(af00Var.m);
        return pd00Var;
    }

    public static ca20 k(wq10 wq10Var, Gson gson) {
        if (wq10Var == null) {
            return null;
        }
        ca20 ca20Var = new ca20();
        ca20Var.a = wq10Var.getLocalId();
        ca20Var.b = wq10Var.getRemoteId();
        ca20Var.c = wq10Var.getUsername();
        ca20Var.d = wq10Var.getFirstName();
        ca20Var.e = wq10Var.getLastName();
        ca20Var.o = wq10Var.getReputation();
        ca20Var.p = wq10Var.getReviews();
        ca20Var.q = wq10Var.getCompleted();
        ca20Var.r = wq10Var.getFollowers();
        ca20Var.s = wq10Var.getFollowing();
        ca20Var.t = wq10Var.getTracks();
        ca20Var.u = wq10Var.getMaps();
        ca20Var.v = wq10Var.getLists();
        ca20Var.w = wq10Var.getPhotos();
        ca20Var.f = wq10Var.isPro();
        ca20Var.g = wq10Var.isPromoEligible();
        ca20Var.z = wq10Var.isMetric();
        ca20Var.y = wq10Var.isMarkedForSync();
        ca20Var.A = wq10Var.getSlug();
        ca20Var.B = wq10Var.isGarminConnected();
        ca20Var.C = wq10Var.isFacebookConnected();
        if (wq10Var.getCalorieInfo() != null) {
            ca20Var.D = gson.toJson(wq10Var.getCalorieInfo());
        } else {
            ca20Var.D = null;
        }
        ca20Var.E = wq10Var.getReferralLink();
        ca20Var.F = wq10Var.getTreesPlanted();
        if (wq10Var.getFeatureAudiences() != null) {
            ca20Var.G = gson.toJson(wq10Var.getFeatureAudiences());
        } else {
            ca20Var.G = null;
        }
        ca20Var.H = wq10Var.getReferralCode();
        ca20Var.h = wq10Var.getSubscriptionTier();
        ca20Var.i = gson.toJson(wq10Var.getFeatureEntitlements());
        ca20Var.j = gson.toJson(wq10Var.getServerPreviewableFeatures());
        ca20Var.l = wq10Var.isPlusToPeakDiscountEligible();
        ca20Var.k = wq10Var.getCanPurchaseNewSubscription();
        ca20Var.m = wq10Var.getReiMemberId();
        ca20Var.n = wq10Var.getPhoneNumber();
        return ca20Var;
    }

    public static n5k l(zq20 zq20Var) {
        if (zq20Var == null) {
            return null;
        }
        n5k n5kVar = new n5k();
        n5kVar.b = zq20Var.getRemoteId();
        n5kVar.a = zq20Var.getLocalId();
        n5kVar.c = zq20Var.getName();
        n5kVar.d = zq20Var.getDescription();
        n5kVar.e = zq20.MAP_MARKER_TYPE;
        n5kVar.h = zq20Var.getMapLocalId();
        if (zq20Var.getWaypointDisplayProperty() != null) {
            n5kVar.i = zq20Var.getWaypointDisplayProperty().getShowTitle();
        }
        n5kVar.j = zq20Var.isMarkedForSync();
        n5kVar.k = zq20Var.isMarkedForDeletion();
        n5kVar.l = zq20Var.getOrder();
        n5kVar.m = zq20Var.getNameOriginal();
        n5kVar.n = zq20Var.getNameLocale();
        n5kVar.o = zq20Var.getDescriptionOriginal();
        n5kVar.p = zq20Var.getDescriptionLocale();
        if (zq20Var.getWaypointCategoryId() != null) {
            n5kVar.b(zq20Var.getWaypointCategoryId());
        }
        n5kVar.r = zq20Var.getContentPrivacy();
        n5kVar.s = zq20Var.isGlobal();
        return n5kVar;
    }

    public static y9i m(x9i x9iVar, b40 b40Var) {
        if (x9iVar == null) {
            return null;
        }
        y9i y9iVar = new y9i();
        y9iVar.a = x9iVar.getLocalId();
        y9iVar.d = x9iVar.getDistanceTotal();
        y9iVar.e = x9iVar.getElevationGain();
        y9iVar.f = x9iVar.getElevationGainLegacy();
        y9iVar.g = x9iVar.getElevationLoss();
        y9iVar.h = x9iVar.getElevationMin();
        y9iVar.i = x9iVar.getElevationMax();
        y9iVar.j = x9iVar.getElevationStart();
        y9iVar.k = x9iVar.getElevationEnd();
        y9iVar.c = b40Var.getLocalId();
        return y9iVar;
    }

    public static y9i n(kci kciVar, b40 b40Var) {
        if (kciVar == null) {
            return null;
        }
        y9i y9iVar = new y9i();
        y9iVar.a = kciVar.getLocalId();
        y9iVar.d = kciVar.getDistanceTotal();
        y9iVar.e = kciVar.getElevationGain();
        y9iVar.f = kciVar.getElevationGainLegacy();
        y9iVar.g = kciVar.getElevationLoss();
        y9iVar.h = kciVar.getElevationMin();
        y9iVar.i = kciVar.getElevationMax();
        y9iVar.j = kciVar.getElevationStart();
        y9iVar.k = kciVar.getElevationEnd();
        y9iVar.l = kciVar.getSpeedMax();
        y9iVar.m = kciVar.getSpeedAverage();
        y9iVar.n = kciVar.getTimeMoving();
        y9iVar.o = kciVar.getTimeTotal();
        y9iVar.p = kciVar.getTimeStart();
        y9iVar.q = kciVar.getTimeEnd();
        y9iVar.c = b40Var.getLocalId();
        y9iVar.r = kciVar.getCalories();
        return y9iVar;
    }

    public static x9i o(y9i y9iVar) {
        if (y9iVar == null) {
            return null;
        }
        x9i x9iVar = new x9i();
        x9iVar.setLocalId(y9iVar.a);
        x9iVar.setDistanceTotal(y9iVar.d);
        x9iVar.setElevationGain(y9iVar.e);
        x9iVar.setElevationGainLegacy(y9iVar.f);
        x9iVar.setElevationLoss(y9iVar.g);
        x9iVar.setElevationMin(y9iVar.h);
        x9iVar.setElevationMax(y9iVar.i);
        x9iVar.setElevationStart(y9iVar.j);
        x9iVar.setElevationEnd(y9iVar.k);
        return x9iVar;
    }

    public static kci p(y9i y9iVar) {
        if (y9iVar == null) {
            return null;
        }
        kci kciVar = new kci();
        kciVar.setLocalId(y9iVar.a);
        kciVar.setDistanceTotal(y9iVar.d);
        kciVar.setElevationGain(y9iVar.e);
        kciVar.setElevationGainLegacy(y9iVar.f);
        kciVar.setElevationLoss(y9iVar.g);
        kciVar.setElevationMin(y9iVar.h);
        kciVar.setElevationMax(y9iVar.i);
        kciVar.setElevationStart(y9iVar.j);
        kciVar.setElevationEnd(y9iVar.k);
        kciVar.setSpeedMax(y9iVar.l);
        kciVar.setSpeedAverage(y9iVar.m);
        kciVar.setSpeedCurrentAverage(y9iVar.m);
        kciVar.setTimeMoving(y9iVar.n);
        kciVar.setTimeTotal(y9iVar.o);
        kciVar.setTimeStart(y9iVar.p);
        kciVar.setTimeEnd(y9iVar.q);
        kciVar.setCalories(y9iVar.r);
        return kciVar;
    }

    public static ggz q(igz igzVar) {
        ggz.b bVar;
        if (igzVar == null) {
            return null;
        }
        String str = igzVar.b;
        ggz.b bVar2 = ggz.b.Unknown;
        str.getClass();
        switch (str) {
            case "trail_info":
                bVar = ggz.b.TrailInfo;
                break;
            case "condition_option":
                bVar = ggz.b.ConditionOption;
                break;
            case "activity":
                bVar = ggz.b.Activity;
                break;
            case "rating_reason":
                bVar = ggz.b.RatingReason;
                break;
            case "feature":
                bVar = ggz.b.Feature;
                break;
            case "obstacle":
                bVar = ggz.b.Obstacle;
                break;
            default:
                y.c("DataModelUtil", u.j("Unknown trail attribute type ", str, " - ", igzVar.c), true);
                return null;
        }
        return new ggz(bVar, igzVar.a, igzVar.c, igzVar.d, igzVar.e, igzVar.f);
    }

    public static zq20 r(n5k n5kVar) {
        if (n5kVar == null) {
            return null;
        }
        zq20 zq20Var = new zq20(n5kVar.m, n5kVar.n, n5kVar.o, n5kVar.p);
        zq20Var.setRemoteId(n5kVar.b);
        zq20Var.setLocalId(n5kVar.a);
        zq20Var.setMapLocalId(n5kVar.h);
        zq20Var.setName(n5kVar.c);
        zq20Var.setDescription(n5kVar.d);
        zq20Var.setWaypointDisplayProperty(new ir20(n5kVar.i));
        zq20Var.setMarkedForSync(n5kVar.j);
        zq20Var.setMarkedForDeletion(n5kVar.k);
        zq20Var.setOrder(n5kVar.l);
        zq20Var.setWaypointCategoryId(n5kVar.a());
        zq20Var.setContentPrivacy(n5kVar.r);
        zq20Var.setGlobal(n5kVar.s);
        return zq20Var;
    }
}
