package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import androidx.media3.common.ParserException;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.InvocationTargetException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class hj30 {
    public static final gh5 a = new gh5(false, -270521690, new rh5(2));
    public static final gh5 b = new gh5(false, 1075232517, new rh5(3));
    public static final gh5 c = new gh5(false, -1873980572, new rh5(4));
    public static final gh5 d = new gh5(false, 1580175125, new zh5(1));
    public static final gh5 e = new gh5(false, 1317888817, new gi5(16));
    public static final gh5 f = new gh5(false, 505392929, new li5(29));
    public static final String[] g = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] h = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] i = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    public static final i650 j = new i650(27);

    public static final void A(float f2, x1a x1aVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1704263);
        int i3 = i2 | (wceVar.e(f2) ? 4 : 2) | (wceVar.f(x1aVar.ordinal()) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            long jD = wy8.d.d(wceVar);
            long j2 = x1aVar.getPillColor().a(wceVar, 0).a;
            ka3 ka3Var = jy9.g;
            o7lVar2 = o7lVar;
            o7l o7lVarN = jq6.n(1.0f, o7lVar2, false);
            boolean zG = ((i3 & 14) == 4) | wceVar.g(jD) | wceVar.g(j2);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == qk5.a) {
                nk4 nk4Var = new nk4(jD, f2, j2, (byte) 1);
                wceVar.R0(nk4Var);
                objO0 = nk4Var;
            }
            o7l o7lVarX = yg8.x(o7lVarN, (Function1) objO0);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarX);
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
            ofj ofjVar = ofj.p;
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(fx8.o, null, null, m8g.Small, l29.d, wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jq3(f2, (Object) x1aVar, (Object) o7lVar2, i2, (byte) 2);
        }
    }

    public static final void B(bcc bccVar, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-621156226);
        int i3 = (wceVar.h(bccVar) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            jy9.r.B(bccVar.a, bccVar.b, function0, null, null, false, bccVar.d, null, 0, 0, wceVar, (i3 << 3) & 896, 4024);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xdc(bccVar, function0, i2, (byte) 0);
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
    public static final void C(Function1 function1, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1185217765);
        int i4 = i2 & 6;
        fk3 fk3Var = fk3.a;
        if (i4 == 0) {
            i3 = (wceVar.h(fk3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Float fValueOf = Float.valueOf(0.0f);
            mx8 mx8Var = zfx.a;
            Pair[] pairArr = {new Pair(fValueOf, new vz4(d19.d.d(wceVar))), new Pair(Float.valueOf(0.75f), new vz4(py8.d.d(wceVar)))};
            boolean zJ = wceVar.j(pairArr);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new ucr(pairArr, (byte) 21);
                wceVar.R0(objO0);
            }
            o7l o7lVarO = o41.O(phw.v(phw.e(yg8.x(l7l.b, (Function1) objO0), 1.0f), 3));
            zfx.b.getClass();
            float f2 = y29.H;
            o7l o7lVarA = fk3Var.a(ut3.I0(o7lVarO, f2, y29.E, f2, y29.G), jy9.j);
            boolean zH = ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(j39Var);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new vdc(j39Var, function1, b2);
                wceVar.R0(objO1);
            }
            o7l o7lVarR = nh60.r(o7lVarA, (Function1) objO1);
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarR);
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
            gh5Var.invoke(y05.a, wceVar, Integer.valueOf(((i3 >> 3) & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wdc(function1, gh5Var, i2);
        }
    }

    public static final void D(gfc gfcVar, Function1 function1, Function1 function2, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1580300330);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(fk3.a) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(gfcVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            C(function2, szr.K(-976916971, wceVar, new vr(gfcVar, function1, (byte) 23)), wceVar, ((i3 >> 6) & SyslogConstants.LOG_ALERT) | (i3 & 14) | 384);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) gfcVar, (Object) function1, (Object) function2, i2, (byte) 6);
        }
    }

    public static final void E(cpy cpyVar, cpy cpyVar2, uiy uiyVar, o7 o7Var, boolean z, o7l o7lVar, rk5 rk5Var, int i2) {
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-739658002);
        int i3 = i2 | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(cpyVar2) ? 32 : 16) | (wceVar.f(uiyVar.ordinal()) ? 256 : 128) | (wceVar.j(o7Var) ? 2048 : 1024) | (wceVar.i(z) ? 16384 : 8192) | (wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            x05 x05VarA = v05.a(new j42(4.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            if (cpyVar == null) {
                wceVar.F0(-1732033698);
                wceVar.w(false);
            } else {
                wceVar.F0(-1732033697);
                int i4 = i3 >> 6;
                F(cpyVar, o7Var, z, null, wceVar, (i3 & 14) | 64 | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896));
                wceVar.w(false);
            }
            if (cpyVar2 == null) {
                wceVar.F0(-1731815117);
                wceVar.w(false);
                z2 = true;
            } else {
                wceVar.F0(-1731815116);
                vlf.u.I(cpyVar2, e78.T(l7l.b, "LayerMenuItem.SubTitleText"), null, o7Var.n(), uiyVar, 0, 0, null, null, null, wceVar, ((i3 >> 3) & 14) | 48 | (57344 & (i3 << 6)), 0, 996);
                wceVar.w(false);
                z2 = true;
            }
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia0((Object) cpyVar, (Object) cpyVar2, (Object) uiyVar, (Object) o7Var, z, o7lVar, i2, (byte) 5);
        }
    }

    public static final void F(cpy cpyVar, o7 o7Var, boolean z, o7l o7lVar, rk5 rk5Var, int i2) {
        cpy cpyVar2;
        int i3;
        wce wceVar;
        o7l o7lVar2;
        l7l l7lVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1413551871);
        if ((i2 & 6) == 0) {
            cpyVar2 = cpyVar;
            i3 = (wceVar2.h(cpyVar2) ? 4 : 2) | i2;
        } else {
            cpyVar2 = cpyVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar2.h(o7Var) : wceVar2.j(o7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.i(z) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            idu iduVarA = hdu.a(al6.b, jy9.n, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar2, l7lVar2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf.u.y(cpyVar2, e78.T(new uvh(1.0f, true), "LayerMenuItem.TitleText"), null, o7Var.f(), riy.Size200, null, null, 0, 2, null, wceVar2, (i4 & 14) | 100687872, 0, 740);
            wceVar = wceVar2;
            if (z) {
                wceVar.F0(-598657041);
                oz2 oz2Var = oz2.Beta;
                oz2Var.getClass();
                owm owmVar = new owm((Object) oz2Var, (byte) 7);
                zfx.b.getClass();
                l7lVar = l7lVar2;
                owmVar.W(0, 0, wceVar, ut3.J0(l7lVar2, y29.C, 0.0f, 0.0f, 0.0f, 14));
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                wceVar.F0(-598520579);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) cpyVar, (Object) o7Var, z, (Object) o7lVar2, i2, (byte) 10);
        }
    }

    public static final void G(Object obj, ArrayList arrayList) {
        if (arrayList.contains(obj)) {
            arrayList.remove(obj);
        } else {
            arrayList.add(obj);
        }
    }

    public static void H(long j2, lop lopVar, jbz[] jbzVarArr) {
        int i2;
        int iZ;
        while (true) {
            if (lopVar.a() <= 1) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (lopVar.a() == 0) {
                    i2 = -1;
                    break;
                }
                int iZ2 = lopVar.z();
                i3 += iZ2;
                if (iZ2 != 255) {
                    i2 = i3;
                    break;
                }
            }
            int i4 = 0;
            do {
                if (lopVar.a() == 0) {
                    i4 = -1;
                    break;
                } else {
                    iZ = lopVar.z();
                    i4 += iZ;
                }
            } while (iZ == 255);
            int i5 = lopVar.b + i4;
            if (i4 == -1 || i4 > lopVar.a()) {
                sm30.I("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i5 = lopVar.c;
            } else if (i2 == 4 && i4 >= 8) {
                int iZ3 = lopVar.z();
                int iG = lopVar.G();
                int iM = iG == 49 ? lopVar.m() : 0;
                int iZ4 = lopVar.z();
                if (iG == 47) {
                    lopVar.N(1);
                }
                boolean z = iZ3 == 181 && (iG == 49 || iG == 47) && iZ4 == 3;
                if (iG == 49) {
                    z &= iM == 1195456820;
                }
                if (z) {
                    I(j2, lopVar, jbzVarArr);
                }
            }
            lopVar.M(i5);
        }
    }

    public static void I(long j2, lop lopVar, jbz[] jbzVarArr) {
        int iZ = lopVar.z();
        if ((iZ & 64) != 0) {
            lopVar.N(1);
            int i2 = (iZ & 31) * 3;
            int i3 = lopVar.b;
            for (jbz jbzVar : jbzVarArr) {
                lopVar.M(i3);
                jbzVar.g(i2, lopVar);
                ln1.F(j2 != -9223372036854775807L);
                jbzVar.a(j2, 1, i2, 0, null);
            }
        }
    }

    public static final boolean J(String str, String str2) {
        return Intrinsics.f(str, str2);
    }

    public static final String K(Context context, long j2, long j3) {
        context.getClass();
        ri1.a.getClass();
        return ri1.a(context) + "lists/" + j2 + "/profile_photo?user_id=" + j3 + "&size=large&show_placeholder=no&key=" + z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
    }

    public static final String L(Context context, long j2, long j3) {
        context.getClass();
        ri1.a.getClass();
        return ri1.a(context) + "lists/" + j2 + "/profile_photo?user_id=" + j3 + "&size=small&show_placeholder=no&key=" + z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
    }

    public static int M(String str) {
        return str.hashCode();
    }

    public static boolean N(String str) {
        Object fctVar;
        xi30 xi30Var = xi30.b;
        str.getClass();
        try {
            ect ectVar = gct.c;
            fctVar = Uri.parse(str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        Uri uri = (Uri) fctVar;
        if (uri != null && c.n(uri.getScheme(), "http", true)) {
            return ((Boolean) xi30Var.invoke(uri.getHost())).booleanValue();
        }
        return true;
    }

    public static final o7l O(o7l o7lVar, t61 t61Var, x5i x5iVar, lly llyVar) {
        return o7lVar.d(new e3i(t61Var, x5iVar, llyVar));
    }

    public static edj P(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!waj.W(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.a("Couldn't find xmp metadata", null);
        }
        ofg ofgVar = sfg.c;
        cqs cqsVarQ = cqs.f;
        long j2 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (waj.W(xmlPullParserNewPullParser, "rdf:Description")) {
                int i2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    String strO = waj.O(xmlPullParserNewPullParser, g[i3]);
                    if (strO != null) {
                        if (Integer.parseInt(strO) != 1) {
                            break loop0;
                        }
                        int i4 = 0;
                        while (true) {
                            if (i4 < 4) {
                                String strO2 = waj.O(xmlPullParserNewPullParser, h[i4]);
                                if (strO2 != null) {
                                    j2 = Long.parseLong(strO2);
                                    if (j2 != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i4++;
                            }
                            j2 = -9223372036854775807L;
                            break;
                        }
                        while (true) {
                            if (i2 >= 2) {
                                ofg ofgVar2 = sfg.c;
                                cqsVarQ = cqs.f;
                                break;
                            }
                            String strO3 = waj.O(xmlPullParserNewPullParser, i[i2]);
                            if (strO3 != null) {
                                cqsVarQ = sfg.A(new mbl("image/jpeg", 0L, 0L), new mbl("video/mp4", Long.parseLong(strO3), 0L));
                                break;
                            }
                            i2++;
                        }
                    }
                }
                return null;
            }
            if (waj.W(xmlPullParserNewPullParser, "Container:Directory")) {
                cqsVarQ = Q(xmlPullParserNewPullParser, "Container", "Item");
            } else if (waj.W(xmlPullParserNewPullParser, "GContainer:Directory")) {
                cqsVarQ = Q(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!waj.V(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (cqsVarQ.isEmpty()) {
            break loop0;
        }
        return new edj(j2, cqsVarQ);
        return null;
    }

    public static cqs Q(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        nfg nfgVarS = sfg.s();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (waj.W(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strO = waj.O(xmlPullParser, strConcat3);
                String strO2 = waj.O(xmlPullParser, strConcat4);
                String strO3 = waj.O(xmlPullParser, strConcat5);
                String strO4 = waj.O(xmlPullParser, strConcat6);
                if (strO == null || strO2 == null) {
                    return cqs.f;
                }
                nfgVarS.b(new mbl(strO, strO3 != null ? Long.parseLong(strO3) : 0L, strO4 != null ? Long.parseLong(strO4) : 0L));
            }
        } while (!waj.V(xmlPullParser, strConcat2));
        return nfgVarS.g();
    }

    public static Intent R(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return context.registerReceiver(broadcastReceiver, intentFilter, null, null, 2);
    }

    public static boolean S(Activity activity, String str) {
        try {
            return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    public static void T(Activity activity, y yVar, Function0 function0, String str) {
        activity.getClass();
        yVar.getClass();
        if (activity.isFinishing() || activity.isDestroyed() || yVar.F(str) != null) {
            return;
        }
        a aVar = new a(yVar);
        aVar.j(0, (Fragment) function0.invoke(), str, 1);
        aVar.h(true, true);
    }

    public static String U(int i2) {
        Object[] objArr = {Integer.valueOf(Color.red(i2)), Integer.valueOf(Color.green(i2)), Integer.valueOf(Color.blue(i2)), Double.valueOf(((double) Color.alpha(i2)) / 255.0d)};
        String str = va20.a;
        return String.format(Locale.US, "rgba(%d,%d,%d,%.3f)", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    public static final ld4 V(ze4 ze4Var) {
        id4 id4Var;
        jd4 jd4Var;
        fd4 fd4Var;
        hd4 hd4Var;
        ze4Var.getClass();
        long j2 = ze4Var.a;
        String str = ze4Var.b;
        str.getClass();
        String str2 = ze4Var.c;
        String str3 = ze4Var.d;
        String str4 = ze4Var.e;
        str4.getClass();
        se4 se4Var = ze4Var.f;
        se4Var.getClass();
        int i2 = pj1.a[se4Var.ordinal()];
        if (i2 == 1) {
            id4Var = id4.Upcoming;
        } else if (i2 == 2) {
            id4Var = id4.Ended;
        } else {
            if (i2 != 3) {
                k530.a();
                return null;
            }
            id4Var = id4.Active;
        }
        Instant instant = Instant.parse(ze4Var.g);
        instant.getClass();
        Instant instant2 = Instant.parse(ze4Var.h);
        instant2.getClass();
        ye4 ye4Var = ze4Var.i;
        ye4Var.getClass();
        xe4 xe4Var = ye4Var.a;
        xe4Var.getClass();
        int i3 = pj1.b[xe4Var.ordinal()];
        if (i3 == 1) {
            jd4Var = jd4.NotJoined;
        } else if (i3 == 2) {
            jd4Var = jd4.Completed;
        } else if (i3 == 3) {
            jd4Var = jd4.Joined;
        } else {
            if (i3 != 4) {
                k530.a();
                return null;
            }
            jd4Var = jd4.Left;
        }
        jd4 jd4Var2 = jd4Var;
        String str5 = ye4Var.b;
        kd4 kd4Var = new kd4(jd4Var2, str5 != null ? Instant.parse(str5) : null, ye4Var.c, ye4Var.d, ye4Var.e, ye4Var.f, ye4Var.g);
        ke4 ke4Var = ze4Var.j;
        if (ke4Var != null) {
            String str6 = ke4Var.b;
            List list = ke4Var.a;
            List list2 = list;
            if (list2 == null || list2.isEmpty() || str6 == null || StringsKt.T(str6)) {
                fd4Var = null;
            } else {
                fd4Var = new fd4(list, str6);
            }
        } else {
            fd4Var = null;
        }
        ne4 ne4Var = ze4Var.l;
        if (ne4Var != null) {
            String str7 = ne4Var.a;
            String str8 = ne4Var.b;
            String str9 = ne4Var.c;
            qe4 qe4Var = ne4Var.d;
            hd4Var = new hd4(str7, str8, str9, qe4Var != null ? new gd4(qe4Var.a, qe4Var.b) : null);
            j2 = j2;
        } else {
            hd4Var = null;
        }
        return new ld4(j2, str, str2, str3, str4, id4Var, instant, instant2, kd4Var, fd4Var, hd4Var);
    }

    public static final List W(vie vieVar) {
        return iz4.j(Double.valueOf(vieVar.c), Double.valueOf(vieVar.b));
    }

    public static final ieh X(x9l x9lVar) {
        Class clsQ = xa20.q(x9lVar);
        ieh iehVar = (ieh) (clsQ != null ? tos.a.b(clsQ) : null);
        if (iehVar != null) {
            return iehVar;
        }
        ktg.i(x9lVar.h(), "Type parameter container is not resolved: ");
        return null;
    }

    public static String Y(String str) {
        return d6e.B("GeoJsonGeometry(value=", str, ")");
    }

    public static final void a(m8g m8gVar, o7l o7lVar, rk5 rk5Var, int i2) {
        m8g m8gVar2;
        o7l o7lVar2;
        m8gVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1443244530);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            m8gVar2 = m8gVar;
            o7lVar2 = o7lVar;
            ofj.p.a(new w8g(R.drawable.qazaqtour_logo_color_48), c9g.b, null, o7lVar2, m8gVar2, null, wceVar, 28080, 32);
        } else {
            m8gVar2 = m8gVar;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(m8gVar2, o7lVar2, i2, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00db  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void b(final apy apyVar, o7l o7lVar, riy riyVar, riy riyVar2, int i2, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        int i6;
        boolean z;
        final riy riyVar3;
        final riy riyVar4;
        final o7l o7lVar2;
        final int i7;
        f6s f6sVarE;
        boolean z2;
        Object objO0;
        uhl uhlVar;
        boolean zH;
        Object objO1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-473635157);
        int i8 = (wceVar.h(apyVar) ? 4 : 2) | i3;
        int i9 = i4 & 2;
        if (i9 != 0) {
            i5 = i8 | 48;
        } else {
            i5 = i8 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        int i10 = i4 & 4;
        if (i10 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= wceVar.f(riyVar == null ? -1 : riyVar.ordinal()) ? 256 : 128;
        }
        int i11 = i5 | 3072;
        int i12 = i4 & 16;
        if (i12 == 0) {
            if ((i3 & 24576) == 0) {
                i6 = i2;
                i11 |= wceVar.f(i6) ? 16384 : 8192;
            }
            if ((i11 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i11 & 1, z)) {
                if (i9 != 0) {
                    o7lVar = l7l.b;
                }
                if (i10 != 0) {
                    riyVar3 = riy.Size400;
                } else {
                    riyVar3 = riyVar;
                }
                riyVar4 = riy.Size400;
                if (i12 != 0) {
                    i6 = 1;
                }
                z2 = (i11 & 14) == 4;
                objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (z2 || objO0 == pk5Var) {
                    objO0 = b.d(new zkf(apyVar, riyVar3, i6), vlf.t);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) objO0;
                alf alfVar = (alf) uhlVar.getValue();
                zH = wceVar.h(uhlVar);
                objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new pb(riyVar4, uhlVar, (byte) 15);
                    wceVar.R0(objO1);
                }
                t(alfVar, (Function0) objO1, o7lVar, wceVar, (i11 << 3) & 896);
            } else {
                wceVar.w0();
                riyVar3 = riyVar;
                riyVar4 = riyVar2;
            }
            o7lVar2 = o7lVar;
            i7 = i6;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: in2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        hj30.b(apyVar, o7lVar2, riyVar3, riyVar4, i7, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i11 = i5 | 27648;
        i6 = i2;
        if ((i11 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i11 & 1, z)) {
            if (i9 != 0) {
                o7lVar = l7l.b;
            }
            if (i10 != 0) {
                riyVar3 = riy.Size400;
            } else {
                riyVar3 = riyVar;
            }
            riyVar4 = riy.Size400;
            if (i12 != 0) {
                i6 = 1;
            }
            if ((i11 & 14) == 4) {
            }
            objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z2) {
                objO0 = b.d(new zkf(apyVar, riyVar3, i6), vlf.t);
                wceVar.R0(objO0);
            } else {
                objO0 = b.d(new zkf(apyVar, riyVar3, i6), vlf.t);
                wceVar.R0(objO0);
            }
            uhlVar = (uhl) objO0;
            alf alfVar2 = (alf) uhlVar.getValue();
            zH = wceVar.h(uhlVar);
            objO1 = wceVar.o0();
            if (zH) {
                objO1 = new pb(riyVar4, uhlVar, (byte) 15);
                wceVar.R0(objO1);
            } else {
                objO1 = new pb(riyVar4, uhlVar, (byte) 15);
                wceVar.R0(objO1);
            }
            t(alfVar2, (Function0) objO1, o7lVar, wceVar, (i11 << 3) & 896);
        } else {
            wceVar.w0();
            riyVar3 = riyVar;
            riyVar4 = riyVar2;
        }
        o7lVar2 = o7lVar;
        i7 = i6;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: in2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hj30.b(apyVar, o7lVar2, riyVar3, riyVar4, i7, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(i1r i1rVar, cpy cpyVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1255101160);
        int i3 = (wceVar.f(i1rVar.ordinal()) ? 4 : 2) | i2 | (wceVar.h(cpyVar) ? 32 : 16);
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            idu iduVarA = hdu.a(new j42(12.0f, true, new b31((byte) 25)), jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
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
            i1r.Companion.getClass();
            h1r.a(i1rVar).e(k1r.Medium, wceVar, 6);
            if (cpyVar == null) {
                wceVar.F0(-1304147683);
                wceVar.w(false);
            } else {
                wceVar.F0(-1304147682);
                cd2.k(h1r.a(i1rVar), cpyVar, wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(i1rVar, cpyVar, i2, b2);
        }
    }

    public static final void d(x1a x1aVar, o7l o7lVar, rk5 rk5Var, int i2) {
        x1a x1aVar2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1872549369);
        int i3 = (wceVar.f(x1aVar.ordinal()) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            x1aVar2 = x1aVar;
            o7lVar2 = o7lVar;
            coj.a(x1aVar2, o7lVar2, null, null, wceVar, i3 & 126, 12);
        } else {
            x1aVar2 = x1aVar;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(x1aVar2, o7lVar2, i2, (byte) 15);
        }
    }

    public static final void e(ith ithVar, gh5 gh5Var, gh5 gh5Var2, gh5 gh5Var3, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        l7l l7lVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1015691247);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(ithVar) : wceVar.j(ithVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(gh5Var3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = i3 >> 3;
            gh5Var.invoke(wceVar, Integer.valueOf(i4 & 14));
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            Object objValueOf = Integer.valueOf((i4 & SyslogConstants.LOG_ALERT) | 6);
            kdu kduVar = kdu.a;
            gh5Var2.invoke(kduVar, wceVar, objValueOf);
            zfx.b.getClass();
            float f2 = y29.E;
            l7l l7lVar2 = l7l.b;
            e78.d(wceVar, phw.n(l7lVar2, f2));
            int i5 = i3;
            E(ithVar.n(), ithVar.l(), ithVar.k(), ithVar.m(), ithVar.e(), kduVar.a(0.75f, l7lVar2, true), wceVar, 4096);
            ipe ipeVarA = ithVar.a();
            hpe hpeVar = ipeVarA instanceof hpe ? (hpe) ipeVarA : null;
            if (hpeVar == null) {
                wceVar.F0(-1333912357);
                wceVar.w(false);
                l7lVar = l7lVar2;
            } else {
                wceVar.F0(-1333912356);
                l7lVar = l7lVar2;
                e78.d(wceVar, phw.n(l7lVar, f2));
                h1r h1rVar = i1r.Companion;
                i1r i1rVar = hpeVar.a;
                h1rVar.getClass();
                h1r.a(i1rVar).a(phw.n(l7lVar, 20.0f), wceVar, 6);
                wceVar.w(false);
            }
            e78.d(wceVar, phw.n(l7lVar, f2));
            hza.i((i5 >> 9) & 14, gh5Var3, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) ithVar, (Object) gh5Var, (Object) gh5Var2, (Object) gh5Var3, (Object) o7lVar, i2, (byte) 23);
        }
    }

    public static final void f(w5x w5xVar, Function0 function0, Function1 function1, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        uhl uhlVar;
        Object bk6Var;
        vlf vlfVar = vlf.t;
        w5xVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2034258506);
        int i4 = i2 | (wceVar.h(w5xVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        byte b2 = 0;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            kf7 kf7Var = (kf7) w5xVar.getValue();
            kf7Var.getClass();
            Boolean boolValueOf = Boolean.valueOf(!(kf7Var instanceof ff7));
            boolean z = (i4 & 14) == 4;
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (z || objO1 == pk5Var) {
                objO1 = new df7(w5xVar, uhlVar2, continuation, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO1);
            tfg tfgVarB = ((kf7) w5xVar.getValue()).b();
            cpy title = ((kf7) w5xVar.getValue()).getTitle();
            ((kf7) w5xVar.getValue()).getClass();
            boolean zH = wceVar.h(tfgVarB) | wceVar.h(title) | wceVar.h(null) | wceVar.h(((kf7) w5xVar.getValue()).getDescription()) | ((i4 & 896) == 256);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                if (((kf7) w5xVar.getValue()).b().b.isEmpty()) {
                    i3 = i4;
                    objO2 = y9a.b;
                    uhlVar = uhlVar2;
                } else {
                    vei veiVarB = kotlin.collections.a.b();
                    cpy title2 = ((kf7) w5xVar.getValue()).getTitle();
                    ((kf7) w5xVar.getValue()).getClass();
                    veiVarB.add(new zj6(title2, ((kf7) w5xVar.getValue()).getDescription()));
                    tfg tfgVarB2 = ((kf7) w5xVar.getValue()).b();
                    int i5 = 10;
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVarB2));
                    Iterator it = tfgVarB2.b.iterator();
                    while (it.hasNext()) {
                        tfg tfgVarB3 = ((id7) it.next()).b();
                        ArrayList arrayList2 = new ArrayList(jz4.q(i5, tfgVarB3));
                        for (ed7 ed7Var : tfgVarB3.b) {
                            if (ed7Var instanceof qc7) {
                                qc7 qc7Var = (qc7) ed7Var;
                                mc7 mc7Var = mc7.a;
                                x8g x8gVar = qc7Var.a;
                                bpy bpyVar = new bpy(R.string.custom_routes_menu_back);
                                tfg tfgVar = qc7Var.b;
                                ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar));
                                for (Iterator it2 = tfgVar.b.iterator(); it2.hasNext(); it2 = it2) {
                                    rc7 rc7Var = (rc7) it2.next();
                                    arrayList3.add(new bk6(rc7Var.getText(), null, null, null, rc7Var.a(), null, null, rc7Var.b(), new bp5((byte) 18, (Object) rc7Var, function1), 238));
                                }
                                bk6Var = new ck6(isg.G(new dk6(0, isg.c0(arrayList3))), bpyVar, x8gVar);
                            } else {
                                bk6Var = new bk6(ed7Var.getText(), null, null, null, ed7Var.a(), null, null, ed7Var.b(), new bp5((byte) 19, (Object) ed7Var, function1), 238);
                            }
                            arrayList2.add(bk6Var);
                            uhlVar2 = uhlVar2;
                            i4 = i4;
                        }
                        arrayList.add(new dk6(0, isg.c0(arrayList2)));
                        uhlVar2 = uhlVar2;
                        i4 = i4;
                        i5 = 10;
                    }
                    i3 = i4;
                    uhlVar = uhlVar2;
                    veiVarB.addAll(arrayList);
                    objO2 = kotlin.collections.a.a(veiVarB);
                }
                wceVar.R0(objO2);
            } else {
                i3 = i4;
                uhlVar = uhlVar2;
            }
            List list = (List) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = b.d(new mu3(isg.H(new ek6[0]), izk.a), vlfVar);
                wceVar.R0(objO3);
            }
            uhl uhlVar3 = (uhl) objO3;
            List list2 = list;
            if (!list2.isEmpty()) {
                uhlVar3.setValue(new mu3(isg.c0(list2), ((kf7) w5xVar.getValue()).a()));
            }
            int i6 = ok6.a;
            nk6.a.a(((mu3) uhlVar3.getValue()).a, null, ((kf7) w5xVar.getValue()).c(), ((mu3) uhlVar3.getValue()).b, uhlVar, function0, gh5Var, wceVar, ((i3 << 12) & 458752) | 1597440, 2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) w5xVar, function0, (b4e) function1, (Object) gh5Var, i2, (byte) 24);
        }
    }

    public static final void g(ftg ftgVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1015229710);
        int i3 = (wceVar.j(ftgVar) ? 4 : 2) | i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            int i4 = rg8.a[((qg8) ut3.d0(((sg8) ftgVar.c).b, wceVar, 0).getValue()).ordinal()];
            if (i4 == 1) {
                wceVar.F0(-678167274);
                wceVar.w(false);
            } else if (i4 == 2) {
                wceVar.F0(-678165717);
                si3.a((uy0) ftgVar.d, wceVar, 48);
                wceVar.w(false);
            } else {
                if (i4 != 3) {
                    throw yjx.p(wceVar, -678168362, false);
                }
                wceVar.F0(-678160494);
                dl5.c((d03) ftgVar.e, (wz2) ftgVar.f, (rmj) ftgVar.g, (zz2) ftgVar.h, wceVar, 28672);
                wceVar.w(false);
            }
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(ftgVar, o7lVar, i2, (byte) 6);
        }
    }

    public static final void h(float f2, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1742553936);
        int i3 = i2 | (wceVar.e(f2) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            long jC = vz4.c(a19.d.d(wceVar), 0.2f);
            w5x w5xVarB = ub1.b(ixr.c(f2, 0.03f, 0.97f), null, "DifficultyPointerPosition", wceVar, 3072, 22);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            float f3 = y29.E;
            o7l o7lVarG = phw.g(o7lVarE2, f3);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG);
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
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            float f4 = y29.D;
            rj3.a(yg8.m(hzg.i(o7lVarD, pwt.b(f4)), ofj.C(new Pair[]{new Pair(Float.valueOf(0.0f), b600.f.d.a(wceVar, 0)), new Pair(Float.valueOf(0.33f), d600.f.d.a(wceVar, 0)), new Pair(Float.valueOf(0.66f), c600.f.d.a(wceVar, 0)), new Pair(Float.valueOf(1.0f), e600.f.d.a(wceVar, 0))}), null, 0.0f, 6), wceVar, 0);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            ja3 ja3Var = jy9.m;
            h42 h42Var = al6.b;
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarD2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            kdu kduVar = kdu.a;
            e78.d(wceVar, kduVar.a(0.01f, l7lVar, true));
            i(jC, wceVar, 6);
            e78.d(wceVar, kduVar.a(0.32666668f, l7lVar, true));
            i(jC, wceVar, 6);
            e78.d(wceVar, kduVar.a(0.32666668f, l7lVar, true));
            i(jC, wceVar, 6);
            e78.d(wceVar, kduVar.a(0.32666668f, l7lVar, true));
            i(jC, wceVar, 6);
            e78.d(wceVar, kduVar.a(0.00999999f, l7lVar, true));
            wceVar.w(true);
            o7l o7lVarD3 = phw.d(l7lVar, 1.0f);
            idu iduVarA2 = hdu.a(h42Var, jy9.l, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarD3);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            e78.d(wceVar, kduVar.a(((Number) w5xVarB.getValue()).floatValue(), phw.e(l7lVar, ((Number) w5xVarB.getValue()).floatValue()), false));
            o7l o7lVarQ0 = ln1.q0(phw.n(l7lVar, f3), -(f3 / 2.0f), 0.0f, 2);
            long j2 = vz4.e;
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(yg8.n(o7lVarQ0, j2, owtVar), owtVar);
            mok mokVarC2 = rj3.c(jy9.g, false);
            int iHashCode5 = Long.hashCode(wceVar.T);
            q2q q2qVarP5 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, o7lVarI);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP5, wa1Var2);
            u.A(iHashCode5, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF5, wa1Var4);
            rj3.a(yg8.n(hzg.i(phw.n(l7lVar, f4), owtVar), vz4.b, bb20.k), wceVar, 0);
            wceVar.w(true);
            wceVar.w(true);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, 4.0f));
            e250.c(phw.e(l7lVar, 1.0f), null, false, pjf.f, wceVar, 3078, 6);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pf9(f2, i2, (byte) 0);
        }
    }

    public static final void i(long j2, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-941240882);
        int i3 = (wceVar.g(j2) ? 32 : 16) | i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            rj3.a(yg8.n(hzg.i(phw.n(l7l.b, 8.0f), pwt.a), j2, bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qf9(j2, i2, b2);
        }
    }

    public static final void j(pm9 pm9Var, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        Function0 function1;
        wce wceVar;
        pm9Var.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-770598121);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(pm9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function1 = function0;
            i3 |= wceVar2.j(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if (!wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar = wceVar2;
            wceVar.w0();
        } else if (z) {
            wceVar2.F0(-288207163);
            ofj ofjVar = ofj.p;
            o7l o7lVarT = e78.T(o7lVar, "LayerMenuItem.DownloadIcon");
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            wceVar = wceVar2;
            ofjVar.o(dx8.r, "Download icon (disabled, layer is offline)", o7lVarT, m8g.Small, c29.d, wceVar, 3120, 0);
            wceVar.w(false);
        } else {
            wceVar2.F0(-287847594);
            evg.i.B(pm9Var, function1, m8g.Small, e78.T(o7lVar, "LayerMenuItem.DownloadButton"), wceVar2, ((i3 >> 3) & SyslogConstants.LOG_ALERT) | (i3 & 14) | 24960, 0);
            wceVar = wceVar2;
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) pm9Var, z, (Object) function0, (Object) o7lVar, i2, (byte) 11);
        }
    }

    public static final void k(final float f2, final x1a x1aVar, final cpy cpyVar, cpy cpyVar2, final uoy uoyVar, final Function0 function0, final Function0 function1, final o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        cpy cpyVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(735458521);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.e(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(x1aVar.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(cpyVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            cpyVar3 = cpyVar2;
            i3 |= wceVar.h(cpyVar3) ? 2048 : 1024;
        } else {
            cpyVar3 = cpyVar2;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(uoyVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.h(o7lVar) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            final cpy cpyVar4 = cpyVar3;
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), !szr.D(wceVar), null, szr.K(1762981475, wceVar, new Function2() { // from class: q2a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
                        ja3 ja3Var = jy9.m;
                        o7l o7lVarP = e78.p(o7lVar, new kn(function1, (byte) 6));
                        mx8 mx8Var = zfx.a;
                        long jD = py8.d.d(wceVar2);
                        owt owtVar = pwt.a;
                        o7l o7lVarC = androidx.compose.foundation.b.c(hzg.i(yg8.n(o7lVarP, jD, owtVar), owtVar), false, null, null, function0, 15);
                        float f3 = y29.C;
                        o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarC, f3, 0.0f, y29.G, 0.0f, 10), 0.0f, 6.0f, 1);
                        czg czgVar = czg.Min;
                        o7l o7lVarU0 = ut3.u0(o7lVarH0, czgVar);
                        idu iduVarA = hdu.a(j42Var, ja3Var, wceVar2, 48);
                        int iHashCode = Long.hashCode(wceVar2.T);
                        q2q q2qVarP = wceVar2.p();
                        o7l o7lVarF = e78.F(wceVar2, o7lVarU0);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar);
                        } else {
                            wceVar2.U0();
                        }
                        wa1 wa1Var = ik5.g;
                        h7z.f(wceVar2, iduVarA, wa1Var);
                        wa1 wa1Var2 = ik5.f;
                        h7z.f(wceVar2, q2qVarP, wa1Var2);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        wa1 wa1Var3 = ik5.j;
                        h7z.b(wceVar2, numValueOf, wa1Var3);
                        qa0 qa0Var = ik5.k;
                        h7z.e(wceVar2, qa0Var);
                        wa1 wa1Var4 = ik5.d;
                        h7z.f(wceVar2, o7lVarF, wa1Var4);
                        float f4 = f2;
                        keh.f(Boolean.valueOf(f4 >= 1.0f), null, null, null, szr.K(-1983917728, wceVar2, new vt4(x1aVar, f4)), wceVar2, 24576, 14);
                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                        int iHashCode2 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP2 = wceVar2.p();
                        l7l l7lVar = l7l.b;
                        o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, x05VarA, wa1Var);
                        h7z.f(wceVar2, q2qVarP2, wa1Var2);
                        u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                        h7z.f(wceVar2, o7lVarF2, wa1Var4);
                        o7l o7lVarU1 = ut3.u0(l7lVar, czgVar);
                        idu iduVarA2 = hdu.a(al6.b, ja3Var, wceVar2, 48);
                        int iHashCode3 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP3 = wceVar2.p();
                        o7l o7lVarF3 = e78.F(wceVar2, o7lVarU1);
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, iduVarA2, wa1Var);
                        h7z.f(wceVar2, q2qVarP3, wa1Var2);
                        u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                        h7z.f(wceVar2, o7lVarF3, wa1Var4);
                        ofj ofjVar = ofj.p;
                        mx8 mx8Var2 = mx8.a;
                        dx8 dx8Var = dx8.o;
                        m8g m8gVar = m8g.ExtraSmall;
                        o29 o29Var = o29.d;
                        ofjVar.o(dx8Var, null, ut3.J0(l7lVar, 0.0f, 0.0f, 2.0f, 0.0f, 11), m8gVar, o29Var, wceVar2, 3504, 0);
                        vlf vlfVar = vlf.u;
                        if (1.0f <= 0.0d) {
                            emg.a("invalid weight; must be greater than zero");
                        }
                        uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false);
                        Boolean bool = Boolean.TRUE;
                        vlfVar.J(cpyVar, uvhVar, null, null, null, 2, 1, null, bool, null, wceVar2, 102432768, 668);
                        e78.d(wceVar2, phw.r(l7lVar, f3));
                        ofjVar.o(ax8.h, null, ut3.J0(l7lVar, 0.0f, 0.0f, 2.0f, 0.0f, 11), m8gVar, o29Var, wceVar2, 3504, 0);
                        if (1.0f <= 0.0d) {
                            emg.a("invalid weight; must be greater than zero");
                        }
                        vlfVar.J(cpyVar4, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), null, null, null, 2, 1, null, bool, null, wceVar2, 102432768, 668);
                        wceVar2.w(true);
                        vlfVar.I(uoyVar, null, null, o29Var, uiy.Size100, 0, 0, null, bool, null, wceVar2, 100687872, 0, 742);
                        wceVar2.w(true);
                        wceVar2.w(true);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 3072, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d99(f2, x1aVar, cpyVar, cpyVar2, uoyVar, function0, function1, o7lVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(qq4 qq4Var, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        uhl uhlVar;
        Object qsVar;
        Continuation continuation;
        byte b2;
        Object obj;
        byte b3;
        Object obj2;
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(406439833);
        int i3 = i2 | (wceVar.h(qq4Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            Object obj3 = qk5.a;
            Object obj4 = objO0;
            if (objO0 == obj3) {
                Object objD = b.d(null, vlf.t);
                wceVar.R0(objD);
                obj4 = objD;
            }
            uhl uhlVar2 = (uhl) obj4;
            if (qq4Var != null) {
                String str = qq4Var.a;
                qq4 qq4Var2 = (qq4) uhlVar2.getValue();
                String str2 = qq4Var2 != null ? qq4Var2.a : null;
                if (str2 == null ? false : Intrinsics.f(str, str2)) {
                    qq4 qq4Var3 = (qq4) uhlVar2.getValue();
                    if ((qq4Var3 != null ? qq4Var3.b : 0.0f) < 1.0f) {
                        uhlVar2.setValue(qq4Var);
                    }
                } else {
                    uhlVar2.setValue(qq4Var);
                }
            }
            Boolean boolValueOf = Boolean.valueOf(qq4Var == null);
            qq4 qq4Var4 = (qq4) uhlVar2.getValue();
            Float fValueOf = qq4Var4 != null ? Float.valueOf(qq4Var4.b) : null;
            boolean z = (i3 & 14) == 4;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = z | (i4 == 32);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == obj3) {
                uhlVar = uhlVar2;
                continuation = null;
                qsVar = new qs(qq4Var, function1, uhlVar, continuation, (byte) 18);
                wceVar.R0(qsVar);
            } else {
                uhlVar = uhlVar2;
                qsVar = objO1;
                continuation = null;
            }
            isg.m(boolValueOf, fValueOf, (Function2) qsVar, wceVar);
            Boolean boolValueOf2 = Boolean.valueOf(qq4Var != null);
            boolean z3 = i4 == 32;
            Object objO2 = wceVar.o0();
            Object obj5 = objO2;
            if (z3 || objO2 == obj3) {
                Object hv1Var = new hv1((byte) 3, continuation, function1);
                wceVar.R0(hv1Var);
                obj5 = hv1Var;
            }
            isg.k(wceVar, boolValueOf2, (Function2) obj5);
            qq4 qq4Var5 = (qq4) uhlVar.getValue();
            if (qq4Var5 == null) {
                wceVar.F0(737349641);
                wceVar.w(false);
            } else {
                wceVar.F0(737349642);
                float f2 = qq4Var5.b;
                x1a x1aVar = qq4Var5.c;
                cpy cpyVar = qq4Var5.d;
                cpy cpyVar2 = qq4Var5.e;
                uoy uoyVar = qq4Var5.f;
                boolean z4 = ((i3 & 896) == 256) | (i4 == 32);
                Object objO3 = wceVar.o0();
                if (z4 || objO3 == obj3) {
                    b2 = 1;
                    Object p07Var = new p07(function1, function0, b2);
                    wceVar.R0(p07Var);
                    obj = p07Var;
                } else {
                    b2 = 1;
                    obj = objO3;
                }
                Function0 function2 = (Function0) obj;
                if (i4 != 32) {
                    b2 = 0;
                }
                int i5 = b2 | (wceVar.h(qq4Var5) ? 1 : 0);
                Object objO4 = wceVar.o0();
                if (i5 != 0 || objO4 == obj3) {
                    b3 = 0;
                    Object p2aVar = new p2a(function1, qq4Var5, b3);
                    wceVar.R0(p2aVar);
                    obj2 = p2aVar;
                } else {
                    b3 = 0;
                    obj2 = objO4;
                }
                k(f2, x1aVar, cpyVar, cpyVar2, uoyVar, function2, (Function0) obj2, o7lVar, wceVar, (i3 << 12) & 29360128);
                wceVar.w(b3);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) qq4Var, (Object) function1, function0, (Object) o7lVar, i2, (byte) 7);
        }
    }

    public static final void m(jba jbaVar, boolean z, boolean z2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-619356093);
        int i3 = i2 | (wceVar.h(jbaVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.i(z2) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarT = e78.T(l7lVar, "LayerMenuItem.EndContent");
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarT);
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
            if (jbaVar != null) {
                if (jbaVar instanceof hba) {
                    wceVar.F0(1630601618);
                    x((hba) jbaVar, z, z2, function0, null, wceVar, i3 & 8190);
                    wceVar.w(false);
                } else if (jbaVar instanceof iba) {
                    wceVar.F0(1630610657);
                    wceVar.w(false);
                } else if (jbaVar instanceof eba) {
                    wceVar.F0(-990570016);
                    ofj ofjVar = ofj.p;
                    bx8 bx8Var = bx8.k;
                    m8g m8gVar = m8g.Medium;
                    mx8 mx8Var = zfx.a;
                    l29 l29Var = l29.d;
                    bx8Var.a(c9g.b, wceVar).getClass();
                    ofjVar.o(bx8Var, "", null, m8gVar, l29Var, wceVar, 3072, 4);
                    wceVar = wceVar;
                    wceVar.w(false);
                }
                wceVar.w(true);
                o7lVar2 = l7lVar;
            }
            throw yjx.p(wceVar, 1630599492, false);
        }
        wceVar.w0();
        o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga0(jbaVar, z, z2, function0, o7lVar2, i2, (byte) 2);
        }
    }

    public static final void n(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1489815632);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new awc((byte) 22);
                wceVar.R0(objO0);
            }
            ipa ipaVarA = bpa.p(1, (Function1) objO0).a(bpa.f(null, 3));
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new awc((byte) 23);
                wceVar.R0(objO1);
            }
            j740.g(z, o7lVar, ipaVarA, bpa.t(1, (Function1) objO1).a(bpa.g(null, 3)), null, szr.K(2055539848, wceVar, new kn(function0, (byte) 9)), wceVar, (i3 & 14) | 200064 | ((i3 >> 3) & SyslogConstants.LOG_ALERT), 16);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xx2(z, function0, o7lVar, i2, (byte) 1);
        }
    }

    public static final void o(h0p h0pVar, int i2, String str, String str2, rk5 rk5Var, int i3) {
        int i4;
        h0pVar.getClass();
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-330953657);
        byte b2 = 2;
        if ((i3 & 6) == 0) {
            i4 = (wceVar.h(h0pVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.h(str) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.h(str2) ? 2048 : 1024;
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            l0p l0pVar = new l0p(h0pVar, i2, b2);
            l7l l7lVar = l7l.b;
            o7l o7lVarZ = ln1.Z(l7lVar, l0pVar);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarZ);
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
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str;
            rcg rcgVarA = pcgVar.a();
            yh6 yh6Var = ofj.g;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            long jC = new o05(str2).c(wceVar);
            ejs ejsVar = bb20.k;
            p45.c(rcgVarA, null, yg8.n(o7lVarD, jC, ejsVar), null, yh6Var, wceVar, 1572912, 4024);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            c19 c19Var = c19.d;
            rj3.a(yg8.m(yg8.n(o7lVarD2, vz4.c(c19Var.d(wceVar), 0.2f), ejsVar), ofj.M(iz4.j(new vz4(vz4.c(c19Var.d(wceVar), 0.7f)), new vz4(d19.d.d(wceVar)), new vz4(vz4.c(c19Var.d(wceVar), 0.7f))), 0.0f, 0.0f, 14), null, 0.0f, 6), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nw2((byte) 3, i2, i3, (Object) h0pVar, (Object) str, (Object) str2);
        }
    }

    public static final void p(h0p h0pVar, int i2, c5s c5sVar, String str, Function0 function0, rk5 rk5Var, int i3) {
        int i4;
        String str2;
        int i5;
        c5s c5sVar2;
        h0p h0pVar2;
        h0pVar.getClass();
        c5sVar.getClass();
        String str3 = c5sVar.e;
        str.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1535049813);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.h(h0pVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.j(c5sVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            str2 = str;
            i4 |= wceVar.h(str2) ? 2048 : 1024;
        } else {
            str2 = str;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar.j(function0) ? 16384 : 8192;
        }
        int i6 = i4;
        if (wceVar.t0(i6 & 1, (i6 & 9363) != 9362)) {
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o(h0pVar, i2, str2, str3, wceVar, ((i6 >> 3) & 896) | (i6 & 126));
            o7l o7lVarJ0 = ut3.J0(l7lVar, 24.0f, 0.0f, 0.0f, 24.0f, 6);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            e78.d(wceVar, sh5.c(wceVar, o7lVarF2, wa1Var4, 1.0f, true));
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            if (0.7f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(0.7f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.7f, true);
            byte b2 = 0;
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            c5sVar2 = c5sVar;
            String str4 = c5sVar2.a;
            mcf mcfVar = mcf.GuideCard;
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 24.0f, 7);
            o7lVarJ1.getClass();
            byte b3 = 1;
            h0pVar2 = h0pVar;
            i5 = i2;
            eg4.l(str4, ln1.Z(o7lVarJ1, new l0p(h0pVar2, i5, b3)), mcfVar, 0L, 0L, 3, 255, wceVar, 1769856, 24);
            jy9 jy9Var = jy9.r;
            o7l o7lVarJ2 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 40.0f, 7);
            o7lVarJ2.getClass();
            o7l o7lVarZ = ln1.Z(o7lVarJ2, new l0p(h0pVar2, i5, b3));
            bpy bpyVar = new bpy(R.string.guides_explore_button_text);
            xp3 xp3Var = xp3.MEDIUM;
            float f2 = bq3.a;
            mx8 mx8Var = zfx.a;
            pl8 pl8VarA = bq3.a(py8.d.d(wceVar), 0L, 0L, 0L, wceVar, 14);
            c19 c19Var = c19.d;
            jy9Var.v(bpyVar, null, function0, new zp3(c19Var, c19Var), pl8VarA, xp3Var, true, o7lVarZ, null, false, null, null, 0, 0, wceVar, ((i6 >> 6) & 896) | 1769520, 0, 32512);
            wceVar = wceVar;
            o7l o7lVarE = phw.e(phw.g(l7lVar, 12.0f), 1.0f);
            o7lVarE.getClass();
            rj3.a(yg8.n(ln1.Z(o7lVarE, new l0p(h0pVar2, i5, b2)), new o05(str3).c(wceVar), bb20.k), wceVar, 0);
            wceVar.w(true);
            if (0.3f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            e78.d(wceVar, new uvh(0.3f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.3f, true));
            wceVar.w(true);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            i5 = i2;
            c5sVar2 = c5sVar;
            h0pVar2 = h0pVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tbe((byte) 1, i5, i3, h0pVar2, c5sVar2, str, function0);
        }
    }

    public static final void q(xbf xbfVar, q31 q31Var, q2e q2eVar, jv1 jv1Var, rk5 rk5Var, int i2) {
        xbfVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(299403453);
        int i3 = (wceVar.j(xbfVar) ? 4 : 2) | i2 | (wceVar.j(q31Var) ? 32 : 16) | (wceVar.j(q2eVar) ? 256 : 128) | (wceVar.j(jv1Var) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1288861383, wceVar, new gbf(xbfVar, jv1Var, q31Var, q2eVar)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gbf(xbfVar, q31Var, q2eVar, jv1Var, i2);
        }
    }

    public static final void r(ith ithVar, o7l o7lVar, Function0 function0, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar;
        boolean z;
        l7l l7lVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1364347188);
        int i3 = i2 | (wceVar2.h(ithVar) ? 4 : 2) | 48 | (wceVar2.j(function0) ? 256 : 128);
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean zF = ithVar.f();
            l7l l7lVar2 = l7l.b;
            if (zF) {
                wceVar2.F0(1991725790);
                zfx.b.getClass();
                float f2 = y29.C;
                e78.d(wceVar2, phw.n(l7lVar2, f2));
                wceVar = wceVar2;
                jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                e78.d(wceVar, phw.n(l7lVar2, f2));
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                wceVar.F0(1991894926);
                wceVar.w(false);
            }
            if (ithVar.i() >= 1) {
                wceVar.F0(1991931847);
                zfx.b.getClass();
                e78.d(wceVar, phw.n(l7lVar2, y29.E));
                wceVar.w(false);
            } else {
                wceVar.F0(1992000078);
                wceVar.w(false);
            }
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            cpy cpyVarD = ithVar.d();
            if (cpyVarD == null) {
                wceVar.F0(-554822232);
                wceVar.w(false);
                wceVar2 = wceVar;
                z = false;
                l7lVar = l7lVar2;
            } else {
                wceVar.F0(-554822231);
                vlf vlfVar = vlf.u;
                o7l o7lVarT = e78.T(l7lVar2, "LayerMenuItem.HeaderText");
                riy riyVar = riy.Size200;
                mx8 mx8Var = zfx.a;
                wceVar2 = wceVar;
                z = false;
                l7lVar = l7lVar2;
                vlfVar.y(cpyVarD, o7lVarT, null, l29.d, riyVar, null, null, 0, 0, null, wceVar2, 24624, 0, 996);
                wceVar2.w(false);
            }
            if (ithVar.h()) {
                wceVar2.F0(-554482471);
                zfx.b.getClass();
                e78.d(wceVar2, phw.n(l7lVar, y29.C));
                ofj ofjVar = ofj.p;
                boolean z2 = (i3 & 896) == 256 ? true : z;
                Object objO0 = wceVar2.o0();
                if (z2 || objO0 == qk5.a) {
                    objO0 = new hua(function0, (byte) 20);
                    wceVar2.R0(objO0);
                }
                o7l o7lVarT2 = e78.T(androidx.compose.foundation.b.c(l7lVar, false, null, null, (Function0) objO0, 15), "LayerMenuItem.InfoIcon");
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                ofjVar.o(ex8.i, uq50.d0(wceVar2, R.string.button_more_info_content_description), o7lVarT2, m8g.ExtraSmall, null, wceVar2, 3072, 16);
                wceVar2.w(z);
            } else {
                wceVar2.F0(-553966414);
                wceVar2.w(z);
            }
            wceVar2.w(true);
            zfx.b.getClass();
            e78.d(wceVar2, phw.n(l7lVar, y29.E));
            o7lVar2 = l7lVar;
        } else {
            wceVar2.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(ithVar, o7lVar2, function0, i2, (byte) 16);
        }
    }

    public static final void s(aa3 aa3Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1362784256);
        int i3 = (wceVar.h(aa3Var) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            cpy title = aa3Var.getTitle();
            riy riyVar = riy.Size400;
            tbi tbiVar = tbi.d;
            tbi tbiVarA = tbi.a(tbiVar);
            Boolean bool = Boolean.FALSE;
            vlfVar.y(title, null, null, null, riyVar, null, tbiVarA, 0, 0, bool, wceVar, 805330944, 0, 430);
            e78.d(wceVar, phw.g(l7l.b, 4.0f));
            vlfVar.I(aa3Var.a(), null, null, null, uiy.Size200, 0, 0, null, bool, tbi.a(tbiVar), wceVar, 100687872, 0, 238);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(aa3Var, i2, (byte) 18);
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
    public static final void t(alf alfVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-19365655);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar2.h(alfVar) : wceVar2.j(alfVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & 14;
            boolean z = i4 == 4 || ((i3 & 8) != 0 && wceVar2.h(alfVar));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            int i5 = i3;
            vlf vlfVar = vlf.u;
            o7l o7lVarJ0 = ut3.J0(phw.e(o7lVar, 1.0f), 0.0f, 0.0f, alfVar.c(), 0.0f, 11);
            boolean zH = wceVar2.h(uhlVar);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new vf(uhlVar, (byte) 8);
                wceVar2.R0(objO1);
            }
            o7l o7lVarZ = yg8.z(o7lVarJ0, (Function1) objO1);
            cpy title = alfVar.getTitle();
            riy riyVarB = alfVar.b();
            int iA = alfVar.a();
            boolean zH2 = (i4 == 4 || ((i5 & 8) != 0 && wceVar2.j(alfVar))) | ((i5 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.h(uhlVar);
            Object objO2 = wceVar2.o0();
            if (zH2 || objO2 == pk5Var) {
                objO2 = new lr((Object) alfVar, (Object) function0, (Object) uhlVar, (byte) 6);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            vlfVar.y(title, o7lVarZ, null, null, riyVarB, (Function1) objO2, null, iA, 3, null, wceVar, 0, 0, 588);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) alfVar, (Object) function0, (Object) o7lVar, i2, (byte) 11);
        }
    }

    public static final void u(o3x o3xVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1303421638);
        int i3 = (wceVar.h(o3xVar) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        byte b2 = 0;
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7lVar2 = o7lVar;
            wceVar.w0();
        } else if (Intrinsics.f(o3xVar, m3x.a)) {
            wceVar.F0(-1542251221);
            zfx.b.getClass();
            e78.d(wceVar, phw.o(o7lVar, y29.I, 0.0f));
            wceVar.w(false);
            o7lVar2 = o7lVar;
        } else if (o3xVar instanceof l3x) {
            wceVar.F0(-565000777);
            l3x l3xVar = (l3x) o3xVar;
            o7lVar2 = o7lVar;
            fos.q(l3xVar.a, o7lVar2, null, l3xVar.b, wceVar, i3 & SyslogConstants.LOG_ALERT, 4);
            wceVar.w(false);
        } else {
            o7lVar2 = o7lVar;
            if (!(o3xVar instanceof n3x)) {
                throw yjx.p(wceVar, -1542252498, false);
            }
            wceVar.F0(-564726086);
            fos.r(((n3x) o3xVar).a, (i3 << 3) & 896, wceVar, o7lVar2);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cth(o3xVar, o7lVar2, i2, b2);
        }
    }

    public static final void v(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-868622725);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.j(function0) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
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
            dl5.m(function1, null, null, null, null, null, 0L, null, wceVar, (i4 >> 3) & 14, 254);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            a8g a8gVar = a8g.SMALL;
            y7g y7gVar = y7g.b;
            String strD0 = uq50.d0(wceVar, R.string.button_back_on_click_label);
            String strD1 = uq50.d0(wceVar, R.string.button_back_content_description);
            o7l o7lVarY = o41.Y(fk3.a.a(l7lVar, ka3Var));
            zfx.b.getClass();
            vlfVar.x(bx8Var, strD1, strD0, ut3.J0(o7lVarY, y29.G, 0.0f, 0.0f, 0.0f, 14), false, a8gVar, null, y7gVar, function0, wceVar, ((i4 << 24) & 234881024) | 12779520, 80);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t9f(function0, function1, o7lVar2, i2, (byte) 1);
        }
    }

    public static final void w(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(82933440);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.j(function0) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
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
            dl5.t(function1, null, null, null, null, null, 0L, null, wceVar, (i4 >> 3) & 14, 254);
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            a8g a8gVar = a8g.SMALL;
            y7g y7gVar = y7g.b;
            String strD0 = uq50.d0(wceVar, R.string.button_back_on_click_label);
            String strD1 = uq50.d0(wceVar, R.string.button_back_content_description);
            o7l o7lVarY = o41.Y(fk3.a.a(l7lVar, ka3Var));
            zfx.b.getClass();
            vlfVar.x(bx8Var, strD1, strD0, ut3.J0(o7lVarY, y29.G, 0.0f, 0.0f, 0.0f, 14), false, a8gVar, null, y7gVar, function0, wceVar, ((i4 << 24) & 234881024) | 12779520, 80);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t9f(function0, function1, o7lVar2, i2, (byte) 2);
        }
    }

    public static final void x(hba hbaVar, boolean z, boolean z2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        Function0 function1;
        o7l o7lVar2;
        l7l l7lVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1417804624);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(hbaVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function1 = function0;
            i3 |= wceVar.j(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        int i4 = i3 | 24576;
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            if (hbaVar != null) {
                boolean z3 = hbaVar instanceof gba;
                l7l l7lVar2 = l7l.b;
                if (z3) {
                    wceVar.F0(1109501599);
                    pm9 pm9Var = ((gba) hbaVar).a;
                    int i5 = i4 & SyslogConstants.LOG_ALERT;
                    int i6 = i4 >> 3;
                    j(pm9Var, z, function1, l7lVar2, wceVar, i5 | (i6 & 896) | (i6 & 7168));
                    l7lVar = l7lVar2;
                    wceVar.w(false);
                } else {
                    l7lVar = l7lVar2;
                    if (hbaVar instanceof fba) {
                        wceVar.F0(1109850287);
                        egc.z.i(((fba) hbaVar).a.c(wceVar, 0), z2, e78.T(phw.n(l7lVar, 24.0f), "LayerMenuItem.Checkbox"), !z, function0, null, wceVar, ((i4 >> 3) & SyslogConstants.LOG_ALERT) | ((i4 << 3) & 57344), 32);
                        wceVar.w(false);
                    }
                }
                o7lVar2 = l7lVar;
            }
            throw yjx.p(wceVar, 1005618641, false);
        }
        wceVar.w0();
        o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(hbaVar, z, z2, function0, o7lVar2, i2, (byte) 2);
        }
    }

    public static final void y(ith ithVar, o7l o7lVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2, int i3) {
        Function0 function3;
        int i4;
        Function0 function4;
        int i5;
        o7l o7lVar2;
        Function0 function5;
        float f2;
        o7l o7lVarF0;
        ithVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1824837733);
        int i6 = i2 | (wceVar.h(ithVar) ? 4 : 2);
        int i7 = i6 | 48;
        int i8 = i3 & 4;
        if (i8 != 0) {
            i4 = i6 | 432;
            function3 = function0;
        } else {
            function3 = function0;
            i4 = i7 | (wceVar.j(function3) ? 256 : 128);
        }
        int i9 = i4 | (wceVar.j(function1) ? 2048 : 1024);
        int i10 = i3 & 16;
        if (i10 != 0) {
            i5 = i9 | 24576;
            function4 = function2;
        } else {
            function4 = function2;
            i5 = i9 | (wceVar.j(function4) ? 16384 : 8192);
        }
        if (wceVar.t0(i5 & 1, (i5 & 9363) != 9362)) {
            pk5 pk5Var = qk5.a;
            if (i8 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new alg((byte) 20);
                    wceVar.R0(objO0);
                }
                function3 = (Function0) objO0;
            }
            Function0 function6 = function3;
            if (i10 != 0) {
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new alg((byte) 21);
                    wceVar.R0(objO1);
                }
                function4 = (Function0) objO1;
            }
            boolean z = ithVar instanceof eth;
            boolean z2 = ithVar.c() instanceof fba;
            long j2 = ithVar.b().a(wceVar, 0).a;
            if (ithVar instanceof fth) {
                zfx.b.getClass();
                y29 y29Var = y29.a;
                f2 = 1.5f;
            } else {
                zfx.b.getClass();
                y29 y29Var2 = y29.a;
                f2 = 1.0f;
            }
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(-909878525);
                wceVar.w(false);
                o7lVarF0 = l7lVar;
            } else {
                wceVar.F0(-909899264);
                wceVar.F0(1634383332);
                o7lVarF0 = a930.v(l7lVar, null, function6, 3);
                wceVar.w(false);
                wceVar.w(false);
            }
            if (!z2) {
                o7lVarF0 = uq50.m(o7lVarF0, f2, j2, pwt.b(y29.m));
            }
            if (z2) {
                wceVar.F0(-909878525);
                wceVar.w(false);
            } else {
                wceVar.F0(-909899264);
                wceVar.F0(-471597770);
                o7lVarF0 = ut3.F0(o7lVarF0, y29.D);
                wceVar.w(false);
                wceVar.w(false);
            }
            e(ithVar, szr.K(-1491026024, wceVar, new voh(ithVar, function4, (byte) 3)), szr.K(1325489409, wceVar, new d0d(z, (Object) ithVar, (byte) 2)), szr.K(522819354, wceVar, new dy((Object) ithVar, z, (Object) function1, (byte) 17)), e78.T(o7lVarF0, "LayerMenuItem.Root"), wceVar, (i5 & 14) | 3504);
            o7lVar2 = l7lVar;
            function5 = function6;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            function5 = function3;
        }
        Function0 function7 = function4;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uy4(ithVar, o7lVar2, function5, function1, function7, i2, i3);
        }
    }

    public static final void z(bcc bccVar, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1082445520);
        int i3 = i2 | (wceVar.h(bccVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            jy9Var.t(bccVar.a, bccVar.b, function0, ut3.J0(o7lVarE, 0.0f, y29.E, 0.0f, 0.0f, 13), null, false, bccVar.d, null, null, 0, 0, wceVar, (i3 << 3) & 896, 0, 4016);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xdc(bccVar, function0, i2, (byte) 1);
        }
    }
}
