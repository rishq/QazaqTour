package defpackage;

import com.alltrails.alltrails.R;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRetryShouldRetryContext;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.netty.handler.codec.http.HttpConstants;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ti5 implements y3e {
    public final /* synthetic */ byte b;

    public /* synthetic */ ti5(byte b) {
        this.b = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        byte b2 = 16;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                rk5 rk5Var = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    h3j h3jVar = (h3j) jv00.a.b.get(iIntValue);
                    zfx.b.getClass();
                    j42 j42Var = new j42(y29.G, true, new b31((byte) 25));
                    ia3 ia3Var = jy9.p;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    oo3.h(cn3.o0(h3jVar.b, wceVar, 0), null, null, null, null, 0.0f, null, wceVar, 56, 124);
                    vlf.u.y(new bpy(h3jVar.a), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (!wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (!wceVar3.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                jdu jduVar = (jdu) obj;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((wce) rk5Var4).h(jduVar) ? 4 : 2;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    bx9 bx9Var = biw.a;
                    jy9 jy9Var = jy9.G;
                    zfx.b.getClass();
                    jy9Var.F(phw.n(l7lVar, y29.s), 0.0f, false, wceVar4, 0, 6);
                    j42 j42Var2 = new j42(y29.C, true, new b31((byte) 25));
                    o7l o7lVarA = jduVar.a(1.0f, l7lVar, true);
                    x05 x05VarA2 = v05.a(j42Var2, jy9.o, wceVar4, 0);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarA);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar2);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA2, ik5.g);
                    h7z.f(wceVar4, q2qVarP2, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF2, ik5.d);
                    jy9Var.F(phw.o(l7lVar, 93.0f, 27.0f), 0.0f, false, wceVar4, 6, 6);
                    coj.d(new bpy(R.string.turn_by_turn_banner_recalculating), riy.Size200, null, o29.d, 1, wceVar4, 24624, 4);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    o7l o7lVarV = phw.v(phw.e(l7lVar, 1.0f), 3);
                    zfx.b.getClass();
                    fz10.k(ut3.H0(o7lVarV, y29.G, 0.0f, 2), wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    zfx.b.getClass();
                    e78.d(wceVar6, phw.g(l7lVar, y29.J));
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    zfx.b.getClass();
                    e78.d(wceVar7, phw.g(l7lVar, y29.J));
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    zfx.b.getClass();
                    e78.d(wceVar8, phw.g(l7lVar, y29.J));
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    zfx.b.getClass();
                    fz10.i(ut3.H0(o7lVarD, y29.G, 0.0f, 2), wceVar9, 0);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    zfx.b.getClass();
                    e78.d(wceVar10, ut3.F0(l7lVar, y29.H));
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                ek3 ek3Var = (ek3) obj;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ek3Var.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= ((wce) rk5Var11).h(ek3Var) ? 4 : 2;
                }
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    hct hctVar = hct.k;
                    mx8 mx8Var = zfx.a;
                    hctVar.g(0, 0, wceVar11, ek3Var.a(l7lVar, jy9.g), l29.d);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 11:
                int iIntValue13 = ((Integer) obj2).intValue();
                int iIntValue14 = ((Integer) obj3).intValue();
                ((x0i) obj).getClass();
                return Integer.valueOf(ixr.d(iIntValue14, iIntValue13 - 1, iIntValue13 + 1));
            case 12:
                return Boolean.valueOf(HttpRequestRetryConfig.noRetry$lambda$1((HttpRetryShouldRetryContext) obj, (HttpRequest) obj2, (HttpResponse) obj3));
            case 13:
                return Boolean.valueOf(HttpRequestRetryConfig.noRetry$lambda$2((HttpRetryShouldRetryContext) obj, (HttpRequestBuilder) obj2, (Throwable) obj3));
            case 14:
                return Boolean.valueOf(HttpRequestRetryConfig.retryOnServerErrors$lambda$5((HttpRetryShouldRetryContext) obj, (HttpRequest) obj2, (HttpResponse) obj3));
            case 15:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(e96.j(0, ((b96) obj3).a, ookVar.N(48.0f), 1));
                return ook.w0(ookVar, jdqVarS.b, ookVar.N(-48.0f) + jdqVarS.c, new c53(jdqVarS, HttpConstants.CR));
            case 16:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar12 = (wce) ((rk5) obj2);
                wceVar12.F0(1112079116);
                zfx.b.getClass();
                o7l o7lVarJ0 = ut3.J0(o7lVar, 0.0f, 0.0f, 0.0f, y29.H, 7);
                wceVar12.w(false);
                return o7lVarJ0;
            case 17:
                o7l o7lVar2 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar2.getClass();
                wce wceVar13 = (wce) ((rk5) obj2);
                wceVar13.F0(1945082065);
                zfx.b.getClass();
                o7l o7lVarJ1 = ut3.J0(o7lVar2, 0.0f, 0.0f, 0.0f, y29.E, 7);
                wceVar13.w(false);
                return o7lVarJ1;
            case 18:
                o7l o7lVar3 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar3.getClass();
                wce wceVar14 = (wce) ((rk5) obj2);
                wceVar14.F0(1460136816);
                zfx.b.getClass();
                o7l o7lVarJ2 = ut3.J0(o7lVar3, 0.0f, 0.0f, 0.0f, y29.H, 7);
                wceVar14.w(false);
                return o7lVarJ2;
            case 19:
                o7l o7lVar4 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar4.getClass();
                wce wceVar15 = (wce) ((rk5) obj2);
                wceVar15.F0(-150114900);
                o7l o7lVarR = phw.r(phw.c(o7lVar4, 1.0f), 156.0f);
                wceVar15.w(false);
                return o7lVarR;
            case 20:
                o7l o7lVar5 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar5.getClass();
                wce wceVar16 = (wce) ((rk5) obj2);
                wceVar16.F0(-1848558848);
                o7l o7lVarG = phw.g(phw.e(o7lVar5, 1.0f), 112.0f);
                wceVar16.w(false);
                return o7lVarG;
            case 21:
                o7l o7lVar6 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar6.getClass();
                wce wceVar17 = (wce) ((rk5) obj2);
                wceVar17.F0(1454832418);
                Object objO0 = wceVar17.o0();
                if (objO0 == qk5.a) {
                    objO0 = new cpg(b2);
                    wceVar17.R0(objO0);
                }
                o7l o7lVarZ = ln1.Z(o7lVar6, (Function1) objO0);
                wceVar17.w(false);
                return o7lVarZ;
            case 22:
                ook ookVar2 = (ook) obj;
                znk znkVar2 = (znk) obj2;
                ookVar2.getClass();
                znkVar2.getClass();
                jdq jdqVarS2 = znkVar2.S(((b96) obj3).a);
                return ook.w0(ookVar2, jdqVarS2.b, jdqVarS2.c, new c53(jdqVarS2, (byte) 16));
            case 23:
                o7l o7lVar7 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar7.getClass();
                wce wceVar18 = (wce) ((rk5) obj2);
                wceVar18.F0(-191481915);
                o7l o7lVarE2 = phw.e(o7lVar7, 1.0f);
                wceVar18.w(false);
                return o7lVarE2;
            case 24:
                o7l o7lVar8 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar8.getClass();
                wce wceVar19 = (wce) ((rk5) obj2);
                wceVar19.F0(-1385381660);
                WeakHashMap weakHashMap = p530.x;
                o7l o7lVarP = tb20.P(o7lVar8, wsy.a(wceVar19).e);
                wceVar19.w(false);
                return o7lVarP;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                o7l o7lVar9 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar9.getClass();
                wce wceVar20 = (wce) ((rk5) obj2);
                wceVar20.F0(895716169);
                mx8 mx8Var2 = zfx.a;
                o7l o7lVarN = yg8.n(o7lVar9, ry8.d.d(wceVar20), pwt.b(y29.l));
                wceVar20.w(false);
                return o7lVarN;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                v71 v71Var = (v71) obj;
                bhw bhwVar = (bhw) obj2;
                v71Var.getClass();
                ((huh) obj3).getClass();
                v71Var.f(Float.intBitsToFloat((int) (bhwVar.a >> 32)), 0.0f);
                v71Var.f(Float.intBitsToFloat((int) (bhwVar.a >> 32)), Float.MAX_VALUE);
                v71Var.f(0.0f, Float.MAX_VALUE);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                o7l o7lVar10 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar10.getClass();
                wce wceVar21 = (wce) ((rk5) obj2);
                wceVar21.F0(-1179707717);
                o7l o7lVarJ3 = ut3.J0(o7lVar10, 0.0f, 16.0f, 0.0f, 0.0f, 13);
                wceVar21.w(false);
                return o7lVarJ3;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                o7l o7lVar11 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar11.getClass();
                wce wceVar22 = (wce) ((rk5) obj2);
                wceVar22.F0(-1419563075);
                o7l o7lVarN2 = yg8.n(o7lVar11, vz4.b, bb20.k);
                wceVar22.w(false);
                return o7lVarN2;
            default:
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar23 = (wce) rk5Var12;
                if (wceVar23.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    WeakHashMap weakHashMap2 = p530.x;
                    e78.d(wceVar23, phw.g(l7lVar, uq50.j(wsy.a(wceVar23).e, wceVar23).a()));
                } else {
                    wceVar23.w0();
                }
                return Unit.a;
        }
    }
}
