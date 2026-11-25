package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.airbnb.lottie.LottieAnimationView;
import com.alltrails.alltrails.R;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DispatchException;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class al6 implements taa, bl5 {
    public static final jy9 f;
    public static final hct g;
    public static final ofj h;
    public static final vlf i;
    public static final pq8 j;
    public static final pq8 k;
    public static final pq8 l;
    public static final pq8 m;
    public static final pq8 n;
    public static final pq8 o;
    public static final pq8 p;
    public static final pq8 s;
    public static final pq8 t;
    public final /* synthetic */ byte a;
    public static final h42 b = new h42(1);
    public static final h42 c = new h42(0);
    public static final g42 d = new g42(1);
    public static final g42 e = new g42(0);
    public static final m9a q = new m9a(false);
    public static final m9a r = new m9a(true);

    static {
        byte b2 = 25;
        f = new jy9(b2);
        g = new hct(b2);
        h = new ofj(b2);
        i = new vlf(b2);
        byte b3 = 4;
        j = new pq8("UNDEFINED", b3);
        k = new pq8("REUSABLE_CLAIMED", b3);
        l = new pq8("COMPLETING_ALREADY", b3);
        m = new pq8("COMPLETING_WAITING_CHILDREN", b3);
        n = new pq8("COMPLETING_RETRY", b3);
        o = new pq8("TOO_LATE_TO_CANCEL", b3);
        p = new pq8("SEALED", b3);
        s = new pq8("NONE", b3);
        t = new pq8("PENDING", b3);
    }

    public /* synthetic */ al6(byte b2) {
        this.a = b2;
    }

    public static void A0(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = (i2 - i4) / (iArr.length + 1);
        if (z) {
            float f2 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i6 = iArr[length2];
                iArr2[length2] = Math.round(f2);
                f2 += i6 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f3 = length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f3);
            f3 += i8 + length;
            i3++;
            i7++;
        }
    }

    public static final File B0(Context context, String str) {
        str.getClass();
        return a930.B(context, str.concat(".preferences_pb"));
    }

    public static boolean C0(int i2, Parcel parcel) {
        a1(parcel, i2, 4);
        return parcel.readInt() != 0;
    }

    public static byte D0(int i2, Parcel parcel) {
        a1(parcel, i2, 4);
        return (byte) parcel.readInt();
    }

    public static float E0(int i2, Parcel parcel) {
        a1(parcel, i2, 4);
        return parcel.readFloat();
    }

    public static IBinder F0(int i2, Parcel parcel) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iI0);
        return strongBinder;
    }

    public static int G0(int i2, Parcel parcel) {
        a1(parcel, i2, 4);
        return parcel.readInt();
    }

    public static long H0(int i2, Parcel parcel) {
        a1(parcel, i2, 8);
        return parcel.readLong();
    }

    /* JADX WARN: Code duplicated, block: B:170:0x02a1  */
    public static final void I(final Function0 function0, final o7l o7lVar, final boolean z, sl8 sl8Var, final rwv rwvVar, final pl8 pl8Var, final aso asoVar, final gh5 gh5Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        sl8 sl8VarB;
        rwv rwvVar2;
        final sl8 sl8Var2;
        float f2;
        boolean z2;
        hb1 hb1Var;
        boolean zJ;
        Object objO0;
        hb1 hb1Var2;
        byte b2;
        ue1 ue1Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1084573925);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(null) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                sl8VarB = sl8Var;
                int i5 = wceVar.h(sl8VarB) ? 16384 : 8192;
                i4 |= i5;
            } else {
                sl8VarB = sl8Var;
            }
            i4 |= i5;
        } else {
            sl8VarB = sl8Var;
        }
        if ((i2 & 196608) == 0) {
            rwvVar2 = rwvVar;
            i4 |= wceVar.h(rwvVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            rwvVar2 = rwvVar;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            i4 |= wceVar.h(null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= wceVar.h(pl8Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= wceVar.h(asoVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= wceVar.j(gh5Var) ? 536870912 : 268435456;
        }
        boolean z3 = true;
        if (wceVar.t0(i4 & 1, (i4 & 306783379) != 306783378)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                }
            } else if ((i3 & 16) != 0) {
                sl8VarB = bq3.b(0.0f, 0.0f, wceVar, 196608, 31);
                i4 &= -57345;
            }
            sl8 sl8Var3 = sl8VarB;
            wceVar.x();
            wceVar.F0(497721888);
            Object objO1 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO1 == pk5Var) {
                objO1 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO1;
            wceVar.C();
            int i6 = i4 >> 6;
            pl8Var.getClass();
            wceVar.F0(-2133647540);
            uhl uhlVarN0 = N0(new vz4(z ? pl8Var.b : pl8Var.d), wceVar);
            wceVar.C();
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new ij((byte) 15);
                wceVar.R0(objO2);
            }
            o7l o7lVarC = yhv.c(o7lVar, false, (Function1) objO2);
            wceVar.F0(-655254499);
            uhl uhlVarN1 = N0(new vz4(z ? pl8Var.a : pl8Var.c), wceVar);
            wceVar.C();
            long j2 = ((vz4) uhlVarN1.getValue()).a;
            int i7 = i4;
            long jC = vz4.c(((vz4) uhlVarN0.getValue()).a, 1.0f);
            if (sl8Var3 == null) {
                wceVar.F0(498128545);
                wceVar.C();
                uhlVarN0 = uhlVarN0;
                lglVar = lglVar;
                sl8Var3 = sl8Var3;
                j2 = j2;
                i7 = i7;
                ue1Var = null;
                b2 = 0;
            } else {
                wceVar.F0(1401541984);
                wceVar.F0(-1588756907);
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new SnapshotStateList();
                    wceVar.R0(objO3);
                }
                SnapshotStateList snapshotStateList = (SnapshotStateList) objO3;
                boolean zH = wceVar.h(lglVar);
                Object objO4 = wceVar.o0();
                if (zH || objO4 == pk5Var) {
                    objO4 = new oa0((Object) lglVar, (Object) snapshotStateList, (Continuation) null, (byte) 14);
                    wceVar.R0(objO4);
                }
                isg.k(wceVar, lglVar, (Function2) objO4);
                fvg fvgVar = (fvg) CollectionsKt.f0(snapshotStateList);
                if (!z) {
                    f2 = sl8Var3.c;
                } else if (fvgVar instanceof c4r) {
                    f2 = sl8Var3.b;
                } else if (fvgVar instanceof q1g) {
                    f2 = sl8Var3.d;
                } else {
                    f2 = fvgVar instanceof xld ? sl8Var3.e : sl8Var3.a;
                }
                float f3 = f2;
                Object objO5 = wceVar.o0();
                if (objO5 == pk5Var) {
                    objO5 = new hb1(new fp9(f3), szr.g, null, 12);
                    wceVar.R0(objO5);
                }
                hb1 hb1Var3 = (hb1) objO5;
                fp9 fp9Var = new fp9(f3);
                boolean zJ2 = wceVar.j(hb1Var3) | wceVar.e(f3);
                if (((i6 & 14) ^ 6) > 4) {
                    z2 = z;
                    if (wceVar.i(z2)) {
                        hb1Var = hb1Var3;
                    }
                    boolean z4 = z | zJ2;
                    if ((((i6 & 896) ^ 384) > 256 || !wceVar.h(sl8Var3)) && (i6 & 384) != 256) {
                    }
                    zJ = z4 | z3 | wceVar.j(fvgVar);
                    objO0 = wceVar.o0();
                    if (!zJ || objO0 == pk5Var) {
                        hb1Var2 = hb1Var;
                        b2 = 0;
                        rl8 rl8Var = new rl8(hb1Var2, f3, z2, sl8Var3, fvgVar, null);
                        wceVar.R0(rl8Var);
                        objO0 = rl8Var;
                    } else {
                        hb1Var2 = hb1Var;
                        b2 = 0;
                    }
                    isg.k(wceVar, fp9Var, (Function2) objO0);
                    ue1Var = hb1Var2.c;
                    wceVar.C();
                    wceVar.C();
                } else {
                    z2 = z;
                }
                hb1Var = hb1Var3;
                boolean z5 = (i6 & 6) == 4;
                boolean z6 = z5 | zJ2;
                z3 = ((i6 & 896) ^ 384) > 256 ? false : false;
                zJ = z6 | z3 | wceVar.j(fvgVar);
                objO0 = wceVar.o0();
                if (zJ) {
                    hb1Var2 = hb1Var;
                    b2 = 0;
                    rl8 rl8Var2 = new rl8(hb1Var2, f3, z2, sl8Var3, fvgVar, null);
                    wceVar.R0(rl8Var2);
                    objO0 = rl8Var2;
                } else {
                    hb1Var2 = hb1Var;
                    b2 = 0;
                    rl8 rl8Var3 = new rl8(hb1Var2, f3, z2, sl8Var3, fvgVar, null);
                    wceVar.R0(rl8Var3);
                    objO0 = rl8Var3;
                }
                isg.k(wceVar, fp9Var, (Function2) objO0);
                ue1Var = hb1Var2.c;
                wceVar.C();
                wceVar.C();
            }
            eo1.i(function0, o7lVarC, z, rwvVar2, j2, jC, ue1Var != null ? ((fp9) ((nqw) ue1Var.c).getValue()).b : 0.0f, lglVar, szr.K(-20345758, wceVar, new oq3(uhlVarN0, asoVar, gh5Var, b2)), wceVar, (i7 & 14) | 805306368 | (i7 & 896) | (i6 & 7168) | (i7 & 3670016));
            sl8Var2 = sl8Var3;
        } else {
            wceVar.w0();
            sl8Var2 = sl8VarB;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: pq3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    al6.I(function0, o7lVar, z, sl8Var2, rwvVar, pl8Var, asoVar, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static int I0(int i2, Parcel parcel) {
        return (i2 & (-65536)) != -65536 ? (char) (i2 >> 16) : parcel.readInt();
    }

    public static final mj6 J(CoroutineContext coroutineContext) {
        if (coroutineContext.get(hct.j) == null) {
            coroutineContext = coroutineContext.plus(cn3.h());
        }
        return new mj6(coroutineContext);
    }

    public static final uhl J0(Object[] objArr, fzq fzqVar, Function0 function0, rk5 rk5Var, int i2) {
        return (uhl) K0(Arrays.copyOf(objArr, objArr.length), new fzq(new zi5((Object) fzqVar, (byte) 4), new vz(fzqVar, (byte) 24), (byte) 19), null, function0, rk5Var, ((i2 << 3) & 7168) | 384, 0);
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
    public static final void K(final z2v z2vVar, final String str, final boolean z, final int i2, final Function1 function1, final Function0 function0, final Function0 function2, final Function0 function3, final Function0 function4, final Function1 function5, final Function0 function6, final boolean z2, o7l o7lVar, final boolean z3, rk5 rk5Var, int i3) {
        wce wceVar;
        z2vVar.getClass();
        str.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1035843397);
        int i4 = i3 | (wceVar2.h(str) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.f(i2) ? 2048 : 1024) | (wceVar2.j(function1) ? 16384 : 8192) | (wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function3) ? 8388608 : 4194304) | (wceVar2.j(function4) ? 67108864 : 33554432) | (wceVar2.j(function5) ? 536870912 : 268435456);
        int i5 = (wceVar2.i(z2) ? 256 : 128) | 24624 | (wceVar2.j(function6) ? 4 : 2) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 9363) == 9362) ? false : true)) {
            Object objO0 = wceVar2.o0();
            Object obj = qk5.a;
            if (objO0 == obj) {
                objO0 = u.d(wceVar2);
            }
            final lgl lglVar = (lgl) objO0;
            final kmd kmdVar = (kmd) wceVar2.n(lm5.i);
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            long jD = py8Var.d(wceVar2);
            ry8 ry8Var = ry8.d;
            final long jP = uq50.P(1.0f, jD, ry8Var.d(wceVar2));
            boolean zI = wceVar2.i(i2 > 0);
            Object objO1 = wceVar2.o0();
            Object obj2 = objO1;
            if (zI || objO1 == obj) {
                Object obj3 = i2 > 0 ? py8Var : ry8Var;
                wceVar2.R0(obj3);
                obj2 = obj3;
            }
            final long jP2 = uq50.P(1.0f, ((ufx) obj2).a(wceVar2, 0).a, py8Var.d(wceVar2));
            wce wceVar3 = wceVar2;
            S(z, jP, o7lVar, szr.K(1868567847, wceVar3, new y3e() { // from class: hnb
                @Override // defpackage.y3e
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    jdu jduVar = (jdu) obj4;
                    rk5 rk5Var2 = (rk5) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    jduVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(jduVar) ? 4 : 2;
                    }
                    wce wceVar4 = (wce) rk5Var2;
                    if (wceVar4.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        String strD0 = uq50.d0(wceVar4, R.string.explore_search_bar_hint);
                        String strD1 = uq50.d0(wceVar4, R.string.explore_search_bar_click_label);
                        String str2 = str;
                        boolean zH = wceVar4.h(str2) | wceVar4.h(strD0);
                        Object objO2 = wceVar4.o0();
                        pk5 pk5Var = qk5.a;
                        if (zH || objO2 == pk5Var) {
                            objO2 = new uf(str2, strD0, (byte) 4);
                            wceVar4.R0(objO2);
                        }
                        l7l l7lVar = l7l.b;
                        o7l o7lVarC = yhv.c(l7lVar, false, (Function1) objO2);
                        boolean z4 = z;
                        boolean z5 = !z4;
                        lgl lglVar2 = lglVar;
                        Function1 function7 = function5;
                        o7l o7lVarA = jduVar.a(1.0f, yg8.Q(o7lVarC, z5, new pk(lglVar2, strD1, function7, false, (byte) 18), wceVar4, 0), true);
                        idu iduVarA = hdu.a(al6.b, jy9.l, wceVar4, 0);
                        int iHashCode = Long.hashCode(wceVar4.T);
                        q2q q2qVarP = wceVar4.p();
                        o7l o7lVarF = e78.F(wceVar4, o7lVarA);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar4.J0();
                        if (wceVar4.S) {
                            wceVar4.o(vuhVar);
                        } else {
                            wceVar4.U0();
                        }
                        h7z.f(wceVar4, iduVarA, ik5.g);
                        h7z.f(wceVar4, q2qVarP, ik5.f);
                        h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar4, ik5.k);
                        h7z.f(wceVar4, o7lVarF, ik5.d);
                        boolean zH2 = wceVar4.h(str2);
                        kmd kmdVar2 = kmdVar;
                        boolean zJ = zH2 | wceVar4.j(kmdVar2);
                        Function0 function8 = function3;
                        boolean zH3 = zJ | wceVar4.h(function8);
                        Object objO3 = wceVar4.o0();
                        if (zH3 || objO3 == pk5Var) {
                            objO3 = new knb(str2, kmdVar2, function8, (byte) 0);
                            wceVar4.R0(objO3);
                        }
                        a930.i(z5, (Function0) objO3, wceVar4, 0);
                        boolean zJ2 = wceVar4.j(kmdVar2);
                        Function0 function9 = function4;
                        boolean zH4 = zJ2 | wceVar4.h(function9);
                        Object objO4 = wceVar4.o0();
                        if (zH4 || objO4 == pk5Var) {
                            objO4 = new p2a(kmdVar2, function9, (byte) 10);
                            wceVar4.R0(objO4);
                        }
                        Function0 function10 = (Function0) objO4;
                        boolean zH5 = wceVar4.h(function7);
                        Object objO5 = wceVar4.o0();
                        if (zH5 || objO5 == pk5Var) {
                            objO5 = new k5a(function7, (byte) 6);
                            wceVar4.R0(objO5);
                        }
                        uq50.g(str2, function1, function10, z2vVar, (Function1) objO5, jP, z4, wceVar4, 6);
                        wceVar4.w(true);
                        if (z2 && str2.length() == 0) {
                            wceVar4.F0(-564639900);
                            v5g.g(0, wceVar4, jduVar.b(l7lVar, jy9.m), function6);
                            wceVar4.w(false);
                        } else {
                            wceVar4.F0(-564484869);
                            wceVar4.w(false);
                        }
                        isg.a(str2.length() > 0, str2.length() == 0 && !z4 && z3, function0, function2, i2, jP2, wceVar4, 0);
                    } else {
                        wceVar4.w0();
                    }
                    return Unit.a;
                }
            }), wceVar3, ((i4 >> 6) & 14) | 24960 | (i5 & 7168));
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new inb(z2vVar, str, z, i2, function1, function0, function2, function3, function4, function5, function6, z2, o7lVar, z3, i3);
        }
    }

    public static final Object K0(Object[] objArr, ctu ctuVar, String str, Function0 function0, rk5 rk5Var, int i2, int i3) {
        Object[] objArr2;
        final Object obj;
        Object objF;
        if ((i3 & 2) != 0) {
            ctuVar = dtu.a;
        }
        final ctu ctuVar2 = ctuVar;
        if ((i3 & 4) != 0) {
            str = null;
        }
        wce wceVar = (wce) rk5Var;
        long jN = wceVar.N();
        if (str == null || str.length() == 0) {
            str = Long.toString(jN, CharsKt.checkRadix(36));
            str.getClass();
        }
        final String str2 = str;
        ctuVar2.getClass();
        final iju ijuVar = (iju) wceVar.n(kju.a);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            Object objD = (ijuVar == null || (objF = ijuVar.f(str2)) == null) ? null : ctuVar2.d(objF);
            if (objD == null) {
                objD = function0.invoke();
            }
            objArr2 = objArr;
            dju djuVar = new dju(ctuVar2, ijuVar, str2, objD, objArr2);
            wceVar.R0(djuVar);
            objO0 = djuVar;
        } else {
            objArr2 = objArr;
        }
        final dju djuVar2 = (dju) objO0;
        Object objInvoke = Arrays.equals(objArr2, djuVar2.f) ? djuVar2.e : null;
        if (objInvoke == null) {
            objInvoke = function0.invoke();
        }
        boolean zJ = wceVar.j(djuVar2) | ((((i2 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar.j(ctuVar2)) || (i2 & 48) == 32) | wceVar.j(ijuVar) | wceVar.h(str2) | wceVar.j(objInvoke) | wceVar.j(objArr2);
        Object objO1 = wceVar.o0();
        if (zJ || objO1 == pk5Var) {
            final Object[] objArr3 = objArr2;
            obj = objInvoke;
            Function0 function1 = new Function0() { // from class: vxs
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws Exception {
                    boolean z;
                    dju djuVar3 = djuVar2;
                    iju ijuVar2 = djuVar3.c;
                    iju ijuVar3 = ijuVar;
                    boolean z2 = true;
                    if (ijuVar2 != ijuVar3) {
                        djuVar3.c = ijuVar3;
                        z = true;
                    } else {
                        z = false;
                    }
                    String str3 = djuVar3.d;
                    String str4 = str2;
                    if (Intrinsics.f(str3, str4)) {
                        z2 = z;
                    } else {
                        djuVar3.d = str4;
                    }
                    djuVar3.b = ctuVar2;
                    djuVar3.e = obj;
                    djuVar3.f = objArr3;
                    hju hjuVar = djuVar3.g;
                    if (hjuVar != null && z2) {
                        ((c9j) hjuVar).y();
                        djuVar3.g = null;
                        djuVar3.a();
                    }
                    return Unit.a;
                }
            };
            wceVar.R0(function1);
            objO1 = function1;
        } else {
            obj = objInvoke;
        }
        wceVar.l0((Function0) objO1);
        return obj;
    }

    public static final t9h L(u8h u8hVar, Function1 function1) {
        u8hVar.getClass();
        z8h z8hVar = new z8h();
        b9h b9hVar = u8hVar.a;
        z8hVar.a = b9hVar.a;
        z8hVar.b = b9hVar.e;
        z8hVar.c = b9hVar.b;
        z8hVar.d = b9hVar.c;
        z8hVar.e = b9hVar.d;
        String str = b9hVar.f;
        z8hVar.f = str;
        z8hVar.g = b9hVar.g;
        String str2 = b9hVar.i;
        z8hVar.h = str2;
        in4 in4Var = b9hVar.l;
        z8hVar.i = in4Var;
        z8hVar.j = b9hVar.k;
        z8hVar.k = b9hVar.j;
        z8hVar.l = b9hVar.h;
        z8hVar.m = u8hVar.b;
        z8hVar.n = b9hVar.m;
        z8hVar.o = b9hVar.n;
        function1.invoke(z8hVar);
        if (z8hVar.l) {
            if (!Intrinsics.f(str2, LinkHeader.Parameters.Type)) {
                k530.l("Class discriminator should not be specified when array polymorphism is specified");
                return null;
            }
            if (in4Var != in4.POLYMORPHIC) {
                k530.l("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
                return null;
            }
        }
        if (z8hVar.e) {
            if (!Intrinsics.f(str, "    ")) {
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        wg3.l("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str));
                        return null;
                    }
                }
            }
        } else if (!Intrinsics.f(str, "    ")) {
            k530.l("Indent should not be specified when default printing mode is used");
            return null;
        }
        b9h b9hVar2 = new b9h(z8hVar.a, z8hVar.c, z8hVar.d, z8hVar.e, z8hVar.b, z8hVar.f, z8hVar.g, z8hVar.l, z8hVar.h, z8hVar.k, z8hVar.j, z8hVar.i, z8hVar.n, z8hVar.o);
        xzo xzoVar = z8hVar.m;
        xzoVar.getClass();
        t9h t9hVar = new t9h(b9hVar2, xzoVar);
        if (xzoVar != env.a) {
            xzoVar.a(new qop(b9hVar2));
        }
        return t9hVar;
    }

    public static final Object L0(Object[] objArr, ctu ctuVar, Function0 function0, rk5 rk5Var, int i2) {
        return K0(Arrays.copyOf(objArr, objArr.length), ctuVar, null, function0, rk5Var, 384 | ((i2 << 3) & 7168), 0);
    }

    public static final void M(final Object obj, final int i2, final wzh wzhVar, final gh5 gh5Var, rk5 rk5Var, final int i3) {
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(872548579);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.j(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.j(wzhVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            boolean zH = wceVar.h(obj) | wceVar.h(wzhVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new uzh(obj, wzhVar);
                wceVar.R0(objO0);
            }
            uzh uzhVar = (uzh) objO0;
            uzhVar.c = i2;
            uhl uhlVar = uzhVar.g;
            bx9 bx9Var = ddq.a;
            uzh uzhVar2 = (uzh) wceVar.n(bx9Var);
            wpw wpwVarV = eo1.v();
            Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
            wpw wpwVarC = eo1.C(wpwVarV);
            try {
                if (uzhVar2 != ((uzh) ((nqw) uhlVar).getValue())) {
                    ((nqw) uhlVar).setValue(uzhVar2);
                    if (uzhVar.d > 0) {
                        uzh uzhVar3 = uzhVar.e;
                        if (uzhVar3 != null) {
                            uzhVar3.b();
                        }
                        if (uzhVar2 != null) {
                            uzhVar2.a();
                        } else {
                            uzhVar2 = null;
                        }
                        uzhVar.e = uzhVar2;
                    }
                }
                Unit unit = Unit.a;
                eo1.H(wpwVarV, wpwVarC, function1E);
                boolean zH2 = wceVar.h(uzhVar);
                Object objO1 = wceVar.o0();
                if (zH2 || objO1 == pk5Var) {
                    objO1 = new vz(uzhVar, (byte) 14);
                    wceVar.R0(objO1);
                }
                isg.f(uzhVar, (Function1) objO1, wceVar);
                isg.b(bx9Var.a(uzhVar), gh5Var, wceVar, ((i4 >> 6) & SyslogConstants.LOG_ALERT) | 8);
            } catch (Throwable th) {
                eo1.H(wpwVarV, wpwVarC, function1E);
                throw th;
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: vzh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    al6.M(obj, i2, wzhVar, gh5Var, (rk5) obj2, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final Object M0(Object[] objArr, Function0 function0, rk5 rk5Var, int i2) {
        return K0(Arrays.copyOf(objArr, objArr.length), dtu.a, null, function0, rk5Var, ((i2 << 6) & 7168) | 384, 0);
    }

    public static final mj6 N() {
        yrx yrxVarF = ln1.f();
        pi9 pi9Var = pi9.a;
        return new mj6(f.d(yrxVarF, boj.a));
    }

    public static final uhl N0(Object obj, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = b.d(obj, vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        uhlVar.setValue(obj);
        return uhlVar;
    }

    public static final e6x O(Object obj) {
        if (obj == null) {
            obj = o41.c;
        }
        return new e6x(obj);
    }

    public static final void O0(Object obj, Continuation continuation) throws DispatchException {
        if (!(continuation instanceof ji9)) {
            continuation.resumeWith(obj);
            return;
        }
        ji9 ji9Var = (ji9) continuation;
        io6 io6Var = ji9Var.e;
        Continuation continuation2 = ji9Var.f;
        Throwable thB = gct.b(obj);
        Object gf5Var = thB == null ? obj : new gf5(thB, false);
        if (Q0(io6Var, continuation2.getContext())) {
            ji9Var.g = gf5Var;
            ji9Var.d = 1;
            P0(io6Var, continuation2.getContext(), ji9Var);
            return;
        }
        sxa sxaVarA = mry.a();
        if (sxaVarA.b >= 4294967296L) {
            ji9Var.g = gf5Var;
            ji9Var.d = 1;
            sxaVarA.B(ji9Var);
            return;
        }
        sxaVarA.E(true);
        try {
            m7h m7hVar = (m7h) continuation2.getContext().get(hct.j);
            if (m7hVar == null || m7hVar.isActive()) {
                Object obj2 = ji9Var.h;
                CoroutineContext context = continuation2.getContext();
                Object objC = dry.c(context, obj2);
                oa10 oa10VarC = objC != dry.a ? go6.c(continuation2, context, objC) : null;
                try {
                    continuation2.resumeWith(obj);
                    Unit unit = Unit.a;
                    if (oa10VarC == null || oa10VarC.i0()) {
                        dry.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (oa10VarC == null || oa10VarC.i0()) {
                        dry.a(context, objC);
                    }
                    throw th;
                }
            } else {
                ji9Var.resumeWith(hzg.p(m7hVar.f()));
            }
            while (sxaVarA.H()) {
            }
        } catch (Throwable th2) {
            try {
                ji9Var.f(th2);
            } finally {
                sxaVarA.r(true);
            }
        }
    }

    public static final void P(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1253265603);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            vlf.u.I(new bpy(R.string.park_minicard_title), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 2.0f, 7), null, null, uiy.Size200, 2, 2, null, null, null, wceVar, 1794096, 0, 908);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i2, (byte) 23);
        }
    }

    public static final void P0(io6 io6Var, CoroutineContext coroutineContext, Runnable runnable) throws DispatchException {
        try {
            io6Var.dispatch(coroutineContext, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, io6Var, coroutineContext);
        }
    }

    public static final void Q(int i2, rk5 rk5Var, o7l o7lVar, String str) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(27952314);
        int i3 = (wceVar.h(str) ? 4 : 2) | i2 | (wceVar.e(72.0f) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(-495695424);
                mx8 mx8Var = zfx.a;
                oo3.h(cn3.o0(R.drawable.ic_denali_photo_slash_subtle, wceVar, 0), null, ut3.F0(phw.r(yg8.n(o7lVar, ry8.d.d(wceVar), bb20.k), 88.0f), 32.0f), null, ofj.h, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
                wceVar = wceVar;
                wceVar.C();
            } else {
                wceVar.F0(-496070524);
                o7l o7lVarR = phw.r(o7lVar, 72.0f);
                pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                pcgVar.c = str;
                pcgVar.e = new ymg(uhlVar, HttpConstants.CR);
                p45.c(pcgVar.a(), null, o7lVarR, null, ofj.g, wceVar, 1572912, 4024);
                wceVar.C();
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(str, o7lVar, i2, (byte) 3);
        }
    }

    public static final boolean Q0(io6 io6Var, CoroutineContext coroutineContext) throws DispatchException {
        try {
            return io6Var.isDispatchNeeded(coroutineContext);
        } catch (Throwable th) {
            throw new DispatchException(th, io6Var, coroutineContext);
        }
    }

    public static final void R(cpy cpyVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1524207391);
        int i3 = (wceVar.h(cpyVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            vlf.u.y(cpyVar, null, null, null, riy.Size200, null, null, 2, 2, null, wceVar, (i3 & 14) | 113270784, 0, 622);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yyc(cpyVar, i2, (byte) 2);
        }
    }

    public static final void R0(Matrix matrix, float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[12];
        float f12 = fArr[13];
        float f13 = fArr[15];
        fArr[0] = f2;
        fArr[1] = f6;
        fArr[2] = f11;
        fArr[3] = f3;
        fArr[4] = f7;
        fArr[5] = f12;
        fArr[6] = f5;
        fArr[7] = f9;
        fArr[8] = f13;
        matrix.setValues(fArr);
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[4] = f6;
        fArr[5] = f7;
        fArr[6] = f8;
        fArr[7] = f9;
        fArr[8] = f10;
    }

    public static final void S(final boolean z, final long j2, final o7l o7lVar, final y3e y3eVar, rk5 rk5Var, final int i2) {
        int i3;
        o7l o7lVarX;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1547758524);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.g(j2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.e(1.0f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(y3eVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            float fW = yg8.w(wceVar, R.dimen.slight_elevation);
            boolean z2 = (i3 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new fp9(p45.V(fW, 0.0f, 1.0f));
                wceVar.R0(objO0);
            }
            float f2 = ((fp9) objO0).b;
            int i4 = i3 >> 9;
            if (z) {
                wceVar.F0(-909878525);
                wceVar.C();
                o7lVarX = o7lVar;
            } else {
                wceVar.F0(-909899264);
                wceVar.F0(1219089747);
                o7lVarX = isg.X(o7lVar, f2, pwt.b(28.0f), false, 28);
                wceVar.C();
                wceVar.C();
            }
            o7l o7lVarN = yg8.n(phw.g(phw.e(o7lVarX, 1.0f), 48.0f), j2, pwt.b(28.0f));
            if (z) {
                wceVar.F0(-909899264);
                wceVar.F0(-1175233901);
                mx8 mx8Var = zfx.a;
                o7lVarN = uq50.m(o7lVarN, 1.0f, cz8.d.d(wceVar), pwt.b(28.0f));
                wceVar.C();
                wceVar.C();
            } else {
                wceVar.F0(-909878525);
                wceVar.C();
            }
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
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
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(b, jy9.l, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.N());
            q2q q2qVarP2 = wceVar.P();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            y3eVar.invoke(kdu.a, wceVar, Integer.valueOf((i4 & SyslogConstants.LOG_ALERT) | 6));
            wceVar.z();
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: jnb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    al6.S(z, j2, o7lVar, y3eVar, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void S0(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        fArr[0] = f2;
        fArr[1] = f5;
        fArr[2] = 0.0f;
        fArr[3] = f8;
        fArr[4] = f3;
        fArr[5] = f6;
        fArr[6] = 0.0f;
        fArr[7] = f9;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f4;
        fArr[13] = f7;
        fArr[14] = 0.0f;
        fArr[15] = f10;
    }

    public static final void T(Function0 function0, pl8 pl8Var, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        I(function0, l7l.b, true, null, ((vxv) ((wce) rk5Var).n(wxv.a)).a, (i3 & 128) != 0 ? bq3.c(0L, rk5Var, 7) : pl8Var, bq3.c, gh5Var, rk5Var, i2 & 2147483646, 0);
    }

    public static void T0(int i2, Parcel parcel) {
        parcel.setDataPosition(parcel.dataPosition() + I0(i2, parcel));
    }

    public static Object U(rkj rkjVar, elj eljVar, int i2, boolean z, float f2, dlj dljVar, float f3, blj bljVar, lwx lwxVar, int i3) {
        Object objA = kil.a(rkjVar.o, new nkj(rkjVar, (i3 & 2) != 0 ? rkjVar.e() : 1, (i3 & 4) != 0 ? ((Number) ((nqw) rkjVar.d).getValue()).intValue() : i2, (i3 & 8) != 0 ? ((Boolean) ((nqw) rkjVar.e).getValue()).booleanValue() : z, (i3 & 16) != 0 ? rkjVar.g() : f2, (i3 & 32) != 0 ? rkjVar.c() : dljVar, eljVar, f3, false, (i3 & 256) != 0 ? blj.Immediately : bljVar, null), lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    public static final long U0(long j2, long j3, long j4, String str) {
        String property;
        int i2 = f4y.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j2;
        }
        Long lP0 = StringsKt.p0(10, property);
        if (lP0 == null) {
            ea20.j("System property '", str, "' has unrecognized value '", property, 39);
            return 0L;
        }
        long jLongValue = lP0.longValue();
        if (j3 <= jLongValue && jLongValue <= j4) {
            return jLongValue;
        }
        StringBuilder sbT = u.t(j3, "System property '", str, "' should be in range ");
        u.B(j4, CallerDataConverter.DEFAULT_RANGE_DELIMITER, ", but is '", sbT);
        sbT.append(jLongValue);
        sbT.append(CoreConstants.SINGLE_QUOTE_CHAR);
        throw new IllegalStateException(sbT.toString().toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object V(vf3 vf3Var, yk6 yk6Var) {
        wpe wpeVar;
        if (yk6Var instanceof wpe) {
            wpeVar = (wpe) yk6Var;
            int i2 = wpeVar.i;
            if ((i2 & Level.ALL_INT) != 0) {
                wpeVar.i = i2 - Level.ALL_INT;
            } else {
                wpeVar = new wpe(yk6Var);
            }
        } else {
            wpeVar = new wpe(yk6Var);
        }
        Object obj = wpeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = wpeVar.i;
        try {
            if (i3 == 0) {
                hzg.W(obj);
                wpeVar.i = 1;
                Object objO = p45.o(vf3Var, k6l.FIRST_OR_DEFAULT, wpeVar);
                return objO == vo6Var ? vo6Var : objO;
            }
            if (i3 == 1) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        } catch (Exception e2) {
            y.b("GetInitialStyle", "awaitOrNull", e2);
            return null;
        }
    }

    public static int V0(int i2, int i3, String str) {
        return (int) U0(i2, 1L, (i3 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object W(gfw gfwVar, yk6 yk6Var) {
        xpe xpeVar;
        if (yk6Var instanceof xpe) {
            xpeVar = (xpe) yk6Var;
            int i2 = xpeVar.i;
            if ((i2 & Level.ALL_INT) != 0) {
                xpeVar.i = i2 - Level.ALL_INT;
            } else {
                xpeVar = new xpe(yk6Var);
            }
        } else {
            xpeVar = new xpe(yk6Var);
        }
        Object obj = xpeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = xpeVar.i;
        try {
            if (i3 == 0) {
                hzg.W(obj);
                xpeVar.i = 1;
                Object objN = p45.n(gfwVar, xpeVar);
                return objN == vo6Var ? vo6Var : objN;
            }
            if (i3 == 1) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        } catch (Exception e2) {
            y.b("GetInitialStyle", "awaitOrNull", e2);
            return null;
        }
    }

    public static boolean W0(ipr iprVar, xhx xhxVar, x3e x3eVar) {
        if (!(iprVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) iprVar).call();
            if (objCall == null) {
                laa.complete(xhxVar);
                return true;
            }
            try {
                Object objApply = x3eVar.apply(objCall);
                cn1.d0(objApply, "The mapper returned a null Publisher");
                ipr iprVar2 = (ipr) objApply;
                if (!(iprVar2 instanceof Callable)) {
                    iprVar2.b(xhxVar);
                    return true;
                }
                try {
                    Object objCall2 = ((Callable) iprVar2).call();
                    if (objCall2 == null) {
                        laa.complete(xhxVar);
                        return true;
                    }
                    xhxVar.e(new wtu(objCall2, xhxVar));
                    return true;
                } catch (Throwable th) {
                    hvo.K(th);
                    laa.error(th, xhxVar);
                    return true;
                }
            } catch (Throwable th2) {
                hvo.K(th2);
                laa.error(th2, xhxVar);
                return true;
            }
        } catch (Throwable th3) {
            hvo.K(th3);
            laa.error(th3, xhxVar);
            return true;
        }
    }

    public static e82 X() throws InterruptedException {
        e82 e82Var = e82.l;
        e82Var.getClass();
        e82 e82Var2 = e82Var.f;
        if (e82Var2 == null) {
            long jNanoTime = System.nanoTime();
            e82.i.await(e82.j, TimeUnit.MILLISECONDS);
            e82 e82Var3 = e82.l;
            e82Var3.getClass();
            if (e82Var3.f != null || System.nanoTime() - jNanoTime < e82.k) {
                return null;
            }
            return e82.l;
        }
        long jNanoTime2 = e82Var2.g - System.nanoTime();
        if (jNanoTime2 > 0) {
            e82.i.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        e82 e82Var4 = e82.l;
        e82Var4.getClass();
        e82Var4.f = e82Var2.f;
        e82Var2.f = null;
        e82Var2.e = (byte) 2;
        return e82Var2;
    }

    public static final Object X0(yiv yivVar, Object obj) {
        Object objMo44trySendJP2dKIU = yivVar.mo44trySendJP2dKIU(obj);
        if (objMo44trySendJP2dKIU instanceof rh4) {
            return ((sh4) gn1.V(new p1(yivVar, obj, null, (byte) 20))).a;
        }
        return Unit.a;
    }

    public static final void Y(LottieAnimationView lottieAnimationView, int i2) {
        lottieAnimationView.getClass();
        if (i2 != 0) {
            lottieAnimationView.setAnimation(i2);
            lottieAnimationView.o.add(zkj.PLAY_OPTION);
            lottieAnimationView.i.m();
        }
    }

    public static final Object Y0(Object obj) {
        dig digVar = obj instanceof dig ? (dig) obj : null;
        return digVar != null ? digVar.a : obj;
    }

    public static final void Z(to6 to6Var, CancellationException cancellationException) {
        m7h m7hVar = (m7h) to6Var.getCoroutineContext().get(hct.j);
        if (m7hVar != null) {
            m7hVar.a(cancellationException);
        } else {
            lr6.i(to6Var, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static int Z0(Parcel parcel) {
        int i2 = parcel.readInt();
        int iI0 = I0(i2, parcel);
        char c2 = (char) i2;
        int iDataPosition = parcel.dataPosition();
        if (c2 != 20293) {
            throw new SafeParcelReader$ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i2))), parcel);
        }
        int i3 = iI0 + iDataPosition;
        if (i3 >= iDataPosition && i3 <= parcel.dataSize()) {
            return i3;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i3).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i3);
        throw new SafeParcelReader$ParseException(sb.toString(), parcel);
    }

    public static final Object a0(Function2 function2, Continuation continuation) {
        fxu fxuVar = new fxu(continuation, continuation.getContext());
        Object objE = wsy.e(fxuVar, true, fxuVar, function2);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objE;
    }

    public static void a1(Parcel parcel, int i2, int i3) {
        int iI0 = I0(i2, parcel);
        if (iI0 == i3) {
            return;
        }
        String hexString = Integer.toHexString(iI0);
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iI0).length() + 4 + 1);
        fbu.r(i3, iI0, "Expected size ", " got ", sb);
        throw new SafeParcelReader$ParseException(u.q(sb, " (0x", hexString, ")"), parcel);
    }

    public static Bundle b0(int i2, Parcel parcel) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iI0);
        return bundle;
    }

    public static void b1(Parcel parcel, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        String hexString = Integer.toHexString(i2);
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i2).length() + 4 + 1);
        fbu.r(i3, i2, "Expected size ", " got ", sb);
        throw new SafeParcelReader$ParseException(u.q(sb, " (0x", hexString, ")"), parcel);
    }

    public static byte[] c0(int i2, Parcel parcel) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iI0);
        return bArrCreateByteArray;
    }

    public static int[] d0(int i2, Parcel parcel) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iI0);
        return iArrCreateIntArray;
    }

    public static Parcelable e0(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iI0);
        return parcelable;
    }

    public static String f0(int i2, Parcel parcel) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iI0);
        return string;
    }

    public static String[] g0(int i2, Parcel parcel) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iI0);
        return strArrCreateStringArray;
    }

    public static ArrayList h0(int i2, Parcel parcel) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iI0);
        return arrayListCreateStringArrayList;
    }

    public static Object[] i0(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iI0);
        return objArrCreateTypedArray;
    }

    public static ArrayList j0(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iI0 = I0(i2, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iI0 == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iI0);
        return arrayListCreateTypedArrayList;
    }

    public static final long k0(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        return ((j39) wceVar.n(lm5.h)).z(((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources().getDimension(i2));
    }

    public static void n0(int i2, Parcel parcel) {
        if (parcel.dataPosition() != i2) {
            throw new SafeParcelReader$ParseException(rr4.q(new StringBuilder(String.valueOf(i2).length() + 26), "Overread allowed size end=", i2), parcel);
        }
    }

    public static boolean o0(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final String p0(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final int q0(rk5 rk5Var) {
        rk5Var.getClass();
        return Long.hashCode(((wce) rk5Var).N());
    }

    public static void r0(e82 e82Var, long j2, boolean z) {
        long jC;
        e82 e82Var2;
        if (e82.l == null) {
            e82.l = new e82();
            b82 b82Var = new b82("Okio Watchdog");
            b82Var.setDaemon(true);
            b82Var.start();
        }
        long jNanoTime = System.nanoTime();
        if (j2 != 0 && z) {
            jC = Math.min(j2, e82Var.c() - jNanoTime) + jNanoTime;
            e82Var.g = jC;
        } else if (j2 != 0) {
            jC = j2 + jNanoTime;
            e82Var.g = jC;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            jC = e82Var.c();
            e82Var.g = jC;
        }
        long j3 = jC - jNanoTime;
        e82 e82Var3 = e82.l;
        e82Var3.getClass();
        while (true) {
            e82Var2 = e82Var3.f;
            if (e82Var2 == null || j3 < e82Var2.g - jNanoTime) {
                break;
            }
            e82Var2.getClass();
            e82Var3 = e82Var2;
        }
        e82Var.f = e82Var2;
        e82Var3.f = e82Var;
        if (e82Var3 == e82.l) {
            e82.i.signal();
        }
    }

    public static final void s0() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final boolean t0(to6 to6Var) {
        m7h m7hVar = (m7h) to6Var.getCoroutineContext().get(hct.j);
        if (m7hVar != null) {
            return m7hVar.isActive();
        }
        return true;
    }

    public static final SnapshotStateList u0(Object... objArr) {
        SnapshotStateList snapshotStateList = new SnapshotStateList();
        snapshotStateList.addAll(w52.X(objArr));
        return snapshotStateList;
    }

    public static uhl v0(Object obj) {
        return b.d(obj, vlf.t);
    }

    public static o7l w0(o7l o7lVar, b2p b2pVar, zy zyVar, zh6 zh6Var, float f2, wz4 wz4Var, int i2) {
        if ((i2 & 4) != 0) {
            zyVar = jy9.g;
        }
        zy zyVar2 = zyVar;
        if ((i2 & 16) != 0) {
            f2 = 1.0f;
        }
        return o7lVar.d(new c2p(b2pVar, zyVar2, zh6Var, f2, wz4Var));
    }

    public static void x0(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float f2 = (i2 - i4) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i3 < length) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7;
                i3++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = Math.round(f2);
            f2 += i8;
        }
    }

    public static void y0(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = iArr.length == 0 ? 0.0f : (i2 - i4) / iArr.length;
        float f2 = length / 2.0f;
        if (!z) {
            int length2 = iArr.length;
            int i6 = 0;
            while (i3 < length2) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7 + length;
                i3++;
                i6++;
            }
            return;
        }
        int length3 = iArr.length;
        while (true) {
            length3--;
            if (-1 >= length3) {
                return;
            }
            int i8 = iArr[length3];
            iArr2[length3] = Math.round(f2);
            f2 += i8 + length;
        }
    }

    public static void z0(int i2, int[] iArr, int[] iArr2, boolean z) {
        if (iArr.length == 0) {
            return;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float fMax = (i2 - i4) / Math.max(iArr.length - 1, 1);
        float f2 = (z && iArr.length == 1) ? fMax : 0.0f;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i6 = iArr[length];
                iArr2[length] = Math.round(f2);
                f2 += i6 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i7 = 0;
        while (i3 < length2) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f2);
            f2 += i8 + fMax;
            i3++;
            i7++;
        }
    }

    @Override // defpackage.bl5
    public void B(int i2, int i3, emv emvVar) {
        emvVar.getClass();
        l0(emvVar, i2);
        E(i3);
    }

    @Override // defpackage.bl5
    public void D(c5r c5rVar, int i2, char c2) {
        l0(c5rVar, i2);
        z(c2);
    }

    @Override // defpackage.taa
    public void E(int i2) {
        m0(Integer.valueOf(i2));
    }

    @Override // defpackage.taa
    public void G(String str) {
        str.getClass();
        m0(str);
    }

    @Override // defpackage.bl5
    public void H(emv emvVar, int i2, float f2) {
        emvVar.getClass();
        l0(emvVar, i2);
        y(f2);
    }

    @Override // defpackage.bl5
    public void a(emv emvVar) {
        emvVar.getClass();
    }

    @Override // defpackage.taa
    public bl5 b(emv emvVar) {
        emvVar.getClass();
        return this;
    }

    @Override // defpackage.taa
    public void f(double d2) {
        m0(Double.valueOf(d2));
    }

    @Override // defpackage.bl5
    public void g(emv emvVar, int i2, long j2) {
        emvVar.getClass();
        l0(emvVar, i2);
        r(j2);
    }

    @Override // defpackage.taa
    public void h(byte b2) {
        m0(Byte.valueOf(b2));
    }

    public int hashCode() {
        switch (this.a) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // defpackage.taa
    public taa i(emv emvVar) {
        emvVar.getClass();
        return this;
    }

    @Override // defpackage.bl5
    public void j(emv emvVar, int i2, boolean z) {
        emvVar.getClass();
        l0(emvVar, i2);
        x(z);
    }

    @Override // defpackage.bl5
    public void k(emv emvVar, int i2, egh eghVar, Object obj) {
        emvVar.getClass();
        eghVar.getClass();
        l0(emvVar, i2);
        v(eghVar, obj);
    }

    @Override // defpackage.bl5
    public void l(emv emvVar, int i2, double d2) {
        emvVar.getClass();
        l0(emvVar, i2);
        f(d2);
    }

    public void l0(emv emvVar, int i2) {
        emvVar.getClass();
    }

    @Override // defpackage.bl5
    public void m(c5r c5rVar, int i2, byte b2) {
        l0(c5rVar, i2);
        h(b2);
    }

    public void m0(Object obj) {
        obj.getClass();
        StringBuilder sb = new StringBuilder("Non-serializable ");
        Class<?> cls = obj.getClass();
        uos uosVar = tos.a;
        sb.append(uosVar.b(cls));
        sb.append(" is not supported by ");
        sb.append(uosVar.b(getClass()));
        sb.append(" encoder");
        throw new SerializationException(sb.toString());
    }

    @Override // defpackage.taa
    public void n(emv emvVar, int i2) {
        emvVar.getClass();
        m0(Integer.valueOf(i2));
    }

    @Override // defpackage.bl5
    public void o(c5r c5rVar, int i2, short s2) {
        l0(c5rVar, i2);
        w(s2);
    }

    @Override // defpackage.bl5
    public void p(emv emvVar, int i2, String str) {
        emvVar.getClass();
        str.getClass();
        l0(emvVar, i2);
        G(str);
    }

    @Override // defpackage.bl5
    public void q(emv emvVar, int i2, egh eghVar, Object obj) {
        emvVar.getClass();
        eghVar.getClass();
        l0(emvVar, i2);
        C(eghVar, obj);
    }

    @Override // defpackage.taa
    public void r(long j2) {
        m0(Long.valueOf(j2));
    }

    @Override // defpackage.bl5
    public taa s(c5r c5rVar, int i2) {
        l0(c5rVar, i2);
        return i(c5rVar.h(i2));
    }

    public String toString() {
        switch (this.a) {
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                String strA = tos.a.b(getClass()).A();
                strA.getClass();
                return strA;
            default:
                return super.toString();
        }
    }

    @Override // defpackage.taa
    public void u() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // defpackage.taa
    public void w(short s2) {
        m0(Short.valueOf(s2));
    }

    @Override // defpackage.taa
    public void x(boolean z) {
        m0(Boolean.valueOf(z));
    }

    @Override // defpackage.taa
    public void y(float f2) {
        m0(Float.valueOf(f2));
    }

    @Override // defpackage.taa
    public void z(char c2) {
        m0(Character.valueOf(c2));
    }
}
