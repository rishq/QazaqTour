package defpackage;

import android.content.Context;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class shz {
    public static final keb a = new keb(3.0f, 2.0f);

    public static final void a(nf5 nf5Var, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(881756763);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(nf5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            oo3.d(nf5Var, z, function0, l7lVar, wceVar, i3 & 8190);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cf5(nf5Var, z, function0, o7lVar2, i, (byte) 1);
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
    public static final void b(final long j, final String str, final int i, final boolean z, final nf5 nf5Var, final viz vizVar, final boolean z2, final boolean z3, final boolean z4, final String str2, final Function0 function0, final Function1 function1, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, final boolean z5, final pm9 pm9Var, final Function0 function6, o7l o7lVar, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        String str3;
        boolean z6;
        int i5;
        wce wceVar;
        final o7l o7lVar2;
        Object obj;
        int i6;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1475757854);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.g(j) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            str3 = str;
            i4 |= wceVar2.h(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.f(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            z6 = z;
            i4 |= wceVar2.i(z6) ? 2048 : 1024;
        } else {
            z6 = z;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.h(nf5Var) ? 16384 : 8192;
        }
        int i7 = i2 & 196608;
        int i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i7 == 0) {
            i4 |= (i2 & 262144) == 0 ? wceVar2.h(vizVar) : wceVar2.j(vizVar) ? 131072 : 65536;
        }
        int i9 = i2 & 1572864;
        int i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
        if (i9 == 0) {
            i4 |= wceVar2.i(z2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= wceVar2.i(z3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= wceVar2.i(z4) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= wceVar2.h(str2) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar2.j(function0) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar2.j(function2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar2.j(function3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar2.j(function4) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (wceVar2.j(function5)) {
                i8 = 131072;
            }
            i5 |= i8;
        }
        if ((i3 & 1572864) == 0) {
            if (!wceVar2.i(z5)) {
                i10 = 524288;
            }
            i5 |= i10;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= wceVar2.h(pm9Var) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= wceVar2.j(function6) ? 67108864 : 33554432;
        }
        int i11 = i5 | 805306368;
        if (wceVar2.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i11 & 306783379) == 306783378) ? false : true)) {
            ri1 ri1Var = ri1.a;
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            ri1Var.getClass();
            final String strA = ri1.a(context);
            boolean zH = ((i4 & 14) == 4) | wceVar2.h(strA) | ((i4 & 896) == 256) | ((i4 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar2.o0();
            if (zH || objO0 == qk5.a) {
                final String str4 = str3;
                obj = new Function1() { // from class: nhz
                    /* JADX WARN: Code duplicated, block: B:9:0x005c  */
                    /* JADX WARN: Instruction removed from duplicated block: B:9:0x005c, please report this as an issue */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        String str5;
                        int iIntValue = ((Integer) obj2).intValue();
                        String str6 = strA;
                        str6.getClass();
                        long j2 = j;
                        oeg oegVar = new oeg(str6, d6e.j(j2, "v4/trails/", "/static_map"), new ydg(1080, 812), new sdg(2), null, false, null, false, false, null, null, null, null, null, null, 65520);
                        if (i == 0) {
                            str5 = oegVar.p;
                        } else if (iIntValue == 0) {
                            str5 = str4;
                            if (StringsKt.T(str5)) {
                                str5 = new oeg(str6, "trails/" + j2 + "/photos/" + iIntValue, eeg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                            }
                        } else {
                            str5 = new oeg(str6, "trails/" + j2 + "/photos/" + iIntValue, eeg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
                        }
                        return new leb(odg.m580constructorimpl(str5), new apy(""), null, null, 16);
                    }
                };
                i6 = i;
                wceVar2.R0(obj);
            } else {
                obj = objO0;
                i6 = i;
            }
            Function1 function7 = (Function1) obj;
            int iMax = Math.max(i6, 1);
            vlf vlfVar = vlf.h;
            final boolean z7 = z6;
            y3e y3eVar = new y3e() { // from class: ohz
                @Override // defpackage.y3e
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    ek3 ek3Var = (ek3) obj2;
                    rk5 rk5Var2 = (rk5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ek3Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(ek3Var) ? 4 : 2;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        l7l l7lVar = l7l.b;
                        String str5 = str2;
                        pk5 pk5Var = qk5.a;
                        if (str5 == null) {
                            wceVar3.F0(-286639324);
                            wceVar3.w(false);
                        } else {
                            wceVar3.F0(-286639323);
                            Object objO1 = wceVar3.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new fmy((byte) 22);
                                wceVar3.R0(objO1);
                            }
                            shz.j(ek3Var, j, str5, function0, yhv.c(l7lVar, false, (Function1) objO1), wceVar3, (iIntValue & 14) | 24576);
                            wceVar3.w(false);
                        }
                        if (z2) {
                            wceVar3.F0(-286269524);
                            Object objO2 = wceVar3.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new fmy((byte) 23);
                                wceVar3.R0(objO2);
                            }
                            shz.g(0, wceVar3, yhv.c(l7lVar, false, (Function1) objO2), function4);
                            wceVar3.w(false);
                        } else {
                            wceVar3.F0(-286003606);
                            Object objO3 = wceVar3.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new fmy((byte) 24);
                                wceVar3.R0(objO3);
                            }
                            shz.i(z7, nf5Var, vizVar, z3, z4, function2, function3, function5, z5, pm9Var, function6, yhv.c(l7lVar, false, (Function1) objO3), wceVar3, 0);
                            wceVar3.w(false);
                        }
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            };
            wceVar = wceVar2;
            gh5 gh5VarK = szr.K(897015872, wceVar, y3eVar);
            keb kebVar = a;
            l7l l7lVar = l7l.b;
            vlfVar.N(iMax, ((i11 << 3) & 896) | 14155824 | ((i11 >> 12) & 458752), 0, wceVar, kebVar, gh5VarK, l7lVar, function7, function1);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: phz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    shz.b(j, str, i, z, nf5Var, vizVar, z2, z3, z4, str2, function0, function1, function2, function3, function4, function5, z5, pm9Var, function6, o7lVar2, (rk5) obj2, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(final double d, final int i, final cpy cpyVar, final sf9 sf9Var, o7l o7lVar, siz sizVar, tiz tizVar, rk5 rk5Var, final int i2, final int i3) {
        siz sizVar2;
        int i4;
        final tiz tizVar2;
        int i5;
        o7l o7lVar2;
        String strC0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-293979261);
        int i6 = i2 | (wceVar.d(d) ? 4 : 2) | (wceVar.f(i) ? 32 : 16) | (wceVar.h(cpyVar) ? 256 : 128) | (wceVar.f(sf9Var.ordinal()) ? 2048 : 1024);
        int i7 = i6 | 24576;
        int i8 = i3 & 32;
        if (i8 != 0) {
            i4 = i6 | 221184;
            sizVar2 = sizVar;
        } else {
            sizVar2 = sizVar;
            i4 = i7 | (wceVar.h(sizVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        int i9 = i3 & 64;
        if (i9 != 0) {
            i5 = i4 | 1572864;
            tizVar2 = tizVar;
        } else {
            tizVar2 = tizVar;
            i5 = i4 | (wceVar.h(tizVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        }
        if (wceVar.t0(i5 & 1, (599187 & i5) != 599186)) {
            siz sizVar3 = i8 != 0 ? null : sizVar2;
            tiz tizVar3 = i9 != 0 ? null : tizVar2;
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 2.0f, 0.0f, 0.0f, 13);
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var, wceVar, 48);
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
            String strC = cpyVar.c(wceVar, (i5 >> 6) & 14);
            wgj.q(d, u2j.B(l7lVar, new zh1(d, false), wceVar, 6), null, i, new eyr(null, null, 31), wceVar, (i5 & 14) | 24576 | ((i5 << 6) & 7168), 4);
            ofj.p.o(sf9Var.getIconSource(), null, null, m8g.ExtraSmall, sf9Var.getIconTint(), wceVar, 3120, 4);
            vlf vlfVar = vlf.u;
            o7l o7lVarB = u2j.B(l7lVar, new t860(strC, (byte) 1), wceVar, 6);
            apy apyVarF = dpy.f(strC);
            uiy uiyVar = uiy.Size100;
            o29 o29Var = o29.d;
            o7lVar2 = l7lVar;
            tiz tizVar4 = tizVar3;
            sizVar2 = sizVar3;
            vlfVar.t(apyVarF, uiyVar, o7lVarB, false, Boolean.FALSE, new tbi(0, qbi.b, 0), null, o29Var, null, null, 2, 1, null, 0, wceVar, 24624, 432, 26312);
            if (sizVar2 == null) {
                wceVar.F0(526700561);
                wceVar.w(false);
            } else {
                wceVar.F0(526700562);
                d(wceVar, 0);
                vlfVar.I(sizVar2.a, null, null, o29Var, uiyVar, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
                wceVar.w(false);
            }
            if (tizVar4 == null) {
                wceVar.F0(527064346);
                wceVar.w(false);
            } else {
                wceVar.F0(527064347);
                String strC2 = tizVar4.a.c(wceVar, 0);
                Integer num = tizVar4.b;
                if (num == null) {
                    wceVar.F0(1896471116);
                    wceVar.w(false);
                    strC0 = null;
                } else {
                    wceVar.F0(1896471117);
                    strC0 = uq50.c0(R.string.content_card_estimate_minutes, new Object[]{String.valueOf(num.intValue())}, wceVar);
                    wceVar.w(false);
                }
                if (strC0 == null) {
                    strC0 = "";
                }
                if (StringsKt.T(strC2) && StringsKt.T(strC0)) {
                    strC2 = "";
                } else if (StringsKt.T(strC2)) {
                    strC2 = strC0;
                } else if (!StringsKt.T(strC0)) {
                    strC2 = d6e.B(strC2, ServerSentEventKt.SPACE, strC0);
                }
                if (StringsKt.T(strC2)) {
                    wceVar.F0(-811619970);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-811985150);
                    d(wceVar, 0);
                    vlfVar.I(new apy(strC2), null, null, o29Var, uiyVar, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
                    wceVar.w(false);
                }
                wceVar.w(false);
            }
            wceVar.w(true);
            tizVar2 = tizVar4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        final siz sizVar4 = sizVar2;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final o7l o7lVar3 = o7lVar2;
            f6sVarE.d = new Function2(d, i, cpyVar, sf9Var, o7lVar3, sizVar4, tizVar2, i2, i3) { // from class: mhz
                public final /* synthetic */ double b;
                public final /* synthetic */ int c;
                public final /* synthetic */ cpy d;
                public final /* synthetic */ sf9 e;
                public final /* synthetic */ o7l f;
                public final /* synthetic */ siz g;
                public final /* synthetic */ tiz h;
                public final /* synthetic */ byte i;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.i = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    shz.c(this.b, this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0, this.i);
                    return Unit.a;
                }
            };
        }
    }

    public static final void d(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-526962694);
        if (wceVar.t0(i & 1, i != 0)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.list_item_separator_dot);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 23);
        }
    }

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
    public static final void e(final yiz yizVar, boolean z, ahz ahzVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        uhl uhlVar;
        int i2;
        Object obj;
        int i3;
        final byte b;
        Object obj2;
        final byte b2;
        Object obj3;
        final ahz ahzVar2 = ahzVar;
        vlf vlfVar = vlf.t;
        yizVar.getClass();
        cpy cpyVar = yizVar.a;
        ahzVar2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1244149396);
        byte b3 = 4;
        int i4 = i | (wceVar2.h(yizVar) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.h(ahzVar2) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            Object objO0 = wceVar2.o0();
            Object obj4 = qk5.a;
            Object obj5 = objO0;
            if (objO0 == obj4) {
                Object objD = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objD);
                obj5 = objD;
            }
            uhl uhlVar2 = (uhl) obj5;
            Object objO1 = wceVar2.o0();
            Object obj6 = objO1;
            if (objO1 == obj4) {
                Object objD2 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objD2);
                obj6 = objD2;
            }
            uhl uhlVar3 = (uhl) obj6;
            Integer numValueOf = Integer.valueOf(yizVar.p);
            Object objO2 = wceVar2.o0();
            Object obj7 = objO2;
            if (objO2 == obj4) {
                Object lk6Var = new lk6(uhlVar2, uhlVar3, null, b3);
                wceVar2.R0(lk6Var);
                obj7 = lk6Var;
            }
            isg.k(wceVar2, numValueOf, (Function2) obj7);
            String strC = cpyVar.c(wceVar2, 0);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            int i5 = i4 & 896;
            int i6 = i4 & 14;
            boolean z2 = (i5 == 256) | (i6 == 4);
            Object objO3 = wceVar2.o0();
            Object obj8 = objO3;
            if (z2 || objO3 == obj4) {
                final byte b4 = 2;
                Object obj9 = new Function0() { // from class: khz
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = b4;
                        yiz yizVar2 = yizVar;
                        ahz ahzVar3 = ahzVar2;
                        switch (b5) {
                            case 0:
                                ahzVar3.f(yizVar2.l);
                                break;
                            case 1:
                                ahzVar3.a(yizVar2.l, yizVar2.m, yizVar2.n);
                                break;
                            case 2:
                                ahzVar3.i(yizVar2.l);
                                break;
                            case 3:
                                ahzVar3.b(yizVar2.l);
                                break;
                            default:
                                ahzVar3.c(yizVar2.l);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(obj9);
                obj8 = obj9;
            }
            o7l o7lVarC = androidx.compose.foundation.b.c(o7lVarE, false, null, null, (Function0) obj8, 15);
            boolean zH = wceVar2.h(strC);
            Object objO4 = wceVar2.o0();
            Object obj10 = objO4;
            if (zH || objO4 == obj4) {
                Object agyVar = new agy(strC, (byte) 7);
                wceVar2.R0(agyVar);
                obj10 = agyVar;
            }
            o7l o7lVarC2 = yhv.c(o7lVarC, false, (Function1) obj10);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC2);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(function0);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            boolean z3 = yizVar.c;
            nf5 nf5Var = yizVar.d;
            boolean zBooleanValue = ((Boolean) uhlVar3.getValue()).booleanValue();
            String str = yizVar.g;
            boolean z4 = i5 == 256;
            Object objO5 = wceVar2.o0();
            if (z4 || objO5 == obj4) {
                uhlVar = uhlVar3;
                i2 = i5;
                obj = obj4;
                i3 = i6;
                Object jxwVar = new jxw(0, ahzVar, ahz.class, "onRemoveClick", "onRemoveClick()V", 0, (byte) 15);
                ahzVar2 = ahzVar;
                wceVar2.R0(jxwVar);
                objO5 = jxwVar;
            } else {
                uhlVar = uhlVar3;
                i2 = i5;
                obj = obj4;
                i3 = i6;
            }
            dfh dfhVar = (dfh) objO5;
            int i7 = yizVar.q;
            String str2 = yizVar.r;
            long j = yizVar.l;
            boolean z5 = yizVar.f;
            pm9 pm9Var = yizVar.e;
            boolean z6 = (i2 == 256) | (i3 == 4);
            Object objO6 = wceVar2.o0();
            Object obj11 = objO6;
            if (z6 || objO6 == obj) {
                final byte b5 = 3;
                Object obj12 = new Function0() { // from class: khz
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b6 = b5;
                        yiz yizVar2 = yizVar;
                        ahz ahzVar3 = ahzVar2;
                        switch (b6) {
                            case 0:
                                ahzVar3.f(yizVar2.l);
                                break;
                            case 1:
                                ahzVar3.a(yizVar2.l, yizVar2.m, yizVar2.n);
                                break;
                            case 2:
                                ahzVar3.i(yizVar2.l);
                                break;
                            case 3:
                                ahzVar3.b(yizVar2.l);
                                break;
                            default:
                                ahzVar3.c(yizVar2.l);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(obj12);
                obj11 = obj12;
            }
            Function0 function1 = (Function0) obj11;
            boolean z7 = (i2 == 256) | (i3 == 4);
            Object objO7 = wceVar2.o0();
            Object obj13 = objO7;
            if (z7 || objO7 == obj) {
                Object mdwVar = new mdw((Object) ahzVar2, (Object) yizVar, (byte) 24);
                wceVar2.R0(mdwVar);
                obj13 = mdwVar;
            }
            Function1 function2 = (Function1) obj13;
            boolean z8 = (i2 == 256) | (i3 == 4);
            Object objO8 = wceVar2.o0();
            if (z8 || objO8 == obj) {
                b = 4;
                Object obj14 = new Function0() { // from class: khz
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b6 = b;
                        yiz yizVar2 = yizVar;
                        ahz ahzVar3 = ahzVar2;
                        switch (b6) {
                            case 0:
                                ahzVar3.f(yizVar2.l);
                                break;
                            case 1:
                                ahzVar3.a(yizVar2.l, yizVar2.m, yizVar2.n);
                                break;
                            case 2:
                                ahzVar3.i(yizVar2.l);
                                break;
                            case 3:
                                ahzVar3.b(yizVar2.l);
                                break;
                            default:
                                ahzVar3.c(yizVar2.l);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(obj14);
                obj2 = obj14;
            } else {
                b = 4;
                obj2 = objO8;
            }
            Function0 function3 = (Function0) obj2;
            boolean z9 = (i2 == 256) | (i3 == b);
            Object objO9 = wceVar2.o0();
            Object obj15 = objO9;
            if (z9 || objO9 == obj) {
                final byte b6 = 0;
                Object obj16 = new Function0() { // from class: khz
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b7 = b6;
                        yiz yizVar2 = yizVar;
                        ahz ahzVar3 = ahzVar2;
                        switch (b7) {
                            case 0:
                                ahzVar3.f(yizVar2.l);
                                break;
                            case 1:
                                ahzVar3.a(yizVar2.l, yizVar2.m, yizVar2.n);
                                break;
                            case 2:
                                ahzVar3.i(yizVar2.l);
                                break;
                            case 3:
                                ahzVar3.b(yizVar2.l);
                                break;
                            default:
                                ahzVar3.c(yizVar2.l);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(obj16);
                obj15 = obj16;
            }
            Function0 function4 = (Function0) obj15;
            Function0 function5 = (Function0) dfhVar;
            Object objO10 = wceVar2.o0();
            Object obj17 = objO10;
            if (objO10 == obj) {
                Object kmtVar = new kmt(uhlVar, (byte) 27);
                wceVar2.R0(kmtVar);
                obj17 = kmtVar;
            }
            Function0 function6 = (Function0) obj17;
            boolean z10 = (i3 == 4) | (i2 == 256);
            Object objO11 = wceVar2.o0();
            if (z10 || objO11 == obj) {
                b2 = 1;
                Object obj18 = new Function0() { // from class: khz
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b7 = b2;
                        yiz yizVar2 = yizVar;
                        ahz ahzVar3 = ahzVar2;
                        switch (b7) {
                            case 0:
                                ahzVar3.f(yizVar2.l);
                                break;
                            case 1:
                                ahzVar3.a(yizVar2.l, yizVar2.m, yizVar2.n);
                                break;
                            case 2:
                                ahzVar3.i(yizVar2.l);
                                break;
                            case 3:
                                ahzVar3.b(yizVar2.l);
                                break;
                            default:
                                ahzVar3.c(yizVar2.l);
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(obj18);
                obj3 = obj18;
            } else {
                b2 = 1;
                obj3 = objO11;
            }
            boolean z11 = b2;
            Object obj19 = obj;
            b(j, str2, i7, z3, nf5Var, null, false, zBooleanValue, z, str, function1, function2, function3, function4, function5, function6, z5, pm9Var, (Function0) obj3, null, wceVar2, (i4 << 21) & 234881024, 196608);
            wce wceVar3 = wceVar2;
            cpy cpyVar2 = yizVar.b;
            final byte b7 = 0;
            gh5 gh5VarK = szr.K(534463630, wceVar3, new Function2() { // from class: lhz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj20, Object obj21) {
                    byte b8 = b7;
                    yiz yizVar2 = yizVar;
                    switch (b8) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj20;
                            int iIntValue = ((Integer) obj21).intValue();
                            wce wceVar4 = (wce) rk5Var2;
                            if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                uiz uizVar = yizVar2.h;
                                shz.c(uizVar.a, uizVar.b, new bpy(yizVar2.i.toLabelResourceId()), yizVar2.i, null, yizVar2.j, yizVar2.k, wceVar4, 0, 16);
                            } else {
                                wceVar4.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj20;
                            int iIntValue2 = ((Integer) obj21).intValue();
                            wce wceVar5 = (wce) rk5Var3;
                            if (wceVar5.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                yizVar2.getClass();
                                wceVar5.F0(401828420);
                                wceVar5.w(false);
                            } else {
                                wceVar5.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
            final byte b8 = z11 ? (byte) 1 : (byte) 0;
            gh5 gh5VarK2 = szr.K(100499949, wceVar3, new Function2() { // from class: lhz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj20, Object obj21) {
                    byte b9 = b8;
                    yiz yizVar2 = yizVar;
                    switch (b9) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj20;
                            int iIntValue = ((Integer) obj21).intValue();
                            wce wceVar4 = (wce) rk5Var2;
                            if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                uiz uizVar = yizVar2.h;
                                shz.c(uizVar.a, uizVar.b, new bpy(yizVar2.i.toLabelResourceId()), yizVar2.i, null, yizVar2.j, yizVar2.k, wceVar4, 0, 16);
                            } else {
                                wceVar4.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj20;
                            int iIntValue2 = ((Integer) obj21).intValue();
                            wce wceVar5 = (wce) rk5Var3;
                            if (wceVar5.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                yizVar2.getClass();
                                wceVar5.F0(401828420);
                                wceVar5.w(false);
                            } else {
                                wceVar5.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
            Object objO12 = wceVar3.o0();
            Object obj20 = objO12;
            if (objO12 == obj19) {
                Object fmyVar = new fmy((byte) 26);
                wceVar3.R0(fmyVar);
                obj20 = fmyVar;
            }
            h(cpyVar, cpyVar2, gh5VarK, gh5VarK2, yhv.c(l7l.b, false, (Function1) obj20), wceVar3, 3456);
            wceVar3.w(z11);
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zbv((Object) yizVar, z, (Object) ahzVar, (Object) o7lVar, i, (byte) 5);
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
    public static final void f(final ziz zizVar, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function8;
        Function1 function9;
        Function0 function10;
        Function0 function11;
        Function0 function12;
        Function0 function13;
        zizVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1485370343);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(zizVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function8 = function0;
            i2 |= wceVar.j(function8) ? 32 : 16;
        } else {
            function8 = function0;
        }
        if ((i & 384) == 0) {
            function9 = function1;
            i2 |= wceVar.j(function9) ? 256 : 128;
        } else {
            function9 = function1;
        }
        if ((i & 3072) == 0) {
            function10 = function2;
            i2 |= wceVar.j(function10) ? 2048 : 1024;
        } else {
            function10 = function2;
        }
        if ((i & 24576) == 0) {
            function11 = function3;
            i2 |= wceVar.j(function11) ? 16384 : 8192;
        } else {
            function11 = function3;
        }
        if ((196608 & i) == 0) {
            function12 = function4;
            i2 |= wceVar.j(function12) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function12 = function4;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            function13 = function6;
            i2 |= wceVar.j(function13) ? 8388608 : 4194304;
        } else {
            function13 = function6;
        }
        if ((100663296 & i) == 0) {
            i2 |= wceVar.j(function7) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? 536870912 : 268435456;
        }
        if (wceVar.t0(i2 & 1, (306783379 & i2) != 306783378)) {
            String strC = zizVar.a.c(wceVar, 0);
            o7l o7lVarC = androidx.compose.foundation.b.c(phw.e(o7lVar, 1.0f), false, null, null, function8, 15);
            boolean zH = wceVar.h(strC);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new agy(strC, (byte) 6);
                wceVar.R0(objO0);
            }
            o7l o7lVarC2 = yhv.c(o7lVarC, false, (Function1) objO0);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            int i3 = i2;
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
            boolean z = zizVar.g;
            nf5 nf5Var = zizVar.i;
            viz vizVar = zizVar.s;
            boolean z2 = zizVar.h;
            boolean z3 = zizVar.n;
            boolean z4 = zizVar.l;
            String str = zizVar.m;
            String str2 = zizVar.p;
            long j = zizVar.q;
            int i4 = zizVar.o;
            boolean z5 = zizVar.k;
            pm9 pm9Var = zizVar.j;
            int i5 = i3 >> 3;
            int i6 = ((i3 >> 24) & 14) | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 896);
            int i7 = i3 >> 6;
            Function0 function14 = function12;
            Function0 function15 = function13;
            Function1 function16 = function9;
            b(j, str2, i4, z, nf5Var, vizVar, z2, z3, z4, str, function7, function16, function10, function14, function5, function15, z5, pm9Var, function11, null, wceVar, 0, (i7 & 458752) | i6 | (i7 & 7168) | (i7 & 57344) | ((i3 << 12) & 234881024));
            apy apyVar = zizVar.a;
            apy apyVar2 = zizVar.b;
            final byte b = 0;
            gh5 gh5VarK = szr.K(-1364491679, wceVar, new Function2() { // from class: qhz
                /* JADX WARN: Code duplicated, block: B:34:0x0095  */
                /* JADX WARN: Code duplicated, block: B:36:0x009b  */
                /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Double dF;
                    double dDoubleValue;
                    byte b2 = b;
                    ziz zizVar2 = zizVar;
                    switch (b2) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                                String strC2 = zizVar2.c.c(wceVar2, 0);
                                int length = strC2.length();
                                for (int i8 = 0; i8 < length; i8++) {
                                    char cCharAt = strC2.charAt(i8);
                                    if (!Character.isDigit(cCharAt) && cCharAt != '.') {
                                        strC2 = strC2.substring(0, i8);
                                        dF = kotlin.text.b.f(strC2);
                                        if (dF != null) {
                                            dDoubleValue = dF.doubleValue();
                                        } else {
                                            dDoubleValue = 0.0d;
                                        }
                                        double d = dDoubleValue;
                                        Integer intOrNull = StringsKt.toIntOrNull(zizVar2.d.c(wceVar2, 0));
                                        shz.c(d, intOrNull != null ? intOrNull.intValue() : 0, zizVar2.e, zizVar2.f, null, null, null, wceVar2, 0, SyslogConstants.LOG_ALERT);
                                    }
                                }
                                dF = kotlin.text.b.f(strC2);
                                if (dF != null) {
                                    dDoubleValue = dF.doubleValue();
                                } else {
                                    dDoubleValue = 0.0d;
                                }
                                double d2 = dDoubleValue;
                                Integer intOrNull2 = StringsKt.toIntOrNull(zizVar2.d.c(wceVar2, 0));
                                shz.c(d2, intOrNull2 != null ? intOrNull2.intValue() : 0, zizVar2.e, zizVar2.f, null, null, null, wceVar2, 0, SyslogConstants.LOG_ALERT);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (!wceVar3.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                wceVar3.w0();
                            } else if (zizVar2.r == null) {
                                wceVar3.F0(1062614219);
                                wceVar3.w(false);
                            } else {
                                wceVar3.F0(1062614220);
                                shz.k(zizVar2.r, null, wceVar3, 8);
                                wceVar3.w(false);
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
            final byte b2 = 1;
            gh5 gh5VarK2 = szr.K(-706108800, wceVar, new Function2() { // from class: qhz
                /* JADX WARN: Code duplicated, block: B:34:0x0095  */
                /* JADX WARN: Code duplicated, block: B:36:0x009b  */
                /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Double dF;
                    double dDoubleValue;
                    byte b3 = b2;
                    ziz zizVar2 = zizVar;
                    switch (b3) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                                String strC2 = zizVar2.c.c(wceVar2, 0);
                                int length = strC2.length();
                                for (int i8 = 0; i8 < length; i8++) {
                                    char cCharAt = strC2.charAt(i8);
                                    if (!Character.isDigit(cCharAt) && cCharAt != '.') {
                                        strC2 = strC2.substring(0, i8);
                                        dF = kotlin.text.b.f(strC2);
                                        if (dF != null) {
                                            dDoubleValue = dF.doubleValue();
                                        } else {
                                            dDoubleValue = 0.0d;
                                        }
                                        double d2 = dDoubleValue;
                                        Integer intOrNull2 = StringsKt.toIntOrNull(zizVar2.d.c(wceVar2, 0));
                                        shz.c(d2, intOrNull2 != null ? intOrNull2.intValue() : 0, zizVar2.e, zizVar2.f, null, null, null, wceVar2, 0, SyslogConstants.LOG_ALERT);
                                    }
                                }
                                dF = kotlin.text.b.f(strC2);
                                if (dF != null) {
                                    dDoubleValue = dF.doubleValue();
                                } else {
                                    dDoubleValue = 0.0d;
                                }
                                double d3 = dDoubleValue;
                                Integer intOrNull3 = StringsKt.toIntOrNull(zizVar2.d.c(wceVar2, 0));
                                shz.c(d3, intOrNull3 != null ? intOrNull3.intValue() : 0, zizVar2.e, zizVar2.f, null, null, null, wceVar2, 0, SyslogConstants.LOG_ALERT);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj;
                            int iIntValue2 = ((Integer) obj2).intValue();
                            wce wceVar3 = (wce) rk5Var3;
                            if (!wceVar3.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                                wceVar3.w0();
                            } else if (zizVar2.r == null) {
                                wceVar3.F0(1062614219);
                                wceVar3.w(false);
                            } else {
                                wceVar3.F0(1062614220);
                                shz.k(zizVar2.r, null, wceVar3, 8);
                                wceVar3.w(false);
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new fmy((byte) 25);
                wceVar.R0(objO1);
            }
            h(apyVar, apyVar2, gh5VarK, gh5VarK2, yhv.c(l7l.b, false, (Function1) objO1), wceVar, 3456);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ssb(zizVar, function0, function1, function2, function3, function4, function5, function6, function7, o7lVar, i, (byte) 2);
        }
    }

    public static final void g(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-256642500);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarN = jq6.n(1.5f, phw.e(o7lVar, 1.0f), false);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarN, x19.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.e, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN2);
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
            zfx.b.getClass();
            vlfVar.x(new w8g(R.drawable.ic_denali_remove_light), "Remove Trail Card", null, ut3.F0(l7l.b, y29.E), false, null, null, null, function0, wceVar, ((i2 << 24) & 234881024) | 432, 240);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pcv(function0, o7lVar, i, (byte) 4);
        }
    }

    public static final void h(cpy cpyVar, cpy cpyVar2, gh5 gh5Var, gh5 gh5Var2, o7l o7lVar, rk5 rk5Var, int i) {
        Function2 function2;
        Function2 function3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(39432866);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(cpyVar2) ? 32 : 16) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i3 = i2 & 14;
            String strC = cpyVar.c(wceVar, i3);
            vlf vlfVar = vlf.u;
            o7l o7lVarE2 = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            vlfVar.J(cpyVar, u2j.B(ut3.J0(o7lVarE2, 0.0f, 0.0f, y29.E, 0.0f, 11), new x860((byte) 2, strC, false), wceVar, 0), null, null, null, 2, 1, null, null, null, wceVar, i3 | 1769472, 924);
            vlfVar.I(cpyVar2, null, null, o29.d, uiy.Size100, 2, 1, null, null, null, wceVar, ((i2 >> 3) & 14) | 1794048, 0, 902);
            function2 = gh5Var;
            function2.invoke(wceVar, 6);
            function3 = gh5Var2;
            function3.invoke(wceVar, 6);
            wceVar.w(true);
        } else {
            function2 = gh5Var;
            function3 = gh5Var2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx((Object) cpyVar, (Object) cpyVar2, (Object) function2, (Object) function3, (Object) o7lVar, i, (byte) 5);
        }
    }

    public static final void i(boolean z, nf5 nf5Var, viz vizVar, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, boolean z4, pm9 pm9Var, Function0 function3, o7l o7lVar, rk5 rk5Var, int i) {
        wa1 wa1Var;
        wa1 wa1Var2;
        float f;
        boolean z5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2093702181);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.h(nf5Var) ? 32 : 16) | (wceVar.h(vizVar) ? 256 : 128) | (wceVar.i(z2) ? 2048 : 1024) | (wceVar.i(z3) ? 16384 : 8192) | (wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function2) ? 8388608 : 4194304) | (wceVar.i(z4) ? 67108864 : 33554432) | (wceVar.h(pm9Var) ? 536870912 : 268435456);
        int i3 = (wceVar.j(function3) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(o7lVarE, y29.E);
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var3 = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var3);
            wa1 wa1Var4 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var5 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var5);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var6 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var6);
            if (nf5Var instanceof mf5) {
                wceVar.F0(1619411487);
                if (vizVar == null) {
                    wceVar.F0(1619411486);
                    wceVar.w(false);
                    z5 = false;
                } else {
                    z5 = false;
                    wceVar.F0(1619411487);
                    iaj.I(vizVar, null, wceVar, 0);
                    Unit unit = Unit.a;
                    wceVar.w(false);
                }
                wceVar.w(z5);
                wa1Var = wa1Var6;
                wa1Var2 = wa1Var4;
                f = 1.0f;
            } else {
                wceVar.F0(1619497946);
                int i4 = i2 >> 9;
                wa1Var = wa1Var6;
                wa1Var2 = wa1Var4;
                f = 1.0f;
                a(nf5Var, z3, function0, null, wceVar, ((i2 >> 3) & 14) | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896));
                wceVar.w(false);
                Unit unit2 = Unit.a;
            }
            e78.d(wceVar, new uvh(f, true));
            idu iduVarA2 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar, 48);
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
            h7z.f(wceVar, iduVarA2, wa1Var3);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var5, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var);
            if (z4) {
                wceVar.F0(-1622556186);
                yg8.f(pm9Var, fy8.d, a8g.SMALL, function3, u2j.B(l7lVar, new u4u((byte) 6), wceVar, 6), true, wceVar, ((i2 >> 27) & 14) | 196992 | ((i3 << 9) & 7168), 0);
                wceVar.w(false);
            } else {
                wceVar.F0(-1621928219);
                wceVar.w(false);
            }
            int i5 = r18 >> 15;
            la4.a((r18 & 14) | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 896) | (i2 & 7168), wceVar, null, function1, function2, z, z2);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pi7(z, nf5Var, vizVar, z2, z3, function0, function1, function2, z4, pm9Var, function3, o7lVar, i);
        }
    }

    public static final void j(ek3 ek3Var, long j, String str, final Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        long j2;
        String str2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(401428329);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ek3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            j2 = j;
            i2 |= wceVar.g(j2) ? 32 : 16;
        } else {
            j2 = j;
        }
        if ((i & 384) == 0) {
            str2 = str;
            i2 |= wceVar.h(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.i(true) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            final uhl uhlVar = (uhl) objO0;
            final w5x w5xVarB = ub1.b(((Boolean) uhlVar.getValue()).booleanValue() ? 1.0f : 0.0f, null, "TrailCardMapInsetAlpha", wceVar, 3072, 22);
            zfx.b.getClass();
            final owt owtVarB = pwt.b(y29.m);
            final long j3 = j2;
            final String str3 = str2;
            j740.g(true, ek3Var.a(o7lVar, jy9.k), null, null, null, szr.K(-1357915247, wceVar, new y3e() { // from class: rhz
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
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((od1) obj).getClass();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        String strD0 = uq50.d0(wceVar2, R.string.accessibility_image_of_map_inset);
                        yh6 yh6Var = ofj.g;
                        w5x w5xVar = w5xVarB;
                        boolean zH = wceVar2.h(w5xVar);
                        Object objO1 = wceVar2.o0();
                        pk5 pk5Var = qk5.a;
                        if (zH || objO1 == pk5Var) {
                            objO1 = new u03(w5xVar, (byte) 21);
                            wceVar2.R0(objO1);
                        }
                        o7l o7lVarZ = ln1.Z(l7l.b, (Function1) objO1);
                        zfx.b.getClass();
                        o7l o7lVarN = phw.n(ut3.F0(o7lVarZ, y29.E), 68.0f);
                        owt owtVar = owtVarB;
                        o7l o7lVarC = u2j.C(isg.X(uq50.m(androidx.compose.foundation.b.c(hzg.i(o7lVarN, owtVar), false, uq50.d0(wceVar2, R.string.accessibility_image_of_map_inset_action), null, function0, 13), 2.0f, py8.d.d(wceVar2), owtVar), 16.0f, null, false, 30), "map_for_trail_" + j3, wceVar2);
                        uhl uhlVar2 = uhlVar;
                        boolean zH2 = wceVar2.h(uhlVar2);
                        Object objO2 = wceVar2.o0();
                        if (zH2 || objO2 == pk5Var) {
                            objO2 = new kbx(uhlVar2, (byte) 7);
                            wceVar2.R0(objO2);
                        }
                        p45.b(str3, strD0, o7lVarC, null, null, (Function1) objO2, null, yh6Var, wceVar2, 0, 6, 64376);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, ((i2 >> 12) & 14) | 196608, 28);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j3j(ek3Var, j, str, function0, o7lVar, i);
        }
    }

    public static final void k(xiz xizVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-522332629);
        int i2 = (wceVar.j(xizVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            e3o e3oVar = e3o.c;
            ArrayList<String> arrayList = xizVar.b;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            for (String str : arrayList) {
                str.getClass();
                arrayList2.add(new uw2("", false, new sw2(str)));
            }
            e3oVar.k(arrayList2, null, null, qw2.XSmall, wceVar, 27648, 6);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(xizVar.a);
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVarF, null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(xizVar, o7lVar2, i, (byte) 6);
        }
    }
}
