package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zfj {
    public static final void A(zn5 zn5Var, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        zn5Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(132775967);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(zn5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            tfg tfgVar = zn5Var.b;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.b(0);
                wceVar.R0(objO1);
            }
            hqw hqwVar = (hqw) objO1;
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                hqwVar.h((hqwVar.g() + 1) % tfgVar.b.size());
                uhlVar.setValue(Boolean.FALSE);
            }
            fb10 fb10Var = (fb10) CollectionsKt.W(hqwVar.g(), tfgVar);
            if (fb10Var == null) {
                wceVar.F0(-135471451);
                wceVar.w(false);
            } else {
                wceVar.F0(-135471450);
                o7l o7lVarI = hzg.i(phw.w(l7l.b, 3), pwt.b(y29.m));
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new b000(uhlVar, (byte) 8);
                    wceVar.R0(objO2);
                }
                keh.f(fb10Var, androidx.compose.foundation.b.c(o7lVarI, false, null, null, (Function0) objO2, 15), uq50.o0(500, 0, null, 6), null, szr.K(-704298960, wceVar, new ab10(uhlVar, tfgVar, zn5Var, hqwVar, function1)), wceVar, 24960, 8);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(zn5Var, function1, i, HttpConstants.CR);
        }
    }

    public static final void B(z4r z4rVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-118119361);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(z4rVar) : wceVar.j(z4rVar) ? 4 : 2) | i;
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
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            String strD0 = uq50.d0(wceVar, R.string.observation_open_upgrade_click_action);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hua(function0, (byte) 26);
                wceVar.R0(objO0);
            }
            o7l o7lVarI = phw.i(androidx.compose.foundation.b.c(o7lVarE, false, strD0, null, (Function0) objO0, 13), xp3.MEDIUM.m671getButtonVisualHeightD9Ej5fM(), 0.0f, 2);
            mx8 mx8Var = zfx.a;
            long jD = c09.d.d(wceVar);
            pup pupVarD = eo1.d(50);
            owt owtVar = pwt.a;
            o7l o7lVarN = yg8.n(o7lVarI, jD, new owt(pupVarD, pupVarD, pupVarD, pupVarD));
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            x8g x8gVar = z4rVar.c;
            if (x8gVar == null) {
                wceVar.F0(-1952755891);
                wceVar.w(false);
            } else {
                wceVar.F0(-1952755890);
                ofj.p.o(x8gVar, null, null, null, null, wceVar, 48, 28);
                wceVar.w(false);
            }
            vlf.u.J(z4rVar.a, ut3.J0(l7l.b, 12.0f, 0.0f, 0.0f, 0.0f, 14), null, m29.d, null, 0, 0, null, null, null, wceVar, 48, 1012);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) z4rVar, (Object) function0, (Object) o7lVar, i, (byte) 26);
        }
    }

    public static final void C(v820 v820Var, rk5 rk5Var, int i) {
        v820 v820Var2;
        v820Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1833198754);
        int i2 = (wceVar.j(v820Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(v820Var.c.d, wceVar, 0);
            uhl uhlVarD1 = ut3.d0(v820Var.t, wceVar, 0);
            boolean zBooleanValue = ((Boolean) uhlVarD1.getValue()).booleanValue();
            boolean z = (i2 & 14) == 4 || wceVar.j(v820Var);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new gc10((Object) v820Var, (byte) 8);
                wceVar.R0(objO0);
            }
            v820Var2 = v820Var;
            e250.c(null, null, false, szr.K(-1864926648, wceVar, new o5w(uhlVarD0, v820Var2, r9j.O(zBooleanValue, (Function0) objO0, 0.0f, wceVar, 12), uhlVarD1, (byte) 7)), wceVar, 3072, 7);
        } else {
            v820Var2 = v820Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xj00(v820Var2, i, (byte) 10);
        }
    }

    public static final void D(w820 w820Var, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function2 function5, Function1 function6, Function0 function0, Function0 function7, Function0 function8, Function0 function9, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1654784379);
        int i2 = i | (wceVar.h(w820Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(function3) ? 2048 : 1024) | (wceVar.j(function4) ? 16384 : 8192) | (wceVar.j(function5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function0) ? 8388608 : 4194304) | (wceVar.j(function7) ? 67108864 : 33554432) | (wceVar.j(function8) ? 536870912 : 268435456);
        int i3 = wceVar.j(function9) ? 4 : 2;
        if (wceVar.t0(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 3) == 2) ? false : true)) {
            boolean z = w820Var.c instanceof rb;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(-45553164);
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                int i4 = (i2 & 14) | 100663296;
                int i5 = i2 >> 6;
                gfj.R(w820Var, function3, function4, function5, function6, function0, function7, function8, o7lVarD, wceVar, i4 | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (3670016 & i5) | (i5 & 29360128));
                wceVar.w(false);
            } else {
                wceVar.F0(-46233738);
                waj.K(w820Var, function1, function2, function3, function4, function5, function6, function0, function7, function9, function8, phw.d(l7lVar, 1.0f), wceVar, (i2 & 268435454) | ((i3 << 27) & 1879048192), ((i2 >> 27) & 14) | 48);
                wceVar = wceVar;
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qz5(w820Var, function1, function2, function3, function4, function5, function6, function0, function7, function8, function9, i);
        }
    }

    public static final yol E(emv emvVar, Map map) throws IllegalAccessException, InvocationTargetException {
        Object next;
        yol yolVar;
        boolean zEquals;
        Iterator it = map.keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            fgh fghVar = (fgh) next;
            emvVar.getClass();
            fghVar.getClass();
            if (emvVar.c() != fghVar.f()) {
                zEquals = false;
            } else {
                xzo xzoVar = env.a;
                xzoVar.getClass();
                egh eghVarJ0 = jq6.j0(xzoVar, fghVar, false);
                if (eghVarJ0 == null) {
                    wg3.n("Cannot find KSerializer for [", emvVar.i(), "]. If applicable, custom KSerializers for custom and third-party KType is currently not supported when declared directly on a class field via @Serializable(with = ...). Please use @Serializable or @Serializable(with = ...) on the class or object declaration.");
                    return null;
                }
                zEquals = emvVar.equals(eghVarJ0.getDescriptor());
            }
        } while (!zEquals);
        fgh fghVar2 = (fgh) next;
        yol xolVar = fghVar2 != null ? (yol) map.get(fghVar2) : null;
        if (xolVar == null) {
            xolVar = null;
        }
        r610 r610Var = r610.s;
        if (xolVar == null) {
            emvVar.getClass();
            eyg eygVarP = aij.P(emvVar);
            int[] iArr = zol.a;
            switch (iArr[eygVarP.ordinal()]) {
                case 1:
                    yolVar = nat.n;
                    xolVar = yolVar;
                    break;
                case 2:
                    yolVar = yol.o;
                    xolVar = yolVar;
                    break;
                case 3:
                    yolVar = yol.b;
                    xolVar = yolVar;
                    break;
                case 4:
                    yolVar = yol.l;
                    xolVar = yolVar;
                    break;
                case 5:
                    yolVar = nat.j;
                    xolVar = yolVar;
                    break;
                case 6:
                    yolVar = yol.i;
                    xolVar = yolVar;
                    break;
                case 7:
                    yolVar = yol.f;
                    xolVar = yolVar;
                    break;
                case 8:
                    Class clsE = mri.E(emvVar);
                    if (Parcelable.class.isAssignableFrom(clsE)) {
                        xolVar = new vol(clsE);
                    } else if (Enum.class.isAssignableFrom(clsE)) {
                        xolVar = new tol(clsE);
                    } else {
                        xolVar = Serializable.class.isAssignableFrom(clsE) ? new xol(clsE) : null;
                    }
                    if (xolVar == null) {
                        xolVar = r610Var;
                    }
                    break;
                case 9:
                    yolVar = nat.h;
                    xolVar = yolVar;
                    break;
                case 10:
                    yolVar = nat.i;
                    xolVar = yolVar;
                    break;
                case 11:
                    yolVar = nat.k;
                    xolVar = yolVar;
                    break;
                case 12:
                    yolVar = nat.l;
                    xolVar = yolVar;
                    break;
                case 13:
                    yolVar = nat.m;
                    xolVar = yolVar;
                    break;
                case 14:
                    yolVar = yol.d;
                    xolVar = yolVar;
                    break;
                case 15:
                    yolVar = yol.m;
                    xolVar = yolVar;
                    break;
                case 16:
                    yolVar = nat.q;
                    xolVar = yolVar;
                    break;
                case 17:
                    yolVar = yol.j;
                    xolVar = yolVar;
                    break;
                case 18:
                    yolVar = yol.g;
                    xolVar = yolVar;
                    break;
                case 19:
                    int i = iArr[aij.P(emvVar.h(0)).ordinal()];
                    if (i == 1) {
                        yolVar = yol.p;
                    } else if (i != 2) {
                        xolVar = r610Var;
                    } else {
                        yolVar = nat.o;
                    }
                    xolVar = yolVar;
                    break;
                case 20:
                    switch (iArr[aij.P(emvVar.h(0)).ordinal()]) {
                        case 1:
                            yolVar = yol.q;
                            xolVar = yolVar;
                            break;
                        case 2:
                            yolVar = nat.p;
                            xolVar = yolVar;
                            break;
                        case 3:
                            yolVar = yol.e;
                            xolVar = yolVar;
                            break;
                        case 4:
                            yolVar = yol.n;
                            xolVar = yolVar;
                            break;
                        case 5:
                            yolVar = nat.r;
                            xolVar = yolVar;
                            break;
                        case 6:
                            yolVar = yol.k;
                            xolVar = yolVar;
                            break;
                        case 7:
                            yolVar = yol.h;
                            xolVar = yolVar;
                            break;
                        case 8:
                            xolVar = new gwg(mri.E(emvVar.h(0)));
                            break;
                        default:
                            xolVar = r610Var;
                            break;
                    }
                    break;
                case 21:
                    Class clsE2 = mri.E(emvVar);
                    xolVar = !Enum.class.isAssignableFrom(clsE2) ? r610Var : new hwg(clsE2);
                    break;
                default:
                    xolVar = r610Var;
                    break;
            }
        }
        if (xolVar.equals(r610Var)) {
            return null;
        }
        return xolVar;
    }

    public static final long F() {
        return Thread.currentThread().getId();
    }

    public static final String G() {
        return Thread.currentThread().getName();
    }

    public static final ufx H(l9a l9aVar) {
        l9aVar.getClass();
        int i = idk.a[l9aVar.ordinal()];
        if (i == 1) {
            mx8 mx8Var = zfx.a;
            return l29.d;
        }
        if (i == 2) {
            mx8 mx8Var2 = zfx.a;
            return z19.d;
        }
        if (i == 3) {
            mx8 mx8Var3 = zfx.a;
            return d29.d;
        }
        k530.a();
        return null;
    }

    public static cpy I(String str, String str2) {
        if (str == null || StringsKt.T(str) || str2 == null || StringsKt.T(str2)) {
            return (str == null || StringsKt.T(str)) ? new apy("") : new apy(str);
        }
        return new uoy(R.string.user_name_first_last, (cpy[]) Arrays.copyOf(new cpy[]{new apy(str), new apy(str2)}, 2));
    }

    public static final int J(egh eghVar) {
        int iHashCode = eghVar.getDescriptor().i().hashCode();
        int iE = eghVar.getDescriptor().e();
        for (int i = 0; i < iE; i++) {
            iHashCode = (iHashCode * 31) + eghVar.getDescriptor().f(i).hashCode();
        }
        return iHashCode;
    }

    public static final ArrayList K(egh eghVar, Map map) throws IllegalAccessException, InvocationTargetException {
        map.getClass();
        if (eghVar instanceof xuq) {
            i1f.w("Cannot generate NavArguments for polymorphic serializer ", eghVar, ". Arguments can only be generated from concrete classes or objects.");
            return null;
        }
        int iE = eghVar.getDescriptor().e();
        ArrayList arrayList = new ArrayList(iE);
        for (int i = 0; i < iE; i++) {
            String strF = eghVar.getDescriptor().f(i);
            strF.getClass();
            lml lmlVar = new lml();
            emv emvVarH = eghVar.getDescriptor().h(i);
            boolean zC = emvVarH.c();
            yol yolVarE = E(emvVarH, map);
            if (yolVarE == null) {
                k530.l(X(strF, emvVarH.i(), eghVar.getDescriptor().i(), map.toString()));
                return null;
            }
            lmlVar.d = yolVarE;
            lmlVar.a = zC;
            if (eghVar.getDescriptor().j(i)) {
                lmlVar.c = true;
            }
            Unit unit = Unit.a;
            arrayList.add(new jkl(strF, lmlVar.a()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String L(egh eghVar, Map map) throws IllegalAccessException, InvocationTargetException {
        map.getClass();
        if (eghVar instanceof xuq) {
            StringBuilder sb = new StringBuilder("Cannot generate route pattern from polymorphic class ");
            ceh cehVarK = p45.K(((xuq) eghVar).getDescriptor());
            throw new IllegalArgumentException(u.p(sb, cehVarK != null ? cehVarK.A() : null, ". Routes can only be generated from concrete classes or objects."));
        }
        zdk zdkVar = new zdk(eghVar);
        x4u x4uVar = new x4u(zdkVar, 0 == true ? 1 : 0);
        int iE = eghVar.getDescriptor().e();
        for (int i = 0; i < iE; i++) {
            String strF = eghVar.getDescriptor().f(i);
            yol yolVarE = E(eghVar.getDescriptor().h(i), map);
            if (yolVarE == null) {
                k530.l(X(strF, eghVar.getDescriptor().h(i).i(), eghVar.getDescriptor().i(), map.toString()));
                return null;
            }
            x4uVar.invoke(Integer.valueOf(i), strF, yolVarE);
        }
        return ((String) zdkVar.c) + ((String) zdkVar.d) + ((String) zdkVar.e);
    }

    public static final String M(Object obj, LinkedHashMap linkedHashMap) {
        obj.getClass();
        egh eghVarG0 = jq6.g0(tos.a.b(obj.getClass()));
        t0u t0uVar = new t0u(eghVarG0, linkedHashMap);
        eghVarG0.serialize(t0uVar, obj);
        Map mapM = sjk.m(t0uVar.x);
        zdk zdkVar = new zdk(eghVarG0);
        xun xunVar = new xun(mapM, zdkVar, (byte) 19);
        int iE = eghVarG0.getDescriptor().e();
        for (int i = 0; i < iE; i++) {
            String strF = eghVarG0.getDescriptor().f(i);
            yol yolVar = (yol) linkedHashMap.get(strF);
            if (yolVar == null) {
                k530.d(fbu.d(']', "Cannot locate NavType for argument [", strF));
                return null;
            }
            xunVar.invoke(Integer.valueOf(i), strF, yolVar);
        }
        return ((String) zdkVar.c) + ((String) zdkVar.d) + ((String) zdkVar.e);
    }

    public static final boolean N(emv emvVar) {
        emvVar.getClass();
        return Intrinsics.f(emvVar.b(), aex.u) && emvVar.isInline() && emvVar.e() == 1;
    }

    public static final cso O(rk5 rk5Var) {
        WeakHashMap weakHashMap = p530.x;
        return ut3.N(0.0f, 0.0f, 0.0f, uq50.j(wsy.a(rk5Var).e, rk5Var).a() + 56.0f + y29.G, 7);
    }

    public static final void P(nml nmlVar, egh eghVar, u8h u8hVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        Function1 function2;
        u8h u8hVar2;
        t8h t8hVar;
        eghVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1564958591);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(nmlVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h("feature_benefits_dismissed_result") ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(eghVar) : wceVar.j(eghVar) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            function2 = function1;
            i3 |= wceVar.j(function2) ? 16384 : 8192;
        } else {
            function2 = function1;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            t8h t8hVar2 = u8h.d;
            uhl uhlVarT = hvo.t(nmlVar.a().a("feature_benefits_dismissed_result"), null, null, null, null, wceVar, 48, 14);
            String str = (String) uhlVarT.getValue();
            boolean zH = ((i3 & 896) == 256 || ((i3 & 512) != 0 && wceVar.j(eghVar))) | wceVar.h(uhlVarT) | wceVar.j(t8hVar2) | ((57344 & i3) == 16384) | wceVar.j(nmlVar) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                t8hVar = t8hVar2;
                mc2 mc2Var = new mc2(uhlVarT, t8hVar, eghVar, function2, nmlVar, null, (byte) 7);
                wceVar.R0(mc2Var);
                objO0 = mc2Var;
            } else {
                t8hVar = t8hVar2;
            }
            isg.k(wceVar, str, (Function2) objO0);
            u8hVar2 = t8hVar;
        } else {
            wceVar.w0();
            u8hVar2 = u8hVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) nmlVar, (Object) eghVar, (Object) u8hVar2, (Object) function1, i, (byte) 11);
        }
    }

    public static Supplier Q() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? g61.INSTANCE : new fxr();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final m7w R(gfj gfjVar, wce wceVar) {
        wceVar.G0(466348159);
        w7w w7wVar = (w7w) wceVar.n(x7w.b);
        w7wVar.getClass();
        wceVar.G0(1265936280);
        float fX0 = ((j39) wceVar.n(lm5.h)).x0(w7wVar.f);
        wceVar.G0(1157296644);
        boolean zH = wceVar.h(w7wVar);
        Object objO0 = wceVar.o0();
        Object obj = qk5.a;
        if (zH || objO0 == obj) {
            Object t7wVar = new t7w(w7wVar.a, w7wVar.b, w7wVar.c, w7wVar.d, w7wVar.e, fX0);
            wceVar.R0(t7wVar);
            objO0 = t7wVar;
        }
        wceVar.w(false);
        t7w t7wVar2 = (t7w) objO0;
        Object zisVar = null;
        isg.k(wceVar, t7wVar2, new egt(t7wVar2, 0 == true ? 1 : 0, (byte) 19));
        wceVar.w(false);
        wceVar.G0(1234290070);
        DisplayMetrics displayMetrics = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics();
        wceVar.G0(511388516);
        boolean zH2 = wceVar.h(gfjVar) | wceVar.h(displayMetrics);
        Object objO1 = wceVar.o0();
        if (zH2 || objO1 == obj) {
            if (gfjVar.equals(p7w.f)) {
                zisVar = new zis(0.0f, 0.0f, displayMetrics.widthPixels, displayMetrics.heightPixels);
            } else if (gfjVar.equals(p7w.d)) {
                zisVar = zis.e;
            } else if (!gfjVar.equals(p7w.e)) {
                k530.a();
                return null;
            }
            wceVar.R0(zisVar);
            objO1 = zisVar;
        }
        wceVar.w(false);
        zis zisVar2 = (zis) objO1;
        wceVar.w(false);
        wceVar.G0(1618982084);
        boolean zH3 = wceVar.h(w7wVar) | wceVar.h(t7wVar2) | wceVar.h(zisVar2);
        Object objO2 = wceVar.o0();
        if (zH3 || objO2 == obj) {
            objO2 = new m7w(w7wVar, t7wVar2, zisVar2);
            wceVar.R0(objO2);
        }
        wceVar.w(false);
        m7w m7wVar = (m7w) objO2;
        wceVar.w(false);
        return m7wVar;
    }

    public static final void S(View view, ComponentActivity componentActivity) {
        view.getClass();
        view.setTag(R.id.report_drawn, componentActivity);
    }

    public static final String T(String str, String str2, rk5 rk5Var) {
        if (str2 == null || StringsKt.T(str2)) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(-471700928);
            wceVar.w(false);
            return str == null ? "" : str;
        }
        wce wceVar2 = (wce) rk5Var;
        wceVar2.F0(-471658675);
        String strC0 = uq50.c0(R.string.search_sponsored_list_attribution, new Object[]{str2}, wceVar2);
        wceVar2.w(false);
        return strC0;
    }

    public static final t60 U(i8h i8hVar, lvw lvwVar) {
        k70 k70Var;
        r60 r60Var;
        String str;
        String str2;
        Long l;
        Long l2;
        Long l3;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        i8hVar.getClass();
        lvwVar.getClass();
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        ruw ruwVar = new ruw("JoinModelTrail-to-AlltrailsTrailCore", lvwVar.c);
        new lvw(ofyVar, eazVar, ruwVar);
        phd.r("JoinModelTrail-to-AlltrailsTrailCore", ofyVar.o(), eazVar, ruwVar);
        try {
            qa8 qa8Var = i8hVar.a;
            long j = qa8Var.b;
            List listA = o700.a(i8hVar.p);
            k60 k60VarE = o700.e(i8hVar.c);
            String str9 = qa8Var.i;
            String str10 = str9 == null ? "" : str9;
            String str11 = qa8Var.j;
            String str12 = str11 == null ? "" : str11;
            String str13 = qa8Var.q;
            String str14 = str13 == null ? "" : str13;
            String str15 = qa8Var.l;
            String str16 = str15 == null ? "" : str15;
            String str17 = qa8Var.m;
            String str18 = str17 == null ? "" : str17;
            oa8 oa8Var = i8hVar.d;
            if (oa8Var != null) {
                long j2 = oa8Var.a;
                Long l4 = oa8Var.b;
                long jLongValue = l4 != null ? l4.longValue() : 0L;
                String str19 = oa8Var.c;
                str19.getClass();
                String str20 = oa8Var.d;
                str20.getClass();
                String str21 = oa8Var.e;
                str21.getClass();
                k70Var = new k70(j2, jLongValue, str19, str20, str21, "");
            } else {
                k70Var = null;
            }
            String str22 = qa8Var.k;
            String str23 = str22 == null ? "" : str22;
            String str24 = qa8Var.r;
            if (str24 != null) {
                switch (str24.hashCode()) {
                    case 76:
                        r60Var = !str24.equals("L") ? q60.b : m60.b;
                        break;
                    case 77:
                        if (str24.equals("M")) {
                            r60Var = n60.b;
                        }
                        break;
                    case 78:
                    default:
                        break;
                    case 79:
                        if (str24.equals("O")) {
                            r60Var = o60.b;
                        }
                        break;
                    case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                        if (str24.equals("P")) {
                            r60Var = p60.b;
                        }
                        break;
                }
            }
            s60 s60Var = new s60(str16, str18, str10, str12, str23, k70Var, r60Var, str14);
            va8 va8Var = i8hVar.l;
            w60 w60Var = new w60((va8Var == null || (str8 = va8Var.c) == null) ? "" : str8, (va8Var == null || (str7 = va8Var.d) == null) ? "" : str7, (va8Var == null || (str6 = va8Var.e) == null) ? "" : str6, (va8Var == null || (str5 = va8Var.f) == null) ? "" : str5, (va8Var == null || (str4 = va8Var.g) == null) ? "" : str4, va8Var != null ? va8Var.i : false, (va8Var == null || (str3 = va8Var.h) == null) ? "" : str3, va8Var != null ? va8Var.j : false);
            na8 na8Var = i8hVar.b;
            v60 v60Var = new v60((na8Var == null || (l3 = na8Var.b) == null) ? 0L : l3.longValue(), (na8Var == null || (l2 = na8Var.c) == null) ? 0L : l2.longValue(), (na8Var == null || (l = na8Var.d) == null) ? null : new u60(l.longValue()));
            long j3 = qa8Var.a;
            x60 x60Var = new x60(qa8Var.g, qa8Var.h);
            Long l5 = qa8Var.f;
            y60 y60Var = new y60(j3, j, x60Var, l5 != null ? l5.longValue() : 0L);
            la8 la8Var = i8hVar.j;
            h70 h70Var = new h70(la8Var != null ? la8Var.c : null, la8Var != null ? la8Var.d : null, la8Var != null ? la8Var.e : null, la8Var != null ? la8Var.f : null, la8Var != null ? la8Var.g : null, la8Var != null ? la8Var.h : null, la8Var != null ? la8Var.i : null, la8Var != null ? la8Var.j : null, la8Var != null ? la8Var.k : null);
            ma8 ma8Var = i8hVar.i;
            i70 i70Var = new i70(h70Var, new vie(ma8Var.b, ma8Var.c, (n3l) null));
            wa8 wa8Var = i8hVar.m;
            int i = wa8Var != null ? wa8Var.c : 0;
            if (wa8Var == null || (str = wa8Var.e) == null) {
                str = "";
            }
            boolean z = wa8Var != null ? wa8Var.h : false;
            if (wa8Var == null || (str2 = wa8Var.g) == null) {
                str2 = "";
            }
            j70 j70Var = new j70(i, z, str, str2);
            ya8 ya8Var = i8hVar.f;
            l70 l70Var = new l70(ya8Var != null ? ya8Var.c : 0.0d, ya8Var != null ? ya8Var.d : 0L, ya8Var != null ? ya8Var.e : 0L, ya8Var != null ? ya8Var.f : 0L, ya8Var != null ? ya8Var.g : 0L, ya8Var != null ? ya8Var.h : 0L);
            List listD = o700.d(i8hVar.e);
            ta8 ta8Var = i8hVar.k;
            return new t60(listA, k60VarE, s60Var, w60Var, v60Var, y60Var, i70Var, j70Var, l70Var, listD, new z70(ta8Var != null ? ta8Var.e : 0, ta8Var != null ? ta8Var.d : 0, ta8Var != null ? ta8Var.f : 0, ta8Var != null ? ta8Var.c : 0), new m80(o700.b(i8hVar.n, qa8Var.n), o700.c(i8hVar.o)), jaa.b);
        } finally {
            phd.k("JoinModelTrail-to-AlltrailsTrailCore", ofyVar.o(), eazVar, ruwVar);
        }
    }

    public static final tc30 V(sc30 sc30Var) {
        sc30Var.getClass();
        return new tc30(sc30Var.a, sc30Var.b);
    }

    public static final pev W(vie vieVar) {
        vieVar.getClass();
        return new pev(vieVar);
    }

    public static final String X(String str, String str2, String str3, String str4) {
        return u.q(rr4.w("Route ", str3, " could not find any NavType for argument ", str, " of type "), str2, " - typeMap received was ", str4);
    }

    public static final luu Y(ohl ohlVar) {
        return new luu(ohlVar);
    }

    public static HashSet Z(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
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
    public static final void a(int i, Function0 function0, Function1 function1, rk5 rk5Var, int i2) {
        Function1 function2 = function1;
        function0.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1387241376);
        int i3 = i2 | (wceVar.f(i) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object[] objArr = new Object[0];
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new c3n((byte) 7);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
            zyu zyuVarL = szr.L(wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarI = o41.I(o41.Z(phw.d(l7lVar, 1.0f)));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI);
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
            o7l o7lVarV = szr.V(phw.d(l7lVar, 1.0f), zyuVarL, 14);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarV);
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
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            zfx.b.getClass();
            float f = y29.C;
            vlfVar.x(bx8Var, null, null, ut3.J0(l7lVar, f, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, function0, wceVar, ((i3 << 21) & 234881024) | 432, 240);
            float f2 = y29.G;
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf vlfVar2 = vlf.u;
            vlfVar2.y(new bpy(i), ut3.H0(l7lVar, f2, 0.0f, 2), null, null, riy.Size400, null, null, 0, 0, Boolean.TRUE, wceVar, 805330944, 0, 492);
            vlfVar2.I(jwo.g(l7lVar, f, wceVar, R.string.observation_report_issue_please_explain), ut3.H0(l7lVar, f2, 0.0f, 2), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
            float f3 = y29.I;
            vlfVar2.J(jwo.g(l7lVar, f3, wceVar, R.string.observation_report_issue_additional_details), ut3.H0(l7lVar, f2, 0.0f, 2), null, null, null, 0, 0, null, null, null, wceVar, 0, 1020);
            e78.d(wceVar, phw.g(l7lVar, y29.E));
            vlf vlfVar3 = vlf.v;
            String str = (String) uhlVar.getValue();
            o7l o7lVarH0 = ut3.H0(l7lVar, f2, 0.0f, 2);
            boolean zH = wceVar.h(uhlVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new edc(uhlVar, (byte) 23);
                wceVar.R0(objO1);
            }
            vlfVar3.L(o7lVarH0, null, str, null, null, null, 0, null, false, (Function1) objO1, null, null, wceVar, 0, 0, 7162);
            jwo.t(l7lVar, f3, wceVar, true);
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.observation_report_issue_submit_report);
            boolean z = ((String) uhlVar.getValue()).length() > 0;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(phw.e(fk3.a.a(l7lVar, jy9.j), 1.0f), f2, 0.0f, 2), 0.0f, 0.0f, 0.0f, f2, 7);
            boolean zH2 = wceVar.h(uhlVar) | ((i3 & 896) == 256);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                function2 = function1;
                objO2 = new bq5(function2, uhlVar, (byte) 6);
                wceVar.R0(objO2);
            } else {
                function2 = function1;
            }
            jy9Var.E(bpyVar, null, (Function0) objO2, o7lVarJ0, null, z, false, null, null, 0, 0, wceVar, 48, 4048);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hrn(i, function0, function2, i2);
        }
    }

    public static void a0(qc60 qc60Var, SQLiteDatabase sQLiteDatabase) {
        vd60 vd60Var = qc60Var.k;
        String path = sQLiteDatabase.getPath();
        int i = lt40.c;
        File file = new File(path);
        if (!file.setReadable(false, false)) {
            vd60Var.b("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            vd60Var.b("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            vd60Var.b("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        vd60Var.b("Failed to turn on database write permission for owner");
    }

    public static final void b(cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i) {
        cpy cpyVar2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1528284147);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new m710((byte) 11);
                wceVar.R0(objO0);
            }
            cpyVar2 = cpyVar;
            o7lVar2 = o7lVar;
            oo3.b(cpyVar2, o7lVar2, (Function1) objO0, null, "", null, wv7.h, wceVar, (i2 & 14) | 1597872, 40);
        } else {
            cpyVar2 = cpyVar;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hy(cpyVar2, o7lVar2, i, (byte) 3);
        }
    }

    public static void b0(qc60 qc60Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) {
        boolean zMoveToFirst;
        vd60 vd60Var = qc60Var.k;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
            } catch (SQLiteException e) {
                vd60Var.c("Error querying for table", str, e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                zMoveToFirst = false;
            }
            if (!zMoveToFirst) {
                sQLiteDatabase.execSQL(str2);
            }
            try {
                HashSet hashSetZ = Z(sQLiteDatabase, str);
                for (String str4 : str3.split(",")) {
                    if (!hashSetZ.remove(str4)) {
                        throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                    }
                }
                if (strArr != null) {
                    for (int i = 0; i < strArr.length; i += 2) {
                        if (!hashSetZ.remove(strArr[i])) {
                            sQLiteDatabase.execSQL(strArr[i + 1]);
                        }
                    }
                }
                if (hashSetZ.isEmpty()) {
                    return;
                }
                vd60Var.c("Table has extra columns. table, columns", str, TextUtils.join(", ", hashSetZ));
            } catch (SQLiteException e2) {
                qc60Var.h.a(str, "Failed to verify columns on table that was just created");
                throw e2;
            }
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    public static final void c(lex lexVar, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1596878445);
        int i2 = (wceVar.h(lexVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = ((i2 << 9) & 57344) | 196998;
            function2 = function1;
            t("Expected Base Map Styles", lexVar.c, "No expected style ids resolved", 0, function2, true, wceVar, i3, 8);
            t("Style Files", lexVar.d, "No style documents found on this device", lexVar.e, function2, true, wceVar, i3, 0);
            t("Tilesets", lexVar.f, "No tilesets referenced or downloaded", lexVar.g, function2, true, wceVar, i3, 0);
            t("Style Packs", lexVar.h, "No style packs downloaded", 0, function2, true, wceVar, i3, 8);
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(lexVar, function2, i, (byte) 12);
        }
    }

    public static final void d(lex lexVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1538900436);
        int i2 = (wceVar.h(lexVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            w("Style id disagreements", lexVar.i, true, wceVar, 390);
            w("Read errors", lexVar.p, true, wceVar, 390);
            w("Tilesets with no maxzoom cap applied", lexVar.m, false, wceVar, 390);
            w("Duplicate style packs for one style", lexVar.j, false, wceVar, 390);
            w("Style packs with no matching style file", lexVar.k, false, wceVar, 390);
            w("Bundled assets served over localhost", lexVar.l, false, wceVar, 390);
            w("Downloaded tilesets no style references", lexVar.n, false, wceVar, 390);
            w("Expected but not cached", lexVar.o, false, wceVar, 390);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(lexVar, i, (byte) 5);
        }
    }

    public static final void e(z4r z4rVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        Function0 function1 = function0;
        o7l o7lVar2 = o7lVar;
        z4rVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1176701643);
        int i2 = (wceVar.h(z4rVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar2) ? 256 : 128;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (z4rVar.e) {
            wceVar.F0(404640186);
            int i3 = i2 << 3;
            jy9.r.t(z4rVar.a, new bpy(R.string.observation_open_camera_click_action), function0, o7lVar, xp3.MEDIUM, false, z4rVar.d, null, z4rVar.c, 0, 0, wceVar, (i3 & 896) | 24576 | (i3 & 7168), 0, 3744);
            function1 = function0;
            o7lVar2 = o7lVar;
            wceVar.w(false);
        } else {
            wceVar.F0(405010946);
            B(z4rVar, function1, o7lVar2, wceVar, i2 & 1022);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gi7(z4rVar, function1, o7lVar2, i, (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r18v0, types: [gh5, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r6v21, types: [py8, tfx] */
    public static final void f(owk owkVar, ncr ncrVar, p8v p8vVar, osd osdVar, Function0 function0, Function0 function1, Function0 function2, Function1 function3, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        ?? r4;
        final byte b;
        float f;
        owkVar.getClass();
        ncrVar.getClass();
        p8vVar.getClass();
        osdVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(923553632);
        int i2 = i | (wceVar.h(owkVar) ? 4 : 2) | (wceVar.h(ncrVar) ? 32 : 16) | (wceVar.h(p8vVar) ? 256 : 128) | (wceVar.h(osdVar) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | 100663296;
        if (wceVar.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            final e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            final boolean z = owkVar instanceof lwk;
            pur purVarE0 = mcj.e0(wceVar);
            boolean zH = wceVar.h(purVarE0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = mcj.E(purVarE0);
                wceVar.R0(objO0);
            }
            nvm nvmVar = (nvm) objO0;
            boolean zH2 = wceVar.h(e1iVarA) | wceVar.i(z);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                final byte b2 = 0;
                objO1 = pqw.b(new Function0() { // from class: awk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        boolean z2 = false;
                        e1i e1iVar = e1iVarA;
                        boolean z3 = z;
                        switch (b3) {
                            case 0:
                                if (z3 && (e1iVar.e.d() > 0 || e1iVar.e.e() > 0)) {
                                    z2 = true;
                                }
                                return Boolean.valueOf(z2);
                            default:
                                if (z3 && e1iVar.e.d() == 0 && e1iVar.e.e() == 0) {
                                    z2 = true;
                                }
                                return Boolean.valueOf(z2);
                        }
                    }
                });
                wceVar.R0(objO1);
            }
            w5x w5xVar = (w5x) objO1;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = wceVar.i(z) | wceVar.h(purVarE0);
            Object objO2 = wceVar.o0();
            if (zI || objO2 == pk5Var) {
                objO2 = new wdj(z, purVarE0, (Continuation) null);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO2);
            boolean zH3 = wceVar.h(e1iVarA) | wceVar.i(z);
            Object objO3 = wceVar.o0();
            if (zH3 || objO3 == pk5Var) {
                final byte b3 = 1;
                objO3 = pqw.b(new Function0() { // from class: awk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b4 = b3;
                        boolean z2 = false;
                        e1i e1iVar = e1iVarA;
                        boolean z3 = z;
                        switch (b4) {
                            case 0:
                                if (z3 && (e1iVar.e.d() > 0 || e1iVar.e.e() > 0)) {
                                    z2 = true;
                                }
                                return Boolean.valueOf(z2);
                            default:
                                if (z3 && e1iVar.e.d() == 0 && e1iVar.e.e() == 0) {
                                    z2 = true;
                                }
                                return Boolean.valueOf(z2);
                        }
                    }
                });
                wceVar.R0(objO3);
            }
            mcj.p(purVarE0, ((Boolean) ((w5x) objO3).getValue()).booleanValue(), e1iVarA.j.b(), wceVar, 0);
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = b.b(0);
                wceVar.R0(objO4);
            }
            hqw hqwVar = (hqw) objO4;
            Object[] objArr = new Object[0];
            Object objO5 = wceVar.o0();
            if (objO5 == pk5Var) {
                objO5 = new guk((byte) 2);
                wceVar.R0(objO5);
            }
            hqw hqwVar2 = (hqw) al6.M0(objArr, (Function0) objO5, wceVar, 48);
            Object objO6 = wceVar.o0();
            if (objO6 == pk5Var) {
                objO6 = new qk6(hqwVar, (byte) 2);
                wceVar.R0(objO6);
            }
            Function0 function4 = (Function0) objO6;
            boolean zH4 = wceVar.h(hqwVar2);
            Object objO7 = wceVar.o0();
            if (zH4 || objO7 == pk5Var) {
                objO7 = new qk6(hqwVar2, (byte) 3);
                wceVar.R0(objO7);
            }
            Function0 function5 = (Function0) objO7;
            function4.getClass();
            function5.getClass();
            float fX0 = ((j39) wceVar.n(lm5.h)).x0(320.0f);
            uhl uhlVarN0 = al6.N0(Boolean.valueOf(z), wceVar);
            boolean zH5 = wceVar.h(e1iVarA) | wceVar.h(purVarE0) | wceVar.e(fX0);
            Object objO8 = wceVar.o0();
            if (zH5 || objO8 == pk5Var) {
                k49 k49VarB = pqw.b(new ijd(e1iVarA, function5, uhlVarN0, (byte) 12));
                objO8 = new uvk(pqw.b(new li7(k49VarB, fX0, purVarE0)), pqw.b(new xfi((Object) k49VarB, (Object) function4, (byte) 17)));
                wceVar.R0(objO8);
            }
            final uvk uvkVar = (uvk) objO8;
            egj.o(((Boolean) uvkVar.c.getValue()).booleanValue(), wceVar, 0);
            mx8 mx8Var = zfx.a;
            final long jD = py8.d.d(wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(phw.d(l7lVar, 1.0f), jD, bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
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
            boolean zH6 = wceVar.h(uvkVar);
            Object objO9 = wceVar.o0();
            if (zH6 || objO9 == pk5Var) {
                objO9 = new tvk(uvkVar, (byte) 1);
                wceVar.R0(objO9);
            }
            scj.b(0, wceVar, null, (Function0) objO9);
            o7l o7lVarX = p45.X(phw.d(l7lVar, 1.0f), nvmVar, null);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarX);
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
            boolean zBooleanValue = ((Boolean) w5xVar.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) uvkVar.c.getValue()).booleanValue();
            o7l o7lVarD0 = mcj.d0(purVarE0);
            Object objO10 = wceVar.o0();
            if (objO10 == pk5Var) {
                objO10 = new g32(hqwVar, (byte) 21);
                wceVar.R0(objO10);
            }
            o7l o7lVarY = o41.Y(cn3.n0(o7lVarD0, (Function1) objO10));
            boolean zG = wceVar.g(jD) | wceVar.h(uvkVar);
            Object objO11 = wceVar.o0();
            if (zG || objO11 == pk5Var) {
                r4 = 1;
                final ?? r5 = 1 == true ? 1 : 0;
                objO11 = new Function1() { // from class: zvk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b4 = r5;
                        uvk uvkVar2 = uvkVar;
                        long j = jD;
                        switch (b4) {
                            case 0:
                                yr9 yr9Var = (yr9) obj;
                                yr9Var.getClass();
                                yr9.o0(yr9Var, vz4.c(j, ((Number) uvkVar2.b.getValue()).floatValue()), 0L, 0L, 0.0f, null, null, 126);
                                break;
                            default:
                                yr9 yr9Var2 = (yr9) obj;
                                yr9Var2.getClass();
                                yr9.o0(yr9Var2, vz4.c(j, ((Number) uvkVar2.b.getValue()).floatValue()), 0L, 0L, 0.0f, null, null, 126);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO11);
            } else {
                r4 = 1;
            }
            o7l o7lVarJ0 = ut3.J0(yg8.x(o7lVarY, (Function1) objO11), 0.0f, y29.E, 0.0f, 0.0f, 13);
            int i3 = i2 >> 3;
            svk.a(ncrVar, function0, zBooleanValue, zBooleanValue2, o7lVarJ0, wceVar, (i3 & 14) | ((i2 >> 9) & SyslogConstants.LOG_ALERT));
            ?? K = szr.K(-1221870318, wceVar, new rk6(hqwVar2, r4));
            if (z) {
                wceVar.F0(294681095);
                Unit unit = Unit.a;
                ?? r14 = (i2 & 3670016) == 1048576 ? r4 : 0;
                Object objO12 = wceVar.o0();
                if (r14 != 0 || objO12 == pk5Var) {
                    f = Float.MAX_VALUE;
                    objO12 = new mc5(function2, null, (byte) 10);
                    wceVar.R0(objO12);
                } else {
                    f = Float.MAX_VALUE;
                }
                isg.k(wceVar, unit, (Function2) objO12);
                lwk lwkVar = (lwk) owkVar;
                tfg tfgVar = lwkVar.a;
                vok vokVar = lwkVar.b;
                Set set = lwkVar.c;
                cso csoVarO = O(wceVar);
                j42 j42Var = new j42(y29.G, r4, new b31((byte) 25));
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                b = 0;
                hvo.m(tfgVar, p8vVar, function3, osdVar, vokVar, set, new uvh(1.0f > f ? f : 1.0f, true), e1iVarA, csoVarO, j42Var, K, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 384 | (i2 & 7168), 6, 0);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                b = 0;
                if (owkVar.equals(nwk.a)) {
                    wceVar.F0(295526837);
                    K.invoke(wceVar, 6);
                    gfj.h(ut3.E0(ut3.J0(l7lVar, 0.0f, y29.G, 0.0f, 0.0f, 13), O(wceVar)), wceVar, 0);
                    wceVar.w(false);
                } else {
                    if (!owkVar.equals(mwk.a)) {
                        throw yjx.p(wceVar, 1394977927, false);
                    }
                    wceVar.F0(295867620);
                    K.invoke(wceVar, 6);
                    long j = vz4.i;
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    dl5.t(function1, ut3.E0(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), O(wceVar)), null, null, null, null, j, null, wceVar, ((i2 >> 15) & 14) | 1572864, 188);
                    wceVar = wceVar;
                    wceVar.w(false);
                }
            }
            wceVar.w(true);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            WeakHashMap weakHashMap = p530.x;
            o7l o7lVarQ = tb20.Q(o7lVarE, wsy.a(wceVar).f);
            boolean zG2 = wceVar.g(jD) | wceVar.h(uvkVar);
            Object objO13 = wceVar.o0();
            if (zG2 || objO13 == pk5Var) {
                objO13 = new Function1() { // from class: zvk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b4 = b;
                        uvk uvkVar2 = uvkVar;
                        long j2 = jD;
                        switch (b4) {
                            case 0:
                                yr9 yr9Var = (yr9) obj;
                                yr9Var.getClass();
                                yr9.o0(yr9Var, vz4.c(j2, ((Number) uvkVar2.b.getValue()).floatValue()), 0L, 0L, 0.0f, null, null, 126);
                                break;
                            default:
                                yr9 yr9Var2 = (yr9) obj;
                                yr9Var2.getClass();
                                yr9.o0(yr9Var2, vz4.c(j2, ((Number) uvkVar2.b.getValue()).floatValue()), 0L, 0L, 0.0f, null, null, 126);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO13);
            }
            rj3.a(yg8.x(o7lVarQ, (Function1) objO13), wceVar, b);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rq(owkVar, ncrVar, p8vVar, osdVar, function0, function1, function2, function3, o7lVar2, i);
        }
    }

    public static final void g(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(141304819);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ss4.i.a(new bpy(R.string.custom_route_details_change_privacy_dialog_title), new tb60(new bpy(R.string.custom_route_details_change_privacy_dialog_change_privacy_level_cta), function0), new tb60(new bpy(R.string.cancel), function1), null, null, new bpy(R.string.custom_route_details_change_privacy_dialog_description), null, function1, null, null, wceVar, (i2 << 18) & 29360128, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function1, i, (byte) 3);
        }
    }

    public static final void h(Set set, y50 y50Var, String str, t7k t7kVar, ofy ofyVar, Function1 function1, Function2 function2, tfg tfgVar, Function1 function3, Function1 function4, mac macVar, cmf cmfVar, rk5 rk5Var, int i) {
        wce wceVar;
        Function2 function5;
        set.getClass();
        ofyVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-317685945);
        int i2 = i | (wceVar2.h(set) ? 4 : 2) | (wceVar2.f(y50Var == null ? -1 : y50Var.ordinal()) ? 32 : 16) | (wceVar2.h(str) ? 256 : 128) | (wceVar2.j(t7kVar) ? 2048 : 1024) | (wceVar2.h(ofyVar) ? 16384 : 8192) | (wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.h(tfgVar) ? 8388608 : 4194304) | (wceVar2.j(function3) ? 67108864 : 33554432) | (wceVar2.j(function4) ? 536870912 : 268435456);
        int i3 = 8 | (wceVar2.j(macVar) ? 4 : 2) | (wceVar2.j(cmfVar) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            if (set.contains(qlo.HeatmapOverlay)) {
                wceVar2.F0(1926671745);
                khg.i(str, y50Var == y50.Satellite, ofyVar, cmfVar, wceVar2, ((i3 << 6) & 7168) | ((i2 >> 6) & 910));
                wceVar2.w(false);
            } else {
                wceVar2.F0(1926881243);
                wceVar2.w(false);
            }
            if (set.contains(qlo.PrecipitationOverlay)) {
                wceVar2.F0(1926947800);
                mbj.u(t7kVar, str, wceVar2, ((i2 >> 9) & 14) | ((i2 >> 3) & SyslogConstants.LOG_ALERT));
                wceVar2.w(false);
            } else {
                wceVar2.F0(1927073691);
                wceVar2.w(false);
            }
            if (set.contains(qlo.TemperatureOverlay)) {
                wceVar2.F0(1927138202);
                swi.m(t7kVar, str, wceVar2, ((i2 >> 9) & 14) | ((i2 >> 3) & SyslogConstants.LOG_ALERT));
                wceVar2.w(false);
            } else {
                wceVar2.F0(1927262171);
                wceVar2.w(false);
            }
            if (set.contains(qlo.SnowDepthOverlay)) {
                wceVar2.F0(1927324636);
                d3j.q(t7kVar, str, wceVar2, ((i2 >> 9) & 14) | ((i2 >> 3) & SyslogConstants.LOG_ALERT));
                wceVar2.w(false);
            } else {
                wceVar2.F0(1927446683);
                wceVar2.w(false);
            }
            if (!set.contains(qlo.LandBoundariesOverlay) || tfgVar.b.isEmpty()) {
                wceVar2.F0(1927750235);
                wceVar2.w(false);
            } else {
                wceVar2.F0(1927559957);
                yor.a(tfgVar, str, function3, wceVar2, ((i2 >> 21) & 14) | ((i2 >> 3) & SyslogConstants.LOG_ALERT) | ((i2 >> 18) & 896));
                wceVar2.w(false);
            }
            if (set.contains(qlo.PrivateLandsOverlay)) {
                wceVar2.F0(1927816079);
                y9r.a(str, function4, wceVar2, ((i2 >> 6) & 14) | ((i2 >> 24) & SyslogConstants.LOG_ALERT), 0);
                wceVar2.w(false);
            } else {
                wceVar2.F0(1927950619);
                wceVar2.w(false);
            }
            if (set.contains(qlo.ActiveWildfireOverlay)) {
                wceVar2.F0(1928020214);
                int i4 = i2 >> 12;
                ke.a(str, function1, function2, wceVar2, ((i2 >> 6) & 14) | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896));
                wceVar2.w(false);
            } else {
                wceVar2.F0(1928209531);
                wceVar2.w(false);
            }
            if (set.contains(qlo.FallFoliageOverlay)) {
                wceVar2.F0(1928281234);
                uac uacVar = macVar.a;
                wceVar = wceVar2;
                zvz.j(str, uacVar != null ? uacVar.a : 1, macVar.b, macVar.c, macVar.d, function2, wceVar, ((i2 >> 3) & 458752) | ((i2 >> 6) & 14));
                function5 = function2;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                function5 = function2;
                wceVar.F0(1928628155);
                wceVar.w(false);
            }
            if (set.contains(qlo.SlopeAngleOverlay)) {
                wceVar.F0(1928692046);
                swi.i(str, function5, wceVar, ((i2 >> 6) & 14) | ((i2 >> 15) & SyslogConstants.LOG_ALERT));
                wceVar.w(false);
            } else {
                wceVar.F0(1928827547);
                wceVar.w(false);
            }
            if (set.contains(qlo.HillshadeOverlay)) {
                wceVar.F0(1928890415);
                nat.n(str, function5, wceVar, ((i2 >> 6) & 14) | ((i2 >> 15) & SyslogConstants.LOG_ALERT));
                wceVar.w(false);
            } else {
                wceVar.F0(1929024955);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            function5 = function2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new igm(set, y50Var, str, t7kVar, ofyVar, function1, function5, tfgVar, function3, function4, macVar, cmfVar, i);
        }
    }

    public static final void i(meq meqVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        meqVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(576424279);
        int i2 = i | (wceVar.h(meqVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ja3 ja3Var = jy9.m;
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(yg8.n(l7lVar, jD, ejsVar), 1.0f);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar);
            }
            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarE, (lgl) objO0, kut.a(3, qy8.d.d(wceVar), false), false, null, null, function0, 28);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarB, 0.0f, y29.G, 1);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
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
            ofj ofjVar = ofj.p;
            qeq qeqVar = meqVar.c;
            String str = meqVar.a;
            ofjVar.g(new l8g(qeqVar.getIcon()), null, ut3.F0(yg8.n(l7lVar, ry8.d.d(wceVar), pwt.a), y29.D), null, null, wceVar, 48, 24);
            o7l o7lVarH1 = ut3.H0(new uvh(1.0f, true), y29.E, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH1);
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
            vlf vlfVar = vlf.u;
            wceVar = wceVar;
            vlfVar.y(new apy(str), null, null, null, riy.Size200, null, null, 2, 1, null, wceVar, 113270784, 0, 622);
            String str2 = meqVar.b;
            if (str2 == null) {
                wceVar.F0(129037965);
                wceVar.w(false);
            } else {
                wceVar.F0(129037966);
                e78.d(wceVar, phw.g(l7lVar, y29.A));
                vlfVar.I(new apy(str2), null, null, o29.d, uiy.Size200, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.w, str.concat(" link"), null, m8g.Small, l29.d, wceVar, 3072, 4);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) meqVar, (Object) function0, (Object) o7lVar2, i, (byte) 20);
        }
    }

    public static final void j(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2070519901);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            z7j.g(szr.K(-1416366794, wceVar, new fgp(function0, b)), wceVar, ((i3 >> 3) & 14) | 48);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i, (byte) 17);
        }
    }

    public static final void k(p0q p0qVar, Function0 function0, Function1 function1, Function2 function2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function2 function3;
        Function1 function4;
        Function0 function5;
        o7l o7lVar2;
        p0qVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1360659254);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(p0qVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            if (p0qVar.equals(n0q.a)) {
                wceVar.F0(1257356978);
                j((i3 >> 3) & 14, wceVar, null, function0);
                wceVar.w(false);
                function3 = function2;
                function4 = function1;
                function5 = function0;
            } else {
                if (!(p0qVar instanceof o0q)) {
                    throw yjx.p(wceVar, 1257355370, false);
                }
                wceVar.F0(1257360010);
                function3 = function2;
                l(((o0q) p0qVar).a, function0, function1, function3, wceVar, i3 & 8176);
                function5 = function0;
                function4 = function1;
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            function3 = function2;
            function4 = function1;
            function5 = function0;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p(p0qVar, function5, function4, function3, o7lVar2, i);
        }
    }

    public static final void l(tfg tfgVar, Function0 function0, Function1 function1, Function2 function2, rk5 rk5Var, int i) {
        int i2;
        Function0 function3;
        Function1 function4;
        Function2 function5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-753867952);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function3 = function0;
            i2 |= wceVar.j(function3) ? 32 : 16;
        } else {
            function3 = function0;
        }
        if ((i & 384) == 0) {
            function4 = function1;
            i2 |= wceVar.j(function4) ? 256 : 128;
        } else {
            function4 = function1;
        }
        if ((i & 3072) == 0) {
            function5 = function2;
            i2 |= wceVar.j(function5) ? 2048 : 1024;
        } else {
            function5 = function2;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.F0(1382378473);
            Iterator it = tfgVar.b.iterator();
            while (it.hasNext()) {
                qej.m((h0q) it.next(), function4, function5, null, wceVar, (i2 >> 3) & 1008);
                function4 = function1;
                function5 = function2;
            }
            wceVar.w(false);
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.permit_reminder_add_another_date);
            mx8 mx8Var = mx8.a;
            jy9Var.y(bpyVar, null, function3, null, xp3.SMALL, false, false, null, gx8.l, 0, 0, wceVar, ((i2 << 3) & 896) | 24624, 3816);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) tfgVar, (Object) function0, (Object) function1, (Object) function2, i, (byte) 25);
        }
    }

    public static final void m(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1695642273);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2 | (wceVar.f(i) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarI = hzg.i(phw.n(o7lVar, 64.0f), pwt.b(8.0f));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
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
            q8g.a(cn3.o0(i, wceVar, (i3 >> 3) & 14), null, fk3.a.a(l7l.b, jy9.g), 0L, wceVar, 56, 8);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(i, i2, o7lVar);
        }
    }

    public static final void n(pzk pzkVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        l7l l7lVar;
        ja3 ja3Var;
        qa0 qa0Var;
        wa1 wa1Var;
        vuh vuhVar;
        wce wceVar2;
        float f;
        pzkVar.getClass();
        function0.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(655166116);
        int i2 = i | (wceVar3.h(pzkVar) ? 4 : 2) | (wceVar3.j(function0) ? 32 : 16);
        if (wceVar3.t0(i2 & 1, (i2 & 19) != 18)) {
            fkq fkqVar = pzkVar.a;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarV = phw.v(phw.e(l7lVar2, 1.0f), 3);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarV, py8.d.d(wceVar3), bb20.k);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar3.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new zyp(function0, (byte) 3);
                wceVar3.R0(objO0);
            }
            o7l o7lVarH0 = ut3.H0(androidx.compose.foundation.b.c(o7lVarN, false, null, null, (Function0) objO0, 15), 0.0f, 16.0f, 1);
            h42 h42Var = al6.b;
            ja3 ja3Var2 = jy9.l;
            idu iduVarA = hdu.a(h42Var, ja3Var2, wceVar3, 0);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar2);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar3, iduVarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var4);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar3, qa0Var2);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var5);
            ekq ekqVar = fkqVar.c;
            if (ekqVar instanceof dkq) {
                wceVar3.F0(-666441811);
                wceVar2 = wceVar3;
                vuhVar = vuhVar2;
                l7lVar = l7lVar2;
                ja3Var = ja3Var2;
                wa1Var = wa1Var4;
                qa0Var = qa0Var2;
                f = 64.0f;
                oo3.h(cn3.o0(((dkq) ekqVar).a, wceVar3, 0), null, hzg.i(phw.n(l7lVar2, 64.0f), pwt.b(8.0f)).d(new tf20(ja3Var2)), null, null, 0.0f, null, wceVar2, 56, SyslogConstants.LOG_CLOCK);
                wceVar2.w(false);
            } else {
                l7lVar = l7lVar2;
                ja3Var = ja3Var2;
                qa0Var = qa0Var2;
                wa1Var = wa1Var4;
                vuhVar = vuhVar2;
                wceVar2 = wceVar3;
                f = 64.0f;
                if (!(ekqVar instanceof ckq)) {
                    throw yjx.p(wceVar2, -21500306, false);
                }
                wceVar2.F0(-21487172);
                m(((ckq) ekqVar).a, 0, wceVar2, new tf20(ja3Var));
                wceVar2.w(false);
            }
            tf20 tf20Var = new tf20(jy9.m);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o(0, wceVar2, tf20Var.d(new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true)), uq50.d0(wceVar2, fkqVar.b), pzkVar.b);
            o7l o7lVarD = phw.g(l7lVar, f).d(new tf20(ja3Var));
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarD);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, wa1Var2);
            h7z.f(wceVar2, q2qVarP2, wa1Var3);
            u.A(iHashCode2, wceVar2, wa1Var, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var5);
            wce wceVar4 = wceVar2;
            q8g.a(cn3.o0(R.drawable.ic_denali_arrow_sq, wceVar2, 0), null, phw.n(l7lVar, 24.0f), o29.d.d(wceVar2), wceVar4, 440, 0);
            wceVar = wceVar4;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(pzkVar, function0, i, (byte) 16);
        }
    }

    public static final void o(int i, rk5 rk5Var, o7l o7lVar, String str, boolean z) {
        wce wceVar;
        boolean z2;
        o7lVar.getClass();
        str.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(796407549);
        int i2 = i | (wceVar2.h(o7lVar) ? 4 : 2) | (wceVar2.h(str) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarH0 = ut3.H0(phw.v(phw.e(o7lVar, 1.0f), 3), 16.0f, 0.0f, 2);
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
            wceVar = wceVar2;
            vlf.u.I(new apy(str), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            if (z) {
                wceVar.F0(-1990883267);
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                l7l l7lVar = l7l.b;
                o7l o7lVarF2 = e78.F(wceVar, l7lVar);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                o7l o7lVarI = hzg.i(phw.n(l7lVar, 8.0f), pwt.a);
                mx8 mx8Var = zfx.a;
                sy8 sy8Var = sy8.d;
                rj3.a(yg8.n(o7lVarI, sy8Var.d(wceVar), bb20.k), wceVar, 0);
                o7l o7lVarJ0 = ut3.J0(l7lVar, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                String strD0 = uq50.d0(wceVar, R.string.plus_ed_item_complete);
                long jD = sy8Var.d(wceVar);
                uiy uiyVar = uiy.Size100;
                ((uat) uiyVar.getFontStyle().getFont()).getClass();
                bb20.b(strD0, o7lVarJ0, new ioy(jD, al6.k0(wceVar, uiyVar.getSize()), ((uat) uiyVar.getFontStyle().getFont()).b, new crd(0), hzg.Z(uiyVar.getFontStyle().getFont()), 0L, null, 0, 0L, null, null, 0, 16777168), null, 0, false, 0, 0, null, wceVar, 48, 1016);
                wceVar = wceVar;
                z2 = true;
                wceVar.w(true);
                wceVar.w(false);
            } else {
                z2 = true;
                wceVar.F0(-1989697393);
                wceVar.w(false);
            }
            wceVar.w(z2);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dt9(o7lVar, str, z, i);
        }
    }

    public static final void p(boolean z, Function2 function2, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-642000585);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function2) ? 32 : 16;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objA = w5j.a(wceVar);
            if (objA == null) {
                wceVar.F0(1512740606);
                objA = x5j.a(wceVar);
            } else {
                wceVar.F0(1512737723);
            }
            wceVar.w(false);
            if (objA == null) {
                k530.f("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zH = wceVar.h(objA);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                yul yulVar = objA instanceof yul ? (yul) objA : null;
                xul navigationEventDispatcher = yulVar != null ? yulVar.getNavigationEventDispatcher() : null;
                i4o i4oVar = objA instanceof i4o ? (i4o) objA : null;
                objO0 = new rx2(navigationEventDispatcher, i4oVar != null ? i4oVar.getOnBackPressedDispatcher() : null);
                wceVar.R0(objO0);
            }
            rx2 rx2Var = (rx2) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = isg.y(h.b, wceVar);
                wceVar.R0(objO1);
            }
            to6 to6Var = (to6) objO1;
            long j = wceVar.T;
            boolean zH2 = wceVar.h(rx2Var) | wceVar.g(j);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                objO2 = new wj5(to6Var, new xyq(objA, j));
                wceVar.R0(objO2);
            }
            wj5 wj5Var = (wj5) objO2;
            wceVar.F0(-348514256);
            boolean zJ = wceVar.j(wj5Var) | wceVar.j(function2);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new o0o(wj5Var, function2, (byte) 25);
                wceVar.R0(objO3);
            }
            wceVar.l0((Function0) objO3);
            Boolean boolValueOf = Boolean.valueOf(z);
            int i3 = i2 & 14;
            boolean zJ2 = wceVar.j(wj5Var) | (i3 == 4);
            Object objO4 = wceVar.o0();
            if (zJ2 || objO4 == pk5Var) {
                objO4 = new le2((Object) wj5Var, z, (byte) 7);
                wceVar.R0(objO4);
            }
            d0f.l(boolValueOf, wj5Var, null, (Function1) objO4, wceVar, i3);
            boolean zJ3 = wceVar.j(rx2Var) | wceVar.j(wj5Var);
            Object objO5 = wceVar.o0();
            if (zJ3 || objO5 == pk5Var) {
                objO5 = new yyq(rx2Var, wj5Var, b);
                wceVar.R0(objO5);
            }
            isg.e(rx2Var, wj5Var, (Function1) objO5, wceVar);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zyq(z, function2, i);
        }
    }

    public static final void q(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1853539728);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-684048549, wceVar, new lus((byte) 4)), wceVar, 48, 1);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01db  */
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
    public static final void r(mex mexVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        pk5 pk5Var;
        boolean zJ;
        Object objO0;
        mexVar.getClass();
        boolean z = mexVar.a;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2054604385);
        int i2 = i | (wceVar.h(mexVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            w1z w1zVarV = rzi.V(wceVar);
            Unit unit = Unit.a;
            boolean z2 = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO1 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z2 || objO1 == pk5Var2) {
                objO1 = new h7x(mexVar, function0, null, b);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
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
            jy9Var.y(new apy("Refresh Map Styles"), null, function0, phw.e(l7lVar, 1.0f), null, !z, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 3120, 4048);
            lex lexVar = mexVar.b;
            if (z) {
                wceVar.F0(554384725);
                hct.k.g(0, 2, wceVar, null, z19.d);
                wceVar.w(false);
            } else if (lexVar == null) {
                wceVar.F0(554387209);
                u("No style data captured yet — tap Refresh", wceVar, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(6247447);
                v(0, wceVar, lexVar.a, lexVar.b);
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                apy apyVar = new apy("Copy Style Composition Report");
                boolean zJ2 = wceVar.j(w1zVarV) | wceVar.j(lexVar);
                Object objO2 = wceVar.o0();
                if (zJ2) {
                    pk5Var = pk5Var2;
                } else {
                    pk5Var = pk5Var2;
                    if (objO2 == pk5Var) {
                    }
                    pk5 pk5Var3 = pk5Var;
                    jy9Var.y(apyVar, null, (Function0) objO2, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                    jy9Var.y(new apy("Print Map Styles to Log"), null, function1, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, (i2 & 896) | 3120, 4080);
                    u("Tap a card to expand it; long-press to copy it.", wceVar, 6);
                    zJ = wceVar.j(w1zVarV);
                    objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var3) {
                        esu esuVar = new esu(1, w1zVarV, w1z.class, "card", "card(Lcom/alltrails/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 28);
                        wceVar.R0(esuVar);
                        objO0 = esuVar;
                    }
                    c(lexVar, (Function1) ((dfh) objO0), wceVar, 0);
                    d(lexVar, wceVar, 0);
                    wceVar.w(false);
                }
                objO2 = new ycv((Object) w1zVarV, (Object) lexVar, (byte) 19);
                wceVar.R0(objO2);
                pk5 pk5Var4 = pk5Var;
                jy9Var.y(apyVar, null, (Function0) objO2, o7lVarE2, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                jy9Var.y(new apy("Print Map Styles to Log"), null, function1, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, (i2 & 896) | 3120, 4080);
                u("Tap a card to expand it; long-press to copy it.", wceVar, 6);
                zJ = wceVar.j(w1zVarV);
                objO0 = wceVar.o0();
                if (zJ) {
                    esu esuVar2 = new esu(1, w1zVarV, w1z.class, "card", "card(Lcom/alltrails/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 28);
                    wceVar.R0(esuVar2);
                    objO0 = esuVar2;
                } else {
                    esu esuVar3 = new esu(1, w1zVarV, w1z.class, "card", "card(Lcom/alltrails/debug/drawer/toolboxes/map/cards/CardUi;)V", 0, (byte) 28);
                    wceVar.R0(esuVar3);
                    objO0 = esuVar3;
                }
                c(lexVar, (Function1) ((dfh) objO0), wceVar, 0);
                d(lexVar, wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) mexVar, (Object) function0, (Object) function1, i, (byte) 17);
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
    public static final void s(w6y w6yVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        ss4 ss4Var = ss4.i;
        w6yVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-823280063);
        int i2 = i | (wceVar.h(w6yVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = w6yVar instanceof v6y;
            be9 be9Var = be9.a;
            if (z) {
                wceVar.F0(-2072849570);
                ss4Var.k(((v6y) w6yVar).e, new tb60(w6yVar.b, function0), null, w6yVar.a, szr.K(-1204282917, wceVar, new r1x(w6yVar, (byte) 12)), function0, be9Var, null, wceVar, 1597440 | ((i2 << 12) & 458752), 132);
                wceVar.w(false);
            } else {
                wceVar.F0(-2072292686);
                u6y u6yVar = (u6y) w6yVar;
                ss4Var.a(u6yVar.f, new tb60(u6yVar.h, function1), new tb60(u6yVar.i, function0), null, null, u6yVar.g, null, function0, be9Var, null, wceVar, ((i2 << 18) & 29360128) | 100663296, 0, 600);
                wceVar = wceVar;
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) w6yVar, (Object) function0, (Object) function1, i, (byte) 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void t(final String str, final tfg tfgVar, final String str2, int i, final Function1 function1, boolean z, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        String str3;
        int i5;
        int i6;
        boolean z2;
        int i7;
        boolean z3;
        wce wceVar;
        final int i8;
        final boolean z4;
        f6s f6sVarE;
        int i9;
        boolean z5;
        int i10;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1823583957);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(tfgVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            str3 = str2;
            i4 |= wceVar2.h(str3) ? 256 : 128;
        } else {
            str3 = str2;
        }
        int i11 = i3 & 8;
        if (i11 == 0) {
            if ((i2 & 3072) == 0) {
                i5 = i;
                i4 |= wceVar2.f(i5) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                if (wceVar2.j(function1)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            i6 = i3 & 32;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (wceVar2.i(z2)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i7;
                }
                if ((74899 & i4) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i4 & 1, z3)) {
                    if (i11 != 0) {
                        i9 = 0;
                    } else {
                        i9 = i5;
                    }
                    if (i6 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    apy apyVar = new apy(str + " (" + tfgVar.b.size() + ")");
                    z2 = z5;
                    gh5 gh5VarK = szr.K(416747242, wceVar2, new ae1(tfgVar, str3, i9, function1, z5));
                    wceVar = wceVar2;
                    syi.l(apyVar, null, true, false, gh5VarK, wceVar, 28032, 2);
                    i8 = i9;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    i8 = i5;
                }
                z4 = z2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: gdk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            zfj.t(str, tfgVar, str2, i8, function1, z4, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            z2 = z;
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i4 & 1, z3)) {
                if (i11 != 0) {
                    i9 = 0;
                } else {
                    i9 = i5;
                }
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                apy apyVar2 = new apy(str + " (" + tfgVar.b.size() + ")");
                z2 = z5;
                gh5 gh5VarK2 = szr.K(416747242, wceVar2, new ae1(tfgVar, str3, i9, function1, z5));
                wceVar = wceVar2;
                syi.l(apyVar2, null, true, false, gh5VarK2, wceVar, 28032, 2);
                i8 = i9;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                i8 = i5;
            }
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: gdk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        zfj.t(str, tfgVar, str2, i8, function1, z4, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        i5 = i;
        if ((i2 & 24576) != 0) {
            if (wceVar2.j(function1)) {
                i10 = 16384;
            } else {
                i10 = 8192;
            }
            i4 |= i10;
        }
        i6 = i3 & 32;
        if (i6 != 0) {
            if ((196608 & i2) == 0) {
                z2 = z;
                if (wceVar2.i(z2)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i7;
            }
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i4 & 1, z3)) {
                if (i11 != 0) {
                    i9 = 0;
                } else {
                    i9 = i5;
                }
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                apy apyVar3 = new apy(str + " (" + tfgVar.b.size() + ")");
                z2 = z5;
                gh5 gh5VarK3 = szr.K(416747242, wceVar2, new ae1(tfgVar, str3, i9, function1, z5));
                wceVar = wceVar2;
                syi.l(apyVar3, null, true, false, gh5VarK3, wceVar, 28032, 2);
                i8 = i9;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                i8 = i5;
            }
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: gdk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        zfj.t(str, tfgVar, str2, i8, function1, z4, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 196608;
        z2 = z;
        if ((74899 & i4) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i4 & 1, z3)) {
            if (i11 != 0) {
                i9 = 0;
            } else {
                i9 = i5;
            }
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            apy apyVar4 = new apy(str + " (" + tfgVar.b.size() + ")");
            z2 = z5;
            gh5 gh5VarK4 = szr.K(416747242, wceVar2, new ae1(tfgVar, str3, i9, function1, z5));
            wceVar = wceVar2;
            syi.l(apyVar4, null, true, false, gh5VarK4, wceVar, 28032, 2);
            i8 = i9;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            i8 = i5;
        }
        z4 = z2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: gdk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    zfj.t(str, tfgVar, str2, i8, function1, z4, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void u(String str, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(122744668);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z94(str, i, (byte) 2);
        }
    }

    public static final void v(int i, rk5 rk5Var, tfg tfgVar, String str) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(862829554);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i | (wceVar.h(str) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(1178240989);
            for (z4x z4xVar : tfgVar.b) {
                apy apyVar = new apy(z4xVar.a.concat(ServerSentEventKt.COLON));
                apy apyVarF = dpy.f(z4xVar.b);
                mx8 mx8Var = zfx.a;
                syi.m(apyVar, apyVarF, o29.d, H(z4xVar.c), wceVar, 0, 0);
            }
            wceVar.w(false);
            if (StringsKt.T(str)) {
                wceVar.F0(-2128887834);
            } else {
                wceVar.F0(1178251196);
                u(str, wceVar, (i2 >> 3) & 14);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o15(tfgVar, str, i);
        }
    }

    public static final void w(final String str, final tfg tfgVar, final boolean z, rk5 rk5Var, final int i) {
        boolean z2;
        tfgVar.getClass();
        List list = tfgVar.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(323852409);
        int i2 = (wceVar.h(tfgVar) ? 32 : 16) | i;
        byte b = 1;
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            z2 = z;
            wceVar.w0();
        } else {
            if (list.isEmpty()) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b2 = 0;
                    f6sVarE.d = new Function2(str, tfgVar, z, i, b2) { // from class: hdk
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ String c;
                        public final /* synthetic */ tfg d;
                        public final /* synthetic */ boolean e;

                        {
                            this.b = b2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b3 = this.b;
                            boolean z3 = this.e;
                            tfg tfgVar2 = this.d;
                            String str2 = this.c;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    zfj.w(str2, tfgVar2, z3, rk5Var2, p45.i0(391));
                                    break;
                                default:
                                    zfj.w(str2, tfgVar2, z3, rk5Var2, p45.i0(391));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            apy apyVar = new apy(str + " (" + list.size() + ")");
            gh5 gh5VarK = szr.K(1740385562, wceVar, new xj6(tfgVar, z, b));
            z2 = z;
            syi.l(apyVar, null, z2, false, gh5VarK, wceVar, 28032, 2);
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            final byte b3 = 1;
            final boolean z3 = z2;
            f6sVarE2.d = new Function2(str, tfgVar, z3, i, b3) { // from class: hdk
                public final /* synthetic */ byte b;
                public final /* synthetic */ String c;
                public final /* synthetic */ tfg d;
                public final /* synthetic */ boolean e;

                {
                    this.b = b3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.b;
                    boolean z4 = this.e;
                    tfg tfgVar2 = this.d;
                    String str2 = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            zfj.w(str2, tfgVar2, z4, rk5Var2, p45.i0(391));
                            break;
                        default:
                            zfj.w(str2, tfgVar2, z4, rk5Var2, p45.i0(391));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final void x(e1i e1iVar, List list, Function1 function1, Function1 function2, Function0 function0, osy osyVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function1 function3;
        Function1 function4;
        Function0 function5;
        e1iVar.getClass();
        function1.getClass();
        function2.getClass();
        function0.getClass();
        osyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-85639962);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(e1iVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(list) : wceVar.j(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function3 = function1;
            i2 |= wceVar.j(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if ((i & 3072) == 0) {
            function4 = function2;
            i2 |= wceVar.j(function4) ? 2048 : 1024;
        } else {
            function4 = function2;
        }
        if ((i & 24576) == 0) {
            function5 = function0;
            i2 |= wceVar.j(function5) ? 16384 : 8192;
        } else {
            function5 = function0;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? wceVar.h(osyVar) : wceVar.j(osyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            hpw hpwVarW = oy2.W(e1iVar, wceVar, i2 & 14);
            boolean z2 = ((i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar.j(list))) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384);
            if ((458752 & i2) == 131072 || ((i2 & 262144) != 0 && wceVar.j(osyVar))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                gk gkVar = new gk(list, function3, function4, function5, osyVar, (byte) 21);
                wceVar.R0(gkVar);
                objO0 = gkVar;
            }
            p45.f(o7lVarE, e1iVar, null, null, null, hpwVarW, false, null, (Function1) objO0, wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT, 444);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) e1iVar, (Object) list, (Object) function1, (Object) function2, (Object) function0, (Object) osyVar, (Object) o7lVar, i, (byte) 15);
        }
    }

    public static final void y(Function0 function0, rk5 rk5Var, int i) {
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1618744466);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            function1 = function0;
            ss4.i.k(new bpy(R.string.trip_assistant_rate_limit_title), new tb60(new bpy(R.string.trip_assistant_rate_limit_dismiss_button), function0), null, new bpy(R.string.trip_assistant_rate_limit_description), null, function1, null, null, wceVar, (i2 << 15) & 458752, 212);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function1, i, (byte) 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:60:0x0104  */
    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0120  */
    /* JADX WARN: Code duplicated, block: B:66:0x0154  */
    /* JADX WARN: Code duplicated, block: B:68:0x0158  */
    /* JADX WARN: Code duplicated, block: B:73:0x016c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0189  */
    /* JADX WARN: Code duplicated, block: B:77:0x0194  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void z(zn5 zn5Var, Function1 function1, Function1 function2, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        f6s f6sVarE;
        vuh vuhVar;
        yn5 yn5Var;
        boolean z5;
        l7l l7lVar;
        boolean z6;
        boolean z7;
        boolean zJ;
        Object objO0;
        ln5 ln5Var;
        zn5Var.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-559418582);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(zn5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i3 |= wceVar.i(z2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                if (i4 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar);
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
                yn5Var = zn5Var.a;
                z5 = yn5Var instanceof xn5;
                l7lVar = l7l.b;
                if (z5) {
                    wceVar.F0(-193747743);
                    xn5 xn5Var = (xn5) yn5Var;
                    t2j.N(xn5Var.a, null, wceVar, 0);
                    e78.d(wceVar, phw.g(l7lVar, y29.G));
                    ln5Var = xn5Var.b;
                    if (ln5Var == null) {
                        wceVar.F0(-193520421);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-193520420);
                        oie.i(ln5Var, null, wceVar, 0);
                        jwo.t(l7lVar, y29.E, wceVar, false);
                        Unit unit = Unit.a;
                    }
                    wceVar.w(false);
                    z6 = false;
                } else if (yn5Var instanceof vn5) {
                    wceVar.F0(-193215070);
                    gdt gdtVar = ((vn5) yn5Var).a;
                    cpy title = gdtVar.getTitle();
                    cpy description = gdtVar.getDescription();
                    cpy cta = gdtVar.getCta();
                    adt adtVar = adt.Default;
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(l7lVar, ry8.d.d(wceVar), pwt.b(y29.m));
                    if ((i3 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zJ = z7 | wceVar.j(yn5Var);
                    objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new hny((Object) function2, (Object) yn5Var, (byte) 26);
                        wceVar.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    z6 = false;
                    b3j.i(title, description, cta, o7lVarN, function0, adtVar, wceVar, 196608);
                    jwo.t(l7lVar, y29.G, wceVar, false);
                } else {
                    z6 = false;
                    if (Intrinsics.f(yn5Var, wn5.a)) {
                        throw yjx.p(wceVar, 270842295, false);
                    }
                    wceVar.F0(-192486043);
                    egj.Q(null, wceVar, 0);
                    jwo.t(l7lVar, y29.G, wceVar, false);
                }
                if (z4) {
                    wceVar.F0(-192305437);
                    A(zn5Var, function1, wceVar, i3 & 126);
                    wceVar.w(z6);
                } else {
                    wceVar.F0(-192141106);
                    wceVar.w(z6);
                }
                wceVar.w(true);
            } else {
                wceVar.w0();
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new v73(zn5Var, function1, function2, o7lVar, z4, i, i2);
            }
        }
        i3 |= 24576;
        z2 = z;
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            if (i4 != 0) {
                z4 = true;
            } else {
                z4 = z2;
            }
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVar);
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
            yn5Var = zn5Var.a;
            z5 = yn5Var instanceof xn5;
            l7lVar = l7l.b;
            if (z5) {
                wceVar.F0(-193747743);
                xn5 xn5Var2 = (xn5) yn5Var;
                t2j.N(xn5Var2.a, null, wceVar, 0);
                e78.d(wceVar, phw.g(l7lVar, y29.G));
                ln5Var = xn5Var2.b;
                if (ln5Var == null) {
                    wceVar.F0(-193520421);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-193520420);
                    oie.i(ln5Var, null, wceVar, 0);
                    jwo.t(l7lVar, y29.E, wceVar, false);
                    Unit unit2 = Unit.a;
                }
                wceVar.w(false);
                z6 = false;
            } else if (yn5Var instanceof vn5) {
                wceVar.F0(-193215070);
                gdt gdtVar2 = ((vn5) yn5Var).a;
                cpy title2 = gdtVar2.getTitle();
                cpy description2 = gdtVar2.getDescription();
                cpy cta2 = gdtVar2.getCta();
                adt adtVar2 = adt.Default;
                mx8 mx8Var2 = zfx.a;
                o7l o7lVarN2 = yg8.n(l7lVar, ry8.d.d(wceVar), pwt.b(y29.m));
                if ((i3 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zJ = z7 | wceVar.j(yn5Var);
                objO0 = wceVar.o0();
                if (zJ) {
                    objO0 = new hny((Object) function2, (Object) yn5Var, (byte) 26);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new hny((Object) function2, (Object) yn5Var, (byte) 26);
                    wceVar.R0(objO0);
                }
                Function0 function3 = (Function0) objO0;
                z6 = false;
                b3j.i(title2, description2, cta2, o7lVarN2, function3, adtVar2, wceVar, 196608);
                jwo.t(l7lVar, y29.G, wceVar, false);
            } else {
                z6 = false;
                if (Intrinsics.f(yn5Var, wn5.a)) {
                    throw yjx.p(wceVar, 270842295, false);
                }
                wceVar.F0(-192486043);
                egj.Q(null, wceVar, 0);
                jwo.t(l7lVar, y29.G, wceVar, false);
            }
            if (z4) {
                wceVar.F0(-192305437);
                A(zn5Var, function1, wceVar, i3 & 126);
                wceVar.w(z6);
            } else {
                wceVar.F0(-192141106);
                wceVar.w(z6);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v73(zn5Var, function1, function2, o7lVar, z4, i, i2);
        }
    }
}
