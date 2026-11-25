package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c5q {
    public static final gh5 a = new gh5(false, -26605034, new if4(24));
    public static final gh5 b = new gh5(false, 761666418, new xh5(4));
    public static final gh5 c = new gh5(false, -435387114, new xh5(5));
    public static final gh5 d = new gh5(false, -863890956, new gi5(8));
    public static final gh5 e = new gh5(false, 857001030, new ji5((byte) 12));
    public static final gh5 f = new gh5(false, 1241722918, new ji5(HttpConstants.CR));
    public static final gh5 g = new gh5(false, 582656837, new ji5((byte) 14));
    public static final p h = new p((byte) 16);
    public static final i650 i = new i650(12);
    public static final /* synthetic */ int j = 0;

    public static final boolean A(Throwable th) {
        return (th instanceof ExecuteNetworkCall$ResponseFailureException) && ((ExecuteNetworkCall$ResponseFailureException) th).b == 404;
    }

    public static final boolean B(wb2 wb2Var) {
        wb2Var.getClass();
        String str = wb2Var.b;
        return StringsKt.L(str, "mapbox.com", false) && (StringsKt.L(str, "feedback", false) || StringsKt.L(str, "contribute", false));
    }

    public static final boolean C(int i2, String str) {
        char cCharAt = str.charAt(i2);
        return 'A' <= cCharAt && cCharAt < '[';
    }

    public static String D(String str, String str2) {
        return u.j(str, " - ", str2, " not found.");
    }

    public static String E(String str) {
        return d6e.B("No ", str, " in API Model.");
    }

    public static PorterDuff.Mode F(ge3 ge3Var) {
        if (ge3Var == null) {
            return null;
        }
        switch (he3.a[ge3Var.ordinal()]) {
            case 1:
                return PorterDuff.Mode.CLEAR;
            case 2:
                return PorterDuff.Mode.SRC;
            case 3:
                return PorterDuff.Mode.DST;
            case 4:
                return PorterDuff.Mode.SRC_OVER;
            case 5:
                return PorterDuff.Mode.DST_OVER;
            case 6:
                return PorterDuff.Mode.SRC_IN;
            case 7:
                return PorterDuff.Mode.DST_IN;
            case 8:
                return PorterDuff.Mode.SRC_OUT;
            case 9:
                return PorterDuff.Mode.DST_OUT;
            case 10:
                return PorterDuff.Mode.SRC_ATOP;
            case 11:
                return PorterDuff.Mode.DST_ATOP;
            case 12:
                return PorterDuff.Mode.XOR;
            case 13:
                return PorterDuff.Mode.ADD;
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.OVERLAY;
            case 17:
                return PorterDuff.Mode.DARKEN;
            case 18:
                return PorterDuff.Mode.LIGHTEN;
            default:
                return null;
        }
    }

    public static long G(Long l) {
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static void H(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Animator animator = (Animator) arrayList.get(i2);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static final void I(ekw ekwVar, int i2, Object obj) {
        int iG = ekwVar.g(i2);
        Object[] objArr = ekwVar.c;
        Object obj2 = objArr[iG];
        objArr[iG] = qk5.a;
        if (obj == obj2) {
            return;
        }
        wk5.a("Slot table is out of sync (expected " + obj + ", got " + obj2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public static final void J(int i2, int i3, List list) {
        int iW = w(i2, list);
        if (iW < 0) {
            iW = -(iW + 1);
        }
        while (iW < list.size() && ((tzg) list.get(iW)).b < i3) {
        }
    }

    public static final void K(l8i l8iVar, zjs zjsVar, RecyclerView recyclerView) {
        recyclerView.getClass();
        l8iVar.getClass();
        zjsVar.getClass();
        l8iVar.getLifecycle().a(new o6c(l8iVar, zjsVar, recyclerView));
    }

    public static final o7l L(o7l o7lVar, zxm zxmVar, Function1 function1, hly hlyVar, Function1 function2) {
        return o7lVar.d(new sjy(zxmVar, function1, hlyVar, function2));
    }

    public static final p26 M(d26 d26Var, Context context) {
        d26Var.getClass();
        context.getClass();
        gn3 gn3Var = new gn3(context, false);
        wq10 user = d26Var.getConnection().getUser();
        String strO = d6e.o(user.getFirstName(), ServerSentEventKt.SPACE, user.getLastName());
        String suggestionContextText = kpx.toSuggestionContextText(d26Var.getConnection(), gn3Var);
        jpx suggestionContext = d26Var.getConnection().getSuggestionContext();
        ri1.a.getClass();
        String strA = ri1.a(context);
        long remoteId = user.getRemoteId();
        oeg oegVar = new oeg(strA, d6e.j(remoteId, "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400);
        return new p26(strO, suggestionContextText, suggestionContext, oegVar.p, user.getRemoteId(), d26Var.getConnection().getAcceptLink(), d26Var.getConnection().getDenyLink(), d26Var.getConnection().getUser().isPro());
    }

    public static final ArrayList N(muc mucVar) {
        y3q y3qVar;
        List<fuc> list = mucVar.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (fuc fucVar : list) {
            wtc wtcVar = fucVar.b;
            if (wtcVar == null) {
                k530.f("Tagged pet profile is missing");
                return null;
            }
            long j2 = wtcVar.a;
            String str = wtcVar.b;
            String str2 = wtcVar.c;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            Long l = fucVar.a;
            z3q z3qVar = l != null ? new z3q(l.longValue()) : null;
            cuc cucVar = wtcVar.d;
            if (cucVar != null) {
                Long l2 = cucVar.a;
                if (l2 == null) {
                    k530.f("Pet profile photo id is missing");
                    return null;
                }
                long jLongValue = l2.longValue();
                String str4 = cucVar.e;
                if (str4 == null) {
                    k530.f("Pet profile photo hash is missing");
                    return null;
                }
                y3qVar = new y3q(jLongValue, str4);
            } else {
                y3qVar = null;
            }
            arrayList.add(new a4q(j2, str, str3, y3qVar, z3qVar));
        }
        return arrayList;
    }

    public static final String O(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static final zis P(zis zisVar, guh guhVar, guh guhVar2) {
        if (!guhVar.h() || !guhVar2.h()) {
            return zis.e;
        }
        return cn1.e(guhVar2.w(szr.t(guhVar), zisVar.e()), zisVar.d());
    }

    public static final void b(float f2, float f3, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(108216055);
        int i3 = (wceVar.e(f2) ? 4 : 2) | i2 | (wceVar.e(f3) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            chg chgVar = chg.v;
            l7l l7lVar = l7l.b;
            chgVar.p(phw.o(l7lVar, f3, f2), wceVar, 0);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bu4(f2, f3, o7lVar2, i2, (byte) 0);
        }
    }

    public static final void c(tfg tfgVar, Function0 function0, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        tfgVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(409555637);
        int i3 = i2 | (wceVar2.h(tfgVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, py8.d.d(wceVar2), bb20.k);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarN);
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
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarE, y29.G, 0.0f, 30.0f, 0.0f, 10);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarJ0);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            ka3 ka3Var = jy9.f;
            fk3 fk3Var = fk3.a;
            vlfVar.y(new bpy(R.string.custom_route_activity_selection_title), fk3Var.a(l7lVar, ka3Var), null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            vlf vlfVar2 = vlf.j;
            o7l o7lVarA = fk3Var.a(l7lVar, jy9.h);
            mx8 mx8Var2 = mx8.a;
            vlfVar2.r(bx8.D, uq50.d0(wceVar2, R.string.close_button_content_description), uq50.d0(wceVar2, R.string.close_button_content_description), o7lVarA, false, a8g.SMALL, null, null, function0, wceVar2, ((i3 << 21) & 234881024) | 196608, 208);
            wceVar2.w(true);
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            j42 j42Var = new j42(0.0f, true, new b31((byte) 25));
            boolean z = ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new kl(tfgVar, function1, (byte) 1);
                wceVar2.R0(objO0);
            }
            p45.d(o7lVarE2, e1iVarA, null, j42Var, null, null, false, null, (Function1) objO0, wceVar2, 24582, 492);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) tfgVar, function0, (b4e) function1, (Object) o7lVar, i2, (byte) 21);
        }
    }

    public static final void d(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-678561808);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, y29.C, 1);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            o7l o7lVarI = hzg.i(phw.o(l7lVar, 32.0f, 4.0f), pwt.b(2.0f));
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarI, hz8.d.d(wceVar), bb20.k), wceVar, 0);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 23);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010d  */
    /* JADX WARN: Code duplicated, block: B:104:0x014e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0152  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0094  */
    /* JADX WARN: Code duplicated, block: B:60:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed A[PHI: r0 r2 r3 r5 r7
  0x00ed: PHI (r0v29 int) = (r0v15 int), (r0v13 int), (r0v31 int) binds: [B:97:0x0105, B:85:0x00e9, B:86:0x00eb] A[DONT_GENERATE, DONT_INLINE]
  0x00ed: PHI (r2v9 o7l) = (r2v4 o7l), (r2v2 o7l), (r2v2 o7l) binds: [B:97:0x0105, B:85:0x00e9, B:86:0x00eb] A[DONT_GENERATE, DONT_INLINE]
  0x00ed: PHI (r3v13 float) = (r3v8 float), (r3v6 float), (r3v6 float) binds: [B:97:0x0105, B:85:0x00e9, B:86:0x00eb] A[DONT_GENERATE, DONT_INLINE]
  0x00ed: PHI (r5v8 boolean) = (r5v4 boolean), (r5v2 boolean), (r5v2 boolean) binds: [B:97:0x0105, B:85:0x00e9, B:86:0x00eb] A[DONT_GENERATE, DONT_INLINE]
  0x00ed: PHI (r7v8 kotlin.jvm.functions.Function0) = (r7v5 kotlin.jvm.functions.Function0), (r7v2 kotlin.jvm.functions.Function0), (r7v2 kotlin.jvm.functions.Function0) binds: [B:97:0x0105, B:85:0x00e9, B:86:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0101  */
    /* JADX WARN: Code duplicated, block: B:96:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    public static final void e(final boolean z, o7l o7lVar, float f2, boolean z2, Function0 function0, Function0 function1, final gh5 gh5Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        final o7l o7lVar2;
        final float f3;
        int i5;
        boolean z3;
        int i6;
        int i7;
        Function0 function2;
        int i8;
        int i9;
        Function0 function3;
        int i10;
        boolean z4;
        final boolean z5;
        final Function0 function4;
        final Function0 function5;
        f6s f6sVarE;
        int i11;
        pk5 pk5Var;
        Object objO0;
        int i12;
        o7l o7lVar3;
        final float f4;
        final boolean z6;
        final Function0 function6;
        vuh vuhVar;
        Object objO1;
        byte b2;
        Object objO2;
        int i13;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1399805270);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if ((i3 & 4) == 0) {
                    f3 = f2;
                    int i15 = wceVar.e(f3) ? 256 : 128;
                    i4 |= i15;
                } else {
                    f3 = f2;
                }
                i4 |= i15;
            } else {
                f3 = f2;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    z3 = z2;
                    if (wceVar.i(z3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        function2 = function0;
                        if (wceVar.j(function2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        if ((196608 & i2) == 0) {
                            function3 = function1;
                            if (wceVar.j(function3)) {
                                i10 = 131072;
                            } else {
                                i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i4 |= i10;
                        }
                        if ((1572864 & i2) != 0) {
                            if (wceVar.j(gh5Var)) {
                                i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i13 = 524288;
                            }
                            i4 |= i13;
                        }
                        if ((599187 & i4) != 599186) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (wceVar.t0(i4 & 1, z4)) {
                            wceVar.y0();
                            i11 = i2 & 1;
                            pk5Var = qk5.a;
                            if (i11 != 0 || wceVar.R()) {
                                if (i14 != 0) {
                                    o7lVar2 = l7l.b;
                                }
                                if ((i3 & 4) != 0) {
                                    f3 = y29.E;
                                    i4 &= -897;
                                }
                                if (i5 != 0) {
                                    z3 = false;
                                }
                                if (i7 != 0) {
                                    function2 = null;
                                }
                                if (i9 != 0) {
                                    objO0 = wceVar.o0();
                                    if (objO0 == pk5Var) {
                                        objO0 = new ga9((byte) 18);
                                        wceVar.R0(objO0);
                                    }
                                    Function0 function7 = (Function0) objO0;
                                    i12 = i4;
                                    o7lVar3 = o7lVar2;
                                    f4 = f3;
                                    z6 = z3;
                                    function6 = function7;
                                }
                                wceVar.x();
                                o7l o7lVarD = phw.d(o7lVar3, 1.0f);
                                mok mokVarC = rj3.c(jy9.j, false);
                                int iHashCode = Long.hashCode(wceVar.T);
                                q2q q2qVarP = wceVar.p();
                                o7l o7lVarF = e78.F(wceVar, o7lVarD);
                                jk5.j0.getClass();
                                vuhVar = ik5.b;
                                wceVar.J0();
                                o7l o7lVar4 = o7lVar3;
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
                                int i16 = (i12 & 14) | 200064;
                                j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i16, 18);
                                objO1 = wceVar.o0();
                                b2 = 6;
                                if (objO1 == pk5Var) {
                                    objO1 = new z9(b2);
                                    wceVar.R0(objO1);
                                }
                                ipa ipaVarP = bpa.p(1, (Function1) objO1);
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = new z9(b2);
                                    wceVar.R0(objO2);
                                }
                                j740.g(z, null, ipaVarP, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r6v5 */
                                    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                                    /* JADX WARN: Type inference failed for: r6v7 */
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
                                    @Override // defpackage.y3e
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        o7l o7lVarA;
                                        ?? r6;
                                        rk5 rk5Var2 = (rk5) obj2;
                                        int iIntValue = ((Integer) obj3).intValue();
                                        ((od1) obj).getClass();
                                        wce wceVar2 = (wce) rk5Var2;
                                        if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            float f5 = f4;
                                            owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                            l7l l7lVar = l7l.b;
                                            o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                            boolean z7 = z6;
                                            Object obj4 = qk5.a;
                                            Continuation continuation = null;
                                            if (z7) {
                                                wceVar2.F0(45245406);
                                                Object objO3 = wceVar2.o0();
                                                if (objO3 == obj4) {
                                                    objO3 = isg.y(h.b, wceVar2);
                                                    wceVar2.R0(objO3);
                                                }
                                                to6 to6Var = (to6) objO3;
                                                Object objO4 = wceVar2.o0();
                                                if (objO4 == obj4) {
                                                    objO4 = cn3.a(0.0f);
                                                    wceVar2.R0(objO4);
                                                }
                                                hb1 hb1Var = (hb1) objO4;
                                                Object objO5 = wceVar2.o0();
                                                if (objO5 == obj4) {
                                                    objO5 = b.b(0);
                                                    wceVar2.R0(objO5);
                                                }
                                                hqw hqwVar = (hqw) objO5;
                                                uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                                boolean z8 = z;
                                                Boolean boolValueOf = Boolean.valueOf(z8);
                                                boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                                Object objO6 = wceVar2.o0();
                                                if (zI || objO6 == obj4) {
                                                    objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                                    wceVar2.R0(objO6);
                                                }
                                                isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                                Object objO7 = wceVar2.o0();
                                                if (objO7 == obj4) {
                                                    objO7 = new g32(hqwVar, HttpConstants.CR);
                                                    wceVar2.R0(objO7);
                                                }
                                                o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                                boolean zJ = wceVar2.j(hb1Var);
                                                Object objO8 = wceVar2.o0();
                                                if (zJ || objO8 == obj4) {
                                                    objO8 = new kw9(hb1Var, (byte) 0);
                                                    wceVar2.R0(objO8);
                                                }
                                                o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                                Unit unit = Unit.a;
                                                boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                                Object objO9 = wceVar2.o0();
                                                if (zJ2 || objO9 == obj4) {
                                                    objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                                    wceVar2.R0(objO9);
                                                }
                                                o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                                wceVar2.w(false);
                                            } else {
                                                wceVar2.F0(45369623);
                                                wceVar2.w(false);
                                                o7lVarA = l7lVar;
                                            }
                                            o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                            mx8 mx8Var = zfx.a;
                                            o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                            Object objO10 = wceVar2.o0();
                                            if (objO10 == obj4) {
                                                objO10 = u.d(wceVar2);
                                            }
                                            lgl lglVar = (lgl) objO10;
                                            Object objO11 = wceVar2.o0();
                                            if (objO11 == obj4) {
                                                objO11 = new ga9((byte) 19);
                                                wceVar2.R0(objO11);
                                            }
                                            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                            mok mokVarC2 = rj3.c(jy9.c, false);
                                            int iHashCode2 = Long.hashCode(wceVar2.T);
                                            q2q q2qVarP2 = wceVar2.p();
                                            o7l o7lVarF2 = e78.F(wceVar2, o7lVarB);
                                            jk5.j0.getClass();
                                            vuh vuhVar2 = ik5.b;
                                            wceVar2.J0();
                                            if (wceVar2.S) {
                                                wceVar2.o(vuhVar2);
                                            } else {
                                                wceVar2.U0();
                                            }
                                            wa1 wa1Var = ik5.g;
                                            h7z.f(wceVar2, mokVarC2, wa1Var);
                                            wa1 wa1Var2 = ik5.f;
                                            h7z.f(wceVar2, q2qVarP2, wa1Var2);
                                            Integer numValueOf = Integer.valueOf(iHashCode2);
                                            wa1 wa1Var3 = ik5.j;
                                            h7z.b(wceVar2, numValueOf, wa1Var3);
                                            qa0 qa0Var = ik5.k;
                                            h7z.e(wceVar2, qa0Var);
                                            wa1 wa1Var4 = ik5.d;
                                            h7z.f(wceVar2, o7lVarF2, wa1Var4);
                                            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                            int iHashCode3 = Long.hashCode(wceVar2.T);
                                            q2q q2qVarP3 = wceVar2.p();
                                            o7l o7lVarF3 = e78.F(wceVar2, o7lVarE2);
                                            wceVar2.J0();
                                            if (wceVar2.S) {
                                                wceVar2.o(vuhVar2);
                                            } else {
                                                wceVar2.U0();
                                            }
                                            h7z.f(wceVar2, x05VarA, wa1Var);
                                            h7z.f(wceVar2, q2qVarP3, wa1Var2);
                                            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                                            h7z.f(wceVar2, o7lVarF3, wa1Var4);
                                            if (z7) {
                                                wceVar2.F0(-2122179597);
                                                r6 = 0;
                                                c5q.d(null, wceVar2, 0);
                                            } else {
                                                r6 = 0;
                                                wceVar2.F0(-1363046533);
                                            }
                                            wceVar2.w(r6);
                                            gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                            wceVar2.w(true);
                                            wceVar2.w(true);
                                        } else {
                                            wceVar2.w0();
                                        }
                                        return Unit.a;
                                    }
                                }), wceVar, i16, 18);
                                wceVar.w(true);
                                z5 = z6;
                                function4 = function6;
                                f3 = f4;
                                o7lVar2 = o7lVar4;
                            } else {
                                wceVar.w0();
                                if ((i3 & 4) != 0) {
                                    i4 &= -897;
                                }
                            }
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                            wceVar.x();
                            o7l o7lVarD2 = phw.d(o7lVar3, 1.0f);
                            mok mokVarC2 = rj3.c(jy9.j, false);
                            int iHashCode2 = Long.hashCode(wceVar.T);
                            q2q q2qVarP2 = wceVar.p();
                            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
                            jk5.j0.getClass();
                            vuhVar = ik5.b;
                            wceVar.J0();
                            o7l o7lVar5 = o7lVar3;
                            if (wceVar.S) {
                                wceVar.o(vuhVar);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, mokVarC2, ik5.g);
                            h7z.f(wceVar, q2qVarP2, ik5.f);
                            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                            h7z.e(wceVar, ik5.k);
                            h7z.f(wceVar, o7lVarF2, ik5.d);
                            int i17 = (i12 & 14) | 200064;
                            j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i17, 18);
                            objO1 = wceVar.o0();
                            b2 = 6;
                            if (objO1 == pk5Var) {
                                objO1 = new z9(b2);
                                wceVar.R0(objO1);
                            }
                            ipa ipaVarP2 = bpa.p(1, (Function1) objO1);
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new z9(b2);
                                wceVar.R0(objO2);
                            }
                            j740.g(z, null, ipaVarP2, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r6v5 */
                                /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                                /* JADX WARN: Type inference failed for: r6v7 */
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
                                @Override // defpackage.y3e
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    o7l o7lVarA;
                                    ?? r6;
                                    rk5 rk5Var2 = (rk5) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    ((od1) obj).getClass();
                                    wce wceVar2 = (wce) rk5Var2;
                                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                        float f5 = f4;
                                        owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                        l7l l7lVar = l7l.b;
                                        o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                        boolean z7 = z6;
                                        Object obj4 = qk5.a;
                                        Continuation continuation = null;
                                        if (z7) {
                                            wceVar2.F0(45245406);
                                            Object objO3 = wceVar2.o0();
                                            if (objO3 == obj4) {
                                                objO3 = isg.y(h.b, wceVar2);
                                                wceVar2.R0(objO3);
                                            }
                                            to6 to6Var = (to6) objO3;
                                            Object objO4 = wceVar2.o0();
                                            if (objO4 == obj4) {
                                                objO4 = cn3.a(0.0f);
                                                wceVar2.R0(objO4);
                                            }
                                            hb1 hb1Var = (hb1) objO4;
                                            Object objO5 = wceVar2.o0();
                                            if (objO5 == obj4) {
                                                objO5 = b.b(0);
                                                wceVar2.R0(objO5);
                                            }
                                            hqw hqwVar = (hqw) objO5;
                                            uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                            boolean z8 = z;
                                            Boolean boolValueOf = Boolean.valueOf(z8);
                                            boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                            Object objO6 = wceVar2.o0();
                                            if (zI || objO6 == obj4) {
                                                objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                                wceVar2.R0(objO6);
                                            }
                                            isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                            Object objO7 = wceVar2.o0();
                                            if (objO7 == obj4) {
                                                objO7 = new g32(hqwVar, HttpConstants.CR);
                                                wceVar2.R0(objO7);
                                            }
                                            o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                            boolean zJ = wceVar2.j(hb1Var);
                                            Object objO8 = wceVar2.o0();
                                            if (zJ || objO8 == obj4) {
                                                objO8 = new kw9(hb1Var, (byte) 0);
                                                wceVar2.R0(objO8);
                                            }
                                            o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                            Unit unit = Unit.a;
                                            boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                            Object objO9 = wceVar2.o0();
                                            if (zJ2 || objO9 == obj4) {
                                                objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                                wceVar2.R0(objO9);
                                            }
                                            o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                            wceVar2.w(false);
                                        } else {
                                            wceVar2.F0(45369623);
                                            wceVar2.w(false);
                                            o7lVarA = l7lVar;
                                        }
                                        o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                        mx8 mx8Var = zfx.a;
                                        o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                        Object objO10 = wceVar2.o0();
                                        if (objO10 == obj4) {
                                            objO10 = u.d(wceVar2);
                                        }
                                        lgl lglVar = (lgl) objO10;
                                        Object objO11 = wceVar2.o0();
                                        if (objO11 == obj4) {
                                            objO11 = new ga9((byte) 19);
                                            wceVar2.R0(objO11);
                                        }
                                        o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                        mok mokVarC3 = rj3.c(jy9.c, false);
                                        int iHashCode3 = Long.hashCode(wceVar2.T);
                                        q2q q2qVarP3 = wceVar2.p();
                                        o7l o7lVarF3 = e78.F(wceVar2, o7lVarB);
                                        jk5.j0.getClass();
                                        vuh vuhVar2 = ik5.b;
                                        wceVar2.J0();
                                        if (wceVar2.S) {
                                            wceVar2.o(vuhVar2);
                                        } else {
                                            wceVar2.U0();
                                        }
                                        wa1 wa1Var = ik5.g;
                                        h7z.f(wceVar2, mokVarC3, wa1Var);
                                        wa1 wa1Var2 = ik5.f;
                                        h7z.f(wceVar2, q2qVarP3, wa1Var2);
                                        Integer numValueOf = Integer.valueOf(iHashCode3);
                                        wa1 wa1Var3 = ik5.j;
                                        h7z.b(wceVar2, numValueOf, wa1Var3);
                                        qa0 qa0Var = ik5.k;
                                        h7z.e(wceVar2, qa0Var);
                                        wa1 wa1Var4 = ik5.d;
                                        h7z.f(wceVar2, o7lVarF3, wa1Var4);
                                        o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                        int iHashCode4 = Long.hashCode(wceVar2.T);
                                        q2q q2qVarP4 = wceVar2.p();
                                        o7l o7lVarF4 = e78.F(wceVar2, o7lVarE2);
                                        wceVar2.J0();
                                        if (wceVar2.S) {
                                            wceVar2.o(vuhVar2);
                                        } else {
                                            wceVar2.U0();
                                        }
                                        h7z.f(wceVar2, x05VarA, wa1Var);
                                        h7z.f(wceVar2, q2qVarP4, wa1Var2);
                                        u.A(iHashCode4, wceVar2, wa1Var3, wceVar2, qa0Var);
                                        h7z.f(wceVar2, o7lVarF4, wa1Var4);
                                        if (z7) {
                                            wceVar2.F0(-2122179597);
                                            r6 = 0;
                                            c5q.d(null, wceVar2, 0);
                                        } else {
                                            r6 = 0;
                                            wceVar2.F0(-1363046533);
                                        }
                                        wceVar2.w(r6);
                                        gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                        wceVar2.w(true);
                                        wceVar2.w(true);
                                    } else {
                                        wceVar2.w0();
                                    }
                                    return Unit.a;
                                }
                            }), wceVar, i17, 18);
                            wceVar.w(true);
                            z5 = z6;
                            function4 = function6;
                            f3 = f4;
                            o7lVar2 = o7lVar5;
                        } else {
                            wceVar.w0();
                            z5 = z3;
                            function4 = function3;
                        }
                        function5 = function2;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: jw9
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i4 |= 196608;
                    function3 = function1;
                    if ((1572864 & i2) != 0) {
                        if (wceVar.j(gh5Var)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    if ((599187 & i4) != 599186) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (wceVar.t0(i4 & 1, z4)) {
                        wceVar.y0();
                        i11 = i2 & 1;
                        pk5Var = qk5.a;
                        if (i11 != 0) {
                            if (i14 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            if ((i3 & 4) != 0) {
                                f3 = y29.E;
                                i4 &= -897;
                            }
                            if (i5 != 0) {
                                z3 = false;
                            }
                            if (i7 != 0) {
                                function2 = null;
                            }
                            if (i9 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new ga9((byte) 18);
                                    wceVar.R0(objO0);
                                }
                                Function0 function8 = (Function0) objO0;
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function8;
                            } else {
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function3;
                            }
                        } else {
                            if (i14 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            if ((i3 & 4) != 0) {
                                f3 = y29.E;
                                i4 &= -897;
                            }
                            if (i5 != 0) {
                                z3 = false;
                            }
                            if (i7 != 0) {
                                function2 = null;
                            }
                            if (i9 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new ga9((byte) 18);
                                    wceVar.R0(objO0);
                                }
                                Function0 function9 = (Function0) objO0;
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function9;
                            } else {
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function3;
                            }
                        }
                        wceVar.x();
                        o7l o7lVarD3 = phw.d(o7lVar3, 1.0f);
                        mok mokVarC3 = rj3.c(jy9.j, false);
                        int iHashCode3 = Long.hashCode(wceVar.T);
                        q2q q2qVarP3 = wceVar.p();
                        o7l o7lVarF3 = e78.F(wceVar, o7lVarD3);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        o7l o7lVar6 = o7lVar3;
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC3, ik5.g);
                        h7z.f(wceVar, q2qVarP3, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF3, ik5.d);
                        int i18 = (i12 & 14) | 200064;
                        j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i18, 18);
                        objO1 = wceVar.o0();
                        b2 = 6;
                        if (objO1 == pk5Var) {
                            objO1 = new z9(b2);
                            wceVar.R0(objO1);
                        }
                        ipa ipaVarP3 = bpa.p(1, (Function1) objO1);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new z9(b2);
                            wceVar.R0(objO2);
                        }
                        j740.g(z, null, ipaVarP3, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v5 */
                            /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                            /* JADX WARN: Type inference failed for: r6v7 */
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
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                o7l o7lVarA;
                                ?? r6;
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((od1) obj).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    float f5 = f4;
                                    owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                    l7l l7lVar = l7l.b;
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    boolean z7 = z6;
                                    Object obj4 = qk5.a;
                                    Continuation continuation = null;
                                    if (z7) {
                                        wceVar2.F0(45245406);
                                        Object objO3 = wceVar2.o0();
                                        if (objO3 == obj4) {
                                            objO3 = isg.y(h.b, wceVar2);
                                            wceVar2.R0(objO3);
                                        }
                                        to6 to6Var = (to6) objO3;
                                        Object objO4 = wceVar2.o0();
                                        if (objO4 == obj4) {
                                            objO4 = cn3.a(0.0f);
                                            wceVar2.R0(objO4);
                                        }
                                        hb1 hb1Var = (hb1) objO4;
                                        Object objO5 = wceVar2.o0();
                                        if (objO5 == obj4) {
                                            objO5 = b.b(0);
                                            wceVar2.R0(objO5);
                                        }
                                        hqw hqwVar = (hqw) objO5;
                                        uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                        boolean z8 = z;
                                        Boolean boolValueOf = Boolean.valueOf(z8);
                                        boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                        Object objO6 = wceVar2.o0();
                                        if (zI || objO6 == obj4) {
                                            objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                            wceVar2.R0(objO6);
                                        }
                                        isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                        Object objO7 = wceVar2.o0();
                                        if (objO7 == obj4) {
                                            objO7 = new g32(hqwVar, HttpConstants.CR);
                                            wceVar2.R0(objO7);
                                        }
                                        o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                        boolean zJ = wceVar2.j(hb1Var);
                                        Object objO8 = wceVar2.o0();
                                        if (zJ || objO8 == obj4) {
                                            objO8 = new kw9(hb1Var, (byte) 0);
                                            wceVar2.R0(objO8);
                                        }
                                        o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                        Unit unit = Unit.a;
                                        boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                        Object objO9 = wceVar2.o0();
                                        if (zJ2 || objO9 == obj4) {
                                            objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                            wceVar2.R0(objO9);
                                        }
                                        o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(45369623);
                                        wceVar2.w(false);
                                        o7lVarA = l7lVar;
                                    }
                                    o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                    mx8 mx8Var = zfx.a;
                                    o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                    Object objO10 = wceVar2.o0();
                                    if (objO10 == obj4) {
                                        objO10 = u.d(wceVar2);
                                    }
                                    lgl lglVar = (lgl) objO10;
                                    Object objO11 = wceVar2.o0();
                                    if (objO11 == obj4) {
                                        objO11 = new ga9((byte) 19);
                                        wceVar2.R0(objO11);
                                    }
                                    o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                    mok mokVarC4 = rj3.c(jy9.c, false);
                                    int iHashCode4 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP4 = wceVar2.p();
                                    o7l o7lVarF4 = e78.F(wceVar2, o7lVarB);
                                    jk5.j0.getClass();
                                    vuh vuhVar2 = ik5.b;
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar2);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    wa1 wa1Var = ik5.g;
                                    h7z.f(wceVar2, mokVarC4, wa1Var);
                                    wa1 wa1Var2 = ik5.f;
                                    h7z.f(wceVar2, q2qVarP4, wa1Var2);
                                    Integer numValueOf = Integer.valueOf(iHashCode4);
                                    wa1 wa1Var3 = ik5.j;
                                    h7z.b(wceVar2, numValueOf, wa1Var3);
                                    qa0 qa0Var = ik5.k;
                                    h7z.e(wceVar2, qa0Var);
                                    wa1 wa1Var4 = ik5.d;
                                    h7z.f(wceVar2, o7lVarF4, wa1Var4);
                                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                    int iHashCode5 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP5 = wceVar2.p();
                                    o7l o7lVarF5 = e78.F(wceVar2, o7lVarE2);
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar2);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    h7z.f(wceVar2, x05VarA, wa1Var);
                                    h7z.f(wceVar2, q2qVarP5, wa1Var2);
                                    u.A(iHashCode5, wceVar2, wa1Var3, wceVar2, qa0Var);
                                    h7z.f(wceVar2, o7lVarF5, wa1Var4);
                                    if (z7) {
                                        wceVar2.F0(-2122179597);
                                        r6 = 0;
                                        c5q.d(null, wceVar2, 0);
                                    } else {
                                        r6 = 0;
                                        wceVar2.F0(-1363046533);
                                    }
                                    wceVar2.w(r6);
                                    gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                    wceVar2.w(true);
                                    wceVar2.w(true);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        }), wceVar, i18, 18);
                        wceVar.w(true);
                        z5 = z6;
                        function4 = function6;
                        f3 = f4;
                        o7lVar2 = o7lVar6;
                    } else {
                        wceVar.w0();
                        z5 = z3;
                        function4 = function3;
                    }
                    function5 = function2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: jw9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                function2 = function0;
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        function3 = function1;
                        if (wceVar.j(function3)) {
                            i10 = 131072;
                        } else {
                            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i10;
                    }
                    if ((1572864 & i2) != 0) {
                        if (wceVar.j(gh5Var)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    if ((599187 & i4) != 599186) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (wceVar.t0(i4 & 1, z4)) {
                        wceVar.y0();
                        i11 = i2 & 1;
                        pk5Var = qk5.a;
                        if (i11 != 0) {
                            if (i14 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            if ((i3 & 4) != 0) {
                                f3 = y29.E;
                                i4 &= -897;
                            }
                            if (i5 != 0) {
                                z3 = false;
                            }
                            if (i7 != 0) {
                                function2 = null;
                            }
                            if (i9 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new ga9((byte) 18);
                                    wceVar.R0(objO0);
                                }
                                Function0 function10 = (Function0) objO0;
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function10;
                            } else {
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function3;
                            }
                        } else {
                            if (i14 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            if ((i3 & 4) != 0) {
                                f3 = y29.E;
                                i4 &= -897;
                            }
                            if (i5 != 0) {
                                z3 = false;
                            }
                            if (i7 != 0) {
                                function2 = null;
                            }
                            if (i9 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new ga9((byte) 18);
                                    wceVar.R0(objO0);
                                }
                                Function0 function11 = (Function0) objO0;
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function11;
                            } else {
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function3;
                            }
                        }
                        wceVar.x();
                        o7l o7lVarD4 = phw.d(o7lVar3, 1.0f);
                        mok mokVarC4 = rj3.c(jy9.j, false);
                        int iHashCode4 = Long.hashCode(wceVar.T);
                        q2q q2qVarP4 = wceVar.p();
                        o7l o7lVarF4 = e78.F(wceVar, o7lVarD4);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        o7l o7lVar7 = o7lVar3;
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC4, ik5.g);
                        h7z.f(wceVar, q2qVarP4, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF4, ik5.d);
                        int i19 = (i12 & 14) | 200064;
                        j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i19, 18);
                        objO1 = wceVar.o0();
                        b2 = 6;
                        if (objO1 == pk5Var) {
                            objO1 = new z9(b2);
                            wceVar.R0(objO1);
                        }
                        ipa ipaVarP4 = bpa.p(1, (Function1) objO1);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new z9(b2);
                            wceVar.R0(objO2);
                        }
                        j740.g(z, null, ipaVarP4, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v5 */
                            /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                            /* JADX WARN: Type inference failed for: r6v7 */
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
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                o7l o7lVarA;
                                ?? r6;
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((od1) obj).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    float f5 = f4;
                                    owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                    l7l l7lVar = l7l.b;
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    boolean z7 = z6;
                                    Object obj4 = qk5.a;
                                    Continuation continuation = null;
                                    if (z7) {
                                        wceVar2.F0(45245406);
                                        Object objO3 = wceVar2.o0();
                                        if (objO3 == obj4) {
                                            objO3 = isg.y(h.b, wceVar2);
                                            wceVar2.R0(objO3);
                                        }
                                        to6 to6Var = (to6) objO3;
                                        Object objO4 = wceVar2.o0();
                                        if (objO4 == obj4) {
                                            objO4 = cn3.a(0.0f);
                                            wceVar2.R0(objO4);
                                        }
                                        hb1 hb1Var = (hb1) objO4;
                                        Object objO5 = wceVar2.o0();
                                        if (objO5 == obj4) {
                                            objO5 = b.b(0);
                                            wceVar2.R0(objO5);
                                        }
                                        hqw hqwVar = (hqw) objO5;
                                        uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                        boolean z8 = z;
                                        Boolean boolValueOf = Boolean.valueOf(z8);
                                        boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                        Object objO6 = wceVar2.o0();
                                        if (zI || objO6 == obj4) {
                                            objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                            wceVar2.R0(objO6);
                                        }
                                        isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                        Object objO7 = wceVar2.o0();
                                        if (objO7 == obj4) {
                                            objO7 = new g32(hqwVar, HttpConstants.CR);
                                            wceVar2.R0(objO7);
                                        }
                                        o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                        boolean zJ = wceVar2.j(hb1Var);
                                        Object objO8 = wceVar2.o0();
                                        if (zJ || objO8 == obj4) {
                                            objO8 = new kw9(hb1Var, (byte) 0);
                                            wceVar2.R0(objO8);
                                        }
                                        o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                        Unit unit = Unit.a;
                                        boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                        Object objO9 = wceVar2.o0();
                                        if (zJ2 || objO9 == obj4) {
                                            objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                            wceVar2.R0(objO9);
                                        }
                                        o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(45369623);
                                        wceVar2.w(false);
                                        o7lVarA = l7lVar;
                                    }
                                    o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                    mx8 mx8Var = zfx.a;
                                    o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                    Object objO10 = wceVar2.o0();
                                    if (objO10 == obj4) {
                                        objO10 = u.d(wceVar2);
                                    }
                                    lgl lglVar = (lgl) objO10;
                                    Object objO11 = wceVar2.o0();
                                    if (objO11 == obj4) {
                                        objO11 = new ga9((byte) 19);
                                        wceVar2.R0(objO11);
                                    }
                                    o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                    mok mokVarC5 = rj3.c(jy9.c, false);
                                    int iHashCode5 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP5 = wceVar2.p();
                                    o7l o7lVarF5 = e78.F(wceVar2, o7lVarB);
                                    jk5.j0.getClass();
                                    vuh vuhVar2 = ik5.b;
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar2);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    wa1 wa1Var = ik5.g;
                                    h7z.f(wceVar2, mokVarC5, wa1Var);
                                    wa1 wa1Var2 = ik5.f;
                                    h7z.f(wceVar2, q2qVarP5, wa1Var2);
                                    Integer numValueOf = Integer.valueOf(iHashCode5);
                                    wa1 wa1Var3 = ik5.j;
                                    h7z.b(wceVar2, numValueOf, wa1Var3);
                                    qa0 qa0Var = ik5.k;
                                    h7z.e(wceVar2, qa0Var);
                                    wa1 wa1Var4 = ik5.d;
                                    h7z.f(wceVar2, o7lVarF5, wa1Var4);
                                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                    int iHashCode6 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP6 = wceVar2.p();
                                    o7l o7lVarF6 = e78.F(wceVar2, o7lVarE2);
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar2);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    h7z.f(wceVar2, x05VarA, wa1Var);
                                    h7z.f(wceVar2, q2qVarP6, wa1Var2);
                                    u.A(iHashCode6, wceVar2, wa1Var3, wceVar2, qa0Var);
                                    h7z.f(wceVar2, o7lVarF6, wa1Var4);
                                    if (z7) {
                                        wceVar2.F0(-2122179597);
                                        r6 = 0;
                                        c5q.d(null, wceVar2, 0);
                                    } else {
                                        r6 = 0;
                                        wceVar2.F0(-1363046533);
                                    }
                                    wceVar2.w(r6);
                                    gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                    wceVar2.w(true);
                                    wceVar2.w(true);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        }), wceVar, i19, 18);
                        wceVar.w(true);
                        z5 = z6;
                        function4 = function6;
                        f3 = f4;
                        o7lVar2 = o7lVar7;
                    } else {
                        wceVar.w0();
                        z5 = z3;
                        function4 = function3;
                    }
                    function5 = function2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: jw9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                function3 = function1;
                if ((1572864 & i2) != 0) {
                    if (wceVar.j(gh5Var)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                if ((599187 & i4) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i4 & 1, z4)) {
                    wceVar.y0();
                    i11 = i2 & 1;
                    pk5Var = qk5.a;
                    if (i11 != 0) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function12 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function12;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    } else {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function13 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function13;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    }
                    wceVar.x();
                    o7l o7lVarD5 = phw.d(o7lVar3, 1.0f);
                    mok mokVarC5 = rj3.c(jy9.j, false);
                    int iHashCode5 = Long.hashCode(wceVar.T);
                    q2q q2qVarP5 = wceVar.p();
                    o7l o7lVarF5 = e78.F(wceVar, o7lVarD5);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    o7l o7lVar8 = o7lVar3;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC5, ik5.g);
                    h7z.f(wceVar, q2qVarP5, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF5, ik5.d);
                    int i110 = (i12 & 14) | 200064;
                    j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i110, 18);
                    objO1 = wceVar.o0();
                    b2 = 6;
                    if (objO1 == pk5Var) {
                        objO1 = new z9(b2);
                        wceVar.R0(objO1);
                    }
                    ipa ipaVarP5 = bpa.p(1, (Function1) objO1);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new z9(b2);
                        wceVar.R0(objO2);
                    }
                    j740.g(z, null, ipaVarP5, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r6v5 */
                        /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r6v7 */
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
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            o7l o7lVarA;
                            ?? r6;
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                float f5 = f4;
                                owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                l7l l7lVar = l7l.b;
                                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                boolean z7 = z6;
                                Object obj4 = qk5.a;
                                Continuation continuation = null;
                                if (z7) {
                                    wceVar2.F0(45245406);
                                    Object objO3 = wceVar2.o0();
                                    if (objO3 == obj4) {
                                        objO3 = isg.y(h.b, wceVar2);
                                        wceVar2.R0(objO3);
                                    }
                                    to6 to6Var = (to6) objO3;
                                    Object objO4 = wceVar2.o0();
                                    if (objO4 == obj4) {
                                        objO4 = cn3.a(0.0f);
                                        wceVar2.R0(objO4);
                                    }
                                    hb1 hb1Var = (hb1) objO4;
                                    Object objO5 = wceVar2.o0();
                                    if (objO5 == obj4) {
                                        objO5 = b.b(0);
                                        wceVar2.R0(objO5);
                                    }
                                    hqw hqwVar = (hqw) objO5;
                                    uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                    boolean z8 = z;
                                    Boolean boolValueOf = Boolean.valueOf(z8);
                                    boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                    Object objO6 = wceVar2.o0();
                                    if (zI || objO6 == obj4) {
                                        objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                        wceVar2.R0(objO6);
                                    }
                                    isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                    Object objO7 = wceVar2.o0();
                                    if (objO7 == obj4) {
                                        objO7 = new g32(hqwVar, HttpConstants.CR);
                                        wceVar2.R0(objO7);
                                    }
                                    o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                    boolean zJ = wceVar2.j(hb1Var);
                                    Object objO8 = wceVar2.o0();
                                    if (zJ || objO8 == obj4) {
                                        objO8 = new kw9(hb1Var, (byte) 0);
                                        wceVar2.R0(objO8);
                                    }
                                    o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                    Unit unit = Unit.a;
                                    boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                    Object objO9 = wceVar2.o0();
                                    if (zJ2 || objO9 == obj4) {
                                        objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                        wceVar2.R0(objO9);
                                    }
                                    o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(45369623);
                                    wceVar2.w(false);
                                    o7lVarA = l7lVar;
                                }
                                o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                mx8 mx8Var = zfx.a;
                                o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                Object objO10 = wceVar2.o0();
                                if (objO10 == obj4) {
                                    objO10 = u.d(wceVar2);
                                }
                                lgl lglVar = (lgl) objO10;
                                Object objO11 = wceVar2.o0();
                                if (objO11 == obj4) {
                                    objO11 = new ga9((byte) 19);
                                    wceVar2.R0(objO11);
                                }
                                o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                mok mokVarC6 = rj3.c(jy9.c, false);
                                int iHashCode6 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP6 = wceVar2.p();
                                o7l o7lVarF6 = e78.F(wceVar2, o7lVarB);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                wa1 wa1Var = ik5.g;
                                h7z.f(wceVar2, mokVarC6, wa1Var);
                                wa1 wa1Var2 = ik5.f;
                                h7z.f(wceVar2, q2qVarP6, wa1Var2);
                                Integer numValueOf = Integer.valueOf(iHashCode6);
                                wa1 wa1Var3 = ik5.j;
                                h7z.b(wceVar2, numValueOf, wa1Var3);
                                qa0 qa0Var = ik5.k;
                                h7z.e(wceVar2, qa0Var);
                                wa1 wa1Var4 = ik5.d;
                                h7z.f(wceVar2, o7lVarF6, wa1Var4);
                                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                int iHashCode7 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP7 = wceVar2.p();
                                o7l o7lVarF7 = e78.F(wceVar2, o7lVarE2);
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, x05VarA, wa1Var);
                                h7z.f(wceVar2, q2qVarP7, wa1Var2);
                                u.A(iHashCode7, wceVar2, wa1Var3, wceVar2, qa0Var);
                                h7z.f(wceVar2, o7lVarF7, wa1Var4);
                                if (z7) {
                                    wceVar2.F0(-2122179597);
                                    r6 = 0;
                                    c5q.d(null, wceVar2, 0);
                                } else {
                                    r6 = 0;
                                    wceVar2.F0(-1363046533);
                                }
                                wceVar2.w(r6);
                                gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                wceVar2.w(true);
                                wceVar2.w(true);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, i110, 18);
                    wceVar.w(true);
                    z5 = z6;
                    function4 = function6;
                    f3 = f4;
                    o7lVar2 = o7lVar8;
                } else {
                    wceVar.w0();
                    z5 = z3;
                    function4 = function3;
                }
                function5 = function2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: jw9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            z3 = z2;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function2 = function0;
                    if (wceVar.j(function2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        function3 = function1;
                        if (wceVar.j(function3)) {
                            i10 = 131072;
                        } else {
                            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i10;
                    }
                    if ((1572864 & i2) != 0) {
                        if (wceVar.j(gh5Var)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    if ((599187 & i4) != 599186) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (wceVar.t0(i4 & 1, z4)) {
                        wceVar.y0();
                        i11 = i2 & 1;
                        pk5Var = qk5.a;
                        if (i11 != 0) {
                            if (i14 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            if ((i3 & 4) != 0) {
                                f3 = y29.E;
                                i4 &= -897;
                            }
                            if (i5 != 0) {
                                z3 = false;
                            }
                            if (i7 != 0) {
                                function2 = null;
                            }
                            if (i9 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new ga9((byte) 18);
                                    wceVar.R0(objO0);
                                }
                                Function0 function14 = (Function0) objO0;
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function14;
                            } else {
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function3;
                            }
                        } else {
                            if (i14 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            if ((i3 & 4) != 0) {
                                f3 = y29.E;
                                i4 &= -897;
                            }
                            if (i5 != 0) {
                                z3 = false;
                            }
                            if (i7 != 0) {
                                function2 = null;
                            }
                            if (i9 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new ga9((byte) 18);
                                    wceVar.R0(objO0);
                                }
                                Function0 function15 = (Function0) objO0;
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function15;
                            } else {
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function3;
                            }
                        }
                        wceVar.x();
                        o7l o7lVarD6 = phw.d(o7lVar3, 1.0f);
                        mok mokVarC6 = rj3.c(jy9.j, false);
                        int iHashCode6 = Long.hashCode(wceVar.T);
                        q2q q2qVarP6 = wceVar.p();
                        o7l o7lVarF6 = e78.F(wceVar, o7lVarD6);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        o7l o7lVar9 = o7lVar3;
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC6, ik5.g);
                        h7z.f(wceVar, q2qVarP6, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode6), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF6, ik5.d);
                        int i111 = (i12 & 14) | 200064;
                        j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i111, 18);
                        objO1 = wceVar.o0();
                        b2 = 6;
                        if (objO1 == pk5Var) {
                            objO1 = new z9(b2);
                            wceVar.R0(objO1);
                        }
                        ipa ipaVarP6 = bpa.p(1, (Function1) objO1);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new z9(b2);
                            wceVar.R0(objO2);
                        }
                        j740.g(z, null, ipaVarP6, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v5 */
                            /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                            /* JADX WARN: Type inference failed for: r6v7 */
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
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                o7l o7lVarA;
                                ?? r6;
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((od1) obj).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    float f5 = f4;
                                    owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                    l7l l7lVar = l7l.b;
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    boolean z7 = z6;
                                    Object obj4 = qk5.a;
                                    Continuation continuation = null;
                                    if (z7) {
                                        wceVar2.F0(45245406);
                                        Object objO3 = wceVar2.o0();
                                        if (objO3 == obj4) {
                                            objO3 = isg.y(h.b, wceVar2);
                                            wceVar2.R0(objO3);
                                        }
                                        to6 to6Var = (to6) objO3;
                                        Object objO4 = wceVar2.o0();
                                        if (objO4 == obj4) {
                                            objO4 = cn3.a(0.0f);
                                            wceVar2.R0(objO4);
                                        }
                                        hb1 hb1Var = (hb1) objO4;
                                        Object objO5 = wceVar2.o0();
                                        if (objO5 == obj4) {
                                            objO5 = b.b(0);
                                            wceVar2.R0(objO5);
                                        }
                                        hqw hqwVar = (hqw) objO5;
                                        uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                        boolean z8 = z;
                                        Boolean boolValueOf = Boolean.valueOf(z8);
                                        boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                        Object objO6 = wceVar2.o0();
                                        if (zI || objO6 == obj4) {
                                            objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                            wceVar2.R0(objO6);
                                        }
                                        isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                        Object objO7 = wceVar2.o0();
                                        if (objO7 == obj4) {
                                            objO7 = new g32(hqwVar, HttpConstants.CR);
                                            wceVar2.R0(objO7);
                                        }
                                        o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                        boolean zJ = wceVar2.j(hb1Var);
                                        Object objO8 = wceVar2.o0();
                                        if (zJ || objO8 == obj4) {
                                            objO8 = new kw9(hb1Var, (byte) 0);
                                            wceVar2.R0(objO8);
                                        }
                                        o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                        Unit unit = Unit.a;
                                        boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                        Object objO9 = wceVar2.o0();
                                        if (zJ2 || objO9 == obj4) {
                                            objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                            wceVar2.R0(objO9);
                                        }
                                        o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(45369623);
                                        wceVar2.w(false);
                                        o7lVarA = l7lVar;
                                    }
                                    o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                    mx8 mx8Var = zfx.a;
                                    o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                    Object objO10 = wceVar2.o0();
                                    if (objO10 == obj4) {
                                        objO10 = u.d(wceVar2);
                                    }
                                    lgl lglVar = (lgl) objO10;
                                    Object objO11 = wceVar2.o0();
                                    if (objO11 == obj4) {
                                        objO11 = new ga9((byte) 19);
                                        wceVar2.R0(objO11);
                                    }
                                    o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                    mok mokVarC7 = rj3.c(jy9.c, false);
                                    int iHashCode7 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP7 = wceVar2.p();
                                    o7l o7lVarF7 = e78.F(wceVar2, o7lVarB);
                                    jk5.j0.getClass();
                                    vuh vuhVar2 = ik5.b;
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar2);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    wa1 wa1Var = ik5.g;
                                    h7z.f(wceVar2, mokVarC7, wa1Var);
                                    wa1 wa1Var2 = ik5.f;
                                    h7z.f(wceVar2, q2qVarP7, wa1Var2);
                                    Integer numValueOf = Integer.valueOf(iHashCode7);
                                    wa1 wa1Var3 = ik5.j;
                                    h7z.b(wceVar2, numValueOf, wa1Var3);
                                    qa0 qa0Var = ik5.k;
                                    h7z.e(wceVar2, qa0Var);
                                    wa1 wa1Var4 = ik5.d;
                                    h7z.f(wceVar2, o7lVarF7, wa1Var4);
                                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                    int iHashCode8 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP8 = wceVar2.p();
                                    o7l o7lVarF8 = e78.F(wceVar2, o7lVarE2);
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar2);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    h7z.f(wceVar2, x05VarA, wa1Var);
                                    h7z.f(wceVar2, q2qVarP8, wa1Var2);
                                    u.A(iHashCode8, wceVar2, wa1Var3, wceVar2, qa0Var);
                                    h7z.f(wceVar2, o7lVarF8, wa1Var4);
                                    if (z7) {
                                        wceVar2.F0(-2122179597);
                                        r6 = 0;
                                        c5q.d(null, wceVar2, 0);
                                    } else {
                                        r6 = 0;
                                        wceVar2.F0(-1363046533);
                                    }
                                    wceVar2.w(r6);
                                    gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                    wceVar2.w(true);
                                    wceVar2.w(true);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        }), wceVar, i111, 18);
                        wceVar.w(true);
                        z5 = z6;
                        function4 = function6;
                        f3 = f4;
                        o7lVar2 = o7lVar9;
                    } else {
                        wceVar.w0();
                        z5 = z3;
                        function4 = function3;
                    }
                    function5 = function2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: jw9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                function3 = function1;
                if ((1572864 & i2) != 0) {
                    if (wceVar.j(gh5Var)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                if ((599187 & i4) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i4 & 1, z4)) {
                    wceVar.y0();
                    i11 = i2 & 1;
                    pk5Var = qk5.a;
                    if (i11 != 0) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function16 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function16;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    } else {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function17 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function17;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    }
                    wceVar.x();
                    o7l o7lVarD7 = phw.d(o7lVar3, 1.0f);
                    mok mokVarC7 = rj3.c(jy9.j, false);
                    int iHashCode7 = Long.hashCode(wceVar.T);
                    q2q q2qVarP7 = wceVar.p();
                    o7l o7lVarF7 = e78.F(wceVar, o7lVarD7);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    o7l o7lVar10 = o7lVar3;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC7, ik5.g);
                    h7z.f(wceVar, q2qVarP7, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode7), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF7, ik5.d);
                    int i112 = (i12 & 14) | 200064;
                    j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i112, 18);
                    objO1 = wceVar.o0();
                    b2 = 6;
                    if (objO1 == pk5Var) {
                        objO1 = new z9(b2);
                        wceVar.R0(objO1);
                    }
                    ipa ipaVarP7 = bpa.p(1, (Function1) objO1);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new z9(b2);
                        wceVar.R0(objO2);
                    }
                    j740.g(z, null, ipaVarP7, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r6v5 */
                        /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r6v7 */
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
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            o7l o7lVarA;
                            ?? r6;
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                float f5 = f4;
                                owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                l7l l7lVar = l7l.b;
                                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                boolean z7 = z6;
                                Object obj4 = qk5.a;
                                Continuation continuation = null;
                                if (z7) {
                                    wceVar2.F0(45245406);
                                    Object objO3 = wceVar2.o0();
                                    if (objO3 == obj4) {
                                        objO3 = isg.y(h.b, wceVar2);
                                        wceVar2.R0(objO3);
                                    }
                                    to6 to6Var = (to6) objO3;
                                    Object objO4 = wceVar2.o0();
                                    if (objO4 == obj4) {
                                        objO4 = cn3.a(0.0f);
                                        wceVar2.R0(objO4);
                                    }
                                    hb1 hb1Var = (hb1) objO4;
                                    Object objO5 = wceVar2.o0();
                                    if (objO5 == obj4) {
                                        objO5 = b.b(0);
                                        wceVar2.R0(objO5);
                                    }
                                    hqw hqwVar = (hqw) objO5;
                                    uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                    boolean z8 = z;
                                    Boolean boolValueOf = Boolean.valueOf(z8);
                                    boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                    Object objO6 = wceVar2.o0();
                                    if (zI || objO6 == obj4) {
                                        objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                        wceVar2.R0(objO6);
                                    }
                                    isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                    Object objO7 = wceVar2.o0();
                                    if (objO7 == obj4) {
                                        objO7 = new g32(hqwVar, HttpConstants.CR);
                                        wceVar2.R0(objO7);
                                    }
                                    o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                    boolean zJ = wceVar2.j(hb1Var);
                                    Object objO8 = wceVar2.o0();
                                    if (zJ || objO8 == obj4) {
                                        objO8 = new kw9(hb1Var, (byte) 0);
                                        wceVar2.R0(objO8);
                                    }
                                    o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                    Unit unit = Unit.a;
                                    boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                    Object objO9 = wceVar2.o0();
                                    if (zJ2 || objO9 == obj4) {
                                        objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                        wceVar2.R0(objO9);
                                    }
                                    o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(45369623);
                                    wceVar2.w(false);
                                    o7lVarA = l7lVar;
                                }
                                o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                mx8 mx8Var = zfx.a;
                                o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                Object objO10 = wceVar2.o0();
                                if (objO10 == obj4) {
                                    objO10 = u.d(wceVar2);
                                }
                                lgl lglVar = (lgl) objO10;
                                Object objO11 = wceVar2.o0();
                                if (objO11 == obj4) {
                                    objO11 = new ga9((byte) 19);
                                    wceVar2.R0(objO11);
                                }
                                o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                mok mokVarC8 = rj3.c(jy9.c, false);
                                int iHashCode8 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP8 = wceVar2.p();
                                o7l o7lVarF8 = e78.F(wceVar2, o7lVarB);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                wa1 wa1Var = ik5.g;
                                h7z.f(wceVar2, mokVarC8, wa1Var);
                                wa1 wa1Var2 = ik5.f;
                                h7z.f(wceVar2, q2qVarP8, wa1Var2);
                                Integer numValueOf = Integer.valueOf(iHashCode8);
                                wa1 wa1Var3 = ik5.j;
                                h7z.b(wceVar2, numValueOf, wa1Var3);
                                qa0 qa0Var = ik5.k;
                                h7z.e(wceVar2, qa0Var);
                                wa1 wa1Var4 = ik5.d;
                                h7z.f(wceVar2, o7lVarF8, wa1Var4);
                                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                int iHashCode9 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP9 = wceVar2.p();
                                o7l o7lVarF9 = e78.F(wceVar2, o7lVarE2);
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, x05VarA, wa1Var);
                                h7z.f(wceVar2, q2qVarP9, wa1Var2);
                                u.A(iHashCode9, wceVar2, wa1Var3, wceVar2, qa0Var);
                                h7z.f(wceVar2, o7lVarF9, wa1Var4);
                                if (z7) {
                                    wceVar2.F0(-2122179597);
                                    r6 = 0;
                                    c5q.d(null, wceVar2, 0);
                                } else {
                                    r6 = 0;
                                    wceVar2.F0(-1363046533);
                                }
                                wceVar2.w(r6);
                                gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                wceVar2.w(true);
                                wceVar2.w(true);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, i112, 18);
                    wceVar.w(true);
                    z5 = z6;
                    function4 = function6;
                    f3 = f4;
                    o7lVar2 = o7lVar10;
                } else {
                    wceVar.w0();
                    z5 = z3;
                    function4 = function3;
                }
                function5 = function2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: jw9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            function2 = function0;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    function3 = function1;
                    if (wceVar.j(function3)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i10;
                }
                if ((1572864 & i2) != 0) {
                    if (wceVar.j(gh5Var)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                if ((599187 & i4) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i4 & 1, z4)) {
                    wceVar.y0();
                    i11 = i2 & 1;
                    pk5Var = qk5.a;
                    if (i11 != 0) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function18 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function18;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    } else {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function19 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function19;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    }
                    wceVar.x();
                    o7l o7lVarD8 = phw.d(o7lVar3, 1.0f);
                    mok mokVarC8 = rj3.c(jy9.j, false);
                    int iHashCode8 = Long.hashCode(wceVar.T);
                    q2q q2qVarP8 = wceVar.p();
                    o7l o7lVarF8 = e78.F(wceVar, o7lVarD8);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    o7l o7lVar11 = o7lVar3;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC8, ik5.g);
                    h7z.f(wceVar, q2qVarP8, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode8), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF8, ik5.d);
                    int i113 = (i12 & 14) | 200064;
                    j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i113, 18);
                    objO1 = wceVar.o0();
                    b2 = 6;
                    if (objO1 == pk5Var) {
                        objO1 = new z9(b2);
                        wceVar.R0(objO1);
                    }
                    ipa ipaVarP8 = bpa.p(1, (Function1) objO1);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new z9(b2);
                        wceVar.R0(objO2);
                    }
                    j740.g(z, null, ipaVarP8, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r6v5 */
                        /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r6v7 */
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
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            o7l o7lVarA;
                            ?? r6;
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                float f5 = f4;
                                owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                l7l l7lVar = l7l.b;
                                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                boolean z7 = z6;
                                Object obj4 = qk5.a;
                                Continuation continuation = null;
                                if (z7) {
                                    wceVar2.F0(45245406);
                                    Object objO3 = wceVar2.o0();
                                    if (objO3 == obj4) {
                                        objO3 = isg.y(h.b, wceVar2);
                                        wceVar2.R0(objO3);
                                    }
                                    to6 to6Var = (to6) objO3;
                                    Object objO4 = wceVar2.o0();
                                    if (objO4 == obj4) {
                                        objO4 = cn3.a(0.0f);
                                        wceVar2.R0(objO4);
                                    }
                                    hb1 hb1Var = (hb1) objO4;
                                    Object objO5 = wceVar2.o0();
                                    if (objO5 == obj4) {
                                        objO5 = b.b(0);
                                        wceVar2.R0(objO5);
                                    }
                                    hqw hqwVar = (hqw) objO5;
                                    uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                    boolean z8 = z;
                                    Boolean boolValueOf = Boolean.valueOf(z8);
                                    boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                    Object objO6 = wceVar2.o0();
                                    if (zI || objO6 == obj4) {
                                        objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                        wceVar2.R0(objO6);
                                    }
                                    isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                    Object objO7 = wceVar2.o0();
                                    if (objO7 == obj4) {
                                        objO7 = new g32(hqwVar, HttpConstants.CR);
                                        wceVar2.R0(objO7);
                                    }
                                    o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                    boolean zJ = wceVar2.j(hb1Var);
                                    Object objO8 = wceVar2.o0();
                                    if (zJ || objO8 == obj4) {
                                        objO8 = new kw9(hb1Var, (byte) 0);
                                        wceVar2.R0(objO8);
                                    }
                                    o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                    Unit unit = Unit.a;
                                    boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                    Object objO9 = wceVar2.o0();
                                    if (zJ2 || objO9 == obj4) {
                                        objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                        wceVar2.R0(objO9);
                                    }
                                    o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(45369623);
                                    wceVar2.w(false);
                                    o7lVarA = l7lVar;
                                }
                                o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                mx8 mx8Var = zfx.a;
                                o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                Object objO10 = wceVar2.o0();
                                if (objO10 == obj4) {
                                    objO10 = u.d(wceVar2);
                                }
                                lgl lglVar = (lgl) objO10;
                                Object objO11 = wceVar2.o0();
                                if (objO11 == obj4) {
                                    objO11 = new ga9((byte) 19);
                                    wceVar2.R0(objO11);
                                }
                                o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                mok mokVarC9 = rj3.c(jy9.c, false);
                                int iHashCode9 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP9 = wceVar2.p();
                                o7l o7lVarF9 = e78.F(wceVar2, o7lVarB);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                wa1 wa1Var = ik5.g;
                                h7z.f(wceVar2, mokVarC9, wa1Var);
                                wa1 wa1Var2 = ik5.f;
                                h7z.f(wceVar2, q2qVarP9, wa1Var2);
                                Integer numValueOf = Integer.valueOf(iHashCode9);
                                wa1 wa1Var3 = ik5.j;
                                h7z.b(wceVar2, numValueOf, wa1Var3);
                                qa0 qa0Var = ik5.k;
                                h7z.e(wceVar2, qa0Var);
                                wa1 wa1Var4 = ik5.d;
                                h7z.f(wceVar2, o7lVarF9, wa1Var4);
                                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                int iHashCode10 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP10 = wceVar2.p();
                                o7l o7lVarF10 = e78.F(wceVar2, o7lVarE2);
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, x05VarA, wa1Var);
                                h7z.f(wceVar2, q2qVarP10, wa1Var2);
                                u.A(iHashCode10, wceVar2, wa1Var3, wceVar2, qa0Var);
                                h7z.f(wceVar2, o7lVarF10, wa1Var4);
                                if (z7) {
                                    wceVar2.F0(-2122179597);
                                    r6 = 0;
                                    c5q.d(null, wceVar2, 0);
                                } else {
                                    r6 = 0;
                                    wceVar2.F0(-1363046533);
                                }
                                wceVar2.w(r6);
                                gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                wceVar2.w(true);
                                wceVar2.w(true);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, i113, 18);
                    wceVar.w(true);
                    z5 = z6;
                    function4 = function6;
                    f3 = f4;
                    o7lVar2 = o7lVar11;
                } else {
                    wceVar.w0();
                    z5 = z3;
                    function4 = function3;
                }
                function5 = function2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: jw9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            function3 = function1;
            if ((1572864 & i2) != 0) {
                if (wceVar.j(gh5Var)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            if ((599187 & i4) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i4 & 1, z4)) {
                wceVar.y0();
                i11 = i2 & 1;
                pk5Var = qk5.a;
                if (i11 != 0) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i3 & 4) != 0) {
                        f3 = y29.E;
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if (i7 != 0) {
                        function2 = null;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new ga9((byte) 18);
                            wceVar.R0(objO0);
                        }
                        Function0 function110 = (Function0) objO0;
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function110;
                    } else {
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function3;
                    }
                } else {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i3 & 4) != 0) {
                        f3 = y29.E;
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if (i7 != 0) {
                        function2 = null;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new ga9((byte) 18);
                            wceVar.R0(objO0);
                        }
                        Function0 function111 = (Function0) objO0;
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function111;
                    } else {
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function3;
                    }
                }
                wceVar.x();
                o7l o7lVarD9 = phw.d(o7lVar3, 1.0f);
                mok mokVarC9 = rj3.c(jy9.j, false);
                int iHashCode9 = Long.hashCode(wceVar.T);
                q2q q2qVarP9 = wceVar.p();
                o7l o7lVarF9 = e78.F(wceVar, o7lVarD9);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                o7l o7lVar12 = o7lVar3;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC9, ik5.g);
                h7z.f(wceVar, q2qVarP9, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode9), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF9, ik5.d);
                int i114 = (i12 & 14) | 200064;
                j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i114, 18);
                objO1 = wceVar.o0();
                b2 = 6;
                if (objO1 == pk5Var) {
                    objO1 = new z9(b2);
                    wceVar.R0(objO1);
                }
                ipa ipaVarP9 = bpa.p(1, (Function1) objO1);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new z9(b2);
                    wceVar.R0(objO2);
                }
                j740.g(z, null, ipaVarP9, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v5 */
                    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r6v7 */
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
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        o7l o7lVarA;
                        ?? r6;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((od1) obj).getClass();
                        wce wceVar2 = (wce) rk5Var2;
                        if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                            float f5 = f4;
                            owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                            l7l l7lVar = l7l.b;
                            o7l o7lVarE = phw.e(l7lVar, 1.0f);
                            boolean z7 = z6;
                            Object obj4 = qk5.a;
                            Continuation continuation = null;
                            if (z7) {
                                wceVar2.F0(45245406);
                                Object objO3 = wceVar2.o0();
                                if (objO3 == obj4) {
                                    objO3 = isg.y(h.b, wceVar2);
                                    wceVar2.R0(objO3);
                                }
                                to6 to6Var = (to6) objO3;
                                Object objO4 = wceVar2.o0();
                                if (objO4 == obj4) {
                                    objO4 = cn3.a(0.0f);
                                    wceVar2.R0(objO4);
                                }
                                hb1 hb1Var = (hb1) objO4;
                                Object objO5 = wceVar2.o0();
                                if (objO5 == obj4) {
                                    objO5 = b.b(0);
                                    wceVar2.R0(objO5);
                                }
                                hqw hqwVar = (hqw) objO5;
                                uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                boolean z8 = z;
                                Boolean boolValueOf = Boolean.valueOf(z8);
                                boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                Object objO6 = wceVar2.o0();
                                if (zI || objO6 == obj4) {
                                    objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                    wceVar2.R0(objO6);
                                }
                                isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                Object objO7 = wceVar2.o0();
                                if (objO7 == obj4) {
                                    objO7 = new g32(hqwVar, HttpConstants.CR);
                                    wceVar2.R0(objO7);
                                }
                                o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                boolean zJ = wceVar2.j(hb1Var);
                                Object objO8 = wceVar2.o0();
                                if (zJ || objO8 == obj4) {
                                    objO8 = new kw9(hb1Var, (byte) 0);
                                    wceVar2.R0(objO8);
                                }
                                o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                Unit unit = Unit.a;
                                boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                Object objO9 = wceVar2.o0();
                                if (zJ2 || objO9 == obj4) {
                                    objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                    wceVar2.R0(objO9);
                                }
                                o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                wceVar2.w(false);
                            } else {
                                wceVar2.F0(45369623);
                                wceVar2.w(false);
                                o7lVarA = l7lVar;
                            }
                            o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                            mx8 mx8Var = zfx.a;
                            o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                            Object objO10 = wceVar2.o0();
                            if (objO10 == obj4) {
                                objO10 = u.d(wceVar2);
                            }
                            lgl lglVar = (lgl) objO10;
                            Object objO11 = wceVar2.o0();
                            if (objO11 == obj4) {
                                objO11 = new ga9((byte) 19);
                                wceVar2.R0(objO11);
                            }
                            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                            mok mokVarC10 = rj3.c(jy9.c, false);
                            int iHashCode10 = Long.hashCode(wceVar2.T);
                            q2q q2qVarP10 = wceVar2.p();
                            o7l o7lVarF10 = e78.F(wceVar2, o7lVarB);
                            jk5.j0.getClass();
                            vuh vuhVar2 = ik5.b;
                            wceVar2.J0();
                            if (wceVar2.S) {
                                wceVar2.o(vuhVar2);
                            } else {
                                wceVar2.U0();
                            }
                            wa1 wa1Var = ik5.g;
                            h7z.f(wceVar2, mokVarC10, wa1Var);
                            wa1 wa1Var2 = ik5.f;
                            h7z.f(wceVar2, q2qVarP10, wa1Var2);
                            Integer numValueOf = Integer.valueOf(iHashCode10);
                            wa1 wa1Var3 = ik5.j;
                            h7z.b(wceVar2, numValueOf, wa1Var3);
                            qa0 qa0Var = ik5.k;
                            h7z.e(wceVar2, qa0Var);
                            wa1 wa1Var4 = ik5.d;
                            h7z.f(wceVar2, o7lVarF10, wa1Var4);
                            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                            int iHashCode11 = Long.hashCode(wceVar2.T);
                            q2q q2qVarP11 = wceVar2.p();
                            o7l o7lVarF11 = e78.F(wceVar2, o7lVarE2);
                            wceVar2.J0();
                            if (wceVar2.S) {
                                wceVar2.o(vuhVar2);
                            } else {
                                wceVar2.U0();
                            }
                            h7z.f(wceVar2, x05VarA, wa1Var);
                            h7z.f(wceVar2, q2qVarP11, wa1Var2);
                            u.A(iHashCode11, wceVar2, wa1Var3, wceVar2, qa0Var);
                            h7z.f(wceVar2, o7lVarF11, wa1Var4);
                            if (z7) {
                                wceVar2.F0(-2122179597);
                                r6 = 0;
                                c5q.d(null, wceVar2, 0);
                            } else {
                                r6 = 0;
                                wceVar2.F0(-1363046533);
                            }
                            wceVar2.w(r6);
                            gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                            wceVar2.w(true);
                            wceVar2.w(true);
                        } else {
                            wceVar2.w0();
                        }
                        return Unit.a;
                    }
                }), wceVar, i114, 18);
                wceVar.w(true);
                z5 = z6;
                function4 = function6;
                f3 = f4;
                o7lVar2 = o7lVar12;
            } else {
                wceVar.w0();
                z5 = z3;
                function4 = function3;
            }
            function5 = function2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: jw9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                f3 = f2;
                if (wceVar.e(f3)) {
                }
                i4 |= i15;
            } else {
                f3 = f2;
            }
            i4 |= i15;
        } else {
            f3 = f2;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                z3 = z2;
                if (wceVar.i(z3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function2 = function0;
                    if (wceVar.j(function2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((196608 & i2) == 0) {
                        function3 = function1;
                        if (wceVar.j(function3)) {
                            i10 = 131072;
                        } else {
                            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i10;
                    }
                    if ((1572864 & i2) != 0) {
                        if (wceVar.j(gh5Var)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    if ((599187 & i4) != 599186) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (wceVar.t0(i4 & 1, z4)) {
                        wceVar.y0();
                        i11 = i2 & 1;
                        pk5Var = qk5.a;
                        if (i11 != 0) {
                            if (i14 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            if ((i3 & 4) != 0) {
                                f3 = y29.E;
                                i4 &= -897;
                            }
                            if (i5 != 0) {
                                z3 = false;
                            }
                            if (i7 != 0) {
                                function2 = null;
                            }
                            if (i9 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new ga9((byte) 18);
                                    wceVar.R0(objO0);
                                }
                                Function0 function112 = (Function0) objO0;
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function112;
                            } else {
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function3;
                            }
                        } else {
                            if (i14 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            if ((i3 & 4) != 0) {
                                f3 = y29.E;
                                i4 &= -897;
                            }
                            if (i5 != 0) {
                                z3 = false;
                            }
                            if (i7 != 0) {
                                function2 = null;
                            }
                            if (i9 != 0) {
                                objO0 = wceVar.o0();
                                if (objO0 == pk5Var) {
                                    objO0 = new ga9((byte) 18);
                                    wceVar.R0(objO0);
                                }
                                Function0 function113 = (Function0) objO0;
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function113;
                            } else {
                                i12 = i4;
                                o7lVar3 = o7lVar2;
                                f4 = f3;
                                z6 = z3;
                                function6 = function3;
                            }
                        }
                        wceVar.x();
                        o7l o7lVarD10 = phw.d(o7lVar3, 1.0f);
                        mok mokVarC10 = rj3.c(jy9.j, false);
                        int iHashCode10 = Long.hashCode(wceVar.T);
                        q2q q2qVarP10 = wceVar.p();
                        o7l o7lVarF10 = e78.F(wceVar, o7lVarD10);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        o7l o7lVar13 = o7lVar3;
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC10, ik5.g);
                        h7z.f(wceVar, q2qVarP10, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode10), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF10, ik5.d);
                        int i115 = (i12 & 14) | 200064;
                        j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i115, 18);
                        objO1 = wceVar.o0();
                        b2 = 6;
                        if (objO1 == pk5Var) {
                            objO1 = new z9(b2);
                            wceVar.R0(objO1);
                        }
                        ipa ipaVarP10 = bpa.p(1, (Function1) objO1);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new z9(b2);
                            wceVar.R0(objO2);
                        }
                        j740.g(z, null, ipaVarP10, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v5 */
                            /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                            /* JADX WARN: Type inference failed for: r6v7 */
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
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                o7l o7lVarA;
                                ?? r6;
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((od1) obj).getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    float f5 = f4;
                                    owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                    l7l l7lVar = l7l.b;
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    boolean z7 = z6;
                                    Object obj4 = qk5.a;
                                    Continuation continuation = null;
                                    if (z7) {
                                        wceVar2.F0(45245406);
                                        Object objO3 = wceVar2.o0();
                                        if (objO3 == obj4) {
                                            objO3 = isg.y(h.b, wceVar2);
                                            wceVar2.R0(objO3);
                                        }
                                        to6 to6Var = (to6) objO3;
                                        Object objO4 = wceVar2.o0();
                                        if (objO4 == obj4) {
                                            objO4 = cn3.a(0.0f);
                                            wceVar2.R0(objO4);
                                        }
                                        hb1 hb1Var = (hb1) objO4;
                                        Object objO5 = wceVar2.o0();
                                        if (objO5 == obj4) {
                                            objO5 = b.b(0);
                                            wceVar2.R0(objO5);
                                        }
                                        hqw hqwVar = (hqw) objO5;
                                        uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                        boolean z8 = z;
                                        Boolean boolValueOf = Boolean.valueOf(z8);
                                        boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                        Object objO6 = wceVar2.o0();
                                        if (zI || objO6 == obj4) {
                                            objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                            wceVar2.R0(objO6);
                                        }
                                        isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                        Object objO7 = wceVar2.o0();
                                        if (objO7 == obj4) {
                                            objO7 = new g32(hqwVar, HttpConstants.CR);
                                            wceVar2.R0(objO7);
                                        }
                                        o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                        boolean zJ = wceVar2.j(hb1Var);
                                        Object objO8 = wceVar2.o0();
                                        if (zJ || objO8 == obj4) {
                                            objO8 = new kw9(hb1Var, (byte) 0);
                                            wceVar2.R0(objO8);
                                        }
                                        o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                        Unit unit = Unit.a;
                                        boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                        Object objO9 = wceVar2.o0();
                                        if (zJ2 || objO9 == obj4) {
                                            objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                            wceVar2.R0(objO9);
                                        }
                                        o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(45369623);
                                        wceVar2.w(false);
                                        o7lVarA = l7lVar;
                                    }
                                    o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                    mx8 mx8Var = zfx.a;
                                    o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                    Object objO10 = wceVar2.o0();
                                    if (objO10 == obj4) {
                                        objO10 = u.d(wceVar2);
                                    }
                                    lgl lglVar = (lgl) objO10;
                                    Object objO11 = wceVar2.o0();
                                    if (objO11 == obj4) {
                                        objO11 = new ga9((byte) 19);
                                        wceVar2.R0(objO11);
                                    }
                                    o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                    mok mokVarC11 = rj3.c(jy9.c, false);
                                    int iHashCode11 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP11 = wceVar2.p();
                                    o7l o7lVarF11 = e78.F(wceVar2, o7lVarB);
                                    jk5.j0.getClass();
                                    vuh vuhVar2 = ik5.b;
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar2);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    wa1 wa1Var = ik5.g;
                                    h7z.f(wceVar2, mokVarC11, wa1Var);
                                    wa1 wa1Var2 = ik5.f;
                                    h7z.f(wceVar2, q2qVarP11, wa1Var2);
                                    Integer numValueOf = Integer.valueOf(iHashCode11);
                                    wa1 wa1Var3 = ik5.j;
                                    h7z.b(wceVar2, numValueOf, wa1Var3);
                                    qa0 qa0Var = ik5.k;
                                    h7z.e(wceVar2, qa0Var);
                                    wa1 wa1Var4 = ik5.d;
                                    h7z.f(wceVar2, o7lVarF11, wa1Var4);
                                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                    int iHashCode12 = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP12 = wceVar2.p();
                                    o7l o7lVarF12 = e78.F(wceVar2, o7lVarE2);
                                    wceVar2.J0();
                                    if (wceVar2.S) {
                                        wceVar2.o(vuhVar2);
                                    } else {
                                        wceVar2.U0();
                                    }
                                    h7z.f(wceVar2, x05VarA, wa1Var);
                                    h7z.f(wceVar2, q2qVarP12, wa1Var2);
                                    u.A(iHashCode12, wceVar2, wa1Var3, wceVar2, qa0Var);
                                    h7z.f(wceVar2, o7lVarF12, wa1Var4);
                                    if (z7) {
                                        wceVar2.F0(-2122179597);
                                        r6 = 0;
                                        c5q.d(null, wceVar2, 0);
                                    } else {
                                        r6 = 0;
                                        wceVar2.F0(-1363046533);
                                    }
                                    wceVar2.w(r6);
                                    gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                    wceVar2.w(true);
                                    wceVar2.w(true);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        }), wceVar, i115, 18);
                        wceVar.w(true);
                        z5 = z6;
                        function4 = function6;
                        f3 = f4;
                        o7lVar2 = o7lVar13;
                    } else {
                        wceVar.w0();
                        z5 = z3;
                        function4 = function3;
                    }
                    function5 = function2;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: jw9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                function3 = function1;
                if ((1572864 & i2) != 0) {
                    if (wceVar.j(gh5Var)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                if ((599187 & i4) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i4 & 1, z4)) {
                    wceVar.y0();
                    i11 = i2 & 1;
                    pk5Var = qk5.a;
                    if (i11 != 0) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function114 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function114;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    } else {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function115 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function115;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    }
                    wceVar.x();
                    o7l o7lVarD11 = phw.d(o7lVar3, 1.0f);
                    mok mokVarC11 = rj3.c(jy9.j, false);
                    int iHashCode11 = Long.hashCode(wceVar.T);
                    q2q q2qVarP11 = wceVar.p();
                    o7l o7lVarF11 = e78.F(wceVar, o7lVarD11);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    o7l o7lVar14 = o7lVar3;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC11, ik5.g);
                    h7z.f(wceVar, q2qVarP11, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode11), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF11, ik5.d);
                    int i116 = (i12 & 14) | 200064;
                    j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i116, 18);
                    objO1 = wceVar.o0();
                    b2 = 6;
                    if (objO1 == pk5Var) {
                        objO1 = new z9(b2);
                        wceVar.R0(objO1);
                    }
                    ipa ipaVarP11 = bpa.p(1, (Function1) objO1);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new z9(b2);
                        wceVar.R0(objO2);
                    }
                    j740.g(z, null, ipaVarP11, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r6v5 */
                        /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r6v7 */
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
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            o7l o7lVarA;
                            ?? r6;
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                float f5 = f4;
                                owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                l7l l7lVar = l7l.b;
                                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                boolean z7 = z6;
                                Object obj4 = qk5.a;
                                Continuation continuation = null;
                                if (z7) {
                                    wceVar2.F0(45245406);
                                    Object objO3 = wceVar2.o0();
                                    if (objO3 == obj4) {
                                        objO3 = isg.y(h.b, wceVar2);
                                        wceVar2.R0(objO3);
                                    }
                                    to6 to6Var = (to6) objO3;
                                    Object objO4 = wceVar2.o0();
                                    if (objO4 == obj4) {
                                        objO4 = cn3.a(0.0f);
                                        wceVar2.R0(objO4);
                                    }
                                    hb1 hb1Var = (hb1) objO4;
                                    Object objO5 = wceVar2.o0();
                                    if (objO5 == obj4) {
                                        objO5 = b.b(0);
                                        wceVar2.R0(objO5);
                                    }
                                    hqw hqwVar = (hqw) objO5;
                                    uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                    boolean z8 = z;
                                    Boolean boolValueOf = Boolean.valueOf(z8);
                                    boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                    Object objO6 = wceVar2.o0();
                                    if (zI || objO6 == obj4) {
                                        objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                        wceVar2.R0(objO6);
                                    }
                                    isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                    Object objO7 = wceVar2.o0();
                                    if (objO7 == obj4) {
                                        objO7 = new g32(hqwVar, HttpConstants.CR);
                                        wceVar2.R0(objO7);
                                    }
                                    o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                    boolean zJ = wceVar2.j(hb1Var);
                                    Object objO8 = wceVar2.o0();
                                    if (zJ || objO8 == obj4) {
                                        objO8 = new kw9(hb1Var, (byte) 0);
                                        wceVar2.R0(objO8);
                                    }
                                    o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                    Unit unit = Unit.a;
                                    boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                    Object objO9 = wceVar2.o0();
                                    if (zJ2 || objO9 == obj4) {
                                        objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                        wceVar2.R0(objO9);
                                    }
                                    o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(45369623);
                                    wceVar2.w(false);
                                    o7lVarA = l7lVar;
                                }
                                o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                mx8 mx8Var = zfx.a;
                                o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                Object objO10 = wceVar2.o0();
                                if (objO10 == obj4) {
                                    objO10 = u.d(wceVar2);
                                }
                                lgl lglVar = (lgl) objO10;
                                Object objO11 = wceVar2.o0();
                                if (objO11 == obj4) {
                                    objO11 = new ga9((byte) 19);
                                    wceVar2.R0(objO11);
                                }
                                o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                mok mokVarC12 = rj3.c(jy9.c, false);
                                int iHashCode12 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP12 = wceVar2.p();
                                o7l o7lVarF12 = e78.F(wceVar2, o7lVarB);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                wa1 wa1Var = ik5.g;
                                h7z.f(wceVar2, mokVarC12, wa1Var);
                                wa1 wa1Var2 = ik5.f;
                                h7z.f(wceVar2, q2qVarP12, wa1Var2);
                                Integer numValueOf = Integer.valueOf(iHashCode12);
                                wa1 wa1Var3 = ik5.j;
                                h7z.b(wceVar2, numValueOf, wa1Var3);
                                qa0 qa0Var = ik5.k;
                                h7z.e(wceVar2, qa0Var);
                                wa1 wa1Var4 = ik5.d;
                                h7z.f(wceVar2, o7lVarF12, wa1Var4);
                                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                int iHashCode13 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP13 = wceVar2.p();
                                o7l o7lVarF13 = e78.F(wceVar2, o7lVarE2);
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, x05VarA, wa1Var);
                                h7z.f(wceVar2, q2qVarP13, wa1Var2);
                                u.A(iHashCode13, wceVar2, wa1Var3, wceVar2, qa0Var);
                                h7z.f(wceVar2, o7lVarF13, wa1Var4);
                                if (z7) {
                                    wceVar2.F0(-2122179597);
                                    r6 = 0;
                                    c5q.d(null, wceVar2, 0);
                                } else {
                                    r6 = 0;
                                    wceVar2.F0(-1363046533);
                                }
                                wceVar2.w(r6);
                                gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                wceVar2.w(true);
                                wceVar2.w(true);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, i116, 18);
                    wceVar.w(true);
                    z5 = z6;
                    function4 = function6;
                    f3 = f4;
                    o7lVar2 = o7lVar14;
                } else {
                    wceVar.w0();
                    z5 = z3;
                    function4 = function3;
                }
                function5 = function2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: jw9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            function2 = function0;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    function3 = function1;
                    if (wceVar.j(function3)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i10;
                }
                if ((1572864 & i2) != 0) {
                    if (wceVar.j(gh5Var)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                if ((599187 & i4) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i4 & 1, z4)) {
                    wceVar.y0();
                    i11 = i2 & 1;
                    pk5Var = qk5.a;
                    if (i11 != 0) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function116 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function116;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    } else {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function117 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function117;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    }
                    wceVar.x();
                    o7l o7lVarD12 = phw.d(o7lVar3, 1.0f);
                    mok mokVarC12 = rj3.c(jy9.j, false);
                    int iHashCode12 = Long.hashCode(wceVar.T);
                    q2q q2qVarP12 = wceVar.p();
                    o7l o7lVarF12 = e78.F(wceVar, o7lVarD12);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    o7l o7lVar15 = o7lVar3;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC12, ik5.g);
                    h7z.f(wceVar, q2qVarP12, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode12), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF12, ik5.d);
                    int i117 = (i12 & 14) | 200064;
                    j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i117, 18);
                    objO1 = wceVar.o0();
                    b2 = 6;
                    if (objO1 == pk5Var) {
                        objO1 = new z9(b2);
                        wceVar.R0(objO1);
                    }
                    ipa ipaVarP12 = bpa.p(1, (Function1) objO1);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new z9(b2);
                        wceVar.R0(objO2);
                    }
                    j740.g(z, null, ipaVarP12, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r6v5 */
                        /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r6v7 */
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
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            o7l o7lVarA;
                            ?? r6;
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                float f5 = f4;
                                owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                l7l l7lVar = l7l.b;
                                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                boolean z7 = z6;
                                Object obj4 = qk5.a;
                                Continuation continuation = null;
                                if (z7) {
                                    wceVar2.F0(45245406);
                                    Object objO3 = wceVar2.o0();
                                    if (objO3 == obj4) {
                                        objO3 = isg.y(h.b, wceVar2);
                                        wceVar2.R0(objO3);
                                    }
                                    to6 to6Var = (to6) objO3;
                                    Object objO4 = wceVar2.o0();
                                    if (objO4 == obj4) {
                                        objO4 = cn3.a(0.0f);
                                        wceVar2.R0(objO4);
                                    }
                                    hb1 hb1Var = (hb1) objO4;
                                    Object objO5 = wceVar2.o0();
                                    if (objO5 == obj4) {
                                        objO5 = b.b(0);
                                        wceVar2.R0(objO5);
                                    }
                                    hqw hqwVar = (hqw) objO5;
                                    uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                    boolean z8 = z;
                                    Boolean boolValueOf = Boolean.valueOf(z8);
                                    boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                    Object objO6 = wceVar2.o0();
                                    if (zI || objO6 == obj4) {
                                        objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                        wceVar2.R0(objO6);
                                    }
                                    isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                    Object objO7 = wceVar2.o0();
                                    if (objO7 == obj4) {
                                        objO7 = new g32(hqwVar, HttpConstants.CR);
                                        wceVar2.R0(objO7);
                                    }
                                    o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                    boolean zJ = wceVar2.j(hb1Var);
                                    Object objO8 = wceVar2.o0();
                                    if (zJ || objO8 == obj4) {
                                        objO8 = new kw9(hb1Var, (byte) 0);
                                        wceVar2.R0(objO8);
                                    }
                                    o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                    Unit unit = Unit.a;
                                    boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                    Object objO9 = wceVar2.o0();
                                    if (zJ2 || objO9 == obj4) {
                                        objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                        wceVar2.R0(objO9);
                                    }
                                    o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(45369623);
                                    wceVar2.w(false);
                                    o7lVarA = l7lVar;
                                }
                                o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                mx8 mx8Var = zfx.a;
                                o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                Object objO10 = wceVar2.o0();
                                if (objO10 == obj4) {
                                    objO10 = u.d(wceVar2);
                                }
                                lgl lglVar = (lgl) objO10;
                                Object objO11 = wceVar2.o0();
                                if (objO11 == obj4) {
                                    objO11 = new ga9((byte) 19);
                                    wceVar2.R0(objO11);
                                }
                                o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                mok mokVarC13 = rj3.c(jy9.c, false);
                                int iHashCode13 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP13 = wceVar2.p();
                                o7l o7lVarF13 = e78.F(wceVar2, o7lVarB);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                wa1 wa1Var = ik5.g;
                                h7z.f(wceVar2, mokVarC13, wa1Var);
                                wa1 wa1Var2 = ik5.f;
                                h7z.f(wceVar2, q2qVarP13, wa1Var2);
                                Integer numValueOf = Integer.valueOf(iHashCode13);
                                wa1 wa1Var3 = ik5.j;
                                h7z.b(wceVar2, numValueOf, wa1Var3);
                                qa0 qa0Var = ik5.k;
                                h7z.e(wceVar2, qa0Var);
                                wa1 wa1Var4 = ik5.d;
                                h7z.f(wceVar2, o7lVarF13, wa1Var4);
                                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                int iHashCode14 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP14 = wceVar2.p();
                                o7l o7lVarF14 = e78.F(wceVar2, o7lVarE2);
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, x05VarA, wa1Var);
                                h7z.f(wceVar2, q2qVarP14, wa1Var2);
                                u.A(iHashCode14, wceVar2, wa1Var3, wceVar2, qa0Var);
                                h7z.f(wceVar2, o7lVarF14, wa1Var4);
                                if (z7) {
                                    wceVar2.F0(-2122179597);
                                    r6 = 0;
                                    c5q.d(null, wceVar2, 0);
                                } else {
                                    r6 = 0;
                                    wceVar2.F0(-1363046533);
                                }
                                wceVar2.w(r6);
                                gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                wceVar2.w(true);
                                wceVar2.w(true);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, i117, 18);
                    wceVar.w(true);
                    z5 = z6;
                    function4 = function6;
                    f3 = f4;
                    o7lVar2 = o7lVar15;
                } else {
                    wceVar.w0();
                    z5 = z3;
                    function4 = function3;
                }
                function5 = function2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: jw9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            function3 = function1;
            if ((1572864 & i2) != 0) {
                if (wceVar.j(gh5Var)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            if ((599187 & i4) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i4 & 1, z4)) {
                wceVar.y0();
                i11 = i2 & 1;
                pk5Var = qk5.a;
                if (i11 != 0) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i3 & 4) != 0) {
                        f3 = y29.E;
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if (i7 != 0) {
                        function2 = null;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new ga9((byte) 18);
                            wceVar.R0(objO0);
                        }
                        Function0 function118 = (Function0) objO0;
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function118;
                    } else {
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function3;
                    }
                } else {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i3 & 4) != 0) {
                        f3 = y29.E;
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if (i7 != 0) {
                        function2 = null;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new ga9((byte) 18);
                            wceVar.R0(objO0);
                        }
                        Function0 function119 = (Function0) objO0;
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function119;
                    } else {
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function3;
                    }
                }
                wceVar.x();
                o7l o7lVarD13 = phw.d(o7lVar3, 1.0f);
                mok mokVarC13 = rj3.c(jy9.j, false);
                int iHashCode13 = Long.hashCode(wceVar.T);
                q2q q2qVarP13 = wceVar.p();
                o7l o7lVarF13 = e78.F(wceVar, o7lVarD13);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                o7l o7lVar16 = o7lVar3;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC13, ik5.g);
                h7z.f(wceVar, q2qVarP13, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode13), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF13, ik5.d);
                int i118 = (i12 & 14) | 200064;
                j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i118, 18);
                objO1 = wceVar.o0();
                b2 = 6;
                if (objO1 == pk5Var) {
                    objO1 = new z9(b2);
                    wceVar.R0(objO1);
                }
                ipa ipaVarP13 = bpa.p(1, (Function1) objO1);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new z9(b2);
                    wceVar.R0(objO2);
                }
                j740.g(z, null, ipaVarP13, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v5 */
                    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r6v7 */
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
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        o7l o7lVarA;
                        ?? r6;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((od1) obj).getClass();
                        wce wceVar2 = (wce) rk5Var2;
                        if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                            float f5 = f4;
                            owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                            l7l l7lVar = l7l.b;
                            o7l o7lVarE = phw.e(l7lVar, 1.0f);
                            boolean z7 = z6;
                            Object obj4 = qk5.a;
                            Continuation continuation = null;
                            if (z7) {
                                wceVar2.F0(45245406);
                                Object objO3 = wceVar2.o0();
                                if (objO3 == obj4) {
                                    objO3 = isg.y(h.b, wceVar2);
                                    wceVar2.R0(objO3);
                                }
                                to6 to6Var = (to6) objO3;
                                Object objO4 = wceVar2.o0();
                                if (objO4 == obj4) {
                                    objO4 = cn3.a(0.0f);
                                    wceVar2.R0(objO4);
                                }
                                hb1 hb1Var = (hb1) objO4;
                                Object objO5 = wceVar2.o0();
                                if (objO5 == obj4) {
                                    objO5 = b.b(0);
                                    wceVar2.R0(objO5);
                                }
                                hqw hqwVar = (hqw) objO5;
                                uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                boolean z8 = z;
                                Boolean boolValueOf = Boolean.valueOf(z8);
                                boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                Object objO6 = wceVar2.o0();
                                if (zI || objO6 == obj4) {
                                    objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                    wceVar2.R0(objO6);
                                }
                                isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                Object objO7 = wceVar2.o0();
                                if (objO7 == obj4) {
                                    objO7 = new g32(hqwVar, HttpConstants.CR);
                                    wceVar2.R0(objO7);
                                }
                                o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                boolean zJ = wceVar2.j(hb1Var);
                                Object objO8 = wceVar2.o0();
                                if (zJ || objO8 == obj4) {
                                    objO8 = new kw9(hb1Var, (byte) 0);
                                    wceVar2.R0(objO8);
                                }
                                o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                Unit unit = Unit.a;
                                boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                Object objO9 = wceVar2.o0();
                                if (zJ2 || objO9 == obj4) {
                                    objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                    wceVar2.R0(objO9);
                                }
                                o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                wceVar2.w(false);
                            } else {
                                wceVar2.F0(45369623);
                                wceVar2.w(false);
                                o7lVarA = l7lVar;
                            }
                            o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                            mx8 mx8Var = zfx.a;
                            o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                            Object objO10 = wceVar2.o0();
                            if (objO10 == obj4) {
                                objO10 = u.d(wceVar2);
                            }
                            lgl lglVar = (lgl) objO10;
                            Object objO11 = wceVar2.o0();
                            if (objO11 == obj4) {
                                objO11 = new ga9((byte) 19);
                                wceVar2.R0(objO11);
                            }
                            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                            mok mokVarC14 = rj3.c(jy9.c, false);
                            int iHashCode14 = Long.hashCode(wceVar2.T);
                            q2q q2qVarP14 = wceVar2.p();
                            o7l o7lVarF14 = e78.F(wceVar2, o7lVarB);
                            jk5.j0.getClass();
                            vuh vuhVar2 = ik5.b;
                            wceVar2.J0();
                            if (wceVar2.S) {
                                wceVar2.o(vuhVar2);
                            } else {
                                wceVar2.U0();
                            }
                            wa1 wa1Var = ik5.g;
                            h7z.f(wceVar2, mokVarC14, wa1Var);
                            wa1 wa1Var2 = ik5.f;
                            h7z.f(wceVar2, q2qVarP14, wa1Var2);
                            Integer numValueOf = Integer.valueOf(iHashCode14);
                            wa1 wa1Var3 = ik5.j;
                            h7z.b(wceVar2, numValueOf, wa1Var3);
                            qa0 qa0Var = ik5.k;
                            h7z.e(wceVar2, qa0Var);
                            wa1 wa1Var4 = ik5.d;
                            h7z.f(wceVar2, o7lVarF14, wa1Var4);
                            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                            int iHashCode15 = Long.hashCode(wceVar2.T);
                            q2q q2qVarP15 = wceVar2.p();
                            o7l o7lVarF15 = e78.F(wceVar2, o7lVarE2);
                            wceVar2.J0();
                            if (wceVar2.S) {
                                wceVar2.o(vuhVar2);
                            } else {
                                wceVar2.U0();
                            }
                            h7z.f(wceVar2, x05VarA, wa1Var);
                            h7z.f(wceVar2, q2qVarP15, wa1Var2);
                            u.A(iHashCode15, wceVar2, wa1Var3, wceVar2, qa0Var);
                            h7z.f(wceVar2, o7lVarF15, wa1Var4);
                            if (z7) {
                                wceVar2.F0(-2122179597);
                                r6 = 0;
                                c5q.d(null, wceVar2, 0);
                            } else {
                                r6 = 0;
                                wceVar2.F0(-1363046533);
                            }
                            wceVar2.w(r6);
                            gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                            wceVar2.w(true);
                            wceVar2.w(true);
                        } else {
                            wceVar2.w0();
                        }
                        return Unit.a;
                    }
                }), wceVar, i118, 18);
                wceVar.w(true);
                z5 = z6;
                function4 = function6;
                f3 = f4;
                o7lVar2 = o7lVar16;
            } else {
                wceVar.w0();
                z5 = z3;
                function4 = function3;
            }
            function5 = function2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: jw9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        z3 = z2;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                function2 = function0;
                if (wceVar.j(function2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((196608 & i2) == 0) {
                    function3 = function1;
                    if (wceVar.j(function3)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i10;
                }
                if ((1572864 & i2) != 0) {
                    if (wceVar.j(gh5Var)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                if ((599187 & i4) != 599186) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i4 & 1, z4)) {
                    wceVar.y0();
                    i11 = i2 & 1;
                    pk5Var = qk5.a;
                    if (i11 != 0) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function1110 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function1110;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    } else {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if ((i3 & 4) != 0) {
                            f3 = y29.E;
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i7 != 0) {
                            function2 = null;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new ga9((byte) 18);
                                wceVar.R0(objO0);
                            }
                            Function0 function1111 = (Function0) objO0;
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function1111;
                        } else {
                            i12 = i4;
                            o7lVar3 = o7lVar2;
                            f4 = f3;
                            z6 = z3;
                            function6 = function3;
                        }
                    }
                    wceVar.x();
                    o7l o7lVarD14 = phw.d(o7lVar3, 1.0f);
                    mok mokVarC14 = rj3.c(jy9.j, false);
                    int iHashCode14 = Long.hashCode(wceVar.T);
                    q2q q2qVarP14 = wceVar.p();
                    o7l o7lVarF14 = e78.F(wceVar, o7lVarD14);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    o7l o7lVar17 = o7lVar3;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC14, ik5.g);
                    h7z.f(wceVar, q2qVarP14, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode14), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF14, ik5.d);
                    int i119 = (i12 & 14) | 200064;
                    j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i119, 18);
                    objO1 = wceVar.o0();
                    b2 = 6;
                    if (objO1 == pk5Var) {
                        objO1 = new z9(b2);
                        wceVar.R0(objO1);
                    }
                    ipa ipaVarP14 = bpa.p(1, (Function1) objO1);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new z9(b2);
                        wceVar.R0(objO2);
                    }
                    j740.g(z, null, ipaVarP14, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r6v5 */
                        /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r6v7 */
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
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            o7l o7lVarA;
                            ?? r6;
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                float f5 = f4;
                                owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                                l7l l7lVar = l7l.b;
                                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                boolean z7 = z6;
                                Object obj4 = qk5.a;
                                Continuation continuation = null;
                                if (z7) {
                                    wceVar2.F0(45245406);
                                    Object objO3 = wceVar2.o0();
                                    if (objO3 == obj4) {
                                        objO3 = isg.y(h.b, wceVar2);
                                        wceVar2.R0(objO3);
                                    }
                                    to6 to6Var = (to6) objO3;
                                    Object objO4 = wceVar2.o0();
                                    if (objO4 == obj4) {
                                        objO4 = cn3.a(0.0f);
                                        wceVar2.R0(objO4);
                                    }
                                    hb1 hb1Var = (hb1) objO4;
                                    Object objO5 = wceVar2.o0();
                                    if (objO5 == obj4) {
                                        objO5 = b.b(0);
                                        wceVar2.R0(objO5);
                                    }
                                    hqw hqwVar = (hqw) objO5;
                                    uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                    boolean z8 = z;
                                    Boolean boolValueOf = Boolean.valueOf(z8);
                                    boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                    Object objO6 = wceVar2.o0();
                                    if (zI || objO6 == obj4) {
                                        objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                        wceVar2.R0(objO6);
                                    }
                                    isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                    Object objO7 = wceVar2.o0();
                                    if (objO7 == obj4) {
                                        objO7 = new g32(hqwVar, HttpConstants.CR);
                                        wceVar2.R0(objO7);
                                    }
                                    o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                    boolean zJ = wceVar2.j(hb1Var);
                                    Object objO8 = wceVar2.o0();
                                    if (zJ || objO8 == obj4) {
                                        objO8 = new kw9(hb1Var, (byte) 0);
                                        wceVar2.R0(objO8);
                                    }
                                    o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                    Unit unit = Unit.a;
                                    boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                    Object objO9 = wceVar2.o0();
                                    if (zJ2 || objO9 == obj4) {
                                        objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                        wceVar2.R0(objO9);
                                    }
                                    o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(45369623);
                                    wceVar2.w(false);
                                    o7lVarA = l7lVar;
                                }
                                o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                                mx8 mx8Var = zfx.a;
                                o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                                Object objO10 = wceVar2.o0();
                                if (objO10 == obj4) {
                                    objO10 = u.d(wceVar2);
                                }
                                lgl lglVar = (lgl) objO10;
                                Object objO11 = wceVar2.o0();
                                if (objO11 == obj4) {
                                    objO11 = new ga9((byte) 19);
                                    wceVar2.R0(objO11);
                                }
                                o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                                mok mokVarC15 = rj3.c(jy9.c, false);
                                int iHashCode15 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP15 = wceVar2.p();
                                o7l o7lVarF15 = e78.F(wceVar2, o7lVarB);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                wa1 wa1Var = ik5.g;
                                h7z.f(wceVar2, mokVarC15, wa1Var);
                                wa1 wa1Var2 = ik5.f;
                                h7z.f(wceVar2, q2qVarP15, wa1Var2);
                                Integer numValueOf = Integer.valueOf(iHashCode15);
                                wa1 wa1Var3 = ik5.j;
                                h7z.b(wceVar2, numValueOf, wa1Var3);
                                qa0 qa0Var = ik5.k;
                                h7z.e(wceVar2, qa0Var);
                                wa1 wa1Var4 = ik5.d;
                                h7z.f(wceVar2, o7lVarF15, wa1Var4);
                                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                                int iHashCode16 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP16 = wceVar2.p();
                                o7l o7lVarF16 = e78.F(wceVar2, o7lVarE2);
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, x05VarA, wa1Var);
                                h7z.f(wceVar2, q2qVarP16, wa1Var2);
                                u.A(iHashCode16, wceVar2, wa1Var3, wceVar2, qa0Var);
                                h7z.f(wceVar2, o7lVarF16, wa1Var4);
                                if (z7) {
                                    wceVar2.F0(-2122179597);
                                    r6 = 0;
                                    c5q.d(null, wceVar2, 0);
                                } else {
                                    r6 = 0;
                                    wceVar2.F0(-1363046533);
                                }
                                wceVar2.w(r6);
                                gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                                wceVar2.w(true);
                                wceVar2.w(true);
                            } else {
                                wceVar2.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar, i119, 18);
                    wceVar.w(true);
                    z5 = z6;
                    function4 = function6;
                    f3 = f4;
                    o7lVar2 = o7lVar17;
                } else {
                    wceVar.w0();
                    z5 = z3;
                    function4 = function3;
                }
                function5 = function2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: jw9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            function3 = function1;
            if ((1572864 & i2) != 0) {
                if (wceVar.j(gh5Var)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            if ((599187 & i4) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i4 & 1, z4)) {
                wceVar.y0();
                i11 = i2 & 1;
                pk5Var = qk5.a;
                if (i11 != 0) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i3 & 4) != 0) {
                        f3 = y29.E;
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if (i7 != 0) {
                        function2 = null;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new ga9((byte) 18);
                            wceVar.R0(objO0);
                        }
                        Function0 function1112 = (Function0) objO0;
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function1112;
                    } else {
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function3;
                    }
                } else {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i3 & 4) != 0) {
                        f3 = y29.E;
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if (i7 != 0) {
                        function2 = null;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new ga9((byte) 18);
                            wceVar.R0(objO0);
                        }
                        Function0 function1113 = (Function0) objO0;
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function1113;
                    } else {
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function3;
                    }
                }
                wceVar.x();
                o7l o7lVarD15 = phw.d(o7lVar3, 1.0f);
                mok mokVarC15 = rj3.c(jy9.j, false);
                int iHashCode15 = Long.hashCode(wceVar.T);
                q2q q2qVarP15 = wceVar.p();
                o7l o7lVarF15 = e78.F(wceVar, o7lVarD15);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                o7l o7lVar18 = o7lVar3;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC15, ik5.g);
                h7z.f(wceVar, q2qVarP15, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode15), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF15, ik5.d);
                int i1110 = (i12 & 14) | 200064;
                j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i1110, 18);
                objO1 = wceVar.o0();
                b2 = 6;
                if (objO1 == pk5Var) {
                    objO1 = new z9(b2);
                    wceVar.R0(objO1);
                }
                ipa ipaVarP15 = bpa.p(1, (Function1) objO1);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new z9(b2);
                    wceVar.R0(objO2);
                }
                j740.g(z, null, ipaVarP15, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v5 */
                    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r6v7 */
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
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        o7l o7lVarA;
                        ?? r6;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((od1) obj).getClass();
                        wce wceVar2 = (wce) rk5Var2;
                        if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                            float f5 = f4;
                            owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                            l7l l7lVar = l7l.b;
                            o7l o7lVarE = phw.e(l7lVar, 1.0f);
                            boolean z7 = z6;
                            Object obj4 = qk5.a;
                            Continuation continuation = null;
                            if (z7) {
                                wceVar2.F0(45245406);
                                Object objO3 = wceVar2.o0();
                                if (objO3 == obj4) {
                                    objO3 = isg.y(h.b, wceVar2);
                                    wceVar2.R0(objO3);
                                }
                                to6 to6Var = (to6) objO3;
                                Object objO4 = wceVar2.o0();
                                if (objO4 == obj4) {
                                    objO4 = cn3.a(0.0f);
                                    wceVar2.R0(objO4);
                                }
                                hb1 hb1Var = (hb1) objO4;
                                Object objO5 = wceVar2.o0();
                                if (objO5 == obj4) {
                                    objO5 = b.b(0);
                                    wceVar2.R0(objO5);
                                }
                                hqw hqwVar = (hqw) objO5;
                                uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                boolean z8 = z;
                                Boolean boolValueOf = Boolean.valueOf(z8);
                                boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                Object objO6 = wceVar2.o0();
                                if (zI || objO6 == obj4) {
                                    objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                    wceVar2.R0(objO6);
                                }
                                isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                Object objO7 = wceVar2.o0();
                                if (objO7 == obj4) {
                                    objO7 = new g32(hqwVar, HttpConstants.CR);
                                    wceVar2.R0(objO7);
                                }
                                o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                boolean zJ = wceVar2.j(hb1Var);
                                Object objO8 = wceVar2.o0();
                                if (zJ || objO8 == obj4) {
                                    objO8 = new kw9(hb1Var, (byte) 0);
                                    wceVar2.R0(objO8);
                                }
                                o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                Unit unit = Unit.a;
                                boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                Object objO9 = wceVar2.o0();
                                if (zJ2 || objO9 == obj4) {
                                    objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                    wceVar2.R0(objO9);
                                }
                                o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                wceVar2.w(false);
                            } else {
                                wceVar2.F0(45369623);
                                wceVar2.w(false);
                                o7lVarA = l7lVar;
                            }
                            o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                            mx8 mx8Var = zfx.a;
                            o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                            Object objO10 = wceVar2.o0();
                            if (objO10 == obj4) {
                                objO10 = u.d(wceVar2);
                            }
                            lgl lglVar = (lgl) objO10;
                            Object objO11 = wceVar2.o0();
                            if (objO11 == obj4) {
                                objO11 = new ga9((byte) 19);
                                wceVar2.R0(objO11);
                            }
                            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                            mok mokVarC16 = rj3.c(jy9.c, false);
                            int iHashCode16 = Long.hashCode(wceVar2.T);
                            q2q q2qVarP16 = wceVar2.p();
                            o7l o7lVarF16 = e78.F(wceVar2, o7lVarB);
                            jk5.j0.getClass();
                            vuh vuhVar2 = ik5.b;
                            wceVar2.J0();
                            if (wceVar2.S) {
                                wceVar2.o(vuhVar2);
                            } else {
                                wceVar2.U0();
                            }
                            wa1 wa1Var = ik5.g;
                            h7z.f(wceVar2, mokVarC16, wa1Var);
                            wa1 wa1Var2 = ik5.f;
                            h7z.f(wceVar2, q2qVarP16, wa1Var2);
                            Integer numValueOf = Integer.valueOf(iHashCode16);
                            wa1 wa1Var3 = ik5.j;
                            h7z.b(wceVar2, numValueOf, wa1Var3);
                            qa0 qa0Var = ik5.k;
                            h7z.e(wceVar2, qa0Var);
                            wa1 wa1Var4 = ik5.d;
                            h7z.f(wceVar2, o7lVarF16, wa1Var4);
                            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                            int iHashCode17 = Long.hashCode(wceVar2.T);
                            q2q q2qVarP17 = wceVar2.p();
                            o7l o7lVarF17 = e78.F(wceVar2, o7lVarE2);
                            wceVar2.J0();
                            if (wceVar2.S) {
                                wceVar2.o(vuhVar2);
                            } else {
                                wceVar2.U0();
                            }
                            h7z.f(wceVar2, x05VarA, wa1Var);
                            h7z.f(wceVar2, q2qVarP17, wa1Var2);
                            u.A(iHashCode17, wceVar2, wa1Var3, wceVar2, qa0Var);
                            h7z.f(wceVar2, o7lVarF17, wa1Var4);
                            if (z7) {
                                wceVar2.F0(-2122179597);
                                r6 = 0;
                                c5q.d(null, wceVar2, 0);
                            } else {
                                r6 = 0;
                                wceVar2.F0(-1363046533);
                            }
                            wceVar2.w(r6);
                            gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                            wceVar2.w(true);
                            wceVar2.w(true);
                        } else {
                            wceVar2.w0();
                        }
                        return Unit.a;
                    }
                }), wceVar, i1110, 18);
                wceVar.w(true);
                z5 = z6;
                function4 = function6;
                f3 = f4;
                o7lVar2 = o7lVar18;
            } else {
                wceVar.w0();
                z5 = z3;
                function4 = function3;
            }
            function5 = function2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: jw9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 24576;
        function2 = function0;
        i9 = i3 & 32;
        if (i9 != 0) {
            if ((196608 & i2) == 0) {
                function3 = function1;
                if (wceVar.j(function3)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i10;
            }
            if ((1572864 & i2) != 0) {
                if (wceVar.j(gh5Var)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            if ((599187 & i4) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i4 & 1, z4)) {
                wceVar.y0();
                i11 = i2 & 1;
                pk5Var = qk5.a;
                if (i11 != 0) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i3 & 4) != 0) {
                        f3 = y29.E;
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if (i7 != 0) {
                        function2 = null;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new ga9((byte) 18);
                            wceVar.R0(objO0);
                        }
                        Function0 function1114 = (Function0) objO0;
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function1114;
                    } else {
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function3;
                    }
                } else {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if ((i3 & 4) != 0) {
                        f3 = y29.E;
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if (i7 != 0) {
                        function2 = null;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new ga9((byte) 18);
                            wceVar.R0(objO0);
                        }
                        Function0 function1115 = (Function0) objO0;
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function1115;
                    } else {
                        i12 = i4;
                        o7lVar3 = o7lVar2;
                        f4 = f3;
                        z6 = z3;
                        function6 = function3;
                    }
                }
                wceVar.x();
                o7l o7lVarD16 = phw.d(o7lVar3, 1.0f);
                mok mokVarC16 = rj3.c(jy9.j, false);
                int iHashCode16 = Long.hashCode(wceVar.T);
                q2q q2qVarP16 = wceVar.p();
                o7l o7lVarF16 = e78.F(wceVar, o7lVarD16);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                o7l o7lVar19 = o7lVar3;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC16, ik5.g);
                h7z.f(wceVar, q2qVarP16, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode16), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF16, ik5.d);
                int i1111 = (i12 & 14) | 200064;
                j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i1111, 18);
                objO1 = wceVar.o0();
                b2 = 6;
                if (objO1 == pk5Var) {
                    objO1 = new z9(b2);
                    wceVar.R0(objO1);
                }
                ipa ipaVarP16 = bpa.p(1, (Function1) objO1);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new z9(b2);
                    wceVar.R0(objO2);
                }
                j740.g(z, null, ipaVarP16, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v5 */
                    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r6v7 */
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
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        o7l o7lVarA;
                        ?? r6;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((od1) obj).getClass();
                        wce wceVar2 = (wce) rk5Var2;
                        if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                            float f5 = f4;
                            owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                            l7l l7lVar = l7l.b;
                            o7l o7lVarE = phw.e(l7lVar, 1.0f);
                            boolean z7 = z6;
                            Object obj4 = qk5.a;
                            Continuation continuation = null;
                            if (z7) {
                                wceVar2.F0(45245406);
                                Object objO3 = wceVar2.o0();
                                if (objO3 == obj4) {
                                    objO3 = isg.y(h.b, wceVar2);
                                    wceVar2.R0(objO3);
                                }
                                to6 to6Var = (to6) objO3;
                                Object objO4 = wceVar2.o0();
                                if (objO4 == obj4) {
                                    objO4 = cn3.a(0.0f);
                                    wceVar2.R0(objO4);
                                }
                                hb1 hb1Var = (hb1) objO4;
                                Object objO5 = wceVar2.o0();
                                if (objO5 == obj4) {
                                    objO5 = b.b(0);
                                    wceVar2.R0(objO5);
                                }
                                hqw hqwVar = (hqw) objO5;
                                uhl uhlVarN0 = al6.N0(function6, wceVar2);
                                boolean z8 = z;
                                Boolean boolValueOf = Boolean.valueOf(z8);
                                boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                                Object objO6 = wceVar2.o0();
                                if (zI || objO6 == obj4) {
                                    objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                    wceVar2.R0(objO6);
                                }
                                isg.k(wceVar2, boolValueOf, (Function2) objO6);
                                Object objO7 = wceVar2.o0();
                                if (objO7 == obj4) {
                                    objO7 = new g32(hqwVar, HttpConstants.CR);
                                    wceVar2.R0(objO7);
                                }
                                o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                                boolean zJ = wceVar2.j(hb1Var);
                                Object objO8 = wceVar2.o0();
                                if (zJ || objO8 == obj4) {
                                    objO8 = new kw9(hb1Var, (byte) 0);
                                    wceVar2.R0(objO8);
                                }
                                o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                                Unit unit = Unit.a;
                                boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                                Object objO9 = wceVar2.o0();
                                if (zJ2 || objO9 == obj4) {
                                    objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                    wceVar2.R0(objO9);
                                }
                                o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                                wceVar2.w(false);
                            } else {
                                wceVar2.F0(45369623);
                                wceVar2.w(false);
                                o7lVarA = l7lVar;
                            }
                            o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                            mx8 mx8Var = zfx.a;
                            o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                            Object objO10 = wceVar2.o0();
                            if (objO10 == obj4) {
                                objO10 = u.d(wceVar2);
                            }
                            lgl lglVar = (lgl) objO10;
                            Object objO11 = wceVar2.o0();
                            if (objO11 == obj4) {
                                objO11 = new ga9((byte) 19);
                                wceVar2.R0(objO11);
                            }
                            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                            mok mokVarC17 = rj3.c(jy9.c, false);
                            int iHashCode17 = Long.hashCode(wceVar2.T);
                            q2q q2qVarP17 = wceVar2.p();
                            o7l o7lVarF17 = e78.F(wceVar2, o7lVarB);
                            jk5.j0.getClass();
                            vuh vuhVar2 = ik5.b;
                            wceVar2.J0();
                            if (wceVar2.S) {
                                wceVar2.o(vuhVar2);
                            } else {
                                wceVar2.U0();
                            }
                            wa1 wa1Var = ik5.g;
                            h7z.f(wceVar2, mokVarC17, wa1Var);
                            wa1 wa1Var2 = ik5.f;
                            h7z.f(wceVar2, q2qVarP17, wa1Var2);
                            Integer numValueOf = Integer.valueOf(iHashCode17);
                            wa1 wa1Var3 = ik5.j;
                            h7z.b(wceVar2, numValueOf, wa1Var3);
                            qa0 qa0Var = ik5.k;
                            h7z.e(wceVar2, qa0Var);
                            wa1 wa1Var4 = ik5.d;
                            h7z.f(wceVar2, o7lVarF17, wa1Var4);
                            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                            int iHashCode18 = Long.hashCode(wceVar2.T);
                            q2q q2qVarP18 = wceVar2.p();
                            o7l o7lVarF18 = e78.F(wceVar2, o7lVarE2);
                            wceVar2.J0();
                            if (wceVar2.S) {
                                wceVar2.o(vuhVar2);
                            } else {
                                wceVar2.U0();
                            }
                            h7z.f(wceVar2, x05VarA, wa1Var);
                            h7z.f(wceVar2, q2qVarP18, wa1Var2);
                            u.A(iHashCode18, wceVar2, wa1Var3, wceVar2, qa0Var);
                            h7z.f(wceVar2, o7lVarF18, wa1Var4);
                            if (z7) {
                                wceVar2.F0(-2122179597);
                                r6 = 0;
                                c5q.d(null, wceVar2, 0);
                            } else {
                                r6 = 0;
                                wceVar2.F0(-1363046533);
                            }
                            wceVar2.w(r6);
                            gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                            wceVar2.w(true);
                            wceVar2.w(true);
                        } else {
                            wceVar2.w0();
                        }
                        return Unit.a;
                    }
                }), wceVar, i1111, 18);
                wceVar.w(true);
                z5 = z6;
                function4 = function6;
                f3 = f4;
                o7lVar2 = o7lVar19;
            } else {
                wceVar.w0();
                z5 = z3;
                function4 = function3;
            }
            function5 = function2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: jw9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 196608;
        function3 = function1;
        if ((1572864 & i2) != 0) {
            if (wceVar.j(gh5Var)) {
                i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i13 = 524288;
            }
            i4 |= i13;
        }
        if ((599187 & i4) != 599186) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i4 & 1, z4)) {
            wceVar.y0();
            i11 = i2 & 1;
            pk5Var = qk5.a;
            if (i11 != 0) {
                if (i14 != 0) {
                    o7lVar2 = l7l.b;
                }
                if ((i3 & 4) != 0) {
                    f3 = y29.E;
                    i4 &= -897;
                }
                if (i5 != 0) {
                    z3 = false;
                }
                if (i7 != 0) {
                    function2 = null;
                }
                if (i9 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new ga9((byte) 18);
                        wceVar.R0(objO0);
                    }
                    Function0 function1116 = (Function0) objO0;
                    i12 = i4;
                    o7lVar3 = o7lVar2;
                    f4 = f3;
                    z6 = z3;
                    function6 = function1116;
                } else {
                    i12 = i4;
                    o7lVar3 = o7lVar2;
                    f4 = f3;
                    z6 = z3;
                    function6 = function3;
                }
            } else {
                if (i14 != 0) {
                    o7lVar2 = l7l.b;
                }
                if ((i3 & 4) != 0) {
                    f3 = y29.E;
                    i4 &= -897;
                }
                if (i5 != 0) {
                    z3 = false;
                }
                if (i7 != 0) {
                    function2 = null;
                }
                if (i9 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new ga9((byte) 18);
                        wceVar.R0(objO0);
                    }
                    Function0 function1117 = (Function0) objO0;
                    i12 = i4;
                    o7lVar3 = o7lVar2;
                    f4 = f3;
                    z6 = z3;
                    function6 = function1117;
                } else {
                    i12 = i4;
                    o7lVar3 = o7lVar2;
                    f4 = f3;
                    z6 = z3;
                    function6 = function3;
                }
            }
            wceVar.x();
            o7l o7lVarD17 = phw.d(o7lVar3, 1.0f);
            mok mokVarC17 = rj3.c(jy9.j, false);
            int iHashCode17 = Long.hashCode(wceVar.T);
            q2q q2qVarP17 = wceVar.p();
            o7l o7lVarF17 = e78.F(wceVar, o7lVarD17);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            o7l o7lVar110 = o7lVar3;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC17, ik5.g);
            h7z.f(wceVar, q2qVarP17, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode17), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF17, ik5.d);
            int i1112 = (i12 & 14) | 200064;
            j740.g(z, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-633845836, wceVar, new kn(function2, (byte) 5)), wceVar, i1112, 18);
            objO1 = wceVar.o0();
            b2 = 6;
            if (objO1 == pk5Var) {
                objO1 = new z9(b2);
                wceVar.R0(objO1);
            }
            ipa ipaVarP17 = bpa.p(1, (Function1) objO1);
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new z9(b2);
                wceVar.R0(objO2);
            }
            j740.g(z, null, ipaVarP17, bpa.t(1, (Function1) objO2), null, szr.K(-1296021, wceVar, new y3e() { // from class: iw9
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v5 */
                /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r6v7 */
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
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    o7l o7lVarA;
                    ?? r6;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((od1) obj).getClass();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        float f5 = f4;
                        owt owtVarD = pwt.d(f5, f5, 0.0f, 0.0f, 12);
                        l7l l7lVar = l7l.b;
                        o7l o7lVarE = phw.e(l7lVar, 1.0f);
                        boolean z7 = z6;
                        Object obj4 = qk5.a;
                        Continuation continuation = null;
                        if (z7) {
                            wceVar2.F0(45245406);
                            Object objO3 = wceVar2.o0();
                            if (objO3 == obj4) {
                                objO3 = isg.y(h.b, wceVar2);
                                wceVar2.R0(objO3);
                            }
                            to6 to6Var = (to6) objO3;
                            Object objO4 = wceVar2.o0();
                            if (objO4 == obj4) {
                                objO4 = cn3.a(0.0f);
                                wceVar2.R0(objO4);
                            }
                            hb1 hb1Var = (hb1) objO4;
                            Object objO5 = wceVar2.o0();
                            if (objO5 == obj4) {
                                objO5 = b.b(0);
                                wceVar2.R0(objO5);
                            }
                            hqw hqwVar = (hqw) objO5;
                            uhl uhlVarN0 = al6.N0(function6, wceVar2);
                            boolean z8 = z;
                            Boolean boolValueOf = Boolean.valueOf(z8);
                            boolean zI = wceVar2.i(z8) | wceVar2.j(hb1Var);
                            Object objO6 = wceVar2.o0();
                            if (zI || objO6 == obj4) {
                                objO6 = new a10(z8, (Object) hb1Var, continuation, (byte) 3);
                                wceVar2.R0(objO6);
                            }
                            isg.k(wceVar2, boolValueOf, (Function2) objO6);
                            Object objO7 = wceVar2.o0();
                            if (objO7 == obj4) {
                                objO7 = new g32(hqwVar, HttpConstants.CR);
                                wceVar2.R0(objO7);
                            }
                            o7l o7lVarN0 = cn3.n0(l7lVar, (Function1) objO7);
                            boolean zJ = wceVar2.j(hb1Var);
                            Object objO8 = wceVar2.o0();
                            if (zJ || objO8 == obj4) {
                                objO8 = new kw9(hb1Var, (byte) 0);
                                wceVar2.R0(objO8);
                            }
                            o7l o7lVarO0 = ln1.o0(o7lVarN0, (Function1) objO8);
                            Unit unit = Unit.a;
                            boolean zJ2 = wceVar2.j(hb1Var) | wceVar2.h(uhlVarN0) | wceVar2.j(to6Var);
                            Object objO9 = wceVar2.o0();
                            if (zJ2 || objO9 == obj4) {
                                objO9 = new ow9(hb1Var, to6Var, hqwVar, uhlVarN0);
                                wceVar2.R0(objO9);
                            }
                            o7lVarA = owx.a(o7lVarO0, unit, (PointerInputEventHandler) objO9);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(45369623);
                            wceVar2.w(false);
                            o7lVarA = l7lVar;
                        }
                        o7l o7lVarI = hzg.i(o7lVarE.d(o7lVarA), owtVarD);
                        mx8 mx8Var = zfx.a;
                        o7l o7lVarO = o41.O(yg8.n(o7lVarI, py8.d.d(wceVar2), bb20.k));
                        Object objO10 = wceVar2.o0();
                        if (objO10 == obj4) {
                            objO10 = u.d(wceVar2);
                        }
                        lgl lglVar = (lgl) objO10;
                        Object objO11 = wceVar2.o0();
                        if (objO11 == obj4) {
                            objO11 = new ga9((byte) 19);
                            wceVar2.R0(objO11);
                        }
                        o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarO, lglVar, null, false, null, null, (Function0) objO11, 28);
                        mok mokVarC18 = rj3.c(jy9.c, false);
                        int iHashCode18 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP18 = wceVar2.p();
                        o7l o7lVarF18 = e78.F(wceVar2, o7lVarB);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar2);
                        } else {
                            wceVar2.U0();
                        }
                        wa1 wa1Var = ik5.g;
                        h7z.f(wceVar2, mokVarC18, wa1Var);
                        wa1 wa1Var2 = ik5.f;
                        h7z.f(wceVar2, q2qVarP18, wa1Var2);
                        Integer numValueOf = Integer.valueOf(iHashCode18);
                        wa1 wa1Var3 = ik5.j;
                        h7z.b(wceVar2, numValueOf, wa1Var3);
                        qa0 qa0Var = ik5.k;
                        h7z.e(wceVar2, qa0Var);
                        wa1 wa1Var4 = ik5.d;
                        h7z.f(wceVar2, o7lVarF18, wa1Var4);
                        o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                        int iHashCode19 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP19 = wceVar2.p();
                        o7l o7lVarF19 = e78.F(wceVar2, o7lVarE2);
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar2);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, x05VarA, wa1Var);
                        h7z.f(wceVar2, q2qVarP19, wa1Var2);
                        u.A(iHashCode19, wceVar2, wa1Var3, wceVar2, qa0Var);
                        h7z.f(wceVar2, o7lVarF19, wa1Var4);
                        if (z7) {
                            wceVar2.F0(-2122179597);
                            r6 = 0;
                            c5q.d(null, wceVar2, 0);
                        } else {
                            r6 = 0;
                            wceVar2.F0(-1363046533);
                        }
                        wceVar2.w(r6);
                        gh5Var.invoke(wceVar2, Integer.valueOf((int) r6));
                        wceVar2.w(true);
                        wceVar2.w(true);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, i1112, 18);
            wceVar.w(true);
            z5 = z6;
            function4 = function6;
            f3 = f4;
            o7lVar2 = o7lVar110;
        } else {
            wceVar.w0();
            z5 = z3;
            function4 = function3;
        }
        function5 = function2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: jw9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    c5q.e(z, o7lVar2, f3, z5, function5, function4, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(g800 g800Var, final int i2, fbi fbiVar, Boolean bool, Function0 function0, rk5 rk5Var, int i3) {
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-370158746);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.h(g800Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.h(fbiVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.h(bool) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar.j(function0) ? 16384 : 8192;
        }
        byte b2 = 1;
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            boolean z = (57344 & i4) == 16384;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new cg1(function0, uhlVar, b2);
                wceVar.R0(objO1);
            }
            isg.f(bool, (Function1) objO1, wceVar);
            mx8 mx8Var = zfx.a;
            final long jD = l29.d.d(wceVar);
            boolean z2 = (i4 & SyslogConstants.LOG_ALERT) == 32;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = pqw.b(new Function0() { // from class: rbe
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        tfg tfgVarG = isg.G(new hbi(0, i2));
                        mx8 mx8Var2 = zfx.a;
                        return isg.G(new nbi(tfgVarG, jD, new rai(l29.d, py8.d, 1.0f)));
                    }
                });
                wceVar.R0(objO2);
            }
            w5x w5xVar = (w5x) objO2;
            ss4 ss4Var = ss4.m;
            jai jaiVar = g800Var.f;
            Unit unit = Unit.a;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new fk6(uhlVar, b2);
                wceVar.R0(objO3);
            }
            o7l o7lVarA = owx.a(l7l.b, unit, (PointerInputEventHandler) objO3);
            hai haiVar = g800Var.g;
            wceVar.F0(-349985309);
            j39 j39Var = (j39) wceVar.n(lm5.h);
            uiy uiyVar = haiVar.j;
            uiyVar.getClass();
            f39 f39Var = f39.LineHeightDefault;
            long jK0 = al6.k0(wceVar, uiyVar.getSize());
            float fC = qoy.c(f39Var.m407getValueXSAIIZE());
            roy.a(jK0);
            float fT = j39Var.t(roy.l(jK0 & 1095216660480L, qoy.c(jK0) * fC));
            wceVar.w(false);
            ss4Var.C(jaiVar, phw.e(phw.g(o7lVarA, fT + 80.0f + haiVar.g), 1.0f), fbiVar, null, szr.K(651088908, wceVar, new sbe(g800Var, w5xVar, (byte) 0)), wceVar, (i4 & 896) | 24576, 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tbe((byte) 0, i2, i3, g800Var, fbiVar, bool, function0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0142  */
    /* JADX WARN: Code duplicated, block: B:104:0x0156  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    public static final void g(o7l o7lVar, i42 i42Var, l42 l42Var, ja3 ja3Var, int i2, int i3, final gh5 gh5Var, rk5 rk5Var, final int i4, final int i5) {
        int i6;
        i42 i42Var2;
        int i7;
        l42 l42Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z;
        wce wceVar;
        final o7l o7lVar2;
        final ja3 ja3Var2;
        final i42 i42Var3;
        final l42 l42Var3;
        final int i16;
        final int i17;
        f6s f6sVarE;
        int i18;
        o7l o7lVar3;
        i42 i42Var4;
        int i19;
        l42 l42Var4;
        ja3 ja3Var3;
        int i20;
        int i21;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1303174015);
        int i22 = i5 & 1;
        if (i22 != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (wceVar2.h(o7lVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i23 = i5 & 2;
        if (i23 == 0) {
            if ((i4 & 48) == 0) {
                i42Var2 = i42Var;
                i6 |= wceVar2.h(i42Var2) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i4 & 384) == 0) {
                    l42Var2 = l42Var;
                    if (wceVar2.h(l42Var2)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    if ((i4 & 3072) == 0) {
                        if (wceVar2.h(ja3Var)) {
                            i10 = 2048;
                        } else {
                            i10 = 1024;
                        }
                        i6 |= i10;
                    }
                    i11 = i5 & 16;
                    if (i11 != 0) {
                        if ((i4 & 24576) == 0) {
                            if (wceVar2.f(i2)) {
                                i12 = 16384;
                            } else {
                                i12 = 8192;
                            }
                            i6 |= i12;
                        }
                        i13 = i5 & 32;
                        if (i13 != 0) {
                            if ((196608 & i4) == 0) {
                                i14 = i3;
                                if (wceVar2.f(i14)) {
                                    i15 = 131072;
                                } else {
                                    i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                                }
                                i6 |= i15;
                            }
                            if ((i4 & 1572864) == 0) {
                                if (wceVar2.j(gh5Var)) {
                                    i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                } else {
                                    i21 = 524288;
                                }
                                i6 |= i21;
                            }
                            if ((i6 & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (wceVar2.t0(i6 & 1, z)) {
                                if (i22 != 0) {
                                    o7lVar3 = l7l.b;
                                    i18 = i9;
                                } else {
                                    i18 = i9;
                                    o7lVar3 = o7lVar;
                                }
                                if (i23 != 0) {
                                    i42Var4 = al6.b;
                                } else {
                                    i42Var4 = i42Var2;
                                }
                                if (i7 != 0) {
                                    l42Var4 = al6.d;
                                    i19 = i11;
                                } else {
                                    i19 = i11;
                                    l42Var4 = l42Var2;
                                }
                                if (i18 != 0) {
                                    ja3Var3 = jy9.l;
                                } else {
                                    ja3Var3 = ja3Var;
                                }
                                if (i19 != 0) {
                                    i20 = Integer.MAX_VALUE;
                                } else {
                                    i20 = i2;
                                }
                                if (i13 != 0) {
                                    i14 = Integer.MAX_VALUE;
                                }
                                wceVar = wceVar2;
                                h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                                o7lVar2 = o7lVar3;
                                i42Var3 = i42Var4;
                                l42Var3 = l42Var4;
                                ja3Var2 = ja3Var3;
                                i16 = i20;
                            } else {
                                wceVar = wceVar2;
                                wceVar.w0();
                                o7lVar2 = o7lVar;
                                ja3Var2 = ja3Var;
                                i42Var3 = i42Var2;
                                l42Var3 = l42Var2;
                                i16 = i2;
                            }
                            i17 = i14;
                            f6sVarE = wceVar.E();
                            if (f6sVarE != null) {
                                f6sVarE.d = new Function2() { // from class: pfd
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                        return Unit.a;
                                    }
                                };
                            }
                        }
                        i6 |= 196608;
                        i14 = i3;
                        if ((i4 & 1572864) == 0) {
                            if (wceVar2.j(gh5Var)) {
                                i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i21 = 524288;
                            }
                            i6 |= i21;
                        }
                        if ((i6 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i6 & 1, z)) {
                            if (i22 != 0) {
                                o7lVar3 = l7l.b;
                                i18 = i9;
                            } else {
                                i18 = i9;
                                o7lVar3 = o7lVar;
                            }
                            if (i23 != 0) {
                                i42Var4 = al6.b;
                            } else {
                                i42Var4 = i42Var2;
                            }
                            if (i7 != 0) {
                                l42Var4 = al6.d;
                                i19 = i11;
                            } else {
                                i19 = i11;
                                l42Var4 = l42Var2;
                            }
                            if (i18 != 0) {
                                ja3Var3 = jy9.l;
                            } else {
                                ja3Var3 = ja3Var;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i2;
                            }
                            if (i13 != 0) {
                                i14 = Integer.MAX_VALUE;
                            }
                            wceVar = wceVar2;
                            h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                            o7lVar2 = o7lVar3;
                            i42Var3 = i42Var4;
                            l42Var3 = l42Var4;
                            ja3Var2 = ja3Var3;
                            i16 = i20;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar2 = o7lVar;
                            ja3Var2 = ja3Var;
                            i42Var3 = i42Var2;
                            l42Var3 = l42Var2;
                            i16 = i2;
                        }
                        i17 = i14;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: pfd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 24576;
                    i13 = i5 & 32;
                    if (i13 != 0) {
                        if ((196608 & i4) == 0) {
                            i14 = i3;
                            if (wceVar2.f(i14)) {
                                i15 = 131072;
                            } else {
                                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i6 |= i15;
                        }
                        if ((i4 & 1572864) == 0) {
                            if (wceVar2.j(gh5Var)) {
                                i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i21 = 524288;
                            }
                            i6 |= i21;
                        }
                        if ((i6 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i6 & 1, z)) {
                            if (i22 != 0) {
                                o7lVar3 = l7l.b;
                                i18 = i9;
                            } else {
                                i18 = i9;
                                o7lVar3 = o7lVar;
                            }
                            if (i23 != 0) {
                                i42Var4 = al6.b;
                            } else {
                                i42Var4 = i42Var2;
                            }
                            if (i7 != 0) {
                                l42Var4 = al6.d;
                                i19 = i11;
                            } else {
                                i19 = i11;
                                l42Var4 = l42Var2;
                            }
                            if (i18 != 0) {
                                ja3Var3 = jy9.l;
                            } else {
                                ja3Var3 = ja3Var;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i2;
                            }
                            if (i13 != 0) {
                                i14 = Integer.MAX_VALUE;
                            }
                            wceVar = wceVar2;
                            h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                            o7lVar2 = o7lVar3;
                            i42Var3 = i42Var4;
                            l42Var3 = l42Var4;
                            ja3Var2 = ja3Var3;
                            i16 = i20;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar2 = o7lVar;
                            ja3Var2 = ja3Var;
                            i42Var3 = i42Var2;
                            l42Var3 = l42Var2;
                            i16 = i2;
                        }
                        i17 = i14;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: pfd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    i14 = i3;
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 3072;
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        if (wceVar2.f(i2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 32;
                    if (i13 != 0) {
                        if ((196608 & i4) == 0) {
                            i14 = i3;
                            if (wceVar2.f(i14)) {
                                i15 = 131072;
                            } else {
                                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i6 |= i15;
                        }
                        if ((i4 & 1572864) == 0) {
                            if (wceVar2.j(gh5Var)) {
                                i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i21 = 524288;
                            }
                            i6 |= i21;
                        }
                        if ((i6 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i6 & 1, z)) {
                            if (i22 != 0) {
                                o7lVar3 = l7l.b;
                                i18 = i9;
                            } else {
                                i18 = i9;
                                o7lVar3 = o7lVar;
                            }
                            if (i23 != 0) {
                                i42Var4 = al6.b;
                            } else {
                                i42Var4 = i42Var2;
                            }
                            if (i7 != 0) {
                                l42Var4 = al6.d;
                                i19 = i11;
                            } else {
                                i19 = i11;
                                l42Var4 = l42Var2;
                            }
                            if (i18 != 0) {
                                ja3Var3 = jy9.l;
                            } else {
                                ja3Var3 = ja3Var;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i2;
                            }
                            if (i13 != 0) {
                                i14 = Integer.MAX_VALUE;
                            }
                            wceVar = wceVar2;
                            h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                            o7lVar2 = o7lVar3;
                            i42Var3 = i42Var4;
                            l42Var3 = l42Var4;
                            ja3Var2 = ja3Var3;
                            i16 = i20;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar2 = o7lVar;
                            ja3Var2 = ja3Var;
                            i42Var3 = i42Var2;
                            l42Var3 = l42Var2;
                            i16 = i2;
                        }
                        i17 = i14;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: pfd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    i14 = i3;
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i13 = i5 & 32;
                if (i13 != 0) {
                    if ((196608 & i4) == 0) {
                        i14 = i3;
                        if (wceVar2.f(i14)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                i14 = i3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 384;
            l42Var2 = l42Var;
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & 3072) == 0) {
                    if (wceVar2.h(ja3Var)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        if (wceVar2.f(i2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 32;
                    if (i13 != 0) {
                        if ((196608 & i4) == 0) {
                            i14 = i3;
                            if (wceVar2.f(i14)) {
                                i15 = 131072;
                            } else {
                                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i6 |= i15;
                        }
                        if ((i4 & 1572864) == 0) {
                            if (wceVar2.j(gh5Var)) {
                                i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i21 = 524288;
                            }
                            i6 |= i21;
                        }
                        if ((i6 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i6 & 1, z)) {
                            if (i22 != 0) {
                                o7lVar3 = l7l.b;
                                i18 = i9;
                            } else {
                                i18 = i9;
                                o7lVar3 = o7lVar;
                            }
                            if (i23 != 0) {
                                i42Var4 = al6.b;
                            } else {
                                i42Var4 = i42Var2;
                            }
                            if (i7 != 0) {
                                l42Var4 = al6.d;
                                i19 = i11;
                            } else {
                                i19 = i11;
                                l42Var4 = l42Var2;
                            }
                            if (i18 != 0) {
                                ja3Var3 = jy9.l;
                            } else {
                                ja3Var3 = ja3Var;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i2;
                            }
                            if (i13 != 0) {
                                i14 = Integer.MAX_VALUE;
                            }
                            wceVar = wceVar2;
                            h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                            o7lVar2 = o7lVar3;
                            i42Var3 = i42Var4;
                            l42Var3 = l42Var4;
                            ja3Var2 = ja3Var3;
                            i16 = i20;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar2 = o7lVar;
                            ja3Var2 = ja3Var;
                            i42Var3 = i42Var2;
                            l42Var3 = l42Var2;
                            i16 = i2;
                        }
                        i17 = i14;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: pfd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    i14 = i3;
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i13 = i5 & 32;
                if (i13 != 0) {
                    if ((196608 & i4) == 0) {
                        i14 = i3;
                        if (wceVar2.f(i14)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                i14 = i3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 3072;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    if (wceVar2.f(i2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 32;
                if (i13 != 0) {
                    if ((196608 & i4) == 0) {
                        i14 = i3;
                        if (wceVar2.f(i14)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                i14 = i3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i13 = i5 & 32;
            if (i13 != 0) {
                if ((196608 & i4) == 0) {
                    i14 = i3;
                    if (wceVar2.f(i14)) {
                        i15 = 131072;
                    } else {
                        i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i15;
                }
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            i14 = i3;
            if ((i4 & 1572864) == 0) {
                if (wceVar2.j(gh5Var)) {
                    i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i21 = 524288;
                }
                i6 |= i21;
            }
            if ((i6 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i6 & 1, z)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                    i18 = i9;
                } else {
                    i18 = i9;
                    o7lVar3 = o7lVar;
                }
                if (i23 != 0) {
                    i42Var4 = al6.b;
                } else {
                    i42Var4 = i42Var2;
                }
                if (i7 != 0) {
                    l42Var4 = al6.d;
                    i19 = i11;
                } else {
                    i19 = i11;
                    l42Var4 = l42Var2;
                }
                if (i18 != 0) {
                    ja3Var3 = jy9.l;
                } else {
                    ja3Var3 = ja3Var;
                }
                if (i19 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i2;
                }
                if (i13 != 0) {
                    i14 = Integer.MAX_VALUE;
                }
                wceVar = wceVar2;
                h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                o7lVar2 = o7lVar3;
                i42Var3 = i42Var4;
                l42Var3 = l42Var4;
                ja3Var2 = ja3Var3;
                i16 = i20;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                ja3Var2 = ja3Var;
                i42Var3 = i42Var2;
                l42Var3 = l42Var2;
                i16 = i2;
            }
            i17 = i14;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: pfd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 48;
        i42Var2 = i42Var;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i4 & 384) == 0) {
                l42Var2 = l42Var;
                if (wceVar2.h(l42Var2)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & 3072) == 0) {
                    if (wceVar2.h(ja3Var)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        if (wceVar2.f(i2)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 32;
                    if (i13 != 0) {
                        if ((196608 & i4) == 0) {
                            i14 = i3;
                            if (wceVar2.f(i14)) {
                                i15 = 131072;
                            } else {
                                i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i6 |= i15;
                        }
                        if ((i4 & 1572864) == 0) {
                            if (wceVar2.j(gh5Var)) {
                                i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i21 = 524288;
                            }
                            i6 |= i21;
                        }
                        if ((i6 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wceVar2.t0(i6 & 1, z)) {
                            if (i22 != 0) {
                                o7lVar3 = l7l.b;
                                i18 = i9;
                            } else {
                                i18 = i9;
                                o7lVar3 = o7lVar;
                            }
                            if (i23 != 0) {
                                i42Var4 = al6.b;
                            } else {
                                i42Var4 = i42Var2;
                            }
                            if (i7 != 0) {
                                l42Var4 = al6.d;
                                i19 = i11;
                            } else {
                                i19 = i11;
                                l42Var4 = l42Var2;
                            }
                            if (i18 != 0) {
                                ja3Var3 = jy9.l;
                            } else {
                                ja3Var3 = ja3Var;
                            }
                            if (i19 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i2;
                            }
                            if (i13 != 0) {
                                i14 = Integer.MAX_VALUE;
                            }
                            wceVar = wceVar2;
                            h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                            o7lVar2 = o7lVar3;
                            i42Var3 = i42Var4;
                            l42Var3 = l42Var4;
                            ja3Var2 = ja3Var3;
                            i16 = i20;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            o7lVar2 = o7lVar;
                            ja3Var2 = ja3Var;
                            i42Var3 = i42Var2;
                            l42Var3 = l42Var2;
                            i16 = i2;
                        }
                        i17 = i14;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: pfd
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    i14 = i3;
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i13 = i5 & 32;
                if (i13 != 0) {
                    if ((196608 & i4) == 0) {
                        i14 = i3;
                        if (wceVar2.f(i14)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                i14 = i3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 3072;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    if (wceVar2.f(i2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 32;
                if (i13 != 0) {
                    if ((196608 & i4) == 0) {
                        i14 = i3;
                        if (wceVar2.f(i14)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                i14 = i3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i13 = i5 & 32;
            if (i13 != 0) {
                if ((196608 & i4) == 0) {
                    i14 = i3;
                    if (wceVar2.f(i14)) {
                        i15 = 131072;
                    } else {
                        i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i15;
                }
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            i14 = i3;
            if ((i4 & 1572864) == 0) {
                if (wceVar2.j(gh5Var)) {
                    i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i21 = 524288;
                }
                i6 |= i21;
            }
            if ((i6 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i6 & 1, z)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                    i18 = i9;
                } else {
                    i18 = i9;
                    o7lVar3 = o7lVar;
                }
                if (i23 != 0) {
                    i42Var4 = al6.b;
                } else {
                    i42Var4 = i42Var2;
                }
                if (i7 != 0) {
                    l42Var4 = al6.d;
                    i19 = i11;
                } else {
                    i19 = i11;
                    l42Var4 = l42Var2;
                }
                if (i18 != 0) {
                    ja3Var3 = jy9.l;
                } else {
                    ja3Var3 = ja3Var;
                }
                if (i19 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i2;
                }
                if (i13 != 0) {
                    i14 = Integer.MAX_VALUE;
                }
                wceVar = wceVar2;
                h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                o7lVar2 = o7lVar3;
                i42Var3 = i42Var4;
                l42Var3 = l42Var4;
                ja3Var2 = ja3Var3;
                i16 = i20;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                ja3Var2 = ja3Var;
                i42Var3 = i42Var2;
                l42Var3 = l42Var2;
                i16 = i2;
            }
            i17 = i14;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: pfd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 384;
        l42Var2 = l42Var;
        i9 = i5 & 8;
        if (i9 != 0) {
            if ((i4 & 3072) == 0) {
                if (wceVar2.h(ja3Var)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i6 |= i10;
            }
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    if (wceVar2.f(i2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 32;
                if (i13 != 0) {
                    if ((196608 & i4) == 0) {
                        i14 = i3;
                        if (wceVar2.f(i14)) {
                            i15 = 131072;
                        } else {
                            i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i6 |= i15;
                    }
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.j(gh5Var)) {
                            i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i21 = 524288;
                        }
                        i6 |= i21;
                    }
                    if ((i6 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar2.t0(i6 & 1, z)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                            i18 = i9;
                        } else {
                            i18 = i9;
                            o7lVar3 = o7lVar;
                        }
                        if (i23 != 0) {
                            i42Var4 = al6.b;
                        } else {
                            i42Var4 = i42Var2;
                        }
                        if (i7 != 0) {
                            l42Var4 = al6.d;
                            i19 = i11;
                        } else {
                            i19 = i11;
                            l42Var4 = l42Var2;
                        }
                        if (i18 != 0) {
                            ja3Var3 = jy9.l;
                        } else {
                            ja3Var3 = ja3Var;
                        }
                        if (i19 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i13 != 0) {
                            i14 = Integer.MAX_VALUE;
                        }
                        wceVar = wceVar2;
                        h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                        o7lVar2 = o7lVar3;
                        i42Var3 = i42Var4;
                        l42Var3 = l42Var4;
                        ja3Var2 = ja3Var3;
                        i16 = i20;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        o7lVar2 = o7lVar;
                        ja3Var2 = ja3Var;
                        i42Var3 = i42Var2;
                        l42Var3 = l42Var2;
                        i16 = i2;
                    }
                    i17 = i14;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: pfd
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                i14 = i3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i13 = i5 & 32;
            if (i13 != 0) {
                if ((196608 & i4) == 0) {
                    i14 = i3;
                    if (wceVar2.f(i14)) {
                        i15 = 131072;
                    } else {
                        i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i15;
                }
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            i14 = i3;
            if ((i4 & 1572864) == 0) {
                if (wceVar2.j(gh5Var)) {
                    i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i21 = 524288;
                }
                i6 |= i21;
            }
            if ((i6 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i6 & 1, z)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                    i18 = i9;
                } else {
                    i18 = i9;
                    o7lVar3 = o7lVar;
                }
                if (i23 != 0) {
                    i42Var4 = al6.b;
                } else {
                    i42Var4 = i42Var2;
                }
                if (i7 != 0) {
                    l42Var4 = al6.d;
                    i19 = i11;
                } else {
                    i19 = i11;
                    l42Var4 = l42Var2;
                }
                if (i18 != 0) {
                    ja3Var3 = jy9.l;
                } else {
                    ja3Var3 = ja3Var;
                }
                if (i19 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i2;
                }
                if (i13 != 0) {
                    i14 = Integer.MAX_VALUE;
                }
                wceVar = wceVar2;
                h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                o7lVar2 = o7lVar3;
                i42Var3 = i42Var4;
                l42Var3 = l42Var4;
                ja3Var2 = ja3Var3;
                i16 = i20;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                ja3Var2 = ja3Var;
                i42Var3 = i42Var2;
                l42Var3 = l42Var2;
                i16 = i2;
            }
            i17 = i14;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: pfd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 3072;
        i11 = i5 & 16;
        if (i11 != 0) {
            if ((i4 & 24576) == 0) {
                if (wceVar2.f(i2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i6 |= i12;
            }
            i13 = i5 & 32;
            if (i13 != 0) {
                if ((196608 & i4) == 0) {
                    i14 = i3;
                    if (wceVar2.f(i14)) {
                        i15 = 131072;
                    } else {
                        i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i15;
                }
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i21 = 524288;
                    }
                    i6 |= i21;
                }
                if ((i6 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                        i18 = i9;
                    } else {
                        i18 = i9;
                        o7lVar3 = o7lVar;
                    }
                    if (i23 != 0) {
                        i42Var4 = al6.b;
                    } else {
                        i42Var4 = i42Var2;
                    }
                    if (i7 != 0) {
                        l42Var4 = al6.d;
                        i19 = i11;
                    } else {
                        i19 = i11;
                        l42Var4 = l42Var2;
                    }
                    if (i18 != 0) {
                        ja3Var3 = jy9.l;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    if (i19 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i13 != 0) {
                        i14 = Integer.MAX_VALUE;
                    }
                    wceVar = wceVar2;
                    h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                    o7lVar2 = o7lVar3;
                    i42Var3 = i42Var4;
                    l42Var3 = l42Var4;
                    ja3Var2 = ja3Var3;
                    i16 = i20;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    ja3Var2 = ja3Var;
                    i42Var3 = i42Var2;
                    l42Var3 = l42Var2;
                    i16 = i2;
                }
                i17 = i14;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: pfd
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            i14 = i3;
            if ((i4 & 1572864) == 0) {
                if (wceVar2.j(gh5Var)) {
                    i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i21 = 524288;
                }
                i6 |= i21;
            }
            if ((i6 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i6 & 1, z)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                    i18 = i9;
                } else {
                    i18 = i9;
                    o7lVar3 = o7lVar;
                }
                if (i23 != 0) {
                    i42Var4 = al6.b;
                } else {
                    i42Var4 = i42Var2;
                }
                if (i7 != 0) {
                    l42Var4 = al6.d;
                    i19 = i11;
                } else {
                    i19 = i11;
                    l42Var4 = l42Var2;
                }
                if (i18 != 0) {
                    ja3Var3 = jy9.l;
                } else {
                    ja3Var3 = ja3Var;
                }
                if (i19 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i2;
                }
                if (i13 != 0) {
                    i14 = Integer.MAX_VALUE;
                }
                wceVar = wceVar2;
                h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                o7lVar2 = o7lVar3;
                i42Var3 = i42Var4;
                l42Var3 = l42Var4;
                ja3Var2 = ja3Var3;
                i16 = i20;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                ja3Var2 = ja3Var;
                i42Var3 = i42Var2;
                l42Var3 = l42Var2;
                i16 = i2;
            }
            i17 = i14;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: pfd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 24576;
        i13 = i5 & 32;
        if (i13 != 0) {
            if ((196608 & i4) == 0) {
                i14 = i3;
                if (wceVar2.f(i14)) {
                    i15 = 131072;
                } else {
                    i15 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i6 |= i15;
            }
            if ((i4 & 1572864) == 0) {
                if (wceVar2.j(gh5Var)) {
                    i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i21 = 524288;
                }
                i6 |= i21;
            }
            if ((i6 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i6 & 1, z)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                    i18 = i9;
                } else {
                    i18 = i9;
                    o7lVar3 = o7lVar;
                }
                if (i23 != 0) {
                    i42Var4 = al6.b;
                } else {
                    i42Var4 = i42Var2;
                }
                if (i7 != 0) {
                    l42Var4 = al6.d;
                    i19 = i11;
                } else {
                    i19 = i11;
                    l42Var4 = l42Var2;
                }
                if (i18 != 0) {
                    ja3Var3 = jy9.l;
                } else {
                    ja3Var3 = ja3Var;
                }
                if (i19 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i2;
                }
                if (i13 != 0) {
                    i14 = Integer.MAX_VALUE;
                }
                wceVar = wceVar2;
                h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
                o7lVar2 = o7lVar3;
                i42Var3 = i42Var4;
                l42Var3 = l42Var4;
                ja3Var2 = ja3Var3;
                i16 = i20;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
                ja3Var2 = ja3Var;
                i42Var3 = i42Var2;
                l42Var3 = l42Var2;
                i16 = i2;
            }
            i17 = i14;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: pfd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 196608;
        i14 = i3;
        if ((i4 & 1572864) == 0) {
            if (wceVar2.j(gh5Var)) {
                i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i21 = 524288;
            }
            i6 |= i21;
        }
        if ((i6 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i6 & 1, z)) {
            if (i22 != 0) {
                o7lVar3 = l7l.b;
                i18 = i9;
            } else {
                i18 = i9;
                o7lVar3 = o7lVar;
            }
            if (i23 != 0) {
                i42Var4 = al6.b;
            } else {
                i42Var4 = i42Var2;
            }
            if (i7 != 0) {
                l42Var4 = al6.d;
                i19 = i11;
            } else {
                i19 = i11;
                l42Var4 = l42Var2;
            }
            if (i18 != 0) {
                ja3Var3 = jy9.l;
            } else {
                ja3Var3 = ja3Var;
            }
            if (i19 != 0) {
                i20 = Integer.MAX_VALUE;
            } else {
                i20 = i2;
            }
            if (i13 != 0) {
                i14 = Integer.MAX_VALUE;
            }
            wceVar = wceVar2;
            h(o7lVar3, i42Var4, l42Var4, ja3Var3, i20, i14, zfd.b, gh5Var, wceVar, (i6 & 14) | 1572864 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168) | (57344 & i6) | (458752 & i6) | ((i6 << 3) & 29360128));
            o7lVar2 = o7lVar3;
            i42Var3 = i42Var4;
            l42Var3 = l42Var4;
            ja3Var2 = ja3Var3;
            i16 = i20;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
            ja3Var2 = ja3Var;
            i42Var3 = i42Var2;
            l42Var3 = l42Var2;
            i16 = i2;
        }
        i17 = i14;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: pfd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    c5q.g(o7lVar2, i42Var3, l42Var3, ja3Var2, i16, i17, gh5Var, (rk5) obj, p45.i0(i4 | 1), i5);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final void h(final o7l o7lVar, final i42 i42Var, final l42 l42Var, final ja3 ja3Var, final int i2, final int i3, final zfd zfdVar, final gh5 gh5Var, rk5 rk5Var, final int i4) {
        int i5;
        int i6;
        ?? r5;
        Object obj;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1956591841);
        if ((i4 & 6) == 0) {
            i5 = (wceVar.h(o7lVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= wceVar.h(i42Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= wceVar.h(l42Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= wceVar.h(ja3Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= wceVar.f(i2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= wceVar.f(i3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i4) == 0) {
            i5 |= wceVar.h(zfdVar) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= wceVar.j(gh5Var) ? 8388608 : 4194304;
        }
        int i7 = i5;
        if (wceVar.t0(i7 & 1, (i7 & 4793491) != 4793490)) {
            int i8 = i7 & 3670016;
            boolean z = i8 == 1048576;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new ufd(zfdVar.a);
                wceVar.R0(objO0);
            }
            ufd ufdVar = (ufd) objO0;
            int i9 = i7 >> 3;
            boolean zH = ((((i9 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar.h(l42Var)) || (i9 & 48) == 32) | ((((i9 & 14) ^ 6) > 4 && wceVar.h(i42Var)) || (i9 & 6) == 4) | ((((i9 & 896) ^ 384) > 256 && wceVar.h(ja3Var)) || (i9 & 384) == 256) | ((((i9 & 7168) ^ 3072) > 2048 && wceVar.f(i2)) || (i9 & 3072) == 2048) | ((((57344 & i9) ^ 24576) > 16384 && wceVar.f(i3)) || (i9 & 24576) == 16384) | wceVar.h(ufdVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                i6 = 8388608;
                xfd xfdVar = new xfd(i42Var, l42Var, i42Var.c(), new dz6(ja3Var), l42Var.c(), i2, i3, ufdVar);
                wceVar.R0(xfdVar);
                objO1 = xfdVar;
            } else {
                i6 = 8388608;
            }
            xfd xfdVar2 = (xfd) objO1;
            boolean z2 = ((i7 & 29360128) == i6) | (i8 == 1048576) | ((i7 & 458752) == 131072);
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                ArrayList arrayList = new ArrayList();
                r5 = 1;
                arrayList.add(new gh5(true, -1192950673, new ux(gh5Var, (byte) 10)));
                zfdVar.getClass();
                int i10 = sfd.a[zfdVar.a.ordinal()];
                wceVar.R0(arrayList);
                obj = arrayList;
            } else {
                r5 = 1;
                obj = objO2;
            }
            gh5 gh5Var2 = new gh5(r5, 1271844412, new xn1((List) obj, r5));
            boolean zH2 = wceVar.h(xfdVar2);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new zcl(xfdVar2);
                wceVar.R0(objO3);
            }
            mok mokVar = (mok) objO3;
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
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i(0, gh5Var2, wceVar, r5);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: qfd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    c5q.h(o7lVar, i42Var, l42Var, ja3Var, i2, i3, zfdVar, gh5Var, (rk5) obj2, p45.i0(i4 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(i8z i8zVar, boolean z, Boolean bool, Function1 function1, Function1 function2, Function1 function3, o7l o7lVar, rk5 rk5Var, int i2) {
        Function1 function4;
        Boolean bool2;
        int i3;
        i8z i8zVar2 = i8zVar;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(490078632);
        int i4 = i2 | (wceVar.h(i8zVar2) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(bool) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192) | (wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        byte b2 = 0;
        if (wceVar.t0(i4 & 1, (599187 & i4) != 599186)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            Continuation continuation = null;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new fbi(false);
                wceVar.R0(objO1);
            }
            fbi fbiVar = (fbi) objO1;
            boolean zH = wceVar.h(fbiVar);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new wbe(fbiVar, uhlVar, continuation, b2);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, fbiVar, (Function2) objO2);
            Unit unit = Unit.a;
            int i5 = i4 & 7168;
            boolean z2 = i5 == 2048;
            Object objO3 = wceVar.o0();
            if (z2 || objO3 == pk5Var) {
                objO3 = new pe7((byte) 1, uhlVar, continuation, function1);
                wceVar.R0(objO3);
            }
            isg.k(wceVar, unit, (Function2) objO3);
            if (z) {
                ((nqw) fbiVar.f).setValue(new n0v(i8zVar.c().a));
            }
            x05 x05VarA = v05.a(new j42(16.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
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
            gh5 gh5VarK = szr.K(1441734626, wceVar, new kk7((Object) i8zVar, (Object) function1, (Object) function3, (Object) function2, (byte) 22));
            boolean z3 = i8zVar.c().c;
            int i6 = 458752 & i4;
            int i7 = i4 & 14;
            int i8 = i4 & 896;
            boolean z4 = (i6 == 131072) | (i7 == 4) | (i8 == 256) | (i5 == 2048);
            Object objO4 = wceVar.o0();
            if (z4 || objO4 == pk5Var) {
                bool2 = bool;
                i3 = i6;
                f32 f32Var = new f32(function3, i8zVar, bool2, function1, (byte) 9);
                function4 = function3;
                i8zVar2 = i8zVar;
                wceVar.R0(f32Var);
                objO4 = f32Var;
            } else {
                i8zVar2 = i8zVar;
                bool2 = bool;
                function4 = function3;
                i3 = i6;
            }
            p(gh5VarK, z3, (Function0) objO4, wceVar, 6);
            g800 g800VarB = i8zVar2.b();
            int i9 = i8zVar2.c().a;
            boolean z5 = (i3 == 131072) | (i7 == 4) | (i8 == 256);
            Object objO5 = wceVar.o0();
            byte b3 = 3;
            if (z5 || objO5 == pk5Var) {
                objO5 = new ijd(function4, i8zVar2, bool2, b3);
                wceVar.R0(objO5);
            }
            f(g800VarB, i9, fbiVar, bool2, (Function0) objO5, wceVar, (i4 << 3) & 7168);
            wceVar.w(true);
        } else {
            function4 = function3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2((Object) i8zVar2, z, (Object) bool, (b4e) function1, (b4e) function2, (b4e) function4, o7lVar, i2, (byte) 4);
        }
    }

    public static final void j(int i2, rk5 rk5Var, Function1 function1, boolean z) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1757123957);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.i(z) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        int i4 = i3;
        byte b2 = 0;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO0;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, y29.y, 0.0f, 0.0f, 13);
            sig sigVar = (sig) wceVar.n(tig.a);
            put putVar = new put(1);
            boolean z2 = ((i4 & 14) == 4) | ((i4 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new ni7(function1, z);
                wceVar.R0(objO1);
            }
            o7l o7lVarR = mwr.R(o7lVarJ0, z, lglVar, sigVar, true, putVar, (Function1) objO1);
            idu iduVarA = hdu.a(new j42(y29.w, true, new e42(jy9.p, b2)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            egc.z.i("", z, null, false, null, lglVar, wceVar, ((i4 << 3) & SyslogConstants.LOG_ALERT) | 196614, 28);
            vlf.u.C(new bpy(R.string.gdpr_opt_in), tiy.Size100, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clg(z, function1, i2, (byte) 0);
        }
    }

    public static final void k(m1i m1iVar, e1i e1iVar, gh5 gh5Var, Function1 function1, rk5 rk5Var, int i2) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(179361397);
        int i3 = (wceVar.j(m1iVar) ? 4 : 2) | i2 | (wceVar.h(e1iVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        int i4 = i3 | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            hpw hpwVarW = oy2.W(e1iVar, wceVar, (i4 >> 3) & 14);
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            boolean z = i5 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = pqw.b(new sd1(e1iVar, (byte) 9));
                wceVar.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new sqw();
                wceVar.R0(objO1);
            }
            sqw sqwVar = (sqw) objO1;
            u7e u7eVar = (u7e) wceVar.n(q5j.a);
            l8i l8iVar = (l8i) wceVar.n(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            isg.f(l8iVar, new iae(u7eVar, l8iVar, sqwVar, function1, (byte) 4), wceVar);
            isg.k(wceVar, e1iVar, new nqf(e1iVar, sqwVar, null, m1iVar, (byte) 0));
            j42 j42Var = new j42(2.0f, true, new b31((byte) 25));
            boolean zH = ((i4 & 14) == 4 || wceVar.j(m1iVar)) | ((i4 & 896) == 256) | wceVar.h(w5xVar);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new gd8((Object) m1iVar, (Object) gh5Var, (Object) w5xVar, (byte) 20);
                wceVar.R0(objO2);
            }
            p45.d(null, e1iVar, null, j42Var, null, hpwVarW, false, null, (Function1) objO2, wceVar, i5 | 24576, 429);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) m1iVar, (Object) e1iVar, (Object) gh5Var, (Object) function1, i2, (byte) 3);
        }
    }

    public static final void l(xsk xskVar, Function1 function1, o7l o7lVar, Function1 function2, rk5 rk5Var, int i2) {
        xskVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(702098048);
        byte b2 = 2;
        int i3 = i2 | (wceVar.h(xskVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new c9(context, b2);
                wceVar.R0(objO0);
            }
            Function1 function3 = (Function1) objO0;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            boolean z = xskVar.d;
            boolean z2 = (i3 & 7168) == 2048;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new k5a(function2, (byte) 12);
                wceVar.R0(objO1);
            }
            mwr.b(z, (Function1) objO1, null, wceVar, 0);
            if (xskVar.b) {
                wceVar.F0(485670124);
                j(i3 & SyslogConstants.LOG_ALERT, wceVar, function1, xskVar.c);
                wceVar.w(false);
            } else {
                wceVar.F0(485835416);
                wceVar.w(false);
            }
            e78.d(wceVar, new uvh(1.0f, true));
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new k5a(function3, HttpConstants.CR);
                wceVar.R0(objO2);
            }
            zfx.b.getClass();
            n(6, wceVar, ut3.J0(l7l.b, 0.0f, y29.z, 0.0f, 0.0f, 13), (Function1) objO2);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf(xskVar, function1, o7lVar, function2, i2);
        }
    }

    public static final void m(boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-830169348);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ja3 ja3Var = jy9.m;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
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
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.landmark_lens_data_download_title);
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, o29.d, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            ofj ofjVar = ofj.p;
            mx8 mx8Var2 = mx8.a;
            ex8 ex8Var = ex8.i;
            String string = new bpy(R.string.learn_more).b(wceVar).toString();
            zfx.b.getClass();
            ofjVar.r(ex8Var, string, ut3.H0(l7l.b, y29.C, 0.0f, 2), m8g.Small, wceVar, 3072, 16);
            e78.d(wceVar, new uvh(1.0f, true));
            evg.t.j(z, function1, null, wceVar, i3 & 126, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new og2(z, function1, o7lVar, i2, (byte) 2);
        }
    }

    public static final void n(int i2, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-997276776);
        int i3 = (wceVar.h(o7lVar) ? 32 : 16) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            voy voyVar = new voy(R.string.register_casl_language_html, (cpy[]) Arrays.copyOf(new cpy[]{new bpy(R.string.link_terms), new bpy(R.string.link_privacy), new bpy(R.string.link_privacy_faqs)}, 3));
            uiy uiyVar = uiy.Size50;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            uhy uhyVar = new uhy(3);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new de(function1, (byte) 12);
                wceVar.R0(objO0);
            }
            vlfVar.z(voyVar, uiyVar, o7lVar, o29Var, uhyVar, 0, 0, (Function2) objO0, null, null, wceVar, ((i3 << 3) & 896) | 48, 1888);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new br(function1, o7lVar, i2, (byte) 2);
        }
    }

    public static final void o(nhi nhiVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        x8g x8gVar;
        nhiVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1865900863);
        int i3 = i2 | (wceVar.h(nhiVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            o7l o7lVarC = androidx.compose.foundation.b.c(ut3.F0(yg8.n(hzg.i(isg.X(phw.e(o7lVar, 1.0f), 8.0f, owtVarB, false, 28), owtVarB), ry8.d.d(wceVar), bb20.k), y29.E), false, nhiVar.getTitle(), new put(0), function0, 9);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            o7l o7lVarN = yg8.n(phw.n(l7l.b, 36.0f), vy8.d.d(wceVar), pwt.a);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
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
            if (nhiVar instanceof lhi) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                x8gVar = ex8.t;
            } else if (!(nhiVar instanceof mhi)) {
                k530.a();
                return;
            } else {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                x8gVar = fx8.C;
            }
            ofjVar.o(x8gVar, null, null, m8g.Small, null, wceVar, 3120, 20);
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
            vlfVar.I(dpy.f(nhiVar.getTitle()), null, null, l29.d, uiy.Size200, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
            vlfVar.I(dpy.f(nhiVar.a()), null, null, o29.d, uiy.Size100, 2, 2, null, null, null, wceVar, 1794048, 0, 902);
            wceVar.w(true);
            vlf.j.x(bx8.D, cy3.h(R.string.list_highlights_dismiss_content_description, 0, wceVar), cy3.h(R.string.list_highlights_dismiss_content_description, 0, wceVar), null, false, null, null, x7g.b, function1, wceVar, ((i3 << 18) & 234881024) | 12582912, SyslogConstants.LOG_CLOCK);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf(nhiVar, function0, function1, o7lVar, i2, HttpConstants.CR);
        }
    }

    public static final void p(gh5 gh5Var, boolean z, Function0 function0, rk5 rk5Var, int i2) {
        ex8 ex8Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-832921389);
        int i3 = (wceVar.i(z) ? 32 : 16) | i2 | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ja3 ja3Var = jy9.m;
            ofj ofjVar = al6.h;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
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
            j42 j42Var = new j42(4.0f, true, new b31((byte) 25));
            o7l o7lVarU0 = ut3.u0(l7lVar, czg.Min);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarU0, 0.0f, 0.0f, y29.E, 0.0f, 11);
            idu iduVarA2 = hdu.a(j42Var, jy9.l, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            hza.i(6, gh5Var, wceVar, true);
            vlf vlfVar = vlf.j;
            if (z) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ex8Var = ex8.m;
            } else {
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                ex8Var = ex8.q;
            }
            vlfVar.x(ex8Var, "Play/Pause Tour", null, null, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 18) & 234881024) | 197040, 216);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ube(gh5Var, z, function0, i2);
        }
    }

    public static final void q(uoy uoyVar, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1496523251);
        int i3 = i2 | (wceVar.h(uoyVar) ? 4 : 2) | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            riy riyVar = riy.Size200;
            tbi tbiVar = new tbi(0, qbi.b, 0);
            o7lVar2 = l7l.b;
            vlfVar.t(uoyVar, riyVar, o7lVar2, false, Boolean.FALSE, tbiVar, null, null, null, null, 0, 0, null, 0, wceVar, (i3 & 14) | 25008, 0, 32712);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(uoyVar, o7lVar2, i2, (byte) 9);
        }
    }

    public static final void r(String str, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-672565537);
        int i3 = (wceVar.h(str) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            isg.b(tig.a.a(new ybe()), szr.K(171748255, wceVar, new yq(str, function0)), wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yq(str, function0, i2, (byte) 3);
        }
    }

    public static final void s(RecyclerView recyclerView, List list) {
        recyclerView.getClass();
        c adapter = recyclerView.getAdapter();
        w7f w7fVar = adapter instanceof w7f ? (w7f) adapter : null;
        if (w7fVar == null) {
            w7fVar = new w7f();
            recyclerView.setAdapter(w7fVar);
        }
        if (list == null) {
            list = y9a.b;
        }
        w7fVar.l(list);
    }

    public static final String t(String str) {
        char cCharAt;
        str.getClass();
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(Character.toUpperCase(cCharAt));
        sb.append((CharSequence) str, 1, str.length());
        return sb.toString();
    }

    public static final void u(zjw zjwVar, ArrayList arrayList, int i2) {
        boolean zL = zjwVar.l(i2);
        int[] iArr = zjwVar.b;
        if (zL) {
            arrayList.add(zjwVar.n(i2));
            return;
        }
        int i3 = iArr[(i2 * 5) + 3] + i2;
        for (int i4 = i2 + 1; i4 < i3; i4 += iArr[(i4 * 5) + 3]) {
            u(zjwVar, arrayList, i4);
        }
    }

    public static bl20 v(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                k530.m(fbu.i(cls, "Cannot create an instance of "));
                return null;
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (bl20) objNewInstance;
            } catch (IllegalAccessException e2) {
                rbc.i(fbu.i(cls, "Cannot create an instance of "), e2);
                return null;
            } catch (InstantiationException e3) {
                rbc.i(fbu.i(cls, "Cannot create an instance of "), e3);
                return null;
            }
        } catch (NoSuchMethodException e4) {
            rbc.i(fbu.i(cls, "Cannot create an instance of "), e4);
            return null;
        }
    }

    public static final int w(int i2, List list) {
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iG = Intrinsics.g(((tzg) list.get(i4)).b, i2);
            if (iG < 0) {
                i3 = i4 + 1;
            } else {
                if (iG <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final ufx x(w820 w820Var, boolean z, wce wceVar, int i2) {
        Object obj;
        w820Var.getClass();
        boolean zD = szr.D(wceVar);
        boolean z2 = w820Var.f;
        boolean zI = ((((i2 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar.i(z)) || (i2 & 48) == 32) | wceVar.i(zD) | wceVar.i(z2);
        Object objO0 = wceVar.o0();
        if (zI || objO0 == qk5.a) {
            if (z || zD == z2) {
                mx8 mx8Var = zfx.a;
                obj = l29.d;
            } else {
                mx8 mx8Var2 = zfx.a;
                obj = m29.d;
            }
            objO0 = obj;
            wceVar.R0(objO0);
        }
        return (ufx) objO0;
    }

    public static final Object y(Object obj, Object obj2, Object obj3) {
        o8h o8hVar = obj instanceof o8h ? (o8h) obj : null;
        if (o8hVar == null) {
            return null;
        }
        Object obj4 = o8hVar.b;
        Object obj5 = o8hVar.a;
        if (Intrinsics.f(obj5, obj2) && Intrinsics.f(obj4, obj3)) {
            return obj;
        }
        Object objY = y(obj5, obj2, obj3);
        return objY == null ? y(obj4, obj2, obj3) : objY;
    }

    public static x99 z(JSONObject jSONObject) throws JSONException {
        String strOptString;
        JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = jSONArray.length();
        if (length > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                String strOptString2 = jSONObjectOptJSONObject.optString("permission");
                strOptString2.getClass();
                if (strOptString2.length() != 0 && !strOptString2.equals("installed") && (strOptString = jSONObjectOptJSONObject.optString("status")) != null) {
                    int iHashCode = strOptString.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && strOptString.equals("declined")) {
                                arrayList2.add(strOptString2);
                            }
                        } else if (strOptString.equals("granted")) {
                            arrayList.add(strOptString2);
                        }
                    } else if (strOptString.equals("expired")) {
                        arrayList3.add(strOptString2);
                    }
                }
                if (i3 >= length) {
                    break;
                }
                i2 = i3;
            }
        }
        x99 x99Var = new x99();
        x99Var.a = arrayList;
        x99Var.b = arrayList2;
        x99Var.c = arrayList3;
        return x99Var;
    }
}
