package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import io.embrace.android.embracesdk.Severity;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class isi {
    public static final void A(boolean z, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1190627030);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            bpy bpyVar = z ? new bpy(R.string.reviews_search_filter_no_results_null_state_clear_filters_button) : null;
            bpy bpyVar2 = new bpy(R.string.reviews_search_filter_no_results_null_state_title);
            bpy bpyVar3 = new bpy(R.string.reviews_search_filter_no_results_null_state_description);
            bpy bpyVar4 = new bpy(R.string.reviews_search_filter_no_results_null_state_clear_search_button);
            bpy bpyVar5 = new bpy(R.string.reviews_search_filter_no_results_null_state_disclaimer);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fti.v(new yot(bpyVar2, bpyVar3, bpyVar4, ax8.o, bpyVar, bpyVar5), function0, function1, o7lVar, wceVar, i2 & 8176);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj(z, function0, function1, (Object) o7lVar, i, (byte) 26);
        }
    }

    public static final void B(myn mynVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1991832159);
        int i2 = (wceVar.j(mynVar) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            uhl uhlVarD0 = ut3.d0(mynVar.o, wceVar, 0);
            int i3 = i2 & 14;
            boolean zJ = (i3 == 4 || wceVar.j(mynVar)) | wceVar.j(context);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new tim((Object) mynVar, (Object) context, (Continuation) null, (byte) 23);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, mynVar, (Function2) objO0);
            hyn hynVar = (hyn) uhlVarD0.getValue();
            if (i3 != 4 && !wceVar.j(mynVar)) {
                z = false;
            }
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new sxn(1, mynVar, myn.class, "dispatch", "dispatch(Lcom/qazaqtour/infra/mvi/redux/BaseAction;)V", 0, (byte) 0);
                wceVar.R0(objO1);
            }
            c(hynVar, (Function1) ((dfh) objO1), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(mynVar, i, (byte) 17);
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
    public static final void C(final a3v a3vVar, final String str, final boolean z, final Function1 function1, final Function0 function0, final Function0 function2, final Function0 function3, final Function0 function4, final Function1 function5, final Function0 function6, final float f, final boolean z2, final o7l o7lVar, boolean z3, rk5 rk5Var, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        boolean z4;
        wce wceVar;
        Object obj;
        str.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-890592022);
        if ((i & 6) == 0) {
            i4 = (wceVar2.h(a3vVar) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= wceVar2.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= wceVar2.f(0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i4 |= wceVar2.j(function0) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= wceVar2.j(function2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= wceVar2.j(function3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= wceVar2.j(function4) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= wceVar2.j(function5) ? 536870912 : 268435456;
        }
        if ((i2 & 384) == 0) {
            i5 = (wceVar2.i(z2) ? 256 : 128) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 3072) == 0) {
            i5 |= wceVar2.i(false) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= wceVar2.i(false) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= wceVar2.h(o7lVar) ? 131072 : 65536;
        }
        int i6 = i3 & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i6 != 0) {
            i5 |= 1572864;
            z4 = z3;
        } else {
            z4 = z3;
            if ((i2 & 1572864) == 0) {
                i5 |= wceVar2.i(z4) ? 1048576 : 524288;
            }
        }
        if (wceVar2.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (599187 & i5) == 599186) ? false : true)) {
            boolean z5 = i6 != 0 ? false : z4;
            Object objO0 = wceVar2.o0();
            Object obj2 = qk5.a;
            if (objO0 == obj2) {
                objO0 = u.d(wceVar2);
            }
            lgl lglVar = (lgl) objO0;
            final kmd kmdVar = (kmd) wceVar2.n(lm5.i);
            Object objO1 = wceVar2.o0();
            if (objO1 == obj2) {
                objO1 = new vmd();
                wceVar2.R0(objO1);
            }
            final vmd vmdVar = (vmd) objO1;
            final boolean z6 = z5;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i7 = i4;
            boolean z7 = (i4 & 896) == 256;
            Object objO2 = wceVar2.o0();
            if (z7 || objO2 == obj2) {
                objO2 = new lu7(z, vmdVar, null, (byte) 1);
                wceVar2.R0(objO2);
            }
            int i8 = (i7 >> 6) & 14;
            isg.k(wceVar2, boolValueOf, (Function2) objO2);
            if (z) {
                lglVar.b(new c4r(0L));
            } else {
                kmd.a(kmdVar);
            }
            float f2 = z2 ? 1.0f : f;
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            long jD = py8Var.d(wceVar2);
            ry8 ry8Var = ry8.d;
            final long jP = uq50.P(f2, jD, ry8Var.d(wceVar2));
            boolean zI = wceVar2.i(false);
            Object objO3 = wceVar2.o0();
            if (zI || objO3 == obj2) {
                wceVar2.R0(ry8Var);
                obj = ry8Var;
            } else {
                obj = objO3;
            }
            final long jP2 = uq50.P(f2, ((ufx) obj).a(wceVar2, 0).a, py8Var.d(wceVar2));
            Object objO4 = wceVar2.o0();
            if (objO4 == obj2) {
                objO4 = new a2v(lglVar, (byte) 0);
                wceVar2.R0(objO4);
            }
            o7l o7lVarB = b.b(o7lVar, lglVar, null, false, null, null, (Function0) objO4, 28);
            y3e y3eVar = new y3e() { // from class: b2v
                @Override // defpackage.y3e
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    jdu jduVar = (jdu) obj3;
                    rk5 rk5Var2 = (rk5) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    jduVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(jduVar) ? 4 : 2;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean z8 = z;
                        boolean z9 = z6;
                        boolean z10 = (z8 || z9) ? false : true;
                        String str2 = str;
                        boolean zH = wceVar3.h(str2);
                        kmd kmdVar2 = kmdVar;
                        boolean zJ = zH | wceVar3.j(kmdVar2);
                        Function0 function7 = function3;
                        boolean zH2 = zJ | wceVar3.h(function7);
                        Object objO5 = wceVar3.o0();
                        pk5 pk5Var = qk5.a;
                        if (zH2 || objO5 == pk5Var) {
                            objO5 = new knb(str2, kmdVar2, function7, (byte) 1);
                            wceVar3.R0(objO5);
                        }
                        iyi.h(z10, (Function0) objO5, wceVar3, 0);
                        Function1 function8 = function5;
                        boolean zH3 = wceVar3.h(function8);
                        Object objO6 = wceVar3.o0();
                        if (zH3 || objO6 == pk5Var) {
                            objO6 = new dep(function8, (byte) 17);
                            wceVar3.R0(objO6);
                        }
                        s2j.v(jduVar, str2, function1, function4, a3vVar, (Function1) objO6, kmdVar2, vmdVar, jP, wceVar3, (iIntValue & 14) | 12582912);
                        wceVar3.F0(-1652282602);
                        wceVar3.w(false);
                        khg.b(str2.length() > 0 && (z8 || z9), false, function0, function2, jP2, wceVar3, 0);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            };
            z4 = z6;
            wce wceVar3 = wceVar2;
            D(z, jP, f, o7lVarB, szr.K(1625460812, wceVar3, y3eVar), wceVar3, i8 | 24960);
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            wceVar = wceVar4;
        }
        final boolean z8 = z4;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: c2v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    isi.C(a3vVar, str, z, function1, function0, function2, function3, function4, function5, function6, f, z2, o7lVar, z8, (rk5) obj3, iI0, iI1, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void D(final boolean z, final long j, final float f, final o7l o7lVar, final y3e y3eVar, rk5 rk5Var, final int i) {
        int i2;
        o7l o7lVarX;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1172688608);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.g(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(y3eVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z2 = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new fp9(p45.V(6.0f, 0.0f, f));
                wceVar.R0(objO0);
            }
            float f2 = ((fp9) objO0).b;
            int i3 = i2 >> 9;
            if (z) {
                wceVar.F0(-909878525);
                wceVar.w(false);
                o7lVarX = o7lVar;
            } else {
                wceVar.F0(-909899264);
                wceVar.F0(994210095);
                o7lVarX = isg.X(o7lVar, f2, pwt.b(28.0f), false, 28);
                wceVar.w(false);
                wceVar.w(false);
            }
            o7l o7lVarN = yg8.n(phw.g(phw.e(o7lVarX, 1.0f), 48.0f), j, pwt.b(r11));
            if (z) {
                wceVar.F0(-909899264);
                wceVar.F0(-737855889);
                mx8 mx8Var = zfx.a;
                o7lVarN = uq50.m(o7lVarN, 1.0f, cz8.d.d(wceVar), pwt.b(28.0f));
                wceVar.w(false);
                wceVar.w(false);
            } else {
                wceVar.F0(-909878525);
                wceVar.w(false);
            }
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
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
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
            y3eVar.invoke(kdu.a, wceVar, Integer.valueOf(6 | (i3 & SyslogConstants.LOG_ALERT)));
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: z1v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    isi.D(z, j, f, o7lVar, y3eVar, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0153  */
    /* JADX WARN: Code duplicated, block: B:101:0x0155  */
    /* JADX WARN: Code duplicated, block: B:104:0x015f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0161  */
    /* JADX WARN: Code duplicated, block: B:108:0x0169 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x0173  */
    /* JADX WARN: Code duplicated, block: B:114:0x01be  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:123:0x0202  */
    /* JADX WARN: Code duplicated, block: B:126:0x0236  */
    /* JADX WARN: Code duplicated, block: B:128:0x0244  */
    /* JADX WARN: Code duplicated, block: B:134:0x0251  */
    /* JADX WARN: Code duplicated, block: B:137:0x0258 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x025d  */
    /* JADX WARN: Code duplicated, block: B:143:0x028d  */
    /* JADX WARN: Code duplicated, block: B:150:0x029b  */
    /* JADX WARN: Code duplicated, block: B:152:0x029f  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:168:0x0305  */
    /* JADX WARN: Code duplicated, block: B:174:0x0312  */
    /* JADX WARN: Code duplicated, block: B:177:0x031a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x031c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0353  */
    /* JADX WARN: Code duplicated, block: B:184:0x0360  */
    /* JADX WARN: Code duplicated, block: B:186:0x036d  */
    /* JADX WARN: Code duplicated, block: B:192:0x037a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0381 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x0383  */
    /* JADX WARN: Code duplicated, block: B:198:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:200:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:201:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:203:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:206:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:208:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:210:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:213:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:83:0x010b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0118  */
    /* JADX WARN: Code duplicated, block: B:92:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0121  */
    /* JADX WARN: Code duplicated, block: B:96:0x0149  */
    /* JADX WARN: Code duplicated, block: B:97:0x014b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v19 */
    public static final void E(vjv vjvVar, nz5 nz5Var, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i, int i2) {
        int i3;
        Object obj;
        int i4;
        Object obj2;
        int i5;
        int i6;
        int i7;
        byte b;
        boolean z;
        Function1 function3;
        Object obj3;
        Object obj4;
        wce wceVar;
        f6s f6sVarE;
        Object obj5;
        Object obj6;
        Object obj7;
        Function1 function4;
        int i8;
        boolean z2;
        Object objO0;
        Object objT;
        Object obj8;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objO1;
        l7l l7lVar;
        Function0 function5;
        boolean z7;
        kjv kjvVar;
        boolean z8;
        byte b2;
        jk4 jk4Var;
        wce wceVar2;
        boolean z9;
        boolean zEquals;
        fk3 fk3Var;
        boolean z10;
        boolean z11;
        Object objO2;
        boolean z12;
        Object objO3;
        ?? r15;
        l7l l7lVar2;
        wce wceVar3;
        int i9;
        boolean z13;
        Object objO4;
        byte b3;
        byte b4;
        byte b5;
        int i10;
        Object objO5;
        Object objO6;
        Object objO7;
        Object objO8;
        ka3 ka3Var = jy9.j;
        vjvVar.getClass();
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(1920034790);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar4.h(vjvVar) : wceVar4.j(vjvVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        byte b6 = 16;
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? wceVar4.h(nz5Var) : wceVar4.j(nz5Var) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                obj = function0;
                i3 |= wceVar4.j(obj) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    obj2 = function1;
                    if (wceVar4.j(obj2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        if (wceVar4.j(function2)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    b = 1;
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar4.t0(i3 & 1, z)) {
                        obj5 = qk5.a;
                        if (i11 != 0) {
                            objO8 = wceVar4.o0();
                            if (objO8 == obj5) {
                                objO8 = new mcu((byte) 19);
                                wceVar4.R0(objO8);
                            }
                            obj6 = (Function0) objO8;
                        } else {
                            obj6 = obj;
                        }
                        if (i4 != 0) {
                            objO7 = wceVar4.o0();
                            if (objO7 == obj5) {
                                objO7 = new mcu((byte) 20);
                                wceVar4.R0(objO7);
                            }
                            obj7 = (Function0) objO7;
                        } else {
                            obj7 = obj2;
                        }
                        if (i6 != 0) {
                            objO6 = wceVar4.o0();
                            if (objO6 == obj5) {
                                objO6 = new qhv((byte) 3);
                                wceVar4.R0(objO6);
                            }
                            function4 = (Function1) objO6;
                        } else {
                            function4 = function2;
                        }
                        uhl uhlVarD0 = ut3.d0(vjvVar.m, wceVar4, 0);
                        xj xjVar = new xj(b);
                        i8 = i3 & 14;
                        if (i8 != 4 || ((i3 & 8) != 0 && wceVar4.j(vjvVar))) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objO0 = wceVar4.o0();
                        if (z2 || objO0 == obj5) {
                            objO0 = new kiu(vjvVar, b6);
                            wceVar4.R0(objO0);
                        }
                        objT = nh60.t(xjVar, (Function1) objO0, wceVar4, 0);
                        obj8 = (Context) wceVar4.n(AndroidCompositionLocals_androidKt.b);
                        m4w m4wVar = vjvVar.k;
                        boolean zJ = wceVar4.j(obj8) | wceVar4.j(objT);
                        if ((i3 & 896) == 256) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z14 = z3 | zJ;
                        if ((i3 & 7168) == 2048) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        boolean z15 = z14 | z4;
                        if ((57344 & i3) == 16384) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 = z15 | z5;
                        objO1 = wceVar4.o0();
                        if (z6 || objO1 == obj5) {
                            objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                            wceVar4.R0(objO1);
                        }
                        v5g.j(m4wVar, (Function2) objO1, wceVar4, 0);
                        l7lVar = l7l.b;
                        o7l o7lVarO = o41.O(phw.d(l7lVar, 1.0f));
                        mok mokVarC = rj3.c(jy9.c, false);
                        int iHashCode = Long.hashCode(wceVar4.T);
                        q2q q2qVarP = wceVar4.p();
                        o7l o7lVarF = e78.F(wceVar4, o7lVarO);
                        jk5.j0.getClass();
                        function5 = ik5.b;
                        wceVar4.J0();
                        if (wceVar4.S) {
                            wceVar4.o(function5);
                        } else {
                            wceVar4.U0();
                        }
                        h7z.f(wceVar4, mokVarC, ik5.g);
                        h7z.f(wceVar4, q2qVarP, ik5.f);
                        h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar4, ik5.k);
                        h7z.f(wceVar4, o7lVarF, ik5.d);
                        z7 = ((wjv) uhlVarD0.getValue()).a instanceof ijv;
                        kjvVar = kjv.b;
                        if (!z7 || ((wjv) uhlVarD0.getValue()).a.equals(kjvVar)) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        b2 = 0;
                        c5q.e(z8, null, y29.G, false, null, null, szr.K(267128660, wceVar4, new y3s(uhlVarD0, vjvVar, (byte) 25)), wceVar4, 1572864, 58);
                        jk4Var = ((wjv) uhlVarD0.getValue()).a;
                        if (jk4Var instanceof mjv) {
                            wceVar4.F0(1269774232);
                            Unit unit = Unit.a;
                            i9 = i3 & SyslogConstants.LOG_ALERT;
                            if (i9 != 32 || ((i3 & 64) != 0 && wceVar4.j(nz5Var))) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            objO4 = wceVar4.o0();
                            if (!z13 || objO4 == obj5) {
                                b3 = 1;
                                objO4 = new py5(nz5Var, null, b3);
                                wceVar4.R0(objO4);
                            } else {
                                b3 = 1;
                            }
                            isg.k(wceVar4, unit, (Function2) objO4);
                            egc egcVar = egc.w;
                            f7w f7wVar = f7w.Expanded;
                            Map mapB = rjk.b(new Pair(f7wVar, k6w.b));
                            gh5 gh5VarK = szr.K(1799979916, wceVar4, new xun(nz5Var, vjvVar, (byte) 23));
                            if (i9 != 32 || ((i3 & 64) != 0 && wceVar4.j(nz5Var))) {
                                b4 = b3;
                            } else {
                                b4 = 0;
                            }
                            if (i8 != 4 || ((i3 & 8) != 0 && wceVar4.j(vjvVar))) {
                                b5 = b3;
                            } else {
                                b5 = 0;
                            }
                            i10 = b5 | b4;
                            objO5 = wceVar4.o0();
                            if (i10 == 0 || objO5 == obj5) {
                                objO5 = new cjv(nz5Var, vjvVar, b2);
                                wceVar4.R0(objO5);
                            }
                            byte b7 = b3;
                            egcVar.j(null, gh5VarK, mapB, false, f7wVar, null, null, null, null, null, (Function0) objO5, null, null, wceVar4, 28080, 0, 7137);
                            wce wceVar5 = wceVar4;
                            wceVar5.w(false);
                            z9 = b7;
                            wceVar3 = wceVar5;
                        } else {
                            wceVar2 = wceVar4;
                            z9 = 1;
                            zEquals = jk4Var.equals(jjv.b);
                            fk3Var = fk3.a;
                            if (zEquals) {
                                bpy bpyVarH = yjx.h(1271046100, R.string.send_to_coros_error, wceVar2);
                                if (i8 != 4 || ((i3 & 8) != 0 && wceVar2.j(vjvVar))) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                objO3 = wceVar2.o0();
                                if (!z12 || objO3 == obj5) {
                                    r15 = 0;
                                    l7lVar2 = l7lVar;
                                    Object fruVar = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                                    wceVar2.R0(fruVar);
                                    objO3 = fruVar;
                                } else {
                                    r15 = 0;
                                    l7lVar2 = l7lVar;
                                }
                                d(bpyVarH, (Function0) ((dfh) objO3), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar2, r15);
                                wceVar2.w(r15);
                                wceVar3 = wceVar2;
                            } else {
                                z10 = true;
                                if (jk4Var.equals(njv.b)) {
                                    bpy bpyVarH2 = yjx.h(1271431306, R.string.send_to_coros_too_large_error, wceVar2);
                                    if (i8 != 4 || ((i3 & 8) != 0 && wceVar2.j(vjvVar))) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    objO2 = wceVar2.o0();
                                    if (z11 || objO2 == obj5) {
                                        objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                        wceVar2.R0(objO2);
                                    }
                                    d(bpyVarH2, (Function0) ((dfh) objO2), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar2, 0);
                                    wceVar2.w(false);
                                    wceVar3 = wceVar2;
                                    z9 = z10;
                                } else if (jk4Var.equals(kjvVar)) {
                                    wceVar2.F0(-1067352700);
                                    wceVar2.w(false);
                                    wceVar3 = wceVar2;
                                    z9 = z10;
                                } else if (jk4Var.equals(ljv.b)) {
                                    wceVar2.F0(-1067351292);
                                    wceVar2.w(false);
                                    wceVar3 = wceVar2;
                                    z9 = z10;
                                } else {
                                    if (jk4Var instanceof ijv) {
                                        throw yjx.p(wceVar2, -1067419553, false);
                                    }
                                    wceVar2.F0(-1067349596);
                                    wceVar2.w(false);
                                    wceVar3 = wceVar2;
                                    z9 = z10;
                                }
                            }
                        }
                        wceVar3.w(z9);
                        obj3 = obj6;
                        obj4 = obj7;
                        function3 = function4;
                        wceVar = wceVar3;
                    } else {
                        wce wceVar6 = wceVar4;
                        wceVar6.w0();
                        function3 = function2;
                        obj3 = obj;
                        obj4 = obj2;
                        wceVar = wceVar6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new bi(vjvVar, nz5Var, obj3, obj4, function3, i, i2, (byte) 12, false);
                    }
                }
                i3 |= 24576;
                b = 1;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar4.t0(i3 & 1, z)) {
                    obj5 = qk5.a;
                    if (i11 != 0) {
                        objO8 = wceVar4.o0();
                        if (objO8 == obj5) {
                            objO8 = new mcu((byte) 19);
                            wceVar4.R0(objO8);
                        }
                        obj6 = (Function0) objO8;
                    } else {
                        obj6 = obj;
                    }
                    if (i4 != 0) {
                        objO7 = wceVar4.o0();
                        if (objO7 == obj5) {
                            objO7 = new mcu((byte) 20);
                            wceVar4.R0(objO7);
                        }
                        obj7 = (Function0) objO7;
                    } else {
                        obj7 = obj2;
                    }
                    if (i6 != 0) {
                        objO6 = wceVar4.o0();
                        if (objO6 == obj5) {
                            objO6 = new qhv((byte) 3);
                            wceVar4.R0(objO6);
                        }
                        function4 = (Function1) objO6;
                    } else {
                        function4 = function2;
                    }
                    uhl uhlVarD1 = ut3.d0(vjvVar.m, wceVar4, 0);
                    xj xjVar2 = new xj(b);
                    i8 = i3 & 14;
                    if (i8 != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    objO0 = wceVar4.o0();
                    if (z2) {
                        objO0 = new kiu(vjvVar, b6);
                        wceVar4.R0(objO0);
                    } else {
                        objO0 = new kiu(vjvVar, b6);
                        wceVar4.R0(objO0);
                    }
                    objT = nh60.t(xjVar2, (Function1) objO0, wceVar4, 0);
                    obj8 = (Context) wceVar4.n(AndroidCompositionLocals_androidKt.b);
                    m4w m4wVar2 = vjvVar.k;
                    boolean zJ2 = wceVar4.j(obj8) | wceVar4.j(objT);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z16 = z3 | zJ2;
                    if ((i3 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z17 = z16 | z4;
                    if ((57344 & i3) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z17 | z5;
                    objO1 = wceVar4.o0();
                    if (z6) {
                        objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                        wceVar4.R0(objO1);
                    } else {
                        objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                        wceVar4.R0(objO1);
                    }
                    v5g.j(m4wVar2, (Function2) objO1, wceVar4, 0);
                    l7lVar = l7l.b;
                    o7l o7lVarO2 = o41.O(phw.d(l7lVar, 1.0f));
                    mok mokVarC2 = rj3.c(jy9.c, false);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarO2);
                    jk5.j0.getClass();
                    function5 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(function5);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, mokVarC2, ik5.g);
                    h7z.f(wceVar4, q2qVarP2, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF2, ik5.d);
                    z7 = ((wjv) uhlVarD1.getValue()).a instanceof ijv;
                    kjvVar = kjv.b;
                    if (z7) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    b2 = 0;
                    c5q.e(z8, null, y29.G, false, null, null, szr.K(267128660, wceVar4, new y3s(uhlVarD1, vjvVar, (byte) 25)), wceVar4, 1572864, 58);
                    jk4Var = ((wjv) uhlVarD1.getValue()).a;
                    if (jk4Var instanceof mjv) {
                        wceVar4.F0(1269774232);
                        Unit unit2 = Unit.a;
                        i9 = i3 & SyslogConstants.LOG_ALERT;
                        if (i9 != 32) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objO4 = wceVar4.o0();
                        if (z13) {
                            b3 = 1;
                            objO4 = new py5(nz5Var, null, b3);
                            wceVar4.R0(objO4);
                        } else {
                            b3 = 1;
                            objO4 = new py5(nz5Var, null, b3);
                            wceVar4.R0(objO4);
                        }
                        isg.k(wceVar4, unit2, (Function2) objO4);
                        egc egcVar2 = egc.w;
                        f7w f7wVar2 = f7w.Expanded;
                        Map mapB2 = rjk.b(new Pair(f7wVar2, k6w.b));
                        gh5 gh5VarK2 = szr.K(1799979916, wceVar4, new xun(nz5Var, vjvVar, (byte) 23));
                        if (i9 != 32) {
                            b4 = b3;
                        } else {
                            b4 = b3;
                        }
                        if (i8 != 4) {
                            b5 = b3;
                        } else {
                            b5 = b3;
                        }
                        i10 = b5 | b4;
                        objO5 = wceVar4.o0();
                        if (i10 == 0) {
                            objO5 = new cjv(nz5Var, vjvVar, b2);
                            wceVar4.R0(objO5);
                        } else {
                            objO5 = new cjv(nz5Var, vjvVar, b2);
                            wceVar4.R0(objO5);
                        }
                        byte b8 = b3;
                        egcVar2.j(null, gh5VarK2, mapB2, false, f7wVar2, null, null, null, null, null, (Function0) objO5, null, null, wceVar4, 28080, 0, 7137);
                        wce wceVar7 = wceVar4;
                        wceVar7.w(false);
                        z9 = b8;
                        wceVar3 = wceVar7;
                    } else {
                        wceVar2 = wceVar4;
                        z9 = 1;
                        zEquals = jk4Var.equals(jjv.b);
                        fk3Var = fk3.a;
                        if (zEquals) {
                            bpy bpyVarH3 = yjx.h(1271046100, R.string.send_to_coros_error, wceVar2);
                            if (i8 != 4) {
                                z12 = true;
                            } else {
                                z12 = true;
                            }
                            objO3 = wceVar2.o0();
                            if (z12) {
                                r15 = 0;
                                l7lVar2 = l7lVar;
                                Object fruVar2 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                                wceVar2.R0(fruVar2);
                                objO3 = fruVar2;
                            } else {
                                r15 = 0;
                                l7lVar2 = l7lVar;
                                Object fruVar3 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                                wceVar2.R0(fruVar3);
                                objO3 = fruVar3;
                            }
                            d(bpyVarH3, (Function0) ((dfh) objO3), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar2, r15);
                            wceVar2.w(r15);
                            wceVar3 = wceVar2;
                        } else {
                            z10 = true;
                            if (jk4Var.equals(njv.b)) {
                                bpy bpyVarH4 = yjx.h(1271431306, R.string.send_to_coros_too_large_error, wceVar2);
                                if (i8 != 4) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                objO2 = wceVar2.o0();
                                if (z11) {
                                    objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                    wceVar2.R0(objO2);
                                } else {
                                    objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                    wceVar2.R0(objO2);
                                }
                                d(bpyVarH4, (Function0) ((dfh) objO2), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar2, 0);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            } else if (jk4Var.equals(kjvVar)) {
                                wceVar2.F0(-1067352700);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            } else if (jk4Var.equals(ljv.b)) {
                                wceVar2.F0(-1067351292);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            } else {
                                if (jk4Var instanceof ijv) {
                                    throw yjx.p(wceVar2, -1067419553, false);
                                }
                                wceVar2.F0(-1067349596);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            }
                        }
                    }
                    wceVar3.w(z9);
                    obj3 = obj6;
                    obj4 = obj7;
                    function3 = function4;
                    wceVar = wceVar3;
                } else {
                    wce wceVar8 = wceVar4;
                    wceVar8.w0();
                    function3 = function2;
                    obj3 = obj;
                    obj4 = obj2;
                    wceVar = wceVar8;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(vjvVar, nz5Var, obj3, obj4, function3, i, i2, (byte) 12, false);
                }
            }
            i3 |= 3072;
            obj2 = function1;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    if (wceVar4.j(function2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                b = 1;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar4.t0(i3 & 1, z)) {
                    obj5 = qk5.a;
                    if (i11 != 0) {
                        objO8 = wceVar4.o0();
                        if (objO8 == obj5) {
                            objO8 = new mcu((byte) 19);
                            wceVar4.R0(objO8);
                        }
                        obj6 = (Function0) objO8;
                    } else {
                        obj6 = obj;
                    }
                    if (i4 != 0) {
                        objO7 = wceVar4.o0();
                        if (objO7 == obj5) {
                            objO7 = new mcu((byte) 20);
                            wceVar4.R0(objO7);
                        }
                        obj7 = (Function0) objO7;
                    } else {
                        obj7 = obj2;
                    }
                    if (i6 != 0) {
                        objO6 = wceVar4.o0();
                        if (objO6 == obj5) {
                            objO6 = new qhv((byte) 3);
                            wceVar4.R0(objO6);
                        }
                        function4 = (Function1) objO6;
                    } else {
                        function4 = function2;
                    }
                    uhl uhlVarD2 = ut3.d0(vjvVar.m, wceVar4, 0);
                    xj xjVar3 = new xj(b);
                    i8 = i3 & 14;
                    if (i8 != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    objO0 = wceVar4.o0();
                    if (z2) {
                        objO0 = new kiu(vjvVar, b6);
                        wceVar4.R0(objO0);
                    } else {
                        objO0 = new kiu(vjvVar, b6);
                        wceVar4.R0(objO0);
                    }
                    objT = nh60.t(xjVar3, (Function1) objO0, wceVar4, 0);
                    obj8 = (Context) wceVar4.n(AndroidCompositionLocals_androidKt.b);
                    m4w m4wVar3 = vjvVar.k;
                    boolean zJ3 = wceVar4.j(obj8) | wceVar4.j(objT);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z18 = z3 | zJ3;
                    if ((i3 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z19 = z18 | z4;
                    if ((57344 & i3) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z19 | z5;
                    objO1 = wceVar4.o0();
                    if (z6) {
                        objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                        wceVar4.R0(objO1);
                    } else {
                        objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                        wceVar4.R0(objO1);
                    }
                    v5g.j(m4wVar3, (Function2) objO1, wceVar4, 0);
                    l7lVar = l7l.b;
                    o7l o7lVarO3 = o41.O(phw.d(l7lVar, 1.0f));
                    mok mokVarC3 = rj3.c(jy9.c, false);
                    int iHashCode3 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP3 = wceVar4.p();
                    o7l o7lVarF3 = e78.F(wceVar4, o7lVarO3);
                    jk5.j0.getClass();
                    function5 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(function5);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, mokVarC3, ik5.g);
                    h7z.f(wceVar4, q2qVarP3, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF3, ik5.d);
                    z7 = ((wjv) uhlVarD2.getValue()).a instanceof ijv;
                    kjvVar = kjv.b;
                    if (z7) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    b2 = 0;
                    c5q.e(z8, null, y29.G, false, null, null, szr.K(267128660, wceVar4, new y3s(uhlVarD2, vjvVar, (byte) 25)), wceVar4, 1572864, 58);
                    jk4Var = ((wjv) uhlVarD2.getValue()).a;
                    if (jk4Var instanceof mjv) {
                        wceVar4.F0(1269774232);
                        Unit unit3 = Unit.a;
                        i9 = i3 & SyslogConstants.LOG_ALERT;
                        if (i9 != 32) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objO4 = wceVar4.o0();
                        if (z13) {
                            b3 = 1;
                            objO4 = new py5(nz5Var, null, b3);
                            wceVar4.R0(objO4);
                        } else {
                            b3 = 1;
                            objO4 = new py5(nz5Var, null, b3);
                            wceVar4.R0(objO4);
                        }
                        isg.k(wceVar4, unit3, (Function2) objO4);
                        egc egcVar3 = egc.w;
                        f7w f7wVar3 = f7w.Expanded;
                        Map mapB3 = rjk.b(new Pair(f7wVar3, k6w.b));
                        gh5 gh5VarK3 = szr.K(1799979916, wceVar4, new xun(nz5Var, vjvVar, (byte) 23));
                        if (i9 != 32) {
                            b4 = b3;
                        } else {
                            b4 = b3;
                        }
                        if (i8 != 4) {
                            b5 = b3;
                        } else {
                            b5 = b3;
                        }
                        i10 = b5 | b4;
                        objO5 = wceVar4.o0();
                        if (i10 == 0) {
                            objO5 = new cjv(nz5Var, vjvVar, b2);
                            wceVar4.R0(objO5);
                        } else {
                            objO5 = new cjv(nz5Var, vjvVar, b2);
                            wceVar4.R0(objO5);
                        }
                        byte b9 = b3;
                        egcVar3.j(null, gh5VarK3, mapB3, false, f7wVar3, null, null, null, null, null, (Function0) objO5, null, null, wceVar4, 28080, 0, 7137);
                        wce wceVar9 = wceVar4;
                        wceVar9.w(false);
                        z9 = b9;
                        wceVar3 = wceVar9;
                    } else {
                        wceVar2 = wceVar4;
                        z9 = 1;
                        zEquals = jk4Var.equals(jjv.b);
                        fk3Var = fk3.a;
                        if (zEquals) {
                            bpy bpyVarH5 = yjx.h(1271046100, R.string.send_to_coros_error, wceVar2);
                            if (i8 != 4) {
                                z12 = true;
                            } else {
                                z12 = true;
                            }
                            objO3 = wceVar2.o0();
                            if (z12) {
                                r15 = 0;
                                l7lVar2 = l7lVar;
                                Object fruVar4 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                                wceVar2.R0(fruVar4);
                                objO3 = fruVar4;
                            } else {
                                r15 = 0;
                                l7lVar2 = l7lVar;
                                Object fruVar5 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                                wceVar2.R0(fruVar5);
                                objO3 = fruVar5;
                            }
                            d(bpyVarH5, (Function0) ((dfh) objO3), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar2, r15);
                            wceVar2.w(r15);
                            wceVar3 = wceVar2;
                        } else {
                            z10 = true;
                            if (jk4Var.equals(njv.b)) {
                                bpy bpyVarH6 = yjx.h(1271431306, R.string.send_to_coros_too_large_error, wceVar2);
                                if (i8 != 4) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                objO2 = wceVar2.o0();
                                if (z11) {
                                    objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                    wceVar2.R0(objO2);
                                } else {
                                    objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                    wceVar2.R0(objO2);
                                }
                                d(bpyVarH6, (Function0) ((dfh) objO2), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar2, 0);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            } else if (jk4Var.equals(kjvVar)) {
                                wceVar2.F0(-1067352700);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            } else if (jk4Var.equals(ljv.b)) {
                                wceVar2.F0(-1067351292);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            } else {
                                if (jk4Var instanceof ijv) {
                                    throw yjx.p(wceVar2, -1067419553, false);
                                }
                                wceVar2.F0(-1067349596);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            }
                        }
                    }
                    wceVar3.w(z9);
                    obj3 = obj6;
                    obj4 = obj7;
                    function3 = function4;
                    wceVar = wceVar3;
                } else {
                    wce wceVar10 = wceVar4;
                    wceVar10.w0();
                    function3 = function2;
                    obj3 = obj;
                    obj4 = obj2;
                    wceVar = wceVar10;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(vjvVar, nz5Var, obj3, obj4, function3, i, i2, (byte) 12, false);
                }
            }
            i3 |= 24576;
            b = 1;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar4.t0(i3 & 1, z)) {
                obj5 = qk5.a;
                if (i11 != 0) {
                    objO8 = wceVar4.o0();
                    if (objO8 == obj5) {
                        objO8 = new mcu((byte) 19);
                        wceVar4.R0(objO8);
                    }
                    obj6 = (Function0) objO8;
                } else {
                    obj6 = obj;
                }
                if (i4 != 0) {
                    objO7 = wceVar4.o0();
                    if (objO7 == obj5) {
                        objO7 = new mcu((byte) 20);
                        wceVar4.R0(objO7);
                    }
                    obj7 = (Function0) objO7;
                } else {
                    obj7 = obj2;
                }
                if (i6 != 0) {
                    objO6 = wceVar4.o0();
                    if (objO6 == obj5) {
                        objO6 = new qhv((byte) 3);
                        wceVar4.R0(objO6);
                    }
                    function4 = (Function1) objO6;
                } else {
                    function4 = function2;
                }
                uhl uhlVarD3 = ut3.d0(vjvVar.m, wceVar4, 0);
                xj xjVar4 = new xj(b);
                i8 = i3 & 14;
                if (i8 != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                objO0 = wceVar4.o0();
                if (z2) {
                    objO0 = new kiu(vjvVar, b6);
                    wceVar4.R0(objO0);
                } else {
                    objO0 = new kiu(vjvVar, b6);
                    wceVar4.R0(objO0);
                }
                objT = nh60.t(xjVar4, (Function1) objO0, wceVar4, 0);
                obj8 = (Context) wceVar4.n(AndroidCompositionLocals_androidKt.b);
                m4w m4wVar4 = vjvVar.k;
                boolean zJ4 = wceVar4.j(obj8) | wceVar4.j(objT);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z110 = z3 | zJ4;
                if ((i3 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z111 = z110 | z4;
                if ((57344 & i3) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z111 | z5;
                objO1 = wceVar4.o0();
                if (z6) {
                    objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                    wceVar4.R0(objO1);
                } else {
                    objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                    wceVar4.R0(objO1);
                }
                v5g.j(m4wVar4, (Function2) objO1, wceVar4, 0);
                l7lVar = l7l.b;
                o7l o7lVarO4 = o41.O(phw.d(l7lVar, 1.0f));
                mok mokVarC4 = rj3.c(jy9.c, false);
                int iHashCode4 = Long.hashCode(wceVar4.T);
                q2q q2qVarP4 = wceVar4.p();
                o7l o7lVarF4 = e78.F(wceVar4, o7lVarO4);
                jk5.j0.getClass();
                function5 = ik5.b;
                wceVar4.J0();
                if (wceVar4.S) {
                    wceVar4.o(function5);
                } else {
                    wceVar4.U0();
                }
                h7z.f(wceVar4, mokVarC4, ik5.g);
                h7z.f(wceVar4, q2qVarP4, ik5.f);
                h7z.b(wceVar4, Integer.valueOf(iHashCode4), ik5.j);
                h7z.e(wceVar4, ik5.k);
                h7z.f(wceVar4, o7lVarF4, ik5.d);
                z7 = ((wjv) uhlVarD3.getValue()).a instanceof ijv;
                kjvVar = kjv.b;
                if (z7) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                b2 = 0;
                c5q.e(z8, null, y29.G, false, null, null, szr.K(267128660, wceVar4, new y3s(uhlVarD3, vjvVar, (byte) 25)), wceVar4, 1572864, 58);
                jk4Var = ((wjv) uhlVarD3.getValue()).a;
                if (jk4Var instanceof mjv) {
                    wceVar4.F0(1269774232);
                    Unit unit4 = Unit.a;
                    i9 = i3 & SyslogConstants.LOG_ALERT;
                    if (i9 != 32) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objO4 = wceVar4.o0();
                    if (z13) {
                        b3 = 1;
                        objO4 = new py5(nz5Var, null, b3);
                        wceVar4.R0(objO4);
                    } else {
                        b3 = 1;
                        objO4 = new py5(nz5Var, null, b3);
                        wceVar4.R0(objO4);
                    }
                    isg.k(wceVar4, unit4, (Function2) objO4);
                    egc egcVar4 = egc.w;
                    f7w f7wVar4 = f7w.Expanded;
                    Map mapB4 = rjk.b(new Pair(f7wVar4, k6w.b));
                    gh5 gh5VarK4 = szr.K(1799979916, wceVar4, new xun(nz5Var, vjvVar, (byte) 23));
                    if (i9 != 32) {
                        b4 = b3;
                    } else {
                        b4 = b3;
                    }
                    if (i8 != 4) {
                        b5 = b3;
                    } else {
                        b5 = b3;
                    }
                    i10 = b5 | b4;
                    objO5 = wceVar4.o0();
                    if (i10 == 0) {
                        objO5 = new cjv(nz5Var, vjvVar, b2);
                        wceVar4.R0(objO5);
                    } else {
                        objO5 = new cjv(nz5Var, vjvVar, b2);
                        wceVar4.R0(objO5);
                    }
                    byte b10 = b3;
                    egcVar4.j(null, gh5VarK4, mapB4, false, f7wVar4, null, null, null, null, null, (Function0) objO5, null, null, wceVar4, 28080, 0, 7137);
                    wce wceVar11 = wceVar4;
                    wceVar11.w(false);
                    z9 = b10;
                    wceVar3 = wceVar11;
                } else {
                    wceVar2 = wceVar4;
                    z9 = 1;
                    zEquals = jk4Var.equals(jjv.b);
                    fk3Var = fk3.a;
                    if (zEquals) {
                        bpy bpyVarH7 = yjx.h(1271046100, R.string.send_to_coros_error, wceVar2);
                        if (i8 != 4) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        objO3 = wceVar2.o0();
                        if (z12) {
                            r15 = 0;
                            l7lVar2 = l7lVar;
                            Object fruVar6 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                            wceVar2.R0(fruVar6);
                            objO3 = fruVar6;
                        } else {
                            r15 = 0;
                            l7lVar2 = l7lVar;
                            Object fruVar7 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                            wceVar2.R0(fruVar7);
                            objO3 = fruVar7;
                        }
                        d(bpyVarH7, (Function0) ((dfh) objO3), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar2, r15);
                        wceVar2.w(r15);
                        wceVar3 = wceVar2;
                    } else {
                        z10 = true;
                        if (jk4Var.equals(njv.b)) {
                            bpy bpyVarH8 = yjx.h(1271431306, R.string.send_to_coros_too_large_error, wceVar2);
                            if (i8 != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            objO2 = wceVar2.o0();
                            if (z11) {
                                objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                wceVar2.R0(objO2);
                            } else {
                                objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                wceVar2.R0(objO2);
                            }
                            d(bpyVarH8, (Function0) ((dfh) objO2), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar2, 0);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        } else if (jk4Var.equals(kjvVar)) {
                            wceVar2.F0(-1067352700);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        } else if (jk4Var.equals(ljv.b)) {
                            wceVar2.F0(-1067351292);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        } else {
                            if (jk4Var instanceof ijv) {
                                throw yjx.p(wceVar2, -1067419553, false);
                            }
                            wceVar2.F0(-1067349596);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        }
                    }
                }
                wceVar3.w(z9);
                obj3 = obj6;
                obj4 = obj7;
                function3 = function4;
                wceVar = wceVar3;
            } else {
                wce wceVar12 = wceVar4;
                wceVar12.w0();
                function3 = function2;
                obj3 = obj;
                obj4 = obj2;
                wceVar = wceVar12;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(vjvVar, nz5Var, obj3, obj4, function3, i, i2, (byte) 12, false);
            }
        }
        i3 |= 384;
        obj = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                obj2 = function1;
                if (wceVar4.j(obj2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    if (wceVar4.j(function2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                b = 1;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar4.t0(i3 & 1, z)) {
                    obj5 = qk5.a;
                    if (i11 != 0) {
                        objO8 = wceVar4.o0();
                        if (objO8 == obj5) {
                            objO8 = new mcu((byte) 19);
                            wceVar4.R0(objO8);
                        }
                        obj6 = (Function0) objO8;
                    } else {
                        obj6 = obj;
                    }
                    if (i4 != 0) {
                        objO7 = wceVar4.o0();
                        if (objO7 == obj5) {
                            objO7 = new mcu((byte) 20);
                            wceVar4.R0(objO7);
                        }
                        obj7 = (Function0) objO7;
                    } else {
                        obj7 = obj2;
                    }
                    if (i6 != 0) {
                        objO6 = wceVar4.o0();
                        if (objO6 == obj5) {
                            objO6 = new qhv((byte) 3);
                            wceVar4.R0(objO6);
                        }
                        function4 = (Function1) objO6;
                    } else {
                        function4 = function2;
                    }
                    uhl uhlVarD4 = ut3.d0(vjvVar.m, wceVar4, 0);
                    xj xjVar5 = new xj(b);
                    i8 = i3 & 14;
                    if (i8 != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    objO0 = wceVar4.o0();
                    if (z2) {
                        objO0 = new kiu(vjvVar, b6);
                        wceVar4.R0(objO0);
                    } else {
                        objO0 = new kiu(vjvVar, b6);
                        wceVar4.R0(objO0);
                    }
                    objT = nh60.t(xjVar5, (Function1) objO0, wceVar4, 0);
                    obj8 = (Context) wceVar4.n(AndroidCompositionLocals_androidKt.b);
                    m4w m4wVar5 = vjvVar.k;
                    boolean zJ5 = wceVar4.j(obj8) | wceVar4.j(objT);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z112 = z3 | zJ5;
                    if ((i3 & 7168) == 2048) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z113 = z112 | z4;
                    if ((57344 & i3) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z113 | z5;
                    objO1 = wceVar4.o0();
                    if (z6) {
                        objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                        wceVar4.R0(objO1);
                    } else {
                        objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                        wceVar4.R0(objO1);
                    }
                    v5g.j(m4wVar5, (Function2) objO1, wceVar4, 0);
                    l7lVar = l7l.b;
                    o7l o7lVarO5 = o41.O(phw.d(l7lVar, 1.0f));
                    mok mokVarC5 = rj3.c(jy9.c, false);
                    int iHashCode5 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP5 = wceVar4.p();
                    o7l o7lVarF5 = e78.F(wceVar4, o7lVarO5);
                    jk5.j0.getClass();
                    function5 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(function5);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, mokVarC5, ik5.g);
                    h7z.f(wceVar4, q2qVarP5, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF5, ik5.d);
                    z7 = ((wjv) uhlVarD4.getValue()).a instanceof ijv;
                    kjvVar = kjv.b;
                    if (z7) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    b2 = 0;
                    c5q.e(z8, null, y29.G, false, null, null, szr.K(267128660, wceVar4, new y3s(uhlVarD4, vjvVar, (byte) 25)), wceVar4, 1572864, 58);
                    jk4Var = ((wjv) uhlVarD4.getValue()).a;
                    if (jk4Var instanceof mjv) {
                        wceVar4.F0(1269774232);
                        Unit unit5 = Unit.a;
                        i9 = i3 & SyslogConstants.LOG_ALERT;
                        if (i9 != 32) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        objO4 = wceVar4.o0();
                        if (z13) {
                            b3 = 1;
                            objO4 = new py5(nz5Var, null, b3);
                            wceVar4.R0(objO4);
                        } else {
                            b3 = 1;
                            objO4 = new py5(nz5Var, null, b3);
                            wceVar4.R0(objO4);
                        }
                        isg.k(wceVar4, unit5, (Function2) objO4);
                        egc egcVar5 = egc.w;
                        f7w f7wVar5 = f7w.Expanded;
                        Map mapB5 = rjk.b(new Pair(f7wVar5, k6w.b));
                        gh5 gh5VarK5 = szr.K(1799979916, wceVar4, new xun(nz5Var, vjvVar, (byte) 23));
                        if (i9 != 32) {
                            b4 = b3;
                        } else {
                            b4 = b3;
                        }
                        if (i8 != 4) {
                            b5 = b3;
                        } else {
                            b5 = b3;
                        }
                        i10 = b5 | b4;
                        objO5 = wceVar4.o0();
                        if (i10 == 0) {
                            objO5 = new cjv(nz5Var, vjvVar, b2);
                            wceVar4.R0(objO5);
                        } else {
                            objO5 = new cjv(nz5Var, vjvVar, b2);
                            wceVar4.R0(objO5);
                        }
                        byte b11 = b3;
                        egcVar5.j(null, gh5VarK5, mapB5, false, f7wVar5, null, null, null, null, null, (Function0) objO5, null, null, wceVar4, 28080, 0, 7137);
                        wce wceVar13 = wceVar4;
                        wceVar13.w(false);
                        z9 = b11;
                        wceVar3 = wceVar13;
                    } else {
                        wceVar2 = wceVar4;
                        z9 = 1;
                        zEquals = jk4Var.equals(jjv.b);
                        fk3Var = fk3.a;
                        if (zEquals) {
                            bpy bpyVarH9 = yjx.h(1271046100, R.string.send_to_coros_error, wceVar2);
                            if (i8 != 4) {
                                z12 = true;
                            } else {
                                z12 = true;
                            }
                            objO3 = wceVar2.o0();
                            if (z12) {
                                r15 = 0;
                                l7lVar2 = l7lVar;
                                Object fruVar8 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                                wceVar2.R0(fruVar8);
                                objO3 = fruVar8;
                            } else {
                                r15 = 0;
                                l7lVar2 = l7lVar;
                                Object fruVar9 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                                wceVar2.R0(fruVar9);
                                objO3 = fruVar9;
                            }
                            d(bpyVarH9, (Function0) ((dfh) objO3), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar2, r15);
                            wceVar2.w(r15);
                            wceVar3 = wceVar2;
                        } else {
                            z10 = true;
                            if (jk4Var.equals(njv.b)) {
                                bpy bpyVarH10 = yjx.h(1271431306, R.string.send_to_coros_too_large_error, wceVar2);
                                if (i8 != 4) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                objO2 = wceVar2.o0();
                                if (z11) {
                                    objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                    wceVar2.R0(objO2);
                                } else {
                                    objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                    wceVar2.R0(objO2);
                                }
                                d(bpyVarH10, (Function0) ((dfh) objO2), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar2, 0);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            } else if (jk4Var.equals(kjvVar)) {
                                wceVar2.F0(-1067352700);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            } else if (jk4Var.equals(ljv.b)) {
                                wceVar2.F0(-1067351292);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            } else {
                                if (jk4Var instanceof ijv) {
                                    throw yjx.p(wceVar2, -1067419553, false);
                                }
                                wceVar2.F0(-1067349596);
                                wceVar2.w(false);
                                wceVar3 = wceVar2;
                                z9 = z10;
                            }
                        }
                    }
                    wceVar3.w(z9);
                    obj3 = obj6;
                    obj4 = obj7;
                    function3 = function4;
                    wceVar = wceVar3;
                } else {
                    wce wceVar14 = wceVar4;
                    wceVar14.w0();
                    function3 = function2;
                    obj3 = obj;
                    obj4 = obj2;
                    wceVar = wceVar14;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(vjvVar, nz5Var, obj3, obj4, function3, i, i2, (byte) 12, false);
                }
            }
            i3 |= 24576;
            b = 1;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar4.t0(i3 & 1, z)) {
                obj5 = qk5.a;
                if (i11 != 0) {
                    objO8 = wceVar4.o0();
                    if (objO8 == obj5) {
                        objO8 = new mcu((byte) 19);
                        wceVar4.R0(objO8);
                    }
                    obj6 = (Function0) objO8;
                } else {
                    obj6 = obj;
                }
                if (i4 != 0) {
                    objO7 = wceVar4.o0();
                    if (objO7 == obj5) {
                        objO7 = new mcu((byte) 20);
                        wceVar4.R0(objO7);
                    }
                    obj7 = (Function0) objO7;
                } else {
                    obj7 = obj2;
                }
                if (i6 != 0) {
                    objO6 = wceVar4.o0();
                    if (objO6 == obj5) {
                        objO6 = new qhv((byte) 3);
                        wceVar4.R0(objO6);
                    }
                    function4 = (Function1) objO6;
                } else {
                    function4 = function2;
                }
                uhl uhlVarD5 = ut3.d0(vjvVar.m, wceVar4, 0);
                xj xjVar6 = new xj(b);
                i8 = i3 & 14;
                if (i8 != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                objO0 = wceVar4.o0();
                if (z2) {
                    objO0 = new kiu(vjvVar, b6);
                    wceVar4.R0(objO0);
                } else {
                    objO0 = new kiu(vjvVar, b6);
                    wceVar4.R0(objO0);
                }
                objT = nh60.t(xjVar6, (Function1) objO0, wceVar4, 0);
                obj8 = (Context) wceVar4.n(AndroidCompositionLocals_androidKt.b);
                m4w m4wVar6 = vjvVar.k;
                boolean zJ6 = wceVar4.j(obj8) | wceVar4.j(objT);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z114 = z3 | zJ6;
                if ((i3 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z115 = z114 | z4;
                if ((57344 & i3) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z115 | z5;
                objO1 = wceVar4.o0();
                if (z6) {
                    objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                    wceVar4.R0(objO1);
                } else {
                    objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                    wceVar4.R0(objO1);
                }
                v5g.j(m4wVar6, (Function2) objO1, wceVar4, 0);
                l7lVar = l7l.b;
                o7l o7lVarO6 = o41.O(phw.d(l7lVar, 1.0f));
                mok mokVarC6 = rj3.c(jy9.c, false);
                int iHashCode6 = Long.hashCode(wceVar4.T);
                q2q q2qVarP6 = wceVar4.p();
                o7l o7lVarF6 = e78.F(wceVar4, o7lVarO6);
                jk5.j0.getClass();
                function5 = ik5.b;
                wceVar4.J0();
                if (wceVar4.S) {
                    wceVar4.o(function5);
                } else {
                    wceVar4.U0();
                }
                h7z.f(wceVar4, mokVarC6, ik5.g);
                h7z.f(wceVar4, q2qVarP6, ik5.f);
                h7z.b(wceVar4, Integer.valueOf(iHashCode6), ik5.j);
                h7z.e(wceVar4, ik5.k);
                h7z.f(wceVar4, o7lVarF6, ik5.d);
                z7 = ((wjv) uhlVarD5.getValue()).a instanceof ijv;
                kjvVar = kjv.b;
                if (z7) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                b2 = 0;
                c5q.e(z8, null, y29.G, false, null, null, szr.K(267128660, wceVar4, new y3s(uhlVarD5, vjvVar, (byte) 25)), wceVar4, 1572864, 58);
                jk4Var = ((wjv) uhlVarD5.getValue()).a;
                if (jk4Var instanceof mjv) {
                    wceVar4.F0(1269774232);
                    Unit unit6 = Unit.a;
                    i9 = i3 & SyslogConstants.LOG_ALERT;
                    if (i9 != 32) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objO4 = wceVar4.o0();
                    if (z13) {
                        b3 = 1;
                        objO4 = new py5(nz5Var, null, b3);
                        wceVar4.R0(objO4);
                    } else {
                        b3 = 1;
                        objO4 = new py5(nz5Var, null, b3);
                        wceVar4.R0(objO4);
                    }
                    isg.k(wceVar4, unit6, (Function2) objO4);
                    egc egcVar6 = egc.w;
                    f7w f7wVar6 = f7w.Expanded;
                    Map mapB6 = rjk.b(new Pair(f7wVar6, k6w.b));
                    gh5 gh5VarK6 = szr.K(1799979916, wceVar4, new xun(nz5Var, vjvVar, (byte) 23));
                    if (i9 != 32) {
                        b4 = b3;
                    } else {
                        b4 = b3;
                    }
                    if (i8 != 4) {
                        b5 = b3;
                    } else {
                        b5 = b3;
                    }
                    i10 = b5 | b4;
                    objO5 = wceVar4.o0();
                    if (i10 == 0) {
                        objO5 = new cjv(nz5Var, vjvVar, b2);
                        wceVar4.R0(objO5);
                    } else {
                        objO5 = new cjv(nz5Var, vjvVar, b2);
                        wceVar4.R0(objO5);
                    }
                    byte b12 = b3;
                    egcVar6.j(null, gh5VarK6, mapB6, false, f7wVar6, null, null, null, null, null, (Function0) objO5, null, null, wceVar4, 28080, 0, 7137);
                    wce wceVar15 = wceVar4;
                    wceVar15.w(false);
                    z9 = b12;
                    wceVar3 = wceVar15;
                } else {
                    wceVar2 = wceVar4;
                    z9 = 1;
                    zEquals = jk4Var.equals(jjv.b);
                    fk3Var = fk3.a;
                    if (zEquals) {
                        bpy bpyVarH11 = yjx.h(1271046100, R.string.send_to_coros_error, wceVar2);
                        if (i8 != 4) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        objO3 = wceVar2.o0();
                        if (z12) {
                            r15 = 0;
                            l7lVar2 = l7lVar;
                            Object fruVar10 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                            wceVar2.R0(fruVar10);
                            objO3 = fruVar10;
                        } else {
                            r15 = 0;
                            l7lVar2 = l7lVar;
                            Object fruVar11 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                            wceVar2.R0(fruVar11);
                            objO3 = fruVar11;
                        }
                        d(bpyVarH11, (Function0) ((dfh) objO3), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar2, r15);
                        wceVar2.w(r15);
                        wceVar3 = wceVar2;
                    } else {
                        z10 = true;
                        if (jk4Var.equals(njv.b)) {
                            bpy bpyVarH12 = yjx.h(1271431306, R.string.send_to_coros_too_large_error, wceVar2);
                            if (i8 != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            objO2 = wceVar2.o0();
                            if (z11) {
                                objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                wceVar2.R0(objO2);
                            } else {
                                objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                wceVar2.R0(objO2);
                            }
                            d(bpyVarH12, (Function0) ((dfh) objO2), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar2, 0);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        } else if (jk4Var.equals(kjvVar)) {
                            wceVar2.F0(-1067352700);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        } else if (jk4Var.equals(ljv.b)) {
                            wceVar2.F0(-1067351292);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        } else {
                            if (jk4Var instanceof ijv) {
                                throw yjx.p(wceVar2, -1067419553, false);
                            }
                            wceVar2.F0(-1067349596);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        }
                    }
                }
                wceVar3.w(z9);
                obj3 = obj6;
                obj4 = obj7;
                function3 = function4;
                wceVar = wceVar3;
            } else {
                wce wceVar16 = wceVar4;
                wceVar16.w0();
                function3 = function2;
                obj3 = obj;
                obj4 = obj2;
                wceVar = wceVar16;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(vjvVar, nz5Var, obj3, obj4, function3, i, i2, (byte) 12, false);
            }
        }
        i3 |= 3072;
        obj2 = function1;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                if (wceVar4.j(function2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            b = 1;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar4.t0(i3 & 1, z)) {
                obj5 = qk5.a;
                if (i11 != 0) {
                    objO8 = wceVar4.o0();
                    if (objO8 == obj5) {
                        objO8 = new mcu((byte) 19);
                        wceVar4.R0(objO8);
                    }
                    obj6 = (Function0) objO8;
                } else {
                    obj6 = obj;
                }
                if (i4 != 0) {
                    objO7 = wceVar4.o0();
                    if (objO7 == obj5) {
                        objO7 = new mcu((byte) 20);
                        wceVar4.R0(objO7);
                    }
                    obj7 = (Function0) objO7;
                } else {
                    obj7 = obj2;
                }
                if (i6 != 0) {
                    objO6 = wceVar4.o0();
                    if (objO6 == obj5) {
                        objO6 = new qhv((byte) 3);
                        wceVar4.R0(objO6);
                    }
                    function4 = (Function1) objO6;
                } else {
                    function4 = function2;
                }
                uhl uhlVarD6 = ut3.d0(vjvVar.m, wceVar4, 0);
                xj xjVar7 = new xj(b);
                i8 = i3 & 14;
                if (i8 != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                objO0 = wceVar4.o0();
                if (z2) {
                    objO0 = new kiu(vjvVar, b6);
                    wceVar4.R0(objO0);
                } else {
                    objO0 = new kiu(vjvVar, b6);
                    wceVar4.R0(objO0);
                }
                objT = nh60.t(xjVar7, (Function1) objO0, wceVar4, 0);
                obj8 = (Context) wceVar4.n(AndroidCompositionLocals_androidKt.b);
                m4w m4wVar7 = vjvVar.k;
                boolean zJ7 = wceVar4.j(obj8) | wceVar4.j(objT);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z116 = z3 | zJ7;
                if ((i3 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z117 = z116 | z4;
                if ((57344 & i3) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z117 | z5;
                objO1 = wceVar4.o0();
                if (z6) {
                    objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                    wceVar4.R0(objO1);
                } else {
                    objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                    wceVar4.R0(objO1);
                }
                v5g.j(m4wVar7, (Function2) objO1, wceVar4, 0);
                l7lVar = l7l.b;
                o7l o7lVarO7 = o41.O(phw.d(l7lVar, 1.0f));
                mok mokVarC7 = rj3.c(jy9.c, false);
                int iHashCode7 = Long.hashCode(wceVar4.T);
                q2q q2qVarP7 = wceVar4.p();
                o7l o7lVarF7 = e78.F(wceVar4, o7lVarO7);
                jk5.j0.getClass();
                function5 = ik5.b;
                wceVar4.J0();
                if (wceVar4.S) {
                    wceVar4.o(function5);
                } else {
                    wceVar4.U0();
                }
                h7z.f(wceVar4, mokVarC7, ik5.g);
                h7z.f(wceVar4, q2qVarP7, ik5.f);
                h7z.b(wceVar4, Integer.valueOf(iHashCode7), ik5.j);
                h7z.e(wceVar4, ik5.k);
                h7z.f(wceVar4, o7lVarF7, ik5.d);
                z7 = ((wjv) uhlVarD6.getValue()).a instanceof ijv;
                kjvVar = kjv.b;
                if (z7) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                b2 = 0;
                c5q.e(z8, null, y29.G, false, null, null, szr.K(267128660, wceVar4, new y3s(uhlVarD6, vjvVar, (byte) 25)), wceVar4, 1572864, 58);
                jk4Var = ((wjv) uhlVarD6.getValue()).a;
                if (jk4Var instanceof mjv) {
                    wceVar4.F0(1269774232);
                    Unit unit7 = Unit.a;
                    i9 = i3 & SyslogConstants.LOG_ALERT;
                    if (i9 != 32) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    objO4 = wceVar4.o0();
                    if (z13) {
                        b3 = 1;
                        objO4 = new py5(nz5Var, null, b3);
                        wceVar4.R0(objO4);
                    } else {
                        b3 = 1;
                        objO4 = new py5(nz5Var, null, b3);
                        wceVar4.R0(objO4);
                    }
                    isg.k(wceVar4, unit7, (Function2) objO4);
                    egc egcVar7 = egc.w;
                    f7w f7wVar7 = f7w.Expanded;
                    Map mapB7 = rjk.b(new Pair(f7wVar7, k6w.b));
                    gh5 gh5VarK7 = szr.K(1799979916, wceVar4, new xun(nz5Var, vjvVar, (byte) 23));
                    if (i9 != 32) {
                        b4 = b3;
                    } else {
                        b4 = b3;
                    }
                    if (i8 != 4) {
                        b5 = b3;
                    } else {
                        b5 = b3;
                    }
                    i10 = b5 | b4;
                    objO5 = wceVar4.o0();
                    if (i10 == 0) {
                        objO5 = new cjv(nz5Var, vjvVar, b2);
                        wceVar4.R0(objO5);
                    } else {
                        objO5 = new cjv(nz5Var, vjvVar, b2);
                        wceVar4.R0(objO5);
                    }
                    byte b13 = b3;
                    egcVar7.j(null, gh5VarK7, mapB7, false, f7wVar7, null, null, null, null, null, (Function0) objO5, null, null, wceVar4, 28080, 0, 7137);
                    wce wceVar17 = wceVar4;
                    wceVar17.w(false);
                    z9 = b13;
                    wceVar3 = wceVar17;
                } else {
                    wceVar2 = wceVar4;
                    z9 = 1;
                    zEquals = jk4Var.equals(jjv.b);
                    fk3Var = fk3.a;
                    if (zEquals) {
                        bpy bpyVarH13 = yjx.h(1271046100, R.string.send_to_coros_error, wceVar2);
                        if (i8 != 4) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        objO3 = wceVar2.o0();
                        if (z12) {
                            r15 = 0;
                            l7lVar2 = l7lVar;
                            Object fruVar12 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                            wceVar2.R0(fruVar12);
                            objO3 = fruVar12;
                        } else {
                            r15 = 0;
                            l7lVar2 = l7lVar;
                            Object fruVar13 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                            wceVar2.R0(fruVar13);
                            objO3 = fruVar13;
                        }
                        d(bpyVarH13, (Function0) ((dfh) objO3), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar2, r15);
                        wceVar2.w(r15);
                        wceVar3 = wceVar2;
                    } else {
                        z10 = true;
                        if (jk4Var.equals(njv.b)) {
                            bpy bpyVarH14 = yjx.h(1271431306, R.string.send_to_coros_too_large_error, wceVar2);
                            if (i8 != 4) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            objO2 = wceVar2.o0();
                            if (z11) {
                                objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                wceVar2.R0(objO2);
                            } else {
                                objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                                wceVar2.R0(objO2);
                            }
                            d(bpyVarH14, (Function0) ((dfh) objO2), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar2, 0);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        } else if (jk4Var.equals(kjvVar)) {
                            wceVar2.F0(-1067352700);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        } else if (jk4Var.equals(ljv.b)) {
                            wceVar2.F0(-1067351292);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        } else {
                            if (jk4Var instanceof ijv) {
                                throw yjx.p(wceVar2, -1067419553, false);
                            }
                            wceVar2.F0(-1067349596);
                            wceVar2.w(false);
                            wceVar3 = wceVar2;
                            z9 = z10;
                        }
                    }
                }
                wceVar3.w(z9);
                obj3 = obj6;
                obj4 = obj7;
                function3 = function4;
                wceVar = wceVar3;
            } else {
                wce wceVar18 = wceVar4;
                wceVar18.w0();
                function3 = function2;
                obj3 = obj;
                obj4 = obj2;
                wceVar = wceVar18;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(vjvVar, nz5Var, obj3, obj4, function3, i, i2, (byte) 12, false);
            }
        }
        i3 |= 24576;
        b = 1;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar4.t0(i3 & 1, z)) {
            obj5 = qk5.a;
            if (i11 != 0) {
                objO8 = wceVar4.o0();
                if (objO8 == obj5) {
                    objO8 = new mcu((byte) 19);
                    wceVar4.R0(objO8);
                }
                obj6 = (Function0) objO8;
            } else {
                obj6 = obj;
            }
            if (i4 != 0) {
                objO7 = wceVar4.o0();
                if (objO7 == obj5) {
                    objO7 = new mcu((byte) 20);
                    wceVar4.R0(objO7);
                }
                obj7 = (Function0) objO7;
            } else {
                obj7 = obj2;
            }
            if (i6 != 0) {
                objO6 = wceVar4.o0();
                if (objO6 == obj5) {
                    objO6 = new qhv((byte) 3);
                    wceVar4.R0(objO6);
                }
                function4 = (Function1) objO6;
            } else {
                function4 = function2;
            }
            uhl uhlVarD7 = ut3.d0(vjvVar.m, wceVar4, 0);
            xj xjVar8 = new xj(b);
            i8 = i3 & 14;
            if (i8 != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            objO0 = wceVar4.o0();
            if (z2) {
                objO0 = new kiu(vjvVar, b6);
                wceVar4.R0(objO0);
            } else {
                objO0 = new kiu(vjvVar, b6);
                wceVar4.R0(objO0);
            }
            objT = nh60.t(xjVar8, (Function1) objO0, wceVar4, 0);
            obj8 = (Context) wceVar4.n(AndroidCompositionLocals_androidKt.b);
            m4w m4wVar8 = vjvVar.k;
            boolean zJ8 = wceVar4.j(obj8) | wceVar4.j(objT);
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z118 = z3 | zJ8;
            if ((i3 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z119 = z118 | z4;
            if ((57344 & i3) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z119 | z5;
            objO1 = wceVar4.o0();
            if (z6) {
                objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                wceVar4.R0(objO1);
            } else {
                objO1 = new q65(obj8, objT, obj6, obj7, function4, null, (byte) 3);
                wceVar4.R0(objO1);
            }
            v5g.j(m4wVar8, (Function2) objO1, wceVar4, 0);
            l7lVar = l7l.b;
            o7l o7lVarO8 = o41.O(phw.d(l7lVar, 1.0f));
            mok mokVarC8 = rj3.c(jy9.c, false);
            int iHashCode8 = Long.hashCode(wceVar4.T);
            q2q q2qVarP8 = wceVar4.p();
            o7l o7lVarF8 = e78.F(wceVar4, o7lVarO8);
            jk5.j0.getClass();
            function5 = ik5.b;
            wceVar4.J0();
            if (wceVar4.S) {
                wceVar4.o(function5);
            } else {
                wceVar4.U0();
            }
            h7z.f(wceVar4, mokVarC8, ik5.g);
            h7z.f(wceVar4, q2qVarP8, ik5.f);
            h7z.b(wceVar4, Integer.valueOf(iHashCode8), ik5.j);
            h7z.e(wceVar4, ik5.k);
            h7z.f(wceVar4, o7lVarF8, ik5.d);
            z7 = ((wjv) uhlVarD7.getValue()).a instanceof ijv;
            kjvVar = kjv.b;
            if (z7) {
                z8 = true;
            } else {
                z8 = true;
            }
            b2 = 0;
            c5q.e(z8, null, y29.G, false, null, null, szr.K(267128660, wceVar4, new y3s(uhlVarD7, vjvVar, (byte) 25)), wceVar4, 1572864, 58);
            jk4Var = ((wjv) uhlVarD7.getValue()).a;
            if (jk4Var instanceof mjv) {
                wceVar4.F0(1269774232);
                Unit unit8 = Unit.a;
                i9 = i3 & SyslogConstants.LOG_ALERT;
                if (i9 != 32) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                objO4 = wceVar4.o0();
                if (z13) {
                    b3 = 1;
                    objO4 = new py5(nz5Var, null, b3);
                    wceVar4.R0(objO4);
                } else {
                    b3 = 1;
                    objO4 = new py5(nz5Var, null, b3);
                    wceVar4.R0(objO4);
                }
                isg.k(wceVar4, unit8, (Function2) objO4);
                egc egcVar8 = egc.w;
                f7w f7wVar8 = f7w.Expanded;
                Map mapB8 = rjk.b(new Pair(f7wVar8, k6w.b));
                gh5 gh5VarK8 = szr.K(1799979916, wceVar4, new xun(nz5Var, vjvVar, (byte) 23));
                if (i9 != 32) {
                    b4 = b3;
                } else {
                    b4 = b3;
                }
                if (i8 != 4) {
                    b5 = b3;
                } else {
                    b5 = b3;
                }
                i10 = b5 | b4;
                objO5 = wceVar4.o0();
                if (i10 == 0) {
                    objO5 = new cjv(nz5Var, vjvVar, b2);
                    wceVar4.R0(objO5);
                } else {
                    objO5 = new cjv(nz5Var, vjvVar, b2);
                    wceVar4.R0(objO5);
                }
                byte b14 = b3;
                egcVar8.j(null, gh5VarK8, mapB8, false, f7wVar8, null, null, null, null, null, (Function0) objO5, null, null, wceVar4, 28080, 0, 7137);
                wce wceVar19 = wceVar4;
                wceVar19.w(false);
                z9 = b14;
                wceVar3 = wceVar19;
            } else {
                wceVar2 = wceVar4;
                z9 = 1;
                zEquals = jk4Var.equals(jjv.b);
                fk3Var = fk3.a;
                if (zEquals) {
                    bpy bpyVarH15 = yjx.h(1271046100, R.string.send_to_coros_error, wceVar2);
                    if (i8 != 4) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    objO3 = wceVar2.o0();
                    if (z12) {
                        r15 = 0;
                        l7lVar2 = l7lVar;
                        Object fruVar14 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                        wceVar2.R0(fruVar14);
                        objO3 = fruVar14;
                    } else {
                        r15 = 0;
                        l7lVar2 = l7lVar;
                        Object fruVar15 = new fru(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 29);
                        wceVar2.R0(fruVar15);
                        objO3 = fruVar15;
                    }
                    d(bpyVarH15, (Function0) ((dfh) objO3), fk3Var.a(o41.Z(l7lVar2), ka3Var), wceVar2, r15);
                    wceVar2.w(r15);
                    wceVar3 = wceVar2;
                } else {
                    z10 = true;
                    if (jk4Var.equals(njv.b)) {
                        bpy bpyVarH16 = yjx.h(1271431306, R.string.send_to_coros_too_large_error, wceVar2);
                        if (i8 != 4) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        objO2 = wceVar2.o0();
                        if (z11) {
                            objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                            wceVar2.R0(objO2);
                        } else {
                            objO2 = new djv(0, vjvVar, vjv.class, "hideBottomSheet", "hideBottomSheet()V", 0, (byte) 0);
                            wceVar2.R0(objO2);
                        }
                        d(bpyVarH16, (Function0) ((dfh) objO2), fk3Var.a(o41.Z(l7lVar), ka3Var), wceVar2, 0);
                        wceVar2.w(false);
                        wceVar3 = wceVar2;
                        z9 = z10;
                    } else if (jk4Var.equals(kjvVar)) {
                        wceVar2.F0(-1067352700);
                        wceVar2.w(false);
                        wceVar3 = wceVar2;
                        z9 = z10;
                    } else if (jk4Var.equals(ljv.b)) {
                        wceVar2.F0(-1067351292);
                        wceVar2.w(false);
                        wceVar3 = wceVar2;
                        z9 = z10;
                    } else {
                        if (jk4Var instanceof ijv) {
                            throw yjx.p(wceVar2, -1067419553, false);
                        }
                        wceVar2.F0(-1067349596);
                        wceVar2.w(false);
                        wceVar3 = wceVar2;
                        z9 = z10;
                    }
                }
            }
            wceVar3.w(z9);
            obj3 = obj6;
            obj4 = obj7;
            function3 = function4;
            wceVar = wceVar3;
        } else {
            wce wceVar110 = wceVar4;
            wceVar110.w0();
            function3 = function2;
            obj3 = obj;
            obj4 = obj2;
            wceVar = wceVar110;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi(vjvVar, nz5Var, obj3, obj4, function3, i, i2, (byte) 12, false);
        }
    }

    public static final void F(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-151618505);
        byte b = 1;
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            l7l l7lVar = l7l.b;
            jy9Var.F(phw.o(l7lVar, 122.0f, 20.0f), 0.0f, false, wceVar, 6, 6);
            jy9Var.F(phw.o(l7lVar, 231.0f, 40.0f), 0.0f, false, wceVar, 6, 6);
            jy9Var.F(phw.o(l7lVar, 122.0f, 20.0f), 0.0f, false, wceVar, 6, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, b);
        }
    }

    public static final void G(final b0x b0xVar, final boolean z, final boolean z2, final boolean z3, final float f, final o7l o7lVar, rk5 rk5Var, final int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(34653226);
        int i2 = i | (wceVar.h(b0xVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.i(z2) ? 256 : 128) | (wceVar.i(z3) ? 2048 : 1024) | (wceVar.e(f) ? 16384 : 8192) | (wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            w5x w5xVarB = ub1.b(f, z3 ? uq50.a0() : uq50.b0(0.0f, 7, null), "itemY", wceVar, ((i2 >> 12) & 14) | 3072, 20);
            o7l o7lVarM = ga20.m(l7l.b, z2 ? 1.0f : 0.0f);
            boolean zH = wceVar.h(w5xVarB) | ((i2 & 7168) == 2048);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new le2(z3, (Object) w5xVarB, (byte) 10);
                wceVar.R0(objO0);
            }
            k(b0xVar, z, ln1.Z(o7lVarM, (Function1) objO0).d(o7lVar), wceVar, i2 & 126);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(z, z2, z3, f, o7lVar, i) { // from class: u2t
                public final /* synthetic */ boolean c;
                public final /* synthetic */ boolean d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ float f;
                public final /* synthetic */ o7l g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    isi.G(this.b, this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void H(l1x l1xVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(668491502);
        int i2 = (wceVar.h(l1xVar) ? 4 : 2) | i;
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            p9q.n(l1xVar.a.c, phw.n(l7l.b, cn1.b0(wceVar, 500)), false, wceVar, 0, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(l1xVar, i, b);
        }
    }

    public static final void I(nix nixVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1038312154);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(nixVar) ? 4 : 2) | i;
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
            bx9 bx9Var = t94.a;
            ss4 ss4Var = ss4.f;
            mx8 mx8Var = zfx.a;
            ss4Var.g(new pa4(py8.d), phw.e(o7lVar, 1.0f), na4.Lg, oa4.Outline, null, null, szr.K(50481054, wceVar, new x9w(nixVar, function0, (byte) 3)), wceVar, 12586368, SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 21, i, o7lVar, (Object) nixVar, (Object) function0);
        }
    }

    public static final void J(nnx nnxVar, bpy bpyVar, rk5 rk5Var, int i) {
        bpy bpyVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2096747081);
        int i2 = (wceVar.h(nnxVar) ? 4 : 2) | i | (wceVar.h(bpyVar) ? 32 : 16);
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            bpyVar2 = bpyVar;
            wceVar.w0();
        } else if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
            wceVar.F0(634288534);
            y8x y8xVar = y8x.a;
            mx8 mx8Var = zfx.a;
            bpyVar2 = bpyVar;
            y8xVar.a(bpyVar2, new q8x(yx8.d, b29.d), null, j8x.Strong, m8x.Sm, null, false, wceVar, ((i2 >> 3) & 14) | 27648, 228);
            wceVar.w(false);
        } else {
            bpyVar2 = bpyVar;
            if (!Intrinsics.f(nnxVar, lnx.INSTANCE)) {
                throw yjx.p(wceVar, 634286130, false);
            }
            wceVar.F0(634302213);
            h1r h1rVar = i1r.Companion;
            i1r i1rVarZ = chj.Z(nnxVar);
            h1rVar.getClass();
            h1r.a(i1rVarZ).c(j1r.Small, wceVar, 6);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(nnxVar, bpyVar2, i, (byte) 15);
        }
    }

    public static final void K(ek3 ek3Var, ruz ruzVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1468249845);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ek3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(ruzVar) : wceVar.j(ruzVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            String str = ruzVar.a;
            if (str == null) {
                wceVar.F0(-684030156);
                wceVar.w(false);
            } else {
                wceVar.F0(-684030155);
                i(ek3Var, str, function0, ruzVar.b, wceVar, i2 & 910);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) ek3Var, (Object) ruzVar, (Object) function0, i, (byte) 29);
        }
    }

    public static final void L(yj00 yj00Var, Function1 function1, o7l o7lVar, fyv fyvVar, Function1 function2, rk5 rk5Var, int i) {
        yj00Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2010403172);
        int i2 = i | (wceVar.h(yj00Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(fyvVar) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192);
        byte b = 1;
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            t3w t3wVar = yj00Var.a;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            gh5 gh5VarK = szr.K(1269406309, wceVar, new wj00(yj00Var, b2));
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new chy(function1, (byte) 11);
                wceVar.R0(objO0);
            }
            d8j.v(t3wVar, o7lVarE, gh5VarK, (Function1) objO0, wceVar, 432);
            if (fyvVar != null) {
                wceVar.F0(1174286020);
                wceVar.A0(-100666714, fyvVar);
                fc3 fc3VarU = sao.U(false, false, wceVar, 54, 0);
                boolean zH = wceVar.h(fc3VarU);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new o3w(fc3VarU, null, b);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, fc3VarU, (Function2) objO1);
                o2o.b(null, fc3VarU, false, false, function2, szr.K(549170643, wceVar, new wj00(yj00Var, b)), wceVar, (i2 & 57344) | 196992, 9);
                wceVar = wceVar;
                wceVar.w(false);
                wceVar.w(false);
            } else {
                wceVar.F0(1175124012);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx((Object) yj00Var, function1, (Object) o7lVar, (Object) fyvVar, (Object) function2, i, (byte) 9);
        }
    }

    public static final float M(h0p h0pVar, int i) {
        h0pVar.getClass();
        return h0pVar.d.d() + (h0pVar.d.c() - i);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 A[PHI: r6
  0x0048: PHI (r6v35 int) = (r6v4 int), (r6v20 int), (r6v20 int), (r6v22 int), (r6v31 int), (r6v31 int), (r6v42 int) binds: [B:94:0x016c, B:63:0x00e5, B:65:0x00eb, B:57:0x00cd, B:39:0x0087, B:41:0x008d, B:22:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0066 A[PHI: r6
  0x0066: PHI (r6v32 int) = (r6v5 int), (r6v20 int), (r6v20 int), (r6v23 int), (r6v31 int), (r6v40 int), (r6v41 int) binds: [B:93:0x0164, B:67:0x00ef, B:69:0x00f5, B:56:0x00c6, B:41:0x008d, B:29:0x005e, B:28:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    public static final String O(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = i;
        if (i6 < 0 || i2 > bArr.length || i6 > i2) {
            StringBuilder sb = new StringBuilder("size=");
            h18.o(bArr.length, i6, " beginIndex=", " endIndex=", sb);
            bwm.j(i2, sb);
            return null;
        }
        char[] cArr = new char[i2 - i6];
        int i7 = 0;
        while (i6 < i2) {
            byte b = bArr[i6];
            if (b >= 0) {
                int i8 = i7 + 1;
                cArr[i7] = (char) b;
                i6++;
                while (i6 < i2) {
                    byte b2 = bArr[i6];
                    if (b2 < 0) {
                        break;
                    }
                    i6++;
                    cArr[i8] = (char) b2;
                    i8++;
                }
                Unit unit = Unit.a;
                i7 = i8;
            } else {
                if ((b >> 5) == -2) {
                    int i9 = i6 + 1;
                    if (i2 <= i9) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                    } else {
                        byte b3 = bArr[i9];
                        if ((b3 & 192) == 128) {
                            int i10 = (b << 6) ^ (b3 ^ 3968);
                            if (i10 < 128) {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                Unit unit2 = Unit.a;
                            } else {
                                int i11 = i7 + 1;
                                cArr[i7] = (char) i10;
                                Unit unit3 = Unit.a;
                                i3 = i11;
                            }
                            i5 = 2;
                            i6 += i5;
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                        }
                    }
                    Unit unit4 = Unit.a;
                    i5 = 1;
                    i6 += i5;
                } else if ((b >> 4) == -2) {
                    int i12 = i6 + 2;
                    if (i2 <= i12) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        Unit unit5 = Unit.a;
                        int i13 = i6 + 1;
                        if (i2 <= i13 || (bArr[i13] & 192) != 128) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                    } else {
                        byte b4 = bArr[i6 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i12];
                            if ((b5 & 192) == 128) {
                                int i14 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                if (i14 < 2048) {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                } else {
                                    if (55296 > i14 || i14 >= 57344) {
                                        int i15 = i7 + 1;
                                        cArr[i7] = (char) i14;
                                        Unit unit6 = Unit.a;
                                        i3 = i15;
                                    } else {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    }
                                    i5 = 3;
                                }
                                Unit unit7 = Unit.a;
                                i5 = 3;
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                Unit unit8 = Unit.a;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            Unit unit9 = Unit.a;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else if ((b >> 3) == -2) {
                    int i16 = i6 + 3;
                    if (i2 <= i16) {
                        i3 = i7 + 1;
                        cArr[i7] = 65533;
                        Unit unit10 = Unit.a;
                        int i17 = i6 + 1;
                        if (i2 <= i17 || (bArr[i17] & 192) != 128) {
                            i5 = 1;
                        } else {
                            int i18 = i6 + 2;
                            if (i2 <= i18 || (bArr[i18] & 192) != 128) {
                                i5 = 2;
                            } else {
                                i5 = 3;
                            }
                        }
                    } else {
                        byte b6 = bArr[i6 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i6 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i16];
                                if ((b8 & 192) == 128) {
                                    int i19 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    if (i19 > 1114111) {
                                        i3 = i7 + 1;
                                        cArr[i7] = 65533;
                                    } else {
                                        if ((55296 > i19 || i19 >= 57344) && i19 >= 65536) {
                                            if (i19 != 65533) {
                                                cArr[i7] = (char) ((i19 >>> 10) + 55232);
                                                i4 = i7 + 2;
                                                cArr[i7 + 1] = (char) ((i19 & 1023) + 56320);
                                            } else {
                                                cArr[i7] = 65533;
                                                i4 = i7 + 1;
                                            }
                                            Unit unit11 = Unit.a;
                                            i3 = i4;
                                        } else {
                                            i3 = i7 + 1;
                                            cArr[i7] = 65533;
                                        }
                                        i5 = 4;
                                    }
                                    Unit unit12 = Unit.a;
                                    i5 = 4;
                                } else {
                                    i3 = i7 + 1;
                                    cArr[i7] = 65533;
                                    Unit unit13 = Unit.a;
                                    i5 = 3;
                                }
                            } else {
                                i3 = i7 + 1;
                                cArr[i7] = 65533;
                                Unit unit14 = Unit.a;
                                i5 = 2;
                            }
                        } else {
                            i3 = i7 + 1;
                            cArr[i7] = 65533;
                            Unit unit15 = Unit.a;
                            i5 = 1;
                        }
                    }
                    i6 += i5;
                } else {
                    i3 = i7 + 1;
                    cArr[i7] = 65533;
                    i6++;
                }
                i7 = i3;
            }
        }
        return c.i(cArr, 0, i7);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[LOOP:0: B:19:0x0048->B:20:0x004a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069 A[LOOP:1: B:22:0x005c->B:26:0x0069, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003b -> B:18:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object P(defpackage.swx r8, defpackage.x23 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.udy
            if (r0 == 0) goto L13
            r0 = r9
            udy r0 = (defpackage.udy) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            udy r0 = new udy
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            swx r8 = r0.h
            defpackage.hzg.W(r9)
            goto L3e
        L29:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L30:
            defpackage.hzg.W(r9)
        L33:
            r0.h = r8
            r0.j = r3
            java.lang.Object r9 = defpackage.swx.c(r8, r0)
            if (r9 != r1) goto L3e
            return r1
        L3e:
            msq r9 = (defpackage.msq) r9
            java.util.List r2 = r9.a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L48:
            if (r6 >= r4) goto L56
            java.lang.Object r7 = r2.get(r6)
            ssq r7 = (defpackage.ssq) r7
            r7.a()
            int r6 = r6 + 1
            goto L48
        L56:
            java.util.List r9 = r9.a
            int r2 = r9.size()
        L5c:
            if (r5 >= r2) goto L6c
            java.lang.Object r4 = r9.get(r5)
            ssq r4 = (defpackage.ssq) r4
            boolean r4 = r4.d
            if (r4 == 0) goto L69
            goto L33
        L69:
            int r5 = r5 + 1
            goto L5c
        L6c:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.isi.P(swx, x23):java.lang.Object");
    }

    public static final String Q(y210 y210Var) {
        StringBuilder sb = new StringBuilder("type: " + y210Var);
        sb.append('\n');
        sb.append("hashCode: " + y210Var.hashCode());
        sb.append('\n');
        sb.append("javaClass: " + y210Var.getClass().getCanonicalName());
        sb.append('\n');
        for (eh8 eh8VarC = y210Var.C(); eh8VarC != null; eh8VarC = eh8VarC.h()) {
            sb.append("fqName: ".concat(p69.c.o(eh8VarC)));
            sb.append('\n');
            sb.append("javaClass: " + eh8VarC.getClass().getCanonicalName());
            sb.append('\n');
        }
        return sb.toString();
    }

    public static final void S(hz0 hz0Var, hsi hsiVar) {
        hz0Var.getClass();
        hsiVar.getClass();
        hz0Var.b(hsiVar.a);
    }

    public static void T(hij hijVar, String str, Severity severity) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        hijVar.logMessage(str, severity, aaaVar);
    }

    public static long U(lop lopVar, int i, int i2) {
        lopVar.M(i);
        if (lopVar.a() < 5) {
            return -9223372036854775807L;
        }
        int iM = lopVar.m();
        if ((8388608 & iM) != 0 || ((2096896 & iM) >> 8) != i2 || (iM & 32) == 0 || lopVar.z() < 7 || lopVar.a() < 7 || (lopVar.z() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        lopVar.k(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static final void V(BaseFragment baseFragment, Function0 function0) {
        baseFragment.getViewLifecycleOwner().getLifecycle().a(new rdu(function0));
    }

    public static final Object W(fvy fvyVar, Function2 function2) {
        cn3.b0(fvyVar, new qj9(cn1.P(fvyVar.f.getContext()).o(fvyVar.g, fvyVar, fvyVar.e)));
        return wsy.e(fvyVar, false, fvyVar, function2);
    }

    public static final eu20 X(it20 it20Var) {
        uu20 uu20Var;
        it20Var.getClass();
        long j = it20Var.a;
        vie vieVar = it20Var.b;
        String str = it20Var.c;
        boolean z = it20Var.e;
        int i = it20Var.d;
        g50 g50Var = it20Var.f;
        switch (g50Var == null ? -1 : jt20.a[g50Var.ordinal()]) {
            case -1:
                uu20Var = uu20.Other;
                break;
            case 0:
            default:
                k530.a();
                return null;
            case 1:
                uu20Var = uu20.Other;
                break;
            case 2:
                uu20Var = uu20.OvernightSpot;
                break;
            case 3:
                uu20Var = uu20.Water;
                break;
            case 4:
                uu20Var = uu20.Navigation;
                break;
            case 5:
                uu20Var = uu20.Landmark;
                break;
            case 6:
                uu20Var = uu20.EventMarker;
                break;
        }
        return new eu20(j, vieVar, z, str, i, uu20Var);
    }

    public static final Object Y(long j, Function2 function2, Continuation continuation) {
        if (j <= 0) {
            throw new TimeoutCancellationException("Timed out immediately", null);
        }
        Object objW = W(new fvy(j, continuation), function2);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objW;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object Z(long j, Function2 function2, Continuation continuation) {
        gvy gvyVar;
        els elsVar;
        if (continuation instanceof gvy) {
            gvyVar = (gvy) continuation;
            int i = gvyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                gvyVar.j = i - Level.ALL_INT;
            } else {
                gvyVar = new gvy(continuation);
            }
        } else {
            gvyVar = new gvy(continuation);
        }
        Object obj = gvyVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gvyVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            if (j > 0) {
                els elsVar2 = new els();
                try {
                    gvyVar.h = elsVar2;
                    gvyVar.j = 1;
                    fvy fvyVar = new fvy(j, gvyVar);
                    elsVar2.b = fvyVar;
                    Object objW = W(fvyVar, function2);
                    return objW == vo6Var ? vo6Var : objW;
                } catch (TimeoutCancellationException e) {
                    e = e;
                    elsVar = elsVar2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        elsVar = gvyVar.h;
        try {
            hzg.W(obj);
            return obj;
        } catch (TimeoutCancellationException e2) {
            e = e2;
        }
        if (e.b != elsVar.b) {
            throw e;
        }
        return null;
    }

    public static final void a(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        Function0 function2 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-703084382);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.E;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            jy9 jy9Var = jy9.r;
            jy9Var.t(new bpy(R.string.navigator_start), null, function0, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, y29.C, 7), null, false, false, a9g.b, ex8.k, 0, 0, wceVar, ((i2 << 6) & 896) | 113246256, 0, 3696);
            jy9Var.y(new bpy(R.string.show_map), null, function1, phw.e(l7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 3120, 4080);
            function2 = function1;
            e78.d(wceVar, phw.g(l7lVar, f));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function2, i, (byte) 2);
        }
    }

    public static final Object a0(long j, Function2 function2, yk6 yk6Var) {
        return Z(cn1.n0(j), function2, yk6Var);
    }

    public static final void b(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1329219056);
        if (wceVar.t0(i & 1, i != 0)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.navigator_free_dialog_description);
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            zfx.b.getClass();
            float f = y29.D;
            l7l l7lVar = l7l.b;
            vlfVar.I(bpyVar, ut3.H0(l7lVar, f, 0.0f, 2), new uhy(3), l29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            e78.d(wceVar, phw.g(l7lVar, y29.E));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 18);
        }
    }

    public static final void c(hyn hynVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-239338995);
        int i2 = (wceVar.h(hynVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            chg.y.C(new apy("Plant ID Debug Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-738917520, wceVar, new xun(hynVar, function1, b)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(hynVar, function1, i, (byte) 22);
        }
    }

    public static final void d(bpy bpyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1981342127);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            e3o e3oVar = e3o.u;
            c39 c39Var = c39.LONG;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            e3oVar.f(bpyVar, function0, o7lVar, c39Var, bx8.I, null, null, null, mwy.b, null, null, false, wceVar, (i2 & 14) | 100666368 | (i2 & SyslogConstants.LOG_ALERT) | (i2 & 896), 0, 3808);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bjv(bpyVar, function0, o7lVar, i, (byte) 0);
        }
    }

    public static final void e(mix mixVar, rk5 rk5Var, int i) {
        Object objA0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1703799937);
        int i2 = (wceVar.j(mixVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(new j42(y29.G, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean zH = wceVar.h(mixVar.a);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                lix lixVar = mixVar.a;
                if (lixVar instanceof kix) {
                    objA0 = k4q.a0(context, ((kix) lixVar).a);
                } else {
                    if (!(lixVar instanceof jix)) {
                        k530.a();
                        return;
                    }
                    objA0 = ((jix) lixVar).a;
                }
                objO0 = objA0;
                wceVar.R0(objO0);
            }
            x8g x8gVar = (x8g) objO0;
            ofj ofjVar = ofj.p;
            m8g m8gVar = m8g.Medium;
            mx8 mx8Var = zfx.a;
            ofjVar.o(x8gVar, null, null, m8gVar, r29.d, wceVar, 3120, 4);
            vlf.u.J(mixVar.b, new uvh(1.0f, true), null, l29.d, viy.Size150, 0, 0, null, null, null, wceVar, 24576, 996);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(mixVar, i, (byte) 7);
        }
    }

    public static final void f(nix nixVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2033268303);
        int i2 = i | (wceVar.h(nixVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            jy9 jy9Var = jy9.r;
            cpy cpyVar = nixVar.d;
            jy9Var.t(cpyVar, cpyVar, function0, phw.e(l7lVar, 1.0f), xp3.MD, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 27648, 0, 4064);
            cpy cpyVar2 = nixVar.e;
            if (cpyVar2 == null) {
                wceVar.F0(-1939515531);
                wceVar.w(false);
            } else {
                wceVar.F0(-1939515530);
                vlf vlfVar = vlf.u;
                tiy tiyVar = tiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.C(cpyVar2, tiyVar, phw.e(l7lVar, 1.0f), null, new uhy(3), r29.d, 0, 0, null, wceVar, 432, 0, 968);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(nixVar, function0, i, (byte) 14);
        }
    }

    public static final void g(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-812500160);
        if (wceVar.t0(i & 1, i != 0)) {
            zfx.b.getClass();
            float f = y29.H;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            b2p b2pVarO0 = cn3.o0(R.drawable.img_navigate_free, wceVar, 0);
            o7l o7lVarG = phw.g(phw.r(l7lVar, 90.0f), 120.0f);
            owt owtVarB = pwt.b(y29.p);
            o7lVarG.getClass();
            oo3.h(b2pVarO0, uq50.d0(wceVar, R.string.navigator_free_dialog_content_description_img), isg.X(o7lVarG, 12.0f, owtVarB, false, 28), null, ofj.l, 0.0f, null, wceVar, 24584, SyslogConstants.LOG_AUDIT);
            e78.d(wceVar, phw.g(l7lVar, y29.G));
            vlf.u.y(new bpy(R.string.navigator_free_dialog_title), null, new uhy(3), l29.d, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            wceVar = wceVar;
            e78.d(wceVar, phw.g(l7lVar, y29.E));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 19);
        }
    }

    public static final void h(nix nixVar, rk5 rk5Var, int i) {
        nnx nnxVar = nixVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1723422185);
        int i2 = (wceVar.h(nixVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVarC);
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
            J(nnxVar, nixVar.b, wceVar, 0);
            vlf vlfVar = vlf.u;
            cpy cpyVar = nixVar.c;
            riy riyVar = riy.Size300;
            mx8 mx8Var = zfx.a;
            vlfVar.y(cpyVar, null, null, l29.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            qri.r(nnxVar, null, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(nixVar, i, (byte) 6);
        }
    }

    public static final void i(ek3 ek3Var, String str, Function0 function0, boolean z, rk5 rk5Var, int i) {
        int i2;
        String str2;
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-482608868);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ek3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i2 |= wceVar.h(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z2 = z;
            i2 |= wceVar.i(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z3 = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            j740.g(z2, ek3Var.a(l7l.b, jy9.k), null, null, null, szr.K(99797828, wceVar, new lb((Object) pwt.b(y29.m), (Object) function0, (Object) str2, (Object) uhlVar, (Object) ub1.b(((Boolean) uhlVar.getValue()).booleanValue() ? 1.0f : 0.0f, null, "MapInsetAlpha", wceVar, 3072, 22), (byte) 22)), wceVar, ((i2 >> 9) & 14) | 196608, 28);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) ek3Var, (Object) str, (Object) function0, z, i, (byte) 25);
        }
    }

    public static final void j(yj00 yj00Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-626767189);
        int i2 = (wceVar.h(yj00Var) ? 4 : 2) | i;
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            i99 i99Var = yj00Var.d;
            if (i99Var == null || i99Var.a.b.isEmpty()) {
                i99Var = null;
            }
            if (i99Var == null) {
                wceVar.F0(-1798368654);
                wceVar.w(false);
            } else {
                wceVar.F0(-1798368653);
                zfx.b.getClass();
                s2j.A(i99Var, ut3.J0(l7l.b, 0.0f, y29.A, 0.0f, 0.0f, 13), 4, v7x.Compact, wceVar, 3456, 0);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xj00(yj00Var, i, b);
        }
    }

    public static final void k(b0x b0xVar, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1405724587);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(b0xVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            b2p b2pVar = b0xVar.b;
            String str = b0xVar.a;
            yh6 yh6Var = ofj.g;
            o7l o7lVarN = phw.n(o7lVar, auh.a);
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            o7l o7lVarM = l7l.b;
            if (z) {
                wceVar.F0(2010408652);
                zfx.b.getClass();
                y29 y29Var = y29.a;
                o7lVarM = uq50.m(o7lVarM, 2.0f, cz8.d.d(wceVar), owtVar);
                wceVar.w(false);
            } else {
                wceVar.F0(2010672679);
                wceVar.w(false);
            }
            oo3.h(b2pVar, str, o7lVarI.d(o7lVarM), null, yh6Var, 0.0f, null, wceVar, 24584, SyslogConstants.LOG_AUDIT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) b0xVar, z, (Object) o7lVar, i, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5 A[PHI: r1 r2
  0x00a5: PHI (r1v26 int) = (r1v10 int), (r1v8 int), (r1v27 int) binds: [B:64:0x00b1, B:58:0x00a1, B:59:0x00a3] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r2v13 dlo) = (r2v5 dlo), (r2v3 dlo), (r2v3 dlo) binds: [B:64:0x00b1, B:58:0x00a1, B:59:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x0131  */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void l(final tfg tfgVar, dlo dloVar, final boolean z, boolean z2, rk5 rk5Var, final int i, final int i2) {
        int i3;
        final dlo dloVar2;
        final boolean z3;
        boolean z4;
        f6s f6sVarE;
        int i4;
        dlo dloVar3;
        boolean z5;
        l7l l7lVar;
        dlo dloVar4;
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1444247912);
        int i5 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i5 == 0) {
            i3 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(tfgVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 2) == 0) {
                dloVar2 = dloVar;
                int i6 = wceVar.h(dloVar2) ? 256 : 128;
                i3 |= i6;
            } else {
                dloVar2 = dloVar;
            }
            i3 |= i6;
        } else {
            dloVar2 = dloVar;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.i(z) ? 2048 : 1024;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                z3 = z2;
                i3 |= wceVar.i(z3) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i3 & 1, z4)) {
                wceVar.y0();
                if ((i & 1) != 0 || wceVar.R()) {
                    if ((i2 & 2) != 0) {
                        dloVar2 = dlo.e;
                        i3 &= -897;
                    }
                    if (i7 != 0) {
                        i4 = i3;
                        dloVar3 = dloVar2;
                        z5 = false;
                    }
                    wceVar.x();
                    l7lVar = l7l.b;
                    if (z5) {
                        wceVar.F0(-1392600184);
                        b0f.e(phw.d(l7lVar, 1.0f), 0.0f, null, false, wceVar, 6, 14);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1392521382);
                        wceVar.w(false);
                    }
                    if (tfgVar.b.isEmpty()) {
                        dloVar4 = dloVar3;
                        wceVar.F0(-1392120614);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1392471565);
                        dloVar4 = dloVar3;
                        tsi.f(tfgVar, dloVar4, fk3Var.a(phw.e(ut3.H0(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.J, 7), y29.D, 0.0f, 2), 1.0f), jy9.j), 0.0f, 0.0f, 0.0f, z, wceVar, ((i4 >> 3) & 126) | ((i4 << 9) & 3670016), 56);
                        wceVar = wceVar;
                        wceVar.w(false);
                    }
                    dloVar2 = dloVar4;
                    z3 = z5;
                } else {
                    wceVar.w0();
                    if ((i2 & 2) != 0) {
                        i3 &= -897;
                    }
                }
                i4 = i3;
                dloVar3 = dloVar2;
                z5 = z3;
                wceVar.x();
                l7lVar = l7l.b;
                if (z5) {
                    wceVar.F0(-1392600184);
                    b0f.e(phw.d(l7lVar, 1.0f), 0.0f, null, false, wceVar, 6, 14);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1392521382);
                    wceVar.w(false);
                }
                if (tfgVar.b.isEmpty()) {
                    wceVar.F0(-1392471565);
                    dloVar4 = dloVar3;
                    tsi.f(tfgVar, dloVar4, fk3Var.a(phw.e(ut3.H0(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.J, 7), y29.D, 0.0f, 2), 1.0f), jy9.j), 0.0f, 0.0f, 0.0f, z, wceVar, ((i4 >> 3) & 126) | ((i4 << 9) & 3670016), 56);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    dloVar4 = dloVar3;
                    wceVar.F0(-1392120614);
                    wceVar.w(false);
                }
                dloVar2 = dloVar4;
                z3 = z5;
            } else {
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: nyk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        isi.l(tfgVar, dloVar2, z, z3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 24576;
        z3 = z2;
        if ((i3 & 9363) != 9362) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i3 & 1, z4)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if ((i2 & 2) != 0) {
                    dloVar2 = dlo.e;
                    i3 &= -897;
                }
                if (i7 != 0) {
                    i4 = i3;
                    dloVar3 = dloVar2;
                    z5 = false;
                } else {
                    i4 = i3;
                    dloVar3 = dloVar2;
                    z5 = z3;
                }
            } else {
                if ((i2 & 2) != 0) {
                    dloVar2 = dlo.e;
                    i3 &= -897;
                }
                if (i7 != 0) {
                    i4 = i3;
                    dloVar3 = dloVar2;
                    z5 = false;
                } else {
                    i4 = i3;
                    dloVar3 = dloVar2;
                    z5 = z3;
                }
            }
            wceVar.x();
            l7lVar = l7l.b;
            if (z5) {
                wceVar.F0(-1392600184);
                b0f.e(phw.d(l7lVar, 1.0f), 0.0f, null, false, wceVar, 6, 14);
                wceVar.w(false);
            } else {
                wceVar.F0(-1392521382);
                wceVar.w(false);
            }
            if (tfgVar.b.isEmpty()) {
                wceVar.F0(-1392471565);
                dloVar4 = dloVar3;
                tsi.f(tfgVar, dloVar4, fk3Var.a(phw.e(ut3.H0(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.J, 7), y29.D, 0.0f, 2), 1.0f), jy9.j), 0.0f, 0.0f, 0.0f, z, wceVar, ((i4 >> 3) & 126) | ((i4 << 9) & 3670016), 56);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                dloVar4 = dloVar3;
                wceVar.F0(-1392120614);
                wceVar.w(false);
            }
            dloVar2 = dloVar4;
            z3 = z5;
        } else {
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: nyk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    isi.l(tfgVar, dloVar2, z, z3, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void m(int i, rk5 rk5Var, Function0 function0, Function1 function1) {
        wce wceVar;
        vlf vlfVar = vlf.t;
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(753636905);
        int i2 = (wceVar2.j(function0) ? 4 : 2) | i | (wceVar2.j(function1) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(0, vlfVar);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            WeakHashMap weakHashMap = p530.x;
            int iG0 = (int) ln1.G0(uq50.j(wsy.a(wceVar2).e, wceVar2).a(), wceVar2);
            zfx.b.getClass();
            int iG1 = (int) ln1.G0(y29.G, wceVar2);
            egc egcVar = egc.w;
            f7w f7wVar = f7w.MidExpanded;
            wceVar2.F0(-1604346989);
            float fS0 = ln1.s0(wceVar2, ((Number) uhlVar.getValue()).intValue());
            wceVar2.w(false);
            Map mapE = sjk.e(new Pair(f7wVar, new l6w(fS0)), new Pair(f7w.Hidden, m6w.b));
            gh5 gh5VarK = szr.K(-1074446651, wceVar2, new sj6(iG1, iG0, uhlVar, uhlVar2, function0, function1));
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO2 = wceVar2.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new ksk(function1, (byte) 11);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            egcVar.j(null, gh5VarK, mapE, false, f7wVar, null, null, null, null, null, (Function0) objO2, null, null, wceVar, 27696, 0, 7137);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new apl(function0, function1, i);
        }
    }

    public static final void n(mek mekVar, String str, jhk jhkVar, Function0 function0, o7l o7lVar, h5k h5kVar, gh5 gh5Var, Function2 function2, rk5 rk5Var, int i) {
        mek mekVar2;
        int i2;
        String str2;
        wce wceVar;
        mekVar.getClass();
        str.getClass();
        jhkVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(473451660);
        if ((i & 48) == 0) {
            mekVar2 = mekVar;
            i2 = (wceVar2.h(mekVar2) ? 32 : 16) | i;
        } else {
            mekVar2 = mekVar;
            i2 = i;
        }
        if ((i & 384) == 0) {
            str2 = str;
            i2 |= wceVar2.h(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar2.h(jhkVar) : wceVar2.j(jhkVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? wceVar2.h(h5kVar) : wceVar2.j(h5kVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar2.j(gh5Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= wceVar2.j(function2) ? 67108864 : 33554432;
        }
        if (wceVar2.t0(i2 & 1, (38347921 & i2) != 38347920)) {
            List list = igk.a;
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = new bek((byte) 10);
                wceVar2.R0(objO0);
            }
            int i3 = i2 >> 3;
            wceVar = wceVar2;
            ftj.a.a(o7lVar, mekVar2, jhkVar, str2, function0, h5kVar, null, (Function1) objO0, null, null, nh60.b, gh5Var, null, null, null, null, null, null, null, null, function2, null, null, wceVar, 12582912 | ((i2 >> 15) & 14) | (i2 & SyslogConstants.LOG_ALERT) | 512 | (i3 & 896) | ((i2 << 3) & 7168) | (57344 & i2) | (i3 & 458752), ((i2 >> 18) & SyslogConstants.LOG_ALERT) | 6, (i2 >> 24) & 14, 7336768);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p94(mekVar, str, jhkVar, function0, o7lVar, h5kVar, gh5Var, function2, i);
        }
    }

    public static final void o(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(733876653);
        int i2 = i | 6;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarO = o41.O(szr.V(phw.d(l7lVar, 1.0f), szr.L(wceVar2), 14));
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarO, y29.G, 0.0f, 2);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(uq50.d0(wceVar2, R.string.explore_search_results_nls_info_sheet_title));
            riy riyVar = riy.Size300;
            l29 l29Var = l29.d;
            o7lVar2 = l7lVar;
            vlfVar.y(apyVarF, null, null, l29Var, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
            e78.d(wceVar2, phw.g(o7lVar2, y29.D));
            vlfVar.C(dpy.f(uq50.d0(wceVar2, R.string.explore_search_results_nls_info_sheet_body)), tiy.Size200, null, null, null, l29Var, 0, 0, null, wceVar2, 48, 0, 988);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 0);
        }
    }

    public static final void p(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1880316219);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar).e, wceVar).a();
            float fB0 = cn1.b0(wceVar, (int) (((i2i) ((e430) wceVar.n(lm5.u))).b() & 4294967295L));
            f7w f7wVar = f7w.Expanded;
            Map mapE = sjk.e(new Pair(f7wVar, new l6w((fB0 * 0.33f) + fA)), new Pair(f7w.Hidden, m6w.b));
            o7lVar2 = l7l.b;
            egc.w.j(o7lVar2, zi3.d, mapE, false, f7wVar, null, null, null, null, null, function0, null, null, wceVar, 24630, i2 & 14, 7144);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar2, i, (byte) 14);
        }
    }

    public static final void q(lkp lkpVar, int i, yi7 yi7Var, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        lkpVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-347927334);
        int i3 = i2 | (wceVar2.h(lkpVar) ? 4 : 2) | (wceVar2.f(i) ? 32 : 16) | (wceVar2.h(yi7Var) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.j(function1) ? 16384 : 8192) | (wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            if (e1iVarA.j.b()) {
                function1.invoke();
            }
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVar, 0.0f, y29.I, 1);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            float f = y29.G;
            l7l l7lVar = l7l.b;
            vlfVar.y(new apy(lkpVar.a), ut3.J0(l7lVar, f, 0.0f, 0.0f, 0.0f, 14), null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 996);
            o7l o7lVarT = e78.T(l7lVar, "ParkRecommendedGuidesSection.GuidesLazyRow");
            cso csoVarN = ut3.N(f, f, f, 0.0f, 8);
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            boolean z = ((i3 & 896) == 256) | ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 7168) == 2048);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                ur urVar = new ur((Object) lkpVar, (Object) yi7Var, i, (Object) function0, (byte) 5);
                wceVar2.R0(urVar);
                objO0 = urVar;
            }
            p45.f(o7lVarT, e1iVarA, csoVarN, j42Var, null, null, false, null, (Function1) objO0, wceVar2, 6, 488);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p(lkpVar, i, yi7Var, function0, function1, o7lVar, i2);
        }
    }

    public static final void r(u3q u3qVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        Object obj;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1350053918);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(u3qVar) : wceVar.j(u3qVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (u3qVar == null) {
                obj = null;
            } else if (u3qVar instanceof s3q) {
                obj = ((s3q) u3qVar).a;
            } else {
                if (!(u3qVar instanceof t3q)) {
                    k530.a();
                    return;
                }
                obj = ((t3q) u3qVar).a;
            }
            Object obj2 = obj;
            mx8 mx8Var = zfx.a;
            long jD = hz8.d.d(wceVar);
            ka3 ka3Var = jy9.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = phw.n(l7lVar, 128.0f);
            boolean zG = wceVar.g(jD);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == qk5.a) {
                objO0 = new jc8(jD, (byte) 28);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(hzg.i(yg8.x(o7lVarN, (Function1) objO0), pwt.a), false, null, null, function0, 15);
            mok mokVarC = rj3.c(ka3Var, false);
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
            if (obj2 != null) {
                wceVar.F0(427922715);
                p45.c(obj2, uq50.d0(wceVar, R.string.tagalong_pet_form_add_photo_content_description), phw.n(l7lVar, 128.0f), null, ofj.g, wceVar, 1573248, 4024);
                wceVar.w(false);
            } else {
                wceVar.F0(428241147);
                ofj ofjVar = ofj.p;
                mx8 mx8Var2 = mx8.a;
                ofjVar.o(fx8.n, uq50.d0(wceVar, R.string.tagalong_pet_form_add_photo_content_description), null, m8g.Large, null, wceVar, 3072, 20);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(u3qVar, function0, i, (byte) 5);
        }
    }

    public static final void s(final bpy bpyVar, final String str, final u3q u3qVar, final boolean z, final boolean z2, final Function0 function0, final Function0 function1, final Function1 function2, final Function0 function3, final o7l o7lVar, final Function0 function4, final boolean z3, final boolean z4, rk5 rk5Var, final int i, final int i2) {
        int i3;
        int i4;
        boolean z5;
        boolean z6;
        str.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(515043882);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(bpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? wceVar.h(u3qVar) : wceVar.j(u3qVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.i(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i3 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= wceVar.j(function2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= wceVar.j(function3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= wceVar.h(o7lVar) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(function4) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.i(z3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.i(z4) ? 256 : 128;
        }
        if (wceVar.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            x05 x05VarA = v05.a(new j42(y29.G, true, new b31((byte) 25)), jy9.p, wceVar, 48);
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
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            int i6 = i4;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            String strD0 = uq50.d0(wceVar, R.string.tagalong_pet_form_back_content_description);
            String strD1 = uq50.d0(wceVar, R.string.tagalong_pet_form_back_content_description);
            ka3 ka3Var = jy9.f;
            fk3 fk3Var = fk3.a;
            int i7 = i5 << 9;
            vlfVar.r(bx8Var, strD0, strD1, fk3Var.a(l7lVar, ka3Var), false, null, null, null, function0, wceVar, i7 & 234881024, 240);
            vlf vlfVar2 = vlf.u;
            riy riyVar = riy.Size200;
            mx8 mx8Var2 = zfx.a;
            vlfVar2.y(bpyVar, fk3Var.a(l7lVar, jy9.g), null, n29.d, riyVar, null, null, 0, 0, null, wceVar, (i5 & 14) | 24576, 0, 996);
            wceVar.w(true);
            r(u3qVar, function1, wceVar, ((i5 >> 6) & 14) | ((i5 >> 15) & SyslogConstants.LOG_ALERT));
            int i8 = i5 >> 18;
            vlf.v.M(phw.e(l7lVar, 1.0f), str, new bpy(R.string.tagalong_pet_form_name), null, null, null, (z || z3) ? false : true, null, null, null, null, function2, null, null, wceVar, (i5 & SyslogConstants.LOG_ALERT) | 6, i8 & SyslogConstants.LOG_ALERT, 14264);
            wce wceVar2 = wceVar;
            if (z4) {
                wceVar2.F0(920852652);
                ja3 ja3Var = jy9.m;
                j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
                o7l o7lVarF0 = ut3.F0(yg8.n(hzg.i(phw.e(l7lVar, 1.0f), pwt.b(y29.C)), cy8.d.d(wceVar2), bb20.k), y29.E);
                idu iduVarA = hdu.a(j42Var, ja3Var, wceVar2, 48);
                int iHashCode3 = Long.hashCode(wceVar2.T);
                q2q q2qVarP3 = wceVar2.p();
                o7l o7lVarF3 = e78.F(wceVar2, o7lVarF0);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA, wa1Var);
                h7z.f(wceVar2, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF3, wa1Var4);
                ofj ofjVar = ofj.p;
                ex8 ex8Var = ex8.i;
                m8g m8gVar = m8g.Small;
                String strD2 = uq50.d0(wceVar2, R.string.tagalong_pet_form_validation);
                z19 z19Var = z19.d;
                ofjVar.o(ex8Var, strD2, null, m8gVar, z19Var, wceVar2, 3072, 4);
                vlfVar2.I(new bpy(R.string.tagalong_pet_form_validation), null, null, z19Var, null, 0, 0, null, null, null, wceVar2, 0, 0, 1014);
                wceVar2 = wceVar2;
                z5 = true;
                wceVar2.w(true);
                z6 = false;
                wceVar2.w(false);
            } else {
                z5 = true;
                z6 = false;
                wceVar2.F0(921837026);
                wceVar2.w(false);
            }
            boolean z7 = z5;
            jy9 jy9Var = jy9.r;
            wce wceVar3 = wceVar2;
            boolean z8 = z6;
            jy9Var.E(new bpy(R.string.tagalong_pet_form_submit), null, function3, phw.e(l7lVar, 1.0f), null, (!z2 || z3) ? z6 : z7, z, null, null, 0, 0, wceVar3, (i8 & 896) | 3120 | (i7 & 3670016), 3984);
            wceVar = wceVar3;
            if (function4 != null) {
                jy9Var.z(yjx.h(922253604, R.string.tagalong_pet_form_delete, wceVar), null, function4, phw.e(l7lVar, 1.0f), null, !z, z3, null, 0, 0, wceVar, ((i6 << 6) & 896) | 3120 | ((i6 << 15) & 3670016), 3984);
                wceVar.w(z8);
            } else {
                wceVar.F0(922569122);
                wceVar.w(z8);
            }
            wceVar.w(z7);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: b4q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    isi.s(bpyVar, str, u3qVar, z, z2, function0, function1, function2, function3, o7lVar, function4, z3, z4, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void t(foq foqVar, boolean z, Function0 function0, o7l o7lVar, Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function1 function5, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        Function1 function6;
        l7l l7lVar;
        Function1 function7;
        l7l l7lVar2;
        wce wceVar2;
        Function1 function8;
        pk5 pk5Var;
        boolean z2;
        foqVar.getClass();
        function0.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-2114486590);
        Function0 function9 = function0;
        int i2 = i | (wceVar3.h(foqVar) ? 4 : 2) | (wceVar3.i(z) ? 32 : 16) | (wceVar3.j(function9) ? 256 : 128) | 3072 | (wceVar3.j(function1) ? 16384 : 8192) | (wceVar3.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar3.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar3.j(function4) ? 8388608 : 4194304) | 100663296;
        if (wceVar3.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            Object objO0 = wceVar3.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = new v3q((byte) 21);
                wceVar3.R0(objO0);
            }
            Function1 function10 = (Function1) objO0;
            int i3 = i2 >> 9;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            l7l l7lVar3 = l7l.b;
            o7l o7lVarF = e78.F(wceVar3, l7lVar3);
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
            if (foqVar instanceof eoq) {
                wceVar3.F0(2121958883);
                wceVar3.F0(622640698);
                for (qnq qnqVar : ((eoq) foqVar).a.b) {
                    if (qnqVar == null) {
                        l7lVar2 = l7lVar3;
                        wceVar2 = wceVar3;
                        function8 = function10;
                        pk5Var = pk5Var2;
                        z2 = false;
                    } else {
                        if (qnqVar instanceof nnq) {
                            wceVar3.F0(1229250119);
                            vws vwsVarB = ((nnq) qnqVar).b();
                            boolean z3 = (i2 & 14) == 4;
                            Object objO1 = wceVar3.o0();
                            if (z3 || objO1 == pk5Var2) {
                                objO1 = new fnq(function10, foqVar, (byte) 2);
                                wceVar3.R0(objO1);
                            }
                            function8 = function10;
                            l7lVar2 = l7lVar3;
                            wceVar2 = wceVar3;
                            pk5Var = pk5Var2;
                            gfj.w(vwsVarB, function9, null, function1, null, null, null, (Function0) objO1, null, wceVar2, (i2 >> 3) & 7280, 372);
                            wceVar2.w(false);
                            Unit unit = Unit.a;
                        } else {
                            l7lVar2 = l7lVar3;
                            wceVar2 = wceVar3;
                            function8 = function10;
                            pk5Var = pk5Var2;
                            z2 = false;
                            if (qnqVar instanceof pnq) {
                                wceVar2.F0(1229266011);
                                s2j.I((pnq) qnqVar, null, function2, function3, function4, function1, wceVar2, (i3 & 65408) | ((i2 << 3) & 458752));
                                wceVar2.w(false);
                                Unit unit2 = Unit.a;
                            }
                        }
                        function9 = function0;
                        wceVar3 = wceVar2;
                        function10 = function8;
                        l7lVar3 = l7lVar2;
                        pk5Var2 = pk5Var;
                    }
                    wceVar2.F0(1229278077);
                    wceVar2.w(z2);
                    Unit unit3 = Unit.a;
                    function9 = function0;
                    wceVar3 = wceVar2;
                    function10 = function8;
                    l7lVar3 = l7lVar2;
                    pk5Var2 = pk5Var;
                }
                l7lVar = l7lVar3;
                wceVar = wceVar3;
                function7 = function10;
                wceVar.w(false);
                u(z, wceVar, (i2 >> 3) & 14);
                wceVar.w(false);
                Unit unit4 = Unit.a;
            } else {
                l7lVar = l7lVar3;
                wceVar = wceVar3;
                function7 = function10;
                if (!(foqVar instanceof doq) && !(foqVar instanceof coq)) {
                    throw yjx.p(wceVar, 622637853, false);
                }
                wceVar.F0(622678236);
                wceVar.w(false);
                Unit unit5 = Unit.a;
            }
            wceVar.w(true);
            function6 = function7;
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar3;
            wceVar.w0();
            o7lVar2 = o7lVar;
            function6 = function5;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new njm(foqVar, z, function0, o7lVar2, function1, function2, function3, function4, function6, i);
        }
    }

    public static final void u(boolean z, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1508968193);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar).e, wceVar).a();
            if (z) {
                fA += y29.K;
            }
            e78.d(wceVar, phw.g(l7l.b, fA));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bgc(z, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    public static final void v(foq foqVar, Function0 function0, Function0 function1, o7l o7lVar, Function0 function2, Function0 function3, rk5 rk5Var, int i) {
        o7l o7lVar2;
        Function0 function4;
        Function0 function5;
        foqVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1788799205);
        Function0 function6 = function0;
        byte b = 16;
        int i2 = i | (wceVar.h(foqVar) ? 4 : 2) | (wceVar.j(function6) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | 224256;
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ryp((byte) 15);
                wceVar.R0(objO0);
            }
            Function0 function7 = (Function0) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ryp(b);
                wceVar.R0(objO1);
            }
            Function0 function8 = (Function0) objO1;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            if (foqVar instanceof eoq) {
                wceVar.F0(-1383438576);
                for (qnq qnqVar : ((eoq) foqVar).a.b) {
                    if (qnqVar == null) {
                        wceVar.F0(158046632);
                        wceVar.w(false);
                    } else if (qnqVar instanceof lnq) {
                        wceVar.F0(158035798);
                        Function0 function9 = function7;
                        ml6.p((lnq) qnqVar, function9, function6, function8, wceVar, ((i2 << 3) & 896) | 3120);
                        function7 = function9;
                        wceVar.w(false);
                    } else if (qnqVar instanceof onq) {
                        wceVar.F0(158045173);
                        u2j.l((onq) qnqVar, null, wceVar, 0, 2);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(158046632);
                        wceVar.w(false);
                    }
                    function6 = function0;
                }
                wceVar.w(false);
            } else if (foqVar instanceof doq) {
                wceVar.F0(925221015);
                q2j.n(wceVar, 0);
                wceVar.w(false);
            } else {
                if (!(foqVar instanceof coq)) {
                    throw yjx.p(wceVar, 925201977, false);
                }
                wceVar.F0(925222954);
                khg.m(function1, wceVar, (i2 >> 6) & 14);
                wceVar.w(false);
            }
            wceVar.w(true);
            function4 = function7;
            function5 = function8;
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            function4 = function2;
            function5 = function3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(foqVar, function0, function1, o7lVar2, function4, function5, i, (byte) 22);
        }
    }

    public static final void w(foq foqVar, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, Function1 function3, Function1 function4, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar;
        Function1 function5;
        l7l l7lVar;
        l7l l7lVar2;
        foqVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1842871196);
        Function0 function6 = function0;
        Function0 function7 = function2;
        Function1 function8 = function3;
        int i2 = i | (wceVar2.h(foqVar) ? 4 : 2) | (wceVar2.j(function6) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | (wceVar2.j(function7) ? 2048 : 1024) | 24576 | (wceVar2.j(function8) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        if (wceVar2.t0(i2 & 1, (599187 & i2) != 599186)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new v3q((byte) 22);
                wceVar2.R0(objO0);
            }
            Function1 function9 = (Function1) objO0;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            l7l l7lVar3 = l7l.b;
            o7l o7lVarF = e78.F(wceVar2, l7lVar3);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            if (foqVar instanceof eoq) {
                wceVar2.F0(-1878917719);
                for (qnq qnqVar : ((eoq) foqVar).a.b) {
                    if (qnqVar == null) {
                        l7lVar2 = l7lVar3;
                    } else {
                        if (qnqVar instanceof inq) {
                            wceVar2.F0(-1251000006);
                            l7lVar2 = l7lVar3;
                            oie.q((inq) qnqVar, null, function6, function1, function8, wceVar2, ((i2 >> 3) & 57344) | ((i2 << 3) & 8064), 2);
                            wceVar2.w(false);
                        } else {
                            l7lVar2 = l7lVar3;
                            if (qnqVar instanceof mnq) {
                                wceVar2.F0(-1250988827);
                                mnq mnqVar = (mnq) qnqVar;
                                boolean z = (i2 & 14) == 4;
                                Object objO1 = wceVar2.o0();
                                if (z || objO1 == pk5Var) {
                                    objO1 = new fnq(function9, foqVar, (byte) 3);
                                    wceVar2.R0(objO1);
                                }
                                wce wceVar3 = wceVar2;
                                nat.w(mnqVar, function7, null, (Function0) objO1, wceVar3, (i2 >> 6) & SyslogConstants.LOG_ALERT);
                                wceVar2 = wceVar3;
                                wceVar2.w(false);
                            }
                        }
                        function6 = function0;
                        function7 = function2;
                        function8 = function3;
                        l7lVar3 = l7lVar2;
                    }
                    wceVar2.F0(-1250980609);
                    wceVar2.w(false);
                    function6 = function0;
                    function7 = function2;
                    function8 = function3;
                    l7lVar3 = l7lVar2;
                }
                l7lVar = l7lVar3;
                wceVar2.w(false);
            } else {
                l7lVar = l7lVar3;
                if (foqVar instanceof doq) {
                    wceVar2.F0(-2138794995);
                    q2j.o(wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    if (!(foqVar instanceof coq)) {
                        throw yjx.p(wceVar2, -2138822560, false);
                    }
                    wceVar2.F0(-2138793058);
                    wceVar2.w(false);
                }
            }
            wceVar2.w(true);
            wceVar = wceVar2;
            o7lVar2 = l7lVar;
            function5 = function9;
        } else {
            wceVar2.w0();
            o7lVar2 = o7lVar;
            wceVar = wceVar2;
            function5 = function4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) foqVar, function0, (b4e) function1, (b4e) function2, o7lVar2, function3, (b4e) function5, i, (byte) 14);
        }
    }

    public static final void x(dws dwsVar, rk5 rk5Var, int i) {
        dwsVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1712268761);
        int i2 = (wceVar.h(dwsVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.z(dwsVar.a, uiyVar, null, o29.d, null, 0, 0, null, null, null, wceVar, 48, 2036);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(dwsVar, i, (byte) 10);
        }
    }

    public static final void y(fws fwsVar, Function1 function1, rk5 rk5Var, int i) {
        fwsVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-53103939);
        int i2 = (wceVar.h(fwsVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ews ewsVar = fwsVar.b;
            vv3 vv3Var = new vv3(ewsVar.a.c(wceVar, 0), ewsVar.b.c(wceVar, 0), ewsVar.c);
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            voy voyVar = fwsVar.a;
            boolean zJ = wceVar.j(vv3Var) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new clo(function1, vv3Var, (byte) 22);
                wceVar.R0(objO0);
            }
            vlfVar.z(voyVar, uiyVar, null, o29Var, null, 0, 0, (Function2) objO0, null, null, wceVar, 48, 1908);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(fwsVar, function1, i, (byte) 23);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0278  */
    public static final void z(tfg tfgVar, Integer num, Function1 function1, Function2 function2, rk5 rk5Var, int i) {
        Integer numValueOf;
        int iIntValue;
        float fG;
        List list = tfgVar.b;
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1593068712);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(num) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            kif kifVar = (kif) wceVar.n(lm5.l);
            uhl uhlVarN0 = al6.N0(function1, wceVar);
            uhl uhlVarN1 = al6.N0(function2, wceVar);
            int size = list.size();
            j39 j39Var = (j39) wceVar.n(lm5.h);
            float f = auh.a;
            float f2 = auh.b;
            float fX0 = j39Var.x0(f + f2);
            int i3 = i2 << 3;
            boolean zE = wceVar.e(fX0) | ((((i3 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar.h(tfgVar)) || (i3 & 48) == 32);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zE || objO0 == pk5Var) {
                objO0 = new yth(list.size(), fX0);
                wceVar.R0(objO0);
            }
            yth ythVar = (yth) objO0;
            wuc wucVar = new wuc(uq50.d0(wceVar, R.string.accessibility_map_overlay_stack_move_up), uq50.d0(wceVar, R.string.accessibility_map_overlay_stack_move_down));
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.r(l7lVar, f), (f2 * (size - 1)) + (f * size));
            boolean zJ = wceVar.j(kifVar);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new ji7(kifVar, (byte) 1);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            boolean zH = wceVar.h(uhlVarN1);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new g71(uhlVarN1, (byte) 10, false);
                wceVar.R0(objO2);
            }
            Function2 function3 = (Function2) objO2;
            boolean zH2 = wceVar.h(uhlVarN0);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new hip(uhlVarN0, (byte) 21);
                wceVar.R0(objO3);
            }
            Function1 function4 = (Function1) objO3;
            o7lVarG.getClass();
            ythVar.getClass();
            fqw fqwVar = ythVar.e;
            uhl uhlVar = ythVar.c;
            function0.getClass();
            function3.getClass();
            function4.getClass();
            o7l o7lVarA = owx.a(owx.a(o7lVarG, ythVar, new p34(ythVar, function0, function3, (byte) 1)), ythVar, new y03(function4, ythVar, (byte) 3));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarA);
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
            wceVar.F0(1505634523);
            Iterator it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                b0x b0xVar = (b0x) next;
                wceVar.A0(1885556697, b0xVar.a);
                boolean z = num != null && i4 == num.intValue();
                Integer num2 = (Integer) ((nqw) uhlVar).getValue();
                boolean z2 = num2 != null && i4 == num2.intValue();
                uhl uhlVar2 = uhlVarN1;
                boolean zA = ythVar.a(i4);
                float f3 = ythVar.a;
                if (ythVar.a(i4)) {
                    fG = fqwVar.g();
                    it = it;
                    b0xVar = b0xVar;
                    i5 = i5;
                } else {
                    Integer num3 = (Integer) ((nqw) uhlVar).getValue();
                    if (((Integer) ((nqw) uhlVar).getValue()) != null) {
                        float fG2 = fqwVar.g();
                        int i6 = ythVar.b;
                        numValueOf = Integer.valueOf((i6 <= 0 || f3 <= 0.0f) ? 0 : ixr.d(gmk.b(fG2 / f3), 0, i6 - 1));
                    } else {
                        b0xVar = b0xVar;
                        i5 = i5;
                        numValueOf = null;
                    }
                    if (num3 == null || numValueOf == null) {
                        iIntValue = i4;
                    } else if (i4 == num3.intValue()) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        int iIntValue2 = num3.intValue() + 1;
                        if (i4 > numValueOf.intValue() || iIntValue2 > i4) {
                            int iIntValue3 = numValueOf.intValue();
                            if (i4 >= num3.intValue() || iIntValue3 > i4) {
                                iIntValue = i4;
                            } else {
                                iIntValue = i5;
                            }
                        } else {
                            iIntValue = i4 - 1;
                        }
                    }
                    fG = f3 * iIntValue;
                }
                Function1 function5 = (Function1) uhlVarN0.getValue();
                Function2 function6 = (Function2) uhlVar2.getValue();
                function5.getClass();
                function6.getClass();
                int i7 = size;
                yth ythVar2 = ythVar;
                G(b0xVar, z, z2, zA, fG, yhv.c(l7lVar, false, new vth(wucVar, function5, i4, function6, i7)), wceVar, 0);
                wceVar.w(false);
                ythVar = ythVar2;
                uhlVarN1 = uhlVar2;
                wucVar = wucVar;
                size = i7;
                it = it;
                i4 = i5;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) tfgVar, (Object) num, (Object) function1, (Object) function2, i, (byte) 6);
        }
    }

    public List R(List list) {
        Object obj;
        list.getClass();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                lpq lpqVar = ((ilq) next).h;
                double d = lpqVar != null ? lpqVar.a : 0.0d;
                do {
                    Object next2 = it.next();
                    lpq lpqVar2 = ((ilq) next2).h;
                    double d2 = lpqVar2 != null ? lpqVar2.a : 0.0d;
                    if (Double.compare(d, d2) < 0) {
                        next = next2;
                        d = d2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        ilq ilqVar = (ilq) obj;
        return ilqVar == null ? y9a.b : a.c(ilqVar);
    }
}
