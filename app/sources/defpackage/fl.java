package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.view.MenuItem;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import androidx.preference.Preference;
import androidx.viewpager2.widget.ViewPager2;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.activitytabs.ActivityTabsFragment;
import com.qazaqtour.invalid.localmunity.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.invalid.localmunity.feedpages.tabs.CommunityTab;
import com.qazaqtour.invalid.localmunity.page.CommunityActivity;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.qazaqtour.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.qazaqtour.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
import com.qazaqtour.cmty.collab.lists.ui.decisiondrawer.CollabListDecisionDrawerFragment;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fl extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                fl flVar = new fl(continuation, obj2, (byte) 0);
                flVar.i = obj;
                return flVar;
            case 1:
                return new fl((i75) this.i, (al) obj2, continuation, (byte) 1);
            case 2:
                fl flVar2 = new fl(obj2, continuation, (byte) 2);
                flVar2.i = obj;
                return flVar2;
            case 3:
                return new fl((cu) this.i, (SaveToListItem) obj2, continuation, (byte) 3);
            case 4:
                fl flVar3 = new fl(continuation, obj2, (byte) 4);
                flVar3.i = obj;
                return flVar3;
            case 5:
                return new fl((ab0) this.i, (x3b) obj2, continuation, (byte) 5);
            case 6:
                fl flVar4 = new fl(obj2, continuation, (byte) 6);
                flVar4.i = obj;
                return flVar4;
            case 7:
                return new fl((u22) this.i, (w32) obj2, continuation, (byte) 7);
            case 8:
                fl flVar5 = new fl(obj2, continuation, (byte) 8);
                flVar5.i = obj;
                return flVar5;
            case 9:
                return new fl((u0p) this.i, (y72) obj2, continuation, (byte) 9);
            case 10:
                return new fl((ftg) this.i, (String) obj2, continuation, (byte) 10);
            case 11:
                fl flVar6 = new fl(obj2, continuation, (byte) 11);
                flVar6.i = obj;
                return flVar6;
            case 12:
                fl flVar7 = new fl(obj2, continuation, (byte) 12);
                flVar7.i = obj;
                return flVar7;
            case 13:
                fl flVar8 = new fl(continuation, (v23) obj2, HttpConstants.CR);
                flVar8.i = obj;
                return flVar8;
            case 14:
                return new fl((Boolean) this.i, (fqw) obj2, continuation, (byte) 14);
            case 15:
                return new fl((mq50) this.i, (Uri) obj2, continuation, (byte) 15);
            case 16:
                return new fl((mq50) this.i, (String) obj2, continuation, (byte) 16);
            case 17:
                return new fl((uhl) this.i, (vfn) obj2, continuation, (byte) 17);
            case 18:
                return new fl((ArrayList) this.i, (vie) obj2, continuation, (byte) 18);
            case 19:
                return new fl((List) this.i, (jo4) obj2, continuation, (byte) 19);
            case 20:
                fl flVar9 = new fl(continuation, obj2, (byte) 20);
                flVar9.i = obj;
                return flVar9;
            case 21:
                fl flVar10 = new fl(obj2, continuation, (byte) 21);
                flVar10.i = obj;
                return flVar10;
            case 22:
                fl flVar11 = new fl(continuation, obj2, (byte) 22);
                flVar11.i = obj;
                return flVar11;
            case 23:
                return new fl((Bitmap) this.i, (Bitmap) obj2, continuation, (byte) 23);
            case 24:
                fl flVar12 = new fl(continuation, obj2, (byte) 24);
                flVar12.i = obj;
                return flVar12;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new fl((CommunityFeedPagesFragment) this.i, (List) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new fl((hyo) this.i, (n75) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                fl flVar13 = new fl(continuation, obj2, (byte) 27);
                flVar13.i = obj;
                return flVar13;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                fl flVar14 = new fl(continuation, obj2, (byte) 28);
                flVar14.i = obj;
                return flVar14;
            default:
                fl flVar15 = new fl(obj2, continuation, (byte) 29);
                flVar15.i = obj;
                return flVar15;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((fl) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((fl) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((fl) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((fl) create((orb) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((fl) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((fl) create((cqy) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((fl) create((rm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((fl) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((fl) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((fl) create((lv4) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((fl) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((fl) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((fl) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((fl) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((fl) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((fl) create((Boolean) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:295:0x075b  */
    /* JADX WARN: Code duplicated, block: B:302:0x078a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        dz1 dz1Var;
        dz1 dz1Var2;
        Double lat;
        Double lng;
        lqq lqqVarA;
        Intent intentA;
        Object next;
        io4 io4Var;
        boolean z = true;
        boolean z2 = true;
        int i = 0;
        i = 0;
        dz1 dz1Var3 = null;
        switch (this.h) {
            case 0:
                Object obj2 = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ActivityTabsFragment activityTabsFragment = (ActivityTabsFragment) this.j;
                ((y85) obj2).getClass();
                y85.a(activityTabsFragment);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                i75 i75Var = (i75) this.i;
                z = ((al) this.j) == al.Activities;
                e6x e6xVar = i75Var.q;
                do {
                    value = e6xVar.getValue();
                    ((Boolean) value).getClass();
                } while (!e6xVar.k(value, Boolean.valueOf(z)));
                return Unit.a;
            case 2:
                Pair pair = (Pair) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list = (List) pair.b;
                boolean zBooleanValue = ((Boolean) pair.c).booleanValue();
                e6x e6xVar2 = ((rm) this.j).d;
                Object tmVar = (zBooleanValue && list.isEmpty()) ? sm.a : new tm(list);
                e6xVar2.getClass();
                e6xVar2.m(null, tmVar);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((cu) this.i).b((SaveToListItem) this.j);
                return Unit.a;
            case 4:
                Object obj3 = this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                Preference preference = (Preference) this.j;
                if (preference != null) {
                    preference.w(zBooleanValue2);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ab0 ab0Var = (ab0) this.i;
                xm8 xm8Var = ab0Var.g;
                if (xm8Var == null) {
                    Intrinsics.l("experimentClient");
                    throw null;
                }
                Object obj4 = xm8Var.k(((x3b) this.j).a).b;
                JSONObject jSONObject = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
                if (jSONObject == null && (obj4 instanceof JSONArray)) {
                    tfj.k(ab0Var.d.a(), "AmplitudeClientManager", "Amplitude variant payload was a JSONArray, not a JSONObject. QazaqTour payload implementation expects a JSONObject.", null, null, luv.b(pfj.a), 12);
                }
                return jSONObject;
            case 6:
                orb orbVar = (orb) this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                orbVar.getClass();
                List<orb.c> searchResults = orbVar.getSearchResults();
                if (searchResults == null) {
                    return y9a.b;
                }
                ArrayList arrayList = new ArrayList();
                for (orb.c cVar : searchResults) {
                    Long id = cVar.getId();
                    if (id != null) {
                        long jLongValue = id.longValue();
                        orb.c.d geoLocation = cVar.getGeoLocation();
                        if (geoLocation == null || (lat = geoLocation.getLat()) == null) {
                            dz1Var = dz1Var3;
                            dz1Var2 = dz1Var;
                        } else {
                            double dDoubleValue = lat.doubleValue();
                            orb.c.d geoLocation2 = cVar.getGeoLocation();
                            if (geoLocation2 == null || (lng = geoLocation2.getLng()) == null) {
                                dz1Var = dz1Var3;
                                dz1Var2 = dz1Var;
                            } else {
                                double dDoubleValue2 = lng.doubleValue();
                                Double elevationMeters = cVar.getElevationMeters();
                                if (elevationMeters != null) {
                                    double dDoubleValue3 = elevationMeters.doubleValue();
                                    String name = cVar.getName();
                                    if (name == null) {
                                        dz1Var2 = dz1Var3;
                                        dz1Var = dz1Var2;
                                    } else {
                                        String subType = cVar.getSubType();
                                        if (subType != null) {
                                            lqq.Companion.getClass();
                                            lqqVarA = kqq.a(subType);
                                            if (lqqVarA == null) {
                                                lqqVarA = lqq.Other;
                                            }
                                        } else {
                                            lqqVarA = lqq.Other;
                                        }
                                        dz1Var = dz1Var3;
                                        vie vieVar = new vie(dDoubleValue, dDoubleValue2, new n3l(dDoubleValue3));
                                        Double popularity = cVar.getPopularity();
                                        dz1Var2 = new dz1(jLongValue, vieVar, name, popularity != null ? popularity.doubleValue() : 0.0d, lqqVarA, cVar.getLocationLabel(), cVar.getTypeLabel());
                                    }
                                } else {
                                    dz1Var = dz1Var3;
                                    dz1Var2 = dz1Var;
                                }
                            }
                        }
                    } else {
                        dz1Var = dz1Var3;
                        dz1Var2 = dz1Var;
                    }
                    if (dz1Var2 != null) {
                        arrayList.add(dz1Var2);
                    }
                    dz1Var3 = dz1Var;
                }
                return arrayList;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((u22) this.i).e.K2(new u8((w32) this.j, (byte) 22));
                return Unit.a;
            case 8:
                List list2 = (List) this.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                a42 a42Var = (a42) this.j;
                a42Var.c.I4(new o1(a42Var, list2, (byte) 17));
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                u0p u0pVar = (u0p) this.i;
                lwo lwoVar = u0pVar.c;
                lwo lwoVar2 = u0pVar.b;
                zvz zvzVar = ((y72) this.j).a;
                lwoVar.getClass();
                zvzVar.getClass();
                ke9 ke9VarV = oo3.v(new qdq(lwoVar, lwoVar2, zvzVar, lwoVar.b, lwoVar2.b), true);
                IntRange intRangeL = ixr.l(0, lwoVar.b);
                if ((intRangeL instanceof Collection) && ((Collection) intRangeL).isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it = intRangeL.iterator();
                    while (((oug) it).d) {
                        if (ke9VarV.a(((hug) it).nextInt()) != -1) {
                        }
                    }
                    z2 = false;
                }
                return new pdq(ke9VarV, z2);
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((fa) ((ftg) this.i).c).a();
                tfj.i(((ofy) ((ftg) this.i).d).a(), "AttemptApiEnvironmentChange", "Signed user out. Showing auth activity.", null, 12);
                ri1.a.e((String) this.j);
                tfj.i(((ofy) ((ftg) this.i).d).a(), "AttemptApiEnvironmentChange", u.j("API environment switched. Old: ", ri1.d, ", new: ", (String) this.j), null, 12);
                return Unit.a;
            case 11:
                AuthBottomSheetFragment authBottomSheetFragment = (AuthBottomSheetFragment) this.j;
                cqy cqyVar = (cqy) this.i;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (cqyVar instanceof aqy) {
                    wvh wvhVar = authBottomSheetFragment.c;
                    if (wvhVar == null) {
                        Intrinsics.l("mediaThirdPartyAuthHandler");
                        throw null;
                    }
                    gsk gskVar = (gsk) wvhVar.get();
                    if (gskVar != null) {
                        boolean z3 = ((aqy) cqyVar).a;
                        ry7 ry7Var = gskVar.c;
                        r7c r7cVar = (r7c) ((v2y) ry7Var.n).getValue();
                        AuthBottomSheetFragment authBottomSheetFragment2 = (AuthBottomSheetFragment) ry7Var.f;
                        Boolean boolValueOf = Boolean.valueOf(z3);
                        r7cVar.getClass();
                        r7c.b(authBottomSheetFragment2, ry7Var, r7c.b, r7c.a, boolValueOf);
                    }
                } else {
                    if (!Intrinsics.f(cqyVar, bqy.a)) {
                        k530.a();
                        return null;
                    }
                    x1f x1fVar = authBottomSheetFragment.b;
                    if (x1fVar == null) {
                        Intrinsics.l("googleSignInManager");
                        throw null;
                    }
                    yj yjVar = authBottomSheetFragment.h;
                    if (yjVar == null) {
                        Intrinsics.l("googleAuthActivityResultLauncher");
                        throw null;
                    }
                    Object value2 = x1fVar.b.getValue();
                    value2.getClass();
                    q1f q1fVar = (q1f) value2;
                    Context applicationContext = q1fVar.getApplicationContext();
                    int iD = q1fVar.d();
                    int i2 = iD - 1;
                    if (iD == 0) {
                        throw null;
                    }
                    if (i2 == 2) {
                        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) q1fVar.getApiOptions();
                        wp30.a.j("getFallbackSignInIntent()", new Object[0]);
                        intentA = wp30.a(applicationContext, googleSignInOptions);
                        intentA.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
                    } else if (i2 != 3) {
                        GoogleSignInOptions googleSignInOptions2 = (GoogleSignInOptions) q1fVar.getApiOptions();
                        wp30.a.j("getNoImplementationSignInIntent()", new Object[0]);
                        intentA = wp30.a(applicationContext, googleSignInOptions2);
                        intentA.setAction("com.google.android.gms.auth.NO_IMPL");
                    } else {
                        intentA = wp30.a(applicationContext, (GoogleSignInOptions) q1fVar.getApiOptions());
                    }
                    yjVar.a(intentA, null);
                }
                return Unit.a;
            case 12:
                rm2 rm2Var = (rm2) this.i;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                pk2 pk2Var = (pk2) this.j;
                rm2Var.getClass();
                pk2Var.B6(new we2(rm2Var));
                return Unit.a;
            case 13:
                Object obj5 = this.i;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v23 v23Var = (v23) this.j;
                int i3 = v23.H;
                MenuItem menuItemFindItem = v23Var.M().getMenu().findItem(R.id.navigation_record);
                boolean zIsRecording = ((eez) obj5).isRecording();
                xvh xvhVar = v23Var.E;
                if (zIsRecording) {
                    menuItemFindItem.setIcon((ylj) xvhVar.getValue());
                    ((ylj) xvhVar.getValue()).start();
                } else {
                    ((ylj) xvhVar.getValue()).stop();
                    Resources resources = v23Var.getResources();
                    ThreadLocal threadLocal = gbt.a;
                    menuItemFindItem.setIcon(resources.getDrawable(R.drawable.ic_denali_location, null));
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((fqw) this.j).h(Intrinsics.f((Boolean) this.i, Boolean.TRUE) ? 64.0f : 0.0f);
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    return w7.b("observation", (Uri) this.j, (Context) ((mq50) this.i).c, "observations");
                } catch (IOException e) {
                    y.b("CameraFileManager", "Error creating file", e);
                    return null;
                }
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                File file = (File) ((v2y) ((mq50) this.i).e).getValue();
                if (file == null) {
                    return null;
                }
                File file2 = new File(file, (String) this.j);
                if (file2.exists()) {
                    return file2;
                }
                return null;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((uhl) this.i).setValue(((vfn) this.j).b);
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                ArrayList arrayListY = rr4.y(obj);
                ArrayList<mkl> arrayList2 = (ArrayList) this.i;
                vie vieVar2 = (vie) this.j;
                for (mkl mklVar : arrayList2) {
                    arrayListY.add(new fk4(mklVar.a, vieVar2.b(mklVar.c) / 0.001d));
                }
                Iterator it2 = arrayListY.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        double d = ((fk4) next).b;
                        do {
                            Object next2 = it2.next();
                            double d2 = ((fk4) next2).b;
                            if (Double.compare(d, d2) > 0) {
                                next = next2;
                                d = d2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                fk4 fk4Var = (fk4) next;
                if (fk4Var != null) {
                    return new s30(fk4Var.a);
                }
                return null;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list3 = (List) this.i;
                jo4 jo4Var = (jo4) this.j;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj6 : list3) {
                    Uri uri = (Uri) obj6;
                    z340 z340Var = jo4Var.a;
                    uri.getClass();
                    ContentResolver contentResolverV = z340Var.v();
                    String type = contentResolverV != null ? contentResolverV.getType(uri) : null;
                    if (type == null) {
                        io4Var = io4.Unsupported;
                    } else if (c.t(type, "video/", false)) {
                        io4Var = io4.Video;
                    } else {
                        io4Var = c.t(type, "image/", false) ? io4.Image : io4.Unsupported;
                    }
                    Object arrayList3 = linkedHashMap.get(io4Var);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(io4Var, arrayList3);
                    }
                    ((List) arrayList3).add(obj6);
                }
                List list4 = (List) linkedHashMap.get(io4.Image);
                if (list4 == null) {
                    list4 = y9a.b;
                }
                List list5 = (List) linkedHashMap.get(io4.Video);
                if (list5 == null) {
                    list5 = y9a.b;
                }
                List list6 = (List) linkedHashMap.get(io4.Unsupported);
                if (list6 == null) {
                    list6 = y9a.b;
                }
                return new mp20(list4, list5, list6);
            case 20:
                Object obj7 = this.i;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lv4 lv4Var = (lv4) obj7;
                if (lv4Var == null || !((lv4Var instanceof gv4) || (lv4Var instanceof cv4) || (lv4Var instanceof fv4) || (lv4Var instanceof hv4) || (lv4Var instanceof bv4) || (lv4Var instanceof dv4) || (lv4Var instanceof iv4) || (lv4Var instanceof av4) || (lv4Var instanceof ev4) || (lv4Var instanceof kv4) || (lv4Var instanceof jv4))) {
                    k530.a();
                    return null;
                }
                ((CollabListDecisionDrawerFragment) this.j).T();
                return Unit.a;
            case 21:
                m45 m45Var = (m45) this.j;
                re6 re6Var = (re6) m45Var.d;
                ox50 ox50Var = (ox50) m45Var.c;
                lv4 lv4Var2 = (lv4) this.i;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (lv4Var2 instanceof hv4) {
                    hv4 hv4Var = (hv4) lv4Var2;
                    re6Var.u.a(hv4Var.a, hv4Var.b);
                } else if (lv4Var2 instanceof dv4) {
                    lf10 lf10Var = (lf10) m45Var.g;
                    dv4 dv4Var = (dv4) lv4Var2;
                    PrivacyPreferenceChooserConfiguration.List list7 = new PrivacyPreferenceChooserConfiguration.List(new PrivacyPreferenceType.List(dv4Var.b), dv4Var.c, Long.valueOf(dv4Var.a), t7r.Save, dv4Var.d);
                    q qVarRequireActivity = lf10Var.a.requireActivity();
                    qVarRequireActivity.getClass();
                    y yVar = lf10Var.c;
                    yVar.getClass();
                    if (!qVarRequireActivity.isFinishing() && !qVarRequireActivity.isDestroyed() && yVar.F("PrivacyPreferenceChooserBottomSheetFragment") == null) {
                        a aVar = new a(yVar);
                        PrivacyPreferenceChooserBottomSheetFragment.w.getClass();
                        aVar.j(0, us5.i(list7), "PrivacyPreferenceChooserBottomSheetFragment", 1);
                        aVar.h(true, true);
                    }
                } else if (lv4Var2 instanceof cv4) {
                    cv4 cv4Var = (cv4) lv4Var2;
                    ((xh) m45Var.f).I(new t9r(cv4Var.a, cv4Var.b));
                } else if (lv4Var2 instanceof gv4) {
                    ((xh) m45Var.e).I(new l220(((gv4) lv4Var2).a));
                } else if (lv4Var2 instanceof bv4) {
                    bv4 bv4Var = (bv4) lv4Var2;
                    long j = bv4Var.a;
                    mb20 mb20Var = bv4Var.b;
                    ((z13) ox50Var.c).D(j, mb20Var != null ? mb20Var : null);
                } else if (lv4Var2 instanceof fv4) {
                    z13 z13Var = (z13) ox50Var.c;
                    y supportFragmentManager = z13Var.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    if (!z13Var.isFinishing() && !z13Var.isDestroyed() && supportFragmentManager.F("CollaboratorsDrawerFragment") == null) {
                        a aVar2 = new a(supportFragmentManager);
                        int i4 = CollaboratorsDrawerFragment.v;
                        aVar2.j(0, fos.J(pw4.ViewCollaborators), "CollaboratorsDrawerFragment", 1);
                        aVar2.h(true, true);
                    }
                } else if (lv4Var2 instanceof iv4) {
                    ((us00) m45Var.h).a(((iv4) lv4Var2).a);
                } else if (lv4Var2 instanceof ev4) {
                    ((xh) m45Var.i).I(((ev4) lv4Var2).a);
                } else if (lv4Var2 instanceof av4) {
                    av4 av4Var = (av4) lv4Var2;
                    ln1.f0(a930.G(re6Var), null, null, new ee6(re6Var, av4Var.a, av4Var.b, av4Var.c, null), 3);
                } else if (Intrinsics.f(lv4Var2, jv4.a)) {
                    z13 z13Var2 = (z13) ox50Var.c;
                    y supportFragmentManager2 = z13Var2.getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    if (!z13Var2.isFinishing() && !z13Var2.isDestroyed() && supportFragmentManager2.F("TransferDrawerFragment") == null) {
                        a aVar3 = new a(supportFragmentManager2);
                        int i5 = CollaboratorsDrawerFragment.v;
                        aVar3.j(0, fos.J(pw4.TransferOwnership), "TransferDrawerFragment", 1);
                        aVar3.h(true, true);
                    }
                } else {
                    if (!(lv4Var2 instanceof kv4)) {
                        k530.a();
                        return null;
                    }
                    ((bw4) m45Var.b).M6(((kv4) lv4Var2).a);
                }
                return Unit.a;
            case 22:
                Object obj8 = this.i;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lv4 lv4Var3 = (lv4) obj8;
                if (Intrinsics.f(lv4Var3, jv4.a) || (lv4Var3 instanceof av4)) {
                    ((CollaboratorsDrawerFragment) this.j).T();
                }
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap((Bitmap) this.i, 1080, 1920, true);
                bitmapCreateScaledBitmap.getClass();
                Canvas canvas = new Canvas(bitmapCreateScaledBitmap);
                canvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, (Paint) null);
                Bitmap bitmap = (Bitmap) this.j;
                float width = 1080.0f / bitmap.getWidth();
                int width2 = (int) (bitmap.getWidth() * width);
                int height = (int) (bitmap.getHeight() * width);
                canvas.drawBitmap(Bitmap.createScaledBitmap(bitmap, width2, height, true), 0.0f, 1920 - height, (Paint) null);
                return bitmapCreateScaledBitmap;
            case 24:
                Object obj9 = this.i;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((xi9) obj9).a((CommunityActivity) this.j);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                CommunityFeedPagesFragment communityFeedPagesFragment = (CommunityFeedPagesFragment) this.i;
                s2l s2lVar = CommunityFeedPagesFragment.B;
                Object value3 = communityFeedPagesFragment.b0().f.getValue();
                value3.getClass();
                ViewPager2 viewPager2 = (ViewPager2) value3;
                CommunityTab communityTab = (CommunityTab) communityFeedPagesFragment.o.getValue();
                if (communityTab != null) {
                    Iterator it3 = ((List) this.j).iterator();
                    int i6 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i6 = -1;
                        } else if (!Intrinsics.f((CommunityTab) it3.next(), communityTab)) {
                            i6++;
                        }
                    }
                    if (i6 != -1) {
                        i = i6;
                    }
                }
                viewPager2.setCurrentItem(i);
                communityFeedPagesFragment.p = true;
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hyo hyoVar = (hyo) this.i;
                n75 n75Var = (n75) this.j;
                AtomicBoolean atomicBoolean = n75Var.k;
                AtomicBoolean atomicBoolean2 = n75Var.l;
                y.h("CommunityFeedPagingExceptionLogger", "logException: " + hyoVar + ", userHasRefreshedFeed: " + atomicBoolean + ", userHasChangedFeedLocation: " + atomicBoolean2);
                FirebaseCrashlytics firebaseCrashlytics = n75Var.i;
                firebaseCrashlytics.setCustomKey("PagedGroupItemUserDidManuallyRefresh", atomicBoolean.get());
                firebaseCrashlytics.setCustomKey("PagedGroupItemUserDidChangeFeedLocation", atomicBoolean2.get());
                super/*skd*/.A(hyoVar);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Object obj10 = this.i;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ybb) this.j).invoke((yu5) obj10);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Object obj11 = this.i;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((d610) obj11).a((ConnectPermissionPromptFragment) this.j);
                return Unit.a;
            default:
                Boolean bool = (Boolean) this.i;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue3 = bool.booleanValue();
                final com.qazaqtour.invalid.localmunity.connections.integrations.permission.a aVar4 = (com.qazaqtour.invalid.localmunity.connections.integrations.permission.a) this.j;
                b6x b6xVar = aVar4.d;
                if (zBooleanValue3) {
                    final byte b = i == true ? (byte) 1 : (byte) 0;
                    b6xVar.I4(new Function1() { // from class: nw5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj12) {
                            byte b2 = b;
                            com.qazaqtour.invalid.localmunity.connections.integrations.permission.a aVar5 = aVar4;
                            switch (b2) {
                                case 0:
                                    pw5 pw5Var = aVar5.f;
                                    ow5 ow5Var = (ow5) aVar5.d.d.b.getValue();
                                    pw5Var.getClass();
                                    ow5Var.getClass();
                                    return ow5.c(ow5Var, a0t.e, null, 2);
                                default:
                                    pw5 pw5Var2 = aVar5.f;
                                    ow5 ow5Var2 = (ow5) aVar5.d.d.b.getValue();
                                    pw5Var2.getClass();
                                    ow5Var2.getClass();
                                    return ow5.c(ow5Var2, e0t.f, null, 2);
                            }
                        }
                    });
                } else {
                    final byte b2 = z ? (byte) 1 : (byte) 0;
                    b6xVar.I4(new Function1() { // from class: nw5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj12) {
                            byte b3 = b2;
                            com.qazaqtour.invalid.localmunity.connections.integrations.permission.a aVar5 = aVar4;
                            switch (b3) {
                                case 0:
                                    pw5 pw5Var = aVar5.f;
                                    ow5 ow5Var = (ow5) aVar5.d.d.b.getValue();
                                    pw5Var.getClass();
                                    ow5Var.getClass();
                                    return ow5.c(ow5Var, a0t.e, null, 2);
                                default:
                                    pw5 pw5Var2 = aVar5.f;
                                    ow5 ow5Var2 = (ow5) aVar5.d.d.b.getValue();
                                    pw5Var2.getClass();
                                    ow5Var2.getClass();
                                    return ow5.c(ow5Var2, e0t.f, null, 2);
                            }
                        }
                    });
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl(Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
