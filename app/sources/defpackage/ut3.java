package defpackage;

import android.app.Activity;
import android.app.Service;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.manager.AuthenticationManager$UserData;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonEncodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ut3 implements xh8, zk5 {
    public static final d83 a = new d83();
    public static final Object b = new Object();

    /* JADX WARN: Code duplicated, block: B:35:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x0114  */
    /* JADX WARN: Code duplicated, block: B:42:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object A0(Context context, nlj nljVar, String str, String str2, String str3, String str4, yk6 yk6Var) {
        pxs pxsVar;
        String str5;
        String str6;
        String str7;
        Context context2;
        Context context3;
        Object objK0;
        String str8;
        elj eljVar;
        String str9;
        Object objK1;
        if (yk6Var instanceof pxs) {
            pxsVar = (pxs) yk6Var;
            int i = pxsVar.m;
            if ((i & Level.ALL_INT) != 0) {
                pxsVar.m = i - Level.ALL_INT;
            } else {
                pxsVar = new pxs(yk6Var);
            }
        } else {
            pxsVar = new pxs(yk6Var);
        }
        Object objO = pxsVar.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pxsVar.m;
        byte b2 = 1;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objO);
            jmj jmjVarB0 = B0(context, nljVar, str4);
            pxsVar.h = context;
            str5 = str;
            pxsVar.i = str5;
            pxsVar.j = str2;
            str6 = str3;
            pxsVar.k = str6;
            pxsVar.m = 1;
            d74 d74Var = new d74(1, ozg.b(pxsVar));
            d74Var.q();
            jmjVarB0.b(new oxs(d74Var, (byte) 0));
            jmjVarB0.a(new oxs(d74Var, b2));
            objO = d74Var.o();
            if (objO != vo6Var) {
                str7 = str2;
                context2 = context;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            String str10 = (String) pxsVar.k;
            String str11 = pxsVar.j;
            String str12 = pxsVar.i;
            context2 = (Context) pxsVar.h;
            hzg.W(objO);
            str6 = str10;
            str7 = str11;
            str5 = str12;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                elj eljVar2 = (elj) pxsVar.h;
                hzg.W(objO);
                return eljVar2;
            }
            eljVar = (elj) pxsVar.k;
            str9 = pxsVar.j;
            str8 = pxsVar.i;
            context3 = (Context) pxsVar.h;
            hzg.W(objO);
        }
        pxsVar.h = eljVar;
        pxsVar.i = null;
        pxsVar.j = null;
        pxsVar.k = null;
        pxsVar.m = 3;
        if (eljVar.f.isEmpty()) {
            objK1 = Unit.a;
        } else {
            pi9 pi9Var = pi9.a;
            String str13 = str8;
            Context context4 = context3;
            objK1 = ln1.K0(yn8.b, new zx5(eljVar, context4, str13, str9, null, (byte) 20), pxsVar);
            if (objK1 != vo6Var) {
                objK1 = Unit.a;
            }
        }
        if (objK1 != vo6Var) {
            return vo6Var;
        }
        return eljVar;
        elj eljVar3 = (elj) objO;
        pxsVar.h = context2;
        pxsVar.i = str7;
        pxsVar.j = str6;
        pxsVar.k = eljVar3;
        pxsVar.m = 2;
        if (eljVar3.d.isEmpty()) {
            objK0 = Unit.a;
            context3 = context2;
        } else {
            pi9 pi9Var2 = pi9.a;
            Context context5 = context2;
            context3 = context5;
            objK0 = ln1.K0(yn8.b, new n4l(eljVar3, context5, str5, continuation, (byte) 21), pxsVar);
            if (objK0 != vo6Var) {
                objK0 = Unit.a;
            }
        }
        if (objK0 != vo6Var) {
            str8 = str7;
            eljVar = eljVar3;
            str9 = str6;
            pxsVar.h = eljVar;
            pxsVar.i = null;
            pxsVar.j = null;
            pxsVar.k = null;
            pxsVar.m = 3;
            if (eljVar.f.isEmpty()) {
                objK1 = Unit.a;
            } else {
                pi9 pi9Var3 = pi9.a;
                String str14 = str8;
                Context context6 = context3;
                objK1 = ln1.K0(yn8.b, new zx5(eljVar, context6, str14, str9, null, (byte) 20), pxsVar);
                if (objK1 != vo6Var) {
                    objK1 = Unit.a;
                }
            }
            if (objK1 != vo6Var) {
                return eljVar;
            }
        }
        return vo6Var;
    }

    public static final jmj B0(Context context, nlj nljVar, String str) {
        if (!(nljVar instanceof nlj)) {
            k530.a();
            return null;
        }
        if (!Intrinsics.f(str, "__LottieInternalDefaultCacheKey__")) {
            return jlj.f(context, nljVar.a, str);
        }
        int i = nljVar.a;
        return jlj.f(context, i, jlj.l(i, context));
    }

    public static final CharSequence C0(int i, CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                String str2 = i3 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length = charSequence.length();
                if (i3 > length) {
                    i3 = length;
                }
                sb.append(charSequence.subSequence(i2, i3).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final String D0(String str, Number number) {
        StringBuilder sb = new StringBuilder("Unexpected special floating-point value ");
        sb.append(number);
        return u.p(sb, str != null ? d6e.B(" with key ", str, ". ") : ". ", "By default, non-finite floating point values are prohibited because they do not conform JSON specification.");
    }

    public static final o7l E0(o7l o7lVar, aso asoVar) {
        return o7lVar.d(new bso(asoVar, new vz(asoVar, (byte) 20)));
    }

    public static final o7l F0(o7l o7lVar, final float f) {
        return o7lVar.d(new wro(f, f, f, f, new Function1() { // from class: yro
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                log logVar = (log) obj;
                logVar.c("padding");
                logVar.d(new fp9(f));
                return Unit.a;
            }
        }));
    }

    public static final o7l G0(o7l o7lVar, float f, float f2) {
        return o7lVar.d(new wro(f, f2, f, f2, new b2o(f, f2, (byte) 1)));
    }

    public static final void H(p72 p72Var, final String str, final o7l o7lVar, final Function1 function1, final Function1 function2, final zy zyVar, final zh6 zh6Var, final int i, rk5 rk5Var, final int i2, final int i3) {
        final p72 p72Var2;
        int i4;
        Function1 function3;
        int i5;
        int i6;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-421592773);
        if ((i2 & 14) == 0) {
            p72Var2 = p72Var;
            i4 = (wceVar.h(p72Var2) ? 4 : 2) | i2;
        } else {
            p72Var2 = p72Var;
            i4 = i2;
        }
        if ((i2 & SyslogConstants.LOG_ALERT) == 0) {
            i4 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            function3 = function1;
            i4 |= wceVar.j(function3) ? 2048 : 1024;
        } else {
            function3 = function1;
        }
        if ((i2 & 57344) == 0) {
            i4 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if ((i2 & 458752) == 0) {
            i4 |= wceVar.h(zyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i2 & 3670016) == 0) {
            i4 |= wceVar.h(zh6Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 29360128) == 0) {
            i4 |= wceVar.e(1.0f) ? 8388608 : 4194304;
        }
        if ((234881024 & i2) == 0) {
            i4 |= wceVar.h(null) ? 67108864 : 33554432;
        }
        if ((1879048192 & i2) == 0) {
            i5 = i;
            i4 |= wceVar.f(i5) ? 536870912 : 268435456;
        } else {
            i5 = i;
        }
        int i7 = i4;
        if ((i3 & 14) == 0) {
            i6 = i3 | (wceVar.i(true) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i7 & 1533916891) == 306783378 && (i6 & 11) == 2 && wceVar.W()) {
            wceVar.w0();
        } else {
            rcg rcgVarB = kb20.b(p72Var2.b(), zh6Var, wceVar);
            int i8 = i7 >> 6;
            int i9 = i8 & 57344;
            n72 n72VarN = e78.N(rcgVarB, p72Var2.a(), function3, function2, zh6Var, i5, p72Var2.c(), wceVar, 0);
            wceVar = wceVar;
            rhw rhwVar = rcgVarB.w;
            J(rhwVar instanceof i96 ? o7lVar.d((o7l) rhwVar) : o7lVar, n72VarN, str, zyVar, zh6Var, wceVar, ((i7 << 3) & 896) | (i8 & 7168) | i9 | (i8 & 458752) | (i8 & 3670016) | ((i6 << 21) & 29360128));
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: f72
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ut3.H(p72Var2, str, o7lVar, function1, function2, zyVar, zh6Var, i, (rk5) obj, p45.i0(i2 | 1), p45.i0(i3));
                    return Unit.a;
                }
            };
        }
    }

    public static o7l H0(o7l o7lVar, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return G0(o7lVar, f, f2);
    }

    public static sm3 I(int i, im3 im3Var, jhb jhbVar, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            im3Var = im3.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            jhbVar = null;
        }
        if (i == -2) {
            if (im3Var != im3.SUSPEND) {
                return new iu5(1, im3Var, jhbVar);
            }
            ch4.i0.getClass();
            return new sm3(bh4.b, jhbVar);
        }
        if (i == -1) {
            if (im3Var == im3.SUSPEND) {
                return new iu5(1, im3.DROP_OLDEST, jhbVar);
            }
            k530.l("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return im3Var == im3.SUSPEND ? new sm3(0, jhbVar) : new iu5(1, im3Var, jhbVar);
        }
        if (i != Integer.MAX_VALUE) {
            return im3Var == im3.SUSPEND ? new sm3(i, jhbVar) : new iu5(i, im3Var, jhbVar);
        }
        return new sm3(Integer.MAX_VALUE, jhbVar);
    }

    public static final o7l I0(o7l o7lVar, final float f, final float f2, final float f3, final float f4) {
        return o7lVar.d(new wro(f, f2, f3, f4, new Function1() { // from class: xro
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                log logVar = (log) obj;
                logVar.c("padding");
                logVar.b().c(new fp9(f), "start");
                logVar.b().c(new fp9(f2), "top");
                logVar.b().c(new fp9(f3), "end");
                logVar.b().c(new fp9(f4), "bottom");
                return Unit.a;
            }
        }));
    }

    public static final void J(o7l o7lVar, n72 n72Var, String str, zy zyVar, zh6 zh6Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(777774312);
        if ((i & 14) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & SyslogConstants.LOG_ALERT) == 0) {
            i2 |= wceVar.h(n72Var) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= wceVar.h(str) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= wceVar.h(zyVar) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= wceVar.h(zh6Var) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= wceVar.e(1.0f) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((3670016 & i) == 0) {
            i2 |= wceVar.h(null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= wceVar.i(true) ? 8388608 : 4194304;
        }
        if ((i2 & 23967451) == 4793490 && wceVar.W()) {
            wceVar.w0();
        } else {
            b2s b2sVar = kb20.b;
            byte b2 = 0;
            o7l o7lVarD = hzg.j(str != null ? yhv.c(o7lVar, false, new agy(str, (byte) 18)) : o7lVar).d(new ph6(n72Var, zyVar, zh6Var, 1.0f));
            xx xxVar = xx.g;
            wceVar.G0(544976794);
            int iQ0 = al6.q0(wceVar);
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            q2q q2qVarP = wceVar.P();
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.G0(1405779621);
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(new g72(vuhVar, b2));
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, xxVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wa1 wa1Var = ik5.j;
            if (wceVar.U() || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            }
            wceVar.z();
            wceVar.D();
            wceVar.D();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(o7lVar, (Object) n72Var, (Object) str, (Object) zyVar, (Object) zh6Var, i, (byte) 6);
        }
    }

    public static o7l J0(o7l o7lVar, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return I0(o7lVar, f, f2, f3, f4);
    }

    public static final JsonEncodingException K(String str, Number number) {
        return new JsonEncodingException(D0(str, number), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", null, 10);
    }

    public static izq K0(String str, vn2 vn2Var, int i) {
        if ((i & 2) != 0) {
            vn2Var = null;
        }
        j0b j0bVar = new j0b((byte) 25);
        pi9 pi9Var = pi9.a;
        mj6 mj6VarJ = al6.J(yn8.b.plus(ln1.f()));
        str.getClass();
        return new izq(str, vn2Var, j0bVar, mj6VarJ);
    }

    public static final JsonEncodingException L(emv emvVar) {
        emvVar.getClass();
        String str = "Value of type '" + emvVar.i() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + emvVar.b() + CoreConstants.SINGLE_QUOTE_CHAR;
        emvVar.i();
        return new JsonEncodingException(str, "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.", null, 8);
    }

    public static final Object L0(Object obj) {
        if (obj instanceof gf5) {
            ect ectVar = gct.c;
            return hzg.p(((gf5) obj).a);
        }
        ect ectVar2 = gct.c;
        return obj;
    }

    public static cso M(int i, float f, float f2) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new cso(f, f2, f, f2);
    }

    public static final mlj M0(nlj nljVar, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(-1248473602);
        qxs qxsVar = new qxs(3, null, (byte) 0);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        wceVar.G0(1388713953);
        boolean zH = wceVar.h(nljVar);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            objO0 = b.d(new mlj(), vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        wceVar.D();
        wceVar.G0(1388714244);
        boolean zH2 = wceVar.h(nljVar) | wceVar.h("__LottieInternalDefaultCacheKey__");
        Object objO1 = wceVar.o0();
        if (zH2 || objO1 == pk5Var) {
            objO1 = B0(context, nljVar, "__LottieInternalDefaultCacheKey__");
            wceVar.R0(objO1);
        }
        wceVar.D();
        isg.m(nljVar, "__LottieInternalDefaultCacheKey__", new rxs(qxsVar, context, nljVar, uhlVar, null), wceVar);
        mlj mljVar = (mlj) uhlVar.getValue();
        wceVar.D();
        return mljVar;
    }

    public static cso N(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return new cso(f, f2, f3, f4);
    }

    public static final cgu N0(Function0 function0) {
        return new cgu(new zz0((Object) function0, (Continuation) null, (byte) 22));
    }

    /* JADX WARN: Failed to calculate best type for var: r0v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v16 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v17 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v22 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v25 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r17v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v10 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r17v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r17v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v14 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r17v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r22v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v1 ??, new type: wce
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r58v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r58v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r59v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r59v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v19 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v11 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r58v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r58v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to set immutable type for var: r59v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r59v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void O(defpackage.o7l r42, defpackage.h0p r43, defpackage.aso r44, defpackage.lbo r45, defpackage.hpw r46, boolean r47, defpackage.t51 r48, int r49, float r50, defpackage.iwo r51, defpackage.nvm r52, kotlin.jvm.functions.Function1 r53, defpackage.ja3 r54, defpackage.gjk r55, defpackage.gh5 r56, defpackage.rk5 r57, int r58, int r59) {
        /*
            Method dump skipped, instruction units count: 1360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut3.O(o7l, h0p, aso, lbo, hpw, boolean, t51, int, float, iwo, nvm, kotlin.jvm.functions.Function1, ja3, gjk, gh5, rk5, int, int):void");
    }

    public static void O0(int i, e83 e83Var, w86 w86Var, boolean z) {
        float f = w86Var.f0;
        j76 j76Var = w86Var.J;
        int iD = j76Var.f.d();
        j76 j76Var2 = w86Var.L;
        int iD2 = j76Var2.f.d();
        int iE = j76Var.e() + iD;
        int iE2 = iD2 - j76Var2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iS = w86Var.s();
        int i2 = (iD2 - iD) - iS;
        if (iD > iD2) {
            i2 = (iD - iD2) - iS;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + iD;
        int i4 = i3 + iS;
        if (iD > iD2) {
            i4 = i3 - iS;
        }
        w86Var.M(i3, i4);
        v0(i + 1, e83Var, w86Var, z);
    }

    public static final i5r P(String str, e5r e5rVar) {
        if (StringsKt.T(str)) {
            k530.l("Blank serial names are prohibited");
            return null;
        }
        m5r.a(str);
        return new i5r(str, e5rVar);
    }

    public static void P0(int i, w86 w86Var, e83 e83Var, w86 w86Var2, boolean z) {
        float f = w86Var2.f0;
        j76 j76Var = w86Var2.J;
        int iE = j76Var.e() + j76Var.f.d();
        j76 j76Var2 = w86Var2.L;
        int iD = j76Var2.f.d() - j76Var2.e();
        if (iD >= iE) {
            int iS = w86Var2.s();
            if (w86Var2.i0 != 8) {
                int i2 = w86Var2.s;
                if (i2 == 2) {
                    iS = (int) (w86Var2.f0 * 0.5f * (w86Var instanceof x86 ? w86Var.s() : w86Var.V.s()));
                } else if (i2 == 0) {
                    iS = iD - iE;
                }
                iS = Math.max(w86Var2.v, iS);
                int i3 = w86Var2.w;
                if (i3 > 0) {
                    iS = Math.min(i3, iS);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iS)) + 0.5f));
            w86Var2.M(i4, iS + i4);
            v0(i + 1, e83Var, w86Var2, z);
        }
    }

    public static final ra30 Q(String str, emv emvVar) {
        emvVar.getClass();
        if (StringsKt.T(str)) {
            k530.l("Blank serial names are prohibited");
            return null;
        }
        if (!str.equals(emvVar.i())) {
            if (emvVar.b() instanceof e5r) {
                m5r.a(str);
            }
            return new ra30(str, emvVar);
        }
        StringBuilder sbU = u.u("The name of the wrapped descriptor (", str, ") cannot be the same as the name of the original descriptor (");
        sbU.append(emvVar.i());
        sbU.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        throw new IllegalArgumentException(sbU.toString().toString());
    }

    public static void Q0(int i, e83 e83Var, w86 w86Var) {
        float f = w86Var.g0;
        j76 j76Var = w86Var.K;
        int iD = j76Var.f.d();
        j76 j76Var2 = w86Var.M;
        int iD2 = j76Var2.f.d();
        int iE = j76Var.e() + iD;
        int iE2 = iD2 - j76Var2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iM = w86Var.m();
        int i2 = (iD2 - iD) - iM;
        if (iD > iD2) {
            i2 = (iD - iD2) - iM;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = iD + i3;
        int i5 = i4 + iM;
        if (iD > iD2) {
            i4 = iD - i3;
            i5 = i4 - iM;
        }
        w86Var.N(i4, i5);
        U0(i + 1, e83Var, w86Var);
    }

    public static o7l R(o7l o7lVar, j210 j210Var, int i) {
        u2d u2dVarB0 = j210Var;
        if ((i & 1) != 0) {
            Map map = hp20.a;
            u2dVarB0 = uq50.b0(400.0f, 1, new uug(4294967297L));
        }
        return hzg.j(o7lVar).d(new ghw(u2dVarB0));
    }

    public static void R0(int i, w86 w86Var, e83 e83Var, w86 w86Var2) {
        float f = w86Var2.g0;
        j76 j76Var = w86Var2.K;
        int iE = j76Var.e() + j76Var.f.d();
        j76 j76Var2 = w86Var2.M;
        int iD = j76Var2.f.d() - j76Var2.e();
        if (iD >= iE) {
            int iM = w86Var2.m();
            if (w86Var2.i0 != 8) {
                int i2 = w86Var2.t;
                if (i2 == 2) {
                    iM = (int) (f * 0.5f * (w86Var instanceof x86 ? w86Var.m() : w86Var.V.m()));
                } else if (i2 == 0) {
                    iM = iD - iE;
                }
                iM = Math.max(w86Var2.y, iM);
                int i3 = w86Var2.z;
                if (i3 > 0) {
                    iM = Math.min(i3, iM);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iM)) + 0.5f));
            w86Var2.N(i4, iM + i4);
            U0(i + 1, e83Var, w86Var2);
        }
    }

    public static void S0(xm8 xm8Var) {
        synchronized (xm8Var.r) {
            try {
                xm8Var.e = null;
                if (xm8Var.s) {
                    Object obj = new Object();
                    synchronized (obj) {
                        obj.notifyAll();
                        Unit unit = Unit.a;
                    }
                    return;
                }
                byte b2 = 1;
                xm8Var.s = true;
                e0a e0aVar = xm8Var.m;
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) e0aVar.c;
                z1 z1Var = new z1((wm8) e0aVar.d, (byte) 12);
                long j = e0aVar.b;
                e0aVar.e = scheduledExecutorService.scheduleAtFixedRate(z1Var, j, j, TimeUnit.MILLISECONDS);
                Unit unit2 = Unit.a;
                xm8Var.d.submit(new rm8(xm8Var, b2)).getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final gmv T(String str, emv[] emvVarArr, Function1 function1) {
        if (StringsKt.T(str)) {
            k530.l("Blank serial names are prohibited");
            return null;
        }
        rn4 rn4Var = new rn4(str);
        function1.invoke(rn4Var);
        return new gmv(str, aex.u, rn4Var.c.size(), w52.X(emvVarArr), rn4Var);
    }

    public static final vf3 T0(l8i l8iVar, mgl mglVar) {
        l8iVar.getClass();
        return new vf3(nh60.w(l8iVar, mglVar), (byte) 5);
    }

    public static gmv U(String str, emv[] emvVarArr) {
        if (StringsKt.T(str)) {
            k530.l("Blank serial names are prohibited");
            return null;
        }
        rn4 rn4Var = new rn4(str);
        Unit unit = Unit.a;
        return new gmv(str, aex.u, rn4Var.c.size(), w52.X(emvVarArr), rn4Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    public static void U0(int i, e83 e83Var, w86 w86Var) {
        boolean z;
        j76 j76Var;
        j76 j76Var2;
        float f;
        j76 j76Var3;
        j76 j76Var4;
        if (w86Var.o) {
            return;
        }
        if (!(w86Var instanceof x86) && w86Var.B() && a0(w86Var)) {
            x86.c0(w86Var, e83Var, new d83());
        }
        j76 j76VarK = w86Var.k(i76.TOP);
        j76 j76VarK2 = w86Var.k(i76.BOTTOM);
        int iD = j76VarK.d();
        int iD2 = j76VarK2.d();
        HashSet<j76> hashSet = j76VarK.a;
        char c = 1;
        if (hashSet != null && j76VarK.c) {
            for (j76 j76Var5 : hashSet) {
                w86 w86Var2 = j76Var5.d;
                int i2 = i + 1;
                boolean zA0 = a0(w86Var2);
                j76 j76Var6 = w86Var2.K;
                j76 j76Var7 = w86Var2.M;
                if (w86Var2.B() && zA0) {
                    f = 0.0f;
                    x86.c0(w86Var2, e83Var, new d83());
                } else {
                    f = 0.0f;
                }
                char c2 = ((j76Var5 == j76Var6 && (j76Var4 = j76Var7.f) != null && j76Var4.c) || (j76Var5 == j76Var7 && (j76Var3 = j76Var6.f) != null && j76Var3.c)) ? c : (char) 0;
                v86 v86Var = w86Var2.U[c];
                char c3 = c;
                v86 v86Var2 = v86.MATCH_CONSTRAINT;
                if (v86Var != v86Var2 || zA0) {
                    if (!w86Var2.B()) {
                        if (j76Var5 == j76Var6 && j76Var7.f == null) {
                            int iE = j76Var6.e() + iD;
                            w86Var2.N(iE, w86Var2.m() + iE);
                            U0(i2, e83Var, w86Var2);
                        } else if (j76Var5 == j76Var7 && j76Var6.f == null) {
                            int iE2 = iD - j76Var7.e();
                            w86Var2.N(iE2 - w86Var2.m(), iE2);
                            U0(i2, e83Var, w86Var2);
                        } else if (c2 != 0 && !w86Var2.A()) {
                            Q0(i2, e83Var, w86Var2);
                        }
                    }
                } else if (v86Var == v86Var2 && w86Var2.z >= 0 && w86Var2.y >= 0 && ((w86Var2.i0 == 8 || (w86Var2.t == 0 && w86Var2.Y == f)) && !w86Var2.A() && !w86Var2.G && c2 != 0 && !w86Var2.A())) {
                    R0(i2, w86Var, e83Var, w86Var2);
                }
                c = c3;
            }
        }
        ?? r17 = c;
        if (w86Var instanceof ldf) {
            return;
        }
        HashSet<j76> hashSet2 = j76VarK2.a;
        if (hashSet2 != null && j76VarK2.c) {
            for (j76 j76Var8 : hashSet2) {
                w86 w86Var3 = j76Var8.d;
                int i3 = i + 1;
                boolean zA1 = a0(w86Var3);
                j76 j76Var9 = w86Var3.K;
                j76 j76Var10 = w86Var3.M;
                if (w86Var3.B() && zA1) {
                    x86.c0(w86Var3, e83Var, new d83());
                }
                ?? r11 = ((j76Var8 == j76Var9 && (j76Var2 = j76Var10.f) != null && j76Var2.c) || (j76Var8 == j76Var10 && (j76Var = j76Var9.f) != null && j76Var.c)) ? r17 == true ? 1 : 0 : 0;
                v86 v86Var3 = w86Var3.U[r17 == true ? 1 : 0];
                v86 v86Var4 = v86.MATCH_CONSTRAINT;
                if (v86Var3 != v86Var4 || zA1) {
                    if (!w86Var3.B()) {
                        if (j76Var8 == j76Var9 && j76Var10.f == null) {
                            int iE3 = j76Var9.e() + iD2;
                            w86Var3.N(iE3, w86Var3.m() + iE3);
                            U0(i3, e83Var, w86Var3);
                        } else if (j76Var8 == j76Var10 && j76Var9.f == null) {
                            int iE4 = iD2 - j76Var10.e();
                            w86Var3.N(iE4 - w86Var3.m(), iE4);
                            U0(i3, e83Var, w86Var3);
                        } else if (r11 != 0 && !w86Var3.A()) {
                            Q0(i3, e83Var, w86Var3);
                        }
                    }
                } else if (v86Var3 == v86Var4 && w86Var3.z >= 0 && w86Var3.y >= 0 && (w86Var3.i0 == 8 || (w86Var3.t == 0 && w86Var3.Y == 0.0f))) {
                    if (!w86Var3.A() && !w86Var3.G && r11 != 0 && !w86Var3.A()) {
                        R0(i3, w86Var, e83Var, w86Var3);
                    }
                }
            }
        }
        j76 j76VarK3 = w86Var.k(i76.BASELINE);
        if (j76VarK3.a != null && j76VarK3.c) {
            int iD3 = j76VarK3.d();
            for (j76 j76Var11 : j76VarK3.a) {
                w86 w86Var4 = j76Var11.d;
                int i4 = i + 1;
                boolean zA2 = a0(w86Var4);
                j76 j76Var12 = w86Var4.N;
                if (w86Var4.B() && zA2) {
                    x86.c0(w86Var4, e83Var, new d83());
                }
                if (w86Var4.U[r17 == true ? 1 : 0] != v86.MATCH_CONSTRAINT || zA2) {
                    if (!w86Var4.B()) {
                        if (j76Var11 == j76Var12) {
                            int iE5 = j76Var11.e() + iD3;
                            if (w86Var4.F) {
                                int i5 = iE5 - w86Var4.c0;
                                int i6 = w86Var4.X + i5;
                                w86Var4.b0 = i5;
                                w86Var4.K.l(i5);
                                w86Var4.M.l(i6);
                                j76Var12.l(iE5);
                                z = r17 == true ? 1 : 0;
                                w86Var4.m = z;
                            } else {
                                z = r17 == true ? 1 : 0;
                            }
                            U0(i4, e83Var, w86Var4);
                        }
                        r17 = z;
                    }
                }
                z = r17 == true ? 1 : 0;
                r17 = z;
            }
        }
        w86Var.o = r17;
    }

    public static final gmv V(String str, al6 al6Var, emv[] emvVarArr, Function1 function1) {
        if (StringsKt.T(str)) {
            k530.l("Blank serial names are prohibited");
            return null;
        }
        if (al6Var.equals(aex.u)) {
            k530.l("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        rn4 rn4Var = new rn4(str);
        function1.invoke(rn4Var);
        return new gmv(str, al6Var, rn4Var.c.size(), w52.X(emvVarArr), rn4Var);
    }

    public static final o7l V0(o7l o7lVar, czg czgVar) {
        return o7lVar.d(new ezg(czgVar));
    }

    public static gmv W(String str, al6 al6Var, emv[] emvVarArr) {
        if (StringsKt.T(str)) {
            k530.l("Blank serial names are prohibited");
            return null;
        }
        if (al6Var.equals(aex.u)) {
            k530.l("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        rn4 rn4Var = new rn4(str);
        Unit unit = Unit.a;
        return new gmv(str, al6Var, rn4Var.c.size(), w52.X(emvVarArr), rn4Var);
    }

    public static final Bundle X(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.b;
            Object obj = pair.c;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        wg3.p("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, 34);
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    wg3.p("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, 34);
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final float Y(aso asoVar, huh huhVar) {
        return huhVar == huh.Ltr ? asoVar.c(huhVar) : asoVar.b(huhVar);
    }

    public static final float Z(aso asoVar, huh huhVar) {
        return huhVar == huh.Ltr ? asoVar.b(huhVar) : asoVar.c(huhVar);
    }

    public static boolean a0(w86 w86Var) {
        v86 v86Var;
        v86 v86Var2;
        v86[] v86VarArr = w86Var.U;
        v86 v86Var3 = v86VarArr[0];
        v86 v86Var4 = v86VarArr[1];
        w86 w86Var2 = w86Var.V;
        x86 x86Var = w86Var2 != null ? (x86) w86Var2 : null;
        if (x86Var != null) {
            v86 v86Var5 = x86Var.U[0];
            v86 v86Var6 = v86.FIXED;
        }
        if (x86Var != null) {
            v86 v86Var7 = x86Var.U[1];
            v86 v86Var8 = v86.FIXED;
        }
        v86 v86Var9 = v86.FIXED;
        boolean z = v86Var3 == v86Var9 || w86Var.C() || v86Var3 == v86.WRAP_CONTENT || (v86Var3 == (v86Var2 = v86.MATCH_CONSTRAINT) && w86Var.s == 0 && w86Var.Y == 0.0f && w86Var.v(0)) || (v86Var3 == v86Var2 && w86Var.s == 1 && w86Var.w(0, w86Var.s()));
        boolean z2 = v86Var4 == v86Var9 || w86Var.D() || v86Var4 == v86.WRAP_CONTENT || (v86Var4 == (v86Var = v86.MATCH_CONSTRAINT) && w86Var.t == 0 && w86Var.Y == 0.0f && w86Var.v(1)) || (v86Var4 == v86Var && w86Var.t == 1 && w86Var.w(1, w86Var.m()));
        return (w86Var.Y > 0.0f && (z || z2)) || (z && z2);
    }

    public static void b0(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                k530.j(fbu.f(i2, "at index "));
                return;
            }
        }
    }

    public static final uhl c0(ycd ycdVar, Object obj, CoroutineContext coroutineContext, rk5 rk5Var, int i, int i2) {
        byte b2 = 2;
        if ((i2 & 2) != 0) {
            coroutineContext = h.b;
        }
        wce wceVar = (wce) rk5Var;
        boolean zJ = wceVar.j(coroutineContext) | wceVar.j(ycdVar);
        Object objO0 = wceVar.o0();
        Continuation continuation = null;
        pk5 pk5Var = qk5.a;
        if (zJ || objO0 == pk5Var) {
            objO0 = new ik2(coroutineContext, ycdVar, continuation, (byte) 3);
            wceVar.R0(objO0);
        }
        Function2 function2 = (Function2) objO0;
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = b.d(obj, vlf.t);
            wceVar.R0(objO1);
        }
        uhl uhlVar = (uhl) objO1;
        boolean zJ2 = wceVar.j(function2);
        Object objO2 = wceVar.o0();
        if (zJ2 || objO2 == pk5Var) {
            objO2 = new qqw(function2, uhlVar, continuation, b2);
            wceVar.R0(objO2);
        }
        isg.m(ycdVar, coroutineContext, (Function2) objO2, wceVar);
        return uhlVar;
    }

    public static final uhl d0(c6x c6xVar, rk5 rk5Var, int i) {
        return c0(c6xVar, c6xVar.getValue(), h.b, rk5Var, (i & 14) | ((i << 3) & 896), 0);
    }

    public static final t23 e0(ycd ycdVar, ycd ycdVar2, ycd ycdVar3, ycd ycdVar4, ycd ycdVar5, d4e d4eVar) {
        return new t23(new ycd[]{ycdVar, ycdVar2, ycdVar3, ycdVar4, ycdVar5}, d4eVar, (byte) 6);
    }

    public static final t23 f0(ycd ycdVar, ycd ycdVar2, ycd ycdVar3, ycd ycdVar4, c4e c4eVar) {
        return new t23(new ycd[]{ycdVar, ycdVar2, ycdVar3, ycdVar4}, c4eVar, (byte) 5);
    }

    public static final t23 g0(ycd ycdVar, ycd ycdVar2, ycd ycdVar3, a4e a4eVar) {
        return new t23(new ycd[]{ycdVar, ycdVar2, ycdVar3}, a4eVar, (byte) 4);
    }

    public static final Object h0(yvw yvwVar, int i) {
        Object obj;
        yvwVar.getClass();
        int iM = ln1.m(yvwVar.e, i, yvwVar.c);
        if (iM < 0 || (obj = yvwVar.d[iM]) == b) {
            return null;
        }
        return obj;
    }

    public static ct10 i0(AuthenticationManager$UserData authenticationManager$UserData) {
        ct10 ct10VarN = ct10.N();
        bt10 bt10Var = (bt10) ct10.N().u();
        long j = authenticationManager$UserData.userRemoteId;
        bt10Var.k();
        ((ct10) bt10Var.c).k1(j);
        long jX = authenticationManager$UserData.x();
        bt10Var.k();
        ((ct10) bt10Var.c).j1(jX);
        String strI = authenticationManager$UserData.i();
        if (strI == null) {
            strI = ct10VarN.U();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).K0(strI);
        String strM = authenticationManager$UserData.m();
        if (strM == null) {
            strM = ct10VarN.e0();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).U0(strM);
        String strQ = authenticationManager$UserData.email;
        if (strQ == null) {
            strQ = ct10VarN.Q();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).I0(strQ);
        String strC = authenticationManager$UserData.c();
        if (strC == null) {
            strC = ct10VarN.I();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).C0(strC);
        String strR = authenticationManager$UserData.r();
        if (strR == null) {
            strR = ct10VarN.m0();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).c1(strR);
        int iS = authenticationManager$UserData.s();
        bt10Var.k();
        ((ct10) bt10Var.c).e1(iS);
        boolean zY = authenticationManager$UserData.y();
        bt10Var.k();
        ((ct10) bt10Var.c).R0(zY);
        boolean z = authenticationManager$UserData.z();
        bt10Var.k();
        ((ct10) bt10Var.c).S0(z);
        String value = authenticationManager$UserData.b().getValue();
        bt10Var.k();
        ((ct10) bt10Var.c).A0(value);
        String strA = authenticationManager$UserData.a();
        if (strA == null) {
            strA = ct10VarN.F();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).z0(strA);
        String strF = authenticationManager$UserData.f();
        if (strF == null) {
            strF = ct10VarN.L();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).F0(strF);
        boolean z2 = authenticationManager$UserData.metric;
        bt10Var.k();
        ((ct10) bt10Var.c).Y0(z2);
        boolean zL = authenticationManager$UserData.l();
        bt10Var.k();
        ((ct10) bt10Var.c).T0(zL);
        String strU = authenticationManager$UserData.u();
        if (strU == null) {
            strU = ct10VarN.r0();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).g1(strU);
        int iT = authenticationManager$UserData.t();
        bt10Var.k();
        ((ct10) bt10Var.c).f1(iT);
        int iE = authenticationManager$UserData.e();
        bt10Var.k();
        ((ct10) bt10Var.c).E0(iE);
        Integer numK = authenticationManager$UserData.k();
        int iIntValue = numK != null ? numK.intValue() : -1;
        bt10Var.k();
        ((ct10) bt10Var.c).M0(iIntValue);
        Integer numJ = authenticationManager$UserData.j();
        int iIntValue2 = numJ != null ? numJ.intValue() : -1;
        bt10Var.k();
        ((ct10) bt10Var.c).L0(iIntValue2);
        int iV = authenticationManager$UserData.v();
        bt10Var.k();
        ((ct10) bt10Var.c).i1(iV);
        int iO = authenticationManager$UserData.o();
        bt10Var.k();
        ((ct10) bt10Var.c).W0(iO);
        int iN = authenticationManager$UserData.n();
        bt10Var.k();
        ((ct10) bt10Var.c).V0(iN);
        int iQ = authenticationManager$UserData.q();
        bt10Var.k();
        ((ct10) bt10Var.c).a1(iQ);
        int iH = authenticationManager$UserData.h();
        bt10Var.k();
        ((ct10) bt10Var.c).J0(iH);
        String strD = authenticationManager$UserData.d();
        if (strD == null) {
            strD = ct10VarN.J();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).D0(strD);
        boolean z3 = authenticationManager$UserData.displaySpeed;
        bt10Var.k();
        ((ct10) bt10Var.c).H0(z3);
        String strP = authenticationManager$UserData.p();
        if (strP == null) {
            strP = ct10VarN.h0();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).X0(strP);
        List<String> list = authenticationManager$UserData.featureAudiences;
        if (list != null) {
            bt10Var.k();
            ((ct10) bt10Var.c).x(list);
        }
        String strL0 = authenticationManager$UserData.referralCode;
        if (strL0 == null) {
            strL0 = ct10VarN.l0();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).b1(strL0);
        String strG = authenticationManager$UserData.g();
        if (strG == null) {
            strG = ct10VarN.M();
        }
        bt10Var.k();
        ((ct10) bt10Var.c).G0(strG);
        return (ct10) bt10Var.i();
    }

    public static void j0(String str, String str2, Object obj) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 3)) {
            Log.d(strConcat, String.format(str2, obj));
        }
    }

    public static final void l0(cj9 cj9Var, l8i l8iVar) {
        l8iVar.getClass();
        l8iVar.getLifecycle().a(new xn2(cj9Var, (byte) 3));
    }

    public static final void m0(cj9 cj9Var, l8i l8iVar) {
        l8iVar.getClass();
        l8iVar.getLifecycle().a(new hfu(cj9Var));
    }

    public static void n0(String str, String str2, Exception exc) {
        String strConcat = "TRuntime.".concat(str);
        if (Log.isLoggable(strConcat, 6)) {
            Log.e(strConcat, str2, exc);
        }
    }

    public static final String o0(String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        return StringsKt.N(str, '/') ? str : str.concat("/");
    }

    public static final String p0(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        if (i >= 0) {
            sb.append("Unexpected JSON token at offset " + i + ": ");
        }
        sb.append(str);
        if (str2 != null && !StringsKt.T(str2)) {
            sb.append(" at path: ");
            sb.append(str2);
        }
        if (str3 != null && !StringsKt.T(str3)) {
            sb.append("\n" + str3);
        }
        if (str4 != null) {
            sb.append("\nJSON input: ");
            sb.append(str4);
        }
        return sb.toString();
    }

    public static final void q0(yvw yvwVar) {
        int i = yvwVar.e;
        int[] iArr = yvwVar.c;
        Object[] objArr = yvwVar.d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != b) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        yvwVar.b = false;
        yvwVar.e = i2;
    }

    public static final u1s s0(bor borVar, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        u1s u1sVar = (u1s) wceVar.n(borVar);
        return u1sVar == null ? ofj.D((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)) : u1sVar;
    }

    public static final tke t0(f9k f9kVar) {
        f9kVar.getClass();
        d9k plugin = f9kVar.getPlugin("MAPBOX_GESTURES_PLUGIN_ID");
        plugin.getClass();
        return (tke) plugin;
    }

    public static final o7l u0(o7l o7lVar, czg czgVar) {
        return o7lVar.d(new yyg(czgVar));
    }

    public static void v0(int i, e83 e83Var, w86 w86Var, boolean z) {
        j76 j76Var;
        j76 j76Var2;
        char c;
        j76 j76Var3;
        j76 j76Var4;
        if (w86Var.n) {
            return;
        }
        if (!(w86Var instanceof x86) && w86Var.B() && a0(w86Var)) {
            x86.c0(w86Var, e83Var, new d83());
        }
        j76 j76VarK = w86Var.k(i76.LEFT);
        j76 j76VarK2 = w86Var.k(i76.RIGHT);
        int iD = j76VarK.d();
        int iD2 = j76VarK2.d();
        HashSet<j76> hashSet = j76VarK.a;
        if (hashSet != null && j76VarK.c) {
            for (j76 j76Var5 : hashSet) {
                w86 w86Var2 = j76Var5.d;
                int i2 = i + 1;
                boolean zA0 = a0(w86Var2);
                j76 j76Var6 = w86Var2.J;
                j76 j76Var7 = w86Var2.L;
                if (w86Var2.B() && zA0) {
                    c = 0;
                    x86.c0(w86Var2, e83Var, new d83());
                } else {
                    c = 0;
                }
                char c2 = ((j76Var5 == j76Var6 && (j76Var4 = j76Var7.f) != null && j76Var4.c) || (j76Var5 == j76Var7 && (j76Var3 = j76Var6.f) != null && j76Var3.c)) ? (char) 1 : c;
                v86 v86Var = w86Var2.U[c];
                v86 v86Var2 = v86.MATCH_CONSTRAINT;
                if (v86Var != v86Var2 || zA0) {
                    if (!w86Var2.B()) {
                        if (j76Var5 == j76Var6 && j76Var7.f == null) {
                            int iE = j76Var6.e() + iD;
                            w86Var2.M(iE, w86Var2.s() + iE);
                            v0(i2, e83Var, w86Var2, z);
                        } else if (j76Var5 == j76Var7 && j76Var6.f == null) {
                            int iE2 = iD - j76Var7.e();
                            w86Var2.M(iE2 - w86Var2.s(), iE2);
                            v0(i2, e83Var, w86Var2, z);
                        } else if (c2 != 0 && !w86Var2.z()) {
                            O0(i2, e83Var, w86Var2, z);
                        }
                    }
                } else if (v86Var == v86Var2 && w86Var2.w >= 0 && w86Var2.v >= 0 && (w86Var2.i0 == 8 || (w86Var2.s == 0 && w86Var2.Y == 0.0f))) {
                    if (!w86Var2.z() && !w86Var2.G && c2 != 0 && !w86Var2.z()) {
                        P0(i2, w86Var, e83Var, w86Var2, z);
                    }
                }
            }
        }
        if (w86Var instanceof ldf) {
            return;
        }
        HashSet<j76> hashSet2 = j76VarK2.a;
        if (hashSet2 != null && j76VarK2.c) {
            for (j76 j76Var8 : hashSet2) {
                w86 w86Var3 = j76Var8.d;
                int i3 = i + 1;
                boolean zA1 = a0(w86Var3);
                j76 j76Var9 = w86Var3.J;
                j76 j76Var10 = w86Var3.L;
                if (w86Var3.B() && zA1) {
                    x86.c0(w86Var3, e83Var, new d83());
                }
                boolean z2 = (j76Var8 == j76Var9 && (j76Var2 = j76Var10.f) != null && j76Var2.c) || (j76Var8 == j76Var10 && (j76Var = j76Var9.f) != null && j76Var.c);
                v86 v86Var3 = w86Var3.U[0];
                v86 v86Var4 = v86.MATCH_CONSTRAINT;
                if (v86Var3 != v86Var4 || zA1) {
                    if (!w86Var3.B()) {
                        if (j76Var8 == j76Var9 && j76Var10.f == null) {
                            int iE3 = j76Var9.e() + iD2;
                            w86Var3.M(iE3, w86Var3.s() + iE3);
                            v0(i3, e83Var, w86Var3, z);
                        } else if (j76Var8 == j76Var10 && j76Var9.f == null) {
                            int iE4 = iD2 - j76Var10.e();
                            w86Var3.M(iE4 - w86Var3.s(), iE4);
                            v0(i3, e83Var, w86Var3, z);
                        } else if (z2 && !w86Var3.z()) {
                            O0(i3, e83Var, w86Var3, z);
                        }
                    }
                } else if (v86Var3 == v86Var4 && w86Var3.w >= 0 && w86Var3.v >= 0) {
                    if (w86Var3.i0 == 8 || (w86Var3.s == 0 && w86Var3.Y == 0.0f)) {
                        if (!w86Var3.z() && !w86Var3.G && z2 && !w86Var3.z()) {
                            P0(i3, w86Var, e83Var, w86Var3, z);
                        }
                    }
                }
            }
        }
        w86Var.n = true;
    }

    public static void w0(Activity activity) {
        cn3.C(activity, ggz.ACTIVITY);
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof ejf)) {
            k530.m(d6e.o(application.getClass().getCanonicalName(), " does not implement ", ejf.class.getCanonicalName()));
            return;
        }
        ejf ejfVar = (ejf) application;
        p61 p61VarAndroidInjector = ejfVar.androidInjector();
        cn3.B(p61VarAndroidInjector, "%s.androidInjector() returned null", ejfVar.getClass());
        p61VarAndroidInjector.t(activity);
    }

    public static void x0(Service service) {
        ComponentCallbacks2 application = service.getApplication();
        if (!(application instanceof ejf)) {
            k530.m(d6e.o(application.getClass().getCanonicalName(), " does not implement ", ejf.class.getCanonicalName()));
            return;
        }
        ejf ejfVar = (ejf) application;
        p61 p61VarAndroidInjector = ejfVar.androidInjector();
        cn3.B(p61VarAndroidInjector, "%s.androidInjector() returned null", ejfVar.getClass());
        p61VarAndroidInjector.t(service);
    }

    public static final void y0(m3 m3Var, String str) {
        m3Var.p(m3Var.b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static final boolean z0(r3y r3yVar) {
        String str = Build.FINGERPRINT;
        str.getClass();
        if (c.t(str, "generic", false) || c.t(str, "unknown", false) || StringsKt.L(str, "emulator", false)) {
            return true;
        }
        String str2 = r3yVar.g;
        if (StringsKt.L(str2, "google_sdk", false) || StringsKt.L(str2, "sdk_gphone64", false) || StringsKt.L(str2, "Emulator", false) || StringsKt.L(str2, "Android SDK built for", false) || StringsKt.L(r3yVar.f, "Genymotion", false)) {
            return true;
        }
        String str3 = Build.BRAND;
        str3.getClass();
        if (c.t(str3, "generic", false)) {
            String str4 = Build.DEVICE;
            str4.getClass();
            if (c.t(str4, "generic", false)) {
                return true;
            }
        }
        return Build.PRODUCT.equals("google_sdk");
    }

    public Object A(emv emvVar, int i, egh eghVar, Object obj) {
        emvVar.getClass();
        eghVar.getClass();
        return f(eghVar);
    }

    @Override // defpackage.xh8
    public String B() {
        Object objK0 = k0();
        objK0.getClass();
        return (String) objK0;
    }

    @Override // defpackage.xh8
    public int C(emv emvVar) {
        emvVar.getClass();
        Object objK0 = k0();
        objK0.getClass();
        return ((Integer) objK0).intValue();
    }

    @Override // defpackage.xh8
    public boolean D() {
        return true;
    }

    @Override // defpackage.zk5
    public boolean E(emv emvVar, int i) {
        emvVar.getClass();
        return v();
    }

    @Override // defpackage.xh8
    public byte F() {
        Object objK0 = k0();
        objK0.getClass();
        return ((Byte) objK0).byteValue();
    }

    @Override // defpackage.zk5
    public double G(emv emvVar, int i) {
        emvVar.getClass();
        return s();
    }

    public void S(v6t v6tVar, Object obj) {
        yfl yflVar = (yfl) obj;
        if (yflVar != null) {
            ((ArrayList) v6tVar.i.d).add(yflVar);
        }
    }

    public void a(emv emvVar) {
        emvVar.getClass();
    }

    @Override // defpackage.xh8
    public zk5 b(emv emvVar) {
        emvVar.getClass();
        return this;
    }

    @Override // defpackage.zk5
    public xh8 e(c5r c5rVar, int i) {
        return m(c5rVar.h(i));
    }

    @Override // defpackage.zk5
    public char g(c5r c5rVar, int i) {
        return w();
    }

    @Override // defpackage.zk5
    public byte i(c5r c5rVar, int i) {
        return F();
    }

    @Override // defpackage.zk5
    public String j(emv emvVar, int i) {
        emvVar.getClass();
        return B();
    }

    @Override // defpackage.xh8
    public int k() {
        Object objK0 = k0();
        objK0.getClass();
        return ((Integer) objK0).intValue();
    }

    public Object k0() {
        throw new SerializationException(tos.a.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // defpackage.zk5
    public Object l(emv emvVar, int i, egh eghVar) {
        emvVar.getClass();
        eghVar.getClass();
        if (eghVar.getDescriptor().c() || D()) {
            return f(eghVar);
        }
        return null;
    }

    @Override // defpackage.xh8
    public xh8 m(emv emvVar) {
        emvVar.getClass();
        return this;
    }

    @Override // defpackage.zk5
    public int n(emv emvVar, int i) {
        emvVar.getClass();
        return k();
    }

    @Override // defpackage.xh8
    public long o() {
        Object objK0 = k0();
        objK0.getClass();
        return ((Long) objK0).longValue();
    }

    @Override // defpackage.xh8
    public short p() {
        Object objK0 = k0();
        objK0.getClass();
        return ((Short) objK0).shortValue();
    }

    @Override // defpackage.xh8
    public float q() {
        Object objK0 = k0();
        objK0.getClass();
        return ((Float) objK0).floatValue();
    }

    @Override // defpackage.zk5
    public long r(emv emvVar, int i) {
        emvVar.getClass();
        return o();
    }

    public void r0(kxv kxvVar, float f, float f2) {
        kxvVar.d(f2 * f, 180.0f, 90.0f);
        double d = f2;
        double d2 = f;
        kxvVar.c((float) (Math.sin(Math.toRadians(90.0d)) * d * d2), (float) (Math.sin(Math.toRadians(0.0d)) * d * d2));
    }

    @Override // defpackage.xh8
    public double s() {
        Object objK0 = k0();
        objK0.getClass();
        return ((Double) objK0).doubleValue();
    }

    @Override // defpackage.xh8
    public boolean v() {
        Object objK0 = k0();
        objK0.getClass();
        return ((Boolean) objK0).booleanValue();
    }

    @Override // defpackage.xh8
    public char w() {
        Object objK0 = k0();
        objK0.getClass();
        return ((Character) objK0).charValue();
    }

    @Override // defpackage.zk5
    public float x(emv emvVar, int i) {
        emvVar.getClass();
        return q();
    }

    @Override // defpackage.zk5
    public short z(c5r c5rVar, int i) {
        return p();
    }
}
