package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.stats.v2.UserStatsV2Activity;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.reactivex.exceptions.MissingBackpressureException;
import java.io.File;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mbj {
    public static final void A(rjt rjtVar, o7l o7lVar, float f, rk5 rk5Var, int i) {
        o7l o7lVar2;
        float f2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1960068529);
        int i2 = (wceVar.h(rjtVar) ? 4 : 2) | i | 432;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            gh5 gh5VarK = szr.K(1661470642, wceVar, new bng((Object) rjtVar, 48.0f, (byte) 3));
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = xx.j;
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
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
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hza.i(6, gh5VarK, wceVar, true);
            f2 = 48.0f;
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            f2 = f;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jq3((Object) rjtVar, (Object) o7lVar2, f2, i, (byte) 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(ufx ufxVar, boolean z, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1342525176);
        int i2 = (wceVar.h(ufxVar) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16);
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            rj3.a(yg8.n(hzg.i(ut3.F0(yg8.Q(phw.n(l7l.b, y29.H), z, new o1r((byte) 15), wceVar, i2 & SyslogConstants.LOG_ALERT), 4.0f), pwt.a), ((tfx) ufxVar).a(wceVar, i2 & 14).a, bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qcv(ufxVar, z, i, b);
        }
    }

    public static final void C(bpy bpyVar, x8g x8gVar, String str, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(65394747);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.h(x8gVar) ? 32 : 16) | (wceVar.h(str) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            k71.b(function0, null, false, null, null, szr.K(-23900770, wceVar, new ggm(x8gVar, str, bpyVar, (byte) 23)), wceVar, ((i2 >> 9) & 14) | 196608, 30);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) bpyVar, (Serializable) x8gVar, str, function0, i, (byte) 18);
        }
    }

    public static final void D(apy apyVar, float f, String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1953089351);
        int i2 = i | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(str) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            ax8 ax8Var = ax8.h;
            m8g m8gVar = m8g.ExtraSmall;
            o29 o29Var = o29.d;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new x48(f, (byte) 9);
                wceVar.R0(objO0);
            }
            ofjVar.o(ax8Var, str, ln1.Z(l7lVar, (Function1) objO0), m8gVar, o29Var, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 3072, 0);
            I(apyVar, wceVar, i2 & 14);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jq3((Object) apyVar, f, (Object) str, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0210  */
    /* JADX WARN: Code duplicated, block: B:112:0x0214  */
    /* JADX WARN: Code duplicated, block: B:113:0x0217  */
    /* JADX WARN: Code duplicated, block: B:116:0x0228 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x022a  */
    /* JADX WARN: Code duplicated, block: B:120:0x026a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x026c  */
    /* JADX WARN: Code duplicated, block: B:124:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:136:0x0304 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0306  */
    /* JADX WARN: Code duplicated, block: B:140:0x0314  */
    /* JADX WARN: Code duplicated, block: B:141:0x0320  */
    /* JADX WARN: Code duplicated, block: B:143:0x0336 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x033b  */
    /* JADX WARN: Code duplicated, block: B:150:0x034d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0359  */
    /* JADX WARN: Code duplicated, block: B:153:0x036e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0373  */
    /* JADX WARN: Code duplicated, block: B:159:0x0384  */
    /* JADX WARN: Code duplicated, block: B:160:0x0390  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:167:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:168:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:174:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:175:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:177:0x040b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x0413  */
    /* JADX WARN: Code duplicated, block: B:183:0x0431  */
    /* JADX WARN: Code duplicated, block: B:184:0x043d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0449  */
    /* JADX WARN: Code duplicated, block: B:190:0x0487  */
    /* JADX WARN: Code duplicated, block: B:192:0x0499  */
    /* JADX WARN: Code duplicated, block: B:194:0x049c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x049e  */
    /* JADX WARN: Code duplicated, block: B:198:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:200:0x04db  */
    /* JADX WARN: Code duplicated, block: B:202:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:204:0x0500 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x0502  */
    /* JADX WARN: Code duplicated, block: B:208:0x051a  */
    /* JADX WARN: Code duplicated, block: B:210:0x052d  */
    /* JADX WARN: Code duplicated, block: B:211:0x0538  */
    /* JADX WARN: Code duplicated, block: B:213:0x054d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:214:0x054f  */
    /* JADX WARN: Code duplicated, block: B:218:0x0569  */
    /* JADX WARN: Code duplicated, block: B:224:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:225:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:227:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:230:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:231:0x05e9 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:233:0x0593 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x04c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:74:0x010c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0121  */
    /* JADX WARN: Code duplicated, block: B:78:0x014e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0152  */
    /* JADX WARN: Code duplicated, block: B:83:0x0183  */
    /* JADX WARN: Code duplicated, block: B:85:0x018b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0194  */
    /* JADX WARN: Code duplicated, block: B:88:0x0196  */
    /* JADX WARN: Code duplicated, block: B:90:0x0199  */
    /* JADX WARN: Code duplicated, block: B:92:0x019d  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void E(final tfg tfgVar, final Function1 function1, o7l o7lVar, lcv lcvVar, rk5 rk5Var, final int i, final int i2) {
        o7l o7lVar2;
        int i3;
        lcv lcvVar2;
        int i4;
        int i5;
        boolean z;
        wce wceVar;
        final o7l o7lVar3;
        final lcv lcvVar3;
        f6s f6sVarE;
        Function2 function2;
        l7l l7lVar;
        jy9 jy9Var;
        final o7l o7lVar4;
        lcv lcvVar4;
        o7l o7lVar5;
        View view;
        Object objO0;
        pk5 pk5Var;
        fr9 fr9Var;
        Object objO1;
        sqw sqwVar;
        uhl uhlVarN0;
        Object objO2;
        sqw sqwVar2;
        Object objO3;
        w5x w5xVar;
        Object objO4;
        sqw sqwVar3;
        fr9 fr9Var2;
        w5x w5xVar2;
        vuh vuhVar;
        int i6;
        lcv lcvVar5;
        int i7;
        final mcv mcvVar;
        boolean z2;
        float f;
        pk5 pk5Var2;
        sqw sqwVar4;
        View view2;
        wce wceVar2;
        List list;
        jy9 jy9Var2;
        boolean z3;
        final lcv lcvVar6;
        sqw sqwVar5;
        int iA;
        long jB;
        float f2;
        boolean zG;
        Object objO5;
        boolean zF;
        Object objO6;
        vuh vuhVar2;
        boolean zH;
        Object objO7;
        byte b;
        boolean z4;
        boolean zH2;
        Object objO8;
        boolean zH3;
        Object objO9;
        boolean z5;
        Function0 function0;
        sqw sqwVar6;
        boolean zH4;
        Object objO10;
        Function0 function3;
        boolean z6;
        boolean zJ;
        Object objO11;
        Function0 function4;
        boolean z7;
        Object objO12;
        Function1 function5;
        boolean zH5;
        Object objO13;
        mcv mcvVar2;
        fr9 fr9Var3;
        final lcv lcvVar7;
        Function0 function6;
        boolean z8;
        Object objO14;
        Function0 function7;
        boolean z9;
        boolean z10;
        final mcv mcvVar3;
        final byte b2;
        pk5 pk5Var3;
        int i8;
        boolean z11;
        boolean zH6;
        Object objO15;
        Function0 function8;
        final byte b3;
        boolean zH7;
        Object objO16;
        Function0 function9;
        List list2 = tfgVar.b;
        jy9 jy9Var3 = jy9.t;
        function1.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-1764010408);
        int i9 = (i & 6) == 0 ? (wceVar3.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i9 |= wceVar3.j(function1) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i9 |= wceVar3.h(o7lVar2) ? 256 : 128;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                if ((i & 3072) == 0) {
                    lcvVar2 = lcvVar;
                    if (wceVar3.h(lcvVar2)) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                    i9 |= i4;
                }
                i5 = i9;
                if ((i5 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar3.t0(i5 & 1, z)) {
                    l7lVar = l7l.b;
                    jy9Var = jy9Var3;
                    if (i10 != 0) {
                        o7lVar4 = l7lVar;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i3 != 0) {
                        lcvVar4 = null;
                    } else {
                        lcvVar4 = lcvVar2;
                    }
                    if (list2.isEmpty()) {
                        f6sVarE = wceVar3.E();
                        if (f6sVarE != null) {
                            return;
                        }
                        final byte b4 = 0;
                        final lcv lcvVar8 = lcvVar4;
                        function2 = new Function2() { // from class: ncv
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                byte b5 = b4;
                                int i11 = i;
                                switch (b5) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        mbj.E(tfgVar, function1, o7lVar4, lcvVar8, (rk5) obj, p45.i0(i11 | 1), i2);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        mbj.E(tfgVar, function1, o7lVar4, lcvVar8, (rk5) obj, p45.i0(i11 | 1), i2);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    } else {
                        o7lVar5 = o7lVar4;
                        view = (View) wceVar3.n(AndroidCompositionLocals_androidKt.f);
                        objO0 = wceVar3.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = new fr9();
                            wceVar3.R0(objO0);
                        }
                        fr9Var = (fr9) objO0;
                        objO1 = wceVar3.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new sqw();
                            wceVar3.R0(objO1);
                        }
                        sqwVar = (sqw) objO1;
                        uhlVarN0 = al6.N0(tfgVar, wceVar3);
                        objO2 = wceVar3.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new sqw();
                            wceVar3.R0(objO2);
                        }
                        sqwVar2 = (sqw) objO2;
                        objO3 = wceVar3.o0();
                        if (objO3 == pk5Var) {
                            objO3 = pqw.b(new ngr(sqwVar2, fr9Var, (byte) 29));
                            wceVar3.R0(objO3);
                        }
                        w5xVar = (w5x) objO3;
                        objO4 = wceVar3.o0();
                        if (objO4 == pk5Var) {
                            sqwVar3 = sqwVar2;
                            fr9Var2 = fr9Var;
                            objO4 = pqw.b(new sxs(fr9Var, sqwVar3, w5xVar, uhlVarN0, (byte) 5));
                            wceVar3.R0(objO4);
                        } else {
                            sqwVar3 = sqwVar2;
                            fr9Var2 = fr9Var;
                        }
                        w5xVar2 = (w5x) objO4;
                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
                        int iHashCode = Long.hashCode(wceVar3.T);
                        q2q q2qVarP = wceVar3.p();
                        o7l o7lVarF = e78.F(wceVar3, o7lVar5);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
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
                        wceVar3.F0(-1922550746);
                        i6 = 0;
                        for (Object obj : list2) {
                            i7 = i6 + 1;
                            if (i6 >= 0) {
                                iz4.p();
                                throw null;
                            }
                            mcvVar = (mcv) obj;
                            if (fr9Var2.a() == i6) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                f = 8.0f;
                            } else {
                                f = 0.0f;
                            }
                            pk5Var2 = pk5Var;
                            sqwVar4 = sqwVar;
                            o7l o7lVar6 = o7lVar5;
                            view2 = view;
                            wceVar2 = wceVar3;
                            list = list2;
                            jy9Var2 = jy9Var;
                            z3 = z2;
                            lcvVar6 = lcvVar4;
                            sqwVar5 = sqwVar3;
                            w5x w5xVarA = ub1.a(f, null, "DragElevation", wceVar2, 384, 10);
                            int iIntValue = ((Number) w5xVar.getValue()).intValue();
                            int iIntValue2 = ((Number) w5xVar2.getValue()).intValue();
                            if (z3) {
                                jB = ((long) gmk.b(fr9Var2.a.g())) & 4294967295L;
                            } else {
                                iA = fr9Var2.a();
                                if (iA >= 0 || iIntValue2 < 0 || iA == iIntValue2) {
                                    jB = 0;
                                } else {
                                    if (iA < iIntValue2 && iA + 1 <= i6 && i6 <= iIntValue2) {
                                        iIntValue = -iIntValue;
                                    } else if (iA <= iIntValue2 || iIntValue2 > i6 || i6 >= iA) {
                                        jB = 0;
                                    }
                                    jB = ((long) iIntValue) & 4294967295L;
                                }
                            }
                            if (z3) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            o7l o7lVarM = ga20.m(l7lVar, f2);
                            zG = wceVar2.g(jB);
                            objO5 = wceVar2.o0();
                            if (zG || objO5 == pk5Var2) {
                                objO5 = new f9s(jB, (byte) 15);
                                wceVar2.R0(objO5);
                            }
                            o7l o7lVarO0 = ln1.o0(o7lVarM, (Function1) objO5);
                            float f3 = ((fp9) w5xVarA.getValue()).b;
                            zfx.b.getClass();
                            o7l o7lVarN = yg8.n(isg.X(o7lVarO0, f3, pwt.b(y29.l), false, 28), py8.d.d(wceVar2), bb20.k);
                            zF = wceVar2.f(i6);
                            objO6 = wceVar2.o0();
                            if (zF || objO6 == pk5Var2) {
                                objO6 = new cs((Object) sqwVar5, i6, (byte) 10);
                                wceVar2.R0(objO6);
                            }
                            o7l o7lVarF2 = eo1.F(o7lVarN, (Function1) objO6);
                            mok mokVarC = rj3.c(jy9.c, false);
                            int iHashCode2 = Long.hashCode(wceVar2.T);
                            q2q q2qVarP2 = wceVar2.p();
                            o7l o7lVarF3 = e78.F(wceVar2, o7lVarF2);
                            jk5.j0.getClass();
                            vuhVar2 = ik5.b;
                            wceVar2.J0();
                            if (wceVar2.S) {
                                wceVar2.o(vuhVar2);
                            } else {
                                wceVar2.U0();
                            }
                            h7z.f(wceVar2, mokVarC, ik5.g);
                            h7z.f(wceVar2, q2qVarP2, ik5.f);
                            h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                            h7z.e(wceVar2, ik5.k);
                            h7z.f(wceVar2, o7lVarF3, ik5.d);
                            boolean zBooleanValue = ((Boolean) sqwVar4.getOrDefault(Long.valueOf(mcvVar.a), Boolean.FALSE)).booleanValue();
                            zH = wceVar2.h(mcvVar);
                            objO7 = wceVar2.o0();
                            b = 11;
                            if (zH || objO7 == pk5Var2) {
                                objO7 = new suu(sqwVar4, mcvVar, b);
                                wceVar2.R0(objO7);
                            }
                            Function1 function10 = (Function1) objO7;
                            if ((i5 & SyslogConstants.LOG_ALERT) == 32) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            zH2 = z4 | wceVar2.h(mcvVar);
                            objO8 = wceVar2.o0();
                            if (zH2 || objO8 == pk5Var2) {
                                objO8 = new ngr(function1, mcvVar, (byte) 28);
                                wceVar2.R0(objO8);
                            }
                            Function0 function11 = (Function0) objO8;
                            if (lcvVar6 == null) {
                                wceVar2.F0(-2014581896);
                                z5 = false;
                                wceVar2.w(false);
                                function0 = null;
                            } else {
                                wceVar2.F0(-2014581895);
                                zH3 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                                objO9 = wceVar2.o0();
                                if (!zH3 || objO9 == pk5Var2) {
                                    z5 = false;
                                    final Object[] objArr = 0 == true ? 1 : 0;
                                    objO9 = new Function0() { // from class: ocv
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b5 = objArr;
                                            mcv mcvVar4 = mcvVar;
                                            lcv lcvVar9 = lcvVar6;
                                            switch (b5) {
                                                case 0:
                                                    lcvVar9.b.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                case 1:
                                                    lcvVar9.c.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                case 2:
                                                    lcvVar9.e.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                default:
                                                    lcvVar9.f.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar2.R0(objO9);
                                } else {
                                    z5 = false;
                                }
                                function0 = (Function0) objO9;
                                wceVar2.w(z5);
                            }
                            sqwVar6 = sqwVar4;
                            if (lcvVar6 == null) {
                                wceVar2.F0(-2014491562);
                                wceVar2.w(z5);
                                z6 = z5;
                                function3 = null;
                            } else {
                                wceVar2.F0(-2014491561);
                                zH4 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                                objO10 = wceVar2.o0();
                                if (zH4 || objO10 == pk5Var2) {
                                    final byte b5 = 1;
                                    objO10 = new Function0() { // from class: ocv
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b6 = b5;
                                            mcv mcvVar4 = mcvVar;
                                            lcv lcvVar9 = lcvVar6;
                                            switch (b6) {
                                                case 0:
                                                    lcvVar9.b.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                case 1:
                                                    lcvVar9.c.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                case 2:
                                                    lcvVar9.e.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                default:
                                                    lcvVar9.f.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar2.R0(objO10);
                                }
                                function3 = (Function0) objO10;
                                z6 = false;
                                wceVar2.w(false);
                            }
                            if (lcvVar6 == null) {
                                wceVar2.F0(-2014395276);
                                wceVar2.w(z6);
                                z7 = z6;
                                function4 = null;
                            } else {
                                wceVar2.F0(-2014395275);
                                zJ = wceVar2.j(view2) | wceVar2.f(i6);
                                objO11 = wceVar2.o0();
                                if (zJ || objO11 == pk5Var2) {
                                    objO11 = new ura((Object) view2, (Object) fr9Var2, i6, (byte) 5);
                                    wceVar2.R0(objO11);
                                }
                                function4 = (Function0) objO11;
                                z7 = false;
                                wceVar2.w(false);
                            }
                            if (lcvVar6 == null) {
                                wceVar2.F0(-2014123189);
                                wceVar2.w(z7);
                                function5 = null;
                            } else {
                                wceVar2.F0(-2014123188);
                                objO12 = wceVar2.o0();
                                if (objO12 == pk5Var2) {
                                    objO12 = new kiu(fr9Var2, (byte) 11);
                                    wceVar2.R0(objO12);
                                }
                                function5 = (Function1) objO12;
                                z7 = false;
                                wceVar2.w(false);
                            }
                            Function1 function12 = function5;
                            if (lcvVar6 == null) {
                                wceVar2.F0(-2014010256);
                                wceVar2.w(z7);
                                mcvVar2 = mcvVar;
                                lcvVar7 = lcvVar6;
                                fr9Var3 = fr9Var2;
                                z8 = z7;
                                function6 = null;
                            } else {
                                wceVar2.F0(-2014010255);
                                zH5 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                                objO13 = wceVar2.o0();
                                if (!zH5 || objO13 == pk5Var2) {
                                    mcvVar2 = mcvVar;
                                    fr9 fr9Var4 = fr9Var2;
                                    objO13 = new sxs(fr9Var4, lcvVar6, mcvVar2, w5xVar2, (byte) 4);
                                    fr9Var3 = fr9Var4;
                                    lcvVar7 = lcvVar6;
                                    wceVar2.R0(objO13);
                                } else {
                                    mcvVar2 = mcvVar;
                                    lcvVar7 = lcvVar6;
                                    fr9Var3 = fr9Var2;
                                }
                                function6 = (Function0) objO13;
                                z8 = false;
                                wceVar2.w(false);
                            }
                            if (lcvVar7 == null) {
                                wceVar2.F0(-2013482884);
                                wceVar2.w(z8);
                                z9 = z8;
                                function7 = null;
                            } else {
                                wceVar2.F0(-2013482883);
                                objO14 = wceVar2.o0();
                                if (objO14 == pk5Var2) {
                                    objO14 = new lju(fr9Var3, (byte) 19);
                                    wceVar2.R0(objO14);
                                }
                                function7 = (Function0) objO14;
                                z9 = false;
                                wceVar2.w(false);
                            }
                            fr9 fr9Var5 = fr9Var3;
                            sqwVar3 = sqwVar5;
                            l7l l7lVar2 = l7lVar;
                            z10 = z9;
                            Function0 function13 = function3;
                            mcvVar3 = mcvVar2;
                            b2 = 2;
                            G(mcvVar3, z3, zBooleanValue, function10, function11, function0, function13, function4, function12, function6, function7, wceVar2, 0);
                            wceVar2.w(true);
                            if (i6 < list.size() - 1) {
                                wceVar2.F0(1480076907);
                                i8 = scv.a[mcvVar3.i.ordinal()];
                                if (i8 != 1) {
                                    b3 = 3;
                                    if (i8 != 2) {
                                        z11 = z10;
                                        jy9Var = jy9Var2;
                                        wceVar2.F0(-1337716327);
                                        if (lcvVar7 == null) {
                                            wceVar2.F0(1480548757);
                                            wceVar2.w(z11);
                                            pk5Var3 = pk5Var2;
                                            function9 = null;
                                        } else {
                                            wceVar2.F0(1480548758);
                                            zH7 = wceVar2.h(lcvVar7) | wceVar2.h(mcvVar3);
                                            objO16 = wceVar2.o0();
                                            pk5Var3 = pk5Var2;
                                            if (zH7 || objO16 == pk5Var3) {
                                                objO16 = new Function0() { // from class: ocv
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        byte b6 = b3;
                                                        mcv mcvVar4 = mcvVar3;
                                                        lcv lcvVar9 = lcvVar7;
                                                        switch (b6) {
                                                            case 0:
                                                                lcvVar9.b.invoke(Long.valueOf(mcvVar4.a));
                                                                break;
                                                            case 1:
                                                                lcvVar9.c.invoke(Long.valueOf(mcvVar4.a));
                                                                break;
                                                            case 2:
                                                                lcvVar9.e.invoke(Long.valueOf(mcvVar4.a));
                                                                break;
                                                            default:
                                                                lcvVar9.f.invoke(Long.valueOf(mcvVar4.a));
                                                                break;
                                                        }
                                                        return Unit.a;
                                                    }
                                                };
                                                wceVar2.R0(objO16);
                                            }
                                            function9 = (Function0) objO16;
                                            wceVar2.w(z11);
                                        }
                                        e(z11 ? 1 : 0, wceVar2, null, function9);
                                        wceVar2.w(z11);
                                        Unit unit = Unit.a;
                                    } else {
                                        if (i8 == 3) {
                                            throw yjx.p(wceVar2, -1337728905, z10);
                                        }
                                        wceVar2.F0(-1337705239);
                                        z11 = z10;
                                        jy9Var = jy9Var2;
                                        jy9Var.C(null, null, 0.0f, wceVar2, 0, 7);
                                        wceVar2.w(z11);
                                        Unit unit2 = Unit.a;
                                        pk5Var3 = pk5Var2;
                                    }
                                } else {
                                    z11 = z10;
                                    jy9Var = jy9Var2;
                                    pk5Var3 = pk5Var2;
                                    wceVar2.F0(-1337727051);
                                    if (lcvVar7 == null) {
                                        wceVar2.F0(1480211508);
                                        wceVar2.w(z11);
                                        function8 = null;
                                    } else {
                                        wceVar2.F0(1480211509);
                                        zH6 = wceVar2.h(lcvVar7) | wceVar2.h(mcvVar3);
                                        objO15 = wceVar2.o0();
                                        if (zH6 || objO15 == pk5Var3) {
                                            objO15 = new Function0() { // from class: ocv
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    byte b6 = b2;
                                                    mcv mcvVar4 = mcvVar3;
                                                    lcv lcvVar9 = lcvVar7;
                                                    switch (b6) {
                                                        case 0:
                                                            lcvVar9.b.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 1:
                                                            lcvVar9.c.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 2:
                                                            lcvVar9.e.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        default:
                                                            lcvVar9.f.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            };
                                            wceVar2.R0(objO15);
                                        }
                                        function8 = (Function0) objO15;
                                        wceVar2.w(z11);
                                    }
                                    i(z11 ? 1 : 0, wceVar2, null, function8);
                                    wceVar2.w(z11);
                                    Unit unit3 = Unit.a;
                                }
                                wceVar2.w(z11);
                            } else {
                                jy9Var = jy9Var2;
                                sqwVar6 = sqwVar6;
                                pk5Var3 = pk5Var2;
                                wceVar2.F0(1480853829);
                                wceVar2.w(z10);
                            }
                            pk5Var = pk5Var3;
                            sqwVar = sqwVar6;
                            fr9Var2 = fr9Var5;
                            l7lVar = l7lVar2;
                            i6 = i7;
                            view = view2;
                            lcvVar4 = lcvVar7;
                            wceVar3 = wceVar2;
                            o7lVar5 = o7lVar6;
                            list2 = list;
                        }
                        o7l o7lVar7 = o7lVar5;
                        wceVar = wceVar3;
                        lcvVar5 = lcvVar4;
                        wceVar.w(false);
                        if (lcvVar5 == null) {
                            wceVar.F0(533934757);
                            wceVar.w(false);
                        } else {
                            wceVar.F0(533934758);
                            jy9Var.C(null, null, 0.0f, wceVar, 0, 7);
                            a(lcvVar5.a, wceVar, 0);
                            Unit unit4 = Unit.a;
                            wceVar.w(false);
                        }
                        wceVar.w(true);
                        lcvVar3 = lcvVar5;
                        o7lVar3 = o7lVar7;
                    }
                    f6sVarE.d = function2;
                }
                wceVar = wceVar3;
                wceVar.w0();
                o7lVar3 = o7lVar2;
                lcvVar3 = lcvVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b6 = 1;
                    function2 = new Function2() { // from class: ncv
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b7 = b6;
                            int i11 = i;
                            switch (b7) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    mbj.E(tfgVar, function1, o7lVar3, lcvVar3, (rk5) obj2, p45.i0(i11 | 1), i2);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    mbj.E(tfgVar, function1, o7lVar3, lcvVar3, (rk5) obj2, p45.i0(i11 | 1), i2);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    f6sVarE.d = function2;
                }
            }
            i9 |= 3072;
            lcvVar2 = lcvVar;
            i5 = i9;
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar3.t0(i5 & 1, z)) {
                l7lVar = l7l.b;
                jy9Var = jy9Var3;
                if (i10 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i3 != 0) {
                    lcvVar4 = null;
                } else {
                    lcvVar4 = lcvVar2;
                }
                if (list2.isEmpty()) {
                    f6sVarE = wceVar3.E();
                    if (f6sVarE != null) {
                        return;
                    }
                    final byte b7 = 0;
                    final lcv lcvVar9 = lcvVar4;
                    function2 = new Function2() { // from class: ncv
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b8 = b7;
                            int i11 = i;
                            switch (b8) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    mbj.E(tfgVar, function1, o7lVar4, lcvVar9, (rk5) obj2, p45.i0(i11 | 1), i2);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    mbj.E(tfgVar, function1, o7lVar4, lcvVar9, (rk5) obj2, p45.i0(i11 | 1), i2);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                } else {
                    o7lVar5 = o7lVar4;
                    view = (View) wceVar3.n(AndroidCompositionLocals_androidKt.f);
                    objO0 = wceVar3.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new fr9();
                        wceVar3.R0(objO0);
                    }
                    fr9Var = (fr9) objO0;
                    objO1 = wceVar3.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new sqw();
                        wceVar3.R0(objO1);
                    }
                    sqwVar = (sqw) objO1;
                    uhlVarN0 = al6.N0(tfgVar, wceVar3);
                    objO2 = wceVar3.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new sqw();
                        wceVar3.R0(objO2);
                    }
                    sqwVar2 = (sqw) objO2;
                    objO3 = wceVar3.o0();
                    if (objO3 == pk5Var) {
                        objO3 = pqw.b(new ngr(sqwVar2, fr9Var, (byte) 29));
                        wceVar3.R0(objO3);
                    }
                    w5xVar = (w5x) objO3;
                    objO4 = wceVar3.o0();
                    if (objO4 == pk5Var) {
                        sqwVar3 = sqwVar2;
                        fr9Var2 = fr9Var;
                        objO4 = pqw.b(new sxs(fr9Var, sqwVar3, w5xVar, uhlVarN0, (byte) 5));
                        wceVar3.R0(objO4);
                    } else {
                        sqwVar3 = sqwVar2;
                        fr9Var2 = fr9Var;
                    }
                    w5xVar2 = (w5x) objO4;
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar3, 0);
                    int iHashCode3 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP3 = wceVar3.p();
                    o7l o7lVarF4 = e78.F(wceVar3, o7lVar5);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA2, ik5.g);
                    h7z.f(wceVar3, q2qVarP3, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF4, ik5.d);
                    wceVar3.F0(-1922550746);
                    i6 = 0;
                    while (r26.hasNext()) {
                        i7 = i6 + 1;
                        if (i6 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        mcvVar = (mcv) obj;
                        if (fr9Var2.a() == i6) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            f = 8.0f;
                        } else {
                            f = 0.0f;
                        }
                        pk5Var2 = pk5Var;
                        sqwVar4 = sqwVar;
                        o7l o7lVar8 = o7lVar5;
                        view2 = view;
                        wceVar2 = wceVar3;
                        list = list2;
                        jy9Var2 = jy9Var;
                        z3 = z2;
                        lcvVar6 = lcvVar4;
                        sqwVar5 = sqwVar3;
                        w5x w5xVarA2 = ub1.a(f, null, "DragElevation", wceVar2, 384, 10);
                        int iIntValue3 = ((Number) w5xVar.getValue()).intValue();
                        int iIntValue4 = ((Number) w5xVar2.getValue()).intValue();
                        if (z3) {
                            jB = ((long) gmk.b(fr9Var2.a.g())) & 4294967295L;
                        } else {
                            iA = fr9Var2.a();
                            if (iA >= 0) {
                                jB = 0;
                            } else {
                                jB = 0;
                            }
                        }
                        if (z3) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        o7l o7lVarM2 = ga20.m(l7lVar, f2);
                        zG = wceVar2.g(jB);
                        objO5 = wceVar2.o0();
                        if (zG) {
                            objO5 = new f9s(jB, (byte) 15);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new f9s(jB, (byte) 15);
                            wceVar2.R0(objO5);
                        }
                        o7l o7lVarO1 = ln1.o0(o7lVarM2, (Function1) objO5);
                        float f4 = ((fp9) w5xVarA2.getValue()).b;
                        zfx.b.getClass();
                        o7l o7lVarN2 = yg8.n(isg.X(o7lVarO1, f4, pwt.b(y29.l), false, 28), py8.d.d(wceVar2), bb20.k);
                        zF = wceVar2.f(i6);
                        objO6 = wceVar2.o0();
                        if (zF) {
                            objO6 = new cs((Object) sqwVar5, i6, (byte) 10);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new cs((Object) sqwVar5, i6, (byte) 10);
                            wceVar2.R0(objO6);
                        }
                        o7l o7lVarF5 = eo1.F(o7lVarN2, (Function1) objO6);
                        mok mokVarC2 = rj3.c(jy9.c, false);
                        int iHashCode4 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP4 = wceVar2.p();
                        o7l o7lVarF6 = e78.F(wceVar2, o7lVarF5);
                        jk5.j0.getClass();
                        vuhVar2 = ik5.b;
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar2);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, mokVarC2, ik5.g);
                        h7z.f(wceVar2, q2qVarP4, ik5.f);
                        h7z.b(wceVar2, Integer.valueOf(iHashCode4), ik5.j);
                        h7z.e(wceVar2, ik5.k);
                        h7z.f(wceVar2, o7lVarF6, ik5.d);
                        boolean zBooleanValue2 = ((Boolean) sqwVar4.getOrDefault(Long.valueOf(mcvVar.a), Boolean.FALSE)).booleanValue();
                        zH = wceVar2.h(mcvVar);
                        objO7 = wceVar2.o0();
                        b = 11;
                        if (zH) {
                            objO7 = new suu(sqwVar4, mcvVar, b);
                            wceVar2.R0(objO7);
                        } else {
                            objO7 = new suu(sqwVar4, mcvVar, b);
                            wceVar2.R0(objO7);
                        }
                        Function1 function14 = (Function1) objO7;
                        if ((i5 & SyslogConstants.LOG_ALERT) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zH2 = z4 | wceVar2.h(mcvVar);
                        objO8 = wceVar2.o0();
                        if (zH2) {
                            objO8 = new ngr(function1, mcvVar, (byte) 28);
                            wceVar2.R0(objO8);
                        } else {
                            objO8 = new ngr(function1, mcvVar, (byte) 28);
                            wceVar2.R0(objO8);
                        }
                        Function0 function15 = (Function0) objO8;
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014581896);
                            z5 = false;
                            wceVar2.w(false);
                            function0 = null;
                        } else {
                            wceVar2.F0(-2014581895);
                            zH3 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                            objO9 = wceVar2.o0();
                            if (zH3) {
                                z5 = false;
                                final byte objArr2 = 0 == true ? 1 : 0;
                                objO9 = new Function0() { // from class: ocv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b8 = objArr2;
                                        mcv mcvVar4 = mcvVar;
                                        lcv lcvVar10 = lcvVar6;
                                        switch (b8) {
                                            case 0:
                                                lcvVar10.b.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 1:
                                                lcvVar10.c.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 2:
                                                lcvVar10.e.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            default:
                                                lcvVar10.f.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar2.R0(objO9);
                            } else {
                                z5 = false;
                                final byte objArr3 = 0 == true ? 1 : 0;
                                objO9 = new Function0() { // from class: ocv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b8 = objArr3;
                                        mcv mcvVar4 = mcvVar;
                                        lcv lcvVar10 = lcvVar6;
                                        switch (b8) {
                                            case 0:
                                                lcvVar10.b.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 1:
                                                lcvVar10.c.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 2:
                                                lcvVar10.e.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            default:
                                                lcvVar10.f.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar2.R0(objO9);
                            }
                            function0 = (Function0) objO9;
                            wceVar2.w(z5);
                        }
                        sqwVar6 = sqwVar4;
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014491562);
                            wceVar2.w(z5);
                            z6 = z5;
                            function3 = null;
                        } else {
                            wceVar2.F0(-2014491561);
                            zH4 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                            objO10 = wceVar2.o0();
                            if (zH4) {
                                final byte b8 = 1;
                                objO10 = new Function0() { // from class: ocv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b9 = b8;
                                        mcv mcvVar4 = mcvVar;
                                        lcv lcvVar10 = lcvVar6;
                                        switch (b9) {
                                            case 0:
                                                lcvVar10.b.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 1:
                                                lcvVar10.c.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 2:
                                                lcvVar10.e.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            default:
                                                lcvVar10.f.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar2.R0(objO10);
                            } else {
                                final byte b9 = 1;
                                objO10 = new Function0() { // from class: ocv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b10 = b9;
                                        mcv mcvVar4 = mcvVar;
                                        lcv lcvVar10 = lcvVar6;
                                        switch (b10) {
                                            case 0:
                                                lcvVar10.b.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 1:
                                                lcvVar10.c.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 2:
                                                lcvVar10.e.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            default:
                                                lcvVar10.f.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar2.R0(objO10);
                            }
                            function3 = (Function0) objO10;
                            z6 = false;
                            wceVar2.w(false);
                        }
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014395276);
                            wceVar2.w(z6);
                            z7 = z6;
                            function4 = null;
                        } else {
                            wceVar2.F0(-2014395275);
                            zJ = wceVar2.j(view2) | wceVar2.f(i6);
                            objO11 = wceVar2.o0();
                            if (zJ) {
                                objO11 = new ura((Object) view2, (Object) fr9Var2, i6, (byte) 5);
                                wceVar2.R0(objO11);
                            } else {
                                objO11 = new ura((Object) view2, (Object) fr9Var2, i6, (byte) 5);
                                wceVar2.R0(objO11);
                            }
                            function4 = (Function0) objO11;
                            z7 = false;
                            wceVar2.w(false);
                        }
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014123189);
                            wceVar2.w(z7);
                            function5 = null;
                        } else {
                            wceVar2.F0(-2014123188);
                            objO12 = wceVar2.o0();
                            if (objO12 == pk5Var2) {
                                objO12 = new kiu(fr9Var2, (byte) 11);
                                wceVar2.R0(objO12);
                            }
                            function5 = (Function1) objO12;
                            z7 = false;
                            wceVar2.w(false);
                        }
                        Function1 function16 = function5;
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014010256);
                            wceVar2.w(z7);
                            mcvVar2 = mcvVar;
                            lcvVar7 = lcvVar6;
                            fr9Var3 = fr9Var2;
                            z8 = z7;
                            function6 = null;
                        } else {
                            wceVar2.F0(-2014010255);
                            zH5 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                            objO13 = wceVar2.o0();
                            if (zH5) {
                                mcvVar2 = mcvVar;
                                fr9 fr9Var6 = fr9Var2;
                                objO13 = new sxs(fr9Var6, lcvVar6, mcvVar2, w5xVar2, (byte) 4);
                                fr9Var3 = fr9Var6;
                                lcvVar7 = lcvVar6;
                                wceVar2.R0(objO13);
                            } else {
                                mcvVar2 = mcvVar;
                                fr9 fr9Var7 = fr9Var2;
                                objO13 = new sxs(fr9Var7, lcvVar6, mcvVar2, w5xVar2, (byte) 4);
                                fr9Var3 = fr9Var7;
                                lcvVar7 = lcvVar6;
                                wceVar2.R0(objO13);
                            }
                            function6 = (Function0) objO13;
                            z8 = false;
                            wceVar2.w(false);
                        }
                        if (lcvVar7 == null) {
                            wceVar2.F0(-2013482884);
                            wceVar2.w(z8);
                            z9 = z8;
                            function7 = null;
                        } else {
                            wceVar2.F0(-2013482883);
                            objO14 = wceVar2.o0();
                            if (objO14 == pk5Var2) {
                                objO14 = new lju(fr9Var3, (byte) 19);
                                wceVar2.R0(objO14);
                            }
                            function7 = (Function0) objO14;
                            z9 = false;
                            wceVar2.w(false);
                        }
                        fr9 fr9Var8 = fr9Var3;
                        sqwVar3 = sqwVar5;
                        l7l l7lVar3 = l7lVar;
                        z10 = z9;
                        Function0 function17 = function3;
                        mcvVar3 = mcvVar2;
                        b2 = 2;
                        G(mcvVar3, z3, zBooleanValue2, function14, function15, function0, function17, function4, function16, function6, function7, wceVar2, 0);
                        wceVar2.w(true);
                        if (i6 < list.size() - 1) {
                            wceVar2.F0(1480076907);
                            i8 = scv.a[mcvVar3.i.ordinal()];
                            if (i8 != 1) {
                                b3 = 3;
                                if (i8 != 2) {
                                    z11 = z10;
                                    jy9Var = jy9Var2;
                                    wceVar2.F0(-1337716327);
                                    if (lcvVar7 == null) {
                                        wceVar2.F0(1480548757);
                                        wceVar2.w(z11);
                                        pk5Var3 = pk5Var2;
                                        function9 = null;
                                    } else {
                                        wceVar2.F0(1480548758);
                                        zH7 = wceVar2.h(lcvVar7) | wceVar2.h(mcvVar3);
                                        objO16 = wceVar2.o0();
                                        pk5Var3 = pk5Var2;
                                        if (zH7) {
                                            objO16 = new Function0() { // from class: ocv
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    byte b10 = b3;
                                                    mcv mcvVar4 = mcvVar3;
                                                    lcv lcvVar10 = lcvVar7;
                                                    switch (b10) {
                                                        case 0:
                                                            lcvVar10.b.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 1:
                                                            lcvVar10.c.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 2:
                                                            lcvVar10.e.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        default:
                                                            lcvVar10.f.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            };
                                            wceVar2.R0(objO16);
                                        } else {
                                            objO16 = new Function0() { // from class: ocv
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    byte b10 = b3;
                                                    mcv mcvVar4 = mcvVar3;
                                                    lcv lcvVar10 = lcvVar7;
                                                    switch (b10) {
                                                        case 0:
                                                            lcvVar10.b.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 1:
                                                            lcvVar10.c.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 2:
                                                            lcvVar10.e.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        default:
                                                            lcvVar10.f.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            };
                                            wceVar2.R0(objO16);
                                        }
                                        function9 = (Function0) objO16;
                                        wceVar2.w(z11);
                                    }
                                    e(z11 ? 1 : 0, wceVar2, null, function9);
                                    wceVar2.w(z11);
                                    Unit unit5 = Unit.a;
                                } else {
                                    if (i8 == 3) {
                                        throw yjx.p(wceVar2, -1337728905, z10);
                                    }
                                    wceVar2.F0(-1337705239);
                                    z11 = z10;
                                    jy9Var = jy9Var2;
                                    jy9Var.C(null, null, 0.0f, wceVar2, 0, 7);
                                    wceVar2.w(z11);
                                    Unit unit6 = Unit.a;
                                    pk5Var3 = pk5Var2;
                                }
                            } else {
                                z11 = z10;
                                jy9Var = jy9Var2;
                                pk5Var3 = pk5Var2;
                                wceVar2.F0(-1337727051);
                                if (lcvVar7 == null) {
                                    wceVar2.F0(1480211508);
                                    wceVar2.w(z11);
                                    function8 = null;
                                } else {
                                    wceVar2.F0(1480211509);
                                    zH6 = wceVar2.h(lcvVar7) | wceVar2.h(mcvVar3);
                                    objO15 = wceVar2.o0();
                                    if (zH6) {
                                        objO15 = new Function0() { // from class: ocv
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                byte b10 = b2;
                                                mcv mcvVar4 = mcvVar3;
                                                lcv lcvVar10 = lcvVar7;
                                                switch (b10) {
                                                    case 0:
                                                        lcvVar10.b.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 1:
                                                        lcvVar10.c.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 2:
                                                        lcvVar10.e.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    default:
                                                        lcvVar10.f.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO15);
                                    } else {
                                        objO15 = new Function0() { // from class: ocv
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                byte b10 = b2;
                                                mcv mcvVar4 = mcvVar3;
                                                lcv lcvVar10 = lcvVar7;
                                                switch (b10) {
                                                    case 0:
                                                        lcvVar10.b.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 1:
                                                        lcvVar10.c.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 2:
                                                        lcvVar10.e.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    default:
                                                        lcvVar10.f.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO15);
                                    }
                                    function8 = (Function0) objO15;
                                    wceVar2.w(z11);
                                }
                                i(z11 ? 1 : 0, wceVar2, null, function8);
                                wceVar2.w(z11);
                                Unit unit7 = Unit.a;
                            }
                            wceVar2.w(z11);
                        } else {
                            jy9Var = jy9Var2;
                            sqwVar6 = sqwVar6;
                            pk5Var3 = pk5Var2;
                            wceVar2.F0(1480853829);
                            wceVar2.w(z10);
                        }
                        pk5Var = pk5Var3;
                        sqwVar = sqwVar6;
                        fr9Var2 = fr9Var8;
                        l7lVar = l7lVar3;
                        i6 = i7;
                        view = view2;
                        lcvVar4 = lcvVar7;
                        wceVar3 = wceVar2;
                        o7lVar5 = o7lVar8;
                        list2 = list;
                    }
                    o7l o7lVar9 = o7lVar5;
                    wceVar = wceVar3;
                    lcvVar5 = lcvVar4;
                    wceVar.w(false);
                    if (lcvVar5 == null) {
                        wceVar.F0(533934757);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(533934758);
                        jy9Var.C(null, null, 0.0f, wceVar, 0, 7);
                        a(lcvVar5.a, wceVar, 0);
                        Unit unit8 = Unit.a;
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    lcvVar3 = lcvVar5;
                    o7lVar3 = o7lVar9;
                }
                f6sVarE.d = function2;
            }
            wceVar = wceVar3;
            wceVar.w0();
            o7lVar3 = o7lVar2;
            lcvVar3 = lcvVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final byte b10 = 1;
                function2 = new Function2() { // from class: ncv
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b11 = b10;
                        int i11 = i;
                        switch (b11) {
                            case 0:
                                ((Integer) obj3).getClass();
                                mbj.E(tfgVar, function1, o7lVar3, lcvVar3, (rk5) obj2, p45.i0(i11 | 1), i2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                mbj.E(tfgVar, function1, o7lVar3, lcvVar3, (rk5) obj2, p45.i0(i11 | 1), i2);
                                break;
                        }
                        return Unit.a;
                    }
                };
                f6sVarE.d = function2;
            }
        }
        i9 |= 384;
        o7lVar2 = o7lVar;
        i3 = i2 & 8;
        if (i3 != 0) {
            if ((i & 3072) == 0) {
                lcvVar2 = lcvVar;
                if (wceVar3.h(lcvVar2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i9 |= i4;
            }
            i5 = i9;
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar3.t0(i5 & 1, z)) {
                l7lVar = l7l.b;
                jy9Var = jy9Var3;
                if (i10 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i3 != 0) {
                    lcvVar4 = null;
                } else {
                    lcvVar4 = lcvVar2;
                }
                if (list2.isEmpty()) {
                    f6sVarE = wceVar3.E();
                    if (f6sVarE != null) {
                        return;
                    }
                    final byte b11 = 0;
                    final lcv lcvVar10 = lcvVar4;
                    function2 = new Function2() { // from class: ncv
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            byte b12 = b11;
                            int i11 = i;
                            switch (b12) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    mbj.E(tfgVar, function1, o7lVar4, lcvVar10, (rk5) obj2, p45.i0(i11 | 1), i2);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    mbj.E(tfgVar, function1, o7lVar4, lcvVar10, (rk5) obj2, p45.i0(i11 | 1), i2);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                } else {
                    o7lVar5 = o7lVar4;
                    view = (View) wceVar3.n(AndroidCompositionLocals_androidKt.f);
                    objO0 = wceVar3.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = new fr9();
                        wceVar3.R0(objO0);
                    }
                    fr9Var = (fr9) objO0;
                    objO1 = wceVar3.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new sqw();
                        wceVar3.R0(objO1);
                    }
                    sqwVar = (sqw) objO1;
                    uhlVarN0 = al6.N0(tfgVar, wceVar3);
                    objO2 = wceVar3.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new sqw();
                        wceVar3.R0(objO2);
                    }
                    sqwVar2 = (sqw) objO2;
                    objO3 = wceVar3.o0();
                    if (objO3 == pk5Var) {
                        objO3 = pqw.b(new ngr(sqwVar2, fr9Var, (byte) 29));
                        wceVar3.R0(objO3);
                    }
                    w5xVar = (w5x) objO3;
                    objO4 = wceVar3.o0();
                    if (objO4 == pk5Var) {
                        sqwVar3 = sqwVar2;
                        fr9Var2 = fr9Var;
                        objO4 = pqw.b(new sxs(fr9Var, sqwVar3, w5xVar, uhlVarN0, (byte) 5));
                        wceVar3.R0(objO4);
                    } else {
                        sqwVar3 = sqwVar2;
                        fr9Var2 = fr9Var;
                    }
                    w5xVar2 = (w5x) objO4;
                    x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar3, 0);
                    int iHashCode5 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP5 = wceVar3.p();
                    o7l o7lVarF7 = e78.F(wceVar3, o7lVar5);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA3, ik5.g);
                    h7z.f(wceVar3, q2qVarP5, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF7, ik5.d);
                    wceVar3.F0(-1922550746);
                    i6 = 0;
                    while (r26.hasNext()) {
                        i7 = i6 + 1;
                        if (i6 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        mcvVar = (mcv) obj;
                        if (fr9Var2.a() == i6) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            f = 8.0f;
                        } else {
                            f = 0.0f;
                        }
                        pk5Var2 = pk5Var;
                        sqwVar4 = sqwVar;
                        o7l o7lVar10 = o7lVar5;
                        view2 = view;
                        wceVar2 = wceVar3;
                        list = list2;
                        jy9Var2 = jy9Var;
                        z3 = z2;
                        lcvVar6 = lcvVar4;
                        sqwVar5 = sqwVar3;
                        w5x w5xVarA3 = ub1.a(f, null, "DragElevation", wceVar2, 384, 10);
                        int iIntValue5 = ((Number) w5xVar.getValue()).intValue();
                        int iIntValue6 = ((Number) w5xVar2.getValue()).intValue();
                        if (z3) {
                            jB = ((long) gmk.b(fr9Var2.a.g())) & 4294967295L;
                        } else {
                            iA = fr9Var2.a();
                            if (iA >= 0) {
                                jB = 0;
                            } else {
                                jB = 0;
                            }
                        }
                        if (z3) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        o7l o7lVarM3 = ga20.m(l7lVar, f2);
                        zG = wceVar2.g(jB);
                        objO5 = wceVar2.o0();
                        if (zG) {
                            objO5 = new f9s(jB, (byte) 15);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new f9s(jB, (byte) 15);
                            wceVar2.R0(objO5);
                        }
                        o7l o7lVarO2 = ln1.o0(o7lVarM3, (Function1) objO5);
                        float f5 = ((fp9) w5xVarA3.getValue()).b;
                        zfx.b.getClass();
                        o7l o7lVarN3 = yg8.n(isg.X(o7lVarO2, f5, pwt.b(y29.l), false, 28), py8.d.d(wceVar2), bb20.k);
                        zF = wceVar2.f(i6);
                        objO6 = wceVar2.o0();
                        if (zF) {
                            objO6 = new cs((Object) sqwVar5, i6, (byte) 10);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new cs((Object) sqwVar5, i6, (byte) 10);
                            wceVar2.R0(objO6);
                        }
                        o7l o7lVarF8 = eo1.F(o7lVarN3, (Function1) objO6);
                        mok mokVarC3 = rj3.c(jy9.c, false);
                        int iHashCode6 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP6 = wceVar2.p();
                        o7l o7lVarF9 = e78.F(wceVar2, o7lVarF8);
                        jk5.j0.getClass();
                        vuhVar2 = ik5.b;
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar2);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, mokVarC3, ik5.g);
                        h7z.f(wceVar2, q2qVarP6, ik5.f);
                        h7z.b(wceVar2, Integer.valueOf(iHashCode6), ik5.j);
                        h7z.e(wceVar2, ik5.k);
                        h7z.f(wceVar2, o7lVarF9, ik5.d);
                        boolean zBooleanValue3 = ((Boolean) sqwVar4.getOrDefault(Long.valueOf(mcvVar.a), Boolean.FALSE)).booleanValue();
                        zH = wceVar2.h(mcvVar);
                        objO7 = wceVar2.o0();
                        b = 11;
                        if (zH) {
                            objO7 = new suu(sqwVar4, mcvVar, b);
                            wceVar2.R0(objO7);
                        } else {
                            objO7 = new suu(sqwVar4, mcvVar, b);
                            wceVar2.R0(objO7);
                        }
                        Function1 function18 = (Function1) objO7;
                        if ((i5 & SyslogConstants.LOG_ALERT) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zH2 = z4 | wceVar2.h(mcvVar);
                        objO8 = wceVar2.o0();
                        if (zH2) {
                            objO8 = new ngr(function1, mcvVar, (byte) 28);
                            wceVar2.R0(objO8);
                        } else {
                            objO8 = new ngr(function1, mcvVar, (byte) 28);
                            wceVar2.R0(objO8);
                        }
                        Function0 function19 = (Function0) objO8;
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014581896);
                            z5 = false;
                            wceVar2.w(false);
                            function0 = null;
                        } else {
                            wceVar2.F0(-2014581895);
                            zH3 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                            objO9 = wceVar2.o0();
                            if (zH3) {
                                z5 = false;
                                final byte objArr4 = 0 == true ? 1 : 0;
                                objO9 = new Function0() { // from class: ocv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b12 = objArr4;
                                        mcv mcvVar4 = mcvVar;
                                        lcv lcvVar11 = lcvVar6;
                                        switch (b12) {
                                            case 0:
                                                lcvVar11.b.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 1:
                                                lcvVar11.c.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 2:
                                                lcvVar11.e.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            default:
                                                lcvVar11.f.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar2.R0(objO9);
                            } else {
                                z5 = false;
                                final byte objArr5 = 0 == true ? 1 : 0;
                                objO9 = new Function0() { // from class: ocv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b12 = objArr5;
                                        mcv mcvVar4 = mcvVar;
                                        lcv lcvVar11 = lcvVar6;
                                        switch (b12) {
                                            case 0:
                                                lcvVar11.b.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 1:
                                                lcvVar11.c.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 2:
                                                lcvVar11.e.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            default:
                                                lcvVar11.f.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar2.R0(objO9);
                            }
                            function0 = (Function0) objO9;
                            wceVar2.w(z5);
                        }
                        sqwVar6 = sqwVar4;
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014491562);
                            wceVar2.w(z5);
                            z6 = z5;
                            function3 = null;
                        } else {
                            wceVar2.F0(-2014491561);
                            zH4 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                            objO10 = wceVar2.o0();
                            if (zH4) {
                                final byte b12 = 1;
                                objO10 = new Function0() { // from class: ocv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b13 = b12;
                                        mcv mcvVar4 = mcvVar;
                                        lcv lcvVar11 = lcvVar6;
                                        switch (b13) {
                                            case 0:
                                                lcvVar11.b.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 1:
                                                lcvVar11.c.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 2:
                                                lcvVar11.e.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            default:
                                                lcvVar11.f.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar2.R0(objO10);
                            } else {
                                final byte b13 = 1;
                                objO10 = new Function0() { // from class: ocv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        byte b14 = b13;
                                        mcv mcvVar4 = mcvVar;
                                        lcv lcvVar11 = lcvVar6;
                                        switch (b14) {
                                            case 0:
                                                lcvVar11.b.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 1:
                                                lcvVar11.c.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            case 2:
                                                lcvVar11.e.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                            default:
                                                lcvVar11.f.invoke(Long.valueOf(mcvVar4.a));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar2.R0(objO10);
                            }
                            function3 = (Function0) objO10;
                            z6 = false;
                            wceVar2.w(false);
                        }
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014395276);
                            wceVar2.w(z6);
                            z7 = z6;
                            function4 = null;
                        } else {
                            wceVar2.F0(-2014395275);
                            zJ = wceVar2.j(view2) | wceVar2.f(i6);
                            objO11 = wceVar2.o0();
                            if (zJ) {
                                objO11 = new ura((Object) view2, (Object) fr9Var2, i6, (byte) 5);
                                wceVar2.R0(objO11);
                            } else {
                                objO11 = new ura((Object) view2, (Object) fr9Var2, i6, (byte) 5);
                                wceVar2.R0(objO11);
                            }
                            function4 = (Function0) objO11;
                            z7 = false;
                            wceVar2.w(false);
                        }
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014123189);
                            wceVar2.w(z7);
                            function5 = null;
                        } else {
                            wceVar2.F0(-2014123188);
                            objO12 = wceVar2.o0();
                            if (objO12 == pk5Var2) {
                                objO12 = new kiu(fr9Var2, (byte) 11);
                                wceVar2.R0(objO12);
                            }
                            function5 = (Function1) objO12;
                            z7 = false;
                            wceVar2.w(false);
                        }
                        Function1 function110 = function5;
                        if (lcvVar6 == null) {
                            wceVar2.F0(-2014010256);
                            wceVar2.w(z7);
                            mcvVar2 = mcvVar;
                            lcvVar7 = lcvVar6;
                            fr9Var3 = fr9Var2;
                            z8 = z7;
                            function6 = null;
                        } else {
                            wceVar2.F0(-2014010255);
                            zH5 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                            objO13 = wceVar2.o0();
                            if (zH5) {
                                mcvVar2 = mcvVar;
                                fr9 fr9Var9 = fr9Var2;
                                objO13 = new sxs(fr9Var9, lcvVar6, mcvVar2, w5xVar2, (byte) 4);
                                fr9Var3 = fr9Var9;
                                lcvVar7 = lcvVar6;
                                wceVar2.R0(objO13);
                            } else {
                                mcvVar2 = mcvVar;
                                fr9 fr9Var10 = fr9Var2;
                                objO13 = new sxs(fr9Var10, lcvVar6, mcvVar2, w5xVar2, (byte) 4);
                                fr9Var3 = fr9Var10;
                                lcvVar7 = lcvVar6;
                                wceVar2.R0(objO13);
                            }
                            function6 = (Function0) objO13;
                            z8 = false;
                            wceVar2.w(false);
                        }
                        if (lcvVar7 == null) {
                            wceVar2.F0(-2013482884);
                            wceVar2.w(z8);
                            z9 = z8;
                            function7 = null;
                        } else {
                            wceVar2.F0(-2013482883);
                            objO14 = wceVar2.o0();
                            if (objO14 == pk5Var2) {
                                objO14 = new lju(fr9Var3, (byte) 19);
                                wceVar2.R0(objO14);
                            }
                            function7 = (Function0) objO14;
                            z9 = false;
                            wceVar2.w(false);
                        }
                        fr9 fr9Var11 = fr9Var3;
                        sqwVar3 = sqwVar5;
                        l7l l7lVar4 = l7lVar;
                        z10 = z9;
                        Function0 function111 = function3;
                        mcvVar3 = mcvVar2;
                        b2 = 2;
                        G(mcvVar3, z3, zBooleanValue3, function18, function19, function0, function111, function4, function110, function6, function7, wceVar2, 0);
                        wceVar2.w(true);
                        if (i6 < list.size() - 1) {
                            wceVar2.F0(1480076907);
                            i8 = scv.a[mcvVar3.i.ordinal()];
                            if (i8 != 1) {
                                b3 = 3;
                                if (i8 != 2) {
                                    z11 = z10;
                                    jy9Var = jy9Var2;
                                    wceVar2.F0(-1337716327);
                                    if (lcvVar7 == null) {
                                        wceVar2.F0(1480548757);
                                        wceVar2.w(z11);
                                        pk5Var3 = pk5Var2;
                                        function9 = null;
                                    } else {
                                        wceVar2.F0(1480548758);
                                        zH7 = wceVar2.h(lcvVar7) | wceVar2.h(mcvVar3);
                                        objO16 = wceVar2.o0();
                                        pk5Var3 = pk5Var2;
                                        if (zH7) {
                                            objO16 = new Function0() { // from class: ocv
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    byte b14 = b3;
                                                    mcv mcvVar4 = mcvVar3;
                                                    lcv lcvVar11 = lcvVar7;
                                                    switch (b14) {
                                                        case 0:
                                                            lcvVar11.b.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 1:
                                                            lcvVar11.c.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 2:
                                                            lcvVar11.e.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        default:
                                                            lcvVar11.f.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            };
                                            wceVar2.R0(objO16);
                                        } else {
                                            objO16 = new Function0() { // from class: ocv
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    byte b14 = b3;
                                                    mcv mcvVar4 = mcvVar3;
                                                    lcv lcvVar11 = lcvVar7;
                                                    switch (b14) {
                                                        case 0:
                                                            lcvVar11.b.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 1:
                                                            lcvVar11.c.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        case 2:
                                                            lcvVar11.e.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                        default:
                                                            lcvVar11.f.invoke(Long.valueOf(mcvVar4.a));
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            };
                                            wceVar2.R0(objO16);
                                        }
                                        function9 = (Function0) objO16;
                                        wceVar2.w(z11);
                                    }
                                    e(z11 ? 1 : 0, wceVar2, null, function9);
                                    wceVar2.w(z11);
                                    Unit unit9 = Unit.a;
                                } else {
                                    if (i8 == 3) {
                                        throw yjx.p(wceVar2, -1337728905, z10);
                                    }
                                    wceVar2.F0(-1337705239);
                                    z11 = z10;
                                    jy9Var = jy9Var2;
                                    jy9Var.C(null, null, 0.0f, wceVar2, 0, 7);
                                    wceVar2.w(z11);
                                    Unit unit10 = Unit.a;
                                    pk5Var3 = pk5Var2;
                                }
                            } else {
                                z11 = z10;
                                jy9Var = jy9Var2;
                                pk5Var3 = pk5Var2;
                                wceVar2.F0(-1337727051);
                                if (lcvVar7 == null) {
                                    wceVar2.F0(1480211508);
                                    wceVar2.w(z11);
                                    function8 = null;
                                } else {
                                    wceVar2.F0(1480211509);
                                    zH6 = wceVar2.h(lcvVar7) | wceVar2.h(mcvVar3);
                                    objO15 = wceVar2.o0();
                                    if (zH6) {
                                        objO15 = new Function0() { // from class: ocv
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                byte b14 = b2;
                                                mcv mcvVar4 = mcvVar3;
                                                lcv lcvVar11 = lcvVar7;
                                                switch (b14) {
                                                    case 0:
                                                        lcvVar11.b.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 1:
                                                        lcvVar11.c.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 2:
                                                        lcvVar11.e.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    default:
                                                        lcvVar11.f.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO15);
                                    } else {
                                        objO15 = new Function0() { // from class: ocv
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                byte b14 = b2;
                                                mcv mcvVar4 = mcvVar3;
                                                lcv lcvVar11 = lcvVar7;
                                                switch (b14) {
                                                    case 0:
                                                        lcvVar11.b.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 1:
                                                        lcvVar11.c.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 2:
                                                        lcvVar11.e.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    default:
                                                        lcvVar11.f.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO15);
                                    }
                                    function8 = (Function0) objO15;
                                    wceVar2.w(z11);
                                }
                                i(z11 ? 1 : 0, wceVar2, null, function8);
                                wceVar2.w(z11);
                                Unit unit11 = Unit.a;
                            }
                            wceVar2.w(z11);
                        } else {
                            jy9Var = jy9Var2;
                            sqwVar6 = sqwVar6;
                            pk5Var3 = pk5Var2;
                            wceVar2.F0(1480853829);
                            wceVar2.w(z10);
                        }
                        pk5Var = pk5Var3;
                        sqwVar = sqwVar6;
                        fr9Var2 = fr9Var11;
                        l7lVar = l7lVar4;
                        i6 = i7;
                        view = view2;
                        lcvVar4 = lcvVar7;
                        wceVar3 = wceVar2;
                        o7lVar5 = o7lVar10;
                        list2 = list;
                    }
                    o7l o7lVar11 = o7lVar5;
                    wceVar = wceVar3;
                    lcvVar5 = lcvVar4;
                    wceVar.w(false);
                    if (lcvVar5 == null) {
                        wceVar.F0(533934757);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(533934758);
                        jy9Var.C(null, null, 0.0f, wceVar, 0, 7);
                        a(lcvVar5.a, wceVar, 0);
                        Unit unit12 = Unit.a;
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    lcvVar3 = lcvVar5;
                    o7lVar3 = o7lVar11;
                }
                f6sVarE.d = function2;
            }
            wceVar = wceVar3;
            wceVar.w0();
            o7lVar3 = o7lVar2;
            lcvVar3 = lcvVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final byte b14 = 1;
                function2 = new Function2() { // from class: ncv
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b15 = b14;
                        int i11 = i;
                        switch (b15) {
                            case 0:
                                ((Integer) obj3).getClass();
                                mbj.E(tfgVar, function1, o7lVar3, lcvVar3, (rk5) obj2, p45.i0(i11 | 1), i2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                mbj.E(tfgVar, function1, o7lVar3, lcvVar3, (rk5) obj2, p45.i0(i11 | 1), i2);
                                break;
                        }
                        return Unit.a;
                    }
                };
                f6sVarE.d = function2;
            }
        }
        i9 |= 3072;
        lcvVar2 = lcvVar;
        i5 = i9;
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar3.t0(i5 & 1, z)) {
            l7lVar = l7l.b;
            jy9Var = jy9Var3;
            if (i10 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i3 != 0) {
                lcvVar4 = null;
            } else {
                lcvVar4 = lcvVar2;
            }
            if (list2.isEmpty()) {
                f6sVarE = wceVar3.E();
                if (f6sVarE != null) {
                    return;
                }
                final byte b15 = 0;
                final lcv lcvVar11 = lcvVar4;
                function2 = new Function2() { // from class: ncv
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b16 = b15;
                        int i11 = i;
                        switch (b16) {
                            case 0:
                                ((Integer) obj3).getClass();
                                mbj.E(tfgVar, function1, o7lVar4, lcvVar11, (rk5) obj2, p45.i0(i11 | 1), i2);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                mbj.E(tfgVar, function1, o7lVar4, lcvVar11, (rk5) obj2, p45.i0(i11 | 1), i2);
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                o7lVar5 = o7lVar4;
                view = (View) wceVar3.n(AndroidCompositionLocals_androidKt.f);
                objO0 = wceVar3.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new fr9();
                    wceVar3.R0(objO0);
                }
                fr9Var = (fr9) objO0;
                objO1 = wceVar3.o0();
                if (objO1 == pk5Var) {
                    objO1 = new sqw();
                    wceVar3.R0(objO1);
                }
                sqwVar = (sqw) objO1;
                uhlVarN0 = al6.N0(tfgVar, wceVar3);
                objO2 = wceVar3.o0();
                if (objO2 == pk5Var) {
                    objO2 = new sqw();
                    wceVar3.R0(objO2);
                }
                sqwVar2 = (sqw) objO2;
                objO3 = wceVar3.o0();
                if (objO3 == pk5Var) {
                    objO3 = pqw.b(new ngr(sqwVar2, fr9Var, (byte) 29));
                    wceVar3.R0(objO3);
                }
                w5xVar = (w5x) objO3;
                objO4 = wceVar3.o0();
                if (objO4 == pk5Var) {
                    sqwVar3 = sqwVar2;
                    fr9Var2 = fr9Var;
                    objO4 = pqw.b(new sxs(fr9Var, sqwVar3, w5xVar, uhlVarN0, (byte) 5));
                    wceVar3.R0(objO4);
                } else {
                    sqwVar3 = sqwVar2;
                    fr9Var2 = fr9Var;
                }
                w5xVar2 = (w5x) objO4;
                x05 x05VarA4 = v05.a(al6.d, jy9.o, wceVar3, 0);
                int iHashCode7 = Long.hashCode(wceVar3.T);
                q2q q2qVarP7 = wceVar3.p();
                o7l o7lVarF10 = e78.F(wceVar3, o7lVar5);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, x05VarA4, ik5.g);
                h7z.f(wceVar3, q2qVarP7, ik5.f);
                h7z.b(wceVar3, Integer.valueOf(iHashCode7), ik5.j);
                h7z.e(wceVar3, ik5.k);
                h7z.f(wceVar3, o7lVarF10, ik5.d);
                wceVar3.F0(-1922550746);
                i6 = 0;
                while (r26.hasNext()) {
                    i7 = i6 + 1;
                    if (i6 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    mcvVar = (mcv) obj;
                    if (fr9Var2.a() == i6) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        f = 8.0f;
                    } else {
                        f = 0.0f;
                    }
                    pk5Var2 = pk5Var;
                    sqwVar4 = sqwVar;
                    o7l o7lVar12 = o7lVar5;
                    view2 = view;
                    wceVar2 = wceVar3;
                    list = list2;
                    jy9Var2 = jy9Var;
                    z3 = z2;
                    lcvVar6 = lcvVar4;
                    sqwVar5 = sqwVar3;
                    w5x w5xVarA4 = ub1.a(f, null, "DragElevation", wceVar2, 384, 10);
                    int iIntValue7 = ((Number) w5xVar.getValue()).intValue();
                    int iIntValue8 = ((Number) w5xVar2.getValue()).intValue();
                    if (z3) {
                        jB = ((long) gmk.b(fr9Var2.a.g())) & 4294967295L;
                    } else {
                        iA = fr9Var2.a();
                        if (iA >= 0) {
                            jB = 0;
                        } else {
                            jB = 0;
                        }
                    }
                    if (z3) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    o7l o7lVarM4 = ga20.m(l7lVar, f2);
                    zG = wceVar2.g(jB);
                    objO5 = wceVar2.o0();
                    if (zG) {
                        objO5 = new f9s(jB, (byte) 15);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new f9s(jB, (byte) 15);
                        wceVar2.R0(objO5);
                    }
                    o7l o7lVarO3 = ln1.o0(o7lVarM4, (Function1) objO5);
                    float f6 = ((fp9) w5xVarA4.getValue()).b;
                    zfx.b.getClass();
                    o7l o7lVarN4 = yg8.n(isg.X(o7lVarO3, f6, pwt.b(y29.l), false, 28), py8.d.d(wceVar2), bb20.k);
                    zF = wceVar2.f(i6);
                    objO6 = wceVar2.o0();
                    if (zF) {
                        objO6 = new cs((Object) sqwVar5, i6, (byte) 10);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new cs((Object) sqwVar5, i6, (byte) 10);
                        wceVar2.R0(objO6);
                    }
                    o7l o7lVarF11 = eo1.F(o7lVarN4, (Function1) objO6);
                    mok mokVarC4 = rj3.c(jy9.c, false);
                    int iHashCode8 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP8 = wceVar2.p();
                    o7l o7lVarF12 = e78.F(wceVar2, o7lVarF11);
                    jk5.j0.getClass();
                    vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC4, ik5.g);
                    h7z.f(wceVar2, q2qVarP8, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode8), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF12, ik5.d);
                    boolean zBooleanValue4 = ((Boolean) sqwVar4.getOrDefault(Long.valueOf(mcvVar.a), Boolean.FALSE)).booleanValue();
                    zH = wceVar2.h(mcvVar);
                    objO7 = wceVar2.o0();
                    b = 11;
                    if (zH) {
                        objO7 = new suu(sqwVar4, mcvVar, b);
                        wceVar2.R0(objO7);
                    } else {
                        objO7 = new suu(sqwVar4, mcvVar, b);
                        wceVar2.R0(objO7);
                    }
                    Function1 function112 = (Function1) objO7;
                    if ((i5 & SyslogConstants.LOG_ALERT) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zH2 = z4 | wceVar2.h(mcvVar);
                    objO8 = wceVar2.o0();
                    if (zH2) {
                        objO8 = new ngr(function1, mcvVar, (byte) 28);
                        wceVar2.R0(objO8);
                    } else {
                        objO8 = new ngr(function1, mcvVar, (byte) 28);
                        wceVar2.R0(objO8);
                    }
                    Function0 function113 = (Function0) objO8;
                    if (lcvVar6 == null) {
                        wceVar2.F0(-2014581896);
                        z5 = false;
                        wceVar2.w(false);
                        function0 = null;
                    } else {
                        wceVar2.F0(-2014581895);
                        zH3 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                        objO9 = wceVar2.o0();
                        if (zH3) {
                            z5 = false;
                            final byte objArr6 = 0 == true ? 1 : 0;
                            objO9 = new Function0() { // from class: ocv
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b16 = objArr6;
                                    mcv mcvVar4 = mcvVar;
                                    lcv lcvVar12 = lcvVar6;
                                    switch (b16) {
                                        case 0:
                                            lcvVar12.b.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        case 1:
                                            lcvVar12.c.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        case 2:
                                            lcvVar12.e.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        default:
                                            lcvVar12.f.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO9);
                        } else {
                            z5 = false;
                            final byte objArr7 = 0 == true ? 1 : 0;
                            objO9 = new Function0() { // from class: ocv
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b16 = objArr7;
                                    mcv mcvVar4 = mcvVar;
                                    lcv lcvVar12 = lcvVar6;
                                    switch (b16) {
                                        case 0:
                                            lcvVar12.b.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        case 1:
                                            lcvVar12.c.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        case 2:
                                            lcvVar12.e.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        default:
                                            lcvVar12.f.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO9);
                        }
                        function0 = (Function0) objO9;
                        wceVar2.w(z5);
                    }
                    sqwVar6 = sqwVar4;
                    if (lcvVar6 == null) {
                        wceVar2.F0(-2014491562);
                        wceVar2.w(z5);
                        z6 = z5;
                        function3 = null;
                    } else {
                        wceVar2.F0(-2014491561);
                        zH4 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                        objO10 = wceVar2.o0();
                        if (zH4) {
                            final byte b16 = 1;
                            objO10 = new Function0() { // from class: ocv
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b17 = b16;
                                    mcv mcvVar4 = mcvVar;
                                    lcv lcvVar12 = lcvVar6;
                                    switch (b17) {
                                        case 0:
                                            lcvVar12.b.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        case 1:
                                            lcvVar12.c.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        case 2:
                                            lcvVar12.e.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        default:
                                            lcvVar12.f.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO10);
                        } else {
                            final byte b17 = 1;
                            objO10 = new Function0() { // from class: ocv
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b18 = b17;
                                    mcv mcvVar4 = mcvVar;
                                    lcv lcvVar12 = lcvVar6;
                                    switch (b18) {
                                        case 0:
                                            lcvVar12.b.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        case 1:
                                            lcvVar12.c.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        case 2:
                                            lcvVar12.e.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                        default:
                                            lcvVar12.f.invoke(Long.valueOf(mcvVar4.a));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar2.R0(objO10);
                        }
                        function3 = (Function0) objO10;
                        z6 = false;
                        wceVar2.w(false);
                    }
                    if (lcvVar6 == null) {
                        wceVar2.F0(-2014395276);
                        wceVar2.w(z6);
                        z7 = z6;
                        function4 = null;
                    } else {
                        wceVar2.F0(-2014395275);
                        zJ = wceVar2.j(view2) | wceVar2.f(i6);
                        objO11 = wceVar2.o0();
                        if (zJ) {
                            objO11 = new ura((Object) view2, (Object) fr9Var2, i6, (byte) 5);
                            wceVar2.R0(objO11);
                        } else {
                            objO11 = new ura((Object) view2, (Object) fr9Var2, i6, (byte) 5);
                            wceVar2.R0(objO11);
                        }
                        function4 = (Function0) objO11;
                        z7 = false;
                        wceVar2.w(false);
                    }
                    if (lcvVar6 == null) {
                        wceVar2.F0(-2014123189);
                        wceVar2.w(z7);
                        function5 = null;
                    } else {
                        wceVar2.F0(-2014123188);
                        objO12 = wceVar2.o0();
                        if (objO12 == pk5Var2) {
                            objO12 = new kiu(fr9Var2, (byte) 11);
                            wceVar2.R0(objO12);
                        }
                        function5 = (Function1) objO12;
                        z7 = false;
                        wceVar2.w(false);
                    }
                    Function1 function114 = function5;
                    if (lcvVar6 == null) {
                        wceVar2.F0(-2014010256);
                        wceVar2.w(z7);
                        mcvVar2 = mcvVar;
                        lcvVar7 = lcvVar6;
                        fr9Var3 = fr9Var2;
                        z8 = z7;
                        function6 = null;
                    } else {
                        wceVar2.F0(-2014010255);
                        zH5 = wceVar2.h(lcvVar6) | wceVar2.h(mcvVar);
                        objO13 = wceVar2.o0();
                        if (zH5) {
                            mcvVar2 = mcvVar;
                            fr9 fr9Var12 = fr9Var2;
                            objO13 = new sxs(fr9Var12, lcvVar6, mcvVar2, w5xVar2, (byte) 4);
                            fr9Var3 = fr9Var12;
                            lcvVar7 = lcvVar6;
                            wceVar2.R0(objO13);
                        } else {
                            mcvVar2 = mcvVar;
                            fr9 fr9Var13 = fr9Var2;
                            objO13 = new sxs(fr9Var13, lcvVar6, mcvVar2, w5xVar2, (byte) 4);
                            fr9Var3 = fr9Var13;
                            lcvVar7 = lcvVar6;
                            wceVar2.R0(objO13);
                        }
                        function6 = (Function0) objO13;
                        z8 = false;
                        wceVar2.w(false);
                    }
                    if (lcvVar7 == null) {
                        wceVar2.F0(-2013482884);
                        wceVar2.w(z8);
                        z9 = z8;
                        function7 = null;
                    } else {
                        wceVar2.F0(-2013482883);
                        objO14 = wceVar2.o0();
                        if (objO14 == pk5Var2) {
                            objO14 = new lju(fr9Var3, (byte) 19);
                            wceVar2.R0(objO14);
                        }
                        function7 = (Function0) objO14;
                        z9 = false;
                        wceVar2.w(false);
                    }
                    fr9 fr9Var14 = fr9Var3;
                    sqwVar3 = sqwVar5;
                    l7l l7lVar5 = l7lVar;
                    z10 = z9;
                    Function0 function115 = function3;
                    mcvVar3 = mcvVar2;
                    b2 = 2;
                    G(mcvVar3, z3, zBooleanValue4, function112, function113, function0, function115, function4, function114, function6, function7, wceVar2, 0);
                    wceVar2.w(true);
                    if (i6 < list.size() - 1) {
                        wceVar2.F0(1480076907);
                        i8 = scv.a[mcvVar3.i.ordinal()];
                        if (i8 != 1) {
                            b3 = 3;
                            if (i8 != 2) {
                                z11 = z10;
                                jy9Var = jy9Var2;
                                wceVar2.F0(-1337716327);
                                if (lcvVar7 == null) {
                                    wceVar2.F0(1480548757);
                                    wceVar2.w(z11);
                                    pk5Var3 = pk5Var2;
                                    function9 = null;
                                } else {
                                    wceVar2.F0(1480548758);
                                    zH7 = wceVar2.h(lcvVar7) | wceVar2.h(mcvVar3);
                                    objO16 = wceVar2.o0();
                                    pk5Var3 = pk5Var2;
                                    if (zH7) {
                                        objO16 = new Function0() { // from class: ocv
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                byte b18 = b3;
                                                mcv mcvVar4 = mcvVar3;
                                                lcv lcvVar12 = lcvVar7;
                                                switch (b18) {
                                                    case 0:
                                                        lcvVar12.b.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 1:
                                                        lcvVar12.c.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 2:
                                                        lcvVar12.e.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    default:
                                                        lcvVar12.f.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO16);
                                    } else {
                                        objO16 = new Function0() { // from class: ocv
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                byte b18 = b3;
                                                mcv mcvVar4 = mcvVar3;
                                                lcv lcvVar12 = lcvVar7;
                                                switch (b18) {
                                                    case 0:
                                                        lcvVar12.b.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 1:
                                                        lcvVar12.c.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    case 2:
                                                        lcvVar12.e.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                    default:
                                                        lcvVar12.f.invoke(Long.valueOf(mcvVar4.a));
                                                        break;
                                                }
                                                return Unit.a;
                                            }
                                        };
                                        wceVar2.R0(objO16);
                                    }
                                    function9 = (Function0) objO16;
                                    wceVar2.w(z11);
                                }
                                e(z11 ? 1 : 0, wceVar2, null, function9);
                                wceVar2.w(z11);
                                Unit unit13 = Unit.a;
                            } else {
                                if (i8 == 3) {
                                    throw yjx.p(wceVar2, -1337728905, z10);
                                }
                                wceVar2.F0(-1337705239);
                                z11 = z10;
                                jy9Var = jy9Var2;
                                jy9Var.C(null, null, 0.0f, wceVar2, 0, 7);
                                wceVar2.w(z11);
                                Unit unit14 = Unit.a;
                                pk5Var3 = pk5Var2;
                            }
                        } else {
                            z11 = z10;
                            jy9Var = jy9Var2;
                            pk5Var3 = pk5Var2;
                            wceVar2.F0(-1337727051);
                            if (lcvVar7 == null) {
                                wceVar2.F0(1480211508);
                                wceVar2.w(z11);
                                function8 = null;
                            } else {
                                wceVar2.F0(1480211509);
                                zH6 = wceVar2.h(lcvVar7) | wceVar2.h(mcvVar3);
                                objO15 = wceVar2.o0();
                                if (zH6) {
                                    objO15 = new Function0() { // from class: ocv
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b18 = b2;
                                            mcv mcvVar4 = mcvVar3;
                                            lcv lcvVar12 = lcvVar7;
                                            switch (b18) {
                                                case 0:
                                                    lcvVar12.b.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                case 1:
                                                    lcvVar12.c.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                case 2:
                                                    lcvVar12.e.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                default:
                                                    lcvVar12.f.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar2.R0(objO15);
                                } else {
                                    objO15 = new Function0() { // from class: ocv
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            byte b18 = b2;
                                            mcv mcvVar4 = mcvVar3;
                                            lcv lcvVar12 = lcvVar7;
                                            switch (b18) {
                                                case 0:
                                                    lcvVar12.b.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                case 1:
                                                    lcvVar12.c.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                case 2:
                                                    lcvVar12.e.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                                default:
                                                    lcvVar12.f.invoke(Long.valueOf(mcvVar4.a));
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    };
                                    wceVar2.R0(objO15);
                                }
                                function8 = (Function0) objO15;
                                wceVar2.w(z11);
                            }
                            i(z11 ? 1 : 0, wceVar2, null, function8);
                            wceVar2.w(z11);
                            Unit unit15 = Unit.a;
                        }
                        wceVar2.w(z11);
                    } else {
                        jy9Var = jy9Var2;
                        sqwVar6 = sqwVar6;
                        pk5Var3 = pk5Var2;
                        wceVar2.F0(1480853829);
                        wceVar2.w(z10);
                    }
                    pk5Var = pk5Var3;
                    sqwVar = sqwVar6;
                    fr9Var2 = fr9Var14;
                    l7lVar = l7lVar5;
                    i6 = i7;
                    view = view2;
                    lcvVar4 = lcvVar7;
                    wceVar3 = wceVar2;
                    o7lVar5 = o7lVar12;
                    list2 = list;
                }
                o7l o7lVar13 = o7lVar5;
                wceVar = wceVar3;
                lcvVar5 = lcvVar4;
                wceVar.w(false);
                if (lcvVar5 == null) {
                    wceVar.F0(533934757);
                    wceVar.w(false);
                } else {
                    wceVar.F0(533934758);
                    jy9Var.C(null, null, 0.0f, wceVar, 0, 7);
                    a(lcvVar5.a, wceVar, 0);
                    Unit unit16 = Unit.a;
                    wceVar.w(false);
                }
                wceVar.w(true);
                lcvVar3 = lcvVar5;
                o7lVar3 = o7lVar13;
            }
            f6sVarE.d = function2;
        }
        wceVar = wceVar3;
        wceVar.w0();
        o7lVar3 = o7lVar2;
        lcvVar3 = lcvVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b18 = 1;
            function2 = new Function2() { // from class: ncv
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    byte b19 = b18;
                    int i11 = i;
                    switch (b19) {
                        case 0:
                            ((Integer) obj3).getClass();
                            mbj.E(tfgVar, function1, o7lVar3, lcvVar3, (rk5) obj2, p45.i0(i11 | 1), i2);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            mbj.E(tfgVar, function1, o7lVar3, lcvVar3, (rk5) obj2, p45.i0(i11 | 1), i2);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void F(int i, rk5 rk5Var, o7l o7lVar, String str, Function0 function0, Function0 function1) {
        int i2;
        Function0 function2;
        Function0 function3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-125252386);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function2 = function0;
            i2 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i & 384) == 0) {
            function3 = function1;
            i2 |= wceVar.j(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        int i3 = i2 | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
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
            fx8 fx8Var = fx8.F;
            a8g a8gVar = a8g.SMALL;
            String strC0 = uq50.c0(R.string.accessibility_custom_route_segment_menu, new Object[]{str}, wceVar);
            String strD0 = uq50.d0(wceVar, R.string.overflow_menu_button_on_click_label);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new kmt(uhlVar, (byte) 8);
                wceVar.R0(objO1);
            }
            vlfVar.x(fx8Var, strC0, strD0, null, false, a8gVar, null, null, (Function0) objO1, wceVar, 100859904, 216);
            wceVar = wceVar;
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new kmt(uhlVar, (byte) 9);
                wceVar.R0(objO2);
            }
            k71.a(zBooleanValue, (Function0) objO2, yg8.n(l7lVar, py8.d.d(wceVar), bb20.k), 0L, null, null, szr.K(-1010640425, wceVar, new kzh((Object) str, (Object) function2, (Object) function3, (Object) uhlVar, (byte) 28)), wceVar, 1572912, 56);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) str, function0, (b4e) function1, (Object) o7lVar2, i, (byte) 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v5 */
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
    public static final void G(mcv mcvVar, boolean z, boolean z2, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function0 function6, Function0 function7, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVarA;
        ?? r1;
        l7l l7lVar;
        cpy cpyVar = mcvVar.c;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-998618455);
        int i2 = i | (wceVar2.h(mcvVar) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.i(z2) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function0) ? 16384 : 8192) | (wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function4) ? 8388608 : 4194304) | (wceVar2.j(function5) ? 67108864 : 33554432) | (wceVar2.j(function6) ? 536870912 : 268435456);
        if (wceVar2.t0(i2 & 1, ((i2 & 306783379) == 306783378 && ((wceVar2.j(function7) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            Object rp9Var = (function4 == null || function5 == null || function6 == null || function7 == null) ? null : new rp9(function4, function5, function6, function7);
            l7l l7lVar2 = l7l.b;
            if (rp9Var == null) {
                wceVar2.F0(1396787331);
                wceVar2.w(false);
                o7lVarA = null;
            } else {
                wceVar2.F0(1396787332);
                Long lValueOf = Long.valueOf(mcvVar.a);
                boolean zH = wceVar2.h(rp9Var);
                Object objO0 = wceVar2.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new s51(rp9Var, (byte) 2);
                    wceVar2.R0(objO0);
                }
                o7lVarA = owx.a(l7lVar2, lValueOf, (PointerInputEventHandler) objO0);
                wceVar2.w(false);
            }
            if (o7lVarA == null) {
                o7lVarA = l7lVar2;
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(phw.e(l7lVar2, 1.0f).d(o7lVarA), !z, null, null, function0, 14);
            float f = y29.D;
            o7l o7lVarH0 = ut3.H0(o7lVarC, 0.0f, f, 1);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 0);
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
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            float f2 = y29.C;
            idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), ja3Var, wceVar2, 48);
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
            ufx ufxVar = mcvVar.b;
            List list = mcvVar.f.b;
            B(ufxVar, mcvVar.g, wceVar2, 0);
            j42 j42Var = new j42(y29.A, true, new b31((byte) 25));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar2, 0);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, uvhVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            vlf.u.J(cpyVar, null, null, l29.d, viy.Size200, 0, 0, null, null, null, wceVar2, 24576, 998);
            wce wceVar3 = wceVar2;
            J(mcvVar.d, null, wceVar3, 0);
            wceVar3.w(true);
            if (function2 == null || function3 == null) {
                r1 = 0;
                wceVar3.F0(728587231);
                wceVar3.w(false);
            } else {
                wceVar3.F0(728355630);
                r1 = 0;
                F((i2 >> 12) & 1008, wceVar3, null, cpyVar.c(wceVar3, 0), function2, function3);
                wceVar3.w(false);
            }
            wceVar3.w(true);
            if (list.isEmpty()) {
                l7lVar = l7lVar2;
                wceVar3.F0(-1712897021);
                wceVar3.w(r1);
            } else {
                wceVar3.F0(-1713184360);
                l7lVar = l7lVar2;
                e78.d(wceVar3, phw.g(l7lVar, f));
                x05 x05VarA3 = v05.a(new j42(f2, true, new b31((byte) 25)), ia3Var, wceVar3, r1);
                int iHashCode4 = Long.hashCode(wceVar3.T);
                q2q q2qVarP4 = wceVar3.p();
                o7l o7lVarF4 = e78.F(wceVar3, l7lVar);
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, x05VarA3, wa1Var);
                h7z.f(wceVar3, q2qVarP4, wa1Var2);
                u.A(iHashCode4, wceVar3, wa1Var3, wceVar3, qa0Var);
                h7z.f(wceVar3, o7lVarF4, wa1Var4);
                wceVar3.F0(35254116);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    s9j.m((ubv) it.next(), null, wceVar3, r1);
                }
                jwo.r(wceVar3, r1, true, r1);
            }
            cpy cpyVar2 = mcvVar.e;
            if (cpyVar2 == null) {
                wceVar3.F0(-1712854769);
                wceVar3.w(r1);
            } else {
                wceVar3.F0(-1712854768);
                zfx.b.getClass();
                e78.d(wceVar3, phw.g(l7lVar, y29.D));
                baj.x(cpyVar2, mcvVar.h, z2, function1, null, wceVar3, i2 & 8064);
                Unit unit = Unit.a;
                wceVar3.w(r1);
            }
            wceVar3.w(true);
            wceVar = wceVar3;
        } else {
            wceVar2.w0();
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ik7(mcvVar, z, z2, function1, function0, function2, function3, function4, function5, function6, function7, i);
        }
    }

    public static final void H(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1214178305);
        if (wceVar.t0(i & 1, i != 0)) {
            I(new bpy(R.string.stat_bullet_separator), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lus(i, (byte) 26);
        }
    }

    public static final void I(cpy cpyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(925447668);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar, null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yyc(cpyVar, i, (byte) 5);
        }
    }

    public static final void J(hdv hdvVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1914593089);
        int i2 = (wceVar.h(hdvVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.A;
            byte b = 25;
            j42 j42Var = new j42(f, true, new b31(b));
            j42 j42Var2 = new j42(f, true, new b31(b));
            gh5 gh5VarK = szr.K(554110010, wceVar, new x4u(hdvVar, (byte) 5));
            l7l l7lVar = l7l.b;
            c5q.g(l7lVar, j42Var, j42Var2, null, 0, 0, gh5VarK, wceVar, 1572870, 56);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(hdvVar, o7lVar, i, (byte) 22);
        }
    }

    public static final void K(apy apyVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1305130372);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(apyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf.u.y(apyVar, null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, (i2 & 14) | 24576, 0, 1006);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xep(apyVar, i, (byte) 1);
        }
    }

    public static final void L(apy apyVar, apy apyVar2, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1531262536);
        int i2 = (wceVar.h(apyVar) ? 4 : 2) | i | (wceVar.h(apyVar2) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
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
            K(apyVar, wceVar, i2 & 14);
            M(apyVar2, wceVar, (i2 >> 3) & 14);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wep(apyVar, apyVar2, o7lVar2, i, (byte) 0);
        }
    }

    public static final void M(apy apyVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-437259626);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(apyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf.u.I(apyVar, null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 0, 1006);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xep(apyVar, i, (byte) 0);
        }
    }

    public static final void N(cpy cpyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1508705181);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf.u.I(dpy.e(R.string.auth_already_have_account_subheader, cpyVar), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 24.0f, 7), new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar, 24624, 0, 1000);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yyc(cpyVar, i, (byte) 6);
        }
    }

    public static final void O(String str, boolean z, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2003828574);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            e78.d(wceVar, phw.r(l7l.b, y29.A));
            vlf.u.I(dpy.f(str), null, null, z ? o29.d : l29.d, uiy.Size100, 0, 1, null, Boolean.TRUE, null, wceVar, 102260736, 0, 678);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zyq(str, z, i);
        }
    }

    public static final void P(zus zusVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        bpy bpyVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1178237234);
        int i2 = i | (wceVar.h(zusVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            e3o e3oVar = e3o.u;
            if (zusVar.equals(xus.a)) {
                bpyVar = new bpy(R.string.rei_status_discount_active_toast);
            } else {
                if (!zusVar.equals(yus.a)) {
                    k530.a();
                    return;
                }
                bpyVar = new bpy(R.string.rei_status_discount_claimed_toast);
            }
            bpy bpyVar2 = bpyVar;
            c39 c39Var = c39.INDEFINITE;
            mx8 mx8Var = mx8.a;
            e3oVar.g(bpyVar2, function0, o41.O(o7lVar), c39Var, bx8.s, null, null, new kwy(y29.G), mwy.b, null, null, false, wceVar, 100666416, 0, 3680);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) zusVar, (Object) function0, (Object) o7lVar, i, (byte) 18);
        }
    }

    public static final void Q(mm2 mm2Var, Function0 function0, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        int i3;
        mm2Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1704516609);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(mm2Var) : wceVar.j(mm2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (mm2Var instanceof lm2) {
                i3 = R.string.auth_already_have_account_google;
            } else {
                if (!(mm2Var instanceof km2)) {
                    k530.a();
                    return;
                }
                i3 = R.string.auth_already_have_account_facebook;
            }
            bpy bpyVar = new bpy(i3);
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new vlx(function1, (byte) 18);
                wceVar.R0(objO0);
            }
            dl5.j((Function0) objO0, new vd9(3), szr.K(-512496744, wceVar, new gqy(bpyVar, mm2Var, function0, b)), wceVar, 432, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) mm2Var, (Object) function0, (Object) function1, i, (byte) 25);
        }
    }

    public static final void R(Double d, String str, String str2, sf9 sf9Var, boolean z, rk5 rk5Var, int i) {
        int i2;
        ja3 ja3Var;
        l7l l7lVar;
        boolean z2;
        boolean z3;
        o29 o29Var;
        ofj ofjVar = ofj.p;
        str.getClass();
        str2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(45816836);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(d) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.f(sf9Var == null ? -1 : sf9Var.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.i(z) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zFitsIn = ((uxu) wceVar.n(b39.e)).fitsIn(uxu.Narrow);
            ja3 ja3Var2 = jy9.m;
            idu iduVarA = hdu.a(al6.b, ja3Var2, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            int i3 = i2;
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
            if (d == null || d.doubleValue() <= 0.0d) {
                ja3Var = ja3Var2;
                l7lVar = l7lVar2;
                z2 = false;
                wceVar.F0(-1012701822);
                wceVar.w(false);
            } else {
                wceVar.F0(-1013460051);
                o7l o7lVarN = phw.n(l7lVar2, yg8.w(wceVar, R.dimen.space_12));
                ex8 ex8Var = ex8.w;
                m8g m8gVar = m8g.ExtraSmall;
                if (z) {
                    mx8 mx8Var = zfx.a;
                    o29Var = o29.d;
                } else {
                    o29Var = null;
                }
                l7lVar = l7lVar2;
                ja3Var = ja3Var2;
                ofjVar.h(ex8Var, null, o7lVarN, m8gVar, o29Var, wceVar, 3126, 0);
                String str3 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{d}, 1));
                int i4 = (i3 >> 9) & SyslogConstants.LOG_ALERT;
                O(str3, z, wceVar, i4);
                O(uq50.d0(wceVar, R.string.list_item_separator_dot), z, wceVar, i4);
                z2 = false;
                wceVar.w(false);
            }
            if (sf9Var == null) {
                wceVar.F0(-1012664902);
                wceVar.w(z2);
                z3 = z2;
            } else {
                wceVar.F0(-1012664901);
                zfx.b.getClass();
                e78.d(wceVar, phw.r(l7lVar, y29.A));
                z3 = z2;
                ofjVar.o(sf9Var.getIconSource(), null, new tf20(ja3Var), m8g.ExtraSmall, sf9Var.getIconTint(), wceVar, 3120, 0);
                wceVar.w(z3);
            }
            int i5 = (i3 >> 9) & SyslogConstants.LOG_ALERT;
            O(str2, z, wceVar, ((i3 >> 6) & 14) | i5);
            if (zFitsIn) {
                wceVar.F0(-1011859614);
                wceVar.w(z3);
            } else {
                wceVar.F0(-1012153680);
                O(uq50.d0(wceVar, R.string.list_item_separator_dot), z, wceVar, i5);
                O(str, z, wceVar, ((i3 >> 3) & 14) | i5);
                wceVar.w(z3);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5(d, str, str2, sf9Var, z, i);
        }
    }

    public static final void S(String str, Double d, String str2, String str3, sf9 sf9Var, o7l o7lVar, boolean z, rk5 rk5Var, int i) {
        d6e.y(str, str2, str3);
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1855468670);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(d) ? 32 : 16) | (wceVar.h(str2) ? 256 : 128) | (wceVar.h(str3) ? 2048 : 1024) | (wceVar.f(sf9Var == null ? -1 : sf9Var.ordinal()) ? 16384 : 8192) | (wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.i(z) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | 12582912;
        if (wceVar.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 48);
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
            T(str, wceVar, i2 & 14);
            wceVar.F0(-693766728);
            wceVar.w(false);
            wceVar.F0(947453440);
            jwo.t(l7l.b, 4.0f, wceVar, false);
            R(d, str2, str3, sf9Var, z, wceVar, ((i2 >> 3) & 8190) | ((i2 >> 6) & 57344));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2((Object) str, (Serializable) d, (Object) str2, (Object) str3, (Object) sf9Var, (Object) o7lVar, z, i, (byte) 10);
        }
    }

    public static final void T(String str, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-655083138);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            vlf.u.J(dpy.f(str), null, null, null, viy.Size200, 2, 2, null, Boolean.TRUE, null, wceVar, 102457344, 654);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z94(str, i, (byte) 5);
        }
    }

    public static final void U(ta00 ta00Var, boolean z, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        wce wceVar;
        ia00 ia00Var;
        gh5 gh5VarK;
        ta00Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-841700543);
        int i2 = i | (wceVar2.f(ta00Var.ordinal()) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192);
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = ka00.a[ta00Var.ordinal()];
            if (i3 == 1) {
                mx8 mx8Var = mx8.a;
                ax8 ax8Var = ax8.A;
                mx8 mx8Var2 = zfx.a;
                ia00Var = new ia00(R.string.spotty_service_dialog_title, R.string.spotty_service_dialog_body, R.string.spotty_service_dialog_download_cta, R.string.spotty_service_dialog_icon_content_description, ax8Var, w29.d, v29.d);
            } else if (i3 == 2) {
                mx8 mx8Var3 = mx8.a;
                fx8 fx8Var = fx8.D;
                mx8 mx8Var4 = zfx.a;
                ia00Var = new ia00(R.string.trail_info_dialog_turns_title, R.string.trail_info_dialog_turns_body, R.string.trail_info_dialog_wrong_turn_alerts_cta, R.string.trail_info_dialog_turns_icon_content_description, fx8Var, zz8.d, yx8.d);
            } else if (i3 == 3) {
                mx8 mx8Var5 = mx8.a;
                ix8 ix8Var = ix8.h;
                mx8 mx8Var6 = zfx.a;
                ia00Var = new ia00(R.string.trail_info_dialog_rain_title, R.string.trail_info_dialog_forecast_body, R.string.trail_info_dialog_check_conditions_cta, R.string.trail_info_dialog_rain_icon_content_description, ix8Var, zy8.d, xy8.d);
            } else {
                if (i3 != 4) {
                    k530.a();
                    return;
                }
                mx8 mx8Var7 = mx8.a;
                ix8 ix8Var2 = ix8.i;
                mx8 mx8Var8 = zfx.a;
                ia00Var = new ia00(R.string.trail_info_dialog_snow_title, R.string.trail_info_dialog_forecast_body, R.string.trail_info_dialog_check_conditions_cta, R.string.trail_info_dialog_snow_icon_content_description, ix8Var2, zy8.d, xy8.d);
            }
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(ia00Var.a);
            bpy bpyVar2 = new bpy(ia00Var.b);
            gh5 gh5VarK2 = szr.K(-1847628576, wceVar2, new ja00(ia00Var));
            gh5 gh5VarK3 = szr.K(-1593239169, wceVar2, new kjy(ia00Var, function0, (byte) 10));
            gh5 gh5VarK4 = szr.K(-1338849762, wceVar2, new cq5(z, function1, (byte) 9));
            if (z) {
                wceVar2.F0(-1080180078);
                gh5VarK = szr.K(2048029954, wceVar2, new fgp(function2, (byte) 26));
                wceVar2.w(false);
            } else {
                wceVar2.F0(-1079851323);
                wceVar2.w(false);
                gh5VarK = null;
            }
            wceVar = wceVar2;
            ss4Var.e(bpyVar, null, bpyVar2, gh5VarK2, gh5VarK3, gh5VarK4, gh5VarK, null, null, null, wceVar, 224256, 0, 898);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) ta00Var, z, function0, (Object) function1, (Object) function2, i, (byte) 20);
        }
    }

    public static final void V(ia00 ia00Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(923638460);
        int i2 = (wceVar.h(ia00Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarN = yg8.n(phw.n(l7l.b, 48.0f), ia00Var.g.a(wceVar, 0).a, pwt.a);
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
            ofj.p.o(ia00Var.e, uq50.d0(wceVar, ia00Var.d), null, m8g.Medium, ia00Var.f, wceVar, 3072, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja00(ia00Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    public static final void W(int i, rk5 rk5Var, o7l o7lVar, String str) {
        cpy bpyVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1119290452);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            vlf vlfVar = vlf.u;
            if (str == null) {
                bpyVar = new bpy(R.string.trip_assistant_input_greeting_generic);
            } else {
                String str2 = !StringsKt.T(str) ? str : null;
                if (str2 != null) {
                    bpyVar = dpy.e(R.string.trip_assistant_input_greeting, new apy(str2));
                } else {
                    bpyVar = new bpy(R.string.trip_assistant_input_greeting_generic);
                }
            }
            riy riyVar = riy.Size400;
            mx8 mx8Var = zfx.a;
            vlfVar.y(bpyVar, null, new uhy(3), b09.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            vlfVar.y(new bpy(R.string.trip_assistant_input_greeting_subtitle), null, new uhy(3), l29.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(str, o7lVar, i, (byte) 10);
        }
    }

    public static final void X(Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1485209491);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            chg.y.C(new apy("UI Sandbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-1767478410, wceVar, new zt1(function1, (byte) 10)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dr(function1, i, (byte) 6);
        }
    }

    public static final List Y(List list) {
        vie vieVarI0;
        vie vieVarI1;
        vie vieVarI2;
        list.getClass();
        if (list.isEmpty()) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        double[] dArr = (double[]) w52.x(((cci) CollectionsKt.U(list)).a.a);
        if (dArr != null && (vieVarI2 = x2j.i0(dArr)) != null) {
            arrayList.add(new a1u(vieVarI2));
        }
        int size = list.size() - 1;
        for (int i = 0; i < size; i++) {
            double[] dArr2 = (double[]) w52.K(((cci) list.get(i)).a.a);
            if (dArr2 != null && (vieVarI1 = x2j.i0(dArr2)) != null) {
                arrayList.add(new w0u(vieVarI1));
            }
        }
        double[] dArr3 = (double[]) w52.K(((cci) CollectionsKt.d0(list)).a.a);
        if (dArr3 != null && (vieVarI0 = x2j.i0(dArr3)) != null) {
            arrayList.add(new y0u(vieVarI0));
        }
        return arrayList;
    }

    public static void Z(z930 z930Var, anv anvVar, cj9 cj9Var, aur aurVar) {
        int iAddAndGet = 1;
        while (true) {
            boolean z = aurVar.o;
            Object objPoll = z930Var.poll();
            boolean z2 = objPoll == null;
            if (!aurVar.n) {
                if (z && z2) {
                    anvVar.a();
                    break;
                }
                if (z2) {
                    iAddAndGet = aurVar.j.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    long j = aurVar.k.get();
                    if (j == 0) {
                        z930Var.clear();
                        if (cj9Var != null) {
                            cj9Var.dispose();
                        }
                        anvVar.onError(new MissingBackpressureException("Could not emit value due to lack of requests."));
                        return;
                    }
                    aurVar.V(anvVar, objPoll);
                    if (j != Long.MAX_VALUE) {
                        aurVar.k.addAndGet(-1L);
                    }
                }
            } else {
                z930Var.clear();
                break;
            }
        }
        if (cj9Var != null) {
            cj9Var.dispose();
        }
    }

    public static final void a(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1490511714);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarC = androidx.compose.foundation.b.c(phw.e(l7lVar, 1.0f), false, null, null, function0, 15);
            float f = y29.D;
            o7l o7lVarH0 = ut3.H0(o7lVarC, 0.0f, f, 1);
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(gx8.l, uq50.d0(wceVar, R.string.accessibility_custom_route_add_segment), ut3.F0(yg8.n(hzg.i(l7lVar, pwt.a), wy8.d.d(wceVar), bb20.k), y29.C), m8g.Small, null, wceVar, 3072, 16);
            vlf.u.I(new bpy(R.string.custom_route_add_segment), null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, (byte) 19);
        }
    }

    public static final HashSet a0(Iterable iterable) {
        iterable.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setF = ((kuk) it.next()).f();
            if (setF == null) {
                return null;
            }
            oz4.w(hashSet, setF);
        }
        return hashSet;
    }

    public static final void b(Function0 function0, rk5 rk5Var, int i) {
        Function0 function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-885805511);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            function1 = function0;
            ss4.i.k(new bpy(R.string.manage_subscription_general_error_dialog_title), new tb60(new bpy(R.string.manage_subscription_general_error_dialog_cta), function0), null, new bpy(R.string.manage_subscription_general_error_dialog_description), null, function1, null, null, wceVar, 196608, 212);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function1, i, (byte) 14);
        }
    }

    public static final ArrayList b0(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            if (!list.isEmpty()) {
                b1u b1uVar = (b1u) CollectionsKt.f0(arrayList2);
                b1u b1uVar2 = (b1u) CollectionsKt.U(list);
                if ((b1uVar instanceof y0u) && (b1uVar2 instanceof a1u)) {
                    vie vieVar = ((y0u) b1uVar).a;
                    if (Intrinsics.f(vieVar, ((a1u) b1uVar2).a)) {
                        arrayList2.set(arrayList2.size() - 1, new z0u(vieVar));
                        arrayList2.addAll(CollectionsKt.Q(1, list));
                    }
                }
                arrayList2.addAll(list);
            }
        }
        return arrayList2;
    }

    public static final void c(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1613697729);
        int i2 = i | (wceVar.j(function0) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ss4.i.a(new bpy(R.string.manage_subscription_ineligible_dialog_title), new tb60(new bpy(R.string.manage_subscription_ineligible_dialog_cta), function0), new tb60(new bpy(R.string.manage_subscription_ineligible_dialog_close), function1), null, null, new bpy(R.string.manage_subscription_ineligible_dialog_description), null, function1, null, null, wceVar, 12582912, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function1, i, (byte) 7);
        }
    }

    public static Intent c0(Context context, long j, mb20 mb20Var, String str) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) UserStatsV2Activity.class);
        Bundle bundle = new Bundle();
        bundle.putLong("USER_REMOTE_ID", j);
        bundle.putString("USER_UUID", mb20Var != null ? mb20Var.toString() : null);
        bundle.putString("DEEP_LINK_ACHIEVEMENT", str);
        intent.putExtras(bundle);
        return intent;
    }

    public static final void d(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(348842652);
        int i2 = i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ss4.i.a(new bpy(R.string.rei_status_go_to_web_dialog_title), new tb60(new bpy(R.string.continue_cta), function1), new tb60(new bpy(R.string.maybe_later_cta), function0), null, null, new bpy(R.string.rei_status_go_to_web_dialog_description), null, function0, null, null, wceVar, 12582912, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function1, i, (byte) 8);
        }
    }

    public static final int d0(ikq ikqVar) {
        switch (vjq.a[ikqVar.ordinal()]) {
            case 1:
                return R.string.plus_ed_header_3d_maps;
            case 2:
                return R.string.plus_ed_header_trail_flyovers;
            case 3:
                return R.string.plus_ed_header_download_maps;
            case 4:
                return R.string.plus_ed_header_wrong_turns;
            case 5:
                return R.string.plus_ed_header_search;
            case 6:
                return R.string.plus_ed_header_plan;
            case 7:
                return R.string.plus_ed_header_navigate;
            case 8:
                return R.string.plus_ed_header_community;
            default:
                k530.a();
                return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:39:0x0100  */
    public static final void e(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        Function0 function1;
        wce wceVar;
        o7l o7lVar2;
        l7l l7lVar;
        o7l o7lVar3;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1437335464);
        int i2 = (wceVar2.j(function0) ? 4 : 2) | i | 48;
        byte b = 0;
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            String strD0 = uq50.d0(wceVar2, R.string.accessibility_custom_route_segment_reconnect);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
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
            jy9 jy9Var = jy9.t;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.C(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, 0.0f, wceVar2, 0, 6);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.s;
            m8g m8gVar = m8g.Small;
            c29 c29Var = c29.d;
            if (function0 != null) {
                o7l o7lVarC = androidx.compose.foundation.b.c(l7lVar2, false, strD0, null, function0, 13);
                l7lVar = l7lVar2;
                if (o7lVarC != null) {
                    o7lVar3 = o7lVarC;
                }
                function1 = function0;
                ofjVar.o(fx8Var, strD0, o7lVar3, m8gVar, c29Var, wceVar2, 3072, 0);
                wceVar = wceVar2;
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                jy9Var.C(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, 0.0f, wceVar, 0, 6);
                wceVar.w(true);
                o7lVar2 = l7lVar;
            } else {
                l7lVar = l7lVar2;
            }
            o7lVar3 = l7lVar;
            function1 = function0;
            ofjVar.o(fx8Var, strD0, o7lVar3, m8gVar, c29Var, wceVar2, 3072, 0);
            wceVar = wceVar2;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.C(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, 0.0f, wceVar, 0, 6);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            function1 = function0;
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(function1, o7lVar2, i, b);
        }
    }

    public static final boolean e0(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-231346403);
        if (wceVar.t0(i & 1, i != 0)) {
            vlf.u.y(new bpy(R.string.auth_already_have_account_header), null, new uhy(3), null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 20);
        }
    }

    public static final int f0(Object obj) {
        return System.identityHashCode(obj);
    }

    public static final void g(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1111328874);
        int i2 = i | (wceVar.j(function0) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ss4.i.a(new bpy(R.string.manage_subscription_cross_platform_title_ios), new tb60(new bpy(R.string.manage_subscription_cross_platform_cta), function0), new tb60(new bpy(R.string.manage_subscription_cross_platform_dismiss), function1), null, null, new bpy(R.string.manage_subscription_cross_platform_description_ios), null, function1, null, null, wceVar, 12582912, 0, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function1, i, (byte) 9);
        }
    }

    public static cpy g0(String str, String str2) {
        boolean z = str.length() > 0;
        boolean z2 = str2.length() > 0;
        if (z2 && z) {
            return dpy.e(R.string.address_city_region, new apy(str), new apy(str2));
        }
        if (z2) {
            return dpy.e(R.string.address_region, new apy(str2));
        }
        return z ? dpy.e(R.string.address_city, new apy(str)) : new bpy(R.string.empty);
    }

    public static final void h(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        o7l o7lVar2;
        uhl uhlVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1951570400);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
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
            fx8 fx8Var = fx8.s;
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar, R.string.accessibility_custom_route_segment_disconnect_options);
            String strD1 = uq50.d0(wceVar, R.string.overflow_menu_button_on_click_label);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new kmt(uhlVar2, (byte) 6);
                wceVar.R0(objO1);
            }
            o7lVar2 = l7lVar;
            vlfVar.x(fx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) objO1, wceVar, 100859904, 216);
            boolean zBooleanValue = ((Boolean) uhlVar2.getValue()).booleanValue();
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                uhlVar = uhlVar2;
                objO2 = new kmt(uhlVar, (byte) 7);
                wceVar.R0(objO2);
            } else {
                uhlVar = uhlVar2;
            }
            k71.a(zBooleanValue, (Function0) objO2, yg8.n(o7lVar2, py8.d.d(wceVar), bb20.k), 0L, null, null, szr.K(1811503623, wceVar, new xun(function0, uhlVar, (byte) 22)), wceVar, 1572912, 56);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i, (byte) 23);
        }
    }

    public static final boolean h0(String str) {
        return !(str == null || str.length() == 0);
    }

    public static final void i(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1749032466);
        int i2 = i | 6 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(o7lVar2, 1.0f);
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar, 48);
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
            jy9 jy9Var = jy9.t;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.C(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, 0.0f, wceVar, 0, 6);
            if (function0 != null) {
                wceVar.F0(1903640114);
                h((i2 >> 3) & 14, wceVar, null, function0);
                wceVar.w(false);
            } else {
                wceVar.F0(1903740833);
                ofj ofjVar = ofj.p;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ofjVar.o(fx8.s, uq50.d0(wceVar, R.string.accessibility_custom_route_segment_linked_to_next), null, m8g.Small, null, wceVar, 3072, 20);
                wceVar = wceVar;
                wceVar.w(false);
            }
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.C(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, 0.0f, wceVar, 0, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(o7lVar2, function0, i);
        }
    }

    public static final void i0(lvw lvwVar, int i, int i2, int i3, boolean z) {
        lvwVar.getClass();
        tfj.i(lvwVar.d, pck.a, d6e.q(d6e.s(i, i3, "Processed map sync changes: ", " deleted, ", "/"), " retrieved", i2), null, 12);
        lvwVar.g(Integer.valueOf(i), "map_maps_deleted");
        lvwVar.g(Integer.valueOf(i2), "map_maps_to_retrieve");
        lvwVar.g(Integer.valueOf(i3), "map_maps_retrieved");
        lvwVar.g(Boolean.valueOf(z), "map_advanced_timestamp");
    }

    public static final void j(zel zelVar, boolean z, boolean z2, Function1 function1, rk5 rk5Var, int i) {
        zelVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1353504383);
        byte b = 2;
        int i2 = (wceVar.h(zelVar) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16) | (wceVar.i(z2) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z3 = zelVar.c && !z;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zI = wceVar.i(z3) | ((i2 & 7168) == 2048);
            Object objO0 = wceVar.o0();
            if (zI || objO0 == qk5.a) {
                objO0 = new neb(function1, z3, null, b);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO0);
            if (z3 && z2) {
                wceVar.F0(1096747937);
                f9j.d(zelVar.a, "navigator-segment-polylines", false, null, null, wceVar, 432, 24);
                scj.c(zelVar.a, wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1096995875);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rnf(zelVar, z, z2, function1, i, (byte) 1);
        }
    }

    public static final void j0(lvw lvwVar, Throwable th) {
        th.getClass();
        tfj.k(lvwVar.d, pck.a, "Error in sync", th, null, null, 24);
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
    public static final void k(cqn cqnVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        l7l l7lVar;
        boolean z;
        float f;
        l29 l29Var;
        float f2;
        boolean z2;
        boolean z3;
        jy9 jy9Var = jy9.r;
        cqnVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1463812826);
        int i2 = i | (wceVar.h(cqnVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar).g, wceVar);
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            long jD = py8Var.d(wceVar);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(o7lVar, jD, pwt.b(y29.n));
            float f3 = y29.G;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarN, f3, 0.0f, 2), 0.0f, f3, 0.0f, gogVarJ.a() + f3, 5);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            yjf yjfVarE = cqnVar.e();
            boolean zF = Intrinsics.f(yjfVarE, xjf.a);
            l7l l7lVar2 = l7l.b;
            if (zF) {
                wceVar.F0(-255586788);
                float f4 = y29.H;
                e78.d(wceVar, phw.g(l7lVar2, f4));
                baj.l(wceVar, 0);
                jwo.t(l7lVar2, f4, wceVar, false);
                l7lVar = l7lVar2;
                z = false;
                f = f3;
            } else if (yjfVarE instanceof vjf) {
                jwo.q(wceVar, -255374469, l7lVar2, f3, wceVar);
                l7lVar = l7lVar2;
                z = false;
                ofj.p.o(new w8g(R.drawable.ic_denali_service_offline), "", null, m8g.Large, l29.d, wceVar, 3120, 4);
                wceVar = wceVar;
                jwo.t(l7lVar, f3, wceVar, false);
                f = f3;
            } else {
                l7lVar = l7lVar2;
                z = false;
                f = f3;
                if (!(yjfVarE instanceof wjf)) {
                    throw yjx.p(wceVar, 1238681036, false);
                }
                jwo.q(wceVar, -254900014, l7lVar, f, wceVar);
                File file = ((wjf) yjfVarE).a;
                yh6 yh6Var = ofj.g;
                o7l o7lVarN2 = phw.n(l7lVar, y29.J);
                long jD2 = py8Var.d(wceVar);
                float f5 = y29.l;
                p45.c(file, null, hzg.i(isg.X(uq50.m(o7lVarN2, 1.5f, jD2, pwt.b(f5)), 8.0f, pwt.b(f5), false, 28), pwt.b(f5)), null, yh6Var, wceVar, 1572912, 4024);
                wceVar = wceVar;
                jwo.t(l7lVar, f, wceVar, false);
            }
            i1r i1rVarC = cqnVar.c();
            if (i1rVarC == null) {
                wceVar.F0(-253995001);
                wceVar.w(z);
            } else {
                wceVar.F0(-253995000);
                i1r.Companion.getClass();
                h1r.a(i1rVarC).e(k1r.Medium, wceVar, 6);
                e78.d(wceVar, phw.g(l7lVar, y29.C));
                Unit unit = Unit.a;
                wceVar.w(z);
            }
            vlf vlfVar = vlf.u;
            bpy title = cqnVar.getTitle();
            riy riyVar = riy.Size400;
            wce wceVar2 = wceVar;
            l29 l29Var2 = l29.d;
            float f6 = f;
            l7l l7lVar3 = l7lVar;
            vlfVar.y(title, null, new uhy(3), l29Var2, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 994);
            float f7 = y29.E;
            e78.d(wceVar2, phw.g(l7lVar3, f7));
            bpy bpyVarA = cqnVar.a();
            uiy uiyVar = uiy.Size200;
            float f8 = y29.D;
            vlfVar.I(bpyVarA, ut3.H0(l7lVar3, f8, 0.0f, 2), new uhy(3), l29Var2, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 992);
            wce wceVar3 = wceVar2;
            e78.d(wceVar3, phw.g(l7lVar3, f6));
            cpy description = cqnVar.getDescription();
            if (description == null) {
                wceVar3.F0(-253086205);
                wceVar3.w(false);
                l29Var = l29Var2;
            } else {
                wceVar3.F0(-253086204);
                jy9.t.D(null, null, 0.0f, wceVar3, 0, 7);
                e78.d(wceVar3, phw.g(l7lVar3, f6));
                l29Var = l29Var2;
                vlfVar.I(description, ut3.H0(l7lVar3, f8, 0.0f, 2), new uhy(3), o29.d, uiy.Size100, 0, 0, null, null, null, wceVar3, 24576, 0, 992);
                wceVar3 = wceVar3;
                e78.d(wceVar3, phw.g(l7lVar3, f6));
                Unit unit2 = Unit.a;
                wceVar3.w(false);
            }
            e78.d(wceVar3, phw.g(l7lVar3, f7));
            if (cqnVar.b().e) {
                wceVar3.F0(-252406436);
                wce wceVar4 = wceVar3;
                f2 = 1.0f;
                jy9Var.t(cqnVar.b().a, cqnVar.b().b, function0, phw.e(l7lVar3, 1.0f), null, false, cqnVar.b().d, null, cqnVar.b().c, 0, 0, wceVar4, ((i2 << 3) & 896) | 3072, 0, 3760);
                wceVar = wceVar4;
                z2 = false;
                wceVar.w(false);
            } else {
                f2 = 1.0f;
                wceVar3.F0(-252014565);
                wce wceVar5 = wceVar3;
                jy9Var.E(cqnVar.b().a, cqnVar.b().b, function0, phw.e(l7lVar3, 1.0f), null, false, cqnVar.b().d, null, cqnVar.b().c, 0, 0, wceVar5, ((i2 << 3) & 896) | 3072, 3760);
                wceVar = wceVar5;
                z2 = false;
                wceVar.w(false);
            }
            o7v o7vVarD = cqnVar.d();
            if (o7vVarD == null) {
                wceVar.F0(-251597213);
                wceVar.w(z2);
            } else {
                jwo.q(wceVar, -251597212, l7lVar3, f7, wceVar);
                if (o7vVarD.c) {
                    wceVar.F0(289847835);
                    bpy bpyVar = o7vVarD.a;
                    o7l o7lVarE = phw.e(l7lVar3, f2);
                    d29 d29Var = d29.d;
                    c29 c29Var = c29.d;
                    zp3 zp3Var = new zp3(d29Var, c29Var);
                    float f9 = bq3.a;
                    wce wceVar6 = wceVar;
                    jy9Var.v(bpyVar, o7vVarD.b, function1, zp3Var, bq3.a(d19.d.d(wceVar), l29Var.d(wceVar), ey8.d.d(wceVar), c29Var.d(wceVar), wceVar6, 0), xp3.MEDIUM, true, o7lVarE, null, false, null, null, 0, 0, wceVar6, (i2 & 896) | 14352384, 0, 32512);
                    wceVar = wceVar6;
                    z3 = false;
                    wceVar.w(false);
                } else {
                    wceVar.F0(290871920);
                    wce wceVar7 = wceVar;
                    jy9Var.B(o7vVarD.a, o7vVarD.b, function1, phw.e(l7lVar3, f2), null, false, false, null, 0, 0, wceVar7, (i2 & 896) | 3072, 4080);
                    wceVar = wceVar7;
                    z3 = false;
                    wceVar.w(false);
                }
                Unit unit3 = Unit.a;
                wceVar.w(z3);
            }
            jwo.t(l7lVar3, f6, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) cqnVar, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 28);
        }
    }

    public static int k0(int i, byte[] bArr) {
        int i2 = ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        e610 e610Var = f610.c;
        return i2;
    }

    public static final void l(bpy bpyVar, qf1 qf1Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-318211133);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.h(qf1Var) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ia3 ia3Var = jy9.p;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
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
            vlf vlfVar = vlf.u;
            vlfVar.t(p9q.T(qf1Var, riy.Size500, wceVar, ((i2 >> 3) & 14) | 48), viy.Size100, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32764);
            uiy uiyVar = uiy.Size50;
            mx8 mx8Var = zfx.a;
            wceVar = wceVar;
            vlfVar.I(bpyVar, null, null, l29.d, uiyVar, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(bpyVar, qf1Var, i, (byte) 0);
        }
    }

    public static final t6w l0(tcq tcqVar, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = new t6w(tcqVar);
            wceVar.R0(objO0);
        }
        t6w t6wVar = (t6w) objO0;
        t6wVar.getClass();
        ((nqw) t6wVar.a).setValue(tcqVar);
        return t6wVar;
    }

    public static final void m(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-148030319);
        int i3 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            if (i4 != 0) {
                o7lVar = l7lVar;
            }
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
            wceVar.F0(991782863);
            int i5 = 0;
            for (Object obj : tfgVar.b) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    iz4.p();
                    throw null;
                }
                ryk rykVar = (ryk) obj;
                l(rykVar.a, rykVar.b, wceVar, 0);
                if (i5 != tfgVar.size() - 1) {
                    wceVar.F0(-1101796092);
                    e78.d(wceVar, phw.n(l7lVar, 12.0f));
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1101727861);
                    wceVar.w(false);
                }
                i5 = i6;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i32((byte) 3, i, i2, (Object) tfgVar, (Object) o7lVar2);
        }
    }

    public static int m0(int i, int i2) {
        e610 e610Var = f610.c;
        return Integer.rotateLeft(i + (i2 * (-2048144777)), 13) * (-1640531535);
    }

    public static final void n(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        o7l o7lVar2;
        int i3;
        o7l o7lVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(440573963);
        int i4 = i2 & 1;
        byte b = 2;
        if (i4 != 0) {
            i3 = i | 6;
            o7lVar2 = o7lVar;
        } else if ((i & 6) == 0) {
            o7lVar2 = o7lVar;
            i3 = (wceVar.h(o7lVar2) ? 4 : 2) | i;
        } else {
            o7lVar2 = o7lVar;
            i3 = i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar4 = i4 != 0 ? l7lVar : o7lVar2;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar4);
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
            bx9 bx9Var = biw.a;
            o7l o7lVar5 = o7lVar4;
            jy9 jy9Var = jy9.G;
            zfx.b.getClass();
            o7lVar3 = o7lVar5;
            jy9Var.F(phw.o(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.D, 7), 88.0f, 22.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.o(l7lVar, 48.0f, 12.0f), 0.0f, false, wceVar, 6, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i07(b, i, i2, o7lVar3);
        }
    }

    public static void n0(Activity activity) {
        View viewX;
        int iHashCode = activity.hashCode();
        HashMap map = ql20.e;
        HashMap map2 = null;
        if (!qp6.a.contains(ql20.class)) {
            try {
                map2 = ql20.e;
            } catch (Throwable th) {
                qp6.a(ql20.class, th);
            }
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        Object ql20Var = map2.get(numValueOf);
        if (ql20Var == null) {
            ql20Var = new ql20(activity);
            map2.put(numValueOf, ql20Var);
        }
        ql20 ql20Var2 = (ql20) ql20Var;
        Set set = qp6.a;
        if (set.contains(ql20.class)) {
            return;
        }
        try {
            if (set.contains(ql20Var2)) {
                return;
            }
            try {
                if (!ql20Var2.d.getAndSet(true) && (viewX = ln1.X((Activity) ql20Var2.b.get())) != null) {
                    ViewTreeObserver viewTreeObserver = viewX.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalLayoutListener(ql20Var2);
                        ql20Var2.a();
                        return;
                    }
                    return;
                    qp6.a(ql20.class, th);
                }
            } catch (Throwable th2) {
                qp6.a(ql20Var2, th2);
            }
        } catch (Throwable th3) {
            qp6.a(ql20.class, th3);
        }
    }

    public static final void o(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-46210385);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i | 48;
        byte b = 0;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            byte b3 = 25;
            c5q.g(ut3.I0(phw.e(l7lVar, 1.0f), 24.0f, 32.0f, 48.0f, 32.0f), new j42(48.0f, true, new b31(b3)), new j42(24.0f, true, new b31(b3)), null, 2, 0, szr.K(1638991722, wceVar, new gf8(tfgVar, b2)), wceVar, 1597872, 40);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vep(tfgVar, o7lVar, i, b);
        }
    }

    public static void o0(Activity activity) {
        View viewX;
        int iHashCode = activity.hashCode();
        HashMap map = ql20.e;
        HashMap map2 = null;
        if (!qp6.a.contains(ql20.class)) {
            try {
                map2 = ql20.e;
            } catch (Throwable th) {
                qp6.a(ql20.class, th);
            }
        }
        ql20 ql20Var = (ql20) map2.remove(Integer.valueOf(iHashCode));
        if (ql20Var == null) {
            return;
        }
        Set set = qp6.a;
        if (set.contains(ql20.class)) {
            return;
        }
        try {
            if (!set.contains(ql20Var)) {
                try {
                    if (ql20Var.d.getAndSet(false) && (viewX = ln1.X((Activity) ql20Var.b.get())) != null) {
                        ViewTreeObserver viewTreeObserver = viewX.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.removeOnGlobalLayoutListener(ql20Var);
                        }
                    }
                } catch (Throwable th2) {
                    qp6.a(ql20Var, th2);
                }
            }
        } catch (Throwable th3) {
            qp6.a(ql20.class, th3);
        }
    }

    public static final void p(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1311062488);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = l7l.b;
            o7l o7lVarJ0 = ut3.J0(o7lVar2, 0.0f, 32.0f, 0.0f, 32.0f, 5);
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
            n(6, 0, wceVar, ut3.J0(o7lVar2, 0.0f, 0.0f, 48.0f, 0.0f, 11));
            n(0, 1, wceVar, null);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, HttpConstants.CR);
        }
    }

    public static final ArrayList p0(Collection collection) {
        collection.getClass();
        return collection instanceof ArrayList ? (ArrayList) collection : new ArrayList(collection);
    }

    public static final void q(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1605027330);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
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
            vlf vlfVar = vlf.u;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bpy bpyVar = new bpy(R.string.permit_information_trip_dates);
            viy viyVar = viy.Size200;
            vlfVar.J(bpyVar, uvhVar, null, null, viyVar, 0, 0, null, null, null, wceVar, 24576, 1004);
            if (2.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            vlfVar.J(new bpy(R.string.permit_information_lottery_window), new uvh(2.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 2.0f, true), null, null, viyVar, 0, 0, null, null, null, wceVar, 24576, 1004);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 18);
        }
    }

    public static String q0(String str) {
        return d6e.B("Name(value=", str, ")");
    }

    public static final void r(kzp kzpVar, gyp gypVar, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        long jD;
        kzp kzpVar2 = kzpVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(930804412);
        int i2 = i | (wceVar.h(kzpVar2) ? 4 : 2) | (wceVar.h(gypVar) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarI = hzg.i(o7lVarE, pwt.b(y29.B));
            if (z) {
                wceVar.F0(-254728194);
                jD = ry8.d.d(wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-254660924);
                wceVar.w(false);
                jD = vz4.i;
            }
            o7l o7lVarN = yg8.n(o7lVarI, jD, bb20.k);
            float f = y29.C;
            o7l o7lVarG0 = ut3.G0(o7lVarN, f, y29.A);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            vlf vlfVar = vlf.u;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            LocalDate localDate = kzpVar2.a;
            ZonedDateTime zonedDateTime = kzpVar2.b;
            o7lVar = l7lVar;
            String str = localDate.format(gypVar.c);
            apy apyVarG = yjx.g(str, str);
            uiy uiyVar = uiy.Size200;
            vlfVar.I(apyVarG, uvhVar, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1004);
            if (2.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar2 = new uvh(2.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 2.0f, true);
            idu iduVarA2 = hdu.a(new j42(f, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVar2);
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
            String str2 = zonedDateTime.format(gypVar.c);
            vlfVar.I(yjx.g(str2, str2), null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            vlfVar.I(new apy("|"), null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            kzpVar2 = kzpVar;
            String str3 = zonedDateTime.format(kzpVar2.c ? gypVar.e : gypVar.d);
            vlfVar.I(yjx.g(str3, str3), null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) kzpVar2, (Object) gypVar, z, (Object) o7lVar2, i, (byte) 25);
        }
    }

    public static String r0(int i) {
        if (i == 0) {
            return "THROTTLE_BACKGROUND";
        }
        if (i == 1) {
            return "THROTTLE_ALWAYS";
        }
        if (i == 2) {
            return "THROTTLE_NEVER";
        }
        qfu.e();
        return null;
    }

    public static final void s(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        tfg tfgVar2;
        byte b;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(718395200);
        int i2 = ((i & 6) == 0 ? i | (wceVar.h(tfgVar) ? 4 : 2) : i) | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            byte b2 = 25;
            j42 j42Var = new j42(y29.E, true, new b31(b2));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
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
            vlf.u.y(new bpy(R.string.permit_information_lottery_schedule), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            gyp gypVarC0 = c8j.c0(wceVar);
            x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31(b2)), ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7lVar2 = l7lVar;
            o7l o7lVarF2 = e78.F(wceVar, o7lVar2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            q(null, wceVar, 0);
            wceVar.F0(1288498883);
            tfgVar2 = tfgVar;
            int i3 = 0;
            for (Object obj : tfgVar2.b) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                r((kzp) obj, gypVarC0, i3 % 2 == 0, null, wceVar, 0);
                i3 = i4;
            }
            b = 0;
            jwo.r(wceVar, false, true, true);
        } else {
            tfgVar2 = tfgVar;
            b = 0;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jzp(tfgVar2, o7lVar2, i, b);
        }
    }

    public static final void t(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1407162866);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i | 48;
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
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
            jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
            s(tfgVar, null, wceVar, i2 & 14);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vep(tfgVar, o7lVar, i, b);
        }
    }

    public static final void u(t7k t7kVar, String str, rk5 rk5Var, int i) {
        int i2;
        t7kVar.getClass();
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1567021423);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(t7kVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(str) ? 32 : 16;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            String strB = t7kVar.b();
            wxr wxrVar = (wxr) al6.L0(new Object[]{strB}, wxr.B, new ya20("overlay.precipitation", new nln(u.k("https://", str, "/wmts/weather/", strB, "/precipitation/{z}/{x}/{y}.webp"), (byte) 9), 500.0d), wceVar, 0);
            Object objD = d6e.d(-1064542226, -492369756, wceVar);
            if (objD == qk5.a) {
                objD = new mxr();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            mxr mxrVar = (mxr) objD;
            ((nqw) mxrVar.v).setValue(new rl9(0.55d));
            Unit unit = Unit.a;
            egj.y(wxrVar, "overlay.precipitation", mxrVar, wceVar, 56);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yxq(t7kVar, str, i, b);
        }
    }

    public static final void v(Object obj, float f, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1993139929);
        int i2 = (wceVar.j(obj) ? 4 : 2) | i | (wceVar.e(f) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            yh6 yh6Var = ofj.g;
            owt owtVar = pwt.a;
            o7l o7lVarX = isg.X(l7l.b, 8.0f, owtVar, false, 28);
            mx8 mx8Var = zfx.a;
            thj.s(obj, null, phw.n(yg8.n(uq50.m(o7lVarX, 2.0f, py8.d.d(wceVar), owtVar), t09.d.d(wceVar), owtVar), f), ta20.t, null, null, null, null, null, yh6Var, wceVar, (i2 & 14) | 24624, 48, 129000);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bng(f, i, obj);
        }
    }

    public static final void w(ivs ivsVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1219939702);
        int i2 = i | (wceVar.h(ivsVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            float f = y29.G;
            o7l o7lVarZ = o41.Z(ut3.H0(o7lVarD, f, 0.0f, 2));
            mok mokVarC = rj3.c(jy9.g, false);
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
            o7l o7lVarZ2 = o41.Z(ut3.H0(phw.e(l7lVar, 1.0f), f, 0.0f, 2));
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarZ2);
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
            vlfVar.y(ivsVar.getTitle(), null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
            vlfVar.I(ivsVar.getDescription(), null, new uhy(3), null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1002);
            wceVar = wceVar;
            jy9.r.E(ivsVar.a(), ivsVar.a(), function0, null, null, false, false, null, null, 0, 0, wceVar, (i2 << 3) & 896, 4088);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(ivsVar, function0, i, (byte) 6);
        }
    }

    public static final void x(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(492658222);
        byte b = 0;
        if (wceVar.t0(i & 1, i != 0)) {
            o7l o7lVarZ = o41.Z(ut3.H0(phw.d(l7l.b, 1.0f), y29.G, 0.0f, 2));
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hct hctVar = hct.k;
            mx8 mx8Var = zfx.a;
            hctVar.g(0, 2, wceVar, null, l29.d);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lus(i, b);
        }
    }

    public static final void y(int i, rk5 rk5Var, List list, Function0 function0, Function1 function1) {
        int i2;
        boolean z;
        pk5 pk5Var;
        chg chgVar = chg.p;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1656549826);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Unit unit = Unit.a;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z2 = i3 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z2 || objO0 == pk5Var2) {
                objO0 = new hv1((byte) 14, null, function1);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f = y29.G;
            o7l o7lVarZ = o41.Z(ut3.H0(o7lVarE, f, 0.0f, 2));
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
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
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            String strD0 = uq50.d0(wceVar, R.string.button_back_content_description);
            String strD1 = uq50.d0(wceVar, R.string.button_back_on_click_label);
            a8g a8gVar = a8g.SMALL;
            boolean z3 = (i2 & 896) == 256;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var2) {
                objO1 = new zyp(function0, (byte) 16);
                wceVar.R0(objO1);
            }
            pk5 pk5Var3 = pk5Var2;
            vlfVar.r(bx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) objO1, wceVar, 196608, 216);
            e78.d(wceVar, phw.g(l7lVar, 10.0f));
            vlf.u.y(new bpy(R.string.rei_status_screen_title), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            e78.d(wceVar, phw.g(l7lVar, 20.0f));
            wceVar.w(true);
            wceVar.F0(-2033242672);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                gws gwsVar = (gws) it.next();
                if (gwsVar != null) {
                    if (gwsVar instanceof zvs) {
                        wceVar.F0(460432718);
                        zvs zvsVar = (zvs) gwsVar;
                        boolean z4 = i3 == 32;
                        Object objO2 = wceVar.o0();
                        pk5Var = pk5Var3;
                        if (z4 || objO2 == pk5Var) {
                            objO2 = new jrr(function1, (byte) 7);
                            wceVar.R0(objO2);
                        }
                        qej.d(zvsVar, (Function0) objO2, wceVar, 0);
                        wceVar.w(false);
                        Unit unit2 = Unit.a;
                    } else {
                        pk5Var = pk5Var3;
                        z = false;
                        if (gwsVar instanceof wvs) {
                            wceVar.F0(460440077);
                            wvs wvsVar = (wvs) gwsVar;
                            boolean z5 = i3 == 32;
                            Object objO3 = wceVar.o0();
                            if (z5 || objO3 == pk5Var) {
                                objO3 = new dep(function1, (byte) 10);
                                wceVar.R0(objO3);
                            }
                            cvt.a(wvsVar, (Function1) objO3, wceVar, 0);
                            wceVar.w(false);
                            Unit unit3 = Unit.a;
                        } else if (gwsVar instanceof cws) {
                            wceVar.F0(460446690);
                            cws cwsVar = (cws) gwsVar;
                            boolean z6 = i3 == 32;
                            Object objO4 = wceVar.o0();
                            if (z6 || objO4 == pk5Var) {
                                objO4 = new dep(function1, (byte) 11);
                                wceVar.R0(objO4);
                            }
                            chgVar.r(cwsVar, (Function1) objO4, wceVar, 384);
                            wceVar.w(false);
                            Unit unit4 = Unit.a;
                        } else if (gwsVar instanceof bws) {
                            wceVar.F0(460452929);
                            bws bwsVar = (bws) gwsVar;
                            boolean z7 = i3 == 32;
                            Object objO5 = wceVar.o0();
                            if (z7 || objO5 == pk5Var) {
                                objO5 = new dep(function1, (byte) 12);
                                wceVar.R0(objO5);
                            }
                            chgVar.j(bwsVar, (Function1) objO5, wceVar, 384);
                            wceVar.w(false);
                            Unit unit5 = Unit.a;
                        } else if (gwsVar instanceof fws) {
                            wceVar.F0(460459375);
                            fws fwsVar = (fws) gwsVar;
                            boolean z8 = i3 == 32;
                            Object objO6 = wceVar.o0();
                            if (z8 || objO6 == pk5Var) {
                                objO6 = new dep(function1, HttpConstants.CR);
                                wceVar.R0(objO6);
                            }
                            isi.y(fwsVar, (Function1) objO6, wceVar, 0);
                            wceVar.w(false);
                            Unit unit6 = Unit.a;
                        } else if (gwsVar instanceof dws) {
                            wceVar.F0(460466773);
                            isi.x((dws) gwsVar, wceVar, 0);
                            wceVar.w(false);
                            Unit unit7 = Unit.a;
                        }
                    }
                    pk5Var3 = pk5Var;
                } else {
                    z = false;
                }
                throw yjx.p(wceVar, 460431447, z);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) list, (Object) function1, (Object) function0, i, (byte) 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:203:0x03b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r3v1, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void z(final fvs fvsVar, Function0 function0, Function2 function2, Function0 function1, Function1 function3, Function0 function4, rk5 rk5Var, int i) {
        final byte b;
        Context context;
        final ?? r6;
        uhl uhlVar;
        vlf vlfVar = vlf.t;
        ?? r3 = (wce) rk5Var;
        r3.H0(-215003773);
        int i2 = i | (r3.j(fvsVar) ? 4 : 2) | (r3.j(function0) ? 32 : 16) | (r3.j(function2) ? 256 : 128) | (r3.j(function1) ? 2048 : 1024) | (r3.j(function3) ? 16384 : 8192) | (r3.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (r3.t0(i2 & 1, (74899 & i2) != 74898)) {
            uhl uhlVarD0 = ut3.d0(fvsVar.s, r3, 0);
            uhl uhlVarD1 = ut3.d0(fvsVar.r, r3, 0);
            Context context2 = (Context) r3.n(AndroidCompositionLocals_androidKt.b);
            Object objO0 = r3.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlfVar);
                r3.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            Object objO1 = r3.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(null, vlfVar);
                r3.R0(objO1);
            }
            uhl uhlVar3 = (uhl) objO1;
            int i3 = i2 & 14;
            boolean z = i3 == 4 || r3.j(fvsVar);
            Object objO2 = r3.o0();
            if (z || objO2 == pk5Var) {
                b = 0;
                objO2 = new Function1() { // from class: jus
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b2 = b;
                        fvs fvsVar2 = fvsVar;
                        switch (b2) {
                            case 0:
                                qn10 qn10Var = (qn10) obj;
                                qn10Var.getClass();
                                fvsVar2.B6(new nss(qn10Var));
                                break;
                            default:
                                oss ossVar = (oss) obj;
                                ossVar.getClass();
                                fvsVar2.B6(ossVar);
                                break;
                        }
                        return Unit.a;
                    }
                };
                r3.R0(objO2);
            } else {
                b = 0;
            }
            foj fojVarV = q2j.V((Function1) objO2, r3, b);
            eh4 eh4Var = fvsVar.m;
            boolean zJ = ((i2 & 7168) == 2048) | r3.j(context2) | ((i2 & 896) == 256) | r3.j(fojVarV) | ((i2 & 57344) == 16384) | ((i2 & 458752) == 131072);
            Object objO3 = r3.o0();
            if (zJ || objO3 == pk5Var) {
                context = context2;
                r6 = 0;
                uhlVar = uhlVar3;
                objO3 = new mus(context, function2, fojVarV, function1, function3, function4, uhlVar, uhlVar2, (Continuation) null);
                r3.R0(objO3);
            } else {
                context = context2;
                r6 = 0;
                uhlVar = uhlVar3;
            }
            v5g.i(eh4Var, (Function2) objO3, r3, r6);
            ius iusVar = (ius) uhlVar2.getValue();
            final byte b2 = 3;
            if (Intrinsics.f(iusVar, gus.a)) {
                r3.F0(-460117066);
                ?? r5 = (i3 == 4 || r3.j(fvsVar)) ? 1 : r6;
                Object objO4 = r3.o0();
                if (r5 != 0 || objO4 == pk5Var) {
                    final byte b3 = 5;
                    objO4 = new Function0() { // from class: kus
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b3;
                            hss hssVar = hss.a;
                            fvs fvsVar2 = fvsVar;
                            switch (b4) {
                                case 0:
                                    fvsVar2.B6(hssVar);
                                    break;
                                case 1:
                                    fvsVar2.B6(jss.a);
                                    break;
                                case 2:
                                    fvsVar2.B6(kss.a);
                                    break;
                                case 3:
                                    fvsVar2.B6(lss.a);
                                    break;
                                case 4:
                                    fvsVar2.B6(hssVar);
                                    break;
                                default:
                                    fvsVar2.B6(hssVar);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    r3.R0(objO4);
                }
                Function0 function5 = (Function0) objO4;
                Object objO5 = r3.o0();
                if (objO5 == pk5Var) {
                    objO5 = new vyp(uhlVar2, (byte) 21);
                    r3.R0(objO5);
                }
                c(function5, (Function0) objO5, r3, 48);
                r3.w(r6);
            } else if (Intrinsics.f(iusVar, fus.a)) {
                r3.F0(-460104259);
                Object objO6 = r3.o0();
                if (objO6 == pk5Var) {
                    objO6 = new vyp(uhlVar2, (byte) 22);
                    r3.R0(objO6);
                }
                b((Function0) objO6, r3, 6);
                r3.w(r6);
            } else if (Intrinsics.f(iusVar, hus.a)) {
                r3.F0(-460099185);
                ?? r7 = (i3 == 4 || r3.j(fvsVar)) ? 1 : r6;
                Object objO7 = r3.o0();
                if (r7 != 0 || objO7 == pk5Var) {
                    objO7 = new Function0() { // from class: kus
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = r6;
                            hss hssVar = hss.a;
                            fvs fvsVar2 = fvsVar;
                            switch (b4) {
                                case 0:
                                    fvsVar2.B6(hssVar);
                                    break;
                                case 1:
                                    fvsVar2.B6(jss.a);
                                    break;
                                case 2:
                                    fvsVar2.B6(kss.a);
                                    break;
                                case 3:
                                    fvsVar2.B6(lss.a);
                                    break;
                                case 4:
                                    fvsVar2.B6(hssVar);
                                    break;
                                default:
                                    fvsVar2.B6(hssVar);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    r3.R0(objO7);
                }
                Function0 function6 = (Function0) objO7;
                Object objO8 = r3.o0();
                if (objO8 == pk5Var) {
                    objO8 = new vyp(uhlVar2, (byte) 18);
                    r3.R0(objO8);
                }
                g(function6, (Function0) objO8, r3, 48);
                r3.w(r6);
            } else if (iusVar instanceof eus) {
                r3.F0(-460091494);
                Object objO9 = r3.o0();
                if (objO9 == pk5Var) {
                    objO9 = new vyp(uhlVar2, (byte) 19);
                    r3.R0(objO9);
                }
                Function0 function7 = (Function0) objO9;
                boolean zJ2 = r3.j(context) | r3.j(iusVar);
                Object objO10 = r3.o0();
                if (zJ2 || objO10 == pk5Var) {
                    objO10 = new wrr(context, (eus) iusVar, uhlVar2, b2);
                    r3.R0(objO10);
                }
                d(function7, (Function0) objO10, r3, 6);
                r3.w(r6);
            } else {
                if (iusVar != null) {
                    throw yjx.p(r3, -460118761, r6);
                }
                r3.F0(-460081273);
                r3.w(r6);
            }
            lrs lrsVar = (lrs) uhlVarD1.getValue();
            if (lrsVar == null) {
                r3.F0(-1377553311);
                r3.w(r6);
            } else {
                r3.F0(-1377553310);
                boolean zEquals = lrsVar.equals(jrs.a);
                ?? r15 = (i3 == 4 || r3.j(fvsVar)) ? 1 : r6;
                Object objO11 = r3.o0();
                if (r15 != 0 || objO11 == pk5Var) {
                    final byte b4 = 1;
                    objO11 = new Function0() { // from class: kus
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b5 = b4;
                            hss hssVar = hss.a;
                            fvs fvsVar2 = fvsVar;
                            switch (b5) {
                                case 0:
                                    fvsVar2.B6(hssVar);
                                    break;
                                case 1:
                                    fvsVar2.B6(jss.a);
                                    break;
                                case 2:
                                    fvsVar2.B6(kss.a);
                                    break;
                                case 3:
                                    fvsVar2.B6(lss.a);
                                    break;
                                case 4:
                                    fvsVar2.B6(hssVar);
                                    break;
                                default:
                                    fvsVar2.B6(hssVar);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    r3.R0(objO11);
                }
                Function0 function8 = (Function0) objO11;
                ?? r16 = (i3 == 4 || r3.j(fvsVar)) ? 1 : r6;
                Object objO12 = r3.o0();
                if (r16 != 0 || objO12 == pk5Var) {
                    final byte b5 = 2;
                    objO12 = new Function0() { // from class: kus
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b6 = b5;
                            hss hssVar = hss.a;
                            fvs fvsVar2 = fvsVar;
                            switch (b6) {
                                case 0:
                                    fvsVar2.B6(hssVar);
                                    break;
                                case 1:
                                    fvsVar2.B6(jss.a);
                                    break;
                                case 2:
                                    fvsVar2.B6(kss.a);
                                    break;
                                case 3:
                                    fvsVar2.B6(lss.a);
                                    break;
                                case 4:
                                    fvsVar2.B6(hssVar);
                                    break;
                                default:
                                    fvsVar2.B6(hssVar);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    r3.R0(objO12);
                }
                nh60.g(r6, r3, function8, (Function0) objO12, zEquals);
                Unit unit = Unit.a;
                r3.w(r6);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, r6);
            int iHashCode = Long.hashCode(r3.T);
            q2q q2qVarP = r3.p();
            o7l o7lVarF = e78.F(r3, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            r3.J0();
            if (r3.S) {
                r3.o(vuhVar);
            } else {
                r3.U0();
            }
            h7z.f(r3, mokVarC, ik5.g);
            h7z.f(r3, q2qVarP, ik5.f);
            h7z.b(r3, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(r3, ik5.k);
            h7z.f(r3, o7lVarF, ik5.d);
            lvs lvsVar = (lvs) uhlVarD0.getValue();
            if (lvsVar == null) {
                r3.F0(1833264773);
                r3.w(r6);
                Unit unit2 = Unit.a;
            } else if (lvsVar instanceof jvs) {
                r3.F0(-217980263);
                x(r3, r6);
                r3.w(r6);
                Unit unit3 = Unit.a;
            } else if (lvsVar instanceof gvs) {
                r3.F0(-217977256);
                ivs ivsVar = (ivs) lvsVar;
                ?? r17 = (i3 == 4 || r3.j(fvsVar)) ? 1 : r6;
                Object objO13 = r3.o0();
                if (r17 != 0 || objO13 == pk5Var) {
                    objO13 = new Function0() { // from class: kus
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b6 = b2;
                            hss hssVar = hss.a;
                            fvs fvsVar2 = fvsVar;
                            switch (b6) {
                                case 0:
                                    fvsVar2.B6(hssVar);
                                    break;
                                case 1:
                                    fvsVar2.B6(jss.a);
                                    break;
                                case 2:
                                    fvsVar2.B6(kss.a);
                                    break;
                                case 3:
                                    fvsVar2.B6(lss.a);
                                    break;
                                case 4:
                                    fvsVar2.B6(hssVar);
                                    break;
                                default:
                                    fvsVar2.B6(hssVar);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    r3.R0(objO13);
                }
                w(ivsVar, (Function0) objO13, r3, r6);
                r3.w(r6);
                Unit unit4 = Unit.a;
            } else if (lvsVar instanceof hvs) {
                r3.F0(-217970176);
                ivs ivsVar2 = (ivs) lvsVar;
                ?? r18 = (i3 == 4 || r3.j(fvsVar)) ? 1 : r6;
                Object objO14 = r3.o0();
                if (r18 != 0 || objO14 == pk5Var) {
                    final byte b6 = 4;
                    objO14 = new Function0() { // from class: kus
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b7 = b6;
                            hss hssVar = hss.a;
                            fvs fvsVar2 = fvsVar;
                            switch (b7) {
                                case 0:
                                    fvsVar2.B6(hssVar);
                                    break;
                                case 1:
                                    fvsVar2.B6(jss.a);
                                    break;
                                case 2:
                                    fvsVar2.B6(kss.a);
                                    break;
                                case 3:
                                    fvsVar2.B6(lss.a);
                                    break;
                                case 4:
                                    fvsVar2.B6(hssVar);
                                    break;
                                default:
                                    fvsVar2.B6(hssVar);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    r3.R0(objO14);
                }
                w(ivsVar2, (Function0) objO14, r3, r6);
                r3.w(r6);
                Unit unit5 = Unit.a;
            } else if (lvsVar instanceof kvs) {
                r3.F0(-217963177);
                List list = ((kvs) lvsVar).b;
                ?? r19 = (i3 == 4 || r3.j(fvsVar)) ? 1 : r6;
                Object objO15 = r3.o0();
                if (r19 != 0 || objO15 == pk5Var) {
                    final byte b7 = 1;
                    objO15 = new Function1() { // from class: jus
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            byte b8 = b7;
                            fvs fvsVar2 = fvsVar;
                            switch (b8) {
                                case 0:
                                    qn10 qn10Var = (qn10) obj;
                                    qn10Var.getClass();
                                    fvsVar2.B6(new nss(qn10Var));
                                    break;
                                default:
                                    oss ossVar = (oss) obj;
                                    ossVar.getClass();
                                    fvsVar2.B6(ossVar);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    r3.R0(objO15);
                }
                y((i2 << 3) & 896, r3, list, function0, (Function1) objO15);
                r3.w(r6);
                Unit unit6 = Unit.a;
            } else {
                r3.F0(1833264773);
                r3.w(r6);
                Unit unit7 = Unit.a;
            }
            zus zusVar = (zus) uhlVar.getValue();
            if (zusVar == null) {
                r3.F0(1833295245);
                r3.w(r6);
            } else {
                r3.F0(1833295246);
                Object objO16 = r3.o0();
                if (objO16 == pk5Var) {
                    objO16 = new vyp(uhlVar, (byte) 20);
                    r3.R0(objO16);
                }
                P(zusVar, (Function0) objO16, fk3.a.a(l7lVar, jy9.j), r3, 48);
                r3.w(r6);
            }
            r3.w(true);
        } else {
            r3.w0();
        }
        f6s f6sVarE = r3.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(fvsVar, function0, function2, function1, function3, function4, i, (byte) 25);
        }
    }
}
