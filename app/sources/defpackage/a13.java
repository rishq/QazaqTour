package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a13 {
    public static final a13 a = new a13();
    public static final long b = (((long) Float.floatToRawIntBits(32.0f)) << 32) | (((long) Float.floatToRawIntBits(32.0f)) & 4294967295L);

    /* JADX WARN: Code duplicated, block: B:101:0x0139  */
    /* JADX WARN: Code duplicated, block: B:104:0x0144  */
    /* JADX WARN: Code duplicated, block: B:105:0x0146  */
    /* JADX WARN: Code duplicated, block: B:107:0x014a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0152  */
    /* JADX WARN: Code duplicated, block: B:112:0x015a  */
    /* JADX WARN: Code duplicated, block: B:113:0x015d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0162  */
    /* JADX WARN: Code duplicated, block: B:118:0x0168  */
    /* JADX WARN: Code duplicated, block: B:120:0x016e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0189  */
    /* JADX WARN: Code duplicated, block: B:131:0x0192  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:143:0x01be  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x01da  */
    /* JADX WARN: Code duplicated, block: B:157:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:164:0x0206  */
    /* JADX WARN: Code duplicated, block: B:167:0x0241  */
    /* JADX WARN: Code duplicated, block: B:168:0x0245  */
    /* JADX WARN: Code duplicated, block: B:171:0x0267  */
    /* JADX WARN: Code duplicated, block: B:172:0x0269  */
    /* JADX WARN: Code duplicated, block: B:175:0x026f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0271  */
    /* JADX WARN: Code duplicated, block: B:179:0x027d  */
    /* JADX WARN: Code duplicated, block: B:180:0x027f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0289  */
    /* JADX WARN: Code duplicated, block: B:187:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:189:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:191:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:195:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:203:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:204:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:208:0x0305  */
    /* JADX WARN: Code duplicated, block: B:211:0x032d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0330  */
    /* JADX WARN: Code duplicated, block: B:216:0x033c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0395  */
    /* JADX WARN: Code duplicated, block: B:222:0x0397  */
    /* JADX WARN: Code duplicated, block: B:228:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:230:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:232:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:235:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:237:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:238:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:241:0x0407  */
    /* JADX WARN: Code duplicated, block: B:242:0x040b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0457  */
    /* JADX WARN: Code duplicated, block: B:248:0x045d  */
    /* JADX WARN: Code duplicated, block: B:249:0x045f  */
    /* JADX WARN: Code duplicated, block: B:255:0x0476  */
    /* JADX WARN: Code duplicated, block: B:258:0x048e A[LOOP:0: B:256:0x0488->B:258:0x048e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:262:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:263:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:267:0x0500  */
    /* JADX WARN: Code duplicated, block: B:273:0x051a  */
    /* JADX WARN: Code duplicated, block: B:276:0x052c  */
    /* JADX WARN: Code duplicated, block: B:277:0x052e  */
    /* JADX WARN: Code duplicated, block: B:281:0x053c  */
    /* JADX WARN: Code duplicated, block: B:284:0x0557  */
    /* JADX WARN: Code duplicated, block: B:286:0x055a  */
    /* JADX WARN: Code duplicated, block: B:287:0x055d  */
    /* JADX WARN: Code duplicated, block: B:289:0x0561  */
    /* JADX WARN: Code duplicated, block: B:292:0x056c  */
    /* JADX WARN: Code duplicated, block: B:293:0x056f  */
    /* JADX WARN: Code duplicated, block: B:296:0x0579  */
    /* JADX WARN: Code duplicated, block: B:297:0x057e  */
    /* JADX WARN: Code duplicated, block: B:300:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:301:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:304:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:307:0x05be  */
    /* JADX WARN: Code duplicated, block: B:311:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:312:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:315:0x0629  */
    /* JADX WARN: Code duplicated, block: B:319:0x0637  */
    /* JADX WARN: Code duplicated, block: B:322:0x0667  */
    /* JADX WARN: Code duplicated, block: B:323:0x066b  */
    /* JADX WARN: Code duplicated, block: B:326:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:328:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:329:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:331:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:333:0x06de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:336:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:340:0x070f  */
    /* JADX WARN: Code duplicated, block: B:341:0x0711  */
    /* JADX WARN: Code duplicated, block: B:344:0x0727 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:347:0x072d  */
    /* JADX WARN: Code duplicated, block: B:350:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:352:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:354:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:357:0x0813  */
    /* JADX WARN: Code duplicated, block: B:363:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:82:0x0101  */
    /* JADX WARN: Code duplicated, block: B:85:0x0109  */
    /* JADX WARN: Code duplicated, block: B:93:0x0121  */
    /* JADX WARN: Code duplicated, block: B:96:0x0129  */
    /* JADX WARN: Code duplicated, block: B:97:0x012e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0132 A[DONT_INVERT] */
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
    public final void a(final tfg tfgVar, final tfg tfgVar2, final o7l o7lVar, final float f, float f2, float f3, float f4, f13 f13Var, final r03 r03Var, g13 g13Var, q03 q03Var, final Integer num, final Function1 function1, rk5 rk5Var, final int i, final int i2, final int i3) {
        float f5;
        int i4;
        float f6;
        int i5;
        int i6;
        int i7;
        int i8;
        f13 f13Var2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z;
        final float f7;
        final g13 g13Var2;
        final q03 q03Var2;
        wce wceVar;
        final f13 f13Var3;
        final float f8;
        final float f9;
        f6s f6sVarE;
        float f10;
        float f11;
        g13 g13Var3;
        q03 q03Var3;
        float f12;
        f13 f13Var4;
        q03 q03Var4;
        g13 g13Var4;
        int i15;
        String strResolve;
        boolean zH;
        Object objO0;
        vuh vuhVar;
        boolean z2;
        int i16;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objO1;
        uhl uhlVar;
        j39 j39Var;
        float fX0;
        Float fValueOf;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objO2;
        w5x w5xVar;
        boolean z9;
        boolean zH2;
        Object objO3;
        w5x w5xVar2;
        boolean z10;
        boolean z11;
        Object objO4;
        float f13;
        int i17;
        int i18;
        int i19;
        tfg tfgVar3;
        w5x w5xVar3;
        boolean z12;
        boolean z13;
        Object objO5;
        bhw bhwVar;
        float f14;
        long j;
        Float f15;
        Object obj;
        float fFloatValue;
        List listT0;
        float fFloatValue2;
        long j2;
        float fIntBitsToFloat;
        zis zisVar;
        float f16;
        List list;
        boolean zH3;
        Object objO6;
        ArrayList arrayList;
        Iterator it;
        b05 b05Var;
        b05 b05Var2;
        boolean z14;
        boolean z15;
        Object objO7;
        uhl uhlVar2;
        Integer numValueOf;
        boolean z16;
        boolean zH4;
        Object objO8;
        int i20;
        int i21;
        int i22;
        float f17;
        te1 te1VarO0;
        float f18;
        w5x w5xVarB;
        l7l l7lVar;
        float f19;
        int i23;
        o7l o7lVarQ;
        vuh vuhVar2;
        fp9 fp9Var;
        o7l uvhVar;
        int i24;
        boolean zH5;
        Object objO9;
        boolean z17;
        o7l o7lVarZ;
        boolean z18;
        boolean zJ;
        Object objO10;
        uhl uhlVar3;
        g13 g13Var5;
        int i25;
        bhw bhwVar2;
        zyu zyuVar;
        int i26;
        int iOrdinal;
        int i27;
        vlf vlfVar = vlf.t;
        tfgVar.getClass();
        tfgVar2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2043639051);
        int i28 = (i & 6) == 0 ? (wceVar2.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i28 |= wceVar2.h(tfgVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i28 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i28 |= wceVar2.e(f) ? 2048 : 1024;
        }
        int i29 = i3 & 16;
        if (i29 == 0) {
            if ((i & 24576) == 0) {
                f5 = f2;
                i28 |= wceVar2.e(f5) ? 16384 : 8192;
            }
            i4 = i3 & 32;
            if (i4 != 0) {
                i28 |= 196608;
                f6 = f3;
            } else {
                f6 = f3;
                if ((i & 196608) == 0) {
                    if (wceVar2.e(f6)) {
                        i5 = 131072;
                    } else {
                        i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i28 |= i5;
                }
            }
            i6 = i3 & 64;
            if (i6 != 0) {
                i28 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (wceVar2.e(f4)) {
                    i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i7 = 524288;
                }
                i28 |= i7;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                i28 |= 12582912;
                f13Var2 = f13Var;
            } else {
                f13Var2 = f13Var;
                if ((i & 12582912) == 0) {
                    if (wceVar2.h(f13Var2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i28 |= i9;
                }
            }
            if ((i & 100663296) != 0) {
                if (r03Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = r03Var.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i27 = 67108864;
                } else {
                    i27 = 33554432;
                }
                i28 |= i27;
            }
            if ((i & 805306368) == 0) {
                i10 = i28 | (((i3 & 512) == 0 || !wceVar2.h(g13Var)) ? 268435456 : 536870912);
            } else {
                i10 = i28;
            }
            i11 = i3 & 1024;
            if (i11 != 0) {
                i12 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (wceVar2.f(q03Var != null ? q03Var.ordinal() : -1)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i12 = i2 | i13;
            } else {
                i12 = i2;
            }
            if ((i2 & 48) != 0) {
                if (wceVar2.h(num)) {
                    i26 = 32;
                } else {
                    i26 = 16;
                }
                i12 |= i26;
            }
            if ((i2 & 384) == 0) {
                i12 |= wceVar2.j(function1) ? 256 : 128;
            }
            i14 = i12;
            if ((i10 & 306783379) == 306783378 || (i14 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i10 & 1, z)) {
                wceVar2.y0();
                if ((i & 1) != 0 || wceVar2.R()) {
                    if (i29 != 0) {
                        f10 = 4.0f;
                    } else {
                        f10 = f5;
                    }
                    if (i4 != 0) {
                        f6 = 0.0f;
                    }
                    if (i6 != 0) {
                        f11 = 0.0f;
                    } else {
                        f11 = f4;
                    }
                    if (i8 != 0) {
                        f13Var2 = null;
                    }
                    if ((i3 & 512) != 0) {
                        g13Var3 = g13.e;
                        i10 &= -1879048193;
                    } else {
                        g13Var3 = g13Var;
                    }
                    if (i11 != 0) {
                        q03Var3 = q03.RevealBottomToTop;
                    } else {
                        q03Var3 = q03Var;
                    }
                    f13 f13Var5 = f13Var2;
                    f12 = f10;
                    f13Var4 = f13Var5;
                    q03Var4 = q03Var3;
                    g13Var4 = g13Var3;
                } else {
                    wceVar2.w0();
                    if ((i3 & 512) != 0) {
                        i10 &= -1879048193;
                    }
                    f11 = f4;
                    g13Var4 = g13Var;
                    q03Var4 = q03Var;
                    f13Var4 = f13Var2;
                    f12 = f5;
                }
                i15 = i10;
                wceVar2.x();
                strResolve = l8.BarGraph.resolve(wceVar2, 6);
                zH = wceVar2.h(strResolve);
                objO0 = wceVar2.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = new uk(strResolve, (byte) 6);
                    wceVar2.R0(objO0);
                }
                o7l o7lVarC = yhv.c(o7lVar, true, (Function1) objO0);
                mok mokVarC = rj3.c(jy9.c, false);
                g13 g13Var6 = g13Var4;
                float f20 = f11;
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVarC);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC, ik5.g);
                h7z.f(wceVar2, q2qVarP, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF, ik5.d);
                if (f13Var4 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i16 = i15 & 14;
                if (i16 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zI = z3 | wceVar2.i(z2);
                if ((i15 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zI | z4;
                objO1 = wceVar2.o0();
                if (z5 || objO1 == pk5Var) {
                    objO1 = b.d(null, vlfVar);
                    wceVar2.R0(objO1);
                }
                uhlVar = (uhl) objO1;
                j39Var = (j39) wceVar2.n(lm5.h);
                fX0 = j39Var.x0(f);
                if (f13Var4 != 0) {
                    fValueOf = Float.valueOf(j39Var.x0(8.0f));
                } else {
                    fValueOf = null;
                }
                if (i16 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z19 = z6;
                float f21 = f6;
                if ((i15 & SyslogConstants.LOG_ALERT) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z19 | z7;
                objO2 = wceVar2.o0();
                if (z8 || objO2 == pk5Var) {
                    objO2 = pqw.b(new pb(tfgVar, tfgVar2, (byte) 18));
                    wceVar2.R0(objO2);
                }
                w5xVar = (w5x) objO2;
                boolean zH6 = wceVar2.h((bhw) uhlVar.getValue()) | wceVar2.e(fX0);
                if (i16 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zH2 = zH6 | z9 | wceVar2.h(fValueOf);
                objO3 = wceVar2.o0();
                if (zH2 || objO3 == pk5Var) {
                    objO3 = pqw.b(new s03(uhlVar, fX0, tfgVar, fValueOf));
                    wceVar2.R0(objO3);
                }
                w5xVar2 = (w5x) objO3;
                boolean zH7 = wceVar2.h((Float) w5xVar2.getValue()) | wceVar2.h(fValueOf) | wceVar2.e(fX0);
                if (i16 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zH7 | z10;
                objO4 = wceVar2.o0();
                if (!z11 || objO4 == pk5Var) {
                    f13 = fX0;
                    i17 = 32;
                    i18 = 4;
                    i19 = i16;
                    tfgVar3 = tfgVar;
                    objO4 = pqw.b(new t03((byte) 0, f13, w5xVar2, fValueOf, j39Var, tfgVar3));
                    wceVar2.R0(objO4);
                } else {
                    tfgVar3 = tfgVar;
                    f13 = fX0;
                    i17 = 32;
                    i18 = 4;
                    i19 = i16;
                }
                w5xVar3 = (w5x) objO4;
                boolean zH8 = wceVar2.h((bhw) uhlVar.getValue()) | wceVar2.h((Float) w5xVar2.getValue());
                if (i19 == i18) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zH8 | z12;
                objO5 = wceVar2.o0();
                if (!z13 || objO5 == pk5Var) {
                    bhwVar = (bhw) uhlVar.getValue();
                    if (bhwVar != null) {
                        j = bhwVar.a;
                        f15 = (Float) w5xVar2.getValue();
                        if (f15 != null) {
                            fFloatValue = f15.floatValue();
                            listT0 = y9a.b;
                            f14 = 1.0f;
                            for (h13 h13Var : tfgVar3.b) {
                                fFloatValue2 = ((Number) w5xVar.getValue()).floatValue();
                                if (fFloatValue2 == 0.0f) {
                                    h13Var.getClass();
                                    j2 = j;
                                    fIntBitsToFloat = 0.0f;
                                } else {
                                    j2 = j;
                                    fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L)) * (1.0f - (h13Var.a / fFloatValue2));
                                }
                                zisVar = (zis) CollectionsKt.f0(listT0);
                                if (zisVar != null) {
                                    f16 = zisVar.c + f13;
                                } else {
                                    f16 = 0.0f;
                                }
                                float f22 = fIntBitsToFloat;
                                float f23 = fFloatValue;
                                listT0 = CollectionsKt.t0(listT0, cn1.e((((long) Float.floatToRawIntBits(f16)) << i17) | (((long) Float.floatToRawIntBits(f22)) & 4294967295L), (((long) Float.floatToRawIntBits(f23)) << i17) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) - f22)) & 4294967295L)));
                                f13 = f13;
                                fFloatValue = f23;
                                j = j2;
                            }
                            obj = listT0;
                        } else {
                            f14 = 1.0f;
                            obj = null;
                        }
                        if (obj != null) {
                            objO5 = obj;
                        }
                        wceVar2.R0(objO5);
                    } else {
                        f14 = 1.0f;
                    }
                    objO5 = y9a.b;
                    wceVar2.R0(objO5);
                } else {
                    f14 = 1.0f;
                }
                list = (List) objO5;
                zH3 = wceVar2.h(list);
                objO6 = wceVar2.o0();
                if (zH3 || objO6 == pk5Var) {
                    List list2 = list;
                    arrayList = new ArrayList(jz4.q(10, list2));
                    it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new z1o(((zis) it.next()).c()));
                    }
                    objO6 = isg.c0(arrayList);
                    wceVar2.R0(objO6);
                }
                tfg tfgVar4 = (tfg) objO6;
                j13 j13Var = (j13) g13Var6.a;
                j13Var.getClass();
                wceVar2.F0(-1729712683);
                b05Var = new b05(j13Var.b.a(wceVar2, 0).a);
                wceVar2.w(false);
                j13 j13Var2 = (j13) g13Var6.a;
                j13Var2.getClass();
                wceVar2.F0(1488303828);
                b05Var2 = new b05(vz4.c(j13Var2.c.a(wceVar2, 0).a, j13Var2.d));
                wceVar2.w(false);
                boolean zI2 = wceVar2.i(z2);
                if (i19 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zI2 | z14;
                objO7 = wceVar2.o0();
                if (z15 || objO7 == pk5Var) {
                    objO7 = b.d(Boolean.FALSE, vlfVar);
                    wceVar2.R0(objO7);
                }
                uhlVar2 = (uhl) objO7;
                if (f13Var4 != 0 || (zyuVar = f13Var4.a) == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(zyuVar.f());
                }
                Boolean bool = (Boolean) uhlVar2.getValue();
                bool.getClass();
                if ((r50 & 29360128) == 8388608) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zH4 = z16 | wceVar2.h(uhlVar2);
                objO8 = wceVar2.o0();
                if (zH4 || objO8 == pk5Var) {
                    objO8 = new yu1((Object) f13Var4, (Object) uhlVar2, (Continuation) null, (byte) 28);
                    wceVar2.R0(objO8);
                }
                isg.m(numValueOf, bool, (Function2) objO8, wceVar2);
                int[] iArr = w03.a;
                i20 = iArr[q03Var4.ordinal()];
                if (i20 != 1) {
                    i21 = 2;
                    if (i20 == 2) {
                        k530.a();
                        return;
                    }
                    i22 = 200;
                } else {
                    i21 = 2;
                    i22 = 500;
                }
                if (((bhw) uhlVar.getValue()) == null) {
                    f17 = 0.0f;
                } else {
                    f17 = f14;
                }
                if (((bhw) uhlVar.getValue()) == null) {
                    te1VarO0 = uq50.a0();
                } else {
                    te1VarO0 = uq50.o0(i22, 0, wx9.d, i21);
                }
                f18 = f14;
                w5xVarB = ub1.b(f17, te1VarO0, null, wceVar2, 0, 28);
                l7lVar = l7l.b;
                o7l o7lVarE = phw.e(l7lVar, f18);
                if (((bhw) uhlVar.getValue()) == null) {
                    f19 = 0.0f;
                } else {
                    f19 = f18;
                }
                o7l o7lVarK = a930.k(o7lVarE, f19);
                if (f13Var4 != 0) {
                    i23 = 0;
                    o7lVarQ = szr.Q(l7lVar, f13Var4.a, true, false);
                    if (o7lVarQ == null) {
                    }
                    o7l o7lVarD = o7lVarK.d(o7lVarQ);
                    idu iduVarA = hdu.a(al6.b, jy9.l, wceVar2, i23);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarD);
                    jk5.j0.getClass();
                    vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar2, iduVarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                    Integer numValueOf2 = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar2, numValueOf2, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar2, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                    e78.d(wceVar2, phw.r(l7lVar, f21));
                    f13 f13Var6 = f13Var4;
                    o7l o7lVarC2 = phw.c(l7lVar, 1.0f);
                    fp9Var = (fp9) w5xVar3.getValue();
                    if (fp9Var != null || (uvhVar = phw.r(l7lVar, fp9Var.b)) == null) {
                        uvhVar = new uvh(1.0f, true);
                    }
                    o7l o7lVarD2 = o7lVarC2.d(uvhVar);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                    int iHashCode3 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, o7lVarD2);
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
                    o7l o7lVarB = phd.b(1.0f, phw.e(l7lVar, 1.0f), true);
                    y03 y03Var = new y03(function1, list, (byte) 0);
                    msq msqVar = owx.a;
                    o7l o7lVarD3 = o7lVarB.d(new mwx(list, function1, null, y03Var, 4));
                    i24 = iArr[q03Var4.ordinal()];
                    if (i24 != 1) {
                        wceVar2.F0(-1277355124);
                        zH5 = wceVar2.h(w5xVarB);
                        objO9 = wceVar2.o0();
                        if (!zH5 || objO9 == pk5Var) {
                            z17 = false;
                            objO9 = new u03(w5xVarB, 0 == true ? 1 : 0);
                            wceVar2.R0(objO9);
                        } else {
                            z17 = false;
                        }
                        o7lVarZ = ln1.Z(l7lVar, (Function1) objO9);
                        wceVar2.w(z17);
                    } else {
                        if (i24 == 2) {
                            throw yjx.p(wceVar2, -1277358191, false);
                        }
                        wceVar2.F0(-1277347034);
                        wceVar2.w(false);
                        o7lVarZ = a930.k(l7lVar, ((Number) w5xVarB.getValue()).floatValue());
                    }
                    o7l o7lVarD4 = o7lVarD3.d(o7lVarZ);
                    boolean zH9 = wceVar2.h(w5xVar3) | wceVar2.h(uhlVar) | wceVar2.j(list);
                    if ((i14 & SyslogConstants.LOG_ALERT) == i17) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zJ = zH9 | z18 | wceVar2.j(b05Var) | wceVar2.j(b05Var2);
                    objO10 = wceVar2.o0();
                    if (!zJ || objO10 == pk5Var) {
                        uhlVar3 = uhlVar;
                        objO10 = new nw1((byte) 2, num, w5xVar3, uhlVar3, list, b05Var, b05Var2, false);
                        wceVar2.R0(objO10);
                    } else {
                        uhlVar3 = uhlVar;
                    }
                    o41.a(0, wceVar2, o7lVarD4, (Function1) objO10);
                    g13Var5 = g13Var6;
                    int i30 = r50 >> 18;
                    i25 = i30 & 7168;
                    float f24 = f12;
                    baj.M(tfgVar4, tfgVar, r03Var, g13Var5, f24, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, g13Var5.b.c, 0.0f, 0.0f, 13), ((Number) w5xVarB.getValue()).floatValue(), wceVar2, ((r50 << 3) & SyslogConstants.LOG_ALERT) | (i30 & 896) | i25 | (r50 & 57344));
                    wceVar2.w(true);
                    e78.d(wceVar2, phw.r(l7lVar, f20));
                    wceVar2.w(true);
                    bhwVar2 = (bhw) uhlVar3.getValue();
                    if (bhwVar2 == null) {
                        wceVar2.F0(1838166528);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1838166529);
                        scj.s(tfgVar2, ((Number) w5xVar.getValue()).floatValue(), bhwVar2.a, g13Var5, phw.d(l7lVar, 1.0f), ((Number) w5xVarB.getValue()).floatValue(), wceVar2, ((i15 >> 3) & 14) | 24576 | i25);
                        g13Var5 = g13Var5;
                        Unit unit = Unit.a;
                        wceVar2.w(false);
                    }
                    wceVar2.w(true);
                    f13Var3 = f13Var6;
                    g13Var2 = g13Var5;
                    wceVar = wceVar2;
                    f9 = f24;
                    f7 = f20;
                    q03Var2 = q03Var4;
                    f8 = f21;
                } else {
                    i23 = 0;
                }
                o7lVarQ = l7lVar;
                o7l o7lVarD5 = o7lVarK.d(o7lVarQ);
                idu iduVarA2 = hdu.a(al6.b, jy9.l, wceVar2, i23);
                int iHashCode4 = Long.hashCode(wceVar2.T);
                q2q q2qVarP4 = wceVar2.p();
                o7l o7lVarF4 = e78.F(wceVar2, o7lVarD5);
                jk5.j0.getClass();
                vuhVar2 = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar2);
                } else {
                    wceVar2.U0();
                }
                wa1 wa1Var5 = ik5.g;
                h7z.f(wceVar2, iduVarA2, wa1Var5);
                wa1 wa1Var6 = ik5.f;
                h7z.f(wceVar2, q2qVarP4, wa1Var6);
                Integer numValueOf3 = Integer.valueOf(iHashCode4);
                wa1 wa1Var7 = ik5.j;
                h7z.b(wceVar2, numValueOf3, wa1Var7);
                qa0 qa0Var2 = ik5.k;
                h7z.e(wceVar2, qa0Var2);
                wa1 wa1Var8 = ik5.d;
                h7z.f(wceVar2, o7lVarF4, wa1Var8);
                e78.d(wceVar2, phw.r(l7lVar, f21));
                f13 f13Var7 = f13Var4;
                o7l o7lVarC3 = phw.c(l7lVar, 1.0f);
                fp9Var = (fp9) w5xVar3.getValue();
                if (fp9Var != null) {
                    uvhVar = new uvh(1.0f, true);
                } else {
                    uvhVar = new uvh(1.0f, true);
                }
                o7l o7lVarD6 = o7lVarC3.d(uvhVar);
                x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
                int iHashCode5 = Long.hashCode(wceVar2.T);
                q2q q2qVarP5 = wceVar2.p();
                o7l o7lVarF5 = e78.F(wceVar2, o7lVarD6);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar2);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, x05VarA2, wa1Var5);
                h7z.f(wceVar2, q2qVarP5, wa1Var6);
                u.A(iHashCode5, wceVar2, wa1Var7, wceVar2, qa0Var2);
                h7z.f(wceVar2, o7lVarF5, wa1Var8);
                o7l o7lVarB2 = phd.b(1.0f, phw.e(l7lVar, 1.0f), true);
                y03 y03Var2 = new y03(function1, list, (byte) 0);
                msq msqVar2 = owx.a;
                o7l o7lVarD7 = o7lVarB2.d(new mwx(list, function1, null, y03Var2, 4));
                i24 = iArr[q03Var4.ordinal()];
                if (i24 != 1) {
                    wceVar2.F0(-1277355124);
                    zH5 = wceVar2.h(w5xVarB);
                    objO9 = wceVar2.o0();
                    if (zH5) {
                        z17 = false;
                        objO9 = new u03(w5xVarB, 0 == true ? 1 : 0);
                        wceVar2.R0(objO9);
                    } else {
                        z17 = false;
                        objO9 = new u03(w5xVarB, 0 == true ? 1 : 0);
                        wceVar2.R0(objO9);
                    }
                    o7lVarZ = ln1.Z(l7lVar, (Function1) objO9);
                    wceVar2.w(z17);
                } else {
                    if (i24 == 2) {
                        throw yjx.p(wceVar2, -1277358191, false);
                    }
                    wceVar2.F0(-1277347034);
                    wceVar2.w(false);
                    o7lVarZ = a930.k(l7lVar, ((Number) w5xVarB.getValue()).floatValue());
                }
                o7l o7lVarD8 = o7lVarD7.d(o7lVarZ);
                boolean zH10 = wceVar2.h(w5xVar3) | wceVar2.h(uhlVar) | wceVar2.j(list);
                if ((i14 & SyslogConstants.LOG_ALERT) == i17) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zJ = zH10 | z18 | wceVar2.j(b05Var) | wceVar2.j(b05Var2);
                objO10 = wceVar2.o0();
                if (zJ) {
                    uhlVar3 = uhlVar;
                    objO10 = new nw1((byte) 2, num, w5xVar3, uhlVar3, list, b05Var, b05Var2, false);
                    wceVar2.R0(objO10);
                } else {
                    uhlVar3 = uhlVar;
                    objO10 = new nw1((byte) 2, num, w5xVar3, uhlVar3, list, b05Var, b05Var2, false);
                    wceVar2.R0(objO10);
                }
                o41.a(0, wceVar2, o7lVarD8, (Function1) objO10);
                g13Var5 = g13Var6;
                int i31 = r50 >> 18;
                i25 = i31 & 7168;
                float f25 = f12;
                baj.M(tfgVar4, tfgVar, r03Var, g13Var5, f25, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, g13Var5.b.c, 0.0f, 0.0f, 13), ((Number) w5xVarB.getValue()).floatValue(), wceVar2, ((r50 << 3) & SyslogConstants.LOG_ALERT) | (i31 & 896) | i25 | (r50 & 57344));
                wceVar2.w(true);
                e78.d(wceVar2, phw.r(l7lVar, f20));
                wceVar2.w(true);
                bhwVar2 = (bhw) uhlVar3.getValue();
                if (bhwVar2 == null) {
                    wceVar2.F0(1838166528);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1838166529);
                    scj.s(tfgVar2, ((Number) w5xVar.getValue()).floatValue(), bhwVar2.a, g13Var5, phw.d(l7lVar, 1.0f), ((Number) w5xVarB.getValue()).floatValue(), wceVar2, ((i15 >> 3) & 14) | 24576 | i25);
                    g13Var5 = g13Var5;
                    Unit unit2 = Unit.a;
                    wceVar2.w(false);
                }
                wceVar2.w(true);
                f13Var3 = f13Var7;
                g13Var2 = g13Var5;
                wceVar = wceVar2;
                f9 = f25;
                f7 = f20;
                q03Var2 = q03Var4;
                f8 = f21;
            } else {
                wceVar2.w0();
                f7 = f4;
                g13Var2 = g13Var;
                q03Var2 = q03Var;
                wceVar = wceVar2;
                f13Var3 = f13Var2;
                f8 = f6;
                f9 = f5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: v03
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iI0 = p45.i0(i | 1);
                        int iI1 = p45.i0(i2);
                        this.b.a(tfgVar, tfgVar2, o7lVar, f, f9, f8, f7, f13Var3, r03Var, g13Var2, q03Var2, num, function1, (rk5) obj2, iI0, iI1, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i28 |= 24576;
        f5 = f2;
        i4 = i3 & 32;
        if (i4 != 0) {
            i28 |= 196608;
            f6 = f3;
        } else {
            f6 = f3;
            if ((i & 196608) == 0) {
                if (wceVar2.e(f6)) {
                    i5 = 131072;
                } else {
                    i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i28 |= i5;
            }
        }
        i6 = i3 & 64;
        if (i6 != 0) {
            i28 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (wceVar2.e(f4)) {
                i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i7 = 524288;
            }
            i28 |= i7;
        }
        i8 = i3 & 128;
        if (i8 != 0) {
            i28 |= 12582912;
            f13Var2 = f13Var;
        } else {
            f13Var2 = f13Var;
            if ((i & 12582912) == 0) {
                if (wceVar2.h(f13Var2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i28 |= i9;
            }
        }
        if ((i & 100663296) != 0) {
            if (r03Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = r03Var.ordinal();
            }
            if (wceVar2.f(iOrdinal)) {
                i27 = 67108864;
            } else {
                i27 = 33554432;
            }
            i28 |= i27;
        }
        if ((i & 805306368) == 0) {
            i10 = i28 | (((i3 & 512) == 0 || !wceVar2.h(g13Var)) ? 268435456 : 536870912);
        } else {
            i10 = i28;
        }
        i11 = i3 & 1024;
        if (i11 != 0) {
            i12 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (wceVar2.f(q03Var != null ? q03Var.ordinal() : -1)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i2 | i13;
        } else {
            i12 = i2;
        }
        if ((i2 & 48) != 0) {
            if (wceVar2.h(num)) {
                i26 = 32;
            } else {
                i26 = 16;
            }
            i12 |= i26;
        }
        if ((i2 & 384) == 0) {
            i12 |= wceVar2.j(function1) ? 256 : 128;
        }
        i14 = i12;
        if ((i10 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (wceVar2.t0(i10 & 1, z)) {
            wceVar2.y0();
            if ((i & 1) != 0) {
                if (i29 != 0) {
                    f10 = 4.0f;
                } else {
                    f10 = f5;
                }
                if (i4 != 0) {
                    f6 = 0.0f;
                }
                if (i6 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i8 != 0) {
                    f13Var2 = null;
                }
                if ((i3 & 512) != 0) {
                    g13Var3 = g13.e;
                    i10 &= -1879048193;
                } else {
                    g13Var3 = g13Var;
                }
                if (i11 != 0) {
                    q03Var3 = q03.RevealBottomToTop;
                } else {
                    q03Var3 = q03Var;
                }
                f13 f13Var8 = f13Var2;
                f12 = f10;
                f13Var4 = f13Var8;
                q03Var4 = q03Var3;
                g13Var4 = g13Var3;
            } else {
                if (i29 != 0) {
                    f10 = 4.0f;
                } else {
                    f10 = f5;
                }
                if (i4 != 0) {
                    f6 = 0.0f;
                }
                if (i6 != 0) {
                    f11 = 0.0f;
                } else {
                    f11 = f4;
                }
                if (i8 != 0) {
                    f13Var2 = null;
                }
                if ((i3 & 512) != 0) {
                    g13Var3 = g13.e;
                    i10 &= -1879048193;
                } else {
                    g13Var3 = g13Var;
                }
                if (i11 != 0) {
                    q03Var3 = q03.RevealBottomToTop;
                } else {
                    q03Var3 = q03Var;
                }
                f13 f13Var9 = f13Var2;
                f12 = f10;
                f13Var4 = f13Var9;
                q03Var4 = q03Var3;
                g13Var4 = g13Var3;
            }
            i15 = i10;
            wceVar2.x();
            strResolve = l8.BarGraph.resolve(wceVar2, 6);
            zH = wceVar2.h(strResolve);
            objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (zH) {
                objO0 = new uk(strResolve, (byte) 6);
                wceVar2.R0(objO0);
            } else {
                objO0 = new uk(strResolve, (byte) 6);
                wceVar2.R0(objO0);
            }
            o7l o7lVarC4 = yhv.c(o7lVar, true, (Function1) objO0);
            mok mokVarC2 = rj3.c(jy9.c, false);
            g13 g13Var7 = g13Var4;
            float f26 = f11;
            int iHashCode6 = Long.hashCode(wceVar2.T);
            q2q q2qVarP6 = wceVar2.p();
            o7l o7lVarF6 = e78.F(wceVar2, o7lVarC4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC2, ik5.g);
            h7z.f(wceVar2, q2qVarP6, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode6), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF6, ik5.d);
            if (f13Var4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            i16 = i15 & 14;
            if (i16 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zI3 = z3 | wceVar2.i(z2);
            if ((i15 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zI3 | z4;
            objO1 = wceVar2.o0();
            if (z5) {
                objO1 = b.d(null, vlfVar);
                wceVar2.R0(objO1);
            } else {
                objO1 = b.d(null, vlfVar);
                wceVar2.R0(objO1);
            }
            uhlVar = (uhl) objO1;
            j39Var = (j39) wceVar2.n(lm5.h);
            fX0 = j39Var.x0(f);
            if (f13Var4 != 0) {
                fValueOf = Float.valueOf(j39Var.x0(8.0f));
            } else {
                fValueOf = null;
            }
            if (i16 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z110 = z6;
            float f27 = f6;
            if ((i15 & SyslogConstants.LOG_ALERT) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z110 | z7;
            objO2 = wceVar2.o0();
            if (z8) {
                objO2 = pqw.b(new pb(tfgVar, tfgVar2, (byte) 18));
                wceVar2.R0(objO2);
            } else {
                objO2 = pqw.b(new pb(tfgVar, tfgVar2, (byte) 18));
                wceVar2.R0(objO2);
            }
            w5xVar = (w5x) objO2;
            boolean zH11 = wceVar2.h((bhw) uhlVar.getValue()) | wceVar2.e(fX0);
            if (i16 == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            zH2 = zH11 | z9 | wceVar2.h(fValueOf);
            objO3 = wceVar2.o0();
            if (zH2) {
                objO3 = pqw.b(new s03(uhlVar, fX0, tfgVar, fValueOf));
                wceVar2.R0(objO3);
            } else {
                objO3 = pqw.b(new s03(uhlVar, fX0, tfgVar, fValueOf));
                wceVar2.R0(objO3);
            }
            w5xVar2 = (w5x) objO3;
            boolean zH12 = wceVar2.h((Float) w5xVar2.getValue()) | wceVar2.h(fValueOf) | wceVar2.e(fX0);
            if (i16 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zH12 | z10;
            objO4 = wceVar2.o0();
            if (z11) {
                f13 = fX0;
                i17 = 32;
                i18 = 4;
                i19 = i16;
                tfgVar3 = tfgVar;
                objO4 = pqw.b(new t03((byte) 0, f13, w5xVar2, fValueOf, j39Var, tfgVar3));
                wceVar2.R0(objO4);
            } else {
                f13 = fX0;
                i17 = 32;
                i18 = 4;
                i19 = i16;
                tfgVar3 = tfgVar;
                objO4 = pqw.b(new t03((byte) 0, f13, w5xVar2, fValueOf, j39Var, tfgVar3));
                wceVar2.R0(objO4);
            }
            w5xVar3 = (w5x) objO4;
            boolean zH13 = wceVar2.h((bhw) uhlVar.getValue()) | wceVar2.h((Float) w5xVar2.getValue());
            if (i19 == i18) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = zH13 | z12;
            objO5 = wceVar2.o0();
            if (z13) {
                bhwVar = (bhw) uhlVar.getValue();
                if (bhwVar != null) {
                    j = bhwVar.a;
                    f15 = (Float) w5xVar2.getValue();
                    if (f15 != null) {
                        fFloatValue = f15.floatValue();
                        listT0 = y9a.b;
                        f14 = 1.0f;
                        while (r4.hasNext()) {
                            fFloatValue2 = ((Number) w5xVar.getValue()).floatValue();
                            if (fFloatValue2 == 0.0f) {
                                h13Var.getClass();
                                j2 = j;
                                fIntBitsToFloat = 0.0f;
                            } else {
                                j2 = j;
                                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L)) * (1.0f - (h13Var.a / fFloatValue2));
                            }
                            zisVar = (zis) CollectionsKt.f0(listT0);
                            if (zisVar != null) {
                                f16 = zisVar.c + f13;
                            } else {
                                f16 = 0.0f;
                            }
                            float f28 = fIntBitsToFloat;
                            float f29 = fFloatValue;
                            listT0 = CollectionsKt.t0(listT0, cn1.e((((long) Float.floatToRawIntBits(f16)) << i17) | (((long) Float.floatToRawIntBits(f28)) & 4294967295L), (((long) Float.floatToRawIntBits(f29)) << i17) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) - f28)) & 4294967295L)));
                            f13 = f13;
                            fFloatValue = f29;
                            j = j2;
                        }
                        obj = listT0;
                    } else {
                        f14 = 1.0f;
                        obj = null;
                    }
                    if (obj != null) {
                        objO5 = obj;
                    }
                    wceVar2.R0(objO5);
                } else {
                    f14 = 1.0f;
                }
                objO5 = y9a.b;
                wceVar2.R0(objO5);
            } else {
                bhwVar = (bhw) uhlVar.getValue();
                if (bhwVar != null) {
                    j = bhwVar.a;
                    f15 = (Float) w5xVar2.getValue();
                    if (f15 != null) {
                        fFloatValue = f15.floatValue();
                        listT0 = y9a.b;
                        f14 = 1.0f;
                        while (r4.hasNext()) {
                            fFloatValue2 = ((Number) w5xVar.getValue()).floatValue();
                            if (fFloatValue2 == 0.0f) {
                                h13Var.getClass();
                                j2 = j;
                                fIntBitsToFloat = 0.0f;
                            } else {
                                j2 = j;
                                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L)) * (1.0f - (h13Var.a / fFloatValue2));
                            }
                            zisVar = (zis) CollectionsKt.f0(listT0);
                            if (zisVar != null) {
                                f16 = zisVar.c + f13;
                            } else {
                                f16 = 0.0f;
                            }
                            float f210 = fIntBitsToFloat;
                            float f211 = fFloatValue;
                            listT0 = CollectionsKt.t0(listT0, cn1.e((((long) Float.floatToRawIntBits(f16)) << i17) | (((long) Float.floatToRawIntBits(f210)) & 4294967295L), (((long) Float.floatToRawIntBits(f211)) << i17) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) - f210)) & 4294967295L)));
                            f13 = f13;
                            fFloatValue = f211;
                            j = j2;
                        }
                        obj = listT0;
                    } else {
                        f14 = 1.0f;
                        obj = null;
                    }
                    if (obj != null) {
                        objO5 = obj;
                    }
                    wceVar2.R0(objO5);
                } else {
                    f14 = 1.0f;
                }
                objO5 = y9a.b;
                wceVar2.R0(objO5);
            }
            list = (List) objO5;
            zH3 = wceVar2.h(list);
            objO6 = wceVar2.o0();
            if (zH3) {
                List list3 = list;
                arrayList = new ArrayList(jz4.q(10, list3));
                it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(new z1o(((zis) it.next()).c()));
                }
                objO6 = isg.c0(arrayList);
                wceVar2.R0(objO6);
            } else {
                List list4 = list;
                arrayList = new ArrayList(jz4.q(10, list4));
                it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(new z1o(((zis) it.next()).c()));
                }
                objO6 = isg.c0(arrayList);
                wceVar2.R0(objO6);
            }
            tfg tfgVar5 = (tfg) objO6;
            j13 j13Var3 = (j13) g13Var7.a;
            j13Var3.getClass();
            wceVar2.F0(-1729712683);
            b05Var = new b05(j13Var3.b.a(wceVar2, 0).a);
            wceVar2.w(false);
            j13 j13Var4 = (j13) g13Var7.a;
            j13Var4.getClass();
            wceVar2.F0(1488303828);
            b05Var2 = new b05(vz4.c(j13Var4.c.a(wceVar2, 0).a, j13Var4.d));
            wceVar2.w(false);
            boolean zI4 = wceVar2.i(z2);
            if (i19 == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zI4 | z14;
            objO7 = wceVar2.o0();
            if (z15) {
                objO7 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO7);
            } else {
                objO7 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO7);
            }
            uhlVar2 = (uhl) objO7;
            if (f13Var4 != 0) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            Boolean bool2 = (Boolean) uhlVar2.getValue();
            bool2.getClass();
            if ((r50 & 29360128) == 8388608) {
                z16 = true;
            } else {
                z16 = false;
            }
            zH4 = z16 | wceVar2.h(uhlVar2);
            objO8 = wceVar2.o0();
            if (zH4) {
                objO8 = new yu1((Object) f13Var4, (Object) uhlVar2, (Continuation) null, (byte) 28);
                wceVar2.R0(objO8);
            } else {
                objO8 = new yu1((Object) f13Var4, (Object) uhlVar2, (Continuation) null, (byte) 28);
                wceVar2.R0(objO8);
            }
            isg.m(numValueOf, bool2, (Function2) objO8, wceVar2);
            int[] iArr2 = w03.a;
            i20 = iArr2[q03Var4.ordinal()];
            if (i20 != 1) {
                i21 = 2;
                if (i20 == 2) {
                    k530.a();
                    return;
                }
                i22 = 200;
            } else {
                i21 = 2;
                i22 = 500;
            }
            if (((bhw) uhlVar.getValue()) == null) {
                f17 = 0.0f;
            } else {
                f17 = f14;
            }
            if (((bhw) uhlVar.getValue()) == null) {
                te1VarO0 = uq50.a0();
            } else {
                te1VarO0 = uq50.o0(i22, 0, wx9.d, i21);
            }
            f18 = f14;
            w5xVarB = ub1.b(f17, te1VarO0, null, wceVar2, 0, 28);
            l7lVar = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar, f18);
            if (((bhw) uhlVar.getValue()) == null) {
                f19 = 0.0f;
            } else {
                f19 = f18;
            }
            o7l o7lVarK2 = a930.k(o7lVarE2, f19);
            if (f13Var4 != 0) {
                i23 = 0;
                o7lVarQ = szr.Q(l7lVar, f13Var4.a, true, false);
                if (o7lVarQ == null) {
                }
                o7l o7lVarD9 = o7lVarK2.d(o7lVarQ);
                idu iduVarA3 = hdu.a(al6.b, jy9.l, wceVar2, i23);
                int iHashCode7 = Long.hashCode(wceVar2.T);
                q2q q2qVarP7 = wceVar2.p();
                o7l o7lVarF7 = e78.F(wceVar2, o7lVarD9);
                jk5.j0.getClass();
                vuhVar2 = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar2);
                } else {
                    wceVar2.U0();
                }
                wa1 wa1Var9 = ik5.g;
                h7z.f(wceVar2, iduVarA3, wa1Var9);
                wa1 wa1Var10 = ik5.f;
                h7z.f(wceVar2, q2qVarP7, wa1Var10);
                Integer numValueOf4 = Integer.valueOf(iHashCode7);
                wa1 wa1Var11 = ik5.j;
                h7z.b(wceVar2, numValueOf4, wa1Var11);
                qa0 qa0Var3 = ik5.k;
                h7z.e(wceVar2, qa0Var3);
                wa1 wa1Var12 = ik5.d;
                h7z.f(wceVar2, o7lVarF7, wa1Var12);
                e78.d(wceVar2, phw.r(l7lVar, f27));
                f13 f13Var10 = f13Var4;
                o7l o7lVarC5 = phw.c(l7lVar, 1.0f);
                fp9Var = (fp9) w5xVar3.getValue();
                if (fp9Var != null) {
                    uvhVar = new uvh(1.0f, true);
                } else {
                    uvhVar = new uvh(1.0f, true);
                }
                o7l o7lVarD10 = o7lVarC5.d(uvhVar);
                x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar2, 0);
                int iHashCode8 = Long.hashCode(wceVar2.T);
                q2q q2qVarP8 = wceVar2.p();
                o7l o7lVarF8 = e78.F(wceVar2, o7lVarD10);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar2);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, x05VarA3, wa1Var9);
                h7z.f(wceVar2, q2qVarP8, wa1Var10);
                u.A(iHashCode8, wceVar2, wa1Var11, wceVar2, qa0Var3);
                h7z.f(wceVar2, o7lVarF8, wa1Var12);
                o7l o7lVarB3 = phd.b(1.0f, phw.e(l7lVar, 1.0f), true);
                y03 y03Var3 = new y03(function1, list, (byte) 0);
                msq msqVar3 = owx.a;
                o7l o7lVarD11 = o7lVarB3.d(new mwx(list, function1, null, y03Var3, 4));
                i24 = iArr2[q03Var4.ordinal()];
                if (i24 != 1) {
                    wceVar2.F0(-1277355124);
                    zH5 = wceVar2.h(w5xVarB);
                    objO9 = wceVar2.o0();
                    if (zH5) {
                        z17 = false;
                        objO9 = new u03(w5xVarB, 0 == true ? 1 : 0);
                        wceVar2.R0(objO9);
                    } else {
                        z17 = false;
                        objO9 = new u03(w5xVarB, 0 == true ? 1 : 0);
                        wceVar2.R0(objO9);
                    }
                    o7lVarZ = ln1.Z(l7lVar, (Function1) objO9);
                    wceVar2.w(z17);
                } else {
                    if (i24 == 2) {
                        throw yjx.p(wceVar2, -1277358191, false);
                    }
                    wceVar2.F0(-1277347034);
                    wceVar2.w(false);
                    o7lVarZ = a930.k(l7lVar, ((Number) w5xVarB.getValue()).floatValue());
                }
                o7l o7lVarD12 = o7lVarD11.d(o7lVarZ);
                boolean zH14 = wceVar2.h(w5xVar3) | wceVar2.h(uhlVar) | wceVar2.j(list);
                if ((i14 & SyslogConstants.LOG_ALERT) == i17) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zJ = zH14 | z18 | wceVar2.j(b05Var) | wceVar2.j(b05Var2);
                objO10 = wceVar2.o0();
                if (zJ) {
                    uhlVar3 = uhlVar;
                    objO10 = new nw1((byte) 2, num, w5xVar3, uhlVar3, list, b05Var, b05Var2, false);
                    wceVar2.R0(objO10);
                } else {
                    uhlVar3 = uhlVar;
                    objO10 = new nw1((byte) 2, num, w5xVar3, uhlVar3, list, b05Var, b05Var2, false);
                    wceVar2.R0(objO10);
                }
                o41.a(0, wceVar2, o7lVarD12, (Function1) objO10);
                g13Var5 = g13Var7;
                int i32 = r50 >> 18;
                i25 = i32 & 7168;
                float f212 = f12;
                baj.M(tfgVar5, tfgVar, r03Var, g13Var5, f212, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, g13Var5.b.c, 0.0f, 0.0f, 13), ((Number) w5xVarB.getValue()).floatValue(), wceVar2, ((r50 << 3) & SyslogConstants.LOG_ALERT) | (i32 & 896) | i25 | (r50 & 57344));
                wceVar2.w(true);
                e78.d(wceVar2, phw.r(l7lVar, f26));
                wceVar2.w(true);
                bhwVar2 = (bhw) uhlVar3.getValue();
                if (bhwVar2 == null) {
                    wceVar2.F0(1838166528);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1838166529);
                    scj.s(tfgVar2, ((Number) w5xVar.getValue()).floatValue(), bhwVar2.a, g13Var5, phw.d(l7lVar, 1.0f), ((Number) w5xVarB.getValue()).floatValue(), wceVar2, ((i15 >> 3) & 14) | 24576 | i25);
                    g13Var5 = g13Var5;
                    Unit unit3 = Unit.a;
                    wceVar2.w(false);
                }
                wceVar2.w(true);
                f13Var3 = f13Var10;
                g13Var2 = g13Var5;
                wceVar = wceVar2;
                f9 = f212;
                f7 = f26;
                q03Var2 = q03Var4;
                f8 = f27;
            } else {
                i23 = 0;
            }
            o7lVarQ = l7lVar;
            o7l o7lVarD13 = o7lVarK2.d(o7lVarQ);
            idu iduVarA4 = hdu.a(al6.b, jy9.l, wceVar2, i23);
            int iHashCode9 = Long.hashCode(wceVar2.T);
            q2q q2qVarP9 = wceVar2.p();
            o7l o7lVarF9 = e78.F(wceVar2, o7lVarD13);
            jk5.j0.getClass();
            vuhVar2 = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar2);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var13 = ik5.g;
            h7z.f(wceVar2, iduVarA4, wa1Var13);
            wa1 wa1Var14 = ik5.f;
            h7z.f(wceVar2, q2qVarP9, wa1Var14);
            Integer numValueOf5 = Integer.valueOf(iHashCode9);
            wa1 wa1Var15 = ik5.j;
            h7z.b(wceVar2, numValueOf5, wa1Var15);
            qa0 qa0Var4 = ik5.k;
            h7z.e(wceVar2, qa0Var4);
            wa1 wa1Var16 = ik5.d;
            h7z.f(wceVar2, o7lVarF9, wa1Var16);
            e78.d(wceVar2, phw.r(l7lVar, f27));
            f13 f13Var11 = f13Var4;
            o7l o7lVarC6 = phw.c(l7lVar, 1.0f);
            fp9Var = (fp9) w5xVar3.getValue();
            if (fp9Var != null) {
                uvhVar = new uvh(1.0f, true);
            } else {
                uvhVar = new uvh(1.0f, true);
            }
            o7l o7lVarD14 = o7lVarC6.d(uvhVar);
            x05 x05VarA4 = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode10 = Long.hashCode(wceVar2.T);
            q2q q2qVarP10 = wceVar2.p();
            o7l o7lVarF10 = e78.F(wceVar2, o7lVarD14);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar2);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA4, wa1Var13);
            h7z.f(wceVar2, q2qVarP10, wa1Var14);
            u.A(iHashCode10, wceVar2, wa1Var15, wceVar2, qa0Var4);
            h7z.f(wceVar2, o7lVarF10, wa1Var16);
            o7l o7lVarB4 = phd.b(1.0f, phw.e(l7lVar, 1.0f), true);
            y03 y03Var4 = new y03(function1, list, (byte) 0);
            msq msqVar4 = owx.a;
            o7l o7lVarD15 = o7lVarB4.d(new mwx(list, function1, null, y03Var4, 4));
            i24 = iArr2[q03Var4.ordinal()];
            if (i24 != 1) {
                wceVar2.F0(-1277355124);
                zH5 = wceVar2.h(w5xVarB);
                objO9 = wceVar2.o0();
                if (zH5) {
                    z17 = false;
                    objO9 = new u03(w5xVarB, 0 == true ? 1 : 0);
                    wceVar2.R0(objO9);
                } else {
                    z17 = false;
                    objO9 = new u03(w5xVarB, 0 == true ? 1 : 0);
                    wceVar2.R0(objO9);
                }
                o7lVarZ = ln1.Z(l7lVar, (Function1) objO9);
                wceVar2.w(z17);
            } else {
                if (i24 == 2) {
                    throw yjx.p(wceVar2, -1277358191, false);
                }
                wceVar2.F0(-1277347034);
                wceVar2.w(false);
                o7lVarZ = a930.k(l7lVar, ((Number) w5xVarB.getValue()).floatValue());
            }
            o7l o7lVarD16 = o7lVarD15.d(o7lVarZ);
            boolean zH15 = wceVar2.h(w5xVar3) | wceVar2.h(uhlVar) | wceVar2.j(list);
            if ((i14 & SyslogConstants.LOG_ALERT) == i17) {
                z18 = true;
            } else {
                z18 = false;
            }
            zJ = zH15 | z18 | wceVar2.j(b05Var) | wceVar2.j(b05Var2);
            objO10 = wceVar2.o0();
            if (zJ) {
                uhlVar3 = uhlVar;
                objO10 = new nw1((byte) 2, num, w5xVar3, uhlVar3, list, b05Var, b05Var2, false);
                wceVar2.R0(objO10);
            } else {
                uhlVar3 = uhlVar;
                objO10 = new nw1((byte) 2, num, w5xVar3, uhlVar3, list, b05Var, b05Var2, false);
                wceVar2.R0(objO10);
            }
            o41.a(0, wceVar2, o7lVarD16, (Function1) objO10);
            g13Var5 = g13Var7;
            int i33 = r50 >> 18;
            i25 = i33 & 7168;
            float f213 = f12;
            baj.M(tfgVar5, tfgVar, r03Var, g13Var5, f213, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, g13Var5.b.c, 0.0f, 0.0f, 13), ((Number) w5xVarB.getValue()).floatValue(), wceVar2, ((r50 << 3) & SyslogConstants.LOG_ALERT) | (i33 & 896) | i25 | (r50 & 57344));
            wceVar2.w(true);
            e78.d(wceVar2, phw.r(l7lVar, f26));
            wceVar2.w(true);
            bhwVar2 = (bhw) uhlVar3.getValue();
            if (bhwVar2 == null) {
                wceVar2.F0(1838166528);
                wceVar2.w(false);
            } else {
                wceVar2.F0(1838166529);
                scj.s(tfgVar2, ((Number) w5xVar.getValue()).floatValue(), bhwVar2.a, g13Var5, phw.d(l7lVar, 1.0f), ((Number) w5xVarB.getValue()).floatValue(), wceVar2, ((i15 >> 3) & 14) | 24576 | i25);
                g13Var5 = g13Var5;
                Unit unit4 = Unit.a;
                wceVar2.w(false);
            }
            wceVar2.w(true);
            f13Var3 = f13Var11;
            g13Var2 = g13Var5;
            wceVar = wceVar2;
            f9 = f213;
            f7 = f26;
            q03Var2 = q03Var4;
            f8 = f27;
        } else {
            wceVar2.w0();
            f7 = f4;
            g13Var2 = g13Var;
            q03Var2 = q03Var;
            wceVar = wceVar2;
            f13Var3 = f13Var2;
            f8 = f6;
            f9 = f5;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: v03
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    this.b.a(tfgVar, tfgVar2, o7lVar, f, f9, f8, f7, f13Var3, r03Var, g13Var2, q03Var2, num, function1, (rk5) obj2, iI0, iI1, i3);
                    return Unit.a;
                }
            };
        }
    }
}
