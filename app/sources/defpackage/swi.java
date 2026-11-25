package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.compose.foundation.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.health.platform.client.proto.e;
import androidx.health.platform.client.proto.f;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.util.FileSize;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.map.data.service.MapLayerDownloadService;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Point;
import io.ktor.http.ContentDisposition;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class swi {
    public static final k88 A(xyg xygVar) {
        k88 k88VarR = e.r();
        k88VarR.getClass();
        l2l l2lVarA = xygVar.a();
        String str = l2lVarA.a;
        Instant instant = l2lVarA.c;
        if (!str.equals("")) {
            String str2 = l2lVarA.a;
            k88VarR.c();
            ((e) k88VarR.c).x(str2);
        }
        if (instant.isAfter(Instant.EPOCH)) {
            long epochMilli = instant.toEpochMilli();
            k88VarR.c();
            ((e) k88VarR.c).y(epochMilli);
        }
        long epochMilli2 = xygVar.c().toEpochMilli();
        k88VarR.c();
        ((e) k88VarR.c).v(epochMilli2);
        long epochMilli3 = xygVar.d().toEpochMilli();
        k88VarR.c();
        ((e) k88VarR.c).t(epochMilli3);
        ZoneOffset zoneOffsetB = xygVar.b();
        if (zoneOffsetB != null) {
            int totalSeconds = zoneOffsetB.getTotalSeconds();
            k88VarR.c();
            ((e) k88VarR.c).w(totalSeconds);
        }
        ZoneOffset zoneOffsetE = xygVar.e();
        if (zoneOffsetE != null) {
            int totalSeconds2 = zoneOffsetE.getTotalSeconds();
            k88VarR.c();
            ((e) k88VarR.c).u(totalSeconds2);
        }
        return k88VarR;
    }

    public static final int B(jdq jdqVar) {
        Integer numValueOf = Integer.valueOf(jdqVar.Z(dz.b));
        if (numValueOf.intValue() == Integer.MIN_VALUE) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : jdqVar.c;
    }

    public static final o7l C(ufx ufxVar, rk5 rk5Var) {
        o7l o7lVarN = yg8.n(l7l.b, ufxVar.a(rk5Var, 0).a, pwt.a);
        zfx.b.getClass();
        return ut3.F0(phw.n(o7lVarN, y29.H), y29.C);
    }

    public static final qm D(ycd ycdVar, Object obj) {
        return new qm(new Pair(obj, obj), ycdVar, new e6m(3, (Continuation) null, (byte) 10), (byte) 5);
    }

    public static xj1 E(lop lopVar) {
        String str;
        int iM = lopVar.m();
        if (lopVar.m() != 1684108385) {
            sm30.I("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM2 = lopVar.m();
        byte[] bArr = dk3.a;
        int i = iM2 & 16777215;
        if (i == 13) {
            str = "image/jpeg";
        } else {
            str = i == 14 ? "image/png" : null;
        }
        if (str == null) {
            cy3.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        lopVar.N(4);
        int i2 = iM - 16;
        byte[] bArr2 = new byte[i2];
        lopVar.k(bArr2, 0, i2);
        return new xj1(3, str, null, bArr2);
    }

    public static zly F(int i, lop lopVar, String str) {
        int iM = lopVar.m();
        if (lopVar.m() == 1684108385 && iM >= 22) {
            lopVar.N(10);
            int iG = lopVar.G();
            if (iG > 0) {
                String strF = fbu.f(iG, "");
                int iG2 = lopVar.G();
                if (iG2 > 0) {
                    strF = strF + "/" + iG2;
                }
                return new zly(str, null, sfg.z(strF));
            }
        }
        sm30.I("MetadataUtil", "Failed to parse index/count attribute: ".concat(gm3.c(i)));
        return null;
    }

    public static int G(lop lopVar) {
        int iM = lopVar.m();
        if (lopVar.m() == 1684108385) {
            lopVar.N(8);
            int i = iM - 16;
            if (i == 1) {
                return lopVar.z();
            }
            if (i == 2) {
                return lopVar.G();
            }
            if (i == 3) {
                return lopVar.C();
            }
            if (i == 4 && (lopVar.j() & 128) == 0) {
                return lopVar.D();
            }
        }
        sm30.I("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static r9g H(int i, String str, lop lopVar, boolean z, boolean z2) {
        int iG = G(lopVar);
        if (z2) {
            iG = Math.min(1, iG);
        }
        if (iG >= 0) {
            return z ? new zly(str, null, sfg.z(Integer.toString(iG))) : new u15("und", str, Integer.toString(iG));
        }
        sm30.I("MetadataUtil", "Failed to parse uint8 attribute: ".concat(gm3.c(i)));
        return null;
    }

    public static zly I(int i, lop lopVar, String str) {
        int iM = lopVar.m();
        if (lopVar.m() == 1684108385) {
            lopVar.N(8);
            return new zly(str, null, sfg.z(lopVar.v(iM - 16)));
        }
        sm30.I("MetadataUtil", "Failed to parse text attribute: ".concat(gm3.c(i)));
        return null;
    }

    public static final f J(String str) {
        o88 o88VarP = f.p();
        o88VarP.c();
        ((f) o88VarP.c).q(str);
        return (f) o88VarP.b();
    }

    public static final void K(m0i m0iVar, bpy bpyVar, o7l o7lVar) {
        o7lVar.getClass();
        m0i.e(m0iVar, null, null, new gh5(true, -1830456281, new xun(o7lVar, bpyVar, (byte) 16)), 3);
    }

    public static void L(int i, f2l f2lVar, nud nudVar, f2l f2lVar2, f2l... f2lVarArr) {
        if (f2lVar2 == null) {
            f2lVar2 = new f2l(new e2l[0]);
        }
        if (f2lVar != null) {
            nfg nfgVarS = sfg.s();
            for (e2l e2lVar : f2lVar.a) {
                if (knk.class.isAssignableFrom(e2lVar.getClass())) {
                    nfgVarS.b((e2l) knk.class.cast(e2lVar));
                }
            }
            ofg ofgVarX = nfgVarS.g().listIterator(0);
            while (ofgVarX.hasNext()) {
                knk knkVar = (knk) ofgVarX.next();
                if (!knkVar.a.equals("com.android.capture.fps") || i == 2) {
                    f2lVar2 = f2lVar2.a(knkVar);
                }
            }
        }
        for (f2l f2lVar3 : f2lVarArr) {
            f2lVar2 = f2lVar2.b(f2lVar3);
        }
        if (f2lVar2.a.length > 0) {
            nudVar.l = f2lVar2;
        }
    }

    public static void M(MapLayerDownloadService mapLayerDownloadService) {
        mapLayerDownloadService.stopForeground(1);
    }

    public static final x8g N(lqq lqqVar) {
        bx8 bx8Var = bx8.n;
        fx8 fx8Var = fx8.k;
        lqqVar.getClass();
        switch (mqq.a[lqqVar.ordinal()]) {
            case 1:
                mx8 mx8Var = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                return bx8Var;
            case 2:
                mx8 mx8Var3 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                return bx8Var;
            case 3:
                mx8 mx8Var5 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var6 = mx8.a;
                return ax8.p;
            case 4:
                mx8 mx8Var7 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var8 = mx8.a;
                return ax8.t;
            case 5:
                mx8 mx8Var9 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var10 = mx8.a;
                return ax8.v;
            case 6:
                mx8 mx8Var11 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var12 = mx8.a;
                return fx8Var;
            case 7:
                mx8 mx8Var13 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var14 = mx8.a;
                return kx8.w;
            case 8:
                mx8 mx8Var15 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var16 = mx8.a;
                return fx8.m;
            case 9:
                mx8 mx8Var17 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var18 = mx8.a;
                return fx8.q;
            case 10:
                mx8 mx8Var19 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var20 = mx8.a;
                return fx8Var;
            case 11:
                mx8 mx8Var21 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var22 = mx8.a;
                return gx8.f;
            case 12:
                mx8 mx8Var23 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var24 = mx8.a;
                return ex8.o;
            case 13:
                mx8 mx8Var25 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var26 = mx8.a;
                return gx8.r;
            case 14:
                mx8 mx8Var27 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var28 = mx8.a;
                return fx8Var;
            case 15:
                mx8 mx8Var29 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var30 = mx8.a;
                return ex8.G;
            case 16:
                mx8 mx8Var31 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var32 = mx8.a;
                return hx8.v;
            case 17:
                mx8 mx8Var33 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var34 = mx8.a;
                return lx8.l;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case 30:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 32:
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case SyslogConstants.LOG_NEWS /* 56 */:
                mx8 mx8Var35 = zfx.a;
                zfx.a.getClass();
                mx8 mx8Var36 = mx8.a;
                return gx8.g;
            default:
                k530.a();
                return null;
        }
    }

    public static final c4s O(isb isbVar, boolean z, boolean z2) {
        bpy bpyVar;
        uoy uoyVarE;
        sf9 sf9Var;
        long j = isbVar.a;
        bsb bsbVar = isbVar.h;
        y60 y60Var = new y60(0L, j, new x60(isbVar.b, null), isbVar.m);
        apy apyVar = new apy(isbVar.c);
        dsb dsbVar = isbVar.f;
        String strB = dsbVar.a;
        String str = dsbVar.d;
        String str2 = dsbVar.b;
        if (!StringsKt.T(strB) && !StringsKt.T(str2)) {
            strB = d6e.B(strB, ", ", str2);
        } else if (StringsKt.T(strB)) {
            if (StringsKt.T(str2)) {
                strB = !StringsKt.T(str) ? str : "";
            } else {
                strB = str2;
            }
        }
        apy apyVar2 = new apy(strB);
        double d = isbVar.i;
        apy apyVar3 = new apy(d > 0.0d ? String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : "");
        int[] iArr = bwy.a;
        int i = iArr[bsbVar.ordinal()];
        if (i == 1) {
            bpyVar = new bpy(R.string.easy);
        } else if (i == 2) {
            bpyVar = new bpy(R.string.moderate);
        } else if (i == 3) {
            bpyVar = new bpy(R.string.hard);
        } else {
            if (i != 4) {
                k530.a();
                return null;
            }
            bpyVar = new bpy(R.string.trail_difficulty_strenuous);
        }
        double d2 = isbVar.n;
        lb10 xihVar = z ? new xih(n3l.i(d2)) : new w3l(n3l.j(d2));
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.getClass();
        DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
        decimalFormat.setMaximumFractionDigits(1);
        decimalFormat.setMinimumFractionDigits(0);
        String str3 = decimalFormat.format(xihVar.getValue());
        uoy uoyVarE2 = z ? dpy.e(R.string.distance_kilometers_label, yjx.g(str3, str3)) : dpy.e(R.string.distance_miles_label, yjx.g(str3, str3));
        long j2 = isbVar.p;
        vu9 vu9Var = wu9.c;
        long jQ = wu9.q(j2, cv9.MINUTES);
        if (jQ <= 0) {
            uoyVarE = null;
        } else {
            long j3 = jQ / 60;
            int i2 = (int) (jQ % 60);
            if (j3 <= 0 || i2 <= 0) {
                uoyVarE = j3 > 0 ? dpy.e(R.string.content_card_estimate_hours, dpy.f(String.valueOf(j3))) : dpy.e(R.string.content_card_estimate_minutes, dpy.f(String.valueOf(i2)));
            } else {
                uoyVarE = dpy.e(R.string.time_hours_minutes_label, dpy.f(String.valueOf(j3)), dpy.f(String.valueOf(i2)));
            }
        }
        int i3 = iArr[bsbVar.ordinal()];
        if (i3 == 1) {
            sf9Var = sf9.Easy;
        } else if (i3 == 2) {
            sf9Var = sf9.Moderate;
        } else if (i3 == 3) {
            sf9Var = sf9.Hard;
        } else {
            if (i3 != 4) {
                k530.a();
                return r11;
            }
            sf9Var = sf9.Strenuous;
        }
        return new c4s(y60Var, apyVar, apyVar2, apyVar3, bpyVar, uoyVarE2, uoyVarE, sf9Var, isbVar.r, z2);
    }

    public static String P(xfg xfgVar) {
        int i = ((hqs) xfgVar).g;
        szr.m(i, ContentDisposition.Parameters.Size);
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i) * 8, FileSize.GB_COEFFICIENT));
        sb.append(CoreConstants.CURLY_LEFT);
        boolean z = true;
        for (Map.Entry entry : xfgVar.entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }

    public static void Q(d5n d5nVar, m4n m4nVar) {
        m4n m4nVarN = m4nVar;
        int i = 0;
        while (m4nVarN != null) {
            m4n m4nVar2 = m4nVarN.b;
            int iF = m4nVar2 != null ? m4nVar2.f() : 0;
            m4n m4nVarN2 = m4nVarN.n();
            d5nVar.i(m4nVarN, i);
            if (m4nVar2 != null && m4nVarN.b == null) {
                if (iF == m4nVar2.f()) {
                    m4nVarN = (m4n) m4nVar2.j().get(m4nVarN.c);
                } else if (m4nVarN2 == null) {
                    i--;
                    m4nVarN = m4nVar2;
                } else {
                    m4nVarN = m4nVarN2;
                }
            }
            if (m4nVarN.f() > 0) {
                m4nVarN = (m4n) m4nVarN.j().get(0);
                i++;
            } else {
                while (m4nVarN.n() == null && i > 0) {
                    d5nVar.u(m4nVarN, i);
                    m4nVarN = m4nVarN.b;
                    i--;
                }
                d5nVar.u(m4nVarN, i);
                if (m4nVarN == m4nVar) {
                    return;
                } else {
                    m4nVarN = m4nVarN.n();
                }
            }
        }
    }

    public static final void R(int i, String str, String str2) {
        str.getClass();
        StringBuilder sbS = u.s(i, "Expected ", str2, " at index ", ", but was '");
        sbS.append(str.charAt(i));
        sbS.append(CoreConstants.SINGLE_QUOTE_CHAR);
        throw new IllegalArgumentException(sbS.toString());
    }

    public static final eu20 S(lrq lrqVar, Map map) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        JsonElement jsonElement2 = lrqVar.b.get("custom_data");
        if (jsonElement2 == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null || (jsonElement = asJsonObject.get("waypointId")) == null) {
            return null;
        }
        return (eu20) map.get(Long.valueOf(jsonElement.getAsLong()));
    }

    public static final void a(dnj dnjVar, doz dozVar, rk5 rk5Var, int i) {
        int i2;
        int i3;
        pk5 pk5Var;
        boolean z;
        doz dozVar2 = dozVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(893879892);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(dnjVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(dozVar2) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            int i4 = i2 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z2 || objO0 == pk5Var2) {
                i3 = i4;
                pk5Var = pk5Var2;
                zwz zwzVar = new zwz(0, dozVar2, doz.class, "onCellServiceClick", "onCellServiceClick()V", 0, (byte) 5);
                wceVar.R0(zwzVar);
                objO0 = zwzVar;
            } else {
                i3 = i4;
                pk5Var = pk5Var2;
            }
            o7l o7lVarG0 = ut3.G0(b.c(o7lVarE, false, null, null, (Function0) ((dfh) objO0), 15), y29.G, y29.E);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            ka3 ka3Var = jy9.g;
            o7l o7lVarC = C(cy8.d, wceVar);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ofj ofjVar = ofj.p;
            boolean z3 = false;
            ofjVar.g(new l8g(R.drawable.cell_signal_none), null, null, m8g.Small, z19.d, wceVar, 3120, 4);
            wceVar.w(true);
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.I(new bpy(R.string.trail_details_cell_service_callout_title), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            vlfVar.I(new bpy(R.string.trail_details_cell_service_row_subtitle), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            evg evgVar = evg.i;
            pm9 pm9Var = dnjVar.f;
            if (i3 == 32) {
                z3 = true;
            }
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                z = true;
                zwz zwzVar2 = new zwz(0, dozVar, doz.class, "onDownloadClick", "onDownloadClick()V", 0, (byte) 6);
                wceVar.R0(zwzVar2);
                objO1 = zwzVar2;
            } else {
                z = true;
            }
            evgVar.B(pm9Var, (Function0) ((dfh) objO1), m8g.Medium, null, wceVar, 24960, 8);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            dozVar2 = dozVar;
            ofjVar.o(bx8.z, null, null, null, l29.d, wceVar, 48, 12);
            wceVar = wceVar;
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(dnjVar, dozVar2, i, (byte) 7);
        }
    }

    public static final void b(final boolean z, boolean z2, final gh5 gh5Var, rk5 rk5Var, final int i, final int i2) {
        final boolean z3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(755584616);
        int i3 = i | (wceVar.i(z) ? 4 : 2);
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.i(z2) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            z3 = i4 != 0 ? false : z2;
            ipa ipaVarA = z3 ? bpa.f(uq50.o0(300, 0, null, 6), 2).a(bpa.e(uq50.o0(300, 0, null, 6), null, 14)) : bpa.f(uq50.o0(300, 0, null, 6), 2);
            j740.g(z, null, ipaVarA, z3 ? bpa.g(uq50.o0(300, 0, null, 6), 2).a(bpa.l(uq50.o0(300, 0, null, 6), null, 14)) : bpa.g(uq50.o0(300, 0, null, 6), 2), null, gh5Var, wceVar, (i3 & 14) | 196608, 18);
        } else {
            wceVar.w0();
            z3 = z2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: j4m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    swi.b(z, z3, gh5Var, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(zhl zhlVar, gh5 gh5Var, rk5 rk5Var, int i) {
        zhl zhlVar2;
        gh5 gh5Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1369139585);
        int i2 = (wceVar.h(zhlVar) ? 4 : 2) | i;
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zhlVar2 = zhlVar;
            gh5Var2 = gh5Var;
            j740.d(zhlVar2, null, bpa.f(uq50.o0(300, 0, null, 6), 2).a(bpa.e(uq50.o0(300, 0, null, 6), null, 14)), bpa.g(uq50.o0(300, 0, null, 6), 2).a(bpa.l(uq50.o0(300, 0, null, 6), null, 14)), null, gh5Var2, wceVar, (i2 & 14) | 200064, 18);
        } else {
            zhlVar2 = zhlVar;
            gh5Var2 = gh5Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(zhlVar2, gh5Var2, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:59:0x021d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void d(a1o a1oVar, Function0 function0, rk5 rk5Var, int i) {
        pk5 pk5Var;
        boolean zJ;
        Object objO0;
        w1z w1zVar;
        boolean zJ2;
        Object objO1;
        boolean zJ3;
        Object objO2;
        boolean z;
        a1oVar.getClass();
        boolean z2 = a1oVar.a;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(774036074);
        byte b = 16;
        int i2 = i | (wceVar.h(a1oVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            w1z w1zVarV = rzi.V(wceVar);
            Unit unit = Unit.a;
            boolean z3 = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO3 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO3 == pk5Var2) {
                objO3 = new rhm(a1oVar, function0, null, b);
                wceVar.R0(objO3);
            }
            isg.k(wceVar, unit, (Function2) objO3);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            jy9 jy9Var = jy9.r;
            jy9Var.y(new apy("Refresh Offline Map Data"), null, function0, phw.e(l7lVar, 1.0f), null, !z2, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 3120, 4048);
            wceVar = wceVar;
            z0o z0oVar = a1oVar.b;
            if (z2) {
                wceVar.F0(-211805236);
                hct.k.g(0, 2, wceVar, null, z19.d);
                wceVar.w(false);
            } else {
                if (z0oVar == null) {
                    wceVar.F0(-211802750);
                    zfj.u("No offline data captured yet — tap Refresh", wceVar, 6);
                    wceVar.w(false);
                } else {
                    wceVar.F0(2024195974);
                    zfj.v(0, wceVar, z0oVar.b, z0oVar.c);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    apy apyVar = new apy("Copy Offline Report");
                    boolean zJ4 = wceVar.j(w1zVarV) | wceVar.j(z0oVar);
                    Object objO4 = wceVar.o0();
                    if (zJ4) {
                        pk5Var = pk5Var2;
                    } else {
                        pk5Var = pk5Var2;
                        if (objO4 == pk5Var) {
                        }
                        pk5 pk5Var3 = pk5Var;
                        jy9Var.y(apyVar, null, (Function0) objO4, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                        wceVar = wceVar;
                        tfg tfgVar = z0oVar.d;
                        int i3 = z0oVar.e;
                        zJ = wceVar.j(w1zVarV);
                        objO0 = wceVar.o0();
                        if (!zJ || objO0 == pk5Var3) {
                            w1zVar = w1zVarV;
                            sxn sxnVar = new sxn(1, w1zVar, w1z.class, "card", "card(Lcom/qazaqtour/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 1);
                            wceVar.R0(sxnVar);
                            objO0 = sxnVar;
                        } else {
                            w1zVar = w1zVarV;
                        }
                        zfj.t("Tile Regions", tfgVar, "No tile regions downloaded", i3, (Function1) ((dfh) objO0), false, wceVar, 390, 32);
                        tfg tfgVar2 = z0oVar.f;
                        zJ2 = wceVar.j(w1zVar);
                        objO1 = wceVar.o0();
                        if (zJ2 || objO1 == pk5Var3) {
                            sxn sxnVar2 = new sxn(1, w1zVar, w1z.class, "card", "card(Lcom/qazaqtour/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 2);
                            wceVar.R0(sxnVar2);
                            objO1 = sxnVar2;
                        }
                        zfj.t("Style Packs", tfgVar2, "No style packs downloaded", 0, (Function1) ((dfh) objO1), false, wceVar, 390, 40);
                        tfg tfgVar3 = z0oVar.g;
                        zJ3 = wceVar.j(w1zVar);
                        objO2 = wceVar.o0();
                        if (zJ3 || objO2 == pk5Var3) {
                            sxn sxnVar3 = new sxn(1, w1zVar, w1z.class, "card", "card(Lcom/qazaqtour/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 3);
                            wceVar.R0(sxnVar3);
                            objO2 = sxnVar3;
                        }
                        zfj.t("Mapbox Storage On Disk", tfgVar3, "No Mapbox directories found", 0, (Function1) ((dfh) objO2), false, wceVar, 390, 40);
                        z = true;
                        zfj.w("Tile store load failures", z0oVar.j, true, wceVar, 390);
                        zfj.w("Read errors", z0oVar.k, true, wceVar, 390);
                        zfj.w("In Mapbox, no DB row (expected for some park downloads)", z0oVar.h, false, wceVar, 390);
                        zfj.w("In DB, no Mapbox region", z0oVar.i, false, wceVar, 390);
                        wceVar.w(false);
                    }
                    objO4 = new o0o(w1zVarV, z0oVar, (byte) 2);
                    wceVar.R0(objO4);
                    pk5 pk5Var4 = pk5Var;
                    jy9Var.y(apyVar, null, (Function0) objO4, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    wceVar = wceVar;
                    tfg tfgVar4 = z0oVar.d;
                    int i4 = z0oVar.e;
                    zJ = wceVar.j(w1zVarV);
                    objO0 = wceVar.o0();
                    if (zJ) {
                        w1zVar = w1zVarV;
                        sxn sxnVar4 = new sxn(1, w1zVar, w1z.class, "card", "card(Lcom/qazaqtour/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 1);
                        wceVar.R0(sxnVar4);
                        objO0 = sxnVar4;
                    } else {
                        w1zVar = w1zVarV;
                        sxn sxnVar5 = new sxn(1, w1zVar, w1z.class, "card", "card(Lcom/qazaqtour/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 1);
                        wceVar.R0(sxnVar5);
                        objO0 = sxnVar5;
                    }
                    zfj.t("Tile Regions", tfgVar4, "No tile regions downloaded", i4, (Function1) ((dfh) objO0), false, wceVar, 390, 32);
                    tfg tfgVar5 = z0oVar.f;
                    zJ2 = wceVar.j(w1zVar);
                    objO1 = wceVar.o0();
                    if (zJ2) {
                        sxn sxnVar6 = new sxn(1, w1zVar, w1z.class, "card", "card(Lcom/qazaqtour/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 2);
                        wceVar.R0(sxnVar6);
                        objO1 = sxnVar6;
                    } else {
                        sxn sxnVar7 = new sxn(1, w1zVar, w1z.class, "card", "card(Lcom/qazaqtour/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 2);
                        wceVar.R0(sxnVar7);
                        objO1 = sxnVar7;
                    }
                    zfj.t("Style Packs", tfgVar5, "No style packs downloaded", 0, (Function1) ((dfh) objO1), false, wceVar, 390, 40);
                    tfg tfgVar6 = z0oVar.g;
                    zJ3 = wceVar.j(w1zVar);
                    objO2 = wceVar.o0();
                    if (zJ3) {
                        sxn sxnVar8 = new sxn(1, w1zVar, w1z.class, "card", "card(Lcom/qazaqtour/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 3);
                        wceVar.R0(sxnVar8);
                        objO2 = sxnVar8;
                    } else {
                        sxn sxnVar9 = new sxn(1, w1zVar, w1z.class, "card", "card(Lcom/qazaqtour/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 3);
                        wceVar.R0(sxnVar9);
                        objO2 = sxnVar9;
                    }
                    zfj.t("Mapbox Storage On Disk", tfgVar6, "No Mapbox directories found", 0, (Function1) ((dfh) objO2), false, wceVar, 390, 40);
                    z = true;
                    zfj.w("Tile store load failures", z0oVar.j, true, wceVar, 390);
                    zfj.w("Read errors", z0oVar.k, true, wceVar, 390);
                    zfj.w("In Mapbox, no DB row (expected for some park downloads)", z0oVar.h, false, wceVar, 390);
                    zfj.w("In DB, no Mapbox region", z0oVar.i, false, wceVar, 390);
                    wceVar.w(false);
                }
                wceVar.w(z);
            }
            z = true;
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(a1oVar, function0, i, (byte) 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x010c  */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0119  */
    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    public static final void e(Function1 function1, View view, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        pk5 pk5Var;
        boolean z;
        boolean z2;
        Object objO0;
        boolean zJ;
        Object objO1;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1665407920);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(view) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO2 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO2 == pk5Var2) {
                objO2 = new SnapshotStateList();
                wceVar.R0(objO2);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objO2;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Resources resources = (Resources) wceVar.n(AndroidCompositionLocals_androidKt.c);
            Resources.Theme theme = context.getTheme();
            ThreadLocal threadLocal = gbt.a;
            long jB = uq50.b(resources.getColor(R.color.custom_routes_free_draw_line_color, theme));
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            l7l l7lVar = l7l.b;
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            boolean zG = wceVar.g(jB);
            Object objO3 = wceVar.o0();
            if (zG) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO3 == pk5Var) {
                }
                o41.a(6, wceVar, o7lVarD2, (Function1) objO3);
                o7l o7lVarD3 = phw.d(l7lVar, 1.0f);
                boolean zJ2 = wceVar.j(view);
                if ((i2 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = zJ2 | z;
                objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var) {
                    objO0 = new voi((Object) view, (Object) function1, (Object) snapshotStateList, (byte) 18);
                    wceVar.R0(objO0);
                }
                Function1 function2 = (Function1) objO0;
                zJ = wceVar.j(view);
                objO1 = wceVar.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new x2e(view, (byte) 2);
                    wceVar.R0(objO1);
                }
                szr.b(function2, o7lVarD3, (Function1) objO1, wceVar, 48, 0);
                wceVar.w(true);
            }
            objO3 = new bz0((Object) snapshotStateList, jB, (byte) 16);
            wceVar.R0(objO3);
            o41.a(6, wceVar, o7lVarD2, (Function1) objO3);
            o7l o7lVarD4 = phw.d(l7lVar, 1.0f);
            boolean zJ3 = wceVar.j(view);
            if ((i2 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            z2 = zJ3 | z;
            objO0 = wceVar.o0();
            if (z2) {
                objO0 = new voi((Object) view, (Object) function1, (Object) snapshotStateList, (byte) 18);
                wceVar.R0(objO0);
            } else {
                objO0 = new voi((Object) view, (Object) function1, (Object) snapshotStateList, (byte) 18);
                wceVar.R0(objO0);
            }
            Function1 function3 = (Function1) objO0;
            zJ = wceVar.j(view);
            objO1 = wceVar.o0();
            if (zJ) {
                objO1 = new x2e(view, (byte) 2);
                wceVar.R0(objO1);
            } else {
                objO1 = new x2e(view, (byte) 2);
                wceVar.R0(objO1);
            }
            szr.b(function3, o7lVarD4, (Function1) objO1, wceVar, 48, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m(function1, view, o7lVar, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r13v12, types: [wce] */
    /* JADX WARN: Type inference failed for: r13v13, types: [wce] */
    /* JADX WARN: Type inference failed for: r13v15, types: [wce] */
    /* JADX WARN: Type inference failed for: r13v16, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r13v17, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r13v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r13v20, types: [wce] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v7, types: [wce] */
    /* JADX WARN: Type inference failed for: r13v9, types: [wce] */
    /* JADX WARN: Type inference failed for: r17v10, types: [rk5] */
    /* JADX WARN: Type inference failed for: r17v6, types: [rk5] */
    /* JADX WARN: Type inference failed for: r17v8, types: [rk5] */
    /* JADX WARN: Type inference failed for: r17v9, types: [rk5] */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v10, types: [vlf] */
    /* JADX WARN: Type inference failed for: r6v15, types: [vlf] */
    /* JADX WARN: Type inference failed for: r6v16, types: [vlf] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r7v23, types: [ofj] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24, types: [int] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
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
    public static final void f(td30 td30Var, Function0 function0, rk5 rk5Var, int i) {
        ?? r13;
        td30 td30Var2;
        qa0 qa0Var;
        vuh vuhVar;
        wa1 wa1Var;
        yfx yfxVar;
        ?? r4;
        ?? r14;
        ?? r6;
        ?? r15;
        float f;
        ja3 ja3Var;
        h42 h42Var;
        wa1 wa1Var2;
        yfx yfxVar2;
        qa0 qa0Var2;
        wa1 wa1Var3;
        l7l l7lVar;
        ?? r9;
        ?? r16;
        ?? r7;
        int i2;
        float f2;
        ?? r10;
        ?? r17;
        td30 td30Var3 = td30Var;
        ja3 ja3Var2 = jy9.l;
        h42 h42Var2 = al6.b;
        ia3 ia3Var = jy9.o;
        vlf vlfVar = vlf.u;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1529334185);
        int i3 = (i & 48) == 0 ? (wceVar.h(td30Var3) ? 32 : 16) | i : i;
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        int i4 = i & 3072;
        l7l l7lVar2 = l7l.b;
        if (i4 == 0) {
            i3 |= wceVar.h(l7lVar2) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1169) != 1168)) {
            jy9 jy9Var = al6.f;
            ia3 ia3Var2 = jy9.p;
            o7l o7lVarD = phw.d(l7lVar2, 1.0f);
            x05 x05VarA = v05.a(jy9Var, ia3Var2, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var4 = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var4);
            wa1 wa1Var5 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var6 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var6);
            qa0 qa0Var3 = ik5.k;
            h7z.e(wceVar, qa0Var3);
            wa1 wa1Var7 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var7);
            o7l o7lVarN = jq6.n(1.0f, phw.e(l7lVar2, 1.0f), false);
            zfx.b.getClass();
            o7l o7lVarI = hzg.i(o7lVarN, pwt.b(y29.m));
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarI);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var4);
            h7z.f(wceVar, q2qVarP2, wa1Var5);
            u.A(iHashCode2, wceVar, wa1Var6, wceVar, qa0Var3);
            h7z.f(wceVar, o7lVarF2, wa1Var7);
            tc30 tc30Var = td30Var3.e;
            ce30 ce30Var = td30Var3.b;
            yfx yfxVar3 = ce30Var.e;
            String str = tc30Var.a;
            String str2 = tc30Var.b;
            yh6 yh6Var = ofj.g;
            fk3 fk3Var = fk3.a;
            o7l o7lVarB = fk3Var.b(l7lVar2);
            int i5 = i3 & 896;
            boolean z = i5 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new zik(function0, (byte) 5);
                wceVar.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            boolean z2 = i5 == 256;
            Object objO1 = wceVar.o0();
            byte b = 6;
            if (z2 || objO1 == pk5Var) {
                objO1 = new zik(function0, b);
                wceVar.R0(objO1);
            }
            ce30 ce30Var2 = ce30Var;
            p45.b(str, str2, o7lVarB, null, null, function1, (Function1) objO1, yh6Var, wceVar, 0, 6, 64120);
            wce wceVar2 = wceVar;
            float f3 = y29.G;
            j42 j42Var = new j42(f3, true, new b31((byte) 25));
            o7l o7lVarC = u84.C(wceVar2, fk3Var.b(l7lVar2));
            float f4 = y29.H;
            o7l o7lVarG0 = ut3.G0(o7lVarC, f3, f4);
            x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar2, 0);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarG0);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar2);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, wa1Var4);
            h7z.f(wceVar2, q2qVarP3, wa1Var5);
            u.A(iHashCode3, wceVar2, wa1Var6, wceVar2, qa0Var3);
            h7z.f(wceVar2, o7lVarF3, wa1Var7);
            cpy cpyVar = td30Var.c;
            if (cpyVar == null) {
                wceVar2.F0(1733657747);
                wceVar2.w(false);
                vuhVar = vuhVar2;
                td30Var2 = td30Var;
                qa0Var = qa0Var3;
                r4 = 0;
                wa1Var = wa1Var7;
                r6 = vlfVar;
                yfxVar = yfxVar3;
                r14 = wceVar2;
            } else {
                wceVar2.F0(1733657748);
                vlf vlfVar2 = vlfVar;
                td30Var2 = td30Var;
                qa0Var = qa0Var3;
                vuhVar = vuhVar2;
                wa1Var = wa1Var7;
                yfxVar = yfxVar3;
                r4 = 0;
                vlfVar2.I(cpyVar, new e0g(ia3Var), null, yfxVar, uiy.Size100, 0, 0, null, null, null, wceVar2, 24576, 0, 996);
                wce wceVar3 = wceVar2;
                Unit unit = Unit.a;
                wceVar3.w(false);
                r6 = vlfVar2;
                r14 = wceVar3;
            }
            cpy cpyVar2 = td30Var2.d;
            if (cpyVar2 == null) {
                r14.F0(1734032475);
                r14.w(r4);
                r15 = r14;
            } else {
                r14.F0(1734032476);
                ?? r18 = r14;
                r6.y(cpyVar2, null, null, yfxVar, riy.Size500, null, null, 0, 0, null, r18, 24576, 0, 998);
                ?? r19 = r18;
                Unit unit2 = Unit.a;
                r19.w(r4);
                r15 = r19;
            }
            r15.w(true);
            r15.w(true);
            hct hctVar = al6.g;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            x05 x05VarA3 = v05.a(hctVar, ia3Var, r15, 6);
            int iHashCode4 = Long.hashCode(r15.T);
            q2q q2qVarP4 = r15.p();
            o7l o7lVarF4 = e78.F(r15, uvhVar);
            r15.J0();
            if (r15.S) {
                r15.o(vuhVar);
            } else {
                r15.U0();
            }
            h7z.f(r15, x05VarA3, wa1Var4);
            h7z.f(r15, q2qVarP4, wa1Var5);
            qa0 qa0Var4 = qa0Var;
            u.A(iHashCode4, r15, wa1Var6, r15, qa0Var4);
            wa1 wa1Var8 = wa1Var;
            h7z.f(r15, o7lVarF4, wa1Var8);
            cpy cpyVar3 = td30Var2.f;
            if (cpyVar3 == null) {
                r15.F0(-1396567091);
                r15.w(r4);
                ja3Var = ja3Var2;
                wa1Var2 = wa1Var6;
                wa1Var3 = wa1Var8;
                qa0Var2 = qa0Var4;
                h42Var = h42Var2;
                yfxVar2 = yfxVar;
                l7lVar = l7lVar2;
                r9 = r4;
                f = f4;
                r7 = r6;
                r16 = r15;
            } else {
                r15.F0(-1396567090);
                idu iduVarA = hdu.a(h42Var2, ja3Var2, r15, r4);
                int iHashCode5 = Long.hashCode(r15.T);
                q2q q2qVarP5 = r15.p();
                ?? r20 = r6;
                o7l o7lVarF5 = e78.F(r15, r2);
                r15.J0();
                if (r15.S) {
                    r15.o(vuhVar);
                } else {
                    r15.U0();
                }
                h7z.f(r15, iduVarA, wa1Var4);
                h7z.f(r15, q2qVarP5, wa1Var5);
                u.A(iHashCode5, r15, wa1Var6, r15, qa0Var4);
                h7z.f(r15, o7lVarF5, wa1Var8);
                f = f4;
                o7l o7lVarR = phw.r(r2, f);
                mok mokVarC2 = rj3.c(ka3Var, false);
                int iHashCode6 = Long.hashCode(r15.T);
                q2q q2qVarP6 = r15.p();
                o7l o7lVarF6 = e78.F(r15, o7lVarR);
                r15.J0();
                if (r15.S) {
                    r15.o(vuhVar);
                } else {
                    r15.U0();
                }
                h7z.f(r15, mokVarC2, wa1Var4);
                h7z.f(r15, q2qVarP6, wa1Var5);
                u.A(iHashCode6, r15, wa1Var6, r15, qa0Var4);
                h7z.f(r15, o7lVarF6, wa1Var8);
                ?? r8 = ofj.p;
                mx8 mx8Var = mx8.a;
                ja3Var = ja3Var2;
                r8.h(ex8.k, null, null, m8g.Small, xy8.d, r15, 3120, 4);
                r15.w(true);
                ?? r11 = r20;
                ?? r110 = r15;
                h42Var = h42Var2;
                wa1Var2 = wa1Var6;
                yfxVar2 = yfxVar;
                qa0Var2 = qa0Var4;
                wa1Var3 = wa1Var8;
                l7lVar = r2;
                r11.I(cpyVar3, ut3.J0(r2, 0.0f, 0.0f, f, 0.0f, 11), null, yfxVar2, uiy.Size300, 0, 0, null, null, null, r110, 24576, 0, 996);
                ?? r111 = r110;
                r111.w(true);
                Unit unit3 = Unit.a;
                r9 = 0;
                r111.w(false);
                r7 = r11;
                r16 = r111;
            }
            cpy cpyVar4 = td30Var2.g;
            if (cpyVar4 == null) {
                r16.F0(-1395579028);
                r16.w(r9);
                i2 = 2;
                f2 = 0.0f;
                r10 = r9;
                r17 = r16;
            } else {
                r16.F0(-1395579027);
                ?? r112 = r16;
                i2 = 2;
                f2 = 0.0f;
                r7.I(cpyVar4, ut3.H0(l7lVar, f, 0.0f, 2), null, yfxVar2, uiy.Size200, 0, 0, null, null, null, r112, 24576, 0, 996);
                ?? r113 = r112;
                Unit unit4 = Unit.a;
                r10 = 0;
                r113.w(false);
                r17 = r113;
            }
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), f, f2, i2);
            idu iduVarA2 = hdu.a(h42Var, ja3Var, r17, r10);
            int iHashCode7 = Long.hashCode(r17.T);
            q2q q2qVarP7 = r17.p();
            o7l o7lVarF7 = e78.F(r17, o7lVarH0);
            r17.J0();
            if (r17.S) {
                r17.o(vuhVar);
            } else {
                r17.U0();
            }
            h7z.f(r17, iduVarA2, wa1Var4);
            h7z.f(r17, q2qVarP7, wa1Var5);
            u.A(iHashCode7, r17, wa1Var2, r17, qa0Var2);
            h7z.f(r17, o7lVarF7, wa1Var3);
            r17.F0(-1166113516);
            td30Var3 = td30Var;
            ?? r114 = r17;
            for (sd30 sd30Var : td30Var3.h.b) {
                uvh uvhVar2 = new uvh(1.0f, true);
                ia3 ia3Var3 = ia3Var;
                x05 x05VarA4 = v05.a(al6.d, ia3Var3, r114, 0);
                int iHashCode8 = Long.hashCode(r114.T);
                q2q q2qVarP8 = r114.p();
                o7l o7lVarF8 = e78.F(r114, uvhVar2);
                jk5.j0.getClass();
                vuh vuhVar3 = ik5.b;
                r114.J0();
                if (r114.S) {
                    r114.o(vuhVar3);
                } else {
                    r114.U0();
                }
                h7z.f(r114, x05VarA4, ik5.g);
                h7z.f(r114, q2qVarP8, ik5.f);
                h7z.b(r114, Integer.valueOf(iHashCode8), ik5.j);
                h7z.e(r114, ik5.k);
                h7z.f(r114, o7lVarF8, ik5.d);
                ia3Var = ia3Var3;
                ?? r115 = r114;
                r7.I(sd30Var.a, null, null, yfxVar2, uiy.Size200, 2, 1, null, null, null, r115, 1794048, 0, 902);
                yfx yfxVar4 = yfxVar2;
                apy apyVar = sd30Var.b;
                ce30 ce30Var3 = ce30Var2;
                ufx ufxVar = ce30Var3.f;
                r7.I(apyVar, null, null, ufxVar == null ? yfxVar4 : ufxVar, uiy.Size50, 2, 1, null, null, null, r115, 1794048, 0, 902);
                ?? r116 = r115;
                r116.w(true);
                ce30Var2 = ce30Var3;
                yfxVar2 = yfxVar4;
                r114 = r116;
            }
            r114.w(false);
            r114.w(true);
            r114.w(true);
            r114.w(true);
            r13 = r114;
        } else {
            wceVar.w0();
            r13 = wceVar;
        }
        f6s f6sVarE = r13.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(td30Var3, function0, i);
        }
    }

    public static final void g(long j, aqu aquVar, Function1 function1, rk5 rk5Var, int i) {
        Class cls;
        aquVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1173248329);
        int i2 = i | (wceVar.g(j) ? 4 : 2) | (wceVar.j(aquVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            zpu zpuVarA = aquVar.a((iqu) wceVar.n(n7j.a), ut3.X(new Pair("REMOTE_ID", Long.valueOf(j)), new Pair("REPORT_TYPE", xy9.TRAIL)));
            ol20 ol20VarA = r7j.a(wceVar);
            if (ol20VarA == null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            Continuation continuation = null;
            s5t s5tVar = (s5t) s9j.A(ol20VarA, tos.a.b(s5t.class), null, zpuVarA, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(s5tVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new sno(s5tVar, continuation, (byte) 15);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            int i3 = i2 & 896;
            boolean z = i3 == 256;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new jrr(function1, (byte) 11);
                wceVar.R0(objO1);
            }
            yg8.b(0, 1, wceVar, (Function0) objO1, false);
            uhl uhlVarU = hvo.u(s5tVar.f, wceVar, 0);
            uhl uhlVarU2 = hvo.u(s5tVar.g, wceVar, 0);
            x5t x5tVar = (x5t) uhlVarU.getValue();
            l5t l5tVar = (l5t) uhlVarU2.getValue();
            boolean zJ2 = wceVar.j(s5tVar);
            Object objO2 = wceVar.o0();
            if (zJ2 || objO2 == pk5Var) {
                cls = s5t.class;
                mth mthVar = new mth(2, s5tVar, cls, "sendReport", "sendReport(Ljava/lang/String;Ljava/util/List;)V", 0, (byte) 23);
                wceVar.R0(mthVar);
                objO2 = mthVar;
            } else {
                cls = s5t.class;
            }
            Function2 function2 = (Function2) ((dfh) objO2);
            boolean zJ3 = wceVar.j(s5tVar);
            Object objO3 = wceVar.o0();
            if (zJ3 || objO3 == pk5Var) {
                pbs pbsVar = new pbs(0, s5tVar, cls, "onBackClick", "onBackClick()V", 0, (byte) 14);
                wceVar.R0(pbsVar);
                objO3 = pbsVar;
            }
            Function0 function0 = (Function0) ((dfh) objO3);
            boolean zJ4 = wceVar.j(s5tVar);
            Object objO4 = wceVar.o0();
            if (zJ4 || objO4 == pk5Var) {
                pbs pbsVar2 = new pbs(0, s5tVar, cls, "resetErrorDialog", "resetErrorDialog()V", 0, (byte) 15);
                wceVar.R0(pbsVar2);
                objO4 = pbsVar2;
            }
            Function0 function3 = (Function0) ((dfh) objO4);
            boolean zH = wceVar.h(uhlVarU) | (i3 == 256);
            Object objO5 = wceVar.o0();
            if (zH || objO5 == pk5Var) {
                objO5 = new bq5(function1, uhlVarU, (byte) 8);
                wceVar.R0(objO5);
            }
            lwi.w(x5tVar, l5tVar, function2, function0, function3, (Function0) objO5, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d51(j, aquVar, function1, i);
        }
    }

    public static final void h(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-769505457);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            function1 = function0;
            syi.i(function1, "Search Nearby", c0f.e, c0f.f, wceVar, (i3 & 14) | 28080, 0);
            o7lVar = l7l.b;
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ru7(function1, o7lVar, i, b);
        }
    }

    public static final void i(String str, Function2 function2, rk5 rk5Var, int i) {
        int i2;
        str.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1426664958);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function2) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wxr wxrVar = (wxr) al6.L0(new Object[]{null}, wxr.B, new ya20("overlay.slopeAngle", new nln(d6e.B("https://", str, "/wmts/overlay/slopeAngle/{z}/{x}/{y}"), (byte) 23), 200.0d), wceVar, 0);
            pgj.j("overlay.slopeAngle", 8L, 19L, function2, false, null, wceVar, ((i2 << 6) & 7168) | 438, 48);
            Object objD = d6e.d(-1064542226, -492369756, wceVar);
            if (objD == qk5.a) {
                objD = new mxr();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            mxr mxrVar = (mxr) objD;
            ((nqw) mxrVar.v).setValue(new rl9(0.35d));
            Unit unit = Unit.a;
            egj.y(wxrVar, "overlay.slopeAngle", mxrVar, wceVar, 56);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fuf(str, function2, i, (byte) 1);
        }
    }

    public static final void j(final tfg tfgVar, final yfx yfxVar, o7l o7lVar, float f, rk5 rk5Var, int i) {
        o7l o7lVar2;
        float f2;
        float f3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1228479415);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(yfxVar) ? 32 : 16) | 1024;
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.y0();
            if ((i & 1) == 0 || wceVar.R()) {
                f3 = y29.E;
            } else {
                wceVar.w0();
                f3 = f;
            }
            wceVar.x();
            List listJ = iz4.j(szr.K(-1759363704, wceVar, new wu1(tfgVar, HttpConstants.CR)), szr.K(712416329, wceVar, new Function2() { // from class: c5x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b;
                    tfg tfgVar2 = tfgVar;
                    switch (b3) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                Iterator it = tfgVar2.b.iterator();
                                while (it.hasNext()) {
                                    vlf.u.y(((zd30) it.next()).a, null, null, yfxVar, riy.Size500, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                                }
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                for (zd30 zd30Var : tfgVar2.b) {
                                    if (zd30Var.b == null) {
                                        wceVar3.F0(-1355550587);
                                        e78.d(wceVar3, l7l.b);
                                        wceVar3.w(false);
                                    } else {
                                        wceVar3.F0(-1355424944);
                                        vlf.u.I(zd30Var.b, null, new uhy(6), yfxVar, uiy.Size100, 2, 2, null, null, null, wceVar3, 1794048, 0, 898);
                                        wceVar3.w(false);
                                    }
                                }
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), szr.K(-1110770934, wceVar, new Function2() { // from class: c5x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b2;
                    tfg tfgVar2 = tfgVar;
                    switch (b3) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                Iterator it = tfgVar2.b.iterator();
                                while (it.hasNext()) {
                                    vlf.u.y(((zd30) it.next()).a, null, null, yfxVar, riy.Size500, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                                }
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                for (zd30 zd30Var : tfgVar2.b) {
                                    if (zd30Var.b == null) {
                                        wceVar3.F0(-1355550587);
                                        e78.d(wceVar3, l7l.b);
                                        wceVar3.w(false);
                                    } else {
                                        wceVar3.F0(-1355424944);
                                        vlf.u.I(zd30Var.b, null, new uhy(6), yfxVar, uiy.Size100, 2, 2, null, null, null, wceVar3, 1794048, 0, 898);
                                        wceVar3.w(false);
                                    }
                                }
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }));
            boolean zE = wceVar.e(f3);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zE || objO0 == pk5Var) {
                objO0 = new d5x(f3);
                wceVar.R0(objO0);
            }
            ycl yclVar = (ycl) objO0;
            gh5 gh5Var = new gh5(true, 1271844412, new xn1(listJ, b2));
            boolean zH = wceVar.h(yclVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new zcl(yclVar);
                wceVar.R0(objO1);
            }
            mok mokVar = (mok) objO1;
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7lVar2 = o7lVar;
            o7l o7lVarF = e78.F(wceVar, o7lVar2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i(0, gh5Var, wceVar, true);
            f2 = f3;
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
            f2 = f;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wrh(tfgVar, yfxVar, o7lVar2, f2, i);
        }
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
    public static final void k(ae30 ae30Var, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        boolean z;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(900278127);
        if ((i & 48) == 0) {
            i2 = (wceVar.h(ae30Var) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        int i3 = i & 3072;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1169) != 1168)) {
            Unit unit = Unit.a;
            boolean z2 = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new mc5(function0, null, (byte) 18);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.H;
            float f2 = y29.G;
            o7l o7lVarG0 = ut3.G0(o7lVarD, f2, f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            cpy cpyVar = ae30Var.c;
            if (cpyVar == null) {
                wceVar.F0(-2146731381);
                wceVar.w(false);
                z = true;
            } else {
                wceVar.F0(-2146731380);
                z = true;
                vlf.u.I(cpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f2, 7), null, ae30Var.b.e, uiy.Size300, 0, 0, null, null, null, wceVar, 24576, 0, 996);
                wceVar.w(false);
            }
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1196659089, wceVar, new r1x(ae30Var, (byte) 4)), wceVar, 3120, 4);
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(ae30Var, function0, i);
        }
    }

    public static final void l(omx omxVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar;
        omxVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1217139718);
        byte b = 2;
        byte b2 = 4;
        int i2 = (wceVar2.h(omxVar) ? 4 : 2) | i | (wceVar2.j(function1) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            j7i j7iVar = j7i.ON_RESUME;
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new vlx(function1, b);
                wceVar2.R0(objO0);
            }
            d0f.h(j7iVar, null, (Function0) objO0, wceVar2, 6);
            o7l o7lVarZ = o41.Z(l7l.b);
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            rtu.a(o7lVarZ, null, szr.K(-1044232821, wceVar2, new s5p(function1, (byte) 12)), null, null, null, 0, false, null, 0.0f, 0L, 0L, 0L, py8.d.d(wceVar2), 0L, szr.K(-1579878076, wceVar2, new x9w(omxVar, function1, b2)), wceVar, 384, 98298);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(omxVar, function1, i, (byte) 17);
        }
    }

    public static final void m(t7k t7kVar, String str, rk5 rk5Var, int i) {
        int i2;
        t7kVar.getClass();
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1656444817);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.j(t7kVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(str) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            String strB = t7kVar.b();
            wxr wxrVar = (wxr) al6.L0(new Object[]{strB}, wxr.B, new ya20("overlay.temperature", new agy(u.k("https://", str, "/wmts/weather/", strB, "/temperature/{z}/{x}/{y}.webp"), b2), 500.0d), wceVar, 0);
            Object objD = d6e.d(-1064542226, -492369756, wceVar);
            if (objD == qk5.a) {
                objD = new mxr();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            mxr mxrVar = (mxr) objD;
            ((nqw) mxrVar.v).setValue(new rl9(0.55d));
            Unit unit = Unit.a;
            egj.y(wxrVar, "overlay.temperature", mxrVar, wceVar, 56);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yxq(t7kVar, str, i, b);
        }
    }

    public static final void n(p900 p900Var, dnj dnjVar, doz dozVar, o7l o7lVar, rk5 rk5Var, int i) {
        doz dozVar2;
        wce wceVar;
        l7l l7lVar;
        wce wceVar2;
        o7l o7lVar2;
        float f;
        int i2;
        float f2;
        boolean z;
        boolean z2;
        jy9 jy9Var = jy9.t;
        dnjVar.getClass();
        boolean z3 = dnjVar.b;
        dozVar.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(925546302);
        int i3 = i | (wceVar3.h(p900Var) ? 4 : 2) | (wceVar3.h(dnjVar) ? 32 : 16) | (wceVar3.e(24.0f) ? 2048 : 1024) | (wceVar3.h(o7lVar) ? 16384 : 8192);
        byte b = 0;
        if (!wceVar3.t0(i3 & 1, (i3 & 9363) != 9362)) {
            dozVar2 = dozVar;
            wceVar = wceVar3;
            wceVar.w0();
        } else if (p900Var != null || z3) {
            wceVar3.F0(-739808686);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, ik5.g);
            h7z.f(wceVar3, q2qVarP, ik5.f);
            h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar3, ik5.k);
            h7z.f(wceVar3, o7lVarF, ik5.d);
            l7l l7lVar2 = l7l.b;
            if (p900Var == null) {
                wceVar3.F0(-1277378476);
                wceVar3.w(false);
                dozVar2 = dozVar;
                l7lVar = l7lVar2;
                f = 24.0f;
                f2 = 0.0f;
                i2 = 2;
                z = true;
                wceVar = wceVar3;
            } else {
                wceVar3.F0(-1277378475);
                jy9Var.C(ut3.H0(l7lVar2, 24.0f, 0.0f, 2), null, 0.0f, wceVar3, 0, 6);
                l7lVar = l7lVar2;
                e0t e0tVar = e0t.u;
                cpy cpyVar = p900Var.c;
                cpy cpyVar2 = p900Var.d;
                x8g x8gVar = p900Var.a;
                m8g m8gVar = m8g.Small;
                mx8 mx8Var = zfx.a;
                x5y x5yVar = new x5y(x8gVar, null, C(ly8.d, wceVar3), m8gVar, e29.d, 34);
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8 bx8Var = bx8.z;
                boolean zH = wceVar3.h(p900Var);
                Object objO0 = wceVar3.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = new yxz(dozVar, p900Var, b);
                    wceVar3.R0(objO0);
                }
                o7l o7lVarC = b.c(l7lVar, false, null, null, (Function0) objO0, 15);
                Object objO1 = wceVar3.o0();
                if (objO1 == pk5Var) {
                    o7lVar2 = o7lVarC;
                    wceVar2 = wceVar3;
                    zwz zwzVar = new zwz(0, dozVar, doz.class, "onPermitViewed", "onPermitViewed()V", 0, (byte) 7);
                    dozVar2 = dozVar;
                    wceVar2.R0(zwzVar);
                    objO1 = zwzVar;
                } else {
                    dozVar2 = dozVar;
                    wceVar2 = wceVar3;
                    o7lVar2 = o7lVarC;
                }
                f = 24.0f;
                i2 = 2;
                f2 = 0.0f;
                wce wceVar4 = wceVar2;
                z = true;
                e0tVar.e(cpyVar, x5yVar, oy2.C(o7lVar2, null, (Function0) ((dfh) objO1)), 0, cpyVar2, bx8Var, null, null, wceVar4, 0, 424);
                wceVar = wceVar4;
                wceVar.w(false);
            }
            if (z3) {
                wceVar.F0(-1276283741);
                jy9Var.C(ut3.H0(l7lVar, f, f2, i2), null, 0.0f, wceVar, 0, 6);
                a(dnjVar, dozVar2, wceVar, (i3 >> 3) & 126);
                z2 = false;
                wceVar.w(false);
            } else {
                z2 = false;
                wceVar.F0(-1276083853);
                wceVar.w(false);
            }
            wceVar.w(z);
            wceVar.w(z2);
        } else {
            wceVar3.F0(-738438300);
            wceVar3.w(false);
            dozVar2 = dozVar;
            wceVar = wceVar3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cmz(p900Var, dnjVar, dozVar2, o7lVar, i, (byte) 1);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void o(wl00 wl00Var, Function0 function0, o7l o7lVar, boolean z, rk5 rk5Var, int i) {
        wl00 wl00Var2;
        int i2;
        wce wceVar;
        a0t a0tVar = a0t.g;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-817685689);
        if ((i & 6) == 0) {
            wl00Var2 = wl00Var;
            i2 = (wceVar2.h(wl00Var2) ? 4 : 2) | i;
        } else {
            wl00Var2 = wl00Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.i(z) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = 2131232533;
            if (z) {
                wceVar2.F0(1380390721);
                float f = hw9.a;
                a0tVar.z(new bpy(R.string.map_layer_menu_option_extra_community_heatmap_title), new bpy(R.string.accessibility_image_of_map_inset_action), function0, o7lVar, null, new ew9(i3), null, null, 0, false, false, true, 0.0f, 0.0f, wceVar2, (i2 << 3) & 8064, 432, 10192);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                wceVar2.F0(1380817343);
                float f2 = hw9.a;
                a0tVar.K(new bpy(R.string.map_layer_menu_option_extra_community_heatmap_title), new bpy(R.string.accessibility_image_of_map_inset_action), function0, o7lVar, new ew9(i3), 0, false, false, true, 0.0f, 0.0f, wceVar2, (i2 << 3) & 8064);
                wceVar = wceVar2;
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) wl00Var2, (Object) function0, (Object) o7lVar, z, i, (byte) 27);
        }
    }

    public static final void p(a210 a210Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        a210Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2038693431);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(a210Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1595244223, wceVar, new zgy(function0, (Object) o7lVar, (Object) a210Var, (byte) 23)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(a210Var, function0, o7lVar, i, (byte) 7);
        }
    }

    public static final void q(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1965414712);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Unit unit = Unit.a;
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new mc5(function0, null, (byte) 21);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), !szr.D(wceVar), null, szr.K(156501102, wceVar, new fgp(function1, (byte) 29)), wceVar, 3072, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function1, i, (byte) 12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v21, types: [esq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r8v1, types: [rk5, wce] */
    public static final void r(tfg tfgVar, n9g n9gVar, fu20 fu20Var, rk5 rk5Var, int i) {
        kif kifVar;
        Object obj;
        n9g n9gVar2 = n9gVar;
        tfgVar.getClass();
        fu20Var.getClass();
        ?? r8 = (wce) rk5Var;
        r8.H0(1463983466);
        int i2 = (i & 6) == 0 ? (r8.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= r8.h(n9gVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= r8.h(fu20Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= r8.i(true) ? 2048 : 1024;
        }
        boolean z = false;
        if (r8.t0(i2 & 1, (i2 & 1171) != 1170)) {
            kif kifVar2 = (kif) r8.n(lm5.l);
            uhl uhlVarN0 = al6.N0(fu20Var, r8);
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objO0 = r8.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                int iA = rjk.a(jz4.q(10, tfgVar));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
                for (Object obj2 : tfgVar.b) {
                    linkedHashMap.put(Long.valueOf(((eu20) obj2).i), obj2);
                    kifVar2 = kifVar2;
                }
                kifVar = kifVar2;
                r8.R0(linkedHashMap);
                obj = linkedHashMap;
            } else {
                kifVar = kifVar2;
                obj = objO0;
            }
            uhl uhlVarN1 = al6.N0((Map) obj, r8);
            uhl uhlVarN2 = al6.N0(Boolean.TRUE, r8);
            Object objO1 = r8.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                r8.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            Object objD = d6e.d(-1863018964, -492369756, r8);
            if (objD == pk5Var) {
                objD = new rrq();
                r8.R0(objD);
            }
            r8.w(false);
            rrq rrqVar = (rrq) objD;
            rrqVar.getClass();
            ((nqw) rrqVar.f).setValue(new t3a(uhlVarN1, uhlVarN0, (byte) 3));
            kif kifVar3 = kifVar;
            pk5 pk5Var2 = pk5Var;
            ((nqw) rrqVar.g).setValue(new gk(kifVar3, uhlVarN1, uhlVarN0, uhlVarN2, uhlVar));
            ((nqw) rrqVar.h).setValue(new tc00(kifVar3, (byte) 29));
            byte b = 29;
            ((nqw) rrqVar.j).setValue(new wbl(kifVar3, uhlVar, uhlVarN1, uhlVarN0, (byte) 24));
            Unit unit = Unit.a;
            r8.w(false);
            ((nqw) rrqVar.m).setValue(Boolean.valueOf(((Boolean) uhlVar.getValue()).booleanValue()));
            boolean z3 = i3 == 4;
            Object objO2 = r8.o0();
            if (z3 || objO2 == pk5Var2) {
                objO2 = CollectionsKt.B0(tfgVar, new ne6(new lsw((byte) 25), b));
                r8.R0(objO2);
            }
            r8.F0(-1861097975);
            List<eu20> list = (List) objO2;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            for (eu20 eu20Var : list) {
                long j = eu20Var.i;
                r8.A0(-335716271, new n9g(j));
                boolean zA = n9gVar2 == null ? z : n9g.a(n9gVar2.a, j);
                rrq rrqVar2 = rrqVar;
                pk5 pk5Var3 = pk5Var2;
                tfg tfgVar2 = zA ? ov20.b : ov20.a;
                boolean z4 = zA;
                w5x w5xVarB = ub1.b(zA ? 1.8f : 1.0f, uq50.o0(150, 0, null, 6), "map-pin-scale", r8, 3120, 20);
                Context context = (Context) r8.n(AndroidCompositionLocals_androidKt.b);
                boolean zH = r8.h(context) | r8.f(R.style.DefaultWaypointPinTheme);
                Object objO3 = r8.o0();
                if (zH || objO3 == pk5Var3) {
                    objO3 = new ContextThemeWrapper(context, R.style.DefaultWaypointPinTheme);
                    r8.R0(objO3);
                }
                ContextThemeWrapper contextThemeWrapper = (ContextThemeWrapper) objO3;
                dv20 dv20Var = eu20Var.o;
                int i4 = eu20Var.m;
                vie vieVar = eu20Var.j;
                int iA2 = dv20Var.a();
                boolean zH2 = r8.h(contextThemeWrapper) | r8.f(iA2);
                Object objO4 = r8.o0();
                if (zH2 || objO4 == pk5Var3) {
                    objO4 = lwi.W(contextThemeWrapper, iA2);
                    r8.R0(objO4);
                }
                Bitmap bitmap = (Bitmap) objO4;
                String str = eu20Var.l;
                String str2 = z4 ? str : null;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = str2;
                boolean zI = r8.i(z4) | r8.g(j) | r8.h(vieVar) | r8.h(str) | r8.f(i4) | r8.f(eu20Var.n.ordinal()) | r8.h(bitmap) | r8.h(tfgVar2) | r8.e(((Number) w5xVarB.getValue()).floatValue()) | r8.h(str3);
                ?? O0 = r8.o0();
                if (zI || O0 == pk5Var3) {
                    O0 = new esq();
                    Point pointR = tsi.R(vieVar);
                    pointR.getClass();
                    O0.c = pointR;
                    bitmap.getClass();
                    O0.d = bitmap;
                    O0.e = r7g.f;
                    tfgVar2.getClass();
                    O0.f = tfgVar2;
                    O0.g = Double.valueOf(((Number) w5xVarB.getValue()).floatValue());
                    O0.j = str3;
                    O0.i = why.e;
                    O0.l = cn1.F(uq50.g0(ov20.c));
                    O0.m = cn1.F(uq50.g0(ov20.d));
                    O0.n = Double.valueOf(2.4d);
                    O0.k = Double.valueOf(13.0d);
                    O0.h = Double.valueOf(i4);
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("waypointId", Long.valueOf(j));
                    O0.b = jsonObject;
                    r8.R0(O0);
                }
                r8.w(false);
                arrayList.add((esq) O0);
                pk5Var2 = pk5Var3;
                rrqVar = rrqVar2;
                z = false;
                n9gVar2 = n9gVar;
            }
            pk5 pk5Var4 = pk5Var2;
            boolean z5 = z;
            rrq rrqVar3 = rrqVar;
            r8.w(z5);
            Object objO5 = r8.o0();
            if (objO5 == pk5Var4) {
                objO5 = new vrq();
                r8.R0(objO5);
            }
            vrq vrqVar = (vrq) objO5;
            vrqVar.getClass();
            ((nqw) vrqVar.a).setValue(rrqVar3);
            Boolean bool = Boolean.TRUE;
            ((nqw) vrqVar.b).setValue(bool);
            ((nqw) vrqVar.d).setValue(bool);
            ((nqw) vrqVar.x).setValue(bool);
            ((nqw) vrqVar.B).setValue(bool);
            Unit unit2 = Unit.a;
            szi.i(arrayList, vrqVar, r8, 0);
        } else {
            r8.w0();
        }
        f6s f6sVarE = r8.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(tfgVar, n9gVar, fu20Var, i, (byte) 18);
        }
    }

    public static void s(ExecutorService executorService, y83 y83Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            executorService.execute(y83Var);
        } else {
            y83Var.run();
        }
    }

    public static final Object t(Context context, o34 o34Var) throws Throwable {
        lpi lpiVarU;
        iar iarVar = iar.b;
        context.getClass();
        m45 m45Var = iar.b.a;
        synchronized (m45Var.b) {
            lpiVarU = (u5e) m45Var.c;
            if (lpiVarU == null) {
                n54 n54Var = new n54(context, null);
                ed4 ed4VarC0 = k4q.c0(u5e.a((lpi) m45Var.d), new mqe(new gzh(n54Var, (byte) 6), (byte) 27), pg9.b());
                m45Var.c = ed4VarC0;
                vge vgeVar = new vge(m45Var, n54Var, context);
                ed4VarC0.k(new b6e(ed4VarC0, vgeVar, (byte) 0), pg9.b());
                lpiVarU = k4q.U(ed4VarC0);
            }
        }
        ziq ziqVar = new ziq(new exq((byte) 14), (byte) 8);
        ed4 ed4VarC1 = k4q.c0(lpiVarU, new ox50((Object) ziqVar, (byte) 26), pg9.b());
        try {
            if (ed4VarC1.b.isDone()) {
                return q5.f(ed4VarC1);
            }
            d74 d74Var = new d74(1, ozg.b(o34Var));
            d74Var.q();
            ed4VarC1.k(new b6e(ed4VarC1, d74Var, (byte) 12), kg9.INSTANCE);
            d74Var.i(new mng(ed4VarC1, (byte) 3));
            Object objO = d74Var.o();
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            return objO;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            cause.getClass();
            throw cause;
        }
    }

    public static boolean u(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static final void v(int i, long j, int i2, int i3, byte[] bArr) {
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = mpf.a[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    public static final long w(ofu ofuVar) {
        ofuVar.getClass();
        if (z(ofuVar) == 0) {
            return -1L;
        }
        ufu ufuVarI1 = ofuVar.i1("SELECT last_insert_rowid()");
        try {
            ufuVarI1.g1();
            long j = ufuVarI1.getLong(0);
            sm30.p(ufuVarI1, null);
            return j;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public static final Intent x(Context context, String str, boolean z) {
        context.getClass();
        str.getClass();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TITLE", context.getString(R.string.live_share_share_sheet_title));
        intent.putExtra("android.intent.extra.TEXT", context.getString(z ? R.string.live_share_share_link_message_in_progress : R.string.live_share_share_link_message, str));
        intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        return intent;
    }

    public static final ekj y(ekj ekjVar) {
        bvh bvhVar = ekjVar.p.p;
        while (true) {
            bvh bvhVarW = bvhVar.w();
            bvh bvhVar2 = null;
            if ((bvhVarW != null ? bvhVarW.i : null) == null) {
                ekj ekjVarG1 = ((w4n) bvhVar.G.e).g1();
                ekjVarG1.getClass();
                return ekjVarG1;
            }
            bvh bvhVarW2 = bvhVar.w();
            if (bvhVarW2 != null) {
                bvhVar2 = bvhVarW2.i;
            }
            bvhVar2.getClass();
            bvh bvhVarW3 = bvhVar.w();
            bvhVarW3.getClass();
            bvhVar = bvhVarW3.i;
            bvhVar.getClass();
        }
    }

    public static final int z(ofu ofuVar) {
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT changes()");
        try {
            ufuVarI1.g1();
            int i = (int) ufuVarI1.getLong(0);
            sm30.p(ufuVarI1, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }
}
