package defpackage;

import android.os.Bundle;
import com.mapbox.geojson.Point;
import io.embrace.android.embracesdk.internal.api.delegate.ReactNativeInternalInterfaceImpl;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.EnabledFeatureConfig;
import io.ktor.server.application.PluginBuilder;
import io.ktor.util.pipeline.Pipeline;
import io.ktor.util.pipeline.PipelinePhase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ gk(kif kifVar, uhl uhlVar, uhl uhlVar2, uhl uhlVar3, uhl uhlVar4) {
        this.b = (byte) 23;
        this.c = kifVar;
        this.g = uhlVar;
        this.d = uhlVar2;
        this.e = uhlVar3;
        this.f = uhlVar4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strQ;
        List listSubList;
        String str;
        byte b = this.b;
        byte b2 = 29;
        byte b3 = 28;
        byte b4 = 5;
        byte b5 = 2;
        Continuation continuation = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        final byte b6 = 1;
        Object obj2 = this.c;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.g;
        switch (b) {
            case 0:
                zj zjVar = (zj) obj2;
                byte b7 = 0;
                zjVar.a = ((fk) obj5).c((String) obj4, (vj) obj3, new hk((uhl) obj6, b7));
                return new ik(zjVar, b7);
            case 1:
                z5i z5iVar = (z5i) obj;
                f3i f3iVar = ((t61) obj5).a;
                z5iVar.h = (vly) obj2;
                z5iVar.i = (yeg) obj4;
                z5iVar.c = (qks) obj3;
                z5iVar.d = (Function1) obj6;
                z5iVar.e = f3iVar != null ? f3iVar.q : null;
                z5iVar.f = f3iVar != null ? f3iVar.r : null;
                z5iVar.g = f3iVar != null ? (zj20) yg8.u(f3iVar, lm5.t) : null;
                return Unit.a;
            case 2:
                List list = (List) obj5;
                cuq cuqVar = (cuq) obj4;
                guq guqVar = cuqVar.b;
                Function1 function1 = (Function1) obj3;
                uhl uhlVar = (uhl) obj6;
                float fFloatValue = ((Number) ((hb1) obj2).e()).floatValue();
                Double d = (Double) CollectionsKt.f0(list);
                double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
                if (fFloatValue != 1.0f) {
                    if (fFloatValue == 0.0f) {
                        cuqVar = new cuq(new double[0][], guqVar);
                    } else {
                        Iterator it = list.iterator();
                        int i = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                            } else if (((Number) it.next()).doubleValue() / dDoubleValue < fFloatValue) {
                                i++;
                            }
                        }
                        Integer numValueOf = i != -1 ? Integer.valueOf(i) : null;
                        cuqVar = new cuq((double[][]) w52.R(numValueOf != null ? numValueOf.intValue() : list.size() - 1, cuqVar.a).toArray(new double[0][]), guqVar);
                    }
                }
                puq puqVar = (puq) uhlVar.getValue();
                tfg tfgVarC0 = isg.c0(CollectionsKt.t0(CollectionsKt.R(1, ((puq) uhlVar.getValue()).a), cuqVar));
                boolean z = puqVar.b;
                ouq ouqVar = puqVar.c;
                fuq fuqVar = puqVar.d;
                ouqVar.getClass();
                fuqVar.getClass();
                function1.invoke(new puq(tfgVarC0, z, ouqVar, fuqVar));
                return Unit.a;
            case 3:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                oy2.A(m0iVar, (xg4) ((zg4) obj2), null, (Function1) obj5, (Function2) obj4, (Function1) obj3, (Function1) obj6);
                return Unit.a;
            case 4:
                dc8 dc8Var = (dc8) obj2;
                cb8 cb8Var = (cb8) obj5;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj6;
                ((ofu) obj).getClass();
                dc8Var.getClass();
                long j = cb8Var.a;
                bvt bvtVar = dc8Var.a;
                Long l = (Long) khg.x0(bvtVar, true, false, new n9(j, (byte) 27));
                long jLongValue = ((Number) khg.x0(bvtVar, false, true, new vb8(dc8Var, (db8) obj4, (byte) 0))).longValue();
                khg.x0(bvtVar, false, true, new ob8(dc8Var, new hb8(j, jLongValue), (byte) 11));
                khg.x0(bvtVar, false, true, new ob8(dc8Var, cb8Var, (byte) 12));
                if (!arrayList.isEmpty()) {
                    khg.x0(bvtVar, false, true, new rb8(dc8Var, arrayList, (byte) 4));
                }
                if (!arrayList2.isEmpty()) {
                    khg.x0(bvtVar, false, true, new rb8(dc8Var, arrayList2, (byte) 5));
                }
                if (l != null) {
                    Long l2 = l.longValue() != jLongValue ? l : null;
                    if (l2 != null) {
                        khg.x0(bvtVar, false, true, new n9(l2.longValue(), b3));
                    }
                }
                return Unit.a;
            case 5:
                return new ei8(this.c, (Set) obj5, (Set) obj4, (uhl) obj6, (uhl) obj3);
            case 6:
                pce pceVar = (pce) obj2;
                dol dolVar = (dol) obj5;
                Function1 function2 = (Function1) obj4;
                u7e u7eVar = (u7e) obj3;
                Function1 function3 = (Function1) obj6;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                kbe kbeVar = pceVar.h;
                kbe kbeVar2 = (kbe) CollectionsKt.W(iIntValue, pceVar.b);
                if (kbeVar != null && kbeVar2 != null) {
                    String str2 = kbeVar2.c;
                    if (kbeVar2 instanceof jbe) {
                        jbe jbeVar = (jbe) kbeVar2;
                        strQ = zti.z(jbeVar.d, jbeVar.e, jbeVar.f, null, null);
                    } else {
                        if (!(kbeVar2 instanceof hbe)) {
                            if (kbeVar2 instanceof ibe) {
                                ibe ibeVar = (ibe) kbeVar2;
                                doj dojVar = ibeVar.d;
                                zae zaeVar = ibeVar.e;
                                if (zaeVar instanceof wae) {
                                    strQ = c.q(c.q("sights_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "{HighlightstrailRemoteIdArg}", String.valueOf(dojVar.G()), false), "{HighlightssectionTypeQueryParamArg}", zaeVar.a, false);
                                } else if (zaeVar instanceof vae) {
                                    strQ = c.q(c.q("seasons_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "{HighlightstrailRemoteIdArg}", String.valueOf(dojVar.G()), false), "{HighlightssectionTypeQueryParamArg}", zaeVar.a, false);
                                } else if (zaeVar instanceof rae) {
                                    strQ = c.q(c.q("latest_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "{HighlightstrailRemoteIdArg}", String.valueOf(dojVar.G()), false), "{HighlightssectionTypeQueryParamArg}", zaeVar.a, false);
                                } else if (zaeVar instanceof yae) {
                                    strQ = c.q(c.q("trails_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "{HighlightstrailRemoteIdArg}", String.valueOf(dojVar.G()), false), "{HighlightssectionTypeQueryParamArg}", zaeVar.a, false);
                                } else if (zaeVar instanceof xae) {
                                    strQ = c.q(c.q("top_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "{HighlightstrailRemoteIdArg}", String.valueOf(dojVar.G()), false), "{HighlightssectionTypeQueryParamArg}", zaeVar.a, false);
                                } else if (zaeVar instanceof tae) {
                                    strQ = c.q(c.q("seasons_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "{HighlightstrailRemoteIdArg}", String.valueOf(dojVar.G()), false), "{HighlightssectionTypeQueryParamArg}", zaeVar.a, false);
                                } else if (zaeVar instanceof uae) {
                                    strQ = c.q(c.q("sights_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "{HighlightstrailRemoteIdArg}", String.valueOf(dojVar.G()), false), "{HighlightssectionTypeQueryParamArg}", zaeVar.a, false);
                                } else if (zaeVar instanceof sae) {
                                    strQ = c.q(c.q("latest_section_highlights_destination/{HighlightstrailRemoteIdArg}/{HighlightssectionTypeQueryParamArg}", "{HighlightstrailRemoteIdArg}", String.valueOf(dojVar.G()), false), "{HighlightssectionTypeQueryParamArg}", zaeVar.a, false);
                                } else {
                                    k530.a();
                                }
                            } else {
                                k530.a();
                            }
                            return null;
                        }
                        hbe hbeVar = (hbe) kbeVar2;
                        String str3 = hbeVar.d;
                        double d2 = hbeVar.e;
                        str3.getClass();
                        strQ = c.q(c.q(c.q("section_route_tour_destination/&RouteTour.routeLengthArg={RouteTour.routeLengthArg}&RouteTour.routeNameArg={RouteTour.routeNameArg}&RouteTour.tourType={RouteTour.tourType}", "{RouteTour.routeLengthArg}", String.valueOf(d2), false), "{RouteTour.routeNameArg}", str3, false), "{RouteTour.tourType}", "CustomRoute", false);
                    }
                    dolVar.b.A(strQ, new qyj((Object) kbeVar, (byte) 17));
                    function2.invoke(new l7e(str2, pceVar.a.a));
                    u7eVar.a = str2;
                    function3.invoke(num);
                }
                return Unit.a;
            case 7:
                olw olwVar = (olw) obj2;
                v1k v1kVar = (v1k) obj5;
                fdk fdkVar = (fdk) obj4;
                cx0 cx0Var = (cx0) obj3;
                hvp hvpVar = (hvp) obj6;
                ju6 ju6Var = (ju6) obj;
                ju6Var.getClass();
                s0k s0kVar = ju6Var.b;
                if (olwVar == null) {
                    v1kVar.Y(new d1k(s0kVar.b, s0kVar.a));
                }
                return new dnk(v1kVar.v.e(fdkVar, s0kVar, olwVar, cx0Var).f(new n1k(hvpVar, v1kVar, olwVar, s0kVar, (byte) 0)).l(s0kVar), objArr == true ? 1 : 0);
            case 8:
                bcl bclVar = (bcl) obj2;
                els elsVar = (els) obj5;
                bls blsVar = (bls) obj4;
                uzu uzuVar = (uzu) obj3;
                zks zksVar = (zks) obj6;
                float fFloatValue2 = ((Float) obj).floatValue();
                xbl xblVarJ = bcl.j(bclVar.g);
                if (xblVarJ != null) {
                    zk60 zk60Var = bclVar.e;
                    long j2 = xblVarJ.b;
                    long j3 = xblVarJ.a;
                    ((je20) zk60Var.c).a(j2, Float.intBitsToFloat((int) (j3 >> 32)));
                    ((je20) zk60Var.d).a(j2, Float.intBitsToFloat((int) (j3 & 4294967295L)));
                    xbl xblVarA = ((xbl) elsVar.b).a(xblVarJ);
                    elsVar.b = xblVarA;
                    float fI = uzuVar.i(uzuVar.e(xblVarA.a));
                    blsVar.b = fI;
                    zksVar.b = !s7j.J(fI - fFloatValue2);
                }
                return Boolean.valueOf(xblVarJ != null);
            case 9:
                ArrayList arrayList3 = (ArrayList) obj5;
                cls clsVar = (cls) obj4;
                vml vmlVar = (vml) obj3;
                Bundle bundle = (Bundle) obj6;
                nml nmlVar = (nml) obj;
                nmlVar.getClass();
                ((zks) obj2).b = true;
                int iIndexOf = arrayList3.indexOf(nmlVar);
                if (iIndexOf != -1) {
                    int i2 = iIndexOf + 1;
                    listSubList = arrayList3.subList(clsVar.b, i2);
                    clsVar.b = i2;
                } else {
                    listSubList = y9a.b;
                }
                vmlVar.a(nmlVar.c, bundle, nmlVar, listSubList);
                return Unit.a;
            case 10:
                hym hymVar = (hym) obj2;
                String str4 = (String) obj4;
                String str5 = (String) obj5;
                v7t v7tVar = (v7t) obj3;
                String str6 = (String) obj6;
                ((ufy) obj).getClass();
                ufy ufyVar = hymVar.g;
                bqj bqjVar = new bqj();
                bqjVar.put("url.full", q0n.c(str4));
                bqjVar.put("http.request.method", str5);
                nwu nwuVar = new nwu(bqjVar.b());
                long j4 = v7tVar.c;
                String strH = hym.h(str5, str4);
                String str7 = v7tVar.d;
                if (str7 != null) {
                    alk alkVarE = hym.l.e(str7);
                    str = alkVarE != null ? (String) ((ykk) alkVarE.b()).get(1) : null;
                } else {
                    str = null;
                }
                sfy sfyVarT = zti.T(ufyVar, nwuVar, j4, strH, str, v7tVar.e, 48);
                String strH2 = sfyVarT.a.h();
                if (strH2 == null) {
                    return null;
                }
                zdk zdkVar = ((zs5) hymVar.f).v;
                Float f = (Float) zdkVar.e;
                if ((f != null ? ((xp30) zdkVar.c).C(f.floatValue()) : ((EnabledFeatureConfig) zdkVar.d).isNetworkSpanForwardingEnabled()) && ((d9b) zdkVar.b).m(str6)) {
                    sfyVarT.a("emb.w3c_traceparent", strH2);
                    sfyVarT.a("emb.forward_telemetry", "true");
                }
                hymVar.i.put(strH2, new gym(sfyVarT, str5));
                return strH2;
            case 11:
                wra wraVar = (wra) obj2;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0iVar2.f(wraVar.size(), null, new sk(wraVar, (byte) 22), new gh5(true, 2039820996, new z6b(wraVar, (pdo) obj5, (to6) obj4, (e1i) obj3, (Function1) obj6)));
                return Unit.a;
            case 12:
                tfg tfgVar = (tfg) obj2;
                m0i m0iVar3 = (m0i) obj;
                m0iVar3.getClass();
                m0iVar3.f(tfgVar.b.size(), null, new sk(tfgVar, (byte) 28), new gh5(true, 2039820996, new z6b(tfgVar, (Function2) obj5, (to6) obj4, (e1i) obj3, (Integer) obj6)));
                return Unit.a;
            case 13:
                List list2 = (List) obj2;
                m0i m0iVar4 = (m0i) obj;
                m0iVar4.getClass();
                m0iVar4.f(list2.size(), new z5(new v3q((byte) (objArr2 == true ? 1 : 0)), list2, (byte) 25), new dlp(list2, (byte) 2), new gh5(true, 802480018, new z6b(list2, (Set) obj5, (Function1) obj4, (Function1) obj3, (Function1) obj6)));
                return Unit.a;
            case 14:
                tfg tfgVar2 = (tfg) obj2;
                Function1 function4 = (Function1) obj5;
                Function1 function5 = (Function1) obj4;
                uhl uhlVar2 = (uhl) obj6;
                m0i m0iVar5 = (m0i) obj;
                m0iVar5.getClass();
                byte b8 = 3;
                m0i.e(m0iVar5, null, null, new gh5(true, -1490695187, new kn((Function0) obj3, (byte) 19)), 3);
                boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
                vyp vypVar = new vyp(uhlVar2, b8);
                function4.getClass();
                function5.getClass();
                m0iVar5.f(tfgVar2.b.size(), new w94(tfgVar2, (byte) 7), new v3q(b8), new gh5(true, -1234020852, new n7q(tfgVar2, vypVar, zBooleanValue, function4, function5)));
                return Unit.a;
            case 15:
                return PluginBuilder.onDefaultPhaseWithMessage$lambda$0((PipelinePhase) obj2, (PluginBuilder) obj5, (String) obj4, (a4e) obj3, (Function2) obj6, (Pipeline) obj);
            case 16:
                return ReactNativeInternalInterfaceImpl.logUnhandledJsException$lambda$0((String) obj4, (String) obj2, (String) obj5, (String) obj3, (ReactNativeInternalInterfaceImpl) obj6, (pfy) obj);
            case 17:
                m45 m45Var = (m45) obj2;
                Point point = (Point) obj;
                point.getClass();
                return new zd5(oo3.S(h.b, new egt(m45Var, continuation, (byte) 20)), new bis(new nw1(m45Var, (s0k) obj5, (fdk) obj4, point, (olw) obj3, (cx0) obj6, (byte) 12), b2), b5);
            case 18:
                e2o e2oVar = (e2o) obj5;
                vly vlyVar = (vly) obj4;
                x5i x5iVar = (x5i) obj3;
                wrw wrwVar = (wrw) obj6;
                dvh dvhVar = (dvh) obj;
                dvhVar.a();
                float fG = ((m47) obj2).c.g();
                if (fG != 0.0f) {
                    long j5 = vlyVar.b;
                    int i3 = tny.c;
                    int iE = e2oVar.e((int) (j5 >> 32));
                    fny fnyVarH = x5iVar.h();
                    zis zisVarC = fnyVarH != null ? fnyVarH.a.c(iE) : new zis(0.0f, 0.0f, 0.0f, 0.0f);
                    float fFloor = (float) Math.floor(dvhVar.x0(2.0f));
                    if (fFloor < 1.0f) {
                        fFloor = 1.0f;
                    }
                    float f2 = fFloor / 2.0f;
                    float f3 = zisVarC.a + f2;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (dvhVar.b.e() >> 32)) - f2;
                    if (f3 > fIntBitsToFloat) {
                        f3 = fIntBitsToFloat;
                    }
                    if (f3 >= f2) {
                        f2 = f3;
                    }
                    float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f2)) + 0.5f : (float) Math.rint(f2);
                    yr9.G0(dvhVar, wrwVar, (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(zisVarC.b)) & 4294967295L), (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(zisVarC.d)) & 4294967295L), fFloor, fG, 432);
                }
                return Unit.a;
            case 19:
                euw euwVar = (euw) obj2;
                f2w f2wVar = (f2w) obj5;
                ttg ttgVar = (ttg) obj;
                ttgVar.getClass();
                return new saz((xp30) f2wVar.c, (evw) euwVar.c, (pl40) obj4, (euw) obj3, (ymg) obj6, (xme) f2wVar.d, ttgVar, (hat) euwVar.e, (t6) euwVar.d, (fv5) f2wVar.e, (tgu) f2wVar.f);
            case 20:
                h000 h000Var = (h000) obj2;
                final Function0 function0 = (Function0) obj4;
                qlz qlzVar = (qlz) obj3;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                d000 d000Var = qlzVar.a;
                h000Var.getClass();
                function0.getClass();
                ttz ttzVar = new ttz((byte) 7);
                l7l l7lVar = l7l.b;
                uq50.t(vnlVar, "trail_details", null, ttzVar, null, null, null, new gh5(true, -1644293448, new bae(h000Var, (z340) obj5, function0, d000Var, (baw) obj6, l7lVar, (byte) 3)), 246);
                lml lmlVar = new lml();
                bg3 bg3Var = yol.f;
                lmlVar.d = bg3Var;
                Unit unit = Unit.a;
                uq50.t(vnlVar, "trail_details/{trailRemoteId}", a.c(new jkl("trailRemoteId", lmlVar.a())), new ttz((byte) 8), null, new ttz((byte) 9), null, new gh5(true, 1466846511, new mw2(l7lVar, b4)), 212);
                final e000 e000Var = qlzVar.b;
                final stt sttVar = h000Var.n;
                final wlt wltVar = h000Var.o;
                final g1s g1sVar = h000Var.k.j;
                final g1s g1sVar2 = h000Var.a.L;
                final e6x e6xVar = h000Var.p.n;
                final qvy qvyVar = new qvy(qlzVar, b5);
                wltVar.getClass();
                g1sVar.getClass();
                g1sVar2.getClass();
                e6xVar.getClass();
                lml lmlVar2 = new lml();
                lmlVar2.d = bg3Var;
                uq50.t(vnlVar, "trail_reviews/{trailId}", a.c(new jkl("trailId", lmlVar2.a())), new j900((byte) 28), new j900((byte) 29), null, null, new gh5(true, -1547110550, new a4e() { // from class: mj00
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj7, Object obj8, Object obj9, Object obj10) {
                        rk5 rk5Var = (rk5) obj9;
                        ((Integer) obj10).getClass();
                        ((ic1) obj7).getClass();
                        ((nml) obj8).getClass();
                        zti.w(sttVar, wltVar, cn1.b0(rk5Var, ((Number) function0.invoke()).intValue()), e000Var, g1sVar, g1sVar2, e6xVar, null, qvyVar, rk5Var, 72);
                        return Unit.a;
                    }
                }), 228);
                ist istVar = h000Var.l;
                h0x h0xVar = new h0x(qlzVar, (byte) 17);
                lml lmlVar3 = new lml();
                lmlVar3.d = bg3Var;
                byte b9 = 6;
                uq50.t(vnlVar, "trail_filter/{trailId}", a.c(new jkl("trailId", lmlVar3.a())), new awc((byte) 5), new awc(b9), null, null, new gh5(true, -1190512691, new nb(istVar, function0, h0xVar, b9)), 228);
                uq50.t(vnlVar, "recent_reviews", null, new jtr((byte) 7), new jtr((byte) 8), null, null, new gh5(true, 2118129666, new zf(qlzVar.c, b9)), 230);
                return Unit.a;
            case 21:
                List list3 = (List) obj2;
                m0i m0iVar6 = (m0i) obj;
                m0iVar6.getClass();
                m0iVar6.f(list3.size(), null, new dlp(list3, (byte) 14), new gh5(true, 2039820996, new mws(list3, list3, (Function1) obj5, (Function1) obj4, (Function0) obj3, (osy) obj6, (byte) 1)));
                return Unit.a;
            case 22:
                final el20 el20Var = (el20) obj6;
                vnl vnlVar2 = (vnl) obj;
                vnlVar2.getClass();
                gh5 gh5Var = new gh5(true, -1620494908, new fv1(obj2, obj5, obj4, obj3, (byte) 17));
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                y9a y9aVar = y9a.b;
                uos uosVar = tos.a;
                uq50.s(vnlVar2, uosVar.b(lvm.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                final Object[] objArr4 = objArr3 == true ? 1 : 0;
                uq50.s(vnlVar2, uosVar.b(jvm.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -567809619, new a4e() { // from class: eo10
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj7, Object obj8, Object obj9, Object obj10) {
                        byte b10 = objArr4;
                        el20 el20Var2 = el20Var;
                        nml nmlVar2 = (nml) obj8;
                        rk5 rk5Var = (rk5) obj9;
                        sh5.v((Integer) obj10, (ic1) obj7, nmlVar2);
                        switch (b10) {
                            case 0:
                                ll20 ll20VarH = nmlVar2.i.h();
                                fw6 fw6Var = fw6.b;
                                baj.p((krr) euw.m(yjx.d(fw6Var, ll20VarH, el20Var2, fw6Var), tos.a.b(krr.class)), rk5Var, 8);
                                break;
                            default:
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                fw6 fw6Var2 = fw6.b;
                                iaj.A((yss) euw.m(yjx.d(fw6Var2, ll20VarH2, el20Var2, fw6Var2), tos.a.b(yss.class)), rk5Var, 8);
                                break;
                        }
                        return Unit.a;
                    }
                }));
                uq50.s(vnlVar2, uosVar.b(kvm.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -1604926196, new a4e() { // from class: eo10
                    @Override // defpackage.a4e
                    public final Object invoke(Object obj7, Object obj8, Object obj9, Object obj10) {
                        byte b10 = b6;
                        el20 el20Var2 = el20Var;
                        nml nmlVar2 = (nml) obj8;
                        rk5 rk5Var = (rk5) obj9;
                        sh5.v((Integer) obj10, (ic1) obj7, nmlVar2);
                        switch (b10) {
                            case 0:
                                ll20 ll20VarH = nmlVar2.i.h();
                                fw6 fw6Var = fw6.b;
                                baj.p((krr) euw.m(yjx.d(fw6Var, ll20VarH, el20Var2, fw6Var), tos.a.b(krr.class)), rk5Var, 8);
                                break;
                            default:
                                ll20 ll20VarH2 = nmlVar2.i.h();
                                fw6 fw6Var2 = fw6.b;
                                iaj.A((yss) euw.m(yjx.d(fw6Var2, ll20VarH2, el20Var2, fw6Var2), tos.a.b(yss.class)), rk5Var, 8);
                                break;
                        }
                        return Unit.a;
                    }
                }));
                uq50.s(vnlVar2, uosVar.b(hvm.class), aaaVar, y9aVar, null, null, null, null, gn1.e);
                return Unit.a;
            default:
                kif kifVar = (kif) obj2;
                uhl uhlVar3 = (uhl) obj5;
                uhl uhlVar4 = (uhl) obj4;
                uhl uhlVar5 = (uhl) obj3;
                lrq lrqVar = (lrq) obj;
                lrqVar.getClass();
                eu20 eu20VarS = swi.S(lrqVar, (Map) ((uhl) obj6).getValue());
                if (!(eu20VarS != null ? ((fu20) uhlVar3.getValue()).f6(eu20VarS) : false)) {
                    Boolean bool = (Boolean) uhlVar4.getValue();
                    bool.getClass();
                    uhlVar5.setValue(bool);
                }
                ((dfq) kifVar).a(0);
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ gk(hym hymVar, String str, String str2, v7t v7tVar, String str3) {
        this.b = (byte) 10;
        this.c = hymVar;
        this.e = str;
        this.d = str2;
        this.f = v7tVar;
        this.g = str3;
    }

    public /* synthetic */ gk(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    public /* synthetic */ gk(Object obj, Set set, Set set2, uhl uhlVar, uhl uhlVar2) {
        this.b = (byte) 5;
        this.c = obj;
        this.d = set;
        this.e = set2;
        this.g = uhlVar;
        this.f = uhlVar2;
    }

    public /* synthetic */ gk(String str, String str2, String str3, String str4, ReactNativeInternalInterfaceImpl reactNativeInternalInterfaceImpl) {
        this.b = (byte) 16;
        this.e = str;
        this.c = str2;
        this.d = str3;
        this.f = str4;
        this.g = reactNativeInternalInterfaceImpl;
    }
}
