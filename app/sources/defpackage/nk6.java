package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nk6 {
    public static final nk6 a = new nk6();
    public static final owt b;
    public static final owt c;
    public static final j210 d;
    public static final j210 e;
    public static final j210 f;
    public static final egc g;

    static {
        zfx.b.getClass();
        b = pwt.b(y29.m);
        c = pwt.b(y29.l);
        uq50.c(4293423946L);
        uz6 uz6Var = wx9.a;
        d = uq50.o0(200, 0, uz6Var, 2);
        e = uq50.o0(200, 0, uz6Var, 2);
        f = uq50.o0(200, 0, null, 6);
        g = egc.k;
    }

    public static int j(fhx fhxVar, gk6 gk6Var, gh5 gh5Var) {
        return ((znk) fhxVar.j(gk6Var, new gh5(true, 1571615013, new ux(gh5Var, (byte) 5))).get(0)).S(e96.b(0, 0, 0, 0, 15)).b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:101:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:108:0x0236  */
    /* JADX WARN: Code duplicated, block: B:111:0x0242  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x0137  */
    /* JADX WARN: Code duplicated, block: B:90:0x0184  */
    /* JADX WARN: Code duplicated, block: B:91:0x0186  */
    /* JADX WARN: Code duplicated, block: B:94:0x018e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0193  */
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
    public final void a(tfg tfgVar, o7l o7lVar, z1o z1oVar, jzk jzkVar, uhl uhlVar, Function0 function0, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        tfg tfgVar2;
        int i3;
        o7l o7lVar2;
        int i4;
        z1o z1oVar2;
        int i5;
        int i6;
        boolean zJ;
        int i7;
        boolean z;
        o7l o7lVar3;
        jzk jzkVar2;
        z1o z1oVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        Object objO0;
        pk5 pk5Var;
        Object obj;
        uhl uhlVar2;
        j39 j39Var;
        long j;
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        String strResolve;
        boolean z2;
        boolean z3;
        Object obj2;
        Object objO1;
        boolean z4;
        Object obj3;
        vuh vuhVar;
        int i8;
        int i9;
        int i10;
        jzk jzkVar3 = jzkVar;
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-595264191);
        if ((i & 6) == 0) {
            tfgVar2 = tfgVar;
            i3 = (wceVar.h(tfgVar2) ? 4 : 2) | i;
        } else {
            tfgVar2 = tfgVar;
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z1oVar2 = z1oVar;
                    if (wceVar.h(z1oVar2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    if ((i & 4096) == 0) {
                        zJ = wceVar.h(jzkVar3);
                    } else {
                        zJ = wceVar.j(jzkVar3);
                    }
                    if (zJ) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (wceVar.h(uhlVar)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i3 |= i10;
                }
                if ((i & 196608) != 0) {
                    if (wceVar.j(function0)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i9;
                }
                if ((i & 1572864) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i3 & 1, z)) {
                    if (i11 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z1oVar2 = null;
                    }
                    if (i6 != 0) {
                        jzkVar3 = izk.a;
                    }
                    jzk jzkVar4 = jzkVar3;
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    obj = objO0;
                    if (objO0 == pk5Var) {
                        kqw kqwVarD = b.d(new z1o(0L), vlf.t);
                        wceVar.R0(kqwVarD);
                        obj = kqwVarD;
                    }
                    uhlVar2 = (uhl) obj;
                    j39Var = (j39) wceVar.n(lm5.h);
                    if (z1oVar2 != null) {
                        j = 4294967295L;
                        long j2 = z1oVar2.a;
                        float fQ0 = j39Var.q0(Float.intBitsToFloat((int) (j2 >> 32)));
                        float fQ1 = j39Var.q0(Float.intBitsToFloat((int) (j2 & 4294967295L)));
                        jFloatToRawIntBits = Float.floatToRawIntBits(fQ0);
                        iFloatToRawIntBits = Float.floatToRawIntBits(fQ1);
                    } else {
                        j = 4294967295L;
                        float fQ2 = j39Var.q0(Float.intBitsToFloat((int) (((z1o) uhlVar2.getValue()).a >> 32)));
                        float fQ3 = j39Var.q0(Float.intBitsToFloat((int) (((z1o) uhlVar2.getValue()).a & 4294967295L)));
                        jFloatToRawIntBits = Float.floatToRawIntBits(fQ2);
                        iFloatToRawIntBits = Float.floatToRawIntBits(fQ3);
                    }
                    long j3 = (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & j);
                    strResolve = l8.CAMExpandAction.resolve(wceVar, 6);
                    boolean zH = wceVar.h(strResolve);
                    if ((i3 & 57344) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zH | z2;
                    Object objO2 = wceVar.o0();
                    if (!z3 || objO2 == pk5Var) {
                        rj6 rj6Var = new rj6(strResolve, uhlVar, (byte) 0);
                        wceVar.R0(rj6Var);
                        obj2 = rj6Var;
                    } else {
                        obj2 = objO2;
                    }
                    o7l o7lVar5 = o7lVar4;
                    o7l o7lVarC = yhv.c(o7lVar5, true, (Function1) obj2);
                    Unit unit = Unit.a;
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        z4 = false;
                        fk6 fk6Var = new fk6(uhlVar2, false ? 1 : 0);
                        wceVar.R0(fk6Var);
                        obj3 = fk6Var;
                    } else {
                        z4 = false;
                        obj3 = objO1;
                    }
                    o7l o7lVarA = owx.a(o7lVarC, unit, (PointerInputEventHandler) obj3);
                    mok mokVarC = rj3.c(jy9.c, z4);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarA);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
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
                    gh5Var.invoke(wceVar, Integer.valueOf((i3 >> 18) & 14));
                    jzkVar2 = jzkVar4;
                    a.e(tfgVar2, uhlVar, j3, jzkVar2, function0, wceVar, (i3 & 14) | 196608 | ((i3 >> 9) & SyslogConstants.LOG_ALERT) | (i3 & 7168) | ((i3 >> 3) & 57344));
                    wceVar.w(true);
                    o7lVar3 = o7lVar5;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    jzkVar2 = jzkVar3;
                }
                z1oVar3 = z1oVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new oq(this, tfgVar, o7lVar3, z1oVar3, jzkVar2, uhlVar, function0, gh5Var, i, i2, (byte) 2);
                }
            }
            i3 |= 384;
            z1oVar2 = z1oVar;
            i6 = i2 & 8;
            if (i6 != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if ((i & 4096) == 0) {
                    zJ = wceVar.h(jzkVar3);
                } else {
                    zJ = wceVar.j(jzkVar3);
                }
                if (zJ) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (wceVar.h(uhlVar)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i3 |= i10;
            }
            if ((i & 196608) != 0) {
                if (wceVar.j(function0)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i9;
            }
            if ((i & 1572864) == 0) {
                if (wceVar.j(gh5Var)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i11 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    z1oVar2 = null;
                }
                if (i6 != 0) {
                    jzkVar3 = izk.a;
                }
                jzk jzkVar5 = jzkVar3;
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                obj = objO0;
                if (objO0 == pk5Var) {
                    kqw kqwVarD2 = b.d(new z1o(0L), vlf.t);
                    wceVar.R0(kqwVarD2);
                    obj = kqwVarD2;
                }
                uhlVar2 = (uhl) obj;
                j39Var = (j39) wceVar.n(lm5.h);
                if (z1oVar2 != null) {
                    j = 4294967295L;
                    long j4 = z1oVar2.a;
                    float fQ4 = j39Var.q0(Float.intBitsToFloat((int) (j4 >> 32)));
                    float fQ5 = j39Var.q0(Float.intBitsToFloat((int) (j4 & 4294967295L)));
                    jFloatToRawIntBits = Float.floatToRawIntBits(fQ4);
                    iFloatToRawIntBits = Float.floatToRawIntBits(fQ5);
                } else {
                    j = 4294967295L;
                    float fQ6 = j39Var.q0(Float.intBitsToFloat((int) (((z1o) uhlVar2.getValue()).a >> 32)));
                    float fQ7 = j39Var.q0(Float.intBitsToFloat((int) (((z1o) uhlVar2.getValue()).a & 4294967295L)));
                    jFloatToRawIntBits = Float.floatToRawIntBits(fQ6);
                    iFloatToRawIntBits = Float.floatToRawIntBits(fQ7);
                }
                long j5 = (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & j);
                strResolve = l8.CAMExpandAction.resolve(wceVar, 6);
                boolean zH2 = wceVar.h(strResolve);
                if ((i3 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zH2 | z2;
                Object objO3 = wceVar.o0();
                if (z3) {
                    rj6 rj6Var2 = new rj6(strResolve, uhlVar, (byte) 0);
                    wceVar.R0(rj6Var2);
                    obj2 = rj6Var2;
                } else {
                    rj6 rj6Var3 = new rj6(strResolve, uhlVar, (byte) 0);
                    wceVar.R0(rj6Var3);
                    obj2 = rj6Var3;
                }
                o7l o7lVar6 = o7lVar4;
                o7l o7lVarC2 = yhv.c(o7lVar6, true, (Function1) obj2);
                Unit unit2 = Unit.a;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    z4 = false;
                    fk6 fk6Var2 = new fk6(uhlVar2, false ? 1 : 0);
                    wceVar.R0(fk6Var2);
                    obj3 = fk6Var2;
                } else {
                    z4 = false;
                    obj3 = objO1;
                }
                o7l o7lVarA2 = owx.a(o7lVarC2, unit2, (PointerInputEventHandler) obj3);
                mok mokVarC2 = rj3.c(jy9.c, z4);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarA2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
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
                gh5Var.invoke(wceVar, Integer.valueOf((i3 >> 18) & 14));
                jzkVar2 = jzkVar5;
                a.e(tfgVar2, uhlVar, j5, jzkVar2, function0, wceVar, (i3 & 14) | 196608 | ((i3 >> 9) & SyslogConstants.LOG_ALERT) | (i3 & 7168) | ((i3 >> 3) & 57344));
                wceVar.w(true);
                o7lVar3 = o7lVar6;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                jzkVar2 = jzkVar3;
            }
            z1oVar3 = z1oVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq(this, tfgVar, o7lVar3, z1oVar3, jzkVar2, uhlVar, function0, gh5Var, i, i2, (byte) 2);
            }
        }
        i3 |= 48;
        o7lVar2 = o7lVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z1oVar2 = z1oVar;
                if (wceVar.h(z1oVar2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if ((i & 4096) == 0) {
                    zJ = wceVar.h(jzkVar3);
                } else {
                    zJ = wceVar.j(jzkVar3);
                }
                if (zJ) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (wceVar.h(uhlVar)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i3 |= i10;
            }
            if ((i & 196608) != 0) {
                if (wceVar.j(function0)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i9;
            }
            if ((i & 1572864) == 0) {
                if (wceVar.j(gh5Var)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i11 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i4 != 0) {
                    z1oVar2 = null;
                }
                if (i6 != 0) {
                    jzkVar3 = izk.a;
                }
                jzk jzkVar6 = jzkVar3;
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                obj = objO0;
                if (objO0 == pk5Var) {
                    kqw kqwVarD3 = b.d(new z1o(0L), vlf.t);
                    wceVar.R0(kqwVarD3);
                    obj = kqwVarD3;
                }
                uhlVar2 = (uhl) obj;
                j39Var = (j39) wceVar.n(lm5.h);
                if (z1oVar2 != null) {
                    j = 4294967295L;
                    long j6 = z1oVar2.a;
                    float fQ8 = j39Var.q0(Float.intBitsToFloat((int) (j6 >> 32)));
                    float fQ9 = j39Var.q0(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    jFloatToRawIntBits = Float.floatToRawIntBits(fQ8);
                    iFloatToRawIntBits = Float.floatToRawIntBits(fQ9);
                } else {
                    j = 4294967295L;
                    float fQ10 = j39Var.q0(Float.intBitsToFloat((int) (((z1o) uhlVar2.getValue()).a >> 32)));
                    float fQ11 = j39Var.q0(Float.intBitsToFloat((int) (((z1o) uhlVar2.getValue()).a & 4294967295L)));
                    jFloatToRawIntBits = Float.floatToRawIntBits(fQ10);
                    iFloatToRawIntBits = Float.floatToRawIntBits(fQ11);
                }
                long j7 = (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & j);
                strResolve = l8.CAMExpandAction.resolve(wceVar, 6);
                boolean zH3 = wceVar.h(strResolve);
                if ((i3 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zH3 | z2;
                Object objO4 = wceVar.o0();
                if (z3) {
                    rj6 rj6Var4 = new rj6(strResolve, uhlVar, (byte) 0);
                    wceVar.R0(rj6Var4);
                    obj2 = rj6Var4;
                } else {
                    rj6 rj6Var5 = new rj6(strResolve, uhlVar, (byte) 0);
                    wceVar.R0(rj6Var5);
                    obj2 = rj6Var5;
                }
                o7l o7lVar7 = o7lVar4;
                o7l o7lVarC3 = yhv.c(o7lVar7, true, (Function1) obj2);
                Unit unit3 = Unit.a;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    z4 = false;
                    fk6 fk6Var3 = new fk6(uhlVar2, false ? 1 : 0);
                    wceVar.R0(fk6Var3);
                    obj3 = fk6Var3;
                } else {
                    z4 = false;
                    obj3 = objO1;
                }
                o7l o7lVarA3 = owx.a(o7lVarC3, unit3, (PointerInputEventHandler) obj3);
                mok mokVarC3 = rj3.c(jy9.c, z4);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarA3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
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
                gh5Var.invoke(wceVar, Integer.valueOf((i3 >> 18) & 14));
                jzkVar2 = jzkVar6;
                a.e(tfgVar2, uhlVar, j7, jzkVar2, function0, wceVar, (i3 & 14) | 196608 | ((i3 >> 9) & SyslogConstants.LOG_ALERT) | (i3 & 7168) | ((i3 >> 3) & 57344));
                wceVar.w(true);
                o7lVar3 = o7lVar7;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                jzkVar2 = jzkVar3;
            }
            z1oVar3 = z1oVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq(this, tfgVar, o7lVar3, z1oVar3, jzkVar2, uhlVar, function0, gh5Var, i, i2, (byte) 2);
            }
        }
        i3 |= 384;
        z1oVar2 = z1oVar;
        i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if ((i & 4096) == 0) {
                zJ = wceVar.h(jzkVar3);
            } else {
                zJ = wceVar.j(jzkVar3);
            }
            if (zJ) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i & 24576) == 0) {
            if (wceVar.h(uhlVar)) {
                i10 = 16384;
            } else {
                i10 = 8192;
            }
            i3 |= i10;
        }
        if ((i & 196608) != 0) {
            if (wceVar.j(function0)) {
                i9 = 131072;
            } else {
                i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i3 |= i9;
        }
        if ((i & 1572864) == 0) {
            if (wceVar.j(gh5Var)) {
                i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        }
        if ((i3 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i11 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i4 != 0) {
                z1oVar2 = null;
            }
            if (i6 != 0) {
                jzkVar3 = izk.a;
            }
            jzk jzkVar7 = jzkVar3;
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            obj = objO0;
            if (objO0 == pk5Var) {
                kqw kqwVarD4 = b.d(new z1o(0L), vlf.t);
                wceVar.R0(kqwVarD4);
                obj = kqwVarD4;
            }
            uhlVar2 = (uhl) obj;
            j39Var = (j39) wceVar.n(lm5.h);
            if (z1oVar2 != null) {
                j = 4294967295L;
                long j8 = z1oVar2.a;
                float fQ12 = j39Var.q0(Float.intBitsToFloat((int) (j8 >> 32)));
                float fQ13 = j39Var.q0(Float.intBitsToFloat((int) (j8 & 4294967295L)));
                jFloatToRawIntBits = Float.floatToRawIntBits(fQ12);
                iFloatToRawIntBits = Float.floatToRawIntBits(fQ13);
            } else {
                j = 4294967295L;
                float fQ14 = j39Var.q0(Float.intBitsToFloat((int) (((z1o) uhlVar2.getValue()).a >> 32)));
                float fQ15 = j39Var.q0(Float.intBitsToFloat((int) (((z1o) uhlVar2.getValue()).a & 4294967295L)));
                jFloatToRawIntBits = Float.floatToRawIntBits(fQ14);
                iFloatToRawIntBits = Float.floatToRawIntBits(fQ15);
            }
            long j9 = (jFloatToRawIntBits << 32) | (((long) iFloatToRawIntBits) & j);
            strResolve = l8.CAMExpandAction.resolve(wceVar, 6);
            boolean zH4 = wceVar.h(strResolve);
            if ((i3 & 57344) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zH4 | z2;
            Object objO5 = wceVar.o0();
            if (z3) {
                rj6 rj6Var6 = new rj6(strResolve, uhlVar, (byte) 0);
                wceVar.R0(rj6Var6);
                obj2 = rj6Var6;
            } else {
                rj6 rj6Var7 = new rj6(strResolve, uhlVar, (byte) 0);
                wceVar.R0(rj6Var7);
                obj2 = rj6Var7;
            }
            o7l o7lVar8 = o7lVar4;
            o7l o7lVarC4 = yhv.c(o7lVar8, true, (Function1) obj2);
            Unit unit4 = Unit.a;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                z4 = false;
                fk6 fk6Var4 = new fk6(uhlVar2, false ? 1 : 0);
                wceVar.R0(fk6Var4);
                obj3 = fk6Var4;
            } else {
                z4 = false;
                obj3 = objO1;
            }
            o7l o7lVarA4 = owx.a(o7lVarC4, unit4, (PointerInputEventHandler) obj3);
            mok mokVarC4 = rj3.c(jy9.c, z4);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarA4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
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
            gh5Var.invoke(wceVar, Integer.valueOf((i3 >> 18) & 14));
            jzkVar2 = jzkVar7;
            a.e(tfgVar2, uhlVar, j9, jzkVar2, function0, wceVar, (i3 & 14) | 196608 | ((i3 >> 9) & SyslogConstants.LOG_ALERT) | (i3 & 7168) | ((i3 >> 3) & 57344));
            wceVar.w(true);
            o7lVar3 = o7lVar8;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            jzkVar2 = jzkVar3;
        }
        z1oVar3 = z1oVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq(this, tfgVar, o7lVar3, z1oVar3, jzkVar2, uhlVar, function0, gh5Var, i, i2, (byte) 2);
        }
    }

    public final void b(zj6 zj6Var, boolean z, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(739490482);
        int i2 = (wceVar.h(zj6Var) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            g.n(0, wceVar, null, zj6Var.a, zj6Var.b);
            if (z) {
                wceVar.F0(1274027716);
                jy9.t.C(null, null, 1.0f, wceVar, 384, 3);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(1274100752);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) this, (Object) zj6Var, z, i, (byte) 6);
        }
    }

    public final void c(tfg tfgVar, float f2, float f3, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-441265793);
        int i2 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        float f4 = f2;
        if ((i & 48) == 0) {
            i2 |= wceVar.e(f4) ? 32 : 16;
        }
        float f5 = f3;
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f5) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = 0;
            for (Object obj : tfgVar.b) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                dk6 dk6Var = (dk6) obj;
                dk6Var.getClass();
                wceVar.F0(1649662684);
                wceVar.w(false);
                wceVar.F0(1145347657);
                for (ak6 ak6Var : dk6Var.a.b) {
                    boolean z = ak6Var instanceof bk6;
                    nk6 nk6Var = a;
                    if (z) {
                        wceVar.F0(-365953055);
                        nk6Var.g((bk6) ak6Var, f4, f5, null, wceVar, (i2 & 896) | (i2 & SyslogConstants.LOG_ALERT) | 24576);
                        wceVar.w(false);
                    } else {
                        if (!(ak6Var instanceof ck6)) {
                            throw yjx.p(wceVar, -365954550, false);
                        }
                        wceVar.F0(-365943532);
                        ck6 ck6Var = (ck6) ak6Var;
                        bpy bpyVar = mc7.b;
                        jk6 jk6Var = ck6Var.c;
                        ik6 ik6Var = ck6Var.d;
                        ik6 ik6Var2 = ik6.Tint;
                        x8g x8gVar = ck6Var.e;
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        bx8 bx8Var = bx8.w;
                        boolean zJ = wceVar.j(ak6Var) | ((i2 & 7168) == 2048);
                        Object objO0 = wceVar.o0();
                        if (zJ || objO0 == qk5.a) {
                            objO0 = new bp5((byte) 7, (Object) ck6Var, function1);
                            wceVar.R0(objO0);
                        }
                        nk6Var.g(new bk6(bpyVar, jk6Var, ik6Var, ik6Var2, x8gVar, null, bx8Var, null, (Function0) objO0, 416), f2, f3, null, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 24576 | (i2 & 896));
                        wceVar.w(false);
                    }
                    f4 = f2;
                    f5 = f3;
                }
                wceVar.w(false);
                if (i3 != tfgVar.size() - 1) {
                    wceVar.F0(1651105735);
                    wce wceVar2 = wceVar;
                    jy9.t.C(null, null, 1.0f, wceVar2, 384, 3);
                    wceVar = wceVar2;
                    wceVar.w(false);
                } else {
                    wceVar.F0(1651186459);
                    wceVar.w(false);
                }
                f4 = f2;
                f5 = f3;
                i3 = i4;
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new eo3(this, tfgVar, f2, f3, function1, i);
        }
    }

    public final void d(tfg tfgVar, bk6 bk6Var, float f2, float f3, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(137864163);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(bk6Var) ? 32 : 16) | (wceVar.e(f2) ? 256 : 128) | (wceVar.e(f3) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : tfgVar.b) {
                if (obj instanceof zj6) {
                    arrayList.add(obj);
                }
            }
            zj6 zj6Var = (zj6) CollectionsKt.firstOrNull(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : tfgVar.b) {
                if (obj2 instanceof dk6) {
                    arrayList2.add(obj2);
                }
            }
            tfg tfgVarC0 = isg.c0(arrayList2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            nk6 nk6Var = a;
            if (bk6Var == null) {
                wceVar.F0(1189398383);
                wceVar.w(false);
            } else {
                wceVar.F0(1189398384);
                int i3 = i2 >> 3;
                nk6Var.g(bk6Var, f2, f3, null, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 24576 | (i3 & 896));
                wceVar.w(false);
            }
            if (zj6Var == null || (zj6Var.a == null && zj6Var.b == null)) {
                zj6Var = null;
            }
            if (zj6Var == null) {
                wceVar.F0(1189658659);
                wceVar.w(false);
            } else {
                wceVar.F0(1189658660);
                nk6Var.b(zj6Var, !tfgVarC0.b.isEmpty(), wceVar, 384);
                wceVar.w(false);
            }
            int i4 = i2 >> 3;
            nk6Var.c(tfgVarC0, f2, f3, function1, wceVar, (i4 & SyslogConstants.LOG_ALERT) | 24576 | (i4 & 896) | (i4 & 7168));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new co3(this, tfgVar, bk6Var, f2, f3, function1, i);
        }
    }

    public final void e(final tfg tfgVar, final uhl uhlVar, final long j, final jzk jzkVar, final Function0 function0, rk5 rk5Var, final int i) {
        int i2;
        byte b2;
        boolean z;
        o7l o7lVar;
        int i3;
        f6 f6Var = f6.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-105099519);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(uhlVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.g(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar.h(jzkVar) : wceVar.j(jzkVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function0) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(isg.H(new mk6[0]), vlf.t);
                wceVar.R0(objO0);
            }
            final uhl uhlVar2 = (uhl) objO0;
            Boolean bool = (Boolean) uhlVar.getValue();
            bool.getClass();
            int i4 = i2 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (z2 || objO1 == pk5Var) {
                b2 = 0;
                objO1 = new lk6(uhlVar, uhlVar2, continuation, b2);
                wceVar.R0(objO1);
            } else {
                b2 = 0;
            }
            isg.k(wceVar, bool, (Function2) objO1);
            int i5 = i2 & 14;
            byte b3 = i5 == 4 ? (byte) 1 : b2;
            Object objO2 = wceVar.o0();
            if (b3 != 0 || objO2 == pk5Var) {
                objO2 = isg.c0(zlv.r(zlv.k(zlv.k(new p1d(CollectionsKt.J(tfgVar), true, f6Var), new r36((byte) 16)), new r36((byte) 15))));
                wceVar.R0(objO2);
            }
            final tfg tfgVar2 = (tfg) objO2;
            boolean z3 = i5 == 4;
            Object objO3 = wceVar.o0();
            if (z3 || objO3 == pk5Var) {
                r6d r6dVar = new r6d(zlv.k(new p1d(CollectionsKt.J(tfgVar), true, f6Var), new r36((byte) 16)));
                while (true) {
                    if (!r6dVar.hasNext()) {
                        z = false;
                        break;
                    } else if (((ak6) r6dVar.next()) instanceof ck6) {
                        z = true;
                        break;
                    }
                }
                objO3 = Boolean.valueOf(z);
                wceVar.R0(objO3);
            }
            final boolean zBooleanValue = ((Boolean) objO3).booleanValue();
            boolean zH = wceVar.h(tfgVar2) | wceVar.i(zBooleanValue) | (i4 == 32) | ((57344 & i2) == 16384) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048 || ((i2 & 4096) != 0 && wceVar.j(jzkVar))) | (i5 == 4);
            Object objO4 = wceVar.o0();
            if (zH || objO4 == pk5Var) {
                o7lVar = null;
                i3 = 0;
                Function2 function2 = new Function2() { // from class: vj6
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        final fhx fhxVar = (fhx) obj;
                        b96 b96Var = (b96) obj2;
                        fhxVar.getClass();
                        nk6 nk6Var = nk6.a;
                        gk6 gk6Var = gk6.TrailingTextColumn;
                        tfg tfgVar3 = tfgVar2;
                        final int iJ = nk6.j(fhxVar, gk6Var, new gh5(true, 1575148872, new wu1(tfgVar3, (byte) 1)));
                        final int iJ2 = nk6.j(fhxVar, gk6.TrailingIconColumn, new gh5(true, 2135362428, new xj6(tfgVar3, zBooleanValue, 0 == true ? 1 : 0)));
                        gk6 gk6Var2 = gk6.Final;
                        final Function0 function1 = function0;
                        final uhl uhlVar3 = uhlVar;
                        final long j2 = j;
                        final jzk jzkVar2 = jzkVar;
                        final tfg tfgVar4 = tfgVar;
                        final uhl uhlVar4 = uhlVar2;
                        znk znkVar = (znk) CollectionsKt.firstOrNull(fhxVar.j(gk6Var2, new gh5(true, 1150297760, new Function2() { // from class: yj6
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
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                rk5 rk5Var2 = (rk5) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    s2l s2lVar = s2l.n;
                                    uhl uhlVar5 = uhlVar3;
                                    boolean zBooleanValue2 = ((Boolean) uhlVar5.getValue()).booleanValue();
                                    Function0 function3 = function1;
                                    if (function3 == null) {
                                        wceVar2.F0(-1023328274);
                                        boolean zH2 = wceVar2.h(uhlVar5);
                                        Object objO5 = wceVar2.o0();
                                        if (zH2 || objO5 == qk5.a) {
                                            objO5 = new k9(uhlVar5, (byte) 19);
                                            wceVar2.R0(objO5);
                                        }
                                        function3 = (Function0) objO5;
                                    } else {
                                        wceVar2.F0(1629556776);
                                    }
                                    wceVar2.w(false);
                                    o7l o7lVarI = hzg.i(l7l.b, nk6.b);
                                    zfx.b.getClass();
                                    s2lVar.p(zBooleanValue2, function3, phw.s(ut3.F0(o7lVarI, y29.C), 120.0f, 320.0f), j2, jzkVar2, null, null, szr.K(-2140268780, wceVar2, new sj6(tfgVar4, fhxVar, iJ, iJ2, uhlVar4, uhlVar5)), wceVar2, 113246208);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        })));
                        jdq jdqVarS = znkVar != null ? znkVar.S(b96Var.a) : null;
                        return ook.w0(fhxVar, jdqVarS != null ? jdqVarS.b : 0, jdqVarS != null ? jdqVarS.c : 0, new c53(jdqVarS, (byte) 4));
                    }
                };
                wceVar.R0(function2);
                objO4 = function2;
            } else {
                o7lVar = null;
                i3 = 0;
            }
            jq6.k(o7lVar, (Function2) objO4, wceVar, i3, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: wj6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.e(tfgVar, uhlVar, j, jzkVar, function0, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public final void f(final tfg tfgVar, final tfg tfgVar2, final boolean z, final float f2, final float f3, final Function1 function1, final Function0 function0, rk5 rk5Var, final int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-71259845);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(tfgVar2) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.e(f2) ? 2048 : 1024) | (wceVar.e(f3) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            Integer numValueOf = Integer.valueOf(tfgVar2.b.size());
            boolean z2 = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new vj2(z, (byte) 3);
                wceVar.R0(objO0);
            }
            oo3.b(numValueOf, null, (Function1) objO0, null, "ContextualActionMenuLevel", null, szr.K(-500395983, wceVar, new a4e() { // from class: tj6
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    bk6 bk6Var;
                    int iIntValue = ((Integer) obj2).intValue();
                    rk5 rk5Var2 = (rk5) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((ic1) obj).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                    }
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        mk6 mk6Var = iIntValue == 0 ? null : (mk6) CollectionsKt.W(iIntValue - 1, tfgVar2);
                        nk6 nk6Var = nk6.a;
                        tfg tfgVar3 = mk6Var != null ? mk6Var.a : tfgVar;
                        if (mk6Var != null) {
                            cpy cpyVar = mk6Var.b;
                            zfx.a.getClass();
                            mx8 mx8Var = mx8.a;
                            bk6Var = new bk6(cpyVar, null, null, null, bx8.v, null, null, null, function0, 494);
                        } else {
                            bk6Var = null;
                        }
                        nk6Var.d(tfgVar3, bk6Var, f2, f3, function1, wceVar2, 196608);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 1597440, 42);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(tfgVar, tfgVar2, z, f2, f3, function1, function0, i) { // from class: uj6
                public final /* synthetic */ tfg c;
                public final /* synthetic */ tfg d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ float f;
                public final /* synthetic */ float g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ Function0 i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(14352385);
                    this.b.f(this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public final void g(bk6 bk6Var, float f2, float f3, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        float f4;
        float f5;
        nk6 nk6Var;
        wce wceVar;
        Function0 function1;
        int i3;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2004022141);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(bk6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            f4 = f2;
            i2 |= wceVar2.e(f4) ? 32 : 16;
        } else {
            f4 = f2;
        }
        if ((i & 384) == 0) {
            f5 = f3;
            i2 |= wceVar2.e(f5) ? 256 : 128;
        } else {
            f5 = f3;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            nk6Var = this;
            i2 |= wceVar2.h(nk6Var) ? 16384 : 8192;
        } else {
            nk6Var = this;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            wceVar2.y0();
            if ((i & 1) == 0 || wceVar2.R()) {
                i3 = i2 & (-7169);
                function1 = bk6Var.i;
            } else {
                wceVar2.w0();
                i3 = i2 & (-7169);
                function1 = function0;
            }
            wceVar2.x();
            wceVar = wceVar2;
            g.y(bk6Var.a, function1, null, bk6Var.b, bk6Var.c, bk6Var.d, bk6Var.e, bk6Var.f, bk6Var.g, bk6Var.h, f4, f5, wceVar, 0, i3 & 1008);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            function1 = function0;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new eo3(nk6Var, bk6Var, f2, f3, function1, i, (byte) 2);
        }
    }

    public final void h(tfg tfgVar, boolean z, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1374842336);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.F0(1626446977);
            for (bk6 bk6Var : tfgVar.b) {
                x8g x8gVar = bk6Var.g;
                if (x8gVar == null) {
                    wceVar.F0(1261407283);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1261407284);
                    g.p(x8gVar, bk6Var.d, bk6Var.b, null, wceVar, 24576);
                    wceVar.w(false);
                }
            }
            wceVar.w(false);
            if (z) {
                wceVar.F0(-1119531287);
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                g.p(bx8.w, ik6.Tint, jk6.Enabled, null, wceVar, 432);
                wceVar.w(false);
            } else {
                wceVar.F0(-1119353502);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) this, (Object) tfgVar, z, i, (byte) 5);
        }
    }

    public final void i(tfg tfgVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2057257840);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Iterator it = tfgVar.b.iterator();
            while (it.hasNext()) {
                ((bk6) it.next()).getClass();
                wceVar.F0(2035925645);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(this, tfgVar, i, (byte) 19);
        }
    }
}
