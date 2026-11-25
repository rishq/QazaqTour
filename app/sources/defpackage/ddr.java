package defpackage;

import com.mapbox.common.MapboxServices;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ddr implements oj8 {
    public final /* synthetic */ byte a;
    public final s9 b;
    public final List c;
    public final List d;
    public final Map e;

    public ddr(s9 s9Var, byte b) {
        this.a = b;
        s9Var.getClass();
        switch (b) {
            case 1:
                this.b = s9Var;
                this.c = a.c("alltrails://screen/profile/settings/manage-subscription");
                ArrayList arrayList = new ArrayList();
                List listX = w52.X(new mj8[]{new cj8("screen"), new cj8("profile"), new cj8("settings"), new cj8("manage-subscription")});
                h18.v(arrayList, listX, listX);
                Unit unit = Unit.a;
                this.d = CollectionsKt.M0(arrayList);
                this.e = sjk.m(new LinkedHashMap());
                break;
            case 2:
                this.b = s9Var;
                this.c = a.c("alltrails://screen/profile/settings/payment-method");
                ArrayList arrayList2 = new ArrayList();
                List listX2 = w52.X(new mj8[]{new cj8("screen"), new cj8("profile"), new cj8("settings"), new cj8("payment-method")});
                h18.v(arrayList2, listX2, listX2);
                Unit unit2 = Unit.a;
                this.d = CollectionsKt.M0(arrayList2);
                this.e = sjk.m(new LinkedHashMap());
                break;
            case 3:
                this.b = s9Var;
                this.c = iz4.j("alltrails://screen/profile/settings/connected-devices", "https://alpha.invalid.local/my/profile/settings/connected-devices");
                this.d = wv7.F(this, new exq((byte) 17));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Unit unit3 = Unit.a;
                this.e = sjk.m(linkedHashMap);
                break;
            case 4:
                this.b = s9Var;
                this.c = a.c("alltrails://screen/profile/settings/privacy");
                ArrayList arrayList3 = new ArrayList();
                List listX3 = w52.X(new mj8[]{new cj8("screen"), new cj8("profile"), new cj8("settings"), new cj8("privacy")});
                h18.v(arrayList3, listX3, listX3);
                Unit unit4 = Unit.a;
                this.d = CollectionsKt.M0(arrayList3);
                this.e = sjk.m(new LinkedHashMap());
                break;
            case 5:
                this.b = s9Var;
                this.c = a.c("alltrails://screen/profile/settings");
                ArrayList arrayList4 = new ArrayList();
                List listX4 = w52.X(new mj8[]{new cj8("screen"), new cj8("profile"), new cj8("settings")});
                h18.v(arrayList4, listX4, listX4);
                Unit unit5 = Unit.a;
                this.d = CollectionsKt.M0(arrayList4);
                this.e = sjk.m(new LinkedHashMap());
                break;
            case 6:
                this.b = s9Var;
                ArrayList arrayList5 = new ArrayList();
                List listX5 = w52.X(new mj8[]{new cj8("screen"), new cj8("profile")});
                h18.v(arrayList5, listX5, listX5);
                Unit unit6 = Unit.a;
                this.c = CollectionsKt.M0(arrayList5);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("action", new ri8(new mi8("edit"), "Will enter the edit profile screen", true));
                this.e = sjk.m(linkedHashMap2);
                this.d = iz4.j("alltrails://screen/profile", "alltrails://screen/profile?action=edit");
                break;
            case 7:
                this.b = s9Var;
                this.c = iz4.j("alltrails://screen/profile/photos", "alltrails://screen/profile/reviews", "alltrails://screen/profile/activities", "alltrails://screen/profile/completed");
                zi8 zi8Var = new zi8();
                zi8Var.c(new cj8("screen"), new cj8("profile"), aj8.a("tab", iz4.j("photos", "reviews", "activities", "completed")));
                Unit unit7 = Unit.a;
                this.d = CollectionsKt.M0(zi8Var.a);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                Unit unit8 = Unit.a;
                this.e = sjk.m(linkedHashMap3);
                break;
            case 8:
                this.b = s9Var;
                zi8 zi8Var2 = new zi8();
                zi8Var2.d(new cj8("my"), new cj8("profile"), aj8.a("action", iz4.j("edit", "delete")));
                Unit unit9 = Unit.a;
                this.c = CollectionsKt.M0(zi8Var2.a);
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("privacy", new ri8(new mi8("true"), "Whether to open the privacy settings", true));
                Unit unit10 = Unit.a;
                this.e = sjk.m(linkedHashMap4);
                this.d = iz4.j("https://www.invalid.local/my/profile/edit", "https://www.invalid.local/my/profile/edit?privacy=true", "https://www.invalid.local/my/profile/delete");
                break;
            case 9:
                this.b = s9Var;
                ArrayList arrayList6 = new ArrayList();
                List listX6 = w52.X(new mj8[]{new cj8("screen"), new cj8("profile"), new cj8("referrals")});
                h18.v(arrayList6, listX6, listX6);
                Unit unit11 = Unit.a;
                this.c = CollectionsKt.M0(arrayList6);
                this.e = sjk.m(new LinkedHashMap());
                this.d = a.c("alltrails://screen/profile/referrals");
                break;
            case 10:
                this.b = s9Var;
                this.c = iz4.j("alltrails://screen/profile/stats", "alltrails://screen/stats", "alltrails://screen/profile/stats/achievement/furthest_distance", "alltrails://screen/profile/stats/achievement/longest_month_streak", "alltrails://screen/profile/stats/achievement/most_time_outside", "alltrails://screen/profile/stats/achievement/highest_point", "alltrails://screen/profile/stats/achievement/most_elevation_gain", "alltrails://screen/profile/stats/achievement/want_more");
                this.d = wv7.F(this, new pu10((byte) 8));
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                Unit unit12 = Unit.a;
                this.e = sjk.m(linkedHashMap5);
                break;
            default:
                this.b = s9Var;
                this.c = iz4.j("alltrails://screen/profile/following", "alltrails://screen/profile/following?search=true");
                ArrayList arrayList7 = new ArrayList();
                List listX7 = w52.X(new mj8[]{new cj8("screen"), new cj8("profile"), new cj8("following")});
                h18.v(arrayList7, listX7, listX7);
                Unit unit13 = Unit.a;
                this.d = CollectionsKt.M0(arrayList7);
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                linkedHashMap6.put(MapboxServices.SEARCH, new ri8(new mi8("true"), "When set to true will enter the search bar", true));
                this.e = sjk.m(linkedHashMap6);
                break;
        }
    }

    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        boolean z;
        jer jerVar;
        oul ltlVar;
        byte b = this.a;
        s9 s9Var = this.b;
        switch (b) {
            case 0:
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                Long lValueOf = Long.valueOf(ws10Var.p());
                jer jerVar2 = jer.Feed;
                String str = (String) ji8Var.c.get(MapboxServices.SEARCH);
                if (str == null) {
                    z = false;
                } else if (str.equals("true")) {
                    z = true;
                } else {
                    if (!str.equals("false")) {
                        k530.l("The string doesn't represent a boolean value: ".concat(str));
                        return null;
                    }
                    z = false;
                }
                return ocr.a(new rol(w52.X(new oul[]{new btl(lValueOf, jerVar2, new ysl(z))})));
            case 1:
                ws10 ws10Var2 = s9Var.a.k;
                ws10Var2.getClass();
                return ocr.a(new rol(w52.X(new oul[]{new btl(Long.valueOf(ws10Var2.p()), jer.Feed, null), new ltl(ier.ManageSubscription)})));
            case 2:
                ws10 ws10Var3 = s9Var.a.k;
                ws10Var3.getClass();
                return ocr.a(new rol(w52.X(new oul[]{new btl(Long.valueOf(ws10Var3.p()), jer.Feed, null), new ltl(ier.PaymentMethod)})));
            case 3:
                ws10 ws10Var4 = s9Var.a.k;
                ws10Var4.getClass();
                return ocr.a(new rol(w52.X(new oul[]{new btl(Long.valueOf(ws10Var4.p()), jer.Feed, null), new ltl(ier.ConnectedDevice)})));
            case 4:
                ws10 ws10Var5 = s9Var.a.k;
                ws10Var5.getClass();
                return ocr.a(new rol(w52.X(new oul[]{new btl(Long.valueOf(ws10Var5.p()), jer.Feed, null), new ltl(ier.Privacy)})));
            case 5:
                ws10 ws10Var6 = s9Var.a.k;
                ws10Var6.getClass();
                return ocr.a(new rol(w52.X(new oul[]{new btl(Long.valueOf(ws10Var6.p()), jer.Feed, null), new ltl(null)})));
            case 6:
                vei veiVarB = a.b();
                ws10 ws10Var7 = s9Var.a.k;
                ws10Var7.getClass();
                veiVarB.add(new btl(Long.valueOf(ws10Var7.p()), jer.Feed, null));
                if (Intrinsics.f((String) ji8Var.c.get("action"), "edit")) {
                    veiVarB.add(orl.INSTANCE);
                }
                return ocr.a(new rol(a.a(veiVarB)));
            case 7:
                ws10 ws10Var8 = s9Var.a.k;
                ws10Var8.getClass();
                long jP = ws10Var8.p();
                Map map = ji8Var.b;
                if (Intrinsics.f((String) map.get("tab"), "activities")) {
                    return new rol(w52.X(new oul[]{new drl(sb5.INSTANCE, null)}));
                }
                Long l = new Long(jP);
                String str2 = (String) map.get("tab");
                if (str2 != null) {
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -1402931637) {
                        if (iHashCode != -989034367) {
                            if (iHashCode == 1099953179 && str2.equals("reviews")) {
                                jerVar = jer.Reviews;
                                return ocr.a(new rol(w52.X(new oul[]{new btl(l, jerVar, null)})));
                            }
                        } else if (str2.equals("photos")) {
                            jerVar = jer.Photos;
                            return ocr.a(new rol(w52.X(new oul[]{new btl(l, jerVar, null)})));
                        }
                    } else if (str2.equals("completed")) {
                        jerVar = jer.Completed;
                        return ocr.a(new rol(w52.X(new oul[]{new btl(l, jerVar, null)})));
                    }
                }
                k530.f("Should not be possible to get here with invalid value");
                return null;
            case 8:
                ws10 ws10Var9 = s9Var.a.k;
                ws10Var9.getClass();
                btl btlVar = new btl(Long.valueOf(ws10Var9.p()), jer.Feed, null);
                if (Intrinsics.f(ji8Var.b("action"), "delete")) {
                    ltlVar = new ltl(ier.DeleteAccount);
                } else {
                    ltlVar = Intrinsics.f(ji8Var.c.get("privacy"), "true") ? new ltl(ier.Privacy) : orl.INSTANCE;
                }
                return ocr.a(new rol(w52.X(new oul[]{btlVar, ltlVar})));
            case 9:
                ws10 ws10Var10 = s9Var.a.k;
                ws10Var10.getClass();
                return ocr.a(new rol(w52.X(new oul[]{new btl(Long.valueOf(ws10Var10.p()), jer.Feed, null), ftl.INSTANCE})));
            default:
                ws10 ws10Var11 = s9Var.a.k;
                ws10Var11.getClass();
                long jP2 = ws10Var11.p();
                return ocr.a(new rol(w52.X(new oul[]{new btl(new Long(jP2), jer.Feed, null), new mul(jP2, ji8Var.b("achievement"))})));
        }
    }

    @Override // defpackage.oj8
    public final List b() {
        switch (this.a) {
            case 0:
                return this.c;
            case 1:
                return this.c;
            case 2:
                return this.c;
            case 3:
                return this.c;
            case 4:
                return this.c;
            case 5:
                return this.c;
            case 6:
                return this.d;
            case 7:
                return this.c;
            case 8:
                return this.d;
            case 9:
                return this.d;
            default:
                return this.c;
        }
    }

    @Override // defpackage.oj8
    public final List c() {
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
                return this.c;
            case 7:
                return this.d;
            case 8:
                return this.c;
            case 9:
                return this.c;
            default:
                return this.d;
        }
    }

    @Override // defpackage.oj8
    public final String getName() {
        switch (this.a) {
            case 0:
                return "ProfileFollowingStrategy";
            case 1:
                return "ProfileManageSubscriptionStrategy";
            case 2:
                return "ProfilePaymentMethodStrategy";
            case 3:
                return "ProfileSettingsConnectedDeviceStrategy";
            case 4:
                return "ProfileSettingsPrivacyStrategy";
            case 5:
                return "ProfileSettingsStrategy";
            case 6:
                return "ProfileStrategy";
            case 7:
                return "ProfileTabStrategy";
            case 8:
                return "ProfileUniversalStrategy";
            case 9:
                return "ReferralDeepLinkStrategy";
            default:
                return "UserStatsDeepLinkStrategy";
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
        }
        return this.e;
    }
}
