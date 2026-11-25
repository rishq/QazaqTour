package defpackage;

import android.content.res.Resources;
import android.graphics.LinearGradient;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.LocaleList;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.tasks.Task;
import io.ktor.util.date.GMTDateParser;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.crypto.Cipher;
import javax.crypto.SealedObject;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yg8 {
    public static final c56 a = new c56(12);
    public static final emv[] b = new emv[0];
    public static final f81 c = new f81(1022);

    public static final gnd A(gnd gndVar) {
        gnd gndVarG = ((omd) ((a41) ln1.z0(gndVar)).getFocusOwner()).g();
        if (gndVarG == null || !gndVarG.o) {
            return null;
        }
        return gndVarG;
    }

    public static final zis B(gnd gndVar) {
        w4n w4nVar;
        if (gndVar.o && (w4nVar = gndVar.i) != null) {
            guh guhVarT = szr.t(w4nVar);
            if (!guhVarT.h()) {
                guhVarT = null;
            }
            if (guhVarT != null) {
                return gndVar.f1(guhVarT);
            }
        }
        return zis.e;
    }

    public static final b5c C(String str) {
        str.getClass();
        b5c[] b5cVarArr = {new b5c(str)};
        y4c y4cVar = new y4c("get");
        y4cVar.a(b5cVarArr[0]);
        return y4cVar.c();
    }

    public static final gnd D(gnd gndVar) {
        boolean z = gndVar.b.o;
        if (z) {
            if (!z) {
                gmg.b("visitChildren called on an unattached node");
            }
            cil cilVar = new cil(new n7l[16]);
            n7l n7lVar = gndVar.b;
            n7l n7lVar2 = n7lVar.g;
            if (n7lVar2 == null) {
                ln1.g(cilVar, n7lVar);
            } else {
                cilVar.c(n7lVar2);
            }
            while (true) {
                int i = cilVar.d;
                if (i == 0) {
                    break;
                }
                n7l n7lVarT0 = (n7l) cilVar.n(i - 1);
                if ((n7lVarT0.e & 1024) == 0) {
                    ln1.g(cilVar, n7lVarT0);
                } else {
                    while (n7lVarT0 != null) {
                        if ((n7lVarT0.d & 1024) != 0) {
                            cil cilVar2 = null;
                            while (n7lVarT0 != null) {
                                if (n7lVarT0 instanceof gnd) {
                                    gnd gndVar2 = (gnd) n7lVarT0;
                                    if (gndVar2.b.o) {
                                        int i2 = knd.b[gndVar2.h1().ordinal()];
                                        if (i2 == 1 || i2 == 2 || i2 == 3) {
                                            return gndVar2;
                                        }
                                        if (i2 != 4) {
                                            k530.a();
                                            return null;
                                        }
                                    }
                                } else if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                    int i3 = 0;
                                    for (n7l n7lVar3 = ((du8) n7lVarT0).q; n7lVar3 != null; n7lVar3 = n7lVar3.g) {
                                        if ((n7lVar3.d & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                n7lVarT0 = n7lVar3;
                                            } else {
                                                if (cilVar2 == null) {
                                                    cilVar2 = new cil(new n7l[16]);
                                                }
                                                if (n7lVarT0 != null) {
                                                    cilVar2.c(n7lVarT0);
                                                    n7lVarT0 = null;
                                                }
                                                cilVar2.c(n7lVar3);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                n7lVarT0 = ln1.t0(cilVar2);
                            }
                            break;
                        }
                        n7lVarT0 = n7lVarT0.g;
                    }
                }
            }
        }
        return null;
    }

    public static final String E(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static ub3 F(int i, Collection collection) {
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            t7f t7fVar = (t7f) it.next();
            int iA = t7fVar.a() + i2;
            if (iA > i) {
                return t7fVar.getItem(i - i2);
            }
            i2 = iA;
        }
        wg3.m(fbu.e(i, i2, "Wanted item at ", " but there are only ", " items"));
        return null;
    }

    public static int G(Collection collection) {
        Iterator it = collection.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((t7f) it.next()).a();
        }
        return iA;
    }

    public static SecretKey H() {
        char[] cArr = {166, 173, 161, 162, 166, 167, 161, 162, 166, 167, 172, 162, 161, 166, 164, 161, 166, 167, 161};
        for (int i = 0; i < 19; i++) {
            cArr[i] = (char) (cArr[i] ^ 149);
        }
        char[] charArray = String.valueOf(cArr).toCharArray();
        char[] cArr2 = {'`', '5', '!', 'g', '>', '3', 'n', GMTDateParser.DAY_OF_MONTH};
        for (int i2 = 0; i2 < 8; i2++) {
            cArr2[i2] = (char) (cArr2[i2] ^ 'V');
        }
        return SecretKeyFactory.getInstance("PBEWithMD5AndDES").generateSecret(new PBEKeySpec(charArray, String.valueOf(cArr2).getBytes(), 1024, 128));
    }

    public static final int I(rk5 rk5Var, int i) {
        return ((Resources) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.c)).getInteger(i);
    }

    public static final boolean J(ConnectivityManager connectivityManager) {
        connectivityManager.getClass();
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo != null ? activeNetworkInfo.getState() : null) == NetworkInfo.State.CONNECTED;
    }

    public static final boolean K(gnd gndVar) {
        bvh bvhVar;
        w4n w4nVar;
        bvh bvhVar2;
        w4n w4nVar2 = gndVar.i;
        return (w4nVar2 == null || (bvhVar = w4nVar2.p) == null || !bvhVar.J() || (w4nVar = gndVar.i) == null || (bvhVar2 = w4nVar.p) == null || !bvhVar2.I()) ? false : true;
    }

    public static final ceh L(fgh fghVar) {
        fghVar.getClass();
        peh pehVarO = fghVar.o();
        if (pehVarO instanceof ceh) {
            return (ceh) pehVarO;
        }
        if (!(pehVarO instanceof igh)) {
            i1f.i(pehVarO, "Only KClass supported as classifier, got ");
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + pehVarO + " from generic non-reified function. Such functionality cannot be supported because " + pehVarO + " is erased, either specify serializer explicitly or make calling function inline with reified " + pehVarO + CoreConstants.DOT);
    }

    public static boolean M(oqp oqpVar) {
        return !c.m(oqpVar.name(), ".class", true);
    }

    public static final b5c N(List list) {
        y4c y4cVar = new y4c("literal");
        y4cVar.b.add(new b5c(list));
        return y4cVar.c();
    }

    public static final int[] O(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = uq50.g0(((vz4) list.get(i)).a);
        }
        return iArr;
    }

    public static final float[] P(List list, List list2) {
        if (list != null) {
            return CollectionsKt.J0(list);
        }
        return null;
    }

    public static final o7l Q(o7l o7lVar, boolean z, y3e y3eVar, rk5 rk5Var, int i) {
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        if (z) {
            wceVar.F0(-1312746403);
            o7lVar = (o7l) y3eVar.invoke(o7lVar, wceVar, Integer.valueOf((i & 14) | ((i >> 3) & SyslogConstants.LOG_ALERT)));
        } else {
            wceVar.F0(-1312745990);
        }
        wceVar.C();
        return o7lVar;
    }

    public static final o7l R(o7l o7lVar, Object obj, Function2 function2) {
        o7l o7lVar2;
        o7lVar.getClass();
        function2.getClass();
        return (obj == null || (o7lVar2 = (o7l) function2.invoke(o7lVar, obj)) == null) ? o7lVar : o7lVar2;
    }

    public static final String S(ceh cehVar) {
        cehVar.getClass();
        String strA = cehVar.A();
        if (strA == null) {
            strA = "<local class name not available>";
        }
        return d6e.B("Serializer for class '", strA, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n");
    }

    public static final gkg U(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = new gkg();
            wceVar.R0(objO0);
        }
        gkg gkgVar = (gkg) objO0;
        gkgVar.a(wceVar, 0);
        return gkgVar;
    }

    public static final float V(long j, float f, j39 j39Var) {
        float fC;
        long jB = qoy.b(j);
        if (soy.a(jB, 4294967296L)) {
            if (j39Var.u0() <= 1.05d) {
                return j39Var.R(j);
            }
            fC = qoy.c(j) / qoy.c(j39Var.z(f));
        } else {
            if (!soy.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = qoy.c(j);
        }
        return fC * f;
    }

    public static final void W(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(uq50.g0(j)), i, i2, 33);
        }
    }

    public static final void X(Spannable spannable, long j, j39 j39Var, int i, int i2) {
        long jB = qoy.b(j);
        if (soy.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(gmk.b(j39Var.R(j)), false), i, i2, 33);
        } else if (soy.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(qoy.c(j)), i, i2, 33);
        }
    }

    public static final void Y(Spannable spannable, w7j w7jVar, int i, int i2) {
        if (w7jVar != null) {
            ArrayList arrayList = new ArrayList(jz4.q(10, w7jVar));
            Iterator it = w7jVar.b.iterator();
            while (it.hasNext()) {
                arrayList.add(((u7j) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }

    public static final LinearGradient a(long j, long j2, List list, List list2, int i) {
        h0(list, list2);
        return new LinearGradient(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), O(list), P(list2, list), hzg.X(i));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final vo6 a0(Throwable th, Continuation continuation) {
        jlh jlhVar;
        if (continuation instanceof jlh) {
            jlhVar = (jlh) continuation;
            int i = jlhVar.i;
            if ((i & Level.ALL_INT) != 0) {
                jlhVar.i = i - Level.ALL_INT;
            } else {
                jlhVar = new jlh(continuation);
            }
        } else {
            jlhVar = new jlh(continuation);
        }
        Object obj = jlhVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jlhVar.i;
        if (i2 == 0) {
            hzg.W(obj);
            jlhVar.i = 1;
            pi9.b.dispatch(jlhVar.getContext(), new b6e(jlhVar, th, (byte) 7));
            return vo6Var;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        lr6.f();
        return null;
    }

    public static final void b(final int i, final int i2, rk5 rk5Var, final Function0 function0, boolean z) {
        final boolean z2;
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-361453782);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = (wceVar.i(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            final boolean z3 = i4 != 0 ? true : z2;
            Object objA = w5j.a(wceVar);
            if (objA == null) {
                wceVar.F0(535274673);
                objA = x5j.a(wceVar);
            } else {
                wceVar.F0(535271790);
            }
            wceVar.C();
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
            long jN = wceVar.N();
            boolean zH2 = wceVar.h(rx2Var) | wceVar.g(jN);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new vi5(new sx2(objA, jN));
                wceVar.R0(objO1);
            }
            final vi5 vi5Var = (vi5) objO1;
            wceVar.F0(-585307852);
            boolean zJ = wceVar.j(vi5Var) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO2 = wceVar.o0();
            if (zJ || objO2 == pk5Var) {
                objO2 = new sb1(vi5Var, function0, b2);
                wceVar.R0(objO2);
            }
            wceVar.l0((Function0) objO2);
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i5 = i3 & 14;
            boolean zJ2 = wceVar.j(vi5Var) | (i5 == 4);
            Object objO3 = wceVar.o0();
            if (zJ2 || objO3 == pk5Var) {
                objO3 = new Function1() { // from class: tx2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        vi5 vi5Var2 = vi5Var;
                        vi5Var2.x(z3);
                        return new vx2((y8i) obj, vi5Var2, (byte) 0);
                    }
                };
                wceVar.R0(objO3);
            }
            d0f.l(boolValueOf, vi5Var, null, (Function1) objO3, wceVar, i5);
            boolean zJ3 = wceVar.j(rx2Var) | wceVar.j(vi5Var);
            Object objO4 = wceVar.o0();
            if (zJ3 || objO4 == pk5Var) {
                objO4 = new um2(rx2Var, vi5Var, b2);
                wceVar.R0(objO4);
            }
            isg.e(rx2Var, vi5Var, (Function1) objO4, wceVar);
            wceVar.C();
            z2 = z3;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ux2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    boolean z4 = i2;
                    Function0 function1 = function0;
                    boolean z5 = z2;
                    yg8.b(iI0, z4 ? 1 : 0, (rk5) obj, function1, z5);
                    return Unit.a;
                }
            };
        }
    }

    public static final b5c b0(Function1 function1) {
        y4c y4cVar = new y4c("case");
        function1.invoke(y4cVar);
        return y4cVar.c();
    }

    public static final void c(final int i, final int i2, final u8g u8gVar, final cpy cpyVar, final boolean z, final cpy cpyVar2, final boolean z2, final Function0 function0, final u8g u8gVar2, il4 il4Var, rk5 rk5Var, final int i3, final int i4, final int i5) {
        int i6;
        cpy cpyVar3;
        boolean z3;
        cpy cpyVar4;
        boolean z4;
        Function0 function1;
        final il4 il4Var2;
        u8gVar.getClass();
        cpyVar2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-713051714);
        if ((i3 & 6) == 0) {
            i6 = (wceVar.f(i) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= wceVar.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= (i3 & 512) == 0 ? wceVar.h(u8gVar) : wceVar.j(u8gVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            cpyVar3 = cpyVar;
            i6 |= wceVar.h(cpyVar3) ? 2048 : 1024;
        } else {
            cpyVar3 = cpyVar;
        }
        if ((i3 & 24576) == 0) {
            z3 = z;
            i6 |= wceVar.i(z3) ? 16384 : 8192;
        } else {
            z3 = z;
        }
        if ((196608 & i3) == 0) {
            cpyVar4 = cpyVar2;
            i6 |= wceVar.h(cpyVar4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            cpyVar4 = cpyVar2;
        }
        if ((1572864 & i3) == 0) {
            z4 = z2;
            i6 |= wceVar.i(z4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            z4 = z2;
        }
        if ((12582912 & i3) == 0) {
            i6 |= wceVar.f(300) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= wceVar.i(true) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            function1 = function0;
            i6 |= wceVar.j(function1) ? 536870912 : 268435456;
        } else {
            function1 = function0;
        }
        int i7 = i6;
        int i8 = i4 | (wceVar.h(u8gVar2) ? 4 : 2);
        int i9 = i5 & 2048;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i4 & 48) == 0) {
            i8 |= wceVar.f(il4Var == null ? -1 : il4Var.ordinal()) ? 32 : 16;
        }
        if (wceVar.t0(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 19) == 18) ? false : true)) {
            il4 il4Var3 = i9 != 0 ? il4.Body : il4Var;
            int i10 = i7 >> 3;
            d(i, i2, z3, il4Var3 == il4.Body ? function1 : null, cpyVar2, z4, szr.K(-1064688269, wceVar, new dl4(u8gVar, cpyVar3, u8gVar2, cpyVar4, il4Var3, function1)), wceVar, (i7 & 14) | 100663296 | (i7 & SyslogConstants.LOG_ALERT) | ((i7 >> 6) & 896) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | (i10 & 29360128));
            il4Var2 = il4Var3;
        } else {
            wceVar.w0();
            il4Var2 = il4Var;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: el4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i3 | 1);
                    int iI1 = p45.i0(i4);
                    yg8.c(i, i2, u8gVar, cpyVar, z, cpyVar2, z2, function0, u8gVar2, il4Var2, (rk5) obj, iI0, iI1, i5);
                    return Unit.a;
                }
            };
        }
    }

    public static final long c0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final void d(final int i, final int i2, final boolean z, final Function0 function0, final cpy cpyVar, final boolean z2, gh5 gh5Var, rk5 rk5Var, final int i3) {
        int i4;
        wce wceVar;
        final gh5 gh5Var2;
        l7l l7lVar;
        o7l o7lVarJ0;
        ux9 ux9Var;
        int i5;
        l7l l7lVar2;
        o7l o7lVarR;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        qa0 qa0Var;
        boolean z3;
        int i6;
        o7l o7lVarA;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2075475303);
        if ((i3 & 6) == 0) {
            i4 = (wceVar2.f(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar2.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar2.h(cpyVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= wceVar2.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i3) == 0) {
            i4 |= wceVar2.f(300) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= wceVar2.i(true) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= wceVar2.j(gh5Var) ? 67108864 : 33554432;
        }
        int i7 = i4;
        if (wceVar2.t0(i7 & 1, (i7 & 38347923) != 38347922)) {
            mx8 mx8Var = zfx.a;
            long jD = cz8.d.d(wceVar2);
            long jD2 = hz8.d.d(wceVar2);
            if (!z) {
                jD = jD2;
            }
            w5x w5xVarA = qgw.a(jD, uq50.o0(300, 0, null, 6), "", wceVar2, 432, 8);
            py8 py8Var = py8.d;
            long jD3 = py8Var.d(wceVar2);
            wceVar2.F0(-134669468);
            long jD4 = py8Var.d(wceVar2);
            wceVar2.C();
            if (!z) {
                jD3 = jD4;
            }
            w5x w5xVarA2 = qgw.a(jD3, uq50.o0(300, 0, null, 6), "", wceVar2, 432, 8);
            wceVar = wceVar2;
            owt owtVarB = pwt.b(8.0f);
            String strC = cpyVar.c(wceVar, (i7 >> 12) & 14);
            zfx.b.getClass();
            float f = y29.C;
            float f2 = y29.E;
            float f3 = f / 2.0f;
            l7l l7lVar3 = l7l.b;
            if (1 > i || i > i2 - 2) {
                l7lVar = l7lVar3;
                o7lVarJ0 = l7lVar;
            } else {
                l7lVar = l7lVar3;
                o7lVarJ0 = ut3.J0(l7lVar3, f3, 0.0f, f3, 0.0f, 10);
            }
            if (i == 0) {
                o7lVarJ0 = ut3.J0(o7lVarJ0, f2, 0.0f, f3, 0.0f, 10);
            }
            if (i == i2 - 1) {
                o7lVarJ0 = ut3.J0(o7lVarJ0, f3, 0.0f, f2, 0.0f, 10);
            }
            o7l o7lVar = o7lVarJ0;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = qj3.c;
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var4 = ik5.g;
            h7z.f(wceVar, mokVar, wa1Var4);
            wa1 wa1Var5 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var6 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var6);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var7 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var7);
            if (z) {
                wceVar.F0(1157715776);
                ux9Var = null;
                i5 = 0;
                cd2.e(w(wceVar, R.dimen.standard_elevation), owtVarB, null, wceVar, 0);
                wceVar.C();
            } else {
                ux9Var = null;
                i5 = 0;
                wceVar.F0(1158111584);
                wceVar.C();
            }
            if (z2) {
                l7lVar2 = l7lVar;
                o7lVarR = ut3.R(l7lVar2, uq50.o0(300, i5, ux9Var, 6), 2);
            } else {
                l7lVar2 = l7lVar;
                o7lVarR = l7lVar2;
            }
            l7l l7lVar4 = l7lVar2;
            o7l o7lVarI = hzg.i(n(phw.g(o7lVarR, w(wceVar, R.dimen.collection_chip_height)), ((vz4) w5xVarA2.getValue()).a, owtVarB), owtVarB);
            if (function0 != null) {
                qa0Var = qa0Var2;
                wa1Var = wa1Var7;
                z3 = false;
                wa1Var2 = wa1Var4;
                wa1Var3 = wa1Var5;
                i6 = 6;
                o7lVarA = b.a(l7lVar4, null, null, true, strC, new put(0), function0);
            } else {
                wa1Var = wa1Var7;
                wa1Var2 = wa1Var4;
                wa1Var3 = wa1Var5;
                qa0Var = qa0Var2;
                z3 = false;
                i6 = 6;
                o7lVarA = l7lVar4;
            }
            o7l o7lVarC = u2j.C(ut3.G0(uq50.m(o7lVarI.d(o7lVarA), z ? 1.5f : 1.0f, ((vz4) w5xVarA.getValue()).a, owtVarB), y29.D, f), "explore_search_chip_" + i, wceVar);
            mok mokVarC = rj3.c(jy9.g, z3);
            int iHashCode2 = Long.hashCode(wceVar.N());
            q2q q2qVarP2 = wceVar.P();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var2);
            h7z.f(wceVar, q2qVarP2, wa1Var3);
            u.A(iHashCode2, wceVar, wa1Var6, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var);
            gh5Var2 = gh5Var;
            gh5Var2.invoke(fk3.a, wceVar, Integer.valueOf(i6 | ((i7 >> 21) & SyslogConstants.LOG_ALERT)));
            wceVar.z();
            wceVar.z();
        } else {
            wceVar = wceVar2;
            gh5Var2 = gh5Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: fl4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    yg8.d(i, i2, z, function0, cpyVar, z2, gh5Var2, (rk5) obj, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final String d0(Continuation continuation) {
        Object fctVar;
        if (continuation instanceof ji9) {
            return ((ji9) continuation).toString();
        }
        try {
            ect ectVar = gct.c;
            fctVar = continuation + '@' + E(continuation);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) != null) {
            fctVar = continuation.getClass().getName() + '@' + E(continuation);
        }
        return (String) fctVar;
    }

    public static final void e(u8g u8gVar, m8g m8gVar, rk5 rk5Var, int i, int i2) {
        m8g m8gVar2;
        m8g m8gVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(877575382);
        int i3 = i | (wceVar.h(u8gVar) ? 4 : 2);
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.f(m8gVar == null ? -1 : m8gVar.ordinal()) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            m8g m8gVar4 = i4 != 0 ? m8g.Medium : m8gVar;
            int iY = jg3.y(u8gVar);
            if (iY == 0) {
                wceVar.F0(382495039);
                s8g s8gVar = (s8g) u8gVar;
                m8gVar3 = m8gVar4;
                ofj.p.a(s8gVar.c(), s8gVar.b(), s8gVar.a().c(wceVar, 0), null, m8gVar3, null, wceVar, (i3 << 9) & 57344, 40);
                wceVar.C();
            } else if (iY != 1) {
                wceVar.F0(1536356498);
                wceVar.C();
                k530.a();
                return;
            } else {
                wceVar.F0(1536367962);
                wceVar.C();
                m8gVar3 = m8gVar4;
            }
            m8gVar2 = m8gVar3;
        } else {
            wceVar.w0();
            m8gVar2 = m8gVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omz((byte) 2, i, i2, u8gVar, m8gVar2);
        }
    }

    public static final vn9 e0(nn9 nn9Var) {
        nn9Var.getClass();
        int iD = h18.D(nn9Var);
        if (iD == 0) {
            return un9.a;
        }
        if (iD == 1) {
            return tn9.a;
        }
        if (iD == 2) {
            return pn9.a;
        }
        if (iD == 3) {
            return sn9.a;
        }
        if (iD == 4) {
            return new rn9(((in9) nn9Var).a());
        }
        if (iD == 5) {
            return qn9.a;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x013d  */
    /* JADX WARN: Code duplicated, block: B:74:0x016a  */
    /* JADX WARN: Code duplicated, block: B:75:0x016d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void f(pm9 pm9Var, ufx ufxVar, a8g a8gVar, Function0 function0, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        o7l o7lVar3;
        boolean z4;
        f6s f6sVarE;
        o7l o7lVarX;
        boolean z5;
        vuh vuhVar;
        m8g m8gVar;
        pm9Var.getClass();
        a8gVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(129596832);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(pm9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(ufxVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.f(a8gVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        i5 = 131072;
                    } else {
                        i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i5;
                }
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i3 & 1, z3)) {
                    o7lVarX = l7l.b;
                    if (i6 != 0) {
                        o7lVar3 = o7lVarX;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (z5) {
                        owt owtVar = pwt.a;
                        owtVar.getClass();
                        o7lVarX = isg.X(o7lVarX, 4.0f, owtVar, false, 28);
                    }
                    o7l o7lVarB = u2j.B(phw.k(p(phw.k(m(hzg.i(wq4.a(o7lVar3.d(o7lVarX), x7g.b.a().a()), pwt.a), new wrw(ufxVar.a(wceVar, (i3 >> 3) & 14).a), null, 1.0f, 2), a8gVar.m12getVisualSizeD9Ej5fM()), function0, wceVar), a8gVar.m10getAccessibleSizeD9Ej5fM()), new un8((Object) pm9Var, (byte) 6), wceVar, 0);
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode = Long.hashCode(wceVar.N());
                    q2q q2qVarP = wceVar.P();
                    o7l o7lVarF = e78.F(wceVar, o7lVarB);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    int i7 = i3;
                    evg evgVar = evg.i;
                    if (km9.a[a8gVar.ordinal()] == 1) {
                        m8gVar = m8g.Small;
                    } else {
                        m8gVar = m8g.Medium;
                    }
                    evgVar.C(pm9Var, m8gVar, null, null, wceVar, (i7 & 14) | 24576, 12);
                    wceVar.z();
                    z4 = z5;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    z4 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new j71(pm9Var, ufxVar, a8gVar, function0, o7lVar3, z4, i, i2);
                }
            }
            i3 |= 196608;
            z2 = z;
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                o7lVarX = l7l.b;
                if (i6 != 0) {
                    o7lVar3 = o7lVarX;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (z5) {
                    owt owtVar2 = pwt.a;
                    owtVar2.getClass();
                    o7lVarX = isg.X(o7lVarX, 4.0f, owtVar2, false, 28);
                }
                o7l o7lVarB2 = u2j.B(phw.k(p(phw.k(m(hzg.i(wq4.a(o7lVar3.d(o7lVarX), x7g.b.a().a()), pwt.a), new wrw(ufxVar.a(wceVar, (i3 >> 3) & 14).a), null, 1.0f, 2), a8gVar.m12getVisualSizeD9Ej5fM()), function0, wceVar), a8gVar.m10getAccessibleSizeD9Ej5fM()), new un8((Object) pm9Var, (byte) 6), wceVar, 0);
                mok mokVarC2 = rj3.c(jy9.g, false);
                int iHashCode2 = Long.hashCode(wceVar.N());
                q2q q2qVarP2 = wceVar.P();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarB2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                int i8 = i3;
                evg evgVar2 = evg.i;
                if (km9.a[a8gVar.ordinal()] == 1) {
                    m8gVar = m8g.Small;
                } else {
                    m8gVar = m8g.Medium;
                }
                evgVar2.C(pm9Var, m8gVar, null, null, wceVar, (i8 & 14) | 24576, 12);
                wceVar.z();
                z4 = z5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(pm9Var, ufxVar, a8gVar, function0, o7lVar3, z4, i, i2);
            }
        }
        i3 |= 24576;
        o7lVar2 = o7lVar;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                if (wceVar.i(z2)) {
                    i5 = 131072;
                } else {
                    i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i5;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                o7lVarX = l7l.b;
                if (i6 != 0) {
                    o7lVar3 = o7lVarX;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i4 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (z5) {
                    owt owtVar3 = pwt.a;
                    owtVar3.getClass();
                    o7lVarX = isg.X(o7lVarX, 4.0f, owtVar3, false, 28);
                }
                o7l o7lVarB3 = u2j.B(phw.k(p(phw.k(m(hzg.i(wq4.a(o7lVar3.d(o7lVarX), x7g.b.a().a()), pwt.a), new wrw(ufxVar.a(wceVar, (i3 >> 3) & 14).a), null, 1.0f, 2), a8gVar.m12getVisualSizeD9Ej5fM()), function0, wceVar), a8gVar.m10getAccessibleSizeD9Ej5fM()), new un8((Object) pm9Var, (byte) 6), wceVar, 0);
                mok mokVarC3 = rj3.c(jy9.g, false);
                int iHashCode3 = Long.hashCode(wceVar.N());
                q2q q2qVarP3 = wceVar.P();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarB3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC3, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                int i9 = i3;
                evg evgVar3 = evg.i;
                if (km9.a[a8gVar.ordinal()] == 1) {
                    m8gVar = m8g.Small;
                } else {
                    m8gVar = m8g.Medium;
                }
                evgVar3.C(pm9Var, m8gVar, null, null, wceVar, (i9 & 14) | 24576, 12);
                wceVar.z();
                z4 = z5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(pm9Var, ufxVar, a8gVar, function0, o7lVar3, z4, i, i2);
            }
        }
        i3 |= 196608;
        z2 = z;
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            o7lVarX = l7l.b;
            if (i6 != 0) {
                o7lVar3 = o7lVarX;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i4 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (z5) {
                owt owtVar4 = pwt.a;
                owtVar4.getClass();
                o7lVarX = isg.X(o7lVarX, 4.0f, owtVar4, false, 28);
            }
            o7l o7lVarB4 = u2j.B(phw.k(p(phw.k(m(hzg.i(wq4.a(o7lVar3.d(o7lVarX), x7g.b.a().a()), pwt.a), new wrw(ufxVar.a(wceVar, (i3 >> 3) & 14).a), null, 1.0f, 2), a8gVar.m12getVisualSizeD9Ej5fM()), function0, wceVar), a8gVar.m10getAccessibleSizeD9Ej5fM()), new un8((Object) pm9Var, (byte) 6), wceVar, 0);
            mok mokVarC4 = rj3.c(jy9.g, false);
            int iHashCode4 = Long.hashCode(wceVar.N());
            q2q q2qVarP4 = wceVar.P();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarB4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC4, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            int i10 = i3;
            evg evgVar4 = evg.i;
            if (km9.a[a8gVar.ordinal()] == 1) {
                m8gVar = m8g.Small;
            } else {
                m8gVar = m8g.Medium;
            }
            evgVar4.C(pm9Var, m8gVar, null, null, wceVar, (i10 & 14) | 24576, 12);
            wceVar.z();
            z4 = z5;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j71(pm9Var, ufxVar, a8gVar, function0, o7lVar3, z4, i, i2);
        }
    }

    public static final long g(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = fuu.a;
        return jFloatToRawIntBits;
    }

    public static final ekg h(gkg gkgVar, float f, float f2, dkg dkgVar, String str, rk5 rk5Var, int i, int i2) {
        if ((i2 & 8) != 0) {
            str = "FloatAnimation";
        }
        return i(gkgVar, Float.valueOf(f), Float.valueOf(f2), szr.e, dkgVar, str, rk5Var, (i & 1022) | 32768 | ((i << 3) & 458752), 0);
    }

    public static final void h0(List list, List list2) {
        if (list2 == null) {
            if (list.size() >= 2) {
                return;
            }
            k530.l("colors must have length of at least 2 if colorStops is omitted.");
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            k530.l("colors and colorStops arguments must have equal length.");
        }
    }

    public static final ekg i(gkg gkgVar, Number number, Number number2, o210 o210Var, dkg dkgVar, String str, rk5 rk5Var, int i, int i2) {
        gkg gkgVar2;
        final Number number3;
        final Number number4;
        final dkg dkgVar2;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            gkgVar2 = gkgVar;
            number3 = number;
            number4 = number2;
            dkgVar2 = dkgVar;
            ekg ekgVar = new ekg(gkgVar2, number3, number4, o210Var, dkgVar2);
            wceVar.R0(ekgVar);
            objO0 = ekgVar;
        } else {
            gkgVar2 = gkgVar;
            number3 = number;
            number4 = number2;
            dkgVar2 = dkgVar;
        }
        final ekg ekgVar2 = (ekg) objO0;
        boolean z = true;
        boolean z2 = ((((i & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar.j(number3)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && wceVar.j(number4)) || (i & 384) == 256);
        if ((((57344 & i) ^ 24576) <= 16384 || !wceVar.j(dkgVar2)) && (i & 24576) != 16384) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objO1 = wceVar.o0();
        if (z3 || objO1 == pk5Var) {
            objO1 = new Function0() { // from class: hkg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ekg ekgVar3 = ekgVar2;
                    Number number5 = ekgVar3.b;
                    Number number6 = number3;
                    boolean zEquals = number6.equals(number5);
                    Number number7 = number4;
                    if (!zEquals || !number7.equals(ekgVar3.c)) {
                        ekgVar3.b = number6;
                        ekgVar3.c = number7;
                        ekgVar3.f = new aey(dkgVar2, ekgVar3.d, number6, number7, null);
                        ((nqw) ekgVar3.j.b).setValue(Boolean.TRUE);
                        ekgVar3.g = false;
                        ekgVar3.h = true;
                    }
                    return Unit.a;
                }
            };
            wceVar.R0(objO1);
        }
        wceVar.l0((Function0) objO1);
        boolean zJ = wceVar.j(gkgVar2);
        Object objO2 = wceVar.o0();
        if (zJ || objO2 == pk5Var) {
            objO2 = new um2(gkgVar2, ekgVar2, (byte) 9);
            wceVar.R0(objO2);
        }
        isg.f(ekgVar2, (Function1) objO2, wceVar);
        return ekgVar2;
    }

    public static final Object i0(lvp lvpVar) {
        lvpVar.getClass();
        if (lvpVar instanceof kvp) {
            return ((kvp) lvpVar).a;
        }
        return null;
    }

    public static final Object j(wv3 wv3Var, Continuation continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        byte b2 = 0;
        d74Var.i(new hlh(wv3Var, b2));
        wv3Var.n0(new ilh(d74Var, b2));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static final Object k(Task task, yk6 yk6Var) throws Exception {
        if (!task.isComplete()) {
            d74 d74Var = new d74(1, ozg.b(yk6Var));
            d74Var.q();
            task.addOnCompleteListener(og9.c, new ilh(d74Var, (byte) 3));
            Object objO = d74Var.o();
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            return objO;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }

    public static final Object l(wv3 wv3Var, Continuation continuation) {
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        d74Var.i(new hlh(wv3Var, (byte) 1));
        wv3Var.n0(new yuf(d74Var, (byte) 2));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    public static o7l m(o7l o7lVar, yl3 yl3Var, owt owtVar, float f, int i) {
        rwv rwvVar = owtVar;
        if ((i & 2) != 0) {
            rwvVar = bb20.k;
        }
        rwv rwvVar2 = rwvVar;
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        return o7lVar.d(new ny2(0L, yl3Var, f, rwvVar2, 1));
    }

    public static final o7l n(o7l o7lVar, long j, rwv rwvVar) {
        return o7lVar.d(new ny2(j, null, 1.0f, rwvVar, 2));
    }

    public static final Set o(emv emvVar) {
        emvVar.getClass();
        if (emvVar instanceof wu3) {
            return ((wu3) emvVar).a();
        }
        HashSet hashSet = new HashSet(emvVar.e());
        int iE = emvVar.e();
        for (int i = 0; i < iE; i++) {
            hashSet.add(emvVar.f(i));
        }
        return hashSet;
    }

    public static final o7l p(o7l o7lVar, Function0 function0, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        boolean zB = ((lxm) wceVar.n(rwm.b())).b();
        String strD0 = uq50.d0(wceVar, R.string.accessibility_download_indicator_button);
        String strD1 = uq50.d0(wceVar, R.string.accessibility_download_indicator_button_action);
        boolean zH = wceVar.h(strD0);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            objO0 = new uk(strD0, (byte) 22);
            wceVar.R0(objO0);
        }
        o7l o7lVarC = yhv.c(o7lVar, false, (Function1) objO0);
        lut lutVarA = kut.a(7, 0L, false);
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = u.d(wceVar);
        }
        return b.a(o7lVarC, (lgl) objO1, lutVarA, zB, strD1, new put(0), function0);
    }

    public static final emv[] q(List list) {
        emv[] emvVarArr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (emvVarArr = (emv[]) list.toArray(new emv[0])) == null) ? b : emvVarArr;
    }

    public static uhl r() {
        return androidx.compose.runtime.b.d(Unit.a, jy9.B);
    }

    public static final void s(q qVar, q810 q810Var, Function1 function1, String str, Function1 function2, Function1 function3) {
        q810Var.getClass();
        voi voiVar = new voi((Object) new xh("UiAlertDialogFragment", qVar, new hpg((byte) 27), new aaj((byte) 3), new k5a(function2, (byte) 16)), (Object) new xh("UiAlertSnackbarDialogFragment", qVar, new hpg((byte) 28), new aaj((byte) 4), new i4g(function2, function3, (byte) 2)), (Object) qVar, (byte) 3);
        un8 un8Var = new un8(qVar);
        oh4 oh4VarB = q810Var.b(str, new hny((Object) q810Var, (Object) function1, (byte) 25));
        ln1.f0(vbh.B(qVar.getLifecycle()), null, null, new p23(un8Var, k7i.RESUMED, (ycd) oh4VarB, (Continuation) null, (Object) voiVar, (byte) 6), 3);
    }

    public static final lvp t(Object obj) {
        return obj != null ? new kvp(obj) : new jvp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object u(fm5 fm5Var, bor borVar) {
        if (!((n7l) fm5Var).b.o) {
            gmg.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        q2q q2qVar = (q2q) ln1.y0(fm5Var).C;
        q2qVar.getClass();
        return hzg.N(q2qVar, borVar);
    }

    public static Serializable v(SealedObject sealedObject) {
        try {
            Cipher cipher = Cipher.getInstance("PBEWithMD5AndDES/CBC/PKCS5Padding");
            cipher.init(2, H());
            return (Serializable) sealedObject.getObject(cipher);
        } catch (Exception e) {
            y.i("CryptoUtil", "decode", e);
            return null;
        }
    }

    public static final float w(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        return ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDimension(i) / ((j39) wceVar.n(lm5.h)).b();
    }

    public static final o7l x(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new sr9(function1));
    }

    public static final o7l y(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new bs9(function1));
    }

    public static final o7l z(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new cs9(function1));
    }

    public zmh T(zmh zmhVar) {
        zmhVar.getClass();
        return zmhVar;
    }

    public abstract void Z(fzq fzqVar);

    public abstract void f0(fzq fzqVar);

    public abstract void g0(fzq fzqVar);
}
