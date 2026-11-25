package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.location.Location;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.feed.models.a;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.alltrails.ui.navigator.overflowmenu.settings.units.UnitsFragment;
import com.alltrails.alltrails.ui.photo.UserPhotoFragment;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.alltrails.ui.user.profile.photo.UserProfilePhotoFragment;
import com.alltrails.model.rpc.response.BaseResponse;
import com.alltrails.model.rpc.response.ProfilePhotoCollectionResponse;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.location.ActivityRecognition;
import com.mapbox.geojson.Point;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tc00 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tc00(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b;
        char c;
        String strValueOf;
        String strValueOf2;
        byte b2;
        yt00 wt00Var;
        wt00 wt00Var2;
        yt00 yt00Var;
        ue5 ue5Var;
        Object value;
        f020 f020VarC;
        Object fctVar;
        byte b3 = this.b;
        byte b4 = 2;
        byte b5 = 3;
        lt10 lt10Var = null;
        boolean z = false;
        final byte b6 = 1;
        Object obj2 = this.c;
        switch (b3) {
            case 0:
                IOException iOException = (IOException) obj;
                iOException.getClass();
                tfj.k(((ofy) ((f2w) obj2).e).a(), "TrailPageTrackingRepository", "Error writing trail view count map to Datastore", iOException, null, null, 24);
                return Unit.a;
            case 1:
                je00 je00Var = (je00) obj2;
                lvw lvwVar = (lvw) obj;
                fe00 fe00Var = je00Var.n;
                oe00 oe00Var = fe00Var.a;
                oe00Var.getClass();
                byte b7 = 12;
                List list = (List) new vf3(new o6s(oe00Var, b7), b4).e(null);
                if (list == null || list.isEmpty()) {
                    ke00.c(lvwVar, 0);
                } else {
                    ke00.c(lvwVar, list.size());
                    kvw kvwVar = lvwVar.d;
                    Iterator it = list.iterator();
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (it.hasNext()) {
                        pd00 pd00Var = (pd00) it.next();
                        de00 de00Var = je00Var.o.a;
                        hyx hyxVar = je00Var.m;
                        gzx gzxVar = je00Var.q;
                        if (pd00Var.isMarkedForDeletion() || pd00Var.getUploadAttemptCount() < 6) {
                            if (!pd00Var.isMarkedForDeletion()) {
                                if (pd00Var.getRemoteId() == 0) {
                                    if (pd00Var.getLocalPath() == null) {
                                        jq6.n0(fe00Var.a(pd00Var.getLocalId()));
                                        tfj.k(kvwVar, ke00.a, "photo has no local path, invalid state", null, null, null, 28);
                                    } else {
                                        yd00 yd00Var = (yd00) khg.x0(de00Var.a.b.P().a, true, false, new f9s(pd00Var.getLocalId(), (byte) 19));
                                        Long lValueOf = yd00Var != null ? Long.valueOf(yd00Var.a) : null;
                                        if (lValueOf == null) {
                                            lValueOf = 0L;
                                        }
                                        Long l = lValueOf;
                                        oe00Var.getClass();
                                        qin qinVar = new qin(new vf3(new tr8(oe00Var, pd00Var, l, true, (byte) 3), (byte) 2), new ge00(je00Var, lvwVar), (byte) 1);
                                        pd00 pd00Var2 = pd00.NONE;
                                        pd00 pd00Var3 = (pd00) qinVar.e(pd00Var2);
                                        if (pd00Var3 == pd00Var2) {
                                            pd00Var.setUploadAttemptCount(pd00Var.getUploadAttemptCount() + 1);
                                            String str = ke00.a;
                                            StringBuilder sbN = yjx.n(pd00Var.getLocalId(), "Failed uploading trail photo ", " - ", pd00Var.getUploadAttemptCount());
                                            sbN.append(" attempts");
                                            tfj.h(kvwVar, str, sbN.toString(), null, null, null, 28);
                                            de00Var.getClass();
                                            jq6.n0(de00Var.c(pd00Var, true));
                                            i3++;
                                            b = 12;
                                        } else {
                                            it = it;
                                            pd00Var3.getClass();
                                            String str2 = ke00.a;
                                            long localId = pd00Var3.getLocalId();
                                            long remoteId = pd00Var3.getRemoteId();
                                            StringBuilder sbP = fbu.p(localId, "Uploaded trail ", " - remote id ");
                                            sbP.append(remoteId);
                                            b = 12;
                                            tfj.b(kvwVar, str2, sbP.toString(), null, 12);
                                            i4++;
                                        }
                                    }
                                    b2 = 1;
                                } else {
                                    it = it;
                                    b = 12;
                                    c = 2;
                                    if (pd00Var.getLocation() == null || pd00Var.getLocation().getLat() == 0.0d || pd00Var.getLocation().getLng() == 0.0d) {
                                        strValueOf = null;
                                        strValueOf2 = null;
                                    } else {
                                        strValueOf = String.valueOf(pd00Var.getLocation().getLat());
                                        strValueOf2 = String.valueOf(pd00Var.getLocation().getLng());
                                    }
                                    b2 = 1;
                                    BaseResponse baseResponse = (BaseResponse) new qin(((iyx) hyxVar).d(pd00Var.getRemoteId(), pd00Var.getTitle(), strValueOf, strValueOf2).E(tvu.b), new he00(je00Var, b2), (byte) 1).e(null);
                                    if (baseResponse == null) {
                                        tfj.k(kvwVar, ke00.a, "Error updating trail photo", new RuntimeException(d6e.j(pd00Var.getRemoteId(), "Error updating trail photo ", " - No response")), null, null, 24);
                                    } else if (cn3.Y(baseResponse)) {
                                        s0y s0yVarY = s9j.y(baseResponse, gzxVar);
                                        Iterator it2 = gzx.b(baseResponse.getErrors()).iterator();
                                        while (it2.hasNext()) {
                                            je00Var.B((String) it2.next());
                                        }
                                        tfj.k(kvwVar, ke00.a, rr4.l("Error updating trail photo: ", s0yVarY != null ? s0yVarY.a() : null), new RuntimeException(rr4.l("Error updating trail photo: ", s0yVarY != null ? s0yVarY.a() : null)), null, null, 24);
                                    } else {
                                        i4++;
                                    }
                                    i3++;
                                }
                                it = it;
                                b7 = b;
                                b6 = b2;
                            } else if (pd00Var.getRemoteId() == 0) {
                                jq6.n0(fe00Var.a(pd00Var.getLocalId()));
                                i2++;
                                it = it;
                                b2 = b6;
                                b = 12;
                            } else {
                                qgn qgnVarA = ((iyx) hyxVar).a(pd00Var.getRemoteId());
                                he00 he00Var = new he00(je00Var, false ? (byte) 1 : (byte) 0);
                                qgnVarA.getClass();
                                BaseResponse baseResponse2 = (BaseResponse) new qin(qgnVarA, he00Var, (byte) 1).e(null);
                                if (baseResponse2 != null && !cn3.Y(baseResponse2)) {
                                    jq6.n0(fe00Var.a(pd00Var.getLocalId()));
                                } else if (baseResponse2 != null) {
                                    s0y s0yVarY2 = s9j.y(baseResponse2, gzxVar);
                                    Iterator it3 = gzx.b(baseResponse2.getErrors()).iterator();
                                    while (it3.hasNext()) {
                                        je00Var.B((String) it3.next());
                                    }
                                    if (s0yVarY2 instanceof g0y) {
                                        String str3 = ke00.a;
                                        StringBuilder sbS = rr4.s(pd00Var.getRemoteId(), "Unable to delete trail photo ", " - ", ((g0y) s0yVarY2).c);
                                        sbS.append(" - Cleaning up local copy");
                                        tfj.b(kvwVar, str3, sbS.toString(), null, 12);
                                        jq6.n0(fe00Var.a(pd00Var.getLocalId()));
                                    } else {
                                        tfj.k(kvwVar, ke00.a, "Unable to delete trail photo", new RuntimeException(cy3.i(pd00Var.getRemoteId(), "Unable to delete trail photo ", " - ", s0yVarY2 != null ? s0yVarY2.a() : null)), null, null, 24);
                                    }
                                } else {
                                    tfj.k(kvwVar, ke00.a, "Unable to delete trail photo", new RuntimeException(d6e.j(pd00Var.getRemoteId(), "Unable to delete trail photo ", " - No response")), null, null, 24);
                                }
                                i2++;
                                b = 12;
                                b2 = 1;
                            }
                            i3++;
                            b = 12;
                            b2 = 1;
                        } else {
                            i++;
                            it = it;
                            b2 = b6;
                            b = b7;
                        }
                        c = 2;
                        it = it;
                        b7 = b;
                        b6 = b2;
                    }
                    lvwVar.g(Integer.valueOf(i4), "trail_photo_photos_uploaded");
                    lvwVar.g(Integer.valueOf(i2), "trail_photo_photos_deleted");
                    lvwVar.g(Integer.valueOf(i3), "trail_photo_photos_failed");
                    lvwVar.g(Integer.valueOf(i), "trail_photo_photos_skipped");
                }
                return null;
            case 2:
                mm00 mm00Var = (mm00) obj2;
                Location location = (Location) obj;
                location.getClass();
                mm00Var.f = Point.fromLngLat(location.getLongitude(), location.getLatitude());
                mm00Var.d();
                return Unit.a;
            case 3:
                return new tp00((pp00) obj2, (byte) 0);
            case 4:
                mz00 mz00Var = (mz00) obj2;
                pu00 pu00Var = (pu00) obj;
                pu00Var.getClass();
                if (!mz00Var.equals(iz00.a)) {
                    if (mz00Var instanceof jz00) {
                        wt00Var2 = new wt00(x9j.d0(((jz00) mz00Var).b));
                    } else if (mz00Var instanceof kz00) {
                        wt00Var2 = new wt00(x9j.d0(((kz00) mz00Var).b));
                    } else {
                        if (!mz00Var.equals(lz00.a) && !mz00Var.equals(hz00.a) && !mz00Var.equals(gz00.a)) {
                            k530.a();
                            return null;
                        }
                        wt00Var = new wt00(new bpy(R.string.trip_assistant_result_error_description));
                    }
                    yt00Var = wt00Var2;
                    return pu00.a(pu00Var, null, null, null, null, null, null, null, yt00Var, ModuleDescriptor.MODULE_VERSION);
                }
                wt00Var = xt00.a;
                yt00Var = wt00Var;
                return pu00.a(pu00Var, null, null, null, null, null, null, null, yt00Var, ModuleDescriptor.MODULE_VERSION);
            case 5:
                ((cih) obj).getClass();
                kmd.a((kmd) obj2);
                return Unit.a;
            case 6:
                uz00 uz00Var = (uz00) obj2;
                rn4 rn4Var = (rn4) obj;
                rn4Var.getClass();
                rn4.a(rn4Var, "first", uz00Var.a.getDescriptor());
                rn4.a(rn4Var, "second", uz00Var.b.getDescriptor());
                rn4.a(rn4Var, "third", uz00Var.c.getDescriptor());
                return Unit.a;
            case 7:
                exx exxVar = (exx) obj2;
                guh guhVar = (guh) obj;
                guhVar.getClass();
                if (((Number) exxVar.a.e()).floatValue() == 0.0f) {
                    exxVar.b.h(szr.k(guhVar, true).d);
                }
                return Unit.a;
            case 8:
                HashMap map = (HashMap) obj2;
                Pair pair = (Pair) obj;
                if (((Number) pair.b).intValue() == 1 && (ue5Var = (ue5) map.get(pair.c)) != null) {
                    ue5Var.a();
                }
                return Unit.a;
            case 9:
                ((y4o) obj).getClass();
                ((UnitsFragment) obj2).getParentFragmentManager().X();
                return Unit.a;
            case 10:
                ((ac10) obj2).i.g(new y4o());
                return Unit.a;
            case 11:
                i1k i1kVar = (i1k) obj;
                i1kVar.getClass();
                return new de5(new qoi((j1k) ((c9j) obj2).c, i1kVar, b5), (byte) 1);
            case 12:
                PrivacyPreferenceType privacyPreferenceType = (PrivacyPreferenceType) obj2;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM UserDefaultPrivacyLevel WHERE privacyPreferenceType = ?");
                try {
                    ufuVarI1.I(1, v7r.a(privacyPreferenceType));
                    int iG = syi.G(ufuVarI1, lt10.PRIVACY_PREFERENCE_TYPE_KEY_NAME);
                    int iG2 = syi.G(ufuVarI1, lt10.PRIVACY_PREFERENCE_LEVEL_KEY_NAME);
                    if (ufuVarI1.g1()) {
                        lt10Var = new lt10(v7r.b(ufuVarI1.Q0(iG)), l7r.b(ufuVarI1.Q0(iG2)));
                        break;
                    }
                    return lt10Var;
                } finally {
                    ufuVarI1.close();
                }
            case 13:
                PrivacyPreferenceType.WaypointsDefault waypointsDefault = (PrivacyPreferenceType.WaypointsDefault) obj2;
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("DELETE FROM UserDefaultPrivacyLevel WHERE privacyPreferenceType = ?");
                try {
                    ufuVarI2.I(1, v7r.a(waypointsDefault));
                    ufuVarI2.g1();
                    return Unit.a;
                } finally {
                    ufuVarI2.close();
                }
            case 14:
                ker kerVar = (ker) obj2;
                Integer num = (Integer) obj;
                kmu kmuVar = UserDetailsFragment.z;
                ConstraintLayout constraintLayout = kerVar.o.b;
                num.getClass();
                constraintLayout.setVisibility(num.intValue());
                kerVar.d.setVisibility(num.intValue());
                return Unit.a;
            case 15:
                jx10 jx10Var = (jx10) obj2;
                File file = (File) obj;
                file.getClass();
                jx10Var.C6();
                if (jx10Var.A.isConnected()) {
                    z420 z420Var = jx10Var.h;
                    z420Var.getClass();
                    vnh vnhVarD0 = ln1.D0(new vf3(new kty((Object) z420Var, (Object) file, (byte) 9), b4).E(jx10Var.q).w(jx10Var.r), "UserDetailsViewModel", null, null, new zd00(jx10Var, file, (byte) 24), 6);
                    al5 al5Var = jx10Var.G;
                    al5Var.getClass();
                    al5Var.a(vnhVarD0);
                }
                return Unit.a;
            case 16:
                ay10 ay10Var = (ay10) obj2;
                long jLongValue = ((Long) obj).longValue();
                a aVar = ay10Var.i;
                mnc mncVar = ay10Var.f;
                if (aVar != null) {
                    mncVar.i.b(new pc0(Long.valueOf(ay10Var.e.h), ay10Var.h, aVar, mncVar.p, of0.User, true));
                }
                ((b55) mncVar.c.a).a.D(jLongValue, null);
                return Unit.a;
            case 17:
                zhl zhlVar = (zhl) obj2;
                di9 di9Var = (di9) obj;
                di9Var.getClass();
                if (di9Var == di9.DismissedToStart) {
                    zhlVar.q0(Boolean.FALSE);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 18:
                b020 b020Var = (b020) obj2;
                Object obj3 = ((gct) obj).b;
                if (!(obj3 instanceof fct)) {
                    n1j n1jVar = (n1j) obj3;
                    e6x e6xVar = b020Var.r;
                    do {
                        value = e6xVar.getValue();
                        f020 f020Var = (f020) value;
                        e020 e020VarE6 = b020.E6(f020Var);
                        f020VarC = f020Var;
                        if (e020VarE6 != null) {
                            f020VarC = e020.c(e020VarE6, null, null, null, b020Var.P6(n1jVar.b, e020VarE6.d), null, false, null, false, null, false, 4079);
                        }
                    } while (!e6xVar.k(value, f020VarC));
                }
                b020Var.Q6();
                b020Var.S6();
                b020Var.R6();
                return Unit.a;
            case 19:
                a420 a420Var = (a420) obj2;
                laz lazVar = (laz) obj;
                lazVar.getClass();
                PendingIntent pendingIntent = a420Var.f;
                Context context = a420Var.a;
                if (pendingIntent != null) {
                    if (a420Var.a()) {
                        ActivityRecognition.getClient(context).removeActivityUpdates(pendingIntent).addOnFailureListener(new y320(lazVar, (byte) 0));
                    }
                    a420Var.f = null;
                }
                qc2 qc2Var = a420Var.e;
                if (qc2Var != null) {
                    try {
                        ect ectVar = gct.c;
                        context.unregisterReceiver(qc2Var);
                        fctVar = Unit.a;
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    Throwable thB = gct.b(fctVar);
                    if (thB != null) {
                        tfj.h(lazVar.d, "UserMotionMonitorImpl", "Failed to unregister broadcast receiver for user motion monitoring", thB, null, null, 24);
                    }
                    a420Var.e = null;
                    break;
                }
                a420Var.i = null;
                a420Var.j = null;
                y1x y1xVar = a420Var.l;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                return Unit.a;
            case 20:
                UserPhotoFragment userPhotoFragment = (UserPhotoFragment) obj2;
                ComponentName componentName = (ComponentName) obj;
                userPhotoFragment.y.b(new lyv(null, Boolean.valueOf(userPhotoFragment.n == userPhotoFragment.x.k.p()), String.valueOf(userPhotoFragment.n), componentName.getPackageName() != null ? componentName.getPackageName() : "", "", null, null, null, ys0.Profile));
                return Unit.a;
            case 21:
                UserProfilePhotoFragment userProfilePhotoFragment = (UserProfilePhotoFragment) obj2;
                u4u u4uVar = UserProfilePhotoFragment.k;
                if (((e1p) obj) instanceof d1p) {
                    userProfilePhotoFragment.c0();
                } else {
                    userProfilePhotoFragment.a0().s.setLayoutManager(new LinearLayoutManager(userProfilePhotoFragment.requireContext()));
                }
                return Unit.a;
            case 22:
                ((Boolean) obj).getClass();
                dl20 dl20Var = ((s420) obj2).c;
                dl20Var.getClass();
                qxa qxaVar = dl20Var.c;
                r420 r420Var = r420.a;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(r420Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) r420Var, (Continuation) (false ? 1 : 0), (byte) 29), 3);
                return Unit.a;
            case 23:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                return cn3.E(th2, ((z420) obj2).v, ProfilePhotoCollectionResponse.class);
            case 24:
                d620 d620Var = (d620) obj2;
                bih bihVar = (bih) obj;
                bihVar.getClass();
                bqj bqjVarB = x9j.B(d620Var);
                LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(bqjVarB.j));
                for (Map.Entry entry : (cqj) bqjVarB.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put("emb.user_session_part_index", String.valueOf(d620Var.f));
                linkedHashMap2.put("emb.user_session_last_activity_ts", String.valueOf(d620Var.g));
                bihVar.U0("embrace.user_session", linkedHashMap2);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                final hb hbVar = (hb) obj2;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                final byte b8 = false ? (byte) 1 : (byte) 0;
                m0i.e(m0iVar, null, null, new gh5(true, 776259457, new y3e() { // from class: x720
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        byte b9 = b8;
                        hb hbVar2 = hbVar;
                        exh exhVar = (exh) obj4;
                        rk5 rk5Var = (rk5) obj5;
                        int iIntValue = ((Integer) obj6).intValue();
                        switch (b9) {
                            case 0:
                                exhVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    mcj.b(hbVar2.c, 5, riy.Size400, null, wceVar, 384, 8);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                exhVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    mcj.d(hbVar2.b, wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                m0i.e(m0iVar, null, null, new gh5(true, -1227086920, new y3e() { // from class: x720
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        byte b9 = b6;
                        hb hbVar2 = hbVar;
                        exh exhVar = (exh) obj4;
                        rk5 rk5Var = (rk5) obj5;
                        int iIntValue = ((Integer) obj6).intValue();
                        switch (b9) {
                            case 0:
                                exhVar.getClass();
                                wce wceVar = (wce) rk5Var;
                                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    mcj.b(hbVar2.c, 5, riy.Size400, null, wceVar, 384, 8);
                                } else {
                                    wceVar.w0();
                                }
                                break;
                            default:
                                exhVar.getClass();
                                wce wceVar2 = (wce) rk5Var;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    mcj.d(hbVar2.b, wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), 3);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cow cowVar = (cow) obj2;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                long j = cowVar.b;
                long j2 = cowVar.c + j;
                g4a g4aVar = g4a.c;
                String lowerCase = cowVar.a.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Map mapU = chj.U(sjk.e(new Pair("smoothness.outcome", lowerCase), new Pair("smoothness.frame_count", String.valueOf(cowVar.d)), new Pair("smoothness.normalized_dropped_frames", String.valueOf(cowVar.e)), new Pair("smoothness.idle_threshold_ms", String.valueOf(cowVar.f)), new Pair("smoothness.held_idle_threshold_ms", String.valueOf(cowVar.g)), new Pair("smoothness.jank_heuristic_multiplier", String.valueOf(cowVar.h)), new Pair("smoothness.frame_trace", cowVar.i)));
                ajv ajvVar = g4aVar.b;
                if (ajvVar != ajv.DEFAULT) {
                    mapU = sjk.i(mapU, new Pair("emb.private.send_mode", ajvVar.name()));
                }
                zti.K(ufyVar, "smoothness", j, j2, null, null, g4aVar, mapU, null, 600);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                nxu nxuVar = (nxu) obj2;
                ufy ufyVar2 = (ufy) obj;
                ufyVar2.getClass();
                long j3 = nxuVar.a;
                long j4 = nxuVar.e + j3;
                f4a f4aVar = f4a.c;
                String str4 = nxuVar.f;
                String lowerCase2 = nxuVar.g.name().toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                long j5 = nxuVar.b;
                long j6 = nxuVar.c;
                long j7 = nxuVar.d;
                long j8 = nxuVar.h;
                long j9 = nxuVar.i;
                long j10 = nxuVar.j;
                str4.getClass();
                Map mapE = sjk.e(new Pair("view.name", str4), new Pair("screen_load.outcome", lowerCase2), new Pair("screen_load.nav_start_delay_ms", String.valueOf(j5)), new Pair("screen_load.nav_duration_ms", String.valueOf(j6)), new Pair("screen_load.first_frame_duration_ms", String.valueOf(j7)), new Pair("screen_load.idle_threshold_ms", String.valueOf(j8)), new Pair("screen_load.timeout_ms", String.valueOf(j9)), new Pair("screen_load.nav_timeout_ms", String.valueOf(j10)));
                ajv ajvVar2 = f4aVar.b;
                if (ajvVar2 != ajv.DEFAULT) {
                    mapE = sjk.i(mapE, new Pair("emb.private.send_mode", ajvVar2.name()));
                }
                zti.K(ufyVar2, "screen-load", j3, j4, null, null, f4aVar, mapE, null, 600);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((nr20) obj2).V3(!((Boolean) obj).booleanValue());
                return Unit.a;
            default:
                ((lrq) obj).getClass();
                ((dfq) ((kif) obj2)).a(0);
                return Unit.a;
        }
    }
}
