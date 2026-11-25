package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.qazaqtour.ui.recordingdetail.splits.SplitsBottomSheetFragment;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.model.MapIdentifier;
import com.qazaqtour.shared.poi.ui.PoiSelectionSource$Navigator$DeepLink;
import com.mapbox.geojson.Point;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.http.content.CompressedFileType;
import io.ktor.server.http.content.PreCompressedKt;
import io.ktor.server.netty.cio.RequestBodyHandler;
import io.ktor.server.netty.http1.NettyHttp1ApplicationResponse;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wbl implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wbl(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final Object a(Object obj) {
        MapIdentifier mapIdentifier;
        TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) this.c;
        f0m f0mVar = (f0m) this.d;
        qlo qloVar = (qlo) this.e;
        Long l = (Long) this.f;
        wtz wtzVar = TrailDetailsFragment.A2;
        if (((Boolean) obj).booleanValue()) {
            q activity = trailDetailsFragment.getActivity();
            if (activity != null) {
                ((hz0) trailDetailsFragment.u0().c).b(new xzz(Long.valueOf(trailDetailsFragment.v0())));
                gn.f(activity, f0mVar, mm0.TrailDetails, qloVar, l, PoiSelectionSource$Navigator$DeepLink.TrailDetailsPage.b, true);
            }
        } else {
            ofy telemetry = trailDetailsFragment.getTelemetry();
            dvp dvpVar = new dvp("load_trail_succeeded", Boolean.FALSE);
            np1 np1Var = np1.NavigatorLoadTrailDetails;
            telemetry.m(dvpVar, np1Var);
            trailDetailsFragment.getTelemetry().c(np1Var);
            vnz vnzVar = (vnz) trailDetailsFragment.w0().m.b.getValue();
            ftg ftgVarU0 = trailDetailsFragment.u0();
            unz unzVar = vnzVar instanceof unz ? (unz) vnzVar : null;
            ln1.f0((to6) ftgVarU0.g, (io6) ftgVarU0.h, null, new q200((unzVar == null || (mapIdentifier = unzVar.a.c) == null) ? null : mapIdentifier.getMapRemoteId(), ftgVarU0, null), 2);
            trailDetailsFragment.U(trailDetailsFragment.getString(R.string.recorder_load_map_failure_title), trailDetailsFragment.getString(R.string.recorder_load_map_failure_text), null);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:200:0x0b47  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v135 */
    /* JADX WARN: Type inference failed for: r0v136 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [ilq] */
    /* JADX WARN: Type inference failed for: r15v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ?? r0;
        zm5 zm5Var;
        Object obj2;
        String strE;
        byte b = this.b;
        byte b2 = 8;
        byte b3 = 6;
        byte b4 = 4;
        int i = 0;
        byte b5 = 3;
        ?? r15 = 0;
        imperial = null;
        qb10[] imperial = null;
        r15 = 0;
        int i2 = 1;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                bls blsVar = (bls) obj6;
                bcl bclVar = (bcl) obj5;
                szu szuVar = (szu) obj4;
                gk gkVar = (gk) obj3;
                se1 se1Var = (se1) obj;
                float fFloatValue = ((Number) ((nqw) se1Var.e).getValue()).floatValue() - blsVar.b;
                if (!s7j.J(fFloatValue)) {
                    if (!s7j.J(fFloatValue - bclVar.d(szuVar, fFloatValue))) {
                        se1Var.a();
                        return Unit.a;
                    }
                    blsVar.b += fFloatValue;
                }
                if (((Boolean) gkVar.invoke(Float.valueOf(blsVar.b))).booleanValue()) {
                    se1Var.a();
                }
                return Unit.a;
            case 1:
                pll pllVar = (pll) obj5;
                Map map = (Map) obj3;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                qtg qtgVar = ((qll) obj6).j;
                int iO = d3j.O(qtgVar.i, ibo.NATIVE_CRASH, null, null, 6);
                pfy pfyVar = new pfy(null);
                pfyVar.a("emb.session_part_id", pllVar.b, true);
                pfyVar.a("emb.user_session_id", pllVar.c, true);
                for (Map.Entry entry : ((Map) obj4).entrySet()) {
                    pfyVar.a((String) entry.getKey(), (String) entry.getValue(), true);
                }
                pfyVar.a("emb.android.crash_number", String.valueOf(iO), false);
                String str = pllVar.e;
                if (str != null) {
                    t4a.d.getClass();
                    pfyVar.a(t4a.e, str, false);
                }
                Map map2 = pllVar.f;
                if (map2 != null && !map2.isEmpty()) {
                    t4a.d.getClass();
                    String str2 = t4a.f;
                    t7a t7aVar = qtgVar.g;
                    mgh mghVar = KTypeProjection.c;
                    fgh fghVarB = tos.b(String.class);
                    mghVar.getClass();
                    KTypeProjection kTypeProjectionA = mgh.a(fghVarB);
                    KTypeProjection kTypeProjectionA2 = mgh.a(tos.b(String.class));
                    uos uosVar = tos.a;
                    egh eghVarH0 = jq6.h0(uosVar.m(uosVar.b(Map.class), Arrays.asList(kTypeProjectionA, kTypeProjectionA2), false));
                    t7aVar.getClass();
                    pfyVar.a(str2, c7a.a.c(eghVarH0, map2), false);
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    pfyVar.a((String) entry2.getKey(), (String) entry2.getValue(), true);
                }
                zti.y(ufyVar, new qwu(pfyVar, (byte) 1), kfj.ERROR, "", Long.valueOf(pllVar.d), 8);
                return Unit.a;
            case 2:
                nml nmlVar = (nml) obj;
                nmlVar.getClass();
                ((zks) obj6).b = true;
                ((vml) obj5).a((enl) obj4, (Bundle) obj3, nmlVar, y9a.b);
                return Unit.a;
            case 3:
                erq erqVar = (erq) obj5;
                qt20 qt20Var = (qt20) obj4;
                ugm ugmVar = (ugm) obj3;
                eso esoVar = (eso) obj;
                esoVar.getClass();
                if (((iim) obj6) instanceof dim) {
                    int i3 = nmm.b[esoVar.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            Integer numG6 = erqVar.G6();
                            if (numG6 != null) {
                                int iIntValue = numG6.intValue() + 1;
                                int i4 = iz4.i(((jtq) erqVar.n.b.getValue()).a);
                                if (iIntValue > i4) {
                                    iIntValue = i4;
                                }
                                r15 = (ilq) ((jtq) erqVar.m.getValue()).a.get(iIntValue);
                            }
                        } else if (i3 == 3) {
                            r0 = (ilq) CollectionsKt.firstOrNull(((jtq) erqVar.m.getValue()).a);
                        } else {
                            if (i3 != 4) {
                                k530.a();
                                return null;
                            }
                            r0 = (ilq) CollectionsKt.f0(((jtq) erqVar.m.getValue()).a);
                        }
                        if (r0 != 0) {
                            ugmVar.U(String.valueOf(r0.a), dqq.b);
                        }
                    } else {
                        Integer numG7 = erqVar.G6();
                        if (numG7 != null) {
                            int iIntValue2 = numG7.intValue() - 1;
                            r15 = (ilq) ((jtq) erqVar.m.getValue()).a.get(iIntValue2 < 0 ? 0 : iIntValue2);
                        }
                    }
                    r0 = r15;
                    if (r0 != 0) {
                        ugmVar.U(String.valueOf(r0.a), dqq.b);
                    }
                } else {
                    qt20Var.h2(esoVar);
                }
                return Unit.a;
            case 4:
                return NettyHttp1ApplicationResponse.respondUpgrade$lambda$2((ByteChannel) obj6, (RequestBodyHandler) obj5, (ByteReadChannel) obj4, (NettyHttp1ApplicationResponse) obj3, (Throwable) obj);
            case 5:
                Function0 function0 = (Function0) obj5;
                Function0 function1 = (Function0) obj4;
                eso esoVar2 = (eso) obj;
                esoVar2.getClass();
                ln1.f0((to6) obj6, null, null, new psn((e1i) obj3, r15, (byte) 1), 3);
                int i5 = tun.a[esoVar2.ordinal()];
                if (i5 == 1) {
                    function0.invoke();
                } else if (i5 == 2) {
                    function1.invoke();
                } else if (i5 != 3 && i5 != 4) {
                    k530.a();
                    return null;
                }
                return Unit.a;
            case 6:
                y8p y8pVar = (y8p) obj6;
                Function1 function2 = (Function1) obj5;
                p7p p7pVar = (p7p) obj4;
                ahz ahzVar = (ahz) obj3;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                y7p y7pVar = y8pVar.d;
                List list = y8pVar.f.b;
                if (y7pVar != null) {
                    m0i.e(m0iVar, "parkHeader", null, new gh5(true, -442168733, new ggm(function2, y8pVar, p7pVar, (byte) 5)), 2);
                }
                if (!list.isEmpty()) {
                    m0i.g(m0iVar, list.size(), new c4p((byte) 5), new gh5(true, -1082219691, new j8p(y8pVar, ahzVar, (byte) 0)), 4);
                } else if (!y8pVar.g) {
                    m0i.e(m0iVar, null, null, b0f.g, 3);
                }
                return Unit.a;
            case 7:
                ohp ohpVar = (ohp) obj6;
                e4p e4pVar = (e4p) obj5;
                aqu aquVar = (aqu) obj4;
                el20 el20Var = (el20) obj3;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                ohpVar.getClass();
                e4pVar.getClass();
                byte b6 = 16;
                uq50.t(vnlVar, "park_page", null, new c4p(HttpConstants.CR), new c4p((byte) 14), new c4p((byte) 15), new c4p(b6), new gh5(true, 920386107, new fr(ohpVar, e4pVar, b6)), 134);
                int i6 = 0;
                Class<e4p> cls = e4p.class;
                sxn sxnVar = new sxn(1, e4pVar, cls, "onPhoneNumberClick", "onPhoneNumberClick(Ljava/lang/String;)V", i6, (byte) 15);
                f5p f5pVar = new f5p(0, e4pVar, cls, "onBackClick", "onBackClick()V", i6, (byte) 11);
                lml lmlVar = new lml();
                bg3 bg3Var = yol.f;
                lmlVar.d = bg3Var;
                Unit unit = Unit.a;
                jkl jklVar = new jkl("parkId", lmlVar.a());
                lml lmlVar2 = new lml();
                bg3 bg3Var2 = yol.o;
                lmlVar2.d = bg3Var2;
                uq50.t(vnlVar, "park_hours_and_contact/{parkId}/{pageTitle}", iz4.j(jklVar, new jkl("pageTitle", lmlVar2.a())), new c4p((byte) 11), new c4p((byte) 12), null, null, new gh5(true, -979862609, new nb((Object) sxnVar, (Object) f5pVar, (Object) aquVar, (byte) 14)), 228);
                f5p f5pVar2 = new f5p(0, e4pVar, cls, "onBackClick", "onBackClick()V", 0, (byte) 12);
                lml lmlVar3 = new lml();
                lmlVar3.d = bg3Var;
                jkl jklVar2 = new jkl("parkId", lmlVar3.a());
                lml lmlVar4 = new lml();
                lmlVar4.d = bg3Var2;
                uq50.t(vnlVar, "alert_details/{parkId}/{pageTitle}", iz4.j(jklVar2, new jkl("pageTitle", lmlVar4.a())), new c4p(b5), new c4p((byte) 4), null, null, new gh5(true, 659124035, new fr(f5pVar2, aquVar, (byte) 14)), 228);
                f5p f5pVar3 = new f5p(0, e4pVar, cls, "onBackClick", "onBackClick()V", 0, HttpConstants.CR);
                lml lmlVar5 = new lml();
                lmlVar5.d = bg3Var;
                uq50.t(vnlVar, "park_accessibility/{parkId}/{pageTitle}", a.c(new jkl("parkId", lmlVar5.a())), new c4p((byte) 0), new c4p((byte) 1), null, null, new gh5(true, 1139134754, new fr(f5pVar3, aquVar, HttpConstants.CR)), 228);
                f5p f5pVar4 = new f5p(0, e4pVar, cls, "onBackClick", "onBackClick()V", 0, (byte) 14);
                lml lmlVar6 = new lml();
                lmlVar6.d = bg3Var;
                jkl jklVar3 = new jkl("parkId", lmlVar6.a());
                lml lmlVar7 = new lml();
                lmlVar7.d = bg3Var2;
                uq50.t(vnlVar, "park_passes_and_fees/{parkId}/{pageTitle}", iz4.j(jklVar3, new jkl("pageTitle", lmlVar7.a())), new c4p((byte) 21), new c4p((byte) 22), null, null, new gh5(true, -782448702, new fr(f5pVar4, aquVar, (byte) 17)), 228);
                f5p f5pVar5 = new f5p(0, e4pVar, cls, "onBackClick", "onBackClick()V", 0, (byte) 15);
                el20Var.getClass();
                lml lmlVar8 = new lml();
                lmlVar8.d = bg3Var;
                jkl jklVar4 = new jkl("parkIdArg", lmlVar8.a());
                lml lmlVar9 = new lml();
                lmlVar9.d = bg3Var2;
                jkl jklVar5 = new jkl("initialTabArg", lmlVar9.a());
                lml lmlVar10 = new lml();
                lmlVar10.d = bg3Var2;
                lmlVar10.a = true;
                jkl jklVar6 = new jkl("topStartingPhotoCursorArg", lmlVar10.a());
                lml lmlVar11 = new lml();
                lmlVar11.d = bg3Var2;
                lmlVar11.a = true;
                uq50.t(vnlVar, "park_page/gallery?parkIdArg={parkIdArg}&initialTabArg={initialTabArg}&startingPhotoUrlArg={startingPhotoUrlArg}&topStartingPhotoCursorArg={topStartingPhotoCursorArg}", iz4.j(jklVar4, jklVar5, jklVar6, new jkl("startingPhotoUrlArg", lmlVar11.a())), null, null, null, null, new gh5(true, 228043184, new nb(f5pVar5, aquVar, el20Var, HttpConstants.CR)), 252);
                f5p f5pVar6 = new f5p(0, e4pVar, cls, "onBackClick", "onBackClick()V", 0, (byte) 16);
                lml lmlVar12 = new lml();
                lmlVar12.d = bg3Var;
                jkl jklVar7 = new jkl("parkIdArg", lmlVar12.a());
                lml lmlVar13 = new lml();
                lmlVar13.d = bg3Var2;
                uq50.t(vnlVar, "park_page/sights_gallery?parkIdArg={parkIdArg}&photoUrlArg={photoUrlArg}", iz4.j(jklVar7, new jkl("photoUrlArg", lmlVar13.a())), null, null, null, null, new gh5(true, 951450564, new nb((Object) f5pVar6, (Object) aquVar, (Object) el20Var, (byte) 15)), 252);
                f5p f5pVar7 = new f5p(0, e4pVar, cls, "onBackClick", "onBackClick()V", 0, (byte) 17);
                lml lmlVar14 = new lml();
                lmlVar14.d = bg3Var;
                jkl jklVar8 = new jkl("parkIdKey", lmlVar14.a());
                lml lmlVar15 = new lml();
                lmlVar15.d = bg3Var2;
                jkl jklVar9 = new jkl("parkName", lmlVar15.a());
                lml lmlVar16 = new lml();
                lmlVar16.d = bg3Var;
                jkl jklVar10 = new jkl("parkDownloadSizeMb", lmlVar16.a());
                lml lmlVar17 = new lml();
                bg3 bg3Var3 = yol.b;
                lmlVar17.d = bg3Var3;
                jkl jklVar11 = new jkl("parkTrailCount", lmlVar17.a());
                lml lmlVar18 = new lml();
                lmlVar18.d = bg3Var3;
                uq50.t(vnlVar, "park_download_education/{parkIdKey}?name={parkName}&trailCount={parkTrailCount}&sizeMb={parkDownloadSizeMb}&location={parkDownloadEducationLocationKey}", iz4.j(jklVar8, jklVar9, jklVar10, jklVar11, new jkl("parkDownloadEducationLocationKey", lmlVar18.a())), new c4p((byte) 6), new c4p((byte) 7), new c4p((byte) 8), new c4p((byte) 9), new gh5(true, 835947900, new fr(f5pVar7, aquVar, (byte) 15)), 132);
                return Unit.a;
            case 8:
                return PreCompressedKt.bestCompressionFit$lambda$10((String) obj6, (ApplicationCall) obj5, (String) obj4, (Function1) obj3, (CompressedFileType) obj);
            case 9:
                x3s x3sVar = (x3s) obj6;
                vs5 vs5Var = x3sVar.f;
                jnt jntVar = (jnt) x3sVar.c.U4();
                long jP = x3sVar.k.a.k.p();
                xr10 xr10Var = (xr10) x3sVar.h.d.b.getValue();
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                vs5Var.getClass();
                return vs5.b(jntVar, (List) obj5, aaaVar, aaaVar, xr10Var, jP, (xkt) obj4, (Context) obj3);
            case 10:
                b40 b40Var = (b40) obj6;
                List list2 = (List) obj5;
                List list3 = (List) obj4;
                s7r s7rVar = (s7r) obj3;
                ngs ngsVar = (ngs) obj;
                String name = b40Var.getName();
                String str3 = name == null ? "" : name;
                List<ggz> list4 = list2;
                ArrayList arrayList = new ArrayList(jz4.q(10, list4));
                for (ggz ggzVar : list4) {
                    String uid = ggzVar.getUid();
                    uid.getClass();
                    String name2 = ggzVar.getName();
                    name2.getClass();
                    String uid2 = ggzVar.getUid();
                    ggz activity = b40Var.getActivity();
                    arrayList.add(new v0g(uid, name2, Intrinsics.f(uid2, activity != null ? activity.getUid() : null)));
                }
                List<ggz> list5 = list3;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list5));
                for (ggz ggzVar2 : list5) {
                    String uid3 = ggzVar2.getUid();
                    uid3.getClass();
                    String name3 = ggzVar2.getName();
                    name3.getClass();
                    arrayList2.add(new v0g(uid3, name3, b40Var.getObstacleUids().contains(ggzVar2.getUid())));
                }
                String descriptionSource = b40Var.getDescriptionSource();
                String description = (descriptionSource == null || descriptionSource.length() == 0) ? b40Var.getDescription() : b40Var.getDescriptionSource();
                return ngs.a(ngsVar, str3, arrayList, arrayList2, description == null ? "" : description, false, s7rVar.a, Intrinsics.f(b40Var.getPresentationType(), "track"), 16);
            case 11:
                dzc dzcVar = (dzc) obj;
                dzcVar.getClass();
                ((aq4) obj6).a(new f32(dzcVar, (c) obj5, (Function0) obj4, (q3c) obj3, (byte) 29));
                return Unit.a;
            case 12:
                vnl vnlVar2 = (vnl) obj;
                vnlVar2.getClass();
                gh5 gh5Var = new gh5(true, -27769286, new fv1(HttpConstants.CR, (i5t) obj6, (Function0) obj4, (Function0) obj3, (Function1) obj5));
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                uq50.s(vnlVar2, tos.a.b(q3t.class), aaaVar2, y9a.b, null, null, null, null, gh5Var);
                return Unit.a;
            case 13:
                y2e y2eVar = (y2e) obj6;
                c6j c6jVar = (c6j) obj5;
                r7t r7tVar = (r7t) obj4;
                al5 al5Var = (al5) obj3;
                Boolean bool = (Boolean) obj;
                y.a("RequestLocationPermission", "hasLocationPermission: " + bool);
                if (bool.booleanValue()) {
                    y2eVar.invoke();
                } else {
                    HomepageActivity homepageActivity = (HomepageActivity) c6jVar.c;
                    homepageActivity.getClass();
                    ln1.f0(vbh.B(homepageActivity.getLifecycle()), null, null, new c2f((Object) homepageActivity, (Object) r7tVar, (Continuation) r15, (byte) 16), 3);
                    hpr hprVar = ((HomepageActivity) c6jVar.c).D1;
                    hprVar.getClass();
                    yd5 yd5VarB0 = ln1.B0(new nhn(new nhn(hprVar, (byte) 3), (byte) 1).A(), "RequestLocationPermission", null, new ucr(y2eVar, (byte) 19), 2);
                    al5Var.getClass();
                    al5Var.a(yd5VarB0);
                }
                return Unit.a;
            case 14:
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0i.e(m0iVar2, null, null, new gh5(true, -900175682, new kn((Function0) obj6, (byte) 22)), 3);
                m0i.e(m0iVar2, null, null, new gh5(true, 1775655783, new ggm((uws) obj5, (Function0) obj4, (Function0) obj3, (byte) 17)), 3);
                return Unit.a;
            case 15:
                tmt tmtVar = (tmt) obj6;
                fet fetVar = (fet) obj4;
                Context context = (Context) obj3;
                vs5 vs5Var2 = tmtVar.s;
                jnt jntVarC6 = tmtVar.U4();
                long j = tmtVar.w;
                xr10 xr10Var2 = (xr10) tmtVar.t.d.b.getValue();
                boolean z = tmtVar.v;
                ((omt) obj5).getClass();
                aaa aaaVar3 = aaa.b;
                aaaVar3.getClass();
                vs5Var2.getClass();
                jntVarC6.getClass();
                fetVar.getClass();
                xr10Var2.getClass();
                context.getClass();
                vkt vktVarJ = vs5.j(jntVarC6, fetVar, z);
                wq10 user = fetVar.getUser();
                emt emtVarQ = aij.Q(fetVar, j, false, vktVarJ, user != null ? (uz5) xr10Var2.get(Long.valueOf(user.getRemoteId())) : null, context, aaaVar3, aaaVar3);
                return vs5.l(jntVarC6, emtVarQ.a.a, emtVarQ);
            case 16:
                ipu ipuVar = (ipu) obj5;
                trw trwVar = (trw) obj4;
                iou iouVar = (iou) obj3;
                m0i m0iVar3 = (m0i) obj;
                m0iVar3.getClass();
                if (StringsKt.T(((jpu) obj6).b) && !((hpu) ipuVar).a.b.isEmpty()) {
                    m0i.e(m0iVar3, null, null, ml6.c, 3);
                }
                tfg tfgVar = ((hpu) ipuVar).a;
                m0iVar3.f(tfgVar.b.size(), new gmu(new fmt((byte) 24), tfgVar, (byte) 1), new l94(tfgVar, (byte) 6), new gh5(true, 802480018, new fe8((List) tfgVar, (Object) trwVar, (Object) iouVar, (byte) 7)));
                return Unit.a;
            case 17:
                m1i m1iVar = (m1i) obj6;
                w5x w5xVar = (w5x) obj4;
                Function1 function3 = (Function1) obj3;
                m0i m0iVar4 = (m0i) obj;
                m0iVar4.getClass();
                if (((Boolean) ((uhl) obj5).getValue()).booleanValue()) {
                    cd2.C(m0iVar4, m1iVar.e().b, new fru(0, m1iVar, m1i.class, "retry", "retry()V", 0, (byte) 22));
                }
                for (r9x r9xVar : (List) w5xVar.getValue()) {
                    p9x p9xVar = r9xVar.a;
                    if (p9xVar != null) {
                        m0iVar4.h(p9xVar.a, gi6.Header, new gh5(true, -1680744245, new fr(m1iVar, p9xVar, (byte) 21)));
                    }
                    m0iVar4.f(r9xVar.b.size(), new kiu(r9xVar, (byte) 10), new gru((byte) 21), new gh5(true, 168110663, new nb((Object) r9xVar, (Object) m1iVar, (Object) function3, (byte) 23)));
                }
                cd2.C(m0iVar4, m1iVar.e().c, new fru(0, m1iVar, m1i.class, "retry", "retry()V", 0, (byte) 23));
                if (m1iVar.c() > 3) {
                    j15 j15VarE = m1iVar.e();
                    j15VarE.getClass();
                    if (j15VarE.c.a) {
                        m0iVar4.d("EndOfList", "EndOfList", nn1.d);
                    }
                }
                return Unit.a;
            case 18:
                m1i m1iVar2 = (m1i) obj6;
                y3e y3eVar = (y3e) obj4;
                y3e y3eVar2 = (y3e) obj3;
                m0i m0iVar5 = (m0i) obj;
                m0iVar5.getClass();
                if (((Boolean) ((uhl) obj5).getValue()).booleanValue()) {
                    cd2.C(m0iVar5, m1iVar2.e().b, new fru(0, m1iVar2, m1i.class, "retry", "retry()V", 0, (byte) 24));
                }
                Iterator it = ixr.l(0, m1iVar2.c()).iterator();
                while (((oug) it).d) {
                    int iNextInt = ((hug) it).nextInt();
                    x9v x9vVar = (x9v) m1iVar2.d().get(iNextInt);
                    if (x9vVar != null) {
                        if (x9vVar instanceof t9v) {
                            m0i.i(m0iVar5, ((t9v) x9vVar).a, new gh5(true, -917271299, new xj7(m1iVar2, iNextInt, y3eVar)), 2);
                        } else {
                            if (!(x9vVar instanceof w9v)) {
                                k530.a();
                                return null;
                            }
                            m0i.e(m0iVar5, ((w9v) x9vVar).c(), null, new gh5(true, -37171302, new bw9(m1iVar2, iNextInt, y3eVar2, b5)), 2);
                        }
                    }
                }
                cd2.C(m0iVar5, m1iVar2.e().c, new fru(0, m1iVar2, m1i.class, "retry", "retry()V", 0, (byte) 25));
                if (m1iVar2.c() > 3) {
                    j15 j15VarE2 = m1iVar2.e();
                    j15VarE2.getClass();
                    if (j15VarE2.c.a) {
                        m0iVar5.d("EndOfList", "EndOfList", nn1.c);
                    }
                }
                return Unit.a;
            case 19:
                zm5 zm5Var2 = (zm5) obj6;
                qop qopVar = (qop) obj4;
                b40 b40Var2 = (b40) obj;
                b40Var2.getClass();
                List listC = a.c((zxw) obj5);
                Context contextRequireContext = ((SplitsBottomSheetFragment) obj3).requireContext();
                contextRequireContext.getClass();
                boolean z2 = qopVar.b;
                if (z2) {
                    yxw splits = b40Var2.getSplits();
                    if (splits != null) {
                        imperial = splits.getMetric();
                    }
                } else {
                    yxw splits2 = b40Var2.getSplits();
                    if (splits2 != null) {
                        imperial = splits2.getImperial();
                    }
                }
                if (imperial != null) {
                    ArrayList arrayList3 = new ArrayList(imperial.length);
                    int length = imperial.length;
                    while (i < length) {
                        qb10 qb10Var = imperial[i];
                        String strA = ec10.a(qb10Var.getDistance());
                        if (qopVar.c) {
                            Double avgSpeed = qb10Var.getAvgSpeed();
                            strE = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(avgSpeed != null ? avgSpeed.doubleValue() : 0.0d)}, i2));
                        } else {
                            strE = ec10.e((int) qb10Var.getPace());
                        }
                        String string = z2 ? contextRequireContext.getString(R.string.elevation_meters_label, ec10.c(qb10Var.getElevation())) : contextRequireContext.getString(R.string.elevation_feet_label, ec10.c(qb10Var.getElevation()));
                        string.getClass();
                        int bar = (int) (qb10Var.getBar() * 100.0d);
                        strA.getClass();
                        strE.getClass();
                        arrayList3.add(new ayw(strA, bar, strE, string));
                        i++;
                        i2 = 1;
                        zm5Var2 = zm5Var2;
                    }
                    zm5Var = zm5Var2;
                    obj2 = arrayList3;
                } else {
                    zm5Var = zm5Var2;
                    obj2 = y9a.b;
                }
                zm5 zm5Var3 = zm5Var;
                zm5Var3.c = CollectionsKt.s0(listC, (Iterable) obj2);
                zm5Var3.notifyDataSetChanged();
                return Unit.a;
            case 20:
                b7y b7yVar = (b7y) obj6;
                Function1 function4 = (Function1) obj5;
                m0i m0iVar6 = (m0i) obj;
                m0iVar6.getClass();
                ArrayList arrayListS0 = CollectionsKt.s0(a.c(b7yVar.e), b7yVar.f);
                m0iVar6.f(arrayListS0.size(), new gmu(new byx(b4), arrayListS0, b3), new akb(arrayListS0, (byte) 2), new gh5(true, 802480018, new fe8(arrayListS0, (Function2) obj4, (Function1) obj3, b2)));
                if (function4 != null) {
                    function4.invoke(m0iVar6);
                }
                return Unit.a;
            case 21:
                tq4 tq4Var = (tq4) obj6;
                String str4 = (String) obj5;
                String str5 = (String) obj4;
                mmm mmmVar = (mmm) obj3;
                gby gbyVar = (gby) obj;
                gbyVar.getClass();
                if (gbyVar instanceof cby) {
                    ((h31) tq4Var).a.a().setPrimaryClip(ClipData.newPlainText(str4, str5));
                }
                mmmVar.getClass();
                mmmVar.a.R(new bcy(gbyVar));
                return Unit.a;
            case 22:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                ((uhl) obj3).setValue(Boolean.TRUE);
                ((y3z) obj6).y6((List) obj5, guhVar, (g4z) obj4);
                return Unit.a;
            case 23:
                return a(obj);
            default:
                uhl uhlVar = (uhl) obj3;
                lrq lrqVar = (lrq) obj;
                lrqVar.getClass();
                ((dfq) ((kif) obj6)).a(0);
                ((uhl) obj5).setValue(Boolean.FALSE);
                eu20 eu20VarS = swi.S(lrqVar, (Map) ((uhl) obj4).getValue());
                if (eu20VarS != null) {
                    ((fu20) uhlVar.getValue()).W2(eu20VarS, tsi.Q((Point) lrqVar.c));
                }
                return Unit.a;
        }
    }
}
