package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.manager.AuthenticationManager$UserData;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.Gson;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.crypto.SealedObject;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hm2 {
    public final x1f a;
    public final wvh b;
    public final s39 c;
    public final q0b d;
    public final wvh e;
    public final fpr f = new fpr();
    public final wvh g;
    public final wvh h;
    public final wvh i;
    public final m930 j;
    public final ws10 k;
    public final m930 l;
    public final k930 m;
    public final c6j n;
    public final wvh o;
    public final wvh p;

    public hm2(g0r g0rVar, x1f x1fVar, wvh wvhVar, wvh wvhVar2, s39 s39Var, q0b q0bVar, s39 s39Var2, zp4 zp4Var, wvh wvhVar3, wvh wvhVar4, wvh wvhVar5, tfj tfjVar, wvh wvhVar6, wvh wvhVar7) {
        AuthenticationManager$UserData authenticationManager$UserData;
        SealedObject sealedObject;
        this.a = x1fVar;
        this.b = wvhVar;
        this.d = q0bVar;
        this.c = s39Var;
        this.e = wvhVar2;
        this.o = wvhVar3;
        this.g = wvhVar4;
        this.h = wvhVar5;
        this.i = wvhVar6;
        this.p = wvhVar7;
        m930 m930Var = new m930(zp4Var, new em2(this), new pe(s39Var2, (byte) 12));
        this.j = m930Var;
        ws10 ws10Var = new ws10(m930Var);
        this.k = ws10Var;
        this.l = new m930(g0rVar, m930Var, ws10Var, new em2(this));
        this.m = new k930(m930Var, tfjVar);
        this.n = new c6j((Object) m930Var, (byte) 4);
        try {
            String string = g0rVar.a.getString("USER_THUMBNAIL", null);
            if (string == null) {
                authenticationManager$UserData = null;
            } else {
                try {
                    ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(string.getBytes())));
                    sealedObject = (SealedObject) objectInputStream.readObject();
                    try {
                        objectInputStream.close();
                    } catch (Exception e) {
                        e = e;
                        y.b("AuthenticationManager", "getUserData: couldn't decode user data", e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    sealedObject = null;
                }
                if (sealedObject == null) {
                    y.c("AuthenticationManager", "getUserData: couldn't decode user data", false);
                } else {
                    String str = (String) yg8.v(sealedObject);
                    try {
                        authenticationManager$UserData = (AuthenticationManager$UserData) new Gson().fromJson(str, AuthenticationManager$UserData.class);
                        if (authenticationManager$UserData != null && authenticationManager$UserData.userRemoteId == 0) {
                            y.h("AuthenticationManager", "User data is corrupt.  Treating as empty");
                            r01.d(s39.z("Authentication_Cleared"), null);
                            authenticationManager$UserData = null;
                        }
                        if (authenticationManager$UserData != null) {
                            s39Var2.S(authenticationManager$UserData.w());
                            g0rVar.c = Boolean.valueOf(authenticationManager$UserData.metric);
                        } else {
                            s39Var2.S(null);
                        }
                    } catch (Exception e3) {
                        g0rVar.f("USER_THUMBNAIL");
                        g0rVar.c = null;
                        y.e("AuthenticationManager", "UserData: " + str);
                        y.b("AuthenticationManager", "Error retrieving user data", e3);
                        authenticationManager$UserData = null;
                    }
                }
                authenticationManager$UserData = null;
            }
        } catch (Exception e4) {
            g0rVar.f("USER_THUMBNAIL");
            g0rVar.c = null;
            y.b("AuthenticationManager", "Error retrieving user data", e4);
        }
        if (authenticationManager$UserData != null) {
            m930Var.n(ut3.i0(authenticationManager$UserData));
            g0rVar.f("USER_THUMBNAIL");
            g0rVar.c = null;
        }
    }

    public final void a(long j, String str, boolean z, onx onxVar, awg awgVar, String str2) {
        v78 v78Var = (v78) ((gm2) this.b.get());
        v78Var.getClass();
        y.a("DataManager", String.format("Set currentUserRemoteId to %d", Long.valueOf(j)));
        v78Var.H = j;
        byte b = 0;
        boolean z2 = onxVar == onx.G();
        ws10 ws10Var = this.k;
        if (j == 0) {
            ct10 ct10VarI = ws10Var.a.i();
            try {
                r01.c(ct10VarI != null ? ct10VarI.o0() : -1, z, z2);
                r01.d("Logout", null);
            } catch (Exception e) {
                y.i("AnalyticsUtil", "Error tagging Localytics event", e);
            }
        } else {
            ct10 ct10VarI2 = ws10Var.a.i();
            int iO0 = ct10VarI2 != null ? ct10VarI2.o0() : -1;
            try {
                FirebaseAnalytics firebaseAnalytics = r01.a;
                if (firebaseAnalytics != null) {
                    String strValueOf = String.valueOf(j);
                    je50 je50Var = firebaseAnalytics.a;
                    je50Var.getClass();
                    je50Var.g(new sh50(je50Var, strValueOf, b));
                }
                wk3 wk3Var = r01.e;
                if (wk3Var != null) {
                    ((xk3) wk3Var).b(j);
                }
                r01.c(iO0, z, z2);
            } catch (Exception unused) {
            }
        }
        ((m4w) this.c.c).a(new sm2(j, str != null ? str : "", z, onxVar, awgVar, str2));
    }

    public final void b() {
        m930 m930Var = this.j;
        ct10 ct10VarI = m930Var.i();
        if (ct10VarI != null) {
            bt10 bt10VarX0 = ct10.x0(ct10VarI);
            bt10VarX0.k();
            ((ct10) bt10VarX0.c).A();
            m930Var.n((ct10) bt10VarX0.i());
        }
    }

    public final long c() {
        return this.k.p();
    }

    public final void d() {
        this.f.g(Boolean.TRUE);
        ws10 ws10Var = this.k;
        long jP = ws10Var.p();
        String strL = ws10Var.l() != null ? ws10Var.l() : "";
        boolean zT = ws10Var.t();
        onx onxVarA = ws10Var.i().a();
        ct10 ct10VarI = ws10Var.a.i();
        ((m4w) this.c.c).a(new sm2(jP, strL, zT, onxVarA, ct10VarI != null ? ct10VarI.S() : null, ws10Var.o()));
    }

    public final void e(Context context) throws ExecutionException, InterruptedException {
        ((NotificationManager) context.getSystemService("notification")).cancelAll();
        gm2 gm2Var = (gm2) this.b.get();
        ws10 ws10Var = this.k;
        long jP = ws10Var.p();
        v78 v78Var = (v78) gm2Var;
        rz1 rz1Var = v78Var.n;
        rz1Var.getClass();
        ArrayList<x0y> arrayList = new ArrayList();
        osx osxVar = new osx("sync_status_overall");
        osxVar.b = rz1.m;
        String[] strArr = {String.valueOf(jP)};
        osxVar.c = "user_id = ?";
        osxVar.d = strArr;
        Cursor cursorO = rz1Var.b.o(osxVar.a());
        while (cursorO.moveToNext()) {
            arrayList.add(rz1.c(cursorO));
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        for (x0y x0yVar : arrayList) {
            rz1 rz1Var2 = v78Var.n;
            long j = x0yVar.a;
            if (j > 0) {
                rz1Var2.b.e("sync_status_overall", "_id = ?", new String[]{String.valueOf(j)});
            } else {
                rz1Var2.getClass();
            }
        }
        ((y4r) this.g.get()).a(ws10Var.p());
        m930 m930Var = this.j;
        m930Var.getClass();
        gn1.V(new j5z(m930Var, null, (byte) 14));
        ((wo4) this.i.get()).a();
        ((lo4) this.h.get()).a();
        ((mo4) this.p.get()).a();
        a(0L, "", false, onx.G(), null, null);
        r7c.a();
        Object value = this.a.b.getValue();
        value.getClass();
        Tasks.await(((q1f) value).c());
        f();
        vyx vyxVar = (vyx) this.e.get();
        p2y p2yVar = p2y.PostLogout;
        ofy ofyVar = vyxVar.p;
        p2yVar.getClass();
        try {
            wyx.i(ofyVar);
            vyxVar.s(p2yVar);
        } catch (Exception e) {
            wyx.e(ofyVar, e);
        }
        this.f.g(Boolean.FALSE);
    }

    public final void f() {
        ct10 ct10VarI = ((m930) this.l.c).i();
        if (ct10VarI != null) {
            szr.R(ct10VarI.v0(), ct10VarI.b0());
            return;
        }
        try {
            FirebaseCrashlytics.getInstance().setUserId("");
            FirebaseCrashlytics.getInstance().setCustomKey("UserId", 0);
            FirebaseCrashlytics.getInstance().setCustomKey("UserIsPro", false);
            z3d.a().b("UserId", "0");
            z3d.a().b("UserIsPro", "false");
        } catch (Throwable th) {
            y.b("FirebaseUserSetter", "Error setting user variables", th);
        }
    }

    public final void g(wq10 wq10Var, ixp ixpVar, nm2 nm2Var) {
        m930 m930Var = this.l;
        m930Var.getClass();
        AuthenticationManager$UserData authenticationManager$UserData = new AuthenticationManager$UserData(wq10Var, ixpVar);
        y.a("AuthenticationManager", "storeNativeAuthInfo user:" + wq10Var.getRemoteId());
        authenticationManager$UserData.A(nm2Var);
        ((m930) m930Var.c).n(ut3.i0(authenticationManager$UserData));
        ((em2) m930Var.e).a(wq10Var, authenticationManager$UserData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v35, types: [y9a] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.util.ArrayList] */
    public final void h(String str, wq10 wq10Var) {
        ct10 ct10VarI;
        ?? arrayList;
        m930 m930Var = this.l;
        m930 m930Var2 = (m930) m930Var.c;
        y.e("AuthenticationManager", "User profile updated");
        if (wq10Var == null || wq10Var.getRemoteId() != ((ws10) m930Var.d).p() || (ct10VarI = m930Var2.i()) == null) {
            return;
        }
        bt10 bt10Var = (bt10) ct10VarI.u();
        long remoteId = wq10Var.getRemoteId();
        bt10Var.k();
        ((ct10) bt10Var.c).k1(remoteId);
        String uuid = wq10Var.getUuid();
        if (uuid != null) {
            bt10Var.k();
            ((ct10) bt10Var.c).l1(uuid);
        }
        if (wq10Var.getLocalId() > 0) {
            long localId = wq10Var.getLocalId();
            bt10Var.k();
            ((ct10) bt10Var.c).j1(localId);
        }
        String firstName = wq10Var.getFirstName();
        bt10Var.k();
        ((ct10) bt10Var.c).K0(firstName);
        String lastName = wq10Var.getLastName();
        bt10Var.k();
        ((ct10) bt10Var.c).U0(lastName);
        int reputation = wq10Var.getReputation();
        bt10Var.k();
        ((ct10) bt10Var.c).e1(reputation);
        k8j location = wq10Var.getLocation();
        if (location != null) {
            String city = location.getCity();
            String region = location.getRegion();
            String country = location.getCountry();
            Long cityId = location.getCityId();
            if (city != null && region != null && country != null && cityId != null) {
                long jLongValue = cityId.longValue();
                bt10Var.k();
                ((ct10) bt10Var.c).C0(city);
                bt10Var.k();
                ((ct10) bt10Var.c).c1(region);
                bt10Var.k();
                ((ct10) bt10Var.c).F0(country);
                bt10Var.k();
                ((ct10) bt10Var.c).D0("cityo-" + jLongValue);
            }
        }
        boolean zIsMetric = wq10Var.isMetric();
        bt10Var.k();
        ((ct10) bt10Var.c).Y0(zIsMetric);
        boolean displaySpeed = wq10Var.getDisplaySpeed();
        bt10Var.k();
        ((ct10) bt10Var.c).H0(displaySpeed);
        boolean isUnsubscribed = wq10Var.getIsUnsubscribed();
        bt10Var.k();
        ((ct10) bt10Var.c).T0(isUnsubscribed);
        String slug = wq10Var.getSlug();
        bt10Var.k();
        ((ct10) bt10Var.c).g1(slug);
        int reviews = wq10Var.getReviews();
        bt10Var.k();
        ((ct10) bt10Var.c).f1(reviews);
        int completed = wq10Var.getCompleted();
        bt10Var.k();
        ((ct10) bt10Var.c).E0(completed);
        Integer following = wq10Var.getFollowing();
        int iIntValue = following != null ? following.intValue() : -1;
        bt10Var.k();
        ((ct10) bt10Var.c).M0(iIntValue);
        Integer followers = wq10Var.getFollowers();
        int iIntValue2 = followers != null ? followers.intValue() : -1;
        bt10Var.k();
        ((ct10) bt10Var.c).L0(iIntValue2);
        int tracks = wq10Var.getTracks();
        bt10Var.k();
        ((ct10) bt10Var.c).i1(tracks);
        int maps = wq10Var.getMaps();
        bt10Var.k();
        ((ct10) bt10Var.c).W0(maps);
        int lists = wq10Var.getLists();
        bt10Var.k();
        ((ct10) bt10Var.c).V0(lists);
        int photos = wq10Var.getPhotos();
        bt10Var.k();
        ((ct10) bt10Var.c).a1(photos);
        int favorites = wq10Var.getFavorites();
        bt10Var.k();
        ((ct10) bt10Var.c).J0(favorites);
        String marketingLanguagePreference = wq10Var.getMarketingLanguagePreference();
        bt10Var.k();
        ((ct10) bt10Var.c).X0(marketingLanguagePreference);
        List<String> featureAudiences = wq10Var.getFeatureAudiences();
        if (featureAudiences != null) {
            arrayList = new ArrayList();
            for (String str2 : featureAudiences) {
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        bt10Var.k();
        ((ct10) bt10Var.c).C();
        List listP = CollectionsKt.P((Iterable) arrayList);
        bt10Var.k();
        ((ct10) bt10Var.c).x(listP);
        String referralCode = wq10Var.getReferralCode();
        if (referralCode != null) {
            bt10Var.k();
            ((ct10) bt10Var.c).b1(referralCode);
        }
        String createdDate = wq10Var.getCreatedDate();
        if (createdDate == null) {
            createdDate = "";
        }
        bt10Var.k();
        ((ct10) bt10Var.c).G0(createdDate);
        Long reiMemberId = wq10Var.getReiMemberId();
        long jLongValue2 = reiMemberId != null ? reiMemberId.longValue() : 0L;
        bt10Var.k();
        ((ct10) bt10Var.c).d1(jLongValue2);
        String phoneNumber = wq10Var.getPhoneNumber();
        if (phoneNumber == null) {
            phoneNumber = "";
        }
        bt10Var.k();
        ((ct10) bt10Var.c).Z0(phoneNumber);
        bt10Var.k();
        ((ct10) bt10Var.c).D();
        List<String> featureEntitlements = wq10Var.getFeatureEntitlements();
        bt10Var.k();
        ((ct10) bt10Var.c).y(featureEntitlements);
        bt10Var.k();
        ((ct10) bt10Var.c).E();
        List<String> serverPreviewableFeatures = wq10Var.getServerPreviewableFeatures();
        bt10Var.k();
        ((ct10) bt10Var.c).z(serverPreviewableFeatures);
        boolean zIsPro = wq10Var.isPro();
        bt10Var.k();
        ((ct10) bt10Var.c).R0(zIsPro);
        boolean zIsPromoEligible = wq10Var.isPromoEligible();
        bt10Var.k();
        ((ct10) bt10Var.c).S0(zIsPromoEligible);
        String subscriptionTier = wq10Var.getSubscriptionTier();
        bt10Var.k();
        ((ct10) bt10Var.c).h1(subscriptionTier);
        boolean zIsPlusToPeakDiscountEligible = wq10Var.isPlusToPeakDiscountEligible();
        bt10Var.k();
        ((ct10) bt10Var.c).Q0(zIsPlusToPeakDiscountEligible);
        boolean canPurchaseNewSubscription = wq10Var.getCanPurchaseNewSubscription();
        bt10Var.k();
        ((ct10) bt10Var.c).B0(canPurchaseNewSubscription);
        List<na9> devicesOrNull = wq10Var.getDevicesOrNull();
        if (devicesOrNull != null) {
            bt10Var.k();
            ((ct10) bt10Var.c).B();
            List<na9> list = devicesOrNull;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
            for (na9 na9Var : list) {
                la9 la9VarB = ma9.B();
                String name = na9Var.getName();
                if (name == null) {
                    name = "";
                }
                la9VarB.r(name);
                la9VarB.q(na9Var.isConnected());
                List<String> permissions = na9Var.getPermissions();
                if (permissions == null) {
                    permissions = y9a.b;
                }
                la9VarB.o(permissions);
                String activityPrivacyDefault = na9Var.getActivityPrivacyDefault();
                if (activityPrivacyDefault == null) {
                    activityPrivacyDefault = "";
                }
                la9VarB.p(activityPrivacyDefault);
                arrayList2.add((ma9) la9VarB.i());
            }
            bt10Var.k();
            ((ct10) bt10Var.c).w(arrayList2);
        }
        ct10 ct10Var = (ct10) bt10Var.i();
        if (!TextUtils.isEmpty(str)) {
            bt10 bt10Var2 = (bt10) ct10Var.u();
            bt10Var2.k();
            ((ct10) bt10Var2.c).I0(str);
            ct10Var = (ct10) bt10Var2.i();
        }
        g0r g0rVar = (g0r) m930Var.b;
        g0rVar.c = Boolean.valueOf(ct10Var.i0());
        g0rVar.h("DISPLAY_SPEED", ct10Var.P());
        String strH0 = ct10Var.h0();
        strH0.getClass();
        String string = g0rVar.b.getString(R.string.preference_key_marketing_language);
        string.getClass();
        g0rVar.k(string, strH0);
        m930Var2.n(ct10Var);
    }

    public final void i(wq10 wq10Var) {
        m930 m930Var = (m930) this.l.c;
        try {
            ct10 ct10VarI = m930Var.i();
            if (ct10VarI != null) {
                bt10 bt10Var = (bt10) ct10VarI.u();
                if (wq10Var != null) {
                    long localId = wq10Var.getLocalId();
                    bt10Var.k();
                    ((ct10) bt10Var.c).j1(localId);
                }
                m930Var.n((ct10) bt10Var.i());
            }
        } catch (Exception e) {
            y.b("UserDataManagerProto", "cannot performUpdateUserData", e);
        }
    }
}
