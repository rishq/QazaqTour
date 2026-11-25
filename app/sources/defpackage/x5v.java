package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import io.ktor.http.ContentDisposition;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x5v {
    public static final void a(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1122757353);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (!wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            wceVar.w0();
        } else if (str == null) {
            wceVar.F0(-1140927003);
            wceVar.w(false);
        } else {
            wceVar.F0(-1140927002);
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            int dimensionPixelSize = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDimensionPixelSize(R.dimen.homepage_search_suggestion_image_size);
            Uri uri = Uri.parse(str);
            uri.getClass();
            String string = uri.buildUpon().appendQueryParameter(ContentDisposition.Parameters.Size, dimensionPixelSize + "w" + dimensionPixelSize + "h").build().toString();
            string.getClass();
            pcgVar.c = string;
            thj.s(pcgVar.a(), null, phw.g(hzg.i(l7l.b, pwt.b(yg8.w(wceVar, R.dimen.space_8))), 48.0f), null, null, null, null, null, null, ofj.g, wceVar, 48, 48, 129016);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 17);
        }
    }

    public static final void b(ek3 ek3Var, y3v y3vVar, boolean z, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2;
        x8g x8gVar;
        x8g x8gVar2;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1493045085);
        if ((i & 6) == 0) {
            i2 = (wceVar3.h(ek3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar3.h(y3vVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar3.i(z) ? 256 : 128;
        }
        if (wceVar3.t0(i2 & 1, (i2 & 147) != 146)) {
            if (y3vVar != null) {
                boolean z2 = y3vVar instanceof p3v;
                if (z2) {
                    wceVar3.F0(-297245208);
                    yob.b bVar = ((p3v) y3vVar).d;
                    a(bVar != null ? bVar.h : null, wceVar3, 0);
                    wceVar3.w(false);
                } else {
                    boolean z3 = y3vVar instanceof w3v;
                    if (z3) {
                        wceVar3.F0(-297242576);
                        yob.c cVar = ((w3v) y3vVar).d;
                        a(cVar != null ? cVar.e : null, wceVar3, 0);
                        wceVar3.w(false);
                    } else {
                        boolean z4 = y3vVar instanceof n3v;
                        if (z4) {
                            wceVar3.F0(-297239564);
                            yob.a aVar = ((n3v) y3vVar).d;
                            a(aVar != null ? aVar.e : null, wceVar3, 0);
                            wceVar3.w(false);
                        } else {
                            boolean z5 = y3vVar instanceof r3v;
                            if (z5) {
                                wceVar3.F0(-297236750);
                                wceVar = wceVar3;
                                oo3.h(cn3.o0(2131231253, wceVar3, 0), null, null, null, null, 0.0f, null, wceVar, 56, 124);
                                wceVar.w(false);
                            } else {
                                wceVar2 = wceVar3;
                                boolean z6 = y3vVar instanceof x3v;
                                if (z6 || (y3vVar instanceof s3v) || (y3vVar instanceof t3v) || (y3vVar instanceof u3v) || (y3vVar instanceof o3v) || (y3vVar instanceof q3v)) {
                                    wceVar2.F0(-624017373);
                                    ofj ofjVar = ofj.p;
                                    x8g x8gVar3 = ex8.o;
                                    gx8 gx8Var = gx8.i;
                                    x8g x8gVar4 = gx8.g;
                                    if (z6) {
                                        if (z) {
                                            zfx.a.getClass();
                                            mx8 mx8Var = mx8.a;
                                            x8gVar4 = gx8.C;
                                        } else {
                                            zfx.a.getClass();
                                            mx8 mx8Var2 = mx8.a;
                                            x8gVar4 = gx8.h;
                                        }
                                    } else if (y3vVar instanceof t3v) {
                                        if (z) {
                                            zfx.a.getClass();
                                            mx8 mx8Var3 = mx8.a;
                                            x8gVar4 = ax8.C;
                                        } else {
                                            zfx.a.getClass();
                                            mx8 mx8Var4 = mx8.a;
                                        }
                                    } else if (y3vVar instanceof s3v) {
                                        if (((s3v) y3vVar).h == xob.NATIONAL_PARK) {
                                            zfx.a.getClass();
                                            mx8 mx8Var5 = mx8.a;
                                            x8gVar2 = fx8.C;
                                        } else {
                                            zfx.a.getClass();
                                            mx8 mx8Var6 = mx8.a;
                                            x8gVar2 = ex8.p;
                                        }
                                        x8gVar4 = x8gVar2;
                                    } else {
                                        if (y3vVar instanceof u3v) {
                                            cpb cpbVar = ((u3v) y3vVar).g;
                                            gx8 gx8Var2 = gx8.f;
                                            if (z) {
                                                if (cpbVar == null) {
                                                    cpbVar = cpb.UNKNOWN;
                                                }
                                                switch (w5v.a[cpbVar.ordinal()]) {
                                                    case 1:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var7 = mx8.a;
                                                        x8gVar3 = gx8Var2;
                                                        break;
                                                    case 2:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var8 = mx8.a;
                                                        x8gVar3 = hx8.v;
                                                        break;
                                                    case 3:
                                                    case 4:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var9 = mx8.a;
                                                        x8gVar3 = bx8.n;
                                                        break;
                                                    case 5:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var10 = mx8.a;
                                                        x8gVar3 = ax8.p;
                                                        break;
                                                    case 6:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var11 = mx8.a;
                                                        x8gVar3 = ax8.t;
                                                        break;
                                                    case 7:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var12 = mx8.a;
                                                        x8gVar3 = ax8.v;
                                                        break;
                                                    case 8:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var13 = mx8.a;
                                                        x8gVar3 = kx8.w;
                                                        break;
                                                    case 9:
                                                    case 10:
                                                    case 11:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var14 = mx8.a;
                                                        x8gVar3 = fx8.k;
                                                        break;
                                                    case 12:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var15 = mx8.a;
                                                        x8gVar3 = fx8.m;
                                                        break;
                                                    case 13:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var16 = mx8.a;
                                                        x8gVar3 = fx8.q;
                                                        break;
                                                    case 14:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var17 = mx8.a;
                                                        x8gVar3 = gx8.r;
                                                        break;
                                                    case 15:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var18 = mx8.a;
                                                        x8gVar3 = ex8.G;
                                                        break;
                                                    case 16:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var19 = mx8.a;
                                                        x8gVar3 = lx8.l;
                                                        break;
                                                    case 17:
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
                                                    case 57:
                                                    case 58:
                                                        zfx.a.getClass();
                                                        mx8 mx8Var20 = mx8.a;
                                                        x8gVar3 = x8gVar4;
                                                        break;
                                                    default:
                                                        k530.a();
                                                        return;
                                                }
                                            } else {
                                                if (cpbVar == null) {
                                                    cpbVar = cpb.UNKNOWN;
                                                }
                                                int i3 = w5v.a[cpbVar.ordinal()];
                                                if (i3 == 1) {
                                                    zfx.a.getClass();
                                                    mx8 mx8Var21 = mx8.a;
                                                    x8gVar3 = gx8Var2;
                                                } else if (i3 != 2) {
                                                    zfx.a.getClass();
                                                    mx8 mx8Var22 = mx8.a;
                                                } else {
                                                    zfx.a.getClass();
                                                    mx8 mx8Var23 = mx8.a;
                                                    x8gVar3 = gx8Var;
                                                }
                                            }
                                        } else if (y3vVar instanceof o3v) {
                                            String str = ((o3v) y3vVar).e;
                                            if (Intrinsics.f(str, Filter.SuitabilityType.Dogs.getId())) {
                                                zfx.a.getClass();
                                                mx8 mx8Var24 = mx8.a;
                                                x8gVar3 = hx8.o;
                                            } else if (Intrinsics.f(str, Filter.AttractionType.Waterfall.getId())) {
                                                zfx.a.getClass();
                                                mx8 mx8Var25 = mx8.a;
                                                x8gVar3 = gx8Var;
                                            } else if (Intrinsics.f(str, an.Hiking.getId())) {
                                                zfx.a.getClass();
                                                mx8 mx8Var26 = mx8.a;
                                                x8gVar3 = fx8.j;
                                            } else {
                                                zfx.a.getClass();
                                                mx8 mx8Var27 = mx8.a;
                                            }
                                        } else if (y3vVar instanceof q3v) {
                                            zfx.a.getClass();
                                            mx8 mx8Var28 = mx8.a;
                                            x8gVar4 = gx8.z;
                                        } else if (!z2 && !z5 && !z3 && !z4) {
                                            k530.a();
                                            return;
                                        } else {
                                            zfx.a.getClass();
                                            mx8 mx8Var29 = mx8.a;
                                        }
                                        x8gVar = x8gVar3;
                                        m8g m8gVar = m8g.Medium;
                                        String strM = d6e.m(y3vVar.getName(), " icon");
                                        o7l o7lVarA = ek3Var.a(l7l.b, jy9.g);
                                        zfx.b.getClass();
                                        ofjVar.o(x8gVar, strM, ut3.F0(o7lVarA, y29.D), m8gVar, null, wceVar2, 3072, 16);
                                        wceVar = wceVar2;
                                        wceVar.w(false);
                                    }
                                    x8gVar = x8gVar4;
                                    m8g m8gVar2 = m8g.Medium;
                                    String strM2 = d6e.m(y3vVar.getName(), " icon");
                                    o7l o7lVarA2 = ek3Var.a(l7l.b, jy9.g);
                                    zfx.b.getClass();
                                    ofjVar.o(x8gVar, strM2, ut3.F0(o7lVarA2, y29.D), m8gVar2, null, wceVar2, 3072, 16);
                                    wceVar = wceVar2;
                                    wceVar.w(false);
                                }
                            }
                        }
                    }
                }
                wceVar = wceVar3;
            } else {
                wceVar2 = wceVar3;
            }
            throw yjx.p(wceVar2, -297245858, false);
        }
        wceVar = wceVar3;
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf(ek3Var, y3vVar, z, i, HttpConstants.CR);
        }
    }

    public static final void c(y3v y3vVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        y3vVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-298559795);
        byte b = 4;
        int i2 = (wceVar.h(y3vVar) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            syi.i(function0, null, szr.K(-1321211958, wceVar, new d0d((Object) y3vVar, z, (byte) 3)), szr.K(-781037028, wceVar, new x4u(y3vVar, b)), wceVar, ((i2 >> 6) & 14) | 27696, 4);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) y3vVar, z, (Object) function0, (Object) o7lVar2, i, (byte) 28);
        }
    }

    public static final void d(y3v y3vVar, rk5 rk5Var, int i) {
        cpy bpyVar;
        String str;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-699716011);
        int i2 = i | (wceVar.h(y3vVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if (y3vVar != null) {
                if ((y3vVar instanceof p3v) || (y3vVar instanceof r3v)) {
                    wceVar.F0(-2023533990);
                    wceVar.w(false);
                    bpyVar = new bpy(R.string.guide);
                } else {
                    if (y3vVar instanceof w3v) {
                        wceVar.F0(-2023531749);
                        yob.c cVar = ((w3v) y3vVar).d;
                        bpyVar = dpy.f(zfj.T(cVar != null ? cVar.g : null, cVar != null ? cVar.h : null, wceVar));
                        wceVar.w(false);
                    } else if (y3vVar instanceof x3v) {
                        wceVar.F0(-2023524905);
                        wceVar.w(false);
                        x3v x3vVar = (x3v) y3vVar;
                        v3v v3vVar = x3vVar.g;
                        if (v3vVar == null || (str = v3vVar.a) == null) {
                            str = x3vVar.d;
                        }
                        bpyVar = dpy.f(str);
                    } else {
                        String strB = "";
                        if (y3vVar instanceof n3v) {
                            wceVar.F0(-2023521767);
                            wceVar.w(false);
                            yob.a aVar = ((n3v) y3vVar).d;
                            String str2 = aVar != null ? aVar.g : null;
                            String str3 = aVar != null ? aVar.h : null;
                            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                strB = d6e.B(str2, " • ", str3);
                            } else if (str2 != null && str2.length() != 0) {
                                strB = str2;
                            }
                            bpyVar = new apy(strB);
                        } else if (y3vVar instanceof s3v) {
                            wceVar.F0(-2023519011);
                            wceVar.w(false);
                            bpyVar = dpy.h(((s3v) y3vVar).d);
                        } else if (y3vVar instanceof t3v) {
                            wceVar.F0(-2023517091);
                            wceVar.w(false);
                            bpyVar = dpy.h(((t3v) y3vVar).d);
                        } else if (y3vVar instanceof u3v) {
                            wceVar.F0(-2023515235);
                            wceVar.w(false);
                            bpyVar = dpy.h(((u3v) y3vVar).d);
                        } else if ((y3vVar instanceof q3v) || (y3vVar instanceof o3v)) {
                            wceVar.F0(-2023511950);
                            wceVar.w(false);
                            bpyVar = new woy("");
                        }
                    }
                }
                if (mbj.h0(bpyVar.c(wceVar, 0))) {
                    wceVar.F0(-1763248155);
                    zfx.b.getClass();
                    float f = y29.A;
                    l7l l7lVar = l7l.b;
                    o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13);
                    idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    vlf.u.t(bpyVar, tiy.Size100, phw.e(l7lVar, 1.0f), false, null, null, null, o29.d, null, null, 2, 1, null, 0, wceVar, 432, 432, 26360);
                    wceVar = wceVar;
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1762809939);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, -2023535942, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v5v(y3vVar, i, (byte) 2);
        }
    }

    public static final void e(y3v y3vVar, rk5 rk5Var, int i) {
        v3v v3vVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-767525551);
        int i2 = (wceVar.h(y3vVar) ? 4 : 2) | i;
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            bx9 bx9Var = b39.d;
            isg.b(bx9Var.a(zw8.a((zw8) wceVar.n(bx9Var))), szr.K(-529137317, wceVar, new v5v(y3vVar)), wceVar, 56);
            if (y3vVar instanceof o3v) {
                wceVar.F0(971922983);
                wceVar.w(false);
            } else {
                wceVar.F0(971880699);
                d(y3vVar, wceVar, i2 & 14);
                wceVar.w(false);
            }
            if (!(y3vVar instanceof x3v) || (v3vVar = ((x3v) y3vVar).g) == null) {
                wceVar.F0(972208679);
                wceVar.w(false);
            } else {
                wceVar.F0(972003025);
                zfx.b.getClass();
                q2j.t(v3vVar, ut3.J0(l7lVar, 0.0f, y29.A, 0.0f, 0.0f, 13), wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v5v(y3vVar, i, b);
        }
    }
}
