package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.infra.db.database.user.UserDatabase;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vax {
    public final ofy a;
    public final mhv b;

    static {
        dgh[] dghVarArr = mhv.b;
    }

    public vax(ofy ofyVar, mhv mhvVar) {
        ofyVar.getClass();
        this.a = ofyVar;
        this.b = mhvVar;
    }

    public final long a(wq10 wq10Var, v78 v78Var, hm2 hm2Var, hz0 hz0Var) {
        onx subscriptionTierDomain;
        long jK;
        isy waypoints;
        String visibility;
        isy lists;
        String visibility2;
        isy customMaps;
        String visibility3;
        isy activities;
        String visibility4;
        isy completedTrails;
        String visibility5;
        Boolean followRequestsRequired;
        isy socialNetwork;
        String visibility6;
        odr profilePhoto;
        i2l metadata;
        String updatedAt;
        String str;
        wq10Var.getClass();
        v78Var.getClass();
        hm2Var.getClass();
        hz0Var.getClass();
        wq10 wq10VarA = v78Var.A(wq10Var.getRemoteId());
        UserDatabase userDatabase = v78Var.d;
        if (wq10VarA == null || (subscriptionTierDomain = wq10VarA.getSubscriptionTierDomain()) == null) {
            subscriptionTierDomain = jnx.INSTANCE;
        }
        onx subscriptionTierDomain2 = wq10Var.getSubscriptionTierDomain();
        subscriptionTierDomain2.getClass();
        if (subscriptionTierDomain.Z(subscriptionTierDomain2) > 0) {
            hz0Var.b(new uln((byte) 8));
            tfj.i(this.a.a(), "StoreAndAugmentUser", "User downgrade detected from " + subscriptionTierDomain + " to " + subscriptionTierDomain2, null, 12);
            if (subscriptionTierDomain2.equals(jnx.INSTANCE)) {
                str = "free";
            } else if (subscriptionTierDomain2.equals(mnx.INSTANCE)) {
                str = "pro";
            } else {
                if (!subscriptionTierDomain2.equals(lnx.INSTANCE)) {
                    k530.a();
                    return 0L;
                }
                str = "peak";
            }
            hz0Var.a(rjk.b(new Pair("user type", str)));
        }
        if (wq10Var.getRemoteId() == hm2Var.k.p()) {
            ca20 ca20VarV = v78Var.x.v(wq10Var.getRemoteId());
            if (ca20VarV != null) {
                wq10Var.setLocalId(ca20VarV.a);
                v78Var.V(wq10Var);
                jK = ca20VarV.a;
            } else {
                jK = v78Var.M(wq10Var);
            }
            hm2Var.i(wq10Var);
            hm2Var.h(wq10Var.getEmail(), wq10Var);
            mhv mhvVar = this.b;
            if (!mhvVar.a() && (profilePhoto = wq10Var.getProfilePhoto()) != null && (metadata = profilePhoto.getMetadata()) != null && (updatedAt = metadata.getUpdatedAt()) != null) {
                String str2 = StringsKt.T(updatedAt) ? null : updatedAt;
                if (str2 != null) {
                    mhvVar.b(str2);
                }
            }
        } else {
            jK = v78Var.K(wq10Var);
        }
        long j = jK;
        List<ggz> favoriteActivities = wq10Var.getFavoriteActivities();
        favoriteActivities.getClass();
        ggz.b bVar = ggz.b.Activity;
        ArrayList arrayList = new ArrayList();
        for (ggz ggzVar : favoriteActivities) {
            ggzVar.setAttributeType(bVar);
            v78Var.checkAttributeExists(ggzVar);
            arrayList.add(ggzVar);
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((ggz) it.next()).getLocalId()));
        }
        Set setQ0 = CollectionsKt.Q0(arrayList2);
        final byte b = 1;
        final byte b2 = 0;
        List list = (List) khg.x0(userDatabase.S().a, true, false, new ul3(j, (byte) 3));
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Long.valueOf(((tx10) it2.next()).getTrailAttributeId()));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList) {
            if (!arrayList3.contains(Long.valueOf(((ggz) obj).getLocalId()))) {
                arrayList4.add(obj);
            }
        }
        final ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(new tx10(0L, j, ((ggz) it3.next()).getLocalId()));
        }
        final ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : list) {
            if (!setQ0.contains(Long.valueOf(((tx10) obj2).getTrailAttributeId()))) {
                arrayList6.add(obj2);
            }
        }
        final vx10 vx10VarS = userDatabase.S();
        vx10VarS.getClass();
        khg.x0(vx10VarS.a, false, true, new Function1() { // from class: ux10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                byte b3 = b;
                ArrayList arrayList7 = arrayList5;
                vx10 vx10Var = vx10VarS;
                ofu ofuVar = (ofu) obj3;
                switch (b3) {
                    case 0:
                        ofuVar.getClass();
                        vx10Var.c.G(ofuVar, arrayList7);
                        break;
                    default:
                        ofuVar.getClass();
                        vx10Var.b.D(ofuVar, arrayList7);
                        break;
                }
                return Unit.a;
            }
        });
        final vx10 vx10VarS2 = userDatabase.S();
        vx10VarS2.getClass();
        khg.x0(vx10VarS2.a, false, true, new Function1() { // from class: ux10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                byte b3 = b2;
                ArrayList arrayList7 = arrayList6;
                vx10 vx10Var = vx10VarS2;
                ofu ofuVar = (ofu) obj3;
                switch (b3) {
                    case 0:
                        ofuVar.getClass();
                        vx10Var.c.G(ofuVar, arrayList7);
                        break;
                    default:
                        ofuVar.getClass();
                        vx10Var.b.D(ofuVar, arrayList7);
                        break;
                }
                return Unit.a;
            }
        });
        g420 userPrivacyPolicy = wq10Var.getUserPrivacyPolicy();
        y.a("storeUserPrivacy", "storing user privacy: " + userPrivacyPolicy);
        if (userPrivacyPolicy != null) {
            mt10 mt10VarR = userDatabase.R();
            zdr profile = userPrivacyPolicy.getProfile();
            if (profile != null && (socialNetwork = profile.getSocialNetwork()) != null && (visibility6 = socialNetwork.getVisibility()) != null) {
                mt10VarR.b(new lt10(PrivacyPreferenceType.YourCommunity.INSTANCE, l7r.b(visibility6)));
            }
            erw socialNetwork2 = userPrivacyPolicy.getSocialNetwork();
            if (socialNetwork2 != null && (followRequestsRequired = socialNetwork2.getFollowRequestsRequired()) != null) {
                mt10VarR.b(new lt10(PrivacyPreferenceType.CommunityFollowerRequests.INSTANCE, a.Companion.from(followRequestsRequired.booleanValue())));
            }
            sh6 content = userPrivacyPolicy.getContent();
            if (content != null && (completedTrails = content.getCompletedTrails()) != null && (visibility5 = completedTrails.getVisibility()) != null) {
                mt10VarR.b(new lt10(PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE, l7r.b(visibility5)));
            }
            sh6 content2 = userPrivacyPolicy.getContent();
            if (content2 != null && (activities = content2.getActivities()) != null && (visibility4 = activities.getVisibility()) != null) {
                mt10VarR.b(new lt10(PrivacyPreferenceType.RecordingsDefault.INSTANCE, l7r.b(visibility4)));
            }
            sh6 content3 = userPrivacyPolicy.getContent();
            if (content3 != null && (customMaps = content3.getCustomMaps()) != null && (visibility3 = customMaps.getVisibility()) != null) {
                mt10VarR.b(new lt10(PrivacyPreferenceType.MapsDefault.INSTANCE, l7r.b(visibility3)));
            }
            sh6 content4 = userPrivacyPolicy.getContent();
            if (content4 != null && (lists = content4.getLists()) != null && (visibility2 = lists.getVisibility()) != null) {
                mt10VarR.b(new lt10(PrivacyPreferenceType.ListsDefault.INSTANCE, l7r.b(visibility2)));
            }
            sh6 content5 = userPrivacyPolicy.getContent();
            if (content5 != null && (waypoints = content5.getWaypoints()) != null && (visibility = waypoints.getVisibility()) != null) {
                mt10VarR.b(new lt10(PrivacyPreferenceType.WaypointsDefault.INSTANCE, l7r.b(visibility)));
                return j;
            }
            PrivacyPreferenceType.WaypointsDefault waypointsDefault = PrivacyPreferenceType.WaypointsDefault.INSTANCE;
            mt10VarR.getClass();
            waypointsDefault.getClass();
            khg.x0(mt10VarR.a, false, true, new tc00(waypointsDefault, HttpConstants.CR));
        }
        return j;
    }
}
