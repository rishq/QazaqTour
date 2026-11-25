package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.google.android.gms.ads.internal.client.zzc;
import com.google.android.gms.ads.internal.client.zzm;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p2j {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    public static final void A(apy apyVar, lzq lzqVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        lzqVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1676330339);
        int i2 = (wceVar.h(apyVar) ? 4 : 2) | i | 384;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ozq ozqVar = (ozq) wceVar.n(l1z.a);
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) ut3.c0(ozqVar.b(lzqVar, bool), bool, null, wceVar, 48, 2).getValue()).booleanValue();
            boolean zJ = wceVar.j(ozqVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new k3z(ozqVar, lzqVar, b2);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            syi.p(apyVar, zBooleanValue, (Function1) objO0, l7lVar, wceVar, (i2 & 14) | 3072, 0);
            wceVar = wceVar;
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(apyVar, lzqVar, o7lVar2, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:107:0x0249  */
    /* JADX WARN: Code duplicated, block: B:108:0x024d  */
    /* JADX WARN: Code duplicated, block: B:111:0x029b  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x0126  */
    /* JADX WARN: Code duplicated, block: B:83:0x0170  */
    /* JADX WARN: Code duplicated, block: B:84:0x0174  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ec  */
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
    public static final void B(bpy bpyVar, bpy bpyVar2, o7l o7lVar, cpy cpyVar, yzz yzzVar, gh5 gh5Var, Function0 function0, rk5 rk5Var, int i, int i2) {
        int i3;
        cpy cpyVar2;
        int i4;
        int iOrdinal;
        int i5;
        Function0 function1;
        int i6;
        boolean z;
        cpy cpyVar3;
        yzz yzzVar2;
        f6s f6sVarE;
        String strC;
        yzz yzzVar3;
        String strO;
        boolean zH;
        Object objO0;
        vuh vuhVar;
        cpy cpyVar4;
        float f;
        boolean z2;
        int i7;
        int i8;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1548199685);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(bpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(bpyVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                cpyVar2 = cpyVar;
                i3 |= wceVar.h(cpyVar2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (yzzVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = yzzVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((196608 & i) == 0) {
                if (wceVar.j(gh5Var)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i8;
            }
            if ((1572864 & i) == 0) {
                function1 = function0;
                if (wceVar.j(function1)) {
                    i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            } else {
                function1 = function0;
            }
            i6 = i3;
            if ((i6 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                strC = null;
                if (i9 != 0) {
                    cpyVar2 = null;
                }
                if (i4 != 0) {
                    yzzVar3 = yzz.Default;
                } else {
                    yzzVar3 = yzzVar;
                }
                int i10 = i6 & 14;
                int i11 = (i6 >> 3) & 14;
                strO = d6e.o(bpyVar.c(wceVar, i10), ServerSentEventKt.SPACE, bpyVar2.c(wceVar, i11));
                o7l o7lVarE = phw.e(o7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarC = b.c(yg8.n(hzg.i(o7lVarE, pwt.b(y29.m)), yzzVar3.getBackgroundColor().a(wceVar, 0).a, bb20.k), false, null, null, function1, 15);
                zH = wceVar.h(strO);
                objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new agy(strO, (byte) 12);
                    wceVar.R0(objO0);
                }
                o7l o7lVarE0 = ut3.E0(yhv.b(o7lVarC, (Function1) objO0), yzzVar3.getContentPadding());
                j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
                ja3 ja3Var = jy9.m;
                idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE0);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                cpyVar4 = cpyVar2;
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f = Float.MAX_VALUE;
                } else {
                    f = 1.0f;
                }
                uvh uvhVar = new uvh(f, true);
                idu iduVarA2 = hdu.a(new j42(yzzVar3.m676getIllustrationSpacingD9Ej5fM(), true, new b31((byte) 25)), ja3Var, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
                gh5Var.invoke(wceVar, Integer.valueOf((i6 >> 15) & 14));
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                uvh uvhVar2 = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                x05 x05VarA = v05.a(new j42(yzzVar3.m675getCopySpacingD9Ej5fM(), true, new b31((byte) 25)), jy9.o, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, uvhVar2);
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
                vlfVar.J(bpyVar, null, null, null, viy.Size150, 0, 0, null, null, null, wceVar, i10 | 24576, 1006);
                vlfVar.I(bpyVar2, null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, i11 | 24576, 0, 998);
                wceVar.w(true);
                wceVar.w(true);
                ofj ofjVar = ofj.p;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8 bx8Var = bx8.z;
                m8g m8gVar = m8g.Small;
                if (cpyVar4 == null) {
                    wceVar.F0(-1763815769);
                    z2 = false;
                } else {
                    z2 = false;
                    wceVar.F0(912934042);
                    strC = cpyVar4.c(wceVar, (i6 >> 9) & 14);
                }
                wceVar.w(z2);
                ofjVar.o(bx8Var, strC, null, m8gVar, l29.d, wceVar, 3072, 4);
                wceVar.w(true);
                cpyVar3 = cpyVar4;
                yzzVar2 = yzzVar3;
            } else {
                wceVar.w0();
                cpyVar3 = cpyVar2;
                yzzVar2 = yzzVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new a97(bpyVar, bpyVar2, o7lVar, cpyVar3, yzzVar2, gh5Var, function0, i, i2);
            }
        }
        i3 |= 3072;
        cpyVar2 = cpyVar;
        i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (yzzVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = yzzVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        if ((196608 & i) == 0) {
            if (wceVar.j(gh5Var)) {
                i8 = 131072;
            } else {
                i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i3 |= i8;
        }
        if ((1572864 & i) == 0) {
            function1 = function0;
            if (wceVar.j(function1)) {
                i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i7 = 524288;
            }
            i3 |= i7;
        } else {
            function1 = function0;
        }
        i6 = i3;
        if ((i6 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i6 & 1, z)) {
            strC = null;
            if (i9 != 0) {
                cpyVar2 = null;
            }
            if (i4 != 0) {
                yzzVar3 = yzz.Default;
            } else {
                yzzVar3 = yzzVar;
            }
            int i12 = i6 & 14;
            int i13 = (i6 >> 3) & 14;
            strO = d6e.o(bpyVar.c(wceVar, i12), ServerSentEventKt.SPACE, bpyVar2.c(wceVar, i13));
            o7l o7lVarE2 = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarC2 = b.c(yg8.n(hzg.i(o7lVarE2, pwt.b(y29.m)), yzzVar3.getBackgroundColor().a(wceVar, 0).a, bb20.k), false, null, null, function1, 15);
            zH = wceVar.h(strO);
            objO0 = wceVar.o0();
            if (zH) {
                objO0 = new agy(strO, (byte) 12);
                wceVar.R0(objO0);
            } else {
                objO0 = new agy(strO, (byte) 12);
                wceVar.R0(objO0);
            }
            o7l o7lVarE1 = ut3.E0(yhv.b(o7lVarC2, (Function1) objO0), yzzVar3.getContentPadding());
            j42 j42Var2 = new j42(y29.D, true, new b31((byte) 25));
            ja3 ja3Var2 = jy9.m;
            idu iduVarA3 = hdu.a(j42Var2, ja3Var2, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarE1);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, iduVarA3, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            cpyVar4 = cpyVar2;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f = Float.MAX_VALUE;
            } else {
                f = 1.0f;
            }
            uvh uvhVar3 = new uvh(f, true);
            idu iduVarA4 = hdu.a(new j42(yzzVar3.m676getIllustrationSpacingD9Ej5fM(), true, new b31((byte) 25)), ja3Var2, wceVar, 48);
            int iHashCode5 = Long.hashCode(wceVar.T);
            q2q q2qVarP5 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, uvhVar3);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA4, wa1Var5);
            h7z.f(wceVar, q2qVarP5, wa1Var6);
            u.A(iHashCode5, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF5, wa1Var8);
            gh5Var.invoke(wceVar, Integer.valueOf((i6 >> 15) & 14));
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar4 = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            x05 x05VarA2 = v05.a(new j42(yzzVar3.m675getCopySpacingD9Ej5fM(), true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode6 = Long.hashCode(wceVar.T);
            q2q q2qVarP6 = wceVar.p();
            o7l o7lVarF6 = e78.F(wceVar, uvhVar4);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP6, wa1Var6);
            u.A(iHashCode6, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF6, wa1Var8);
            vlf vlfVar2 = vlf.u;
            vlfVar2.J(bpyVar, null, null, null, viy.Size150, 0, 0, null, null, null, wceVar, i12 | 24576, 1006);
            vlfVar2.I(bpyVar2, null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, i13 | 24576, 0, 998);
            wceVar.w(true);
            wceVar.w(true);
            ofj ofjVar2 = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            bx8 bx8Var2 = bx8.z;
            m8g m8gVar2 = m8g.Small;
            if (cpyVar4 == null) {
                wceVar.F0(-1763815769);
                z2 = false;
            } else {
                z2 = false;
                wceVar.F0(912934042);
                strC = cpyVar4.c(wceVar, (i6 >> 9) & 14);
            }
            wceVar.w(z2);
            ofjVar2.o(bx8Var2, strC, null, m8gVar2, l29.d, wceVar, 3072, 4);
            wceVar.w(true);
            cpyVar3 = cpyVar4;
            yzzVar2 = yzzVar3;
        } else {
            wceVar.w0();
            cpyVar3 = cpyVar2;
            yzzVar2 = yzzVar;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a97(bpyVar, bpyVar2, o7lVar, cpyVar3, yzzVar2, gh5Var, function0, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x00da  */
    /* JADX WARN: Code duplicated, block: B:74:0x010d  */
    /* JADX WARN: Code duplicated, block: B:77:0x011a  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void C(kl10 kl10Var, String str, o7l o7lVar, zh6 zh6Var, Function0 function0, Function0 function1, rk5 rk5Var, int i, int i2) {
        int i3;
        zh6 zh6Var2;
        int i4;
        Function0 function2;
        int i5;
        int i6;
        byte b2;
        byte b3;
        boolean z;
        zh6 zh6Var3;
        Function0 function3;
        Function0 function4;
        f6s f6sVarE;
        zh6 zh6Var4;
        pk5 pk5Var;
        Function0 function5;
        Object objO0;
        Object objO1;
        Object objO2;
        kl10Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-618874580);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(kl10Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                zh6Var2 = zh6Var;
                i3 |= wceVar.h(zh6Var2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function2 = function0;
                    if (wceVar.j(function2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i3 | 196608;
                b2 = 1;
                b3 = 0;
                if ((74899 & i6) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i6 & 1, z)) {
                    if (i7 != 0) {
                        zh6Var4 = ofj.h;
                    } else {
                        zh6Var4 = zh6Var2;
                    }
                    pk5Var = qk5.a;
                    if (i4 != 0) {
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new ll10(b3);
                            wceVar.R0(objO2);
                        }
                        function5 = (Function0) objO2;
                    } else {
                        function5 = function2;
                    }
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new ll10(b2);
                        wceVar.R0(objO0);
                    }
                    function4 = (Function0) objO0;
                    ldg ldgVar = kl10Var.a;
                    wceVar.F0(1402318914);
                    b2 = (i6 & 57344) != 16384 ? (byte) 0 : (byte) 1;
                    objO1 = wceVar.o0();
                    if (b2 == 0 || objO1 == pk5Var) {
                        objO1 = new mc5(function5, null, (byte) 22);
                        wceVar.R0(objO1);
                    }
                    isg.k(wceVar, ldgVar, (Function2) objO1);
                    zh6 zh6Var5 = zh6Var4;
                    oo3.h(cn3.o0(ldgVar.a, wceVar, 0), str, o7lVar, null, zh6Var5, 0.0f, null, wceVar, (i6 & SyslogConstants.LOG_ALERT) | 8 | (i6 & 896) | ((i6 << 3) & 57344), SyslogConstants.LOG_AUDIT);
                    wceVar.w(false);
                    function3 = function5;
                    zh6Var3 = zh6Var5;
                } else {
                    wceVar.w0();
                    zh6Var3 = zh6Var2;
                    function3 = function2;
                    function4 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zr(kl10Var, str, o7lVar, zh6Var3, function3, function4, i, i2, (byte) 12);
                }
            }
            i3 |= 24576;
            function2 = function0;
            i6 = i3 | 196608;
            b2 = 1;
            b3 = 0;
            if ((74899 & i6) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                if (i7 != 0) {
                    zh6Var4 = ofj.h;
                } else {
                    zh6Var4 = zh6Var2;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new ll10(b3);
                        wceVar.R0(objO2);
                    }
                    function5 = (Function0) objO2;
                } else {
                    function5 = function2;
                }
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new ll10(b2);
                    wceVar.R0(objO0);
                }
                function4 = (Function0) objO0;
                ldg ldgVar2 = kl10Var.a;
                wceVar.F0(1402318914);
                if ((i6 & 57344) != 16384) {
                }
                objO1 = wceVar.o0();
                if (b2 == 0) {
                    objO1 = new mc5(function5, null, (byte) 22);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new mc5(function5, null, (byte) 22);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, ldgVar2, (Function2) objO1);
                zh6 zh6Var6 = zh6Var4;
                oo3.h(cn3.o0(ldgVar2.a, wceVar, 0), str, o7lVar, null, zh6Var6, 0.0f, null, wceVar, (i6 & SyslogConstants.LOG_ALERT) | 8 | (i6 & 896) | ((i6 << 3) & 57344), SyslogConstants.LOG_AUDIT);
                wceVar.w(false);
                function3 = function5;
                zh6Var3 = zh6Var6;
            } else {
                wceVar.w0();
                zh6Var3 = zh6Var2;
                function3 = function2;
                function4 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(kl10Var, str, o7lVar, zh6Var3, function3, function4, i, i2, (byte) 12);
            }
        }
        i3 |= 3072;
        zh6Var2 = zh6Var;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function2 = function0;
                if (wceVar.j(function2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i3 | 196608;
            b2 = 1;
            b3 = 0;
            if ((74899 & i6) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                if (i7 != 0) {
                    zh6Var4 = ofj.h;
                } else {
                    zh6Var4 = zh6Var2;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new ll10(b3);
                        wceVar.R0(objO2);
                    }
                    function5 = (Function0) objO2;
                } else {
                    function5 = function2;
                }
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new ll10(b2);
                    wceVar.R0(objO0);
                }
                function4 = (Function0) objO0;
                ldg ldgVar3 = kl10Var.a;
                wceVar.F0(1402318914);
                if ((i6 & 57344) != 16384) {
                }
                objO1 = wceVar.o0();
                if (b2 == 0) {
                    objO1 = new mc5(function5, null, (byte) 22);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new mc5(function5, null, (byte) 22);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, ldgVar3, (Function2) objO1);
                zh6 zh6Var7 = zh6Var4;
                oo3.h(cn3.o0(ldgVar3.a, wceVar, 0), str, o7lVar, null, zh6Var7, 0.0f, null, wceVar, (i6 & SyslogConstants.LOG_ALERT) | 8 | (i6 & 896) | ((i6 << 3) & 57344), SyslogConstants.LOG_AUDIT);
                wceVar.w(false);
                function3 = function5;
                zh6Var3 = zh6Var7;
            } else {
                wceVar.w0();
                zh6Var3 = zh6Var2;
                function3 = function2;
                function4 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(kl10Var, str, o7lVar, zh6Var3, function3, function4, i, i2, (byte) 12);
            }
        }
        i3 |= 24576;
        function2 = function0;
        i6 = i3 | 196608;
        b2 = 1;
        b3 = 0;
        if ((74899 & i6) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i6 & 1, z)) {
            if (i7 != 0) {
                zh6Var4 = ofj.h;
            } else {
                zh6Var4 = zh6Var2;
            }
            pk5Var = qk5.a;
            if (i4 != 0) {
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new ll10(b3);
                    wceVar.R0(objO2);
                }
                function5 = (Function0) objO2;
            } else {
                function5 = function2;
            }
            objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = new ll10(b2);
                wceVar.R0(objO0);
            }
            function4 = (Function0) objO0;
            ldg ldgVar4 = kl10Var.a;
            wceVar.F0(1402318914);
            if ((i6 & 57344) != 16384) {
            }
            objO1 = wceVar.o0();
            if (b2 == 0) {
                objO1 = new mc5(function5, null, (byte) 22);
                wceVar.R0(objO1);
            } else {
                objO1 = new mc5(function5, null, (byte) 22);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, ldgVar4, (Function2) objO1);
            zh6 zh6Var8 = zh6Var4;
            oo3.h(cn3.o0(ldgVar4.a, wceVar, 0), str, o7lVar, null, zh6Var8, 0.0f, null, wceVar, (i6 & SyslogConstants.LOG_ALERT) | 8 | (i6 & 896) | ((i6 << 3) & 57344), SyslogConstants.LOG_AUDIT);
            wceVar.w(false);
            function3 = function5;
            zh6Var3 = zh6Var8;
        } else {
            wceVar.w0();
            zh6Var3 = zh6Var2;
            function3 = function2;
            function4 = function1;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(kl10Var, str, o7lVar, zh6Var3, function3, function4, i, i2, (byte) 12);
        }
    }

    public static final long D(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0132  */
    /* JADX WARN: Code duplicated, block: B:50:0x0136  */
    /* JADX WARN: Code duplicated, block: B:54:0x014f  */
    /* JADX WARN: Code duplicated, block: B:56:0x015e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0168  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void E(boolean z, boolean z2, rk5 rk5Var, final int i, final int i2) {
        final boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        final boolean z6;
        f6s f6sVarE;
        boolean z7;
        l7l l7lVar;
        float f;
        vuh vuhVar;
        int i4;
        float f2;
        jy9 jy9Var = jy9.G;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1624486050);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            z3 = z;
        } else if ((i & 6) == 0) {
            z3 = z;
            i3 = (wceVar.i(z3) ? 4 : 2) | i;
        } else {
            z3 = z;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z4 = z2;
                i3 |= wceVar.i(z4) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i3 & 1, z5)) {
                if (i5 != 0) {
                    z7 = true;
                } else {
                    z7 = z3;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                float f3 = y29.G;
                l7lVar = l7l.b;
                o7l o7lVarH0 = ut3.H0(l7lVar, f3, 0.0f, 2);
                f = y29.E;
                o7l o7lVarJ0 = ut3.J0(o7lVarH0, 0.0f, f, 0.0f, 0.0f, 13);
                x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                if (z7) {
                    wceVar.F0(-148985160);
                    bx9 bx9Var = biw.a;
                    jy9Var.F(phw.g(phw.e(l7lVar, 0.7f), 32.0f), 0.0f, false, wceVar, 6, 6);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-148779506);
                    wceVar.w(false);
                }
                if (z6) {
                    wceVar.F0(-148734587);
                    e78.d(wceVar, phw.g(l7lVar, y29.A));
                    bx9 bx9Var2 = biw.a;
                    jy9Var.F(phw.g(phw.e(l7lVar, 0.4f), 16.0f), 0.0f, false, wceVar, 6, 6);
                    e78.d(wceVar, phw.g(l7lVar, f));
                    for (i4 = 0; i4 < 3; i4++) {
                        if (i4 == 2) {
                            f2 = 0.6f;
                        } else {
                            f2 = 1.0f;
                        }
                        jy9Var.F(phw.g(phw.e(l7lVar, f2), 16.0f), 0.0f, false, wceVar, 0, 6);
                    }
                    wceVar.w(false);
                } else {
                    wceVar.F0(-148110898);
                    wceVar.w(false);
                }
                wceVar.w(true);
                z3 = z7;
            } else {
                wceVar.w0();
                z6 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: n2j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i | 1);
                        p2j.E(z3, z6, (rk5) obj, iI0, i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 48;
        z4 = z2;
        if ((i3 & 19) != 18) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (wceVar.t0(i3 & 1, z5)) {
            if (i5 != 0) {
                z7 = true;
            } else {
                z7 = z3;
            }
            if (i6 != 0) {
                z6 = true;
            } else {
                z6 = z4;
            }
            float f4 = y29.G;
            l7lVar = l7l.b;
            o7l o7lVarH1 = ut3.H0(l7lVar, f4, 0.0f, 2);
            f = y29.E;
            o7l o7lVarJ1 = ut3.J0(o7lVarH1, 0.0f, f, 0.0f, 0.0f, 13);
            x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ1);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            if (z7) {
                wceVar.F0(-148985160);
                bx9 bx9Var3 = biw.a;
                jy9Var.F(phw.g(phw.e(l7lVar, 0.7f), 32.0f), 0.0f, false, wceVar, 6, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(-148779506);
                wceVar.w(false);
            }
            if (z6) {
                wceVar.F0(-148734587);
                e78.d(wceVar, phw.g(l7lVar, y29.A));
                bx9 bx9Var4 = biw.a;
                jy9Var.F(phw.g(phw.e(l7lVar, 0.4f), 16.0f), 0.0f, false, wceVar, 6, 6);
                e78.d(wceVar, phw.g(l7lVar, f));
                while (i4 < 3) {
                    if (i4 == 2) {
                        f2 = 0.6f;
                    } else {
                        f2 = 1.0f;
                    }
                    jy9Var.F(phw.g(phw.e(l7lVar, f2), 16.0f), 0.0f, false, wceVar, 0, 6);
                }
                wceVar.w(false);
            } else {
                wceVar.F0(-148110898);
                wceVar.w(false);
            }
            wceVar.w(true);
            z3 = z7;
        } else {
            wceVar.w0();
            z6 = z4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: n2j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    p2j.E(z3, z6, (rk5) obj, iI0, i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void F(Function0 function0, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(428336266);
        byte b2 = 2;
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bpy bpyVar = new bpy(R.string.trail_advanced_conditions_card_title);
            zfx.b.getClass();
            float f = y29.G;
            j2r.d(bpyVar, new cso(f, f, f, f), y29.H, null, null, szr.K(-29703594, wceVar, new kn(function0, (byte) 27)), wceVar, 196608, 24);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new c820(function0, i, b2);
        }
    }

    public static int G(ak3 ak3Var, boolean z) {
        int i = ak3Var.c;
        int i2 = ak3Var.d;
        int i3 = z ? i2 : i;
        if (!z) {
            i = i2;
        }
        byte[][] bArr = (byte[][]) ak3Var.e;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            byte b2 = -1;
            int i6 = 0;
            for (int i7 = 0; i7 < i; i7++) {
                byte b3 = z ? bArr[i5][i7] : bArr[i7][i5];
                if (b3 == b2) {
                    i6++;
                } else {
                    if (i6 >= 5) {
                        i4 += i6 - 2;
                    }
                    i6 = 1;
                    b2 = b3;
                }
            }
            if (i6 >= 5) {
                i4 = (i6 - 2) + i4;
            }
        }
        return i4;
    }

    public static cnw I(ArrayList arrayList) {
        cnw cnwVar = new cnw();
        cnwVar.addAll(arrayList);
        return cnwVar;
    }

    public static euw J(b89 b89Var, List list) {
        list.getClass();
        List parameters = b89Var.j.getParameters();
        ArrayList arrayList = new ArrayList(jz4.q(10, parameters));
        Iterator it = parameters.iterator();
        while (it.hasNext()) {
            arrayList.add(((t310) it.next()).q0());
        }
        return new euw((Object) null, (Object) b89Var, (Object) list, (Object) sjk.l(CollectionsKt.U0(arrayList, list)), (byte) 16);
    }

    public static final void K(ofu ofuVar, String str) {
        ofuVar.getClass();
        str.getClass();
        ufu ufuVarI1 = ofuVar.i1(str);
        try {
            ufuVarI1.g1();
            sm30.p(ufuVarI1, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public static List L(NotificationManager notificationManager) {
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        return activeNotifications == null ? new ArrayList() : Arrays.asList(activeNotifications);
    }

    public static String M(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((uez) it.next()).a.g.p;
            if (b4l.m(str2)) {
                return "video/mp4";
            }
            if (b4l.i(str2)) {
                z = true;
            } else if (b4l.k(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void N(Resources.Theme theme) {
        Method method;
        if (Build.VERSION.SDK_INT >= 29) {
            j61.k0(theme);
            return;
        }
        synchronized (nw4.l) {
            if (nw4.n) {
                method = nw4.m;
                if (method != null) {
                    method.invoke(theme, null);
                }
            } else {
                try {
                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                    nw4.m = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException e) {
                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                }
                nw4.n = true;
                method = nw4.m;
                if (method != null) {
                    try {
                        method.invoke(theme, null);
                    } catch (IllegalAccessException | InvocationTargetException e2) {
                        Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                        nw4.m = null;
                    }
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ks50 O(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle2 != null) {
            bundle = bundle2;
        }
        String string = bundle.getString("query_info_type");
        if (TextUtils.isEmpty(string)) {
            return ks50.SCAR_REQUEST_TYPE_UNSPECIFIED;
        }
        switch (string.hashCode()) {
            case 1743582862:
                if (string.equals("requester_type_0")) {
                    return ks50.SCAR_REQUEST_TYPE_ADMOB;
                }
                break;
            case 1743582863:
                if (string.equals("requester_type_1")) {
                    return ks50.SCAR_REQUEST_TYPE_INBOUND_MEDIATION;
                }
                break;
            case 1743582864:
                if (string.equals("requester_type_2")) {
                    return ks50.SCAR_REQUEST_TYPE_GBID;
                }
                break;
            case 1743582865:
                if (string.equals("requester_type_3")) {
                    return ks50.SCAR_REQUEST_TYPE_GOLDENEYE;
                }
                break;
            case 1743582866:
                if (string.equals("requester_type_4")) {
                    return ks50.SCAR_REQUEST_TYPE_YAVIN;
                }
                break;
            case 1743582867:
                if (string.equals("requester_type_5")) {
                    return ks50.SCAR_REQUEST_TYPE_UNITY;
                }
                break;
            case 1743582868:
                if (string.equals("requester_type_6")) {
                    return ks50.SCAR_REQUEST_TYPE_PAW;
                }
                break;
            case 1743582869:
                if (string.equals("requester_type_7")) {
                    return ks50.SCAR_REQUEST_TYPE_GUILDER;
                }
                break;
            case 1743582870:
                if (string.equals("requester_type_8")) {
                    return ks50.SCAR_REQUEST_TYPE_GAM_S2S;
                }
                break;
        }
        return ks50.SCAR_REQUEST_TYPE_UNSPECIFIED;
    }

    public static String P(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unspecified";
        }
        switch (str.hashCode()) {
            case 1743582862:
                return str.equals("requester_type_0") ? "0" : str;
            case 1743582863:
                return str.equals("requester_type_1") ? "1" : str;
            case 1743582864:
                return str.equals("requester_type_2") ? "2" : str;
            case 1743582865:
                return str.equals("requester_type_3") ? "3" : str;
            case 1743582866:
                return str.equals("requester_type_4") ? "4" : str;
            case 1743582867:
                return str.equals("requester_type_5") ? "5" : str;
            case 1743582868:
                return str.equals("requester_type_6") ? "6" : str;
            case 1743582869:
                return str.equals("requester_type_7") ? "7" : str;
            case 1743582870:
                return str.equals("requester_type_8") ? "8" : str;
            default:
                return str;
        }
    }

    public static String Q(zzm zzmVar) {
        return zzmVar != null ? zzmVar.d.getString("query_info_type") : "unspecified";
    }

    public static void R(sa50 sa50Var, String str, Pair... pairArr) {
        if (((Boolean) qb40.d.c.a(xa40.B6)).booleanValue()) {
            qp40.a.execute(new cv60(sa50Var, str, pairArr, (byte) 4));
        }
    }

    public static int S(dq50 dq50Var) {
        if (dq50Var.r) {
            return 2;
        }
        zzm zzmVar = dq50Var.d;
        zzc zzcVar = zzmVar.t;
        String str = zzmVar.y;
        if (zzcVar == null && str == null) {
            return 1;
        }
        if (zzcVar == null || str == null) {
            return zzcVar != null ? 3 : 4;
        }
        return 5;
    }

    public static final void a(String str, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(614214673);
        char c = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str;
            p45.c(pcgVar.a(), uq50.d0(wceVar, R.string.default_trail_image_content_description), b.c(phw.d(l7l.b, 1.0f), false, uq50.d0(wceVar, R.string.activity_details_view_photo_full_screen_click_label), null, function0, 13), null, ofj.g, wceVar, 1572864, 4024);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jic(str, function0, i, c);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    public static final void b(apy apyVar, lzq lzqVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        ozq ozqVar;
        boolean zJ;
        Object objO0;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1864228588);
        int i3 = (wceVar.h(apyVar) ? 4 : 2) | i;
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i4 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                ozqVar = (ozq) wceVar.n(l1z.a);
                jy9 jy9Var = jy9.r;
                zJ = wceVar.j(ozqVar);
                objO0 = wceVar.o0();
                b2 = 3;
                if (zJ || objO0 == qk5.a) {
                    objO0 = new hny(ozqVar, lzqVar, b2);
                    wceVar.R0(objO0);
                }
                jy9Var.y(apyVar, null, (Function0) objO0, o7lVar4, null, false, false, null, null, 0, 0, wceVar, (i3 & 14) | 48 | ((i3 << 3) & 7168), 4080);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new z9c((byte) 2, i, i2, o7lVar3, apyVar, lzqVar);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i4 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            ozqVar = (ozq) wceVar.n(l1z.a);
            jy9 jy9Var2 = jy9.r;
            zJ = wceVar.j(ozqVar);
            objO0 = wceVar.o0();
            b2 = 3;
            if (zJ) {
                objO0 = new hny(ozqVar, lzqVar, b2);
                wceVar.R0(objO0);
            } else {
                objO0 = new hny(ozqVar, lzqVar, b2);
                wceVar.R0(objO0);
            }
            jy9Var2.y(apyVar, null, (Function0) objO0, o7lVar4, null, false, false, null, null, 0, 0, wceVar, (i3 & 14) | 48 | ((i3 << 3) & 7168), 4080);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z9c((byte) 2, i, i2, o7lVar3, apyVar, lzqVar);
        }
    }

    public static final void c(apy apyVar, d0r d0rVar, o7l o7lVar, rk5 rk5Var, int i) {
        d0rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1683874191);
        int i2 = i | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.j(d0rVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            k98 k98Var = (k98) wceVar.n(l1z.b);
            jy9 jy9Var = jy9.r;
            boolean zJ = wceVar.j(k98Var) | wceVar.j(d0rVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new hny((Object) k98Var, (Object) d0rVar, (byte) 5);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar, null, (Function0) objO0, o7lVar, null, false, false, null, null, 0, 0, wceVar, (i2 & 14) | 3120, 4080);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(apyVar, d0rVar, o7lVar, i, (byte) 8);
        }
    }

    public static final void d(apy apyVar, List list, o7l o7lVar, rk5 rk5Var, int i) {
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1929483424);
        byte b2 = 4;
        int i2 = i | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(list) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ozq ozqVar = (ozq) wceVar.n(l1z.a);
            jy9 jy9Var = jy9.r;
            boolean zJ = wceVar.j(ozqVar) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new hny(list, ozqVar, b2);
                wceVar.R0(objO0);
            }
            jy9Var.y(apyVar, null, (Function0) objO0, o7lVar, null, false, false, null, null, 0, 0, wceVar, (i2 & 14) | 3120, 4080);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(apyVar, list, o7lVar, i, (byte) 6);
        }
    }

    public static final void e(final float f, final float f2, rk5 rk5Var, final int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1452606632);
        if (wceVar.t0(i & 1, (i & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long jD = c29.d.d(wceVar);
            owt owtVarB = pwt.b(y29.l);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            rj3.a(yg8.n(phw.n(l7lVar, m8g.Medium.mo568getMeasurementD9Ej5fM()), jD, pwt.a), wceVar, 0);
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            wceVar.F0(-911400152);
            Iterator it = iz4.j(new fp9(f), new fp9(f2)).iterator();
            while (it.hasNext()) {
                rj3.a(yg8.n(phw.o(l7lVar, ((fp9) it.next()).b, y29.D), jD, owtVarB), wceVar, 0);
            }
            jwo.r(wceVar, false, true, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(i, f, f2) { // from class: xy20
                public final /* synthetic */ float b;
                public final /* synthetic */ float c;

                {
                    this.b = f;
                    this.c = f2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(55);
                    p2j.e(this.b, this.c, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(ny nyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(710869060);
        int i2 = i | (wceVar.h(nyVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (nyVar != null) {
                if (nyVar instanceof ly) {
                    wceVar.F0(245373223);
                    dl5.m(function0, o7lVar, null, null, null, null, 0L, null, wceVar, (i2 >> 3) & 126, 252);
                    wceVar.w(false);
                } else if (nyVar instanceof my) {
                    wceVar.F0(245378185);
                    dl5.t(function0, o7lVar, null, null, null, null, 0L, null, wceVar, (i2 >> 3) & 126, 252);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, 245371247, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) nyVar, (Object) function0, (Object) o7lVar, i, (byte) 11);
        }
    }

    public static final void g(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-86555456);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = o7lVar;
            o7l o7lVarD = phw.d(ut3.J0(o7lVar2, 0.0f, yg8.w(wceVar, R.dimen.space_300), 0.0f, 0.0f, 13), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            t(wceVar, 0);
            wceVar.w(true);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 7);
        }
    }

    public static final void h(qy qyVar, String str, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        String str2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1994739678);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(qyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i2 |= wceVar2.h(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            yy4 yy4VarY = p510.Y(e1iVarA, wceVar2);
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            rtu.a(p45.X(o41.T(phw.d(l7l.b, 1.0f)), yy4VarY.f, null), null, szr.K(-1983968579, wceVar2, new d5p((Object) qyVar, (Object) str2, (Object) yy4VarY, (Object) function0, (byte) 0)), null, null, null, 0, false, null, 0.0f, 0L, 0L, 0L, py8.d.d(wceVar2), 0L, szr.K(-697088092, wceVar2, new ggm(qyVar, function1, e1iVarA, b2)), wceVar, 384, 98298);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1(qyVar, str, function0, function1, i);
        }
    }

    public static final void i(blv blvVar, vjv vjvVar, nz5 nz5Var, boolean z, Function0 function0, Function1 function1, Function0 function2, Function1 function3, rk5 rk5Var, int i) {
        blvVar.getClass();
        vjvVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1035538274);
        int i2 = i | (wceVar.j(blvVar) ? 4 : 2) | (wceVar.j(vjvVar) ? 32 : 16) | (wceVar.j(nz5Var) ? 256 : 128) | (wceVar.i(z) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function3) ? 8388608 : 4194304);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            int i3 = 458752 & i2;
            boolean z2 = i3 == 131072;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new ksk(function1, (byte) 19);
                wceVar.R0(objO0);
            }
            Function0 function4 = (Function0) objO0;
            int i4 = 29360128 & i2;
            boolean z3 = i4 == 8388608;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new g5m(function3, b2);
                wceVar.R0(objO1);
            }
            int i5 = i2 >> 9;
            bti.u(blvVar, function0, function4, (Function1) objO1, wceVar, 8 | (i2 & 14) | (i5 & SyslogConstants.LOG_ALERT), 0);
            boolean z4 = i3 == 131072;
            Object objO2 = wceVar.o0();
            if (z4 || objO2 == pk5Var) {
                objO2 = new ksk(function1, (byte) 20);
                wceVar.R0(objO2);
            }
            Function0 function5 = (Function0) objO2;
            boolean z5 = i4 == 8388608;
            Object objO3 = wceVar.o0();
            if (z5 || objO3 == pk5Var) {
                objO3 = new g5m(function3, (byte) 2);
                wceVar.R0(objO3);
            }
            int i6 = i2 >> 3;
            isi.E(vjvVar, nz5Var, function0, function5, (Function1) objO3, wceVar, (i6 & SyslogConstants.LOG_ALERT) | (i6 & 14) | 72 | ((i2 >> 6) & 896), 0);
            wceVar = wceVar;
            int i7 = i2 >> 12;
            q2j.j((i5 & 14) | (i7 & SyslogConstants.LOG_ALERT) | (i7 & 896), wceVar, function2, function1, z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n14(blvVar, vjvVar, nz5Var, z, function0, function1, function2, function3, i);
        }
    }

    public static final void j(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1850290231);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarC = b.c(ut3.H0(o7lVarE, y29.E, 0.0f, 2), false, uq50.d0(wceVar, R.string.add_a_photo), null, function0, 13);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            b2p b2pVarO0 = cn3.o0(R.drawable.leaf, wceVar, 0);
            String strD0 = uq50.d0(wceVar, R.string.menu_add_photo);
            o7l o7lVarN = phw.n(l7lVar, 64.0f);
            l29 l29Var = l29.d;
            q8g.a(b2pVarO0, strD0, o7lVarN, l29Var.d(wceVar), wceVar, 392, 0);
            vlf.u.I(new bpy(R.string.recording_details_photo_banner_text), ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, 0.0f, 13), new uhy(3), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i, (byte) 12);
        }
    }

    public static final void k(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1393510620);
        if (wceVar.t0(i & 1, i != 0)) {
            b2p b2pVarO0 = cn3.o0(R.drawable.illustration_denali_polaroid_subtle, wceVar, 0);
            String strD0 = uq50.d0(wceVar, R.string.photo_null_state_title_third_party);
            o7l o7lVarF0 = ut3.F0(phw.n(l7l.b, 64.0f), 8.0f);
            mx8 mx8Var = zfx.a;
            q8g.a(b2pVarO0, strD0, o7lVarF0, vz4.c(l29.d.d(wceVar), 0.2f), wceVar, 392, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 27);
        }
    }

    public static final void l(ty tyVar, String str, f5p f5pVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1382066475);
        int i2 = (wceVar2.j(tyVar) ? 4 : 2) | i | (wceVar2.h(str) ? 32 : 16) | (wceVar2.j(f5pVar) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            qy qyVar = (qy) ut3.d0(tyVar.c.d, wceVar2, 0).getValue();
            boolean z = (i2 & 14) == 4 || wceVar2.j(tyVar);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new f5p(0, tyVar, ty.class, "retry", "retry()V", 0, (byte) 0);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            h(qyVar, str, f5pVar, (Function0) ((dfh) objO0), wceVar, i2 & 1008);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) tyVar, (Object) str, (Object) f5pVar, i, (byte) 10);
        }
    }

    public static final void m(Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(786530592);
        if ((i & 6) == 0) {
            i2 = (wceVar2.j(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            egc egcVar = egc.w;
            boolean z = false;
            f7w f7wVar = f7w.MidExpanded;
            Map mapE = sjk.e(new kotlin.Pair(f7wVar, new l6w(300.0f)), new kotlin.Pair(f7w.Hidden, m6w.b));
            gh5 gh5VarK = szr.K(824174340, wceVar2, new zt1(function1, (byte) 8));
            if ((i2 & 14) == 4) {
                z = true;
            }
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hxn(function1, (byte) 17);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            egcVar.j(null, gh5VarK, mapE, false, f7wVar, null, null, null, null, null, (Function0) objO0, null, null, wceVar, 24624, 0, 7145);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p1m(function1, i, (byte) 1);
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
    public static final void n(y5q y5qVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        y5qVar.getClass();
        long j = y5qVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(910897744);
        int i2 = (wceVar.h(y5qVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ri1 ri1Var = ri1.a;
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            ri1Var.getClass();
            String strA = ri1.a(context);
            boolean zH = wceVar.h(strA) | wceVar.g(j);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new oeg(strA, d6e.j(j, "v3/profile_photos/", "/image"), ieg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
                wceVar.R0(objO0);
            }
            String str = (String) objO0;
            str.getClass();
            sw2 sw2Var = new sw2(str);
            String str2 = y5qVar.b;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            qw2 qw2Var = qw2.Small;
            qw2Var.getClass();
            float fM634getImageSizeD9Ej5fM = qw2Var.m634getImageSizeD9Ej5fM();
            o7lVar2 = l7l.b;
            o7l o7lVarI = hzg.i(phw.n(o7lVar2, fM634getImageSizeD9Ej5fM), pwt.a);
            mx8 mx8Var = zfx.a;
            cm60.b(sw2Var, str3, qw2Var, yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), null, false, wceVar, 384, 48);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(y5qVar, o7lVar2, i, (byte) 11);
        }
    }

    public static final void o(Point point, hsq hsqVar, rk5 rk5Var, int i) {
        vlf vlfVar = vlf.t;
        point.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-324488222);
        b1 b1Var = wceVar.a;
        boolean z = b1Var instanceof toj;
        toj tojVar = z ? (toj) b1Var : null;
        if (tojVar == null) {
            k530.f("Illegal use of PointAnnotation inside unsupported composable function");
            return;
        }
        wceVar.G0(-492369756);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = androidx.compose.runtime.b.d(null, vlfVar);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        uhl uhlVar = (uhl) objO0;
        wceVar.G0(-492369756);
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = androidx.compose.runtime.b.d(null, vlfVar);
            wceVar.R0(objO1);
        }
        wceVar.w(false);
        uhl uhlVar2 = (uhl) objO1;
        Object objD = d6e.d(773894976, -492369756, wceVar);
        if (objD == pk5Var) {
            mm5 mm5Var = new mm5(isg.y(h.b, wceVar));
            wceVar.R0(mm5Var);
            objD = mm5Var;
        }
        wceVar.w(false);
        to6 to6Var = ((mm5) objD).b;
        wceVar.w(false);
        zrq zrqVar = new zrq(tojVar, point, hsqVar, to6Var, uhlVar2, uhlVar);
        wceVar.G0(-548224868);
        if (!z) {
            al6.s0();
            throw null;
        }
        wceVar.B0();
        if (wceVar.S) {
            wceVar.o(zrqVar);
        } else {
            wceVar.U0();
        }
        h7z.h(wceVar, point, va1.C);
        wceVar.G0(407854139);
        wceVar.A0(1183600215, hsqVar);
        dsq dsqVar = (dsq) uhlVar.getValue();
        if (dsqVar != null) {
            hsqVar.r(dsqVar, wceVar, 8);
        }
        wceVar.w(false);
        wceVar.w(false);
        wceVar.w(true);
        wceVar.w(false);
        uhl uhlVar3 = hsqVar.a;
        uhl uhlVar4 = hsqVar.a;
        wceVar.A0(-1503212748, wceVar.b0(wceVar.b0((yrq) ((nqw) uhlVar3).getValue(), (bsq) uhlVar2.getValue()), (dsq) uhlVar.getValue()));
        if (((bsq) uhlVar2.getValue()) != null && ((dsq) uhlVar.getValue()) != null) {
            dsq dsqVar2 = (dsq) uhlVar.getValue();
            lrq lrqVar = dsqVar2 != null ? dsqVar2.g : null;
            if (lrqVar != null) {
                lrqVar.d = ((Boolean) ((nqw) ((yrq) ((nqw) uhlVar4).getValue()).i).getValue()).booleanValue();
            }
            bsq bsqVar = (bsq) uhlVar2.getValue();
            if (bsqVar != null) {
                ((yrq) ((nqw) uhlVar4).getValue()).a(bsqVar, wceVar, 8);
            }
        }
        wceVar.w(false);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new w41(point, hsqVar, i, HttpConstants.CR);
    }

    public static final void p(int i, rk5 rk5Var, tfg tfgVar, e1i e1iVar, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-474102400);
        int i2 = i | (wceVar.h(e1iVar) ? 4 : 2) | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Iterator<E> it = tfgVar.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((gy) it.next()).c.size();
            }
            boolean z = size == 1;
            cso csoVarM = ut3.M(1, 0.0f, yg8.w(wceVar, R.dimen.space_300));
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            boolean zI = wceVar.i(z) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(context);
            Object objO0 = wceVar.o0();
            if (zI || objO0 == qk5.a) {
                objO0 = new e5p(tfgVar, z, context, b2);
                wceVar.R0(objO0);
            }
            p45.d(o7lVarD, e1iVar, csoVarM, null, null, null, false, null, (Function1) objO0, wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT, 504);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dge(e1iVar, tfgVar, o7lVar, i, (byte) 2);
        }
    }

    public static final void q(String str, boolean z, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2069725547);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            o7lVar2 = l7l.b;
            o7l o7lVarU = rzi.U(o7lVar2);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarU, vy8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            if (str != null && str.length() != 0) {
                wceVar.F0(-1285020150);
                a(str, function1, wceVar, ((i2 >> 6) & SyslogConstants.LOG_ALERT) | (i2 & 14));
                wceVar.w(false);
            } else if (z) {
                wceVar.F0(-1285017466);
                j(function0, wceVar, (i2 >> 6) & 14);
                wceVar.w(false);
            } else {
                wceVar.F0(-1285015436);
                k(wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) str, z, function0, (Object) function1, (Object) o7lVar2, i, (byte) 16);
        }
    }

    public static final void r(c cVar, q3c q3cVar, q5z q5zVar, acb acbVar, vi7 vi7Var, z7b z7bVar, rk5 rk5Var, int i) {
        cVar.getClass();
        q3cVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-841451332);
        int i2 = i | (wceVar.j(cVar) ? 4 : 2) | (wceVar.h(q3cVar) ? 32 : 16) | (wceVar.j(q5zVar) ? 256 : 128) | (wceVar.j(acbVar) ? 2048 : 1024) | (wceVar.j(vi7Var) ? 16384 : 8192) | (wceVar.j(z7bVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            i4o i4oVarA = x5j.a(wceVar);
            ixs ixsVarP = chj.P(i4oVarA != null ? i4oVarA.getOnBackPressedDispatcher() : null, cVar, q3cVar, acbVar, vi7Var, z7bVar, wceVar);
            boolean zH = wceVar.h(ixsVarP);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new r5v(ixsVarP);
                wceVar.R0(objO0);
            }
            isg.b(c4z.a.a(q5zVar), szr.K(-215646852, wceVar, new y3s((r5v) objO0, cVar, (byte) 18)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new usb(cVar, q3cVar, q5zVar, acbVar, vi7Var, z7bVar, i);
        }
    }

    public static final void s(bpy bpyVar, bpy bpyVar2, Function0 function0, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1477240721);
        int i2 = (wceVar.h(bpyVar) ? 4 : 2) | i | (wceVar.h(bpyVar2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1405085787, wceVar, new cyv(bpyVar, bpyVar2, function0)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cyv(bpyVar, bpyVar2, function0, i);
        }
    }

    public static final void t(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1973924090);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(551751611, wceVar, new gsn((byte) 14)), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 15);
        }
    }

    public static final void u(vox voxVar, Function1 function1, Function0 function0, rk5 rk5Var, int i) {
        voxVar.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2068923586);
        int i2 = (wceVar.h(voxVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (voxVar instanceof sox) {
            wceVar.F0(-334284186);
            wceVar.w(false);
        } else if (voxVar instanceof tox) {
            wceVar.F0(-334282209);
            w(function0, wceVar, (i2 >> 6) & 14);
            wceVar.w(false);
        } else {
            if (!(voxVar instanceof uox)) {
                throw yjx.p(wceVar, -334285940, false);
            }
            wceVar.F0(-334276274);
            v((uox) voxVar, function1, function0, null, wceVar, i2 & 1022);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((byte) 19, i, (Object) voxVar, (Object) function0, function1);
        }
    }

    public static final void v(uox uoxVar, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1112363087);
        int i2 = i | (wceVar.h(uoxVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(uoxVar.a, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            ss4 ss4Var = ss4.i;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ekx((byte) 10);
                wceVar.R0(objO1);
            }
            ss4Var.c((Function0) objO1, null, null, szr.K(448091474, wceVar, new zmu(function1, function0, uhlVar)), wceVar, 3078, 6);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) uoxVar, (Object) function1, function0, o7lVar2, i, (byte) 24);
        }
    }

    public static final void w(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-298371324);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.suggest_new_trail_submitted_dialog_title);
            bpy bpyVar2 = new bpy(R.string.suggest_new_trail_submitted_dialog_description);
            bpy bpyVar3 = new bpy(R.string.button_ok);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new eaw(function0, b2);
                wceVar.R0(objO0);
            }
            ss4Var.k(bpyVar, new tb60(bpyVar3, (Function0) objO0), null, bpyVar2, null, null, null, null, wceVar, 0, 244);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i, (byte) 15);
        }
    }

    public static final void x(tfg tfgVar, rk5 rk5Var, int i) {
        Feature featureP;
        Feature featureP2;
        List<ugy> list = tfgVar.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-534981727);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            for (ugy ugyVar : list) {
                arrayList.add(new kotlin.Pair(u2j.R(ugyVar.b), ugyVar.d));
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (true) {
                Feature feature = null;
                if (!it.hasNext()) {
                    ArrayList arrayListS = CollectionsKt.S(arrayList2);
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, tfgVar));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(u2j.R(((ugy) it2.next()).b));
                    }
                    ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                    int i4 = 0;
                    for (Object obj : arrayList3) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            iz4.p();
                            throw null;
                        }
                        LineString lineString = (LineString) obj;
                        if (lineString == null || (featureP = s7j.P(lineString)) == null) {
                            featureP = null;
                        } else {
                            featureP.addNumberProperty("index", Integer.valueOf(i4));
                        }
                        arrayList4.add(featureP);
                        i4 = i5;
                    }
                    ArrayList arrayListS2 = CollectionsKt.S(arrayList4);
                    mx8 mx8Var = zfx.a;
                    long jD = c19.d.d(wceVar);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                    }
                    String str = (String) objO0;
                    boolean zH = wceVar.h(null);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new xje(str);
                        Unit unit = Unit.a;
                        wceVar.R0(objO1);
                    }
                    xje xjeVar = (xje) objO1;
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                    }
                    String str2 = (String) objO2;
                    boolean zH2 = wceVar.h(null);
                    Object objO3 = wceVar.o0();
                    if (zH2 || objO3 == pk5Var) {
                        objO3 = new xje(str2);
                        Unit unit2 = Unit.a;
                        wceVar.R0(objO3);
                    }
                    xje xjeVar2 = (xje) objO3;
                    xjeVar2.j(new lje(new hfj(arrayListS2)));
                    xjeVar.j(new lje(new hfj(arrayListS)));
                    Object objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = rsh.Base.getId();
                        wceVar.R0(objO4);
                    }
                    String str3 = (String) objO4;
                    Object objD = d6e.d(986585308, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new ybi();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    ybi ybiVar = (ybi) objD;
                    ((nqw) ybiVar.r).setValue(new s05(jD));
                    ((nqw) ybiVar.L).setValue(new rl9(1.0d));
                    ((nqw) ybiVar.X).setValue(new rl9(8.0d));
                    wbi wbiVar = wbi.d;
                    ybiVar.c(wbiVar);
                    t9i t9iVar = t9i.d;
                    ybiVar.b(t9iVar);
                    Unit unit3 = Unit.a;
                    yqk.l(xjeVar2, str3, ybiVar, wceVar, 56);
                    wceVar.w(false);
                    Object objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = rsh.Segments.getId();
                        wceVar.R0(objO5);
                    }
                    String str4 = (String) objO5;
                    Object objD2 = d6e.d(986585308, -492369756, wceVar);
                    if (objD2 == pk5Var) {
                        objD2 = new ybi();
                        wceVar.R0(objD2);
                    }
                    wceVar.w(false);
                    ybi ybiVar2 = (ybi) objD2;
                    b5c[] b5cVarArr = {new b5c("line_color")};
                    y4c y4cVar = new y4c("get");
                    y4cVar.a(b5cVarArr[0]);
                    ((nqw) ybiVar2.r).setValue(new s05((Value) y4cVar.c()));
                    ((nqw) ybiVar2.L).setValue(new rl9(1.0d));
                    ((nqw) ybiVar2.X).setValue(new rl9(4.0d));
                    ybiVar2.c(wbiVar);
                    ybiVar2.b(t9iVar);
                    yqk.l(xjeVar, str4, ybiVar2, wceVar, 56);
                    wceVar.w(false);
                    f9j.o(xjeVar, fuq.Default, null, wceVar, 48, 4);
                    break;
                }
                Object next = it.next();
                int i6 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                kotlin.Pair pair = (kotlin.Pair) next;
                LineString lineString2 = (LineString) pair.b;
                String str5 = (String) pair.c;
                if (lineString2 != null && (featureP2 = s7j.P(lineString2)) != null) {
                    featureP2.addNumberProperty("index", Integer.valueOf(i3));
                    str5.getClass();
                    featureP2.addStringProperty("line_color", str5);
                    feature = featureP2;
                }
                arrayList2.add(feature);
                i3 = i6;
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i, (byte) 16);
        }
    }

    public static final void y(final apy apyVar, final lzq lzqVar, final or4 or4Var, o7l o7lVar, final float f, float f2, rk5 rk5Var, final int i, final int i2) {
        float f3;
        float f4;
        int i3;
        final o7l o7lVar2;
        final float f5;
        lzqVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(777441017);
        int i4 = (wceVar.h(apyVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= wceVar.h(lzqVar) ? 32 : 16;
        }
        int i5 = i4 | (wceVar.h(or4Var) ? 256 : 128) | 3072;
        if ((i & 24576) == 0) {
            f3 = f;
            i5 |= wceVar.e(f3) ? 16384 : 8192;
        } else {
            f3 = f;
        }
        int i6 = i2 & 32;
        if (i6 != 0) {
            i3 = i5 | 196608;
            f4 = f2;
        } else {
            f4 = f2;
            i3 = i5 | (wceVar.e(f4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            f5 = i6 != 0 ? 0.0f : f4;
            ozq ozqVar = (ozq) wceVar.n(l1z.a);
            float fFloatValue = ((Number) ut3.c0(ozqVar.b(lzqVar, ozqVar.a(lzqVar, Float.valueOf(f5), kzq.Apply)), Float.valueOf(f5), null, wceVar, (i3 >> 12) & SyslogConstants.LOG_ALERT, 2).getValue()).floatValue();
            boolean zJ = wceVar.j(ozqVar) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new k3z(ozqVar, lzqVar, b2);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            syi.o(apyVar, fFloatValue, or4Var, f3, (Function1) objO0, l7lVar, wceVar, ((i3 >> 3) & 7168) | (i3 & 910) | 196608, 0);
            wceVar = wceVar;
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            f5 = f4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: l3z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    p2j.y(apyVar, lzqVar, or4Var, o7lVar2, f, f5, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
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
    public static final void z(apy apyVar, lzq lzqVar, fih fihVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        lzqVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1569274018);
        int i2 = i | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            ozq ozqVar = (ozq) wceVar.n(l1z.a);
            uhl uhlVarC0 = ut3.c0(ozqVar.b(lzqVar, ozqVar.a(lzqVar, "", kzq.Apply)), "", null, wceVar, 48, 2);
            vlf vlfVar = vlf.v;
            String str = (String) uhlVarC0.getValue();
            boolean zJ = wceVar.j(ozqVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new qks(function1, ozqVar, lzqVar, (byte) 29);
                wceVar.R0(objO0);
            }
            vlfVar.M(o7lVar, str, apyVar, null, null, null, false, null, fihVar, null, null, (Function1) objO0, null, null, wceVar, ((i2 << 6) & 896) | ((i2 >> 12) & 14) | 100663296, 0, 14072);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx((Object) apyVar, (Object) lzqVar, (Object) fihVar, function1, (Object) o7lVar, i, (byte) 4);
        }
    }

    public String H(Context context) {
        context.getClass();
        if (this instanceof kdr) {
            return ((kdr) this).c;
        }
        if (!(this instanceof jdr)) {
            k530.a();
            return null;
        }
        Resources resources = context.getResources();
        resources.getClass();
        jdr jdrVar = (jdr) this;
        return bb20.K(resources, jdrVar.c, jdrVar.d, jdrVar.e);
    }
}
