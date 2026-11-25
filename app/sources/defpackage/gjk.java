package defpackage;

import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.os.Build;
import androidx.compose.foundation.b;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.google.android.gms.internal.ads.zzanr;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gjk implements px5, ex7, a9n, x300, n410, tl6, xi3, nfy, f7, l7i, tr3 {
    public static final awc h;
    public static final gjk n;
    public static SharedPreferences v;
    public final /* synthetic */ byte b;
    public static final gjk c = new gjk(1);
    public static final gjk d = new gjk(2);
    public static final gjk e = new gjk(3);
    public static final gjk f = new gjk(4);
    public static final gjk g = new gjk(5);
    public static final gjk i = new gjk(7);
    public static final gjk j = new gjk(8);
    public static final gjk k = new gjk(9);
    public static final gjk l = new gjk(10);
    public static final gjk m = new gjk(11);
    public static final gjk o = new gjk(HttpConstants.CR);
    public static final gjk p = new gjk(14);
    public static final gjk q = new gjk(15);
    public static final gjk r = new gjk(16);
    public static final gjk s = new gjk(17);
    public static final gjk t = new gjk(18);
    public static final gjk u = new gjk(19);
    public static final gjk w = new gjk(20);
    public static final byte[] x = {HttpConstants.EQUALS, 122, 18, 35, 1, -102, -93, -99, -98, -96, -29, 67, 106, -73, -64, -119, 107, -5, 79, -74, 121, -12, -34, 95, -25, -62, 63, 50, 108, -113, -103, 74};
    public static final byte[] y = {-110, -13, -34, 70, -83, 43, 97, 21, -44, 16, -54, -125, -28, -57, -125, -127, -7, 17, 102, -69, 116, -121, -79, 43, -13, 120, HttpConstants.COLON, 55, -29, -108, 95, 83};

    static {
        byte b = 12;
        h = new awc(b);
        n = new gjk(b);
    }

    public gjk() {
        this.b = (byte) 29;
        myh.b(new te4((byte) 18));
    }

    public static v410 O0(rgh rghVar) {
        int i2 = pos.a[rghVar.ordinal()];
        if (i2 == 1) {
            return v410.INV;
        }
        if (i2 == 2) {
            return v410.IN;
        }
        if (i2 == 3) {
            return v410.OUT;
        }
        k530.a();
        return null;
    }

    public static cpy Q0(y20 y20Var, Function1 function1) {
        y20.Companion.getClass();
        y20Var.getClass();
        if (!(y20Var instanceof e20)) {
            return y20Var instanceof x20 ? (cpy) function1.invoke(y20Var) : new bpy(R.string.mod_upsell_title_standard_offer_peak);
        }
        e20 e20Var = (e20) y20Var;
        nnx nnxVarC = b20.c(e20Var.a);
        if (Intrinsics.f(nnxVarC, lnx.INSTANCE)) {
            return new uoy(R.string.mod_upsell_title_promo_offer_dual_or_upgrade, (cpy[]) Arrays.copyOf(new cpy[]{new apy(mri.J(e20Var, false))}, 1));
        }
        if (Intrinsics.f(nnxVarC, mnx.INSTANCE)) {
            return new uoy(R.string.mod_upsell_title_promo_offer_plus_only, (cpy[]) Arrays.copyOf(new cpy[]{new apy(mri.J(e20Var, false))}, 1));
        }
        k530.a();
        return null;
    }

    public static Matrix R0(k1b k1bVar) {
        try {
            ect ectVar = gct.c;
            int iF = k1bVar.f(1, "Orientation");
            Matrix matrix = new Matrix();
            switch (iF) {
                case 2:
                    matrix.postScale(-1.0f, 1.0f);
                    return matrix;
                case 3:
                    matrix.postRotate(180.0f);
                    return matrix;
                case 4:
                    matrix.postScale(1.0f, -1.0f);
                    return matrix;
                case 5:
                    matrix.postRotate(90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    return matrix;
                case 6:
                    matrix.postRotate(90.0f);
                    return matrix;
                case 7:
                    matrix.postRotate(-90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    return matrix;
                case 8:
                    matrix.postRotate(270.0f);
                    return matrix;
                default:
                    return matrix;
            }
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
            return null;
        }
    }

    public static void X0(Object obj) {
        throw new zo6(d6e.n("This method should not be called on ", " with a new kotlin-reflect implementation. Please file an issue at https://kotl.in/issue", obj));
    }

    public static ysw Y0(cw3 cw3Var) {
        while (cw3Var instanceof fw3) {
            fw3 fw3Var = (fw3) cw3Var;
            if (fw3Var.b() != ew3.FAKE_OVERRIDE) {
                break;
            }
            Collection collectionI = fw3Var.i();
            collectionI.getClass();
            cw3Var = (fw3) CollectionsKt.y0(collectionI);
            if (cw3Var == null) {
                return null;
            }
        }
        return cw3Var.c();
    }

    public static boolean a1(File file) {
        try {
            X509Certificate[][] x509CertificateArrP0 = iaj.p0(file.getAbsolutePath());
            if (x509CertificateArrP0.length == 1) {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(x509CertificateArrP0[0][0].getEncoded());
                return Arrays.equals(x, bArrDigest) || (!"user".equals(Build.TYPE) && Arrays.equals(y, bArrDigest));
            }
            vf30.h("APK has more than one signature.");
            return false;
        } catch (zzanr e2) {
            throw new GeneralSecurityException("Package is not signed", e2);
        } catch (IOException | RuntimeException e3) {
            throw new GeneralSecurityException("Failed to verify signatures", e3);
        }
    }

    @Override // defpackage.n410
    public s210 A0(r210 r210Var, int i2) {
        r210Var.getClass();
        if (r210Var instanceof xcw) {
            return R((zmh) r210Var, i2);
        }
        if (r210Var instanceof d42) {
            E e2 = ((d42) r210Var).get(i2);
            e2.getClass();
            return (s210) e2;
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(r210Var);
        ziq.h(sb, ", ", tos.a.b(r210Var.getClass()));
        return null;
    }

    @Override // defpackage.n410
    public v310 B(z210 z210Var) {
        if (z210Var instanceof jgh) {
            return (jgh) z210Var;
        }
        return null;
    }

    @Override // defpackage.n410
    public boolean B0(zmh zmhVar) {
        zmhVar.getClass();
        return !Intrinsics.f(h0(d0(zmhVar)), h0(E(zmhVar)));
    }

    @Override // defpackage.n410
    public void C(cut cutVar) {
        cutVar.getClass();
    }

    @Override // defpackage.n410
    public boolean C0(zmh zmhVar) {
        zmhVar.getClass();
        return ((fgh) zmhVar).f();
    }

    @Override // defpackage.n410
    public int D(z210 z210Var) {
        z210Var.getClass();
        if (z210Var instanceof ceh) {
            return u84.s((ceh) z210Var).size();
        }
        return 0;
    }

    public void D0(bpy bpyVar, Function0 function0, ufx ufxVar, yiy yiyVar, ujy ujyVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1940912535);
        int i3 = i2 | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(ufxVar) ? 256 : 128) | (wceVar.h(yiyVar) ? 2048 : 1024) | (wceVar.h(ujyVar) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarC = b.c(l7lVar, false, null, null, function0, 15);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(" … ");
            tf20 tf20Var = new tf20(jy9.n);
            int i4 = (i3 >> 6) & SyslogConstants.LOG_ALERT;
            int i5 = (i3 << 18) & 234881024;
            vlfVar.t(apyVar, yiyVar, tf20Var, false, null, null, null, ufxVar, null, null, 0, 1, null, 0, wceVar, i4 | i5, 384, 28408);
            vlfVar.t(bpyVar, yiyVar, l7lVar, false, null, null, null, ufxVar, null, null, 0, 1, ujyVar, 0, wceVar, (i3 & 14) | 384 | i4 | i5, ((i3 >> 3) & 7168) | 384, 20216);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(this, bpyVar, function0, ufxVar, yiyVar, ujyVar, i2, (byte) 4);
        }
    }

    @Override // defpackage.n410
    public cut E(zmh zmhVar) {
        zmhVar.getClass();
        cbd cbdVarT0 = t0(zmhVar);
        if (cbdVarT0 != null) {
            return f(cbdVarT0);
        }
        cut cutVarN = N(zmhVar);
        cutVarN.getClass();
        return cutVarN;
    }

    @Override // defpackage.x300
    public tfg F(w100 w100Var) {
        vei veiVarB = a.b();
        boolean z = w100Var.a;
        boolean z2 = w100Var.b;
        hel helVar = w100Var.c;
        if (z) {
            veiVarB.add(y000.a);
        } else {
            veiVarB.add(z000.a);
        }
        veiVarB.add(g100.a);
        zfx.b.getClass();
        veiVarB.add(new o100(y29.G));
        veiVarB.add(q100.a);
        veiVarB.add(h100.a);
        if (helVar instanceof ydl) {
            veiVarB.add(u000.a);
        }
        s000 s000Var = s000.AboutTheRoute;
        vei veiVarB2 = a.b();
        veiVarB2.add(m100.a);
        veiVarB2.add(p100.a);
        if (!z2) {
            veiVarB2.add(l100.a);
        }
        if (helVar instanceof gel) {
            veiVarB2.add(f100.a);
        }
        veiVarB2.add(j100.a);
        veiVarB2.add(r100.a);
        vei veiVarB3 = a.b();
        if (w100Var.h) {
            veiVarB3.add(p000.a);
        }
        veiVarB3.add(m000.a);
        veiVarB2.add(new r000(isg.c0(a.a(veiVarB3))));
        vei veiVarA = a.a(veiVarB2);
        boolean zIsEmpty = veiVarA.isEmpty();
        x000 x000Var = x000.a;
        if (!zIsEmpty) {
            veiVarB.add(x000Var);
            if (s000Var != null) {
                veiVarB.add(new t000(s000Var));
            }
            veiVarB.addAll(veiVarA);
        }
        veiVarB.add(new i000(0));
        s000 s000Var2 = s000.WeatherAndTrailConditions;
        vei veiVarB4 = a.b();
        if (!z2) {
            veiVarB4.add(v000.a);
        }
        vei veiVarA2 = a.a(veiVarB4);
        if (!veiVarA2.isEmpty()) {
            veiVarB.add(x000Var);
            if (s000Var2 != null) {
                veiVarB.add(new t000(s000Var2));
            }
            veiVarB.addAll(veiVarA2);
        }
        s000 s000Var3 = s000.PlanYourVisit;
        vei veiVarB5 = a.b();
        veiVarB5.add(t100.a);
        v30 v30Var = w100Var.f;
        if (v30Var != null) {
            veiVarB5.add(new i100(v30Var.a));
            veiVarB5.add(x000Var);
        }
        veiVarB5.add(e100.a);
        veiVarB5.add(c100.a);
        vei veiVarA3 = a.a(veiVarB5);
        if (!veiVarA3.isEmpty()) {
            veiVarB.add(x000Var);
            if (s000Var3 != null) {
                veiVarB.add(new t000(s000Var3));
            }
            veiVarB.addAll(veiVarA3);
        }
        veiVarB.add(new i000(1));
        vei veiVarB6 = a.b();
        veiVarB6.add(n100.a);
        vei veiVarA4 = a.a(veiVarB6);
        if (!veiVarA4.isEmpty()) {
            veiVarB.add(x000Var);
            veiVarB.addAll(veiVarA4);
        }
        return isg.c0(a.a(veiVarB));
    }

    @Override // defpackage.n410
    public zmh G(ArrayList arrayList) {
        X0(this);
        throw null;
    }

    public void G0(final kq3 kq3Var, final kq3 kq3Var2, lq3 lq3Var, nq3 nq3Var, rk5 rk5Var, int i2) {
        lq3 lq3Var2;
        aq3 aq3Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1791626005);
        int i3 = i2 | (wceVar.h(kq3Var) ? 4 : 2) | (wceVar.h(kq3Var2) ? 32 : 16) | 3456 | (wceVar.h(this) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        final byte b = 0;
        final byte b2 = 1;
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            lq3 lq3Var3 = lq3.Horizontal;
            aq3 aq3Var2 = new aq3(szr.K(-244364369, wceVar, new y3e() { // from class: fq3
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    byte b3 = b;
                    pk5 pk5Var = qk5.a;
                    kq3 kq3Var3 = kq3Var;
                    switch (b3) {
                        case 0:
                            o7l o7lVar = (o7l) obj;
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            o7lVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((wce) rk5Var2).h(o7lVar) ? 4 : 2;
                            }
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                                jy9 jy9Var = jy9.r;
                                bpy bpyVar = kq3Var3.a;
                                bpy bpyVar2 = kq3Var3.b;
                                Function0 function0 = kq3Var3.c;
                                xp3 xp3Var = xp3.MEDIUM;
                                o7l o7lVarF0 = ut3.F0(o7lVar, 4.0f);
                                Object objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new gq3((byte) 0);
                                    wceVar2.R0(objO0);
                                }
                                jy9Var.E(bpyVar, bpyVar2, function0, yhv.c(o7lVarF0, false, (Function1) objO0), xp3Var, false, false, null, null, 0, 0, wceVar2, 24576, 4064);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            o7l o7lVar2 = (o7l) obj;
                            rk5 rk5Var3 = (rk5) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            o7lVar2.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= ((wce) rk5Var3).h(o7lVar2) ? 4 : 2;
                            }
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                jy9 jy9Var2 = jy9.r;
                                bpy bpyVar3 = kq3Var3.a;
                                bpy bpyVar4 = kq3Var3.b;
                                Function0 function1 = kq3Var3.c;
                                xp3 xp3Var2 = xp3.MEDIUM;
                                o7l o7lVarF1 = ut3.F0(o7lVar2, 4.0f);
                                Object objO1 = wceVar3.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new gq3((byte) 2);
                                    wceVar3.R0(objO1);
                                }
                                jy9Var2.y(bpyVar3, bpyVar4, function1, yhv.c(o7lVarF1, false, (Function1) objO1), xp3Var2, false, false, null, null, 0, 0, wceVar3, 24576, 4064);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), tc.Primary);
            if (kq3Var2 == null) {
                wceVar.F0(772804628);
                wceVar.w(false);
                aq3Var = null;
            } else {
                wceVar.F0(772804629);
                aq3 aq3Var3 = new aq3(szr.K(-711915104, wceVar, new y3e() { // from class: fq3
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        byte b3 = b2;
                        pk5 pk5Var = qk5.a;
                        kq3 kq3Var3 = kq3Var2;
                        switch (b3) {
                            case 0:
                                o7l o7lVar = (o7l) obj;
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                o7lVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((wce) rk5Var2).h(o7lVar) ? 4 : 2;
                                }
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    jy9 jy9Var = jy9.r;
                                    bpy bpyVar = kq3Var3.a;
                                    bpy bpyVar2 = kq3Var3.b;
                                    Function0 function0 = kq3Var3.c;
                                    xp3 xp3Var = xp3.MEDIUM;
                                    o7l o7lVarF0 = ut3.F0(o7lVar, 4.0f);
                                    Object objO0 = wceVar2.o0();
                                    if (objO0 == pk5Var) {
                                        objO0 = new gq3((byte) 0);
                                        wceVar2.R0(objO0);
                                    }
                                    jy9Var.E(bpyVar, bpyVar2, function0, yhv.c(o7lVarF0, false, (Function1) objO0), xp3Var, false, false, null, null, 0, 0, wceVar2, 24576, 4064);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            default:
                                o7l o7lVar2 = (o7l) obj;
                                rk5 rk5Var3 = (rk5) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                o7lVar2.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((wce) rk5Var3).h(o7lVar2) ? 4 : 2;
                                }
                                wce wceVar3 = (wce) rk5Var3;
                                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    jy9 jy9Var2 = jy9.r;
                                    bpy bpyVar3 = kq3Var3.a;
                                    bpy bpyVar4 = kq3Var3.b;
                                    Function0 function1 = kq3Var3.c;
                                    xp3 xp3Var2 = xp3.MEDIUM;
                                    o7l o7lVarF1 = ut3.F0(o7lVar2, 4.0f);
                                    Object objO1 = wceVar3.o0();
                                    if (objO1 == pk5Var) {
                                        objO1 = new gq3((byte) 2);
                                        wceVar3.R0(objO1);
                                    }
                                    jy9Var2.y(bpyVar3, bpyVar4, function1, yhv.c(o7lVarF1, false, (Function1) objO1), xp3Var2, false, false, null, null, 0, 0, wceVar3, 24576, 4064);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), tc.Secondary);
                wceVar.w(false);
                aq3Var = aq3Var3;
            }
            wceVar.F0(773637691);
            wceVar.w(false);
            e0(aq3Var2, lq3Var3, nq3Var, null, aq3Var, null, wceVar, 432 | ((i3 << 3) & 3670016));
            lq3Var2 = lq3Var3;
        } else {
            wceVar.w0();
            lq3Var2 = lq3Var;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(this, kq3Var, kq3Var2, lq3Var2, nq3Var, i2, (byte) 2);
        }
    }

    @Override // defpackage.n410
    public s210 H(zmh zmhVar) {
        X0(zmhVar);
        throw null;
    }

    public void H0(k6a k6aVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        wce wceVar;
        k6aVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-809964623);
        int i3 = i2 | (wceVar2.h(k6aVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function2) ? 2048 : 1024);
        l7l l7lVar = l7l.b;
        int i4 = i3 | (wceVar2.h(l7lVar) ? 16384 : 8192);
        if (wceVar2.t0(i4 & 1, (i4 & 9363) != 9362)) {
            boolean z = (i4 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            Continuation continuation = null;
            byte b = 6;
            if (z || objO0 == qk5.a) {
                objO0 = new mc5(function0, continuation, b);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, null, (Function2) objO0);
            int i5 = ((i4 >> 12) & 14) | ((i4 << 3) & SyslogConstants.LOG_ALERT);
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            o7l o7lVarY = kf60.y(yg8.n(hzg.i(phw.e(l7lVar, 1.0f), owtVarB), ((tfx) ((n6a) k6aVar.a()).a()).a(wceVar2, 0).a, owtVarB), k6aVar, wceVar2, i5 & SyslogConstants.LOG_ALERT);
            float f2 = y29.D;
            o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarY, 0.0f, f2, 0.0f, 0.0f, 13), f2, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.l, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarE);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            int i6 = i4 & 14;
            p9q.j(k6aVar, wceVar2, i6);
            p9q.i(0, wceVar2, new uvh(1.0f, true), k6aVar.b, k6aVar.c);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.x(bx8.D, null, null, phw.n(l7lVar, y29.F), false, a8g.SMALL, null, null, function1, wceVar2, ((i4 << 18) & 234881024) | 197040, 208);
            wceVar = wceVar2;
            wceVar.w(true);
            p9q.h(k6aVar, function2, wceVar, ((i4 >> 6) & SyslogConstants.LOG_ALERT) | i6);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(this, k6aVar, function0, function1, function2, i2, (byte) 25);
        }
    }

    @Override // defpackage.n410
    public s210 I(b94 b94Var) {
        return new ogh(((t84) b94Var).b);
    }

    public void I0(cpy cpyVar, boolean z, ufx ufxVar, yiy yiyVar, int i2, boolean z2, Function1 function1, Function2 function2, rk5 rk5Var, int i3) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1237631373);
        int i4 = i3 | (wceVar2.h(cpyVar) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.h(ufxVar) ? 256 : 128) | (wceVar2.h(yiyVar) ? 2048 : 1024) | (wceVar2.f(i2) ? 16384 : 8192) | (wceVar2.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function2) ? 8388608 : 4194304);
        if (wceVar2.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            wceVar = wceVar2;
            vlf.u.z(cpyVar, yiyVar, ut3.R(l7l.b, null, 3), ufxVar, null, z2 ? 2 : 1, z ? Integer.MAX_VALUE : i2, function2, function1, null, wceVar, (i4 & 14) | ((i4 >> 6) & SyslogConstants.LOG_ALERT) | ((i4 << 3) & 7168) | (29360128 & i4) | ((i4 << 6) & 234881024), 1552);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i9(this, cpyVar, z, ufxVar, yiyVar, i2, z2, function1, function2, i3);
        }
    }

    @Override // defpackage.n410
    public v310 J(z210 z210Var, int i2) {
        Object obj = u84.s((ceh) z210Var).get(i2);
        obj.getClass();
        return (jgh) obj;
    }

    public boolean J0(eh8 eh8Var, eh8 eh8Var2, boolean z) {
        if ((eh8Var instanceof x9l) && (eh8Var2 instanceof x9l)) {
            return Intrinsics.f(((x9l) eh8Var).f(), ((x9l) eh8Var2).f());
        }
        if ((eh8Var instanceof t310) && (eh8Var2 instanceof t310)) {
            return K0((t310) eh8Var, (t310) eh8Var2, z, d1.e);
        }
        if (!(eh8Var instanceof cw3) || !(eh8Var2 instanceof cw3)) {
            return ((eh8Var instanceof nro) && (eh8Var2 instanceof nro)) ? Intrinsics.f(((oro) ((nro) eh8Var)).g, ((oro) ((nro) eh8Var2)).g) : Intrinsics.f(eh8Var, eh8Var2);
        }
        cw3 cw3Var = (cw3) eh8Var;
        cw3 cw3Var2 = (cw3) eh8Var2;
        if (!cw3Var.equals(cw3Var2)) {
            if (Intrinsics.f(cw3Var.getName(), cw3Var2.getName()) && ((!(cw3Var instanceof xtk) || !(cw3Var2 instanceof xtk) || ((xtk) cw3Var).O() == ((xtk) cw3Var2).O()) && ((!Intrinsics.f(cw3Var.h(), cw3Var2.h()) || (z && Intrinsics.f(Y0(cw3Var), Y0(cw3Var2)))) && !w69.n(cw3Var) && !w69.n(cw3Var2)))) {
                eh8 eh8VarH = cw3Var.h();
                eh8 eh8VarH2 = cw3Var2.h();
                if (((eh8VarH instanceof fw3) || (eh8VarH2 instanceof fw3)) ? false : J0(eh8VarH, eh8VarH2, z)) {
                    rqo rqoVar = new rqo(new wgw(z, cw3Var, cw3Var2, (byte) 5));
                    pqo pqoVarC = rqoVar.m(cw3Var, cw3Var2, null, true).c();
                    pqo pqoVar = pqo.OVERRIDABLE;
                    if (pqoVarC != pqoVar || rqoVar.m(cw3Var2, cw3Var, null, true).c() != pqoVar) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.n410
    public boolean K(zmh zmhVar) {
        zmhVar.getClass();
        return false;
    }

    public boolean K0(t310 t310Var, t310 t310Var2, boolean z, Function2 function2) {
        if (t310Var.equals(t310Var2)) {
            return true;
        }
        if (Intrinsics.f(t310Var.h(), t310Var2.h())) {
            return false;
        }
        eh8 eh8VarH = t310Var.h();
        eh8 eh8VarH2 = t310Var2.h();
        return (((eh8VarH instanceof fw3) || (eh8VarH2 instanceof fw3)) ? ((Boolean) function2.invoke(eh8VarH, eh8VarH2)).booleanValue() : J0(eh8VarH, eh8VarH2, z)) && t310Var.getIndex() == t310Var2.getIndex();
    }

    public lt8 L0(cut cutVar) {
        cutVar.getClass();
        if ((cutVar instanceof p3) && ((p3) cutVar).C()) {
            return (lt8) cutVar;
        }
        return null;
    }

    @Override // defpackage.f7
    public String M() {
        return "oauth/access_token";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object M0(y20 y20Var, xk10 xk10Var, n4l n4lVar, hsk hskVar, boolean z, yk6 yk6Var) {
        uvy uvyVar;
        Pair pair;
        rm10 rm10Var;
        if (yk6Var instanceof uvy) {
            uvyVar = (uvy) yk6Var;
            int i2 = uvyVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                uvyVar.l = i2 - Level.ALL_INT;
            } else {
                uvyVar = new uvy(this, yk6Var);
            }
        } else {
            uvyVar = new uvy(this, yk6Var);
        }
        Object objInvoke = uvyVar.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = uvyVar.l;
        if (i3 == 0) {
            hzg.W(objInvoke);
            if (y20Var != null) {
                if (y20Var instanceof x20) {
                    uvyVar.h = y20Var;
                    uvyVar.i = hskVar;
                    uvyVar.l = 1;
                    objInvoke = n4lVar.invoke(y20Var, uvyVar);
                    if (objInvoke == obj) {
                        return obj;
                    }
                } else if (y20Var instanceof u20) {
                    bpy bpyVar = new bpy(xk10Var.c());
                    if (z) {
                        rm10Var = new rm10(dpy.g(R.string.spotlight_upsell_upgrade_refund_subtitle, dpy.f(y20Var.b().b.c)));
                    } else {
                        m10 m10Var = ((u20) y20Var).b;
                        rm10Var = new rm10(dpy.g(R.string.mini_sheet_upsell_standard_pricing_text, dpy.f(m10Var.b.c), new apy(mri.H(m10Var))));
                    }
                    pair = new Pair(bpyVar, rm10Var);
                } else if (y20Var instanceof e20) {
                    e20 e20Var = (e20) y20Var;
                    pair = new Pair(new uoy(xk10Var.a(), new apy(mri.J(e20Var, false))), new rm10(dpy.g(R.string.mini_sheet_upsell_discount_pricing_text, dpy.f(e20Var.c.c), dpy.f(e20Var.b.b.c))));
                }
                cpy cpyVar = (cpy) pair.b;
                rm10 rm10Var2 = (rm10) pair.c;
                y20.Companion.getClass();
                return new qm10(cpyVar, rzi.T(b20.a(y20Var)), rm10Var2, sl10.Center);
            }
            k530.a();
            return null;
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hskVar = uvyVar.i;
        y20Var = uvyVar.h;
        hzg.W(objInvoke);
        pair = new Pair(objInvoke, new rm10((cpy) hskVar.invoke(y20Var)));
        cpy cpyVar2 = (cpy) pair.b;
        rm10 rm10Var3 = (rm10) pair.c;
        y20.Companion.getClass();
        return new qm10(cpyVar2, rzi.T(b20.a(y20Var)), rm10Var3, sl10.Center);
    }

    @Override // defpackage.n410
    public cut N(zmh zmhVar) {
        zmhVar.getClass();
        if (t0(zmhVar) != null) {
            return null;
        }
        return (cut) zmhVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object N0(x20 x20Var, xk10 xk10Var, qs qsVar, adb adbVar, yk6 yk6Var) {
        vvy vvyVar;
        mm10 mm10Var;
        if (yk6Var instanceof vvy) {
            vvyVar = (vvy) yk6Var;
            int i2 = vvyVar.n;
            if ((i2 & Level.ALL_INT) != 0) {
                vvyVar.n = i2 - Level.ALL_INT;
            } else {
                vvyVar = new vvy(this, yk6Var);
            }
        } else {
            vvyVar = new vvy(this, yk6Var);
        }
        Object obj = vvyVar.l;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i3 = vvyVar.n;
        if (i3 == 0) {
            hzg.W(obj);
            y20.Companion.getClass();
            mm10 mm10VarT = rzi.T(b20.a(x20Var));
            vvyVar.h = x20Var;
            vvyVar.i = xk10Var;
            vvyVar.j = adbVar;
            vvyVar.k = mm10VarT;
            vvyVar.n = 1;
            Object objInvoke = qsVar.invoke(x20Var, vvyVar);
            if (objInvoke == obj2) {
                return obj2;
            }
            mm10Var = mm10VarT;
            obj = objInvoke;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mm10 mm10Var2 = vvyVar.k;
            adbVar = vvyVar.j;
            xk10Var = vvyVar.i;
            x20 x20Var2 = vvyVar.h;
            hzg.W(obj);
            mm10Var = mm10Var2;
            x20Var = x20Var2;
        }
        return new um10((cpy) obj, mm10Var, new rm10((cpy) adbVar.invoke(x20Var)), xk10Var.b(), 40);
    }

    @Override // defpackage.n410
    public boolean O(z210 z210Var) {
        z210Var.getClass();
        return Intrinsics.f(z210Var, a7n.c);
    }

    @Override // defpackage.n410
    public boolean P(z210 z210Var) {
        if (!(z210Var instanceof ieh)) {
            return false;
        }
        ieh iehVar = (ieh) z210Var;
        return (iehVar.d0() != h6l.FINAL || iehVar.a0() == kn4.ENUM_CLASS || iehVar.a0() == kn4.ENUM_ENTRY || iehVar.a0() == kn4.ANNOTATION_CLASS) ? false : true;
    }

    public synchronized LinkedHashMap P0() {
        SharedPreferences sharedPreferences = v;
        if (sharedPreferences == null) {
            Intrinsics.l("prefs");
            throw null;
        }
        String string = sharedPreferences.getString("uploads", null);
        if (string == null) {
            return new LinkedHashMap();
        }
        JSONArray jSONArray = new JSONArray(string);
        if (jSONArray.length() <= 0) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            if (jSONObject != null) {
                String absolutePath = lwi.f0(jSONObject).a.getAbsolutePath();
                absolutePath.getClass();
            }
        }
        return linkedHashMap;
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) throws IOException {
        String strString = ((pbt) obj).string();
        if (strString.length() == 1) {
            return Character.valueOf(strString.charAt(0));
        }
        i1f.f(strString.length(), "Expected body of length 1 for Character conversion but was ");
        return null;
    }

    @Override // defpackage.n410
    public s210 R(zmh zmhVar, int i2) {
        zmhVar.getClass();
        return new ogh((KTypeProjection) ((fgh) zmhVar).getArguments().get(i2));
    }

    @Override // defpackage.n410
    public r210 S(cut cutVar) {
        cutVar.getClass();
        return (r210) cutVar;
    }

    public void S0(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1069217490);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.x(dx8.o, uq50.d0(wceVar, R.string.map_zoom_to_route), null, null, false, a8g.MEDIUM, null, y7g.b, function0, wceVar, ((i3 << 24) & 234881024) | 12779904, 88);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iu20(this, function0, o7lVar2, i2, (byte) 6);
        }
    }

    @Override // defpackage.n410
    public boolean T(zmh zmhVar) {
        zmhVar.getClass();
        X0(zmhVar);
        throw null;
    }

    public void T0(final cpy cpyVar, final bpy bpyVar, final boolean z, final Function0 function0, final yiy yiyVar, final yiy yiyVar2, o7l o7lVar, ufx ufxVar, ufx ufxVar2, ujy ujyVar, final int i2, Function2 function2, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        boolean z2;
        o7l o7lVar2;
        final ufx ufxVar3;
        Function2 function3;
        int i6;
        final ufx ufxVar4;
        final ujy ujyVar2;
        final o7l o7lVar3;
        final Function2 function4;
        o7l o7lVar4;
        ufx ufxVar5;
        int i7;
        ufx ufxVar6;
        ufx ufxVar7;
        int i8;
        ujy ujyVar3;
        Function2 function5;
        int i9;
        ufx ufxVar8;
        cpyVar.getClass();
        function0.getClass();
        yiyVar.getClass();
        yiyVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(671766897);
        if ((i3 & 6) == 0) {
            i5 = (wceVar.h(cpyVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar.h(bpyVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            z2 = z;
            i5 |= wceVar.i(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= (i3 & 32768) == 0 ? wceVar.h(yiyVar) : wceVar.j(yiyVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= (i3 & 262144) == 0 ? wceVar.h(yiyVar2) : wceVar.j(yiyVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i10 = i4 & 64;
        if (i10 != 0) {
            i5 |= 1572864;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            if ((i3 & 1572864) == 0) {
                i5 |= wceVar.h(o7lVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
        }
        if ((i3 & 12582912) == 0) {
            if ((i4 & 128) == 0) {
                ufxVar3 = ufxVar;
                int i11 = wceVar.h(ufxVar3) ? 8388608 : 4194304;
                i5 |= i11;
            } else {
                ufxVar3 = ufxVar;
            }
            i5 |= i11;
        } else {
            ufxVar3 = ufxVar;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= ((i4 & 256) == 0 && wceVar.h(ufxVar2)) ? 67108864 : 33554432;
        }
        int i12 = i5 | 805306368;
        int i13 = i4 & 2048;
        if (i13 != 0) {
            i6 = 54;
            function3 = function2;
        } else {
            function3 = function2;
            i6 = 6 | (wceVar.j(function3) ? ' ' : (char) 16);
        }
        if (wceVar.t0(i12 & 1, ((i12 & 306783379) == 306783378 && (i6 & 19) == 18) ? false : true)) {
            wceVar.y0();
            if ((i3 & 1) == 0 || wceVar.R()) {
                o7lVar4 = i10 != 0 ? l7l.b : o7lVar2;
                if ((i4 & 128) != 0) {
                    mx8 mx8Var = zfx.a;
                    ufxVar5 = l29.d;
                    i7 = i12 & (-29360129);
                } else {
                    ufxVar5 = ufxVar3;
                    i7 = i12;
                }
                if ((i4 & 256) != 0) {
                    i7 = (-234881025) & i7;
                    ufxVar6 = ufxVar5;
                } else {
                    ufxVar6 = ufxVar2;
                }
                ujy ujyVar4 = ujy.c;
                if (i13 != 0) {
                    function3 = null;
                }
                ufxVar7 = ufxVar5;
                i8 = i7;
                ujyVar3 = ujyVar4;
                function5 = function3;
            } else {
                wceVar.w0();
                int i14 = (i4 & 128) != 0 ? i12 & (-29360129) : i12;
                if ((i4 & 256) != 0) {
                    i14 &= -234881025;
                }
                o7l o7lVar5 = o7lVar2;
                i8 = i14;
                o7lVar4 = o7lVar5;
                ufxVar6 = ufxVar2;
                function5 = function3;
                ufxVar7 = ufxVar3;
                ujyVar3 = ujyVar;
            }
            wceVar.x();
            int i15 = i8 & 14;
            gk5 gk5VarB = cpyVar.b(wceVar);
            o7l o7lVar6 = o7lVar4;
            boolean zJ = ((i8 & SyslogConstants.LOG_ALERT) == 32) | ((i8 & 7168) == 2048) | ((((234881024 & i8) ^ 100663296) > 67108864 && wceVar.h(ufxVar6)) || (i8 & 100663296) == 67108864) | ((458752 & i8) == 131072 || ((i8 & 262144) != 0 && wceVar.j(yiyVar2))) | ((1879048192 & i8) == 536870912) | ((i8 & 896) == 256) | ((((29360128 & i8) ^ 12582912) > 8388608 && wceVar.h(ufxVar7)) || (i8 & 12582912) == 8388608) | ((57344 & i8) == 16384 || ((i8 & 32768) != 0 && wceVar.j(yiyVar))) | ((i6 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(gk5VarB) | (i15 == 4);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                i9 = 0;
                ufxVar8 = ufxVar6;
                a3b a3bVar = new a3b(i2, z2, gk5VarB, cpyVar, bpyVar, function0, ufxVar8, yiyVar2, ujyVar3, ufxVar7, yiyVar, function5);
                wceVar.R0(a3bVar);
                objO0 = a3bVar;
            } else {
                ufxVar8 = ufxVar6;
                i9 = 0;
            }
            jq6.k(o7lVar6, (Function2) objO0, wceVar, (i8 >> 18) & 14, i9);
            ujyVar2 = ujyVar3;
            ufxVar3 = ufxVar7;
            o7lVar3 = o7lVar6;
            ufxVar4 = ufxVar8;
            function4 = function5;
        } else {
            wceVar.w0();
            ufxVar4 = ufxVar2;
            ujyVar2 = ujyVar;
            o7lVar3 = o7lVar2;
            function4 = function3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: d3b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    this.b.T0(cpyVar, bpyVar, z, function0, yiyVar, yiyVar2, o7lVar3, ufxVar3, ufxVar4, ujyVar2, i2, function4, (rk5) obj, iI0, i4);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.n410
    public zmh U(zmh zmhVar) {
        return ((p3) zmhVar).L(true);
    }

    public xcw U0(cut cutVar) {
        p3 p3VarK;
        lt8 lt8VarL0 = L0(cutVar);
        return (lt8VarL0 == null || (p3VarK = ((p3) lt8VarL0).K(false)) == null) ? (xcw) cutVar : p3VarK;
    }

    @Override // defpackage.n410
    public boolean V(zmh zmhVar) {
        vmh vmhVar;
        zmhVar.getClass();
        if (!(zmhVar instanceof p3) || !(((p3) zmhVar).o() instanceof nua)) {
            b69 b69Var = zmhVar instanceof b69 ? (b69) zmhVar : null;
            if (b69Var == null || (vmhVar = b69Var.c) == null || !hzg.D(vmhVar)) {
                return false;
            }
        }
        return true;
    }

    public int V0(int i2, int i3, int i4, int i5) {
        return 0;
    }

    @Override // defpackage.n410
    public boolean W(v310 v310Var, z210 z210Var) {
        X0(v310Var);
        throw null;
    }

    public synchronized LinkedHashMap W0() {
        if (v == null) {
            throw new IllegalStateException("UploadPersistence wasn't initialized. Have you called MuxUploadSdk.initialize(Context)?");
        }
        return P0();
    }

    @Override // defpackage.n410
    public int X(zmh zmhVar) {
        zmhVar.getClass();
        return ((fgh) zmhVar).getArguments().size();
    }

    @Override // defpackage.n410
    public boolean Y(s210 s210Var) {
        s210Var.getClass();
        KTypeProjection kTypeProjection = ((ogh) s210Var).a;
        KTypeProjection.c.getClass();
        return Intrinsics.f(kTypeProjection, KTypeProjection.d);
    }

    @Override // defpackage.n410
    public v410 Z(s210 s210Var) {
        v410 v410VarO0;
        s210Var.getClass();
        rgh rghVar = ((ogh) s210Var).a.a;
        return (rghVar == null || (v410VarO0 = O0(rghVar)) == null) ? v410.OUT : v410VarO0;
    }

    public synchronized void Z0(LinkedHashMap linkedHashMap) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                jSONArray.put(((yg10) ((Map.Entry) it.next()).getValue()).a());
            }
            SharedPreferences sharedPreferences = v;
            if (sharedPreferences == null) {
                Intrinsics.l("prefs");
                throw null;
            }
            sharedPreferences.edit().putString("uploads", jSONArray.toString()).apply();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.tr3
    public byte[] a(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    @Override // defpackage.n410
    public boolean a0(zmh zmhVar) {
        zmhVar.getClass();
        X0(zmhVar);
        throw null;
    }

    @Override // defpackage.l7i
    public void b(i8i i8iVar) {
        i8iVar.onStart();
    }

    @Override // defpackage.n410
    public b94 b0(c94 c94Var) {
        return ((s84) c94Var).d;
    }

    @Override // defpackage.f7
    public String c() {
        return "fb_extend_sso_token";
    }

    @Override // defpackage.n410
    public cut c0(cut cutVar, q84 q84Var) {
        int i2;
        q84Var.getClass();
        p3 p3Var = (p3) cutVar;
        peh pehVarO = p3Var.o();
        ceh cehVar = pehVarO instanceof ceh ? (ceh) pehVarO : null;
        if (cehVar != null) {
            List arguments = p3Var.getArguments();
            List list = arguments;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((KTypeProjection) it.next()).a != rgh.INVARIANT) {
                        List listS = u84.s(cehVar);
                        if (listS.size() != arguments.size()) {
                            break;
                        }
                        List list2 = arguments;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            KTypeProjection kTypeProjectionA = (KTypeProjection) it2.next();
                            rgh rghVar = kTypeProjectionA.a;
                            if (rghVar != rgh.INVARIANT) {
                                fgh fghVar = kTypeProjectionA.b;
                                if (rghVar != rgh.IN) {
                                    fghVar = null;
                                }
                                mgh mghVar = KTypeProjection.c;
                                s84 s84Var = new s84(fghVar, new t84(kTypeProjectionA), false);
                                mghVar.getClass();
                                kTypeProjectionA = mgh.a(s84Var);
                            }
                            arrayList.add(kTypeProjectionA);
                        }
                        pgh pghVar = pgh.c;
                        List listS2 = u84.s(cehVar);
                        if (listS2.size() != arrayList.size()) {
                            StringBuilder sb = new StringBuilder("Params vs args count mismatch (");
                            sb.append(listS2.size());
                            sb.append(" != ");
                            sb.append(arrayList.size());
                            sb.append(") for class '");
                            sb.append(cehVar);
                            String strB0 = CollectionsKt.b0(arrayList, null, null, null, null, 63);
                            sb.append("' with args: ");
                            sb.append(strB0);
                            throw new IllegalStateException(sb.toString().toString());
                        }
                        pgh pghVarA = listS2.isEmpty() ? pgh.c.a(false) : new pgh(sjk.l(CollectionsKt.U0(listS2, arrayList)), false);
                        int size = arguments.size();
                        for (i2 = 0; i2 < size; i2++) {
                            KTypeProjection kTypeProjection = (KTypeProjection) arguments.get(i2);
                            if (kTypeProjection.a != rgh.INVARIANT) {
                                List upperBounds = ((igh) listS.get(i2)).getUpperBounds();
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it3 = upperBounds.iterator();
                                while (it3.hasNext()) {
                                    arrayList2.add(pghVarA.c((fgh) it3.next(), null));
                                }
                                if (kTypeProjection.a == rgh.OUT) {
                                    fgh fghVar2 = kTypeProjection.b;
                                    fghVar2.getClass();
                                    arrayList2.add(fghVar2);
                                }
                                fgh fghVar3 = ((KTypeProjection) arrayList.get(i2)).b;
                                fghVar3.getClass();
                                ((s84) fghVar3).d.c = arrayList2;
                            }
                        }
                        return new kcw(cehVar, arrayList, p3Var.f(), p3Var.n(), p3Var.d(), false, false, false, p3Var.s(), null);
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.n410
    public cut d0(zmh zmhVar) {
        zmhVar.getClass();
        cbd cbdVarT0 = t0(zmhVar);
        if (cbdVarT0 != null) {
            return e(cbdVarT0);
        }
        cut cutVarN = N(zmhVar);
        cutVarN.getClass();
        return cutVarN;
    }

    @Override // defpackage.n410
    public cut e(cbd cbdVar) {
        p3 p3VarJ = ((p3) cbdVar).J();
        p3VarJ.getClass();
        return p3VarJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public void e0(aq3 aq3Var, lq3 lq3Var, nq3 nq3Var, o7l o7lVar, aq3 aq3Var2, aq3 aq3Var3, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        Object hq3Var;
        int i4;
        ?? r2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-813693517);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(aq3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(lq3Var.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.f(nq3Var.ordinal()) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i5 |= wceVar.h(aq3Var2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= wceVar.h(aq3Var3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        byte b = 1;
        if (wceVar.t0(i5 & 1, (74899 & i5) != 74898)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarW = e78.w(l7lVar);
            Object objO0 = wceVar.o0();
            Object obj = qk5.a;
            if (objO0 == obj) {
                objO0 = new gq3(b);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarW, false, (Function1) objO0);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            float fB = ((j39) wceVar.n(lm5.h)).b();
            boolean zE = ((i5 & 896) == 256) | ((i5 & 14) == 4) | ((57344 & i5) == 16384) | ((458752 & i5) == 131072) | wceVar.e(fB) | ((i5 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            if (zE || objO1 == obj) {
                i4 = 0;
                r2 = 1;
                hq3Var = new hq3(aq3Var, aq3Var2, aq3Var3, fB, lq3Var, nq3Var);
                wceVar.R0(hq3Var);
            } else {
                hq3Var = objO1;
                i4 = 0;
                r2 = 1;
            }
            jq6.k(null, (Function2) hq3Var, wceVar, i4, r2);
            wceVar.w(r2);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3(this, aq3Var, lq3Var, nq3Var, o7lVar2, aq3Var2, aq3Var3, i2);
        }
    }

    @Override // defpackage.n410
    public cut f(cbd cbdVar) {
        p3 p3VarM = ((p3) cbdVar).M();
        p3VarM.getClass();
        return p3VarM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n410
    public Collection f0(z210 z210Var) {
        z210Var.getClass();
        if (z210Var instanceof ceh) {
            List<fgh> listC = ((ceh) z210Var).c();
            ArrayList arrayList = new ArrayList(jz4.q(10, listC));
            for (fgh fghVar : listC) {
                fghVar.getClass();
                arrayList.add((zmh) fghVar);
            }
            return arrayList;
        }
        if (z210Var instanceof igh) {
            List<fgh> upperBounds = ((igh) z210Var).getUpperBounds();
            ArrayList arrayList2 = new ArrayList(jz4.q(10, upperBounds));
            for (fgh fghVar2 : upperBounds) {
                fghVar2.getClass();
                arrayList2.add((zmh) fghVar2);
            }
            return arrayList2;
        }
        if (!(z210Var instanceof t84)) {
            StringBuilder sbH = jg3.h("Unsupported type constructor: ", z210Var, " (");
            sbH.append(z210Var.getClass().getName());
            sbH.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            throw new IllegalStateException(sbH.toString().toString());
        }
        ArrayList<fgh> arrayList3 = ((t84) z210Var).c;
        if (arrayList3 == null) {
            Intrinsics.l("supertypes");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        for (fgh fghVar3 : arrayList3) {
            fghVar3.getClass();
            arrayList4.add((zmh) fghVar3);
        }
        return arrayList4;
    }

    @Override // defpackage.n410
    public boolean g(c94 c94Var) {
        return false;
    }

    @Override // defpackage.n410
    public boolean g0(z210 z210Var) {
        return !(z210Var instanceof t84);
    }

    @Override // defpackage.nfy
    public String getName() {
        return "DatabaseLogger";
    }

    @Override // defpackage.n410
    public int h(r210 r210Var) {
        r210Var.getClass();
        if (r210Var instanceof cut) {
            return X((zmh) r210Var);
        }
        if (r210Var instanceof d42) {
            return ((d42) r210Var).size();
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(r210Var);
        ziq.h(sb, ", ", tos.a.b(r210Var.getClass()));
        return 0;
    }

    @Override // defpackage.n410
    public z210 h0(cut cutVar) {
        Class<?> componentType;
        cutVar.getClass();
        if (cutVar instanceof s84) {
            return ((s84) cutVar).d;
        }
        p3 p3Var = (p3) cutVar;
        if (p3Var.E()) {
            return a7n.c;
        }
        peh pehVarO = p3Var.o();
        ieh iehVar = pehVarO instanceof ieh ? (ieh) pehVarO : null;
        if (iehVar != null && (componentType = vbh.E(iehVar).getComponentType()) != null && !componentType.isPrimitive()) {
            return (z210) tos.a.b(Object[].class);
        }
        peh pehVarS = p3Var.s();
        if (pehVarS == null) {
            pehVarS = p3Var.o();
        }
        pehVarS.getClass();
        return (z210) pehVarS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n410
    public List i(v310 v310Var) {
        v310Var.getClass();
        List<fgh> upperBounds = ((igh) v310Var).getUpperBounds();
        ArrayList arrayList = new ArrayList(jz4.q(10, upperBounds));
        for (fgh fghVar : upperBounds) {
            fghVar.getClass();
            arrayList.add((zmh) fghVar);
        }
        return arrayList;
    }

    @Override // defpackage.n410
    public boolean i0(cut cutVar) {
        h0(cutVar).getClass();
        return false;
    }

    @Override // defpackage.n410
    public void j(zmh zmhVar) {
        zmhVar.getClass();
    }

    @Override // defpackage.n410
    public zmh j0(zmh zmhVar) {
        return ((p3) zmhVar).K(true);
    }

    @Override // defpackage.n410
    public zmh k(s210 s210Var) {
        s210Var.getClass();
        return (zmh) ((ogh) s210Var).a.b;
    }

    @Override // defpackage.n410
    public Function2 k0() {
        return null;
    }

    @Override // defpackage.n410
    public boolean l(z210 z210Var) {
        return false;
    }

    @Override // defpackage.n410
    public t2j l0(cut cutVar) {
        pgh pghVar = pgh.c;
        return new qos(sm30.r((fgh) cutVar));
    }

    @Override // defpackage.n410
    public boolean m(z210 z210Var) {
        return z210Var instanceof ceh;
    }

    @Override // defpackage.n410
    public Collection m0(cut cutVar) {
        X0(cutVar);
        throw null;
    }

    @Override // defpackage.n410
    public boolean n(cut cutVar) {
        cutVar.getClass();
        if (!O(u0(cutVar))) {
            return false;
        }
        X0(cutVar);
        throw null;
    }

    @Override // defpackage.n410
    public c94 n0(xcw xcwVar) {
        if (xcwVar instanceof c94) {
            return (c94) xcwVar;
        }
        return null;
    }

    @Override // defpackage.n410
    public boolean o(cut cutVar) {
        cutVar.getClass();
        z210 z210VarH0 = h0(cutVar);
        z210VarH0.getClass();
        return z210VarH0 instanceof ceh;
    }

    @Override // defpackage.n410
    public s210 p(cut cutVar, int i2) {
        if (i2 < 0 || i2 >= X(cutVar)) {
            return null;
        }
        return R(cutVar, i2);
    }

    public void p0(w0k w0kVar, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        int i3;
        gjk gjkVar;
        String str;
        String str2;
        boolean z;
        Unit unit;
        ss4 ss4Var = ss4.i;
        w0kVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(741742689);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(w0kVar) : wceVar.j(w0kVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            gjkVar = this;
            i3 |= wceVar.h(gjkVar) ? 2048 : 1024;
        } else {
            gjkVar = this;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            String str3 = w0kVar.c;
            String str4 = w0kVar.b;
            String str5 = w0kVar.a;
            if (str3 == null) {
                wceVar.F0(-350038727);
                wceVar.w(false);
                unit = null;
                str2 = str4;
                z = false;
                str = str5;
            } else {
                wceVar.F0(-350038726);
                apy apyVarF = dpy.f(str5);
                apy apyVarF2 = dpy.f(str4);
                tb60 tb60Var = new tb60(new bpy(R.string.button_ok), function0);
                apy apyVar = new apy(str3);
                boolean z2 = (i3 & 896) == 256;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == qk5.a) {
                    objO0 = new hua(function1, (byte) 27);
                    wceVar.R0(objO0);
                }
                str = str5;
                str2 = str4;
                z = false;
                ss4Var.a(apyVarF, tb60Var, new tb60(apyVar, (Function0) objO0), null, null, apyVarF2, null, null, null, null, wceVar, 0, 0, 984);
                wceVar = wceVar;
                wceVar.w(false);
                unit = Unit.a;
            }
            if (unit == null) {
                wceVar.F0(-349463335);
                ss4Var.k(dpy.f(str), new tb60(new bpy(R.string.button_ok), function0), null, dpy.f(str2), null, null, null, null, wceVar, 0, 244);
                wceVar.w(z);
            } else {
                wceVar.F0(-149839501);
                wceVar.w(z);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) gjkVar, (Object) w0kVar, (Object) function0, (b4e) function1, i2, (byte) 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n410
    public v410 q(v310 v310Var) {
        v310Var.getClass();
        return O0(((igh) v310Var).k());
    }

    @Override // defpackage.n410
    public boolean q0(cut cutVar, cut cutVar2) {
        cutVar.getClass();
        cutVar2.getClass();
        return false;
    }

    @Override // defpackage.xi3
    public long r(bev bevVar, int i2) {
        return bevVar.f.k(i2);
    }

    @Override // defpackage.n410
    public boolean r0(z210 z210Var, z210 z210Var2) {
        z210Var.getClass();
        z210Var2.getClass();
        return Intrinsics.f(z210Var, z210Var2);
    }

    @Override // defpackage.n410
    public zmh s(c94 c94Var) {
        return (zmh) ((s84) c94Var).c;
    }

    @Override // defpackage.n410
    public boolean s0(cut cutVar) {
        cut cutVarN = N(cutVar);
        c94 c94Var = null;
        if (cutVarN != null) {
            xcw xcwVarU0 = U0(cutVarN);
            if (xcwVarU0 instanceof c94) {
                c94Var = (c94) xcwVarU0;
            }
        }
        return c94Var != null;
    }

    @Override // defpackage.n410
    public cut t(cut cutVar, boolean z) {
        return ((p3) cutVar).L(z);
    }

    @Override // defpackage.n410
    public cbd t0(zmh zmhVar) {
        zmhVar.getClass();
        if (!(zmhVar instanceof p3) || ((p3) zmhVar).J() == null) {
            return null;
        }
        return (cbd) zmhVar;
    }

    public String toString() {
        switch (this.b) {
            case 16:
                return "Start";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.n410
    public q84 u(c94 c94Var) {
        return q84.FOR_SUBTYPING;
    }

    @Override // defpackage.n410
    public z210 u0(zmh zmhVar) {
        zmhVar.getClass();
        cut cutVarN = N(zmhVar);
        if (cutVarN == null) {
            cutVarN = d0(zmhVar);
        }
        return h0(cutVarN);
    }

    @Override // defpackage.ex7
    public Iterable v(Object obj) {
        int i2 = dyh.p;
        Collection collectionC = ((x9l) obj).f().c();
        collectionC.getClass();
        return new rm6(zlv.p(new rz4(collectionC, (byte) 0), x4h.w), (byte) 1);
    }

    @Override // defpackage.n410
    public boolean v0(z210 z210Var) {
        return false;
    }

    @Override // defpackage.n410
    public boolean w(zmh zmhVar) {
        zmhVar.getClass();
        return ((fgh) d0(zmhVar)).f() != ((fgh) E(zmhVar)).f();
    }

    public void w0(x0k x0kVar, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        x0kVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2031344211);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? wceVar.h(x0kVar) : wceVar.j(x0kVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ss4.i.k(dpy.f(x0kVar.a), new tb60(new bpy(R.string.button_ok), function0), null, null, null, null, null, null, wceVar, 0, 252);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) this, (Object) x0kVar, function0, i2, (byte) 27);
        }
    }

    @Override // defpackage.n410
    public boolean x(zmh zmhVar) {
        zmhVar.getClass();
        cut cutVarN = N(zmhVar);
        return (cutVarN != null ? L0(cutVarN) : null) != null;
    }

    @Override // defpackage.n410
    public c94 x0(cut cutVar) {
        xcw xcwVarU0 = U0(cutVar);
        if (xcwVarU0 instanceof c94) {
            return (c94) xcwVarU0;
        }
        return null;
    }

    @Override // defpackage.n410
    public boolean y0(z210 z210Var) {
        return z210Var.equals(tos.a.b(Object.class));
    }

    @Override // defpackage.n410
    public boolean z(cut cutVar) {
        cutVar.getClass();
        return L0(cutVar) != null;
    }

    @Override // defpackage.n410
    public boolean z0(c94 c94Var) {
        return false;
    }

    public /* synthetic */ gjk(byte b) {
        this.b = b;
    }

    @Override // defpackage.l7i
    public void A(i8i i8iVar) {
    }

    @Override // defpackage.n410
    public void L(cut cutVar) {
    }

    @Override // defpackage.n410
    public void E0(cut cutVar, z210 z210Var) {
    }
}
