package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.google.android.gms.tasks.Task;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.time.Clock;
import java.time.Instant;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class jy9 implements mc20, sg5, oqw, dr4, wly, z310, wk6, f9x, i42, l42, q33, ur3 {
    public final /* synthetic */ byte b;
    public static final ka3 c = new ka3(-1.0f, -1.0f);
    public static final ka3 d = new ka3(0.0f, -1.0f);
    public static final ka3 e = new ka3(1.0f, -1.0f);
    public static final ka3 f = new ka3(-1.0f, 0.0f);
    public static final ka3 g = new ka3(0.0f, 0.0f);
    public static final ka3 h = new ka3(1.0f, 0.0f);
    public static final ka3 i = new ka3(-1.0f, 1.0f);
    public static final ka3 j = new ka3(0.0f, 1.0f);
    public static final ka3 k = new ka3(1.0f, 1.0f);
    public static final ja3 l = new ja3(-1.0f);
    public static final ja3 m = new ja3(0.0f);
    public static final ja3 n = new ja3(1.0f);
    public static final ia3 o = new ia3(-1.0f);
    public static final ia3 p = new ia3(0.0f);
    public static final ia3 q = new ia3(1.0f);
    public static final jy9 r = new jy9(2);
    public static final jy9 s = new jy9(3);
    public static final jy9 t = new jy9(4);
    public static final jy9 u = new jy9(5);
    public static final jy9 v = new jy9(6);
    public static final jy9 w = new jy9(7);
    public static final jy9 x = new jy9(8);
    public static final jy9 y = new jy9(9);
    public static final jy9 z = new jy9(10);
    public static final jy9 A = new jy9(11);
    public static final jy9 B = new jy9(12);
    public static final /* synthetic */ jy9 C = new jy9(HttpConstants.CR);
    public static final pq8 D = new pq8("PackageViewDescriptorFactory", (byte) 2);
    public static final jy9 E = new jy9(14);
    public static final jy9 F = new jy9(15);
    public static final jy9 G = new jy9(17);
    public static final jy9 H = new jy9(18);
    public static final jy9 I = new jy9(19);
    public static final jy9 J = new jy9(20);
    public static final /* synthetic */ jy9 K = new jy9(21);

    public /* synthetic */ jy9(byte b) {
        this.b = b;
    }

    public static oeu J(n5h n5hVar) {
        n5hVar.getClass();
        return new oeu((pns) n5hVar);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0114  */
    /* JADX WARN: Code duplicated, block: B:95:0x0118  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a0  */
    public void A(final cpy cpyVar, final cpy cpyVar2, final Function0 function0, o7l o7lVar, xp3 xp3Var, boolean z2, e9g e9gVar, x8g x8gVar, int i2, int i3, rk5 rk5Var, final int i4, final int i5) {
        int i6;
        final o7l o7lVar2;
        int i7;
        int iOrdinal;
        int i8;
        int i9;
        int i10;
        boolean zJ;
        int i11;
        int i12;
        x8g x8gVar2;
        int i13;
        int i14;
        int i15;
        boolean z3;
        final xp3 xp3Var2;
        final boolean z4;
        final int i16;
        final int i17;
        wce wceVar;
        final x8g x8gVar3;
        final e9g e9gVar2;
        f6s f6sVarE;
        o7l o7lVar3;
        xp3 xp3Var3;
        e9g e9gVar3;
        x8g x8gVar4;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1292603405);
        if ((i4 & 6) == 0) {
            i6 = (wceVar2.h(cpyVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar2.h(cpyVar2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i18 = i5 & 8;
        if (i18 == 0) {
            if ((i4 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                i6 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (xp3Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = xp3Var.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i6 |= i8;
            }
            i9 = 1769472 | i6;
            i10 = i5 & 128;
            if (i10 != 0) {
                i9 = 14352384 | i6;
            } else if ((12582912 & i4) == 0) {
                if ((16777216 & i4) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i9 |= i11;
            }
            i12 = i5 & 256;
            if (i12 != 0) {
                if ((100663296 & i4) == 0) {
                    x8gVar2 = x8gVar;
                    if (wceVar2.h(x8gVar2)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i9 |= i13;
                }
                i14 = i9 | 805306368;
                i15 = (wceVar2.h(this) ? 256 : 128) | 54;
                if ((306783379 & i14) == 306783378 || (i15 & 147) != 146) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar2.t0(i14 & 1, z3)) {
                    if (i18 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i10 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i12 != 0) {
                        x8gVar4 = null;
                    } else {
                        x8gVar4 = x8gVar2;
                    }
                    mx8 mx8Var = zfx.a;
                    l29 l29Var = l29.d;
                    c29 c29Var = c29.d;
                    int i19 = i14 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, new zp3(l29Var, c29Var), bq3.a(py8.d.d(wceVar2), l29Var.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0), xp3Var3, true, o7lVar3, bq3.b(4.0f, 12.0f, wceVar2, 224694, 0), false, e9gVar3, x8gVar4, 1, Integer.MAX_VALUE, wceVar, (i14 & 1022) | (i19 & 458752) | (i19 & 3670016) | ((i14 << 12) & 29360128) | ((i14 << 9) & 1879048192), ((i14 >> 21) & 1022) | 27648 | ((i15 << 9) & 458752), 0);
                    xp3Var2 = xp3Var3;
                    z4 = true;
                    o7lVar2 = o7lVar3;
                    e9gVar2 = e9gVar3;
                    x8gVar3 = x8gVar4;
                    i16 = 1;
                    i17 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z4 = z2;
                    i16 = i2;
                    i17 = i3;
                    wceVar = wceVar2;
                    x8gVar3 = x8gVar2;
                    e9gVar2 = e9gVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: wp3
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
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i4 | 1);
                            jy9 jy9Var = this.b;
                            cpy cpyVar3 = cpyVar;
                            cpy cpyVar4 = cpyVar2;
                            Function0 function1 = function0;
                            o7l o7lVar4 = o7lVar2;
                            xp3 xp3Var4 = xp3Var2;
                            boolean z5 = z4;
                            e9g e9gVar4 = e9gVar2;
                            x8g x8gVar5 = x8gVar3;
                            boolean z6 = i16;
                            int i20 = i17;
                            short s2 = i5;
                            jy9Var.A(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z5, e9gVar4, x8gVar5, z6 ? 1 : 0, i20, (rk5) obj, iI0, s2);
                            return Unit.a;
                        }
                    };
                }
            }
            i9 |= 100663296;
            x8gVar2 = x8gVar;
            i14 = i9 | 805306368;
            i15 = (wceVar2.h(this) ? 256 : 128) | 54;
            if ((306783379 & i14) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (wceVar2.t0(i14 & 1, z3)) {
                if (i18 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i10 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i12 != 0) {
                    x8gVar4 = null;
                } else {
                    x8gVar4 = x8gVar2;
                }
                mx8 mx8Var2 = zfx.a;
                l29 l29Var2 = l29.d;
                c29 c29Var2 = c29.d;
                int i110 = i14 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, new zp3(l29Var2, c29Var2), bq3.a(py8.d.d(wceVar2), l29Var2.d(wceVar2), ey8.d.d(wceVar2), c29Var2.d(wceVar2), wceVar2, 0), xp3Var3, true, o7lVar3, bq3.b(4.0f, 12.0f, wceVar2, 224694, 0), false, e9gVar3, x8gVar4, 1, Integer.MAX_VALUE, wceVar, (i14 & 1022) | (i110 & 458752) | (i110 & 3670016) | ((i14 << 12) & 29360128) | ((i14 << 9) & 1879048192), ((i14 >> 21) & 1022) | 27648 | ((i15 << 9) & 458752), 0);
                xp3Var2 = xp3Var3;
                z4 = true;
                o7lVar2 = o7lVar3;
                e9gVar2 = e9gVar3;
                x8gVar3 = x8gVar4;
                i16 = 1;
                i17 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z4 = z2;
                i16 = i2;
                i17 = i3;
                wceVar = wceVar2;
                x8gVar3 = x8gVar2;
                e9gVar2 = e9gVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: wp3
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
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i4 | 1);
                        jy9 jy9Var = this.b;
                        cpy cpyVar3 = cpyVar;
                        cpy cpyVar4 = cpyVar2;
                        Function0 function1 = function0;
                        o7l o7lVar4 = o7lVar2;
                        xp3 xp3Var4 = xp3Var2;
                        boolean z5 = z4;
                        e9g e9gVar4 = e9gVar2;
                        x8g x8gVar5 = x8gVar3;
                        boolean z6 = i16;
                        int i20 = i17;
                        short s2 = i5;
                        jy9Var.A(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z5, e9gVar4, x8gVar5, z6 ? 1 : 0, i20, (rk5) obj, iI0, s2);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 3072;
        o7lVar2 = o7lVar;
        i7 = i5 & 16;
        if (i7 != 0) {
            i6 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (xp3Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = xp3Var.ordinal();
            }
            if (wceVar2.f(iOrdinal)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i6 |= i8;
        }
        i9 = 1769472 | i6;
        i10 = i5 & 128;
        if (i10 != 0) {
            i9 = 14352384 | i6;
        } else if ((12582912 & i4) == 0) {
            if ((16777216 & i4) == 0) {
                zJ = wceVar2.h(e9gVar);
            } else {
                zJ = wceVar2.j(e9gVar);
            }
            if (zJ) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i9 |= i11;
        }
        i12 = i5 & 256;
        if (i12 != 0) {
            if ((100663296 & i4) == 0) {
                x8gVar2 = x8gVar;
                if (wceVar2.h(x8gVar2)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i9 |= i13;
            }
            i14 = i9 | 805306368;
            i15 = (wceVar2.h(this) ? 256 : 128) | 54;
            if ((306783379 & i14) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (wceVar2.t0(i14 & 1, z3)) {
                if (i18 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i10 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i12 != 0) {
                    x8gVar4 = null;
                } else {
                    x8gVar4 = x8gVar2;
                }
                mx8 mx8Var3 = zfx.a;
                l29 l29Var3 = l29.d;
                c29 c29Var3 = c29.d;
                int i111 = i14 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, new zp3(l29Var3, c29Var3), bq3.a(py8.d.d(wceVar2), l29Var3.d(wceVar2), ey8.d.d(wceVar2), c29Var3.d(wceVar2), wceVar2, 0), xp3Var3, true, o7lVar3, bq3.b(4.0f, 12.0f, wceVar2, 224694, 0), false, e9gVar3, x8gVar4, 1, Integer.MAX_VALUE, wceVar, (i14 & 1022) | (i111 & 458752) | (i111 & 3670016) | ((i14 << 12) & 29360128) | ((i14 << 9) & 1879048192), ((i14 >> 21) & 1022) | 27648 | ((i15 << 9) & 458752), 0);
                xp3Var2 = xp3Var3;
                z4 = true;
                o7lVar2 = o7lVar3;
                e9gVar2 = e9gVar3;
                x8gVar3 = x8gVar4;
                i16 = 1;
                i17 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z4 = z2;
                i16 = i2;
                i17 = i3;
                wceVar = wceVar2;
                x8gVar3 = x8gVar2;
                e9gVar2 = e9gVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: wp3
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
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i4 | 1);
                        jy9 jy9Var = this.b;
                        cpy cpyVar3 = cpyVar;
                        cpy cpyVar4 = cpyVar2;
                        Function0 function1 = function0;
                        o7l o7lVar4 = o7lVar2;
                        xp3 xp3Var4 = xp3Var2;
                        boolean z5 = z4;
                        e9g e9gVar4 = e9gVar2;
                        x8g x8gVar5 = x8gVar3;
                        boolean z6 = i16;
                        int i20 = i17;
                        short s2 = i5;
                        jy9Var.A(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z5, e9gVar4, x8gVar5, z6 ? 1 : 0, i20, (rk5) obj, iI0, s2);
                        return Unit.a;
                    }
                };
            }
        }
        i9 |= 100663296;
        x8gVar2 = x8gVar;
        i14 = i9 | 805306368;
        i15 = (wceVar2.h(this) ? 256 : 128) | 54;
        if ((306783379 & i14) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (wceVar2.t0(i14 & 1, z3)) {
            if (i18 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i7 != 0) {
                xp3Var3 = xp3.MEDIUM;
            } else {
                xp3Var3 = xp3Var;
            }
            if (i10 != 0) {
                e9gVar3 = c9g.b;
            } else {
                e9gVar3 = e9gVar;
            }
            if (i12 != 0) {
                x8gVar4 = null;
            } else {
                x8gVar4 = x8gVar2;
            }
            mx8 mx8Var4 = zfx.a;
            l29 l29Var4 = l29.d;
            c29 c29Var4 = c29.d;
            int i112 = i14 << 3;
            wceVar = wceVar2;
            v(cpyVar, cpyVar2, function0, new zp3(l29Var4, c29Var4), bq3.a(py8.d.d(wceVar2), l29Var4.d(wceVar2), ey8.d.d(wceVar2), c29Var4.d(wceVar2), wceVar2, 0), xp3Var3, true, o7lVar3, bq3.b(4.0f, 12.0f, wceVar2, 224694, 0), false, e9gVar3, x8gVar4, 1, Integer.MAX_VALUE, wceVar, (i14 & 1022) | (i112 & 458752) | (i112 & 3670016) | ((i14 << 12) & 29360128) | ((i14 << 9) & 1879048192), ((i14 >> 21) & 1022) | 27648 | ((i15 << 9) & 458752), 0);
            xp3Var2 = xp3Var3;
            z4 = true;
            o7lVar2 = o7lVar3;
            e9gVar2 = e9gVar3;
            x8gVar3 = x8gVar4;
            i16 = 1;
            i17 = Integer.MAX_VALUE;
        } else {
            wceVar2.w0();
            xp3Var2 = xp3Var;
            z4 = z2;
            i16 = i2;
            i17 = i3;
            wceVar = wceVar2;
            x8gVar3 = x8gVar2;
            e9gVar2 = e9gVar;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: wp3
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
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i4 | 1);
                    jy9 jy9Var = this.b;
                    cpy cpyVar3 = cpyVar;
                    cpy cpyVar4 = cpyVar2;
                    Function0 function1 = function0;
                    o7l o7lVar4 = o7lVar2;
                    xp3 xp3Var4 = xp3Var2;
                    boolean z5 = z4;
                    e9g e9gVar4 = e9gVar2;
                    x8g x8gVar5 = x8gVar3;
                    boolean z6 = i16;
                    int i20 = i17;
                    short s2 = i5;
                    jy9Var.A(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z5, e9gVar4, x8gVar5, z6 ? 1 : 0, i20, (rk5) obj, iI0, s2);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x0188  */
    /* JADX WARN: Code duplicated, block: B:98:0x019d  */
    public void B(cpy cpyVar, cpy cpyVar2, Function0 function0, o7l o7lVar, xp3 xp3Var, boolean z2, boolean z3, e9g e9gVar, int i2, int i3, rk5 rk5Var, int i4, int i5) {
        int i6;
        o7l o7lVar2;
        int i7;
        int iOrdinal;
        int i8;
        int i9;
        boolean z4;
        int i10;
        int i11;
        boolean z5;
        int i12;
        int i13;
        int i14;
        boolean z6;
        xp3 xp3Var2;
        e9g e9gVar2;
        int i15;
        o7l o7lVar3;
        wce wceVar;
        boolean z7;
        int i16;
        f6s f6sVarE;
        o7l o7lVar4;
        xp3 xp3Var3;
        boolean z8;
        boolean z9;
        cpyVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1943034588);
        if ((i4 & 6) == 0) {
            i6 = (wceVar2.h(cpyVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar2.h(cpyVar2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i17 = i5 & 8;
        if (i17 == 0) {
            if ((i4 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                i6 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (xp3Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = xp3Var.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i6 |= i8;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    z4 = z2;
                    if (wceVar2.i(z4)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    if ((1572864 & i4) == 0) {
                        z5 = z3;
                        if (wceVar2.i(z5)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i6 |= i12;
                    }
                    i13 = 918552576 | i6;
                    i14 = (wceVar2.h(this) ? 256 : 128) | 54;
                    if ((306783379 & i13) == 306783378 || (i14 & 147) != 146) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (wceVar2.t0(i13 & 1, z6)) {
                        if (i17 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i7 != 0) {
                            xp3Var3 = xp3.MEDIUM;
                        } else {
                            xp3Var3 = xp3Var;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z5;
                        }
                        mx8 mx8Var = zfx.a;
                        l29 l29Var = l29.d;
                        c29 c29Var = c29.d;
                        zp3 zp3Var = new zp3(l29Var, c29Var);
                        float f2 = bq3.a;
                        pl8 pl8VarA = bq3.a(d19.d.d(wceVar2), l29Var.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        int i18 = i13 << 3;
                        e9g e9gVar3 = c9g.b;
                        wceVar = wceVar2;
                        v(cpyVar, cpyVar2, function0, zp3Var, pl8VarA, xp3Var3, z8, o7lVar4, null, z9, e9gVar3, null, 1, Integer.MAX_VALUE, wceVar, (i13 & 1022) | (i18 & 458752) | (i18 & 3670016) | ((i13 << 12) & 29360128) | ((i13 << 9) & 1879048192), ((i13 >> 21) & 1022) | 27648 | ((i14 << 9) & 458752), 256);
                        xp3Var2 = xp3Var3;
                        z4 = z8;
                        o7lVar3 = o7lVar4;
                        z7 = z9;
                        e9gVar2 = e9gVar3;
                        i15 = 1;
                        i16 = Integer.MAX_VALUE;
                    } else {
                        wceVar2.w0();
                        xp3Var2 = xp3Var;
                        e9gVar2 = e9gVar;
                        i15 = i2;
                        o7lVar3 = o7lVar2;
                        wceVar = wceVar2;
                        z7 = z5;
                        i16 = i3;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new rp3(this, cpyVar, cpyVar2, function0, o7lVar3, xp3Var2, z4, z7, e9gVar2, i15, i16, i4, i5);
                    }
                }
                i6 |= 1572864;
                z5 = z3;
                i13 = 918552576 | i6;
                i14 = (wceVar2.h(this) ? 256 : 128) | 54;
                if ((306783379 & i13) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (wceVar2.t0(i13 & 1, z6)) {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z5;
                    }
                    mx8 mx8Var2 = zfx.a;
                    l29 l29Var2 = l29.d;
                    c29 c29Var2 = c29.d;
                    zp3 zp3Var2 = new zp3(l29Var2, c29Var2);
                    float f3 = bq3.a;
                    pl8 pl8VarA2 = bq3.a(d19.d.d(wceVar2), l29Var2.d(wceVar2), ey8.d.d(wceVar2), c29Var2.d(wceVar2), wceVar2, 0);
                    int i19 = i13 << 3;
                    e9g e9gVar4 = c9g.b;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var2, pl8VarA2, xp3Var3, z8, o7lVar4, null, z9, e9gVar4, null, 1, Integer.MAX_VALUE, wceVar, (i13 & 1022) | (i19 & 458752) | (i19 & 3670016) | ((i13 << 12) & 29360128) | ((i13 << 9) & 1879048192), ((i13 >> 21) & 1022) | 27648 | ((i14 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z4 = z8;
                    o7lVar3 = o7lVar4;
                    z7 = z9;
                    e9gVar2 = e9gVar4;
                    i15 = 1;
                    i16 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    e9gVar2 = e9gVar;
                    i15 = i2;
                    o7lVar3 = o7lVar2;
                    wceVar = wceVar2;
                    z7 = z5;
                    i16 = i3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new rp3(this, cpyVar, cpyVar2, function0, o7lVar3, xp3Var2, z4, z7, e9gVar2, i15, i16, i4, i5);
                }
            }
            i6 |= 196608;
            z4 = z2;
            i11 = i5 & 64;
            if (i11 != 0) {
                if ((1572864 & i4) == 0) {
                    z5 = z3;
                    if (wceVar2.i(z5)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
                i13 = 918552576 | i6;
                i14 = (wceVar2.h(this) ? 256 : 128) | 54;
                if ((306783379 & i13) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (wceVar2.t0(i13 & 1, z6)) {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z5;
                    }
                    mx8 mx8Var3 = zfx.a;
                    l29 l29Var3 = l29.d;
                    c29 c29Var3 = c29.d;
                    zp3 zp3Var3 = new zp3(l29Var3, c29Var3);
                    float f4 = bq3.a;
                    pl8 pl8VarA3 = bq3.a(d19.d.d(wceVar2), l29Var3.d(wceVar2), ey8.d.d(wceVar2), c29Var3.d(wceVar2), wceVar2, 0);
                    int i110 = i13 << 3;
                    e9g e9gVar5 = c9g.b;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var3, pl8VarA3, xp3Var3, z8, o7lVar4, null, z9, e9gVar5, null, 1, Integer.MAX_VALUE, wceVar, (i13 & 1022) | (i110 & 458752) | (i110 & 3670016) | ((i13 << 12) & 29360128) | ((i13 << 9) & 1879048192), ((i13 >> 21) & 1022) | 27648 | ((i14 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z4 = z8;
                    o7lVar3 = o7lVar4;
                    z7 = z9;
                    e9gVar2 = e9gVar5;
                    i15 = 1;
                    i16 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    e9gVar2 = e9gVar;
                    i15 = i2;
                    o7lVar3 = o7lVar2;
                    wceVar = wceVar2;
                    z7 = z5;
                    i16 = i3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new rp3(this, cpyVar, cpyVar2, function0, o7lVar3, xp3Var2, z4, z7, e9gVar2, i15, i16, i4, i5);
                }
            }
            i6 |= 1572864;
            z5 = z3;
            i13 = 918552576 | i6;
            i14 = (wceVar2.h(this) ? 256 : 128) | 54;
            if ((306783379 & i13) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (wceVar2.t0(i13 & 1, z6)) {
                if (i17 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z5;
                }
                mx8 mx8Var4 = zfx.a;
                l29 l29Var4 = l29.d;
                c29 c29Var4 = c29.d;
                zp3 zp3Var4 = new zp3(l29Var4, c29Var4);
                float f5 = bq3.a;
                pl8 pl8VarA4 = bq3.a(d19.d.d(wceVar2), l29Var4.d(wceVar2), ey8.d.d(wceVar2), c29Var4.d(wceVar2), wceVar2, 0);
                int i111 = i13 << 3;
                e9g e9gVar6 = c9g.b;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var4, pl8VarA4, xp3Var3, z8, o7lVar4, null, z9, e9gVar6, null, 1, Integer.MAX_VALUE, wceVar, (i13 & 1022) | (i111 & 458752) | (i111 & 3670016) | ((i13 << 12) & 29360128) | ((i13 << 9) & 1879048192), ((i13 >> 21) & 1022) | 27648 | ((i14 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z4 = z8;
                o7lVar3 = o7lVar4;
                z7 = z9;
                e9gVar2 = e9gVar6;
                i15 = 1;
                i16 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                e9gVar2 = e9gVar;
                i15 = i2;
                o7lVar3 = o7lVar2;
                wceVar = wceVar2;
                z7 = z5;
                i16 = i3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new rp3(this, cpyVar, cpyVar2, function0, o7lVar3, xp3Var2, z4, z7, e9gVar2, i15, i16, i4, i5);
            }
        }
        i6 |= 3072;
        o7lVar2 = o7lVar;
        i7 = i5 & 16;
        if (i7 != 0) {
            i6 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (xp3Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = xp3Var.ordinal();
            }
            if (wceVar2.f(iOrdinal)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i6 |= i8;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            if ((196608 & i4) == 0) {
                z4 = z2;
                if (wceVar2.i(z4)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i6 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                if ((1572864 & i4) == 0) {
                    z5 = z3;
                    if (wceVar2.i(z5)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
                i13 = 918552576 | i6;
                i14 = (wceVar2.h(this) ? 256 : 128) | 54;
                if ((306783379 & i13) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (wceVar2.t0(i13 & 1, z6)) {
                    if (i17 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z5;
                    }
                    mx8 mx8Var5 = zfx.a;
                    l29 l29Var5 = l29.d;
                    c29 c29Var5 = c29.d;
                    zp3 zp3Var5 = new zp3(l29Var5, c29Var5);
                    float f6 = bq3.a;
                    pl8 pl8VarA5 = bq3.a(d19.d.d(wceVar2), l29Var5.d(wceVar2), ey8.d.d(wceVar2), c29Var5.d(wceVar2), wceVar2, 0);
                    int i112 = i13 << 3;
                    e9g e9gVar7 = c9g.b;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var5, pl8VarA5, xp3Var3, z8, o7lVar4, null, z9, e9gVar7, null, 1, Integer.MAX_VALUE, wceVar, (i13 & 1022) | (i112 & 458752) | (i112 & 3670016) | ((i13 << 12) & 29360128) | ((i13 << 9) & 1879048192), ((i13 >> 21) & 1022) | 27648 | ((i14 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z4 = z8;
                    o7lVar3 = o7lVar4;
                    z7 = z9;
                    e9gVar2 = e9gVar7;
                    i15 = 1;
                    i16 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    e9gVar2 = e9gVar;
                    i15 = i2;
                    o7lVar3 = o7lVar2;
                    wceVar = wceVar2;
                    z7 = z5;
                    i16 = i3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new rp3(this, cpyVar, cpyVar2, function0, o7lVar3, xp3Var2, z4, z7, e9gVar2, i15, i16, i4, i5);
                }
            }
            i6 |= 1572864;
            z5 = z3;
            i13 = 918552576 | i6;
            i14 = (wceVar2.h(this) ? 256 : 128) | 54;
            if ((306783379 & i13) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (wceVar2.t0(i13 & 1, z6)) {
                if (i17 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z5;
                }
                mx8 mx8Var6 = zfx.a;
                l29 l29Var6 = l29.d;
                c29 c29Var6 = c29.d;
                zp3 zp3Var6 = new zp3(l29Var6, c29Var6);
                float f7 = bq3.a;
                pl8 pl8VarA6 = bq3.a(d19.d.d(wceVar2), l29Var6.d(wceVar2), ey8.d.d(wceVar2), c29Var6.d(wceVar2), wceVar2, 0);
                int i113 = i13 << 3;
                e9g e9gVar8 = c9g.b;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var6, pl8VarA6, xp3Var3, z8, o7lVar4, null, z9, e9gVar8, null, 1, Integer.MAX_VALUE, wceVar, (i13 & 1022) | (i113 & 458752) | (i113 & 3670016) | ((i13 << 12) & 29360128) | ((i13 << 9) & 1879048192), ((i13 >> 21) & 1022) | 27648 | ((i14 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z4 = z8;
                o7lVar3 = o7lVar4;
                z7 = z9;
                e9gVar2 = e9gVar8;
                i15 = 1;
                i16 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                e9gVar2 = e9gVar;
                i15 = i2;
                o7lVar3 = o7lVar2;
                wceVar = wceVar2;
                z7 = z5;
                i16 = i3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new rp3(this, cpyVar, cpyVar2, function0, o7lVar3, xp3Var2, z4, z7, e9gVar2, i15, i16, i4, i5);
            }
        }
        i6 |= 196608;
        z4 = z2;
        i11 = i5 & 64;
        if (i11 != 0) {
            if ((1572864 & i4) == 0) {
                z5 = z3;
                if (wceVar2.i(z5)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
            i13 = 918552576 | i6;
            i14 = (wceVar2.h(this) ? 256 : 128) | 54;
            if ((306783379 & i13) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (wceVar2.t0(i13 & 1, z6)) {
                if (i17 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z5;
                }
                mx8 mx8Var7 = zfx.a;
                l29 l29Var7 = l29.d;
                c29 c29Var7 = c29.d;
                zp3 zp3Var7 = new zp3(l29Var7, c29Var7);
                float f8 = bq3.a;
                pl8 pl8VarA7 = bq3.a(d19.d.d(wceVar2), l29Var7.d(wceVar2), ey8.d.d(wceVar2), c29Var7.d(wceVar2), wceVar2, 0);
                int i114 = i13 << 3;
                e9g e9gVar9 = c9g.b;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var7, pl8VarA7, xp3Var3, z8, o7lVar4, null, z9, e9gVar9, null, 1, Integer.MAX_VALUE, wceVar, (i13 & 1022) | (i114 & 458752) | (i114 & 3670016) | ((i13 << 12) & 29360128) | ((i13 << 9) & 1879048192), ((i13 >> 21) & 1022) | 27648 | ((i14 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z4 = z8;
                o7lVar3 = o7lVar4;
                z7 = z9;
                e9gVar2 = e9gVar9;
                i15 = 1;
                i16 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                e9gVar2 = e9gVar;
                i15 = i2;
                o7lVar3 = o7lVar2;
                wceVar = wceVar2;
                z7 = z5;
                i16 = i3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new rp3(this, cpyVar, cpyVar2, function0, o7lVar3, xp3Var2, z4, z7, e9gVar2, i15, i16, i4, i5);
            }
        }
        i6 |= 1572864;
        z5 = z3;
        i13 = 918552576 | i6;
        i14 = (wceVar2.h(this) ? 256 : 128) | 54;
        if ((306783379 & i13) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (wceVar2.t0(i13 & 1, z6)) {
            if (i17 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i7 != 0) {
                xp3Var3 = xp3.MEDIUM;
            } else {
                xp3Var3 = xp3Var;
            }
            if (i9 != 0) {
                z8 = true;
            } else {
                z8 = z4;
            }
            if (i11 != 0) {
                z9 = false;
            } else {
                z9 = z5;
            }
            mx8 mx8Var8 = zfx.a;
            l29 l29Var8 = l29.d;
            c29 c29Var8 = c29.d;
            zp3 zp3Var8 = new zp3(l29Var8, c29Var8);
            float f9 = bq3.a;
            pl8 pl8VarA8 = bq3.a(d19.d.d(wceVar2), l29Var8.d(wceVar2), ey8.d.d(wceVar2), c29Var8.d(wceVar2), wceVar2, 0);
            int i115 = i13 << 3;
            e9g e9gVar10 = c9g.b;
            wceVar = wceVar2;
            v(cpyVar, cpyVar2, function0, zp3Var8, pl8VarA8, xp3Var3, z8, o7lVar4, null, z9, e9gVar10, null, 1, Integer.MAX_VALUE, wceVar, (i13 & 1022) | (i115 & 458752) | (i115 & 3670016) | ((i13 << 12) & 29360128) | ((i13 << 9) & 1879048192), ((i13 >> 21) & 1022) | 27648 | ((i14 << 9) & 458752), 256);
            xp3Var2 = xp3Var3;
            z4 = z8;
            o7lVar3 = o7lVar4;
            z7 = z9;
            e9gVar2 = e9gVar10;
            i15 = 1;
            i16 = Integer.MAX_VALUE;
        } else {
            wceVar2.w0();
            xp3Var2 = xp3Var;
            e9gVar2 = e9gVar;
            i15 = i2;
            o7lVar3 = o7lVar2;
            wceVar = wceVar2;
            z7 = z5;
            i16 = i3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rp3(this, cpyVar, cpyVar2, function0, o7lVar3, xp3Var2, z4, z7, e9gVar2, i15, i16, i4, i5);
        }
    }

    public void C(o7l o7lVar, wfx wfxVar, float f2, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        jy9 jy9Var;
        final float f3;
        final wfx wfxVar2;
        final o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(840867252);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ((i3 & 2) == 0 && wceVar.h(wfxVar)) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= wceVar.e(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(this) ? 2048 : 1024;
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                if (i5 != 0) {
                    o7lVar = l7l.b;
                }
                if ((i3 & 2) != 0) {
                    mx8 mx8Var = zfx.a;
                    wfxVar = hz8.d;
                    i4 &= -113;
                }
                if (i6 != 0) {
                    f2 = 1.0f;
                }
            } else {
                wceVar.w0();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            }
            o7l o7lVar3 = o7lVar;
            wfx wfxVar3 = wfxVar;
            float f4 = f2;
            wceVar.x();
            hk9 hk9Var = hk9.Horizontal;
            int i7 = ((i4 >> 6) & 14) | 3072 | (i4 & SyslogConstants.LOG_ALERT) | ((i4 << 6) & 896) | ((i4 << 3) & 57344);
            jy9Var = this;
            jy9Var.x(f4, wfxVar3, o7lVar3, hk9Var, wceVar, i7);
            f3 = f4;
            wfxVar2 = wfxVar3;
            o7lVar2 = o7lVar3;
        } else {
            jy9Var = this;
            wceVar.w0();
            f3 = f2;
            wfxVar2 = wfxVar;
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final jy9 jy9Var2 = jy9Var;
            f6sVarE.d = new Function2() { // from class: ek9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.C(o7lVar2, wfxVar2, f3, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public void D(o7l o7lVar, wfx wfxVar, float f2, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        jy9 jy9Var;
        final float f3;
        final wfx wfxVar2;
        final o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1798819409);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i4 | (((i3 & 2) == 0 && wceVar.h(wfxVar)) ? 32 : 16) | 384 | (wceVar.h(this) ? 2048 : 1024);
        if (wceVar.t0(i6 & 1, (i6 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                if (i5 != 0) {
                    o7lVar = l7l.b;
                }
                if ((i3 & 2) != 0) {
                    mx8 mx8Var = zfx.a;
                    wfxVar = hz8.d;
                    i6 &= -113;
                }
                f2 = 1.0f;
            } else {
                wceVar.w0();
                if ((i3 & 2) != 0) {
                    i6 &= -113;
                }
            }
            o7l o7lVar3 = o7lVar;
            wfx wfxVar3 = wfxVar;
            float f4 = f2;
            wceVar.x();
            int i7 = i6 & 8190;
            jy9Var = this;
            jy9Var.C(o7lVar3, wfxVar3, f4, wceVar, i7, 0);
            o7lVar2 = o7lVar3;
            wfxVar2 = wfxVar3;
            f3 = f4;
        } else {
            jy9Var = this;
            wceVar.w0();
            f3 = f2;
            wfxVar2 = wfxVar;
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final jy9 jy9Var2 = jy9Var;
            f6sVarE.d = new Function2() { // from class: fk9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.D(o7lVar2, wfxVar2, f3, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0140  */
    /* JADX WARN: Code duplicated, block: B:107:0x0145  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:110:0x014e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0152  */
    /* JADX WARN: Code duplicated, block: B:113:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x0159  */
    /* JADX WARN: Code duplicated, block: B:116:0x015c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0160  */
    /* JADX WARN: Code duplicated, block: B:119:0x0165  */
    /* JADX WARN: Code duplicated, block: B:121:0x0169  */
    /* JADX WARN: Code duplicated, block: B:122:0x016d  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:127:0x0205  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5 A[PHI: r17
  0x00c5: PHI (r17v15 int) = (r17v0 int), (r17v6 int), (r17v7 int) binds: [B:70:0x00c3, B:80:0x00e0, B:79:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0111  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x012a  */
    public void E(cpy cpyVar, cpy cpyVar2, Function0 function0, o7l o7lVar, xp3 xp3Var, boolean z2, boolean z3, e9g e9gVar, x8g x8gVar, int i2, int i3, rk5 rk5Var, int i4, int i5) {
        int i6;
        o7l o7lVar2;
        int i7;
        int iOrdinal;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4;
        int i12;
        int i13;
        int i14;
        boolean zJ;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z5;
        xp3 xp3Var2;
        boolean z6;
        e9g e9gVar2;
        x8g x8gVar2;
        int i20;
        int i21;
        wce wceVar;
        boolean z7;
        f6s f6sVarE;
        o7l o7lVar3;
        xp3 xp3Var3;
        boolean z8;
        boolean z9;
        e9g e9gVar3;
        x8g x8gVar3;
        cpyVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1143064759);
        if ((i4 & 6) == 0) {
            i6 = (wceVar2.h(cpyVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar2.h(cpyVar2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i22 = i5 & 8;
        if (i22 == 0) {
            if ((i4 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                i6 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (xp3Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = xp3Var.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i6 |= i8;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    if (wceVar2.i(z2)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    i6 |= 1572864;
                    z4 = z3;
                } else {
                    z4 = z3;
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.i(z4)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i6 |= i12;
                    }
                }
                i13 = i5 & 128;
                i14 = 12582912;
                if (i13 == 0) {
                    i6 |= i14;
                } else if ((i4 & 12582912) == 0) {
                    if ((i4 & 16777216) == 0) {
                        zJ = wceVar2.h(e9gVar);
                    } else {
                        zJ = wceVar2.j(e9gVar);
                    }
                    if (zJ) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 256;
                if (i15 != 0) {
                    if ((i4 & 100663296) == 0) {
                        if (wceVar2.h(x8gVar)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i6 |= i16;
                    }
                    i17 = i6 | 805306368;
                    if (wceVar2.h(this)) {
                        i18 = 256;
                    } else {
                        i18 = 128;
                    }
                    i19 = 54 | i18;
                    if ((i17 & 306783379) == 306783378 || (i19 & 147) != 146) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar2.t0(i17 & 1, z5)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i7 != 0) {
                            xp3Var3 = xp3.MEDIUM;
                        } else {
                            xp3Var3 = xp3Var;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z2;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i13 != 0) {
                            e9gVar3 = c9g.b;
                        } else {
                            e9gVar3 = e9gVar;
                        }
                        if (i15 != 0) {
                            x8gVar3 = null;
                        } else {
                            x8gVar3 = x8gVar;
                        }
                        mx8 mx8Var = zfx.a;
                        m29 m29Var = m29.d;
                        c29 c29Var = c29.d;
                        zp3 zp3Var = new zp3(m29Var, c29Var);
                        float f2 = bq3.a;
                        pl8 pl8VarA = bq3.a(c09.d.d(wceVar2), m29Var.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        int i23 = i17 & 1022;
                        int i24 = i17 << 3;
                        wceVar = wceVar2;
                        v(cpyVar, cpyVar2, function0, zp3Var, pl8VarA, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i23 | (i24 & 458752) | (i24 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                        xp3Var2 = xp3Var3;
                        z6 = z8;
                        o7lVar2 = o7lVar3;
                        z7 = z9;
                        e9gVar2 = e9gVar3;
                        x8gVar2 = x8gVar3;
                        i20 = 1;
                        i21 = Integer.MAX_VALUE;
                    } else {
                        wceVar2.w0();
                        xp3Var2 = xp3Var;
                        z6 = z2;
                        e9gVar2 = e9gVar;
                        x8gVar2 = x8gVar;
                        i20 = i2;
                        i21 = i3;
                        wceVar = wceVar2;
                        z7 = z4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 0);
                    }
                }
                i6 |= 100663296;
                i17 = i6 | 805306368;
                if (wceVar2.h(this)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i19 = 54 | i18;
                if ((i17 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i17 & 1, z5)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i13 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i15 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar;
                    }
                    mx8 mx8Var2 = zfx.a;
                    m29 m29Var2 = m29.d;
                    c29 c29Var2 = c29.d;
                    zp3 zp3Var2 = new zp3(m29Var2, c29Var2);
                    float f3 = bq3.a;
                    pl8 pl8VarA2 = bq3.a(c09.d.d(wceVar2), m29Var2.d(wceVar2), ey8.d.d(wceVar2), c29Var2.d(wceVar2), wceVar2, 0);
                    int i25 = i17 & 1022;
                    int i26 = i17 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var2, pl8VarA2, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i25 | (i26 & 458752) | (i26 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z6 = z8;
                    o7lVar2 = o7lVar3;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar2 = x8gVar3;
                    i20 = 1;
                    i21 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z6 = z2;
                    e9gVar2 = e9gVar;
                    x8gVar2 = x8gVar;
                    i20 = i2;
                    i21 = i3;
                    wceVar = wceVar2;
                    z7 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 0);
                }
            }
            i6 |= 196608;
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.i(z4)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
            }
            i13 = i5 & 128;
            i14 = 12582912;
            if (i13 == 0) {
                i6 |= i14;
            } else if ((i4 & 12582912) == 0) {
                if ((i4 & 16777216) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i6 |= i14;
            }
            i15 = i5 & 256;
            if (i15 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (wceVar2.h(x8gVar)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i6 |= i16;
                }
                i17 = i6 | 805306368;
                if (wceVar2.h(this)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i19 = 54 | i18;
                if ((i17 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i17 & 1, z5)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i13 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i15 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar;
                    }
                    mx8 mx8Var3 = zfx.a;
                    m29 m29Var3 = m29.d;
                    c29 c29Var3 = c29.d;
                    zp3 zp3Var3 = new zp3(m29Var3, c29Var3);
                    float f4 = bq3.a;
                    pl8 pl8VarA3 = bq3.a(c09.d.d(wceVar2), m29Var3.d(wceVar2), ey8.d.d(wceVar2), c29Var3.d(wceVar2), wceVar2, 0);
                    int i27 = i17 & 1022;
                    int i28 = i17 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var3, pl8VarA3, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i27 | (i28 & 458752) | (i28 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z6 = z8;
                    o7lVar2 = o7lVar3;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar2 = x8gVar3;
                    i20 = 1;
                    i21 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z6 = z2;
                    e9gVar2 = e9gVar;
                    x8gVar2 = x8gVar;
                    i20 = i2;
                    i21 = i3;
                    wceVar = wceVar2;
                    z7 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 0);
                }
            }
            i6 |= 100663296;
            i17 = i6 | 805306368;
            if (wceVar2.h(this)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i19 = 54 | i18;
            if ((i17 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i17 & 1, z5)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i13 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i15 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar;
                }
                mx8 mx8Var4 = zfx.a;
                m29 m29Var4 = m29.d;
                c29 c29Var4 = c29.d;
                zp3 zp3Var4 = new zp3(m29Var4, c29Var4);
                float f5 = bq3.a;
                pl8 pl8VarA4 = bq3.a(c09.d.d(wceVar2), m29Var4.d(wceVar2), ey8.d.d(wceVar2), c29Var4.d(wceVar2), wceVar2, 0);
                int i29 = i17 & 1022;
                int i210 = i17 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var4, pl8VarA4, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i29 | (i210 & 458752) | (i210 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z6 = z8;
                o7lVar2 = o7lVar3;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar2 = x8gVar3;
                i20 = 1;
                i21 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z6 = z2;
                e9gVar2 = e9gVar;
                x8gVar2 = x8gVar;
                i20 = i2;
                i21 = i3;
                wceVar = wceVar2;
                z7 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 0);
            }
        }
        i6 |= 3072;
        o7lVar2 = o7lVar;
        i7 = i5 & 16;
        if (i7 != 0) {
            i6 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (xp3Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = xp3Var.ordinal();
            }
            if (wceVar2.f(iOrdinal)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i6 |= i8;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            if ((196608 & i4) == 0) {
                if (wceVar2.i(z2)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i6 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.i(z4)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
            }
            i13 = i5 & 128;
            i14 = 12582912;
            if (i13 == 0) {
                i6 |= i14;
            } else if ((i4 & 12582912) == 0) {
                if ((i4 & 16777216) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i6 |= i14;
            }
            i15 = i5 & 256;
            if (i15 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (wceVar2.h(x8gVar)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i6 |= i16;
                }
                i17 = i6 | 805306368;
                if (wceVar2.h(this)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i19 = 54 | i18;
                if ((i17 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i17 & 1, z5)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i13 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i15 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar;
                    }
                    mx8 mx8Var5 = zfx.a;
                    m29 m29Var5 = m29.d;
                    c29 c29Var5 = c29.d;
                    zp3 zp3Var5 = new zp3(m29Var5, c29Var5);
                    float f6 = bq3.a;
                    pl8 pl8VarA5 = bq3.a(c09.d.d(wceVar2), m29Var5.d(wceVar2), ey8.d.d(wceVar2), c29Var5.d(wceVar2), wceVar2, 0);
                    int i211 = i17 & 1022;
                    int i212 = i17 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var5, pl8VarA5, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i211 | (i212 & 458752) | (i212 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z6 = z8;
                    o7lVar2 = o7lVar3;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar2 = x8gVar3;
                    i20 = 1;
                    i21 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z6 = z2;
                    e9gVar2 = e9gVar;
                    x8gVar2 = x8gVar;
                    i20 = i2;
                    i21 = i3;
                    wceVar = wceVar2;
                    z7 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 0);
                }
            }
            i6 |= 100663296;
            i17 = i6 | 805306368;
            if (wceVar2.h(this)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i19 = 54 | i18;
            if ((i17 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i17 & 1, z5)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i13 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i15 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar;
                }
                mx8 mx8Var6 = zfx.a;
                m29 m29Var6 = m29.d;
                c29 c29Var6 = c29.d;
                zp3 zp3Var6 = new zp3(m29Var6, c29Var6);
                float f7 = bq3.a;
                pl8 pl8VarA6 = bq3.a(c09.d.d(wceVar2), m29Var6.d(wceVar2), ey8.d.d(wceVar2), c29Var6.d(wceVar2), wceVar2, 0);
                int i213 = i17 & 1022;
                int i214 = i17 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var6, pl8VarA6, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i213 | (i214 & 458752) | (i214 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z6 = z8;
                o7lVar2 = o7lVar3;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar2 = x8gVar3;
                i20 = 1;
                i21 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z6 = z2;
                e9gVar2 = e9gVar;
                x8gVar2 = x8gVar;
                i20 = i2;
                i21 = i3;
                wceVar = wceVar2;
                z7 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 0);
            }
        }
        i6 |= 196608;
        i11 = i5 & 64;
        if (i11 != 0) {
            i6 |= 1572864;
            z4 = z3;
        } else {
            z4 = z3;
            if ((i4 & 1572864) == 0) {
                if (wceVar2.i(z4)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
        }
        i13 = i5 & 128;
        i14 = 12582912;
        if (i13 == 0) {
            i6 |= i14;
        } else if ((i4 & 12582912) == 0) {
            if ((i4 & 16777216) == 0) {
                zJ = wceVar2.h(e9gVar);
            } else {
                zJ = wceVar2.j(e9gVar);
            }
            if (zJ) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i6 |= i14;
        }
        i15 = i5 & 256;
        if (i15 != 0) {
            if ((i4 & 100663296) == 0) {
                if (wceVar2.h(x8gVar)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i6 |= i16;
            }
            i17 = i6 | 805306368;
            if (wceVar2.h(this)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i19 = 54 | i18;
            if ((i17 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i17 & 1, z5)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i13 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i15 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar;
                }
                mx8 mx8Var7 = zfx.a;
                m29 m29Var7 = m29.d;
                c29 c29Var7 = c29.d;
                zp3 zp3Var7 = new zp3(m29Var7, c29Var7);
                float f8 = bq3.a;
                pl8 pl8VarA7 = bq3.a(c09.d.d(wceVar2), m29Var7.d(wceVar2), ey8.d.d(wceVar2), c29Var7.d(wceVar2), wceVar2, 0);
                int i215 = i17 & 1022;
                int i216 = i17 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var7, pl8VarA7, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i215 | (i216 & 458752) | (i216 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z6 = z8;
                o7lVar2 = o7lVar3;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar2 = x8gVar3;
                i20 = 1;
                i21 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z6 = z2;
                e9gVar2 = e9gVar;
                x8gVar2 = x8gVar;
                i20 = i2;
                i21 = i3;
                wceVar = wceVar2;
                z7 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 0);
            }
        }
        i6 |= 100663296;
        i17 = i6 | 805306368;
        if (wceVar2.h(this)) {
            i18 = 256;
        } else {
            i18 = 128;
        }
        i19 = 54 | i18;
        if ((i17 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (wceVar2.t0(i17 & 1, z5)) {
            if (i22 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i7 != 0) {
                xp3Var3 = xp3.MEDIUM;
            } else {
                xp3Var3 = xp3Var;
            }
            if (i9 != 0) {
                z8 = true;
            } else {
                z8 = z2;
            }
            if (i11 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (i13 != 0) {
                e9gVar3 = c9g.b;
            } else {
                e9gVar3 = e9gVar;
            }
            if (i15 != 0) {
                x8gVar3 = null;
            } else {
                x8gVar3 = x8gVar;
            }
            mx8 mx8Var8 = zfx.a;
            m29 m29Var8 = m29.d;
            c29 c29Var8 = c29.d;
            zp3 zp3Var8 = new zp3(m29Var8, c29Var8);
            float f9 = bq3.a;
            pl8 pl8VarA8 = bq3.a(c09.d.d(wceVar2), m29Var8.d(wceVar2), ey8.d.d(wceVar2), c29Var8.d(wceVar2), wceVar2, 0);
            int i217 = i17 & 1022;
            int i218 = i17 << 3;
            wceVar = wceVar2;
            v(cpyVar, cpyVar2, function0, zp3Var8, pl8VarA8, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i217 | (i218 & 458752) | (i218 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
            xp3Var2 = xp3Var3;
            z6 = z8;
            o7lVar2 = o7lVar3;
            z7 = z9;
            e9gVar2 = e9gVar3;
            x8gVar2 = x8gVar3;
            i20 = 1;
            i21 = Integer.MAX_VALUE;
        } else {
            wceVar2.w0();
            xp3Var2 = xp3Var;
            z6 = z2;
            e9gVar2 = e9gVar;
            x8gVar2 = x8gVar;
            i20 = i2;
            i21 = i3;
            wceVar = wceVar2;
            z7 = z4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0052  */
    /* JADX WARN: Code duplicated, block: B:35:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:44:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x0078  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public void F(final o7l o7lVar, float f2, boolean z2, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        boolean z3;
        boolean z4;
        final boolean z5;
        final float f3;
        f6s f6sVarE;
        boolean z6;
        int i5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-906049264);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= wceVar.e(f2) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                z3 = z2;
                i4 |= wceVar.i(z3) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (wceVar.h(this)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i4 & 1171) != 1170) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i4 & 1, z4)) {
                if (i6 != 0) {
                    f2 = 8.0f;
                }
                if (i7 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                u(pwt.b(f2), o7lVar, null, z6, wceVar, (i4 << 3) & 64624);
                z5 = z6;
            } else {
                wceVar.w0();
                z5 = z3;
            }
            f3 = f2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: aiw
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.F(o7lVar, f3, z5, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 384;
        z3 = z2;
        if ((i2 & 3072) == 0) {
            if (wceVar.h(this)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i4 & 1171) != 1170) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i4 & 1, z4)) {
            if (i6 != 0) {
                f2 = 8.0f;
            }
            if (i7 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            u(pwt.b(f2), o7lVar, null, z6, wceVar, (i4 << 3) & 64624);
            z5 = z6;
        } else {
            wceVar.w0();
            z5 = z3;
        }
        f3 = f2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: aiw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.F(o7lVar, f3, z5, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public void G(int i2, rk5 rk5Var, o7l o7lVar, boolean z2) {
        int i3;
        boolean z3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(787621164);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(this) ? 256 : 128;
        }
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            rwv rwvVar = bb20.k;
            int i5 = ((i4 << 3) & SyslogConstants.LOG_ALERT) | 6;
            int i6 = i4 << 6;
            u(rwvVar, o7lVar, null, true, wceVar, i5 | (i6 & 7168) | (i6 & 57344));
            z3 = true;
        } else {
            wceVar.w0();
            z3 = z2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) this, (Object) o7lVar, z3, i2, (byte) 14);
        }
    }

    public void H(o7l o7lVar, wfx wfxVar, float f2, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        wfx wfxVar2;
        float f3;
        int i5;
        float f4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(563693858);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i4 | 400;
        if ((i2 & 3072) == 0) {
            i7 |= wceVar.h(this) ? 2048 : 1024;
        }
        if (wceVar.t0(i7 & 1, (i7 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                if (i6 != 0) {
                    o7lVar = l7l.b;
                }
                mx8 mx8Var = zfx.a;
                wfxVar = hz8.d;
                i5 = i7 & (-113);
                f4 = 1.0f;
            } else {
                wceVar.w0();
                i5 = i7 & (-113);
                f4 = f2;
            }
            o7l o7lVar3 = o7lVar;
            wfx wfxVar3 = wfxVar;
            wceVar.x();
            x(f4, wfxVar3, o7lVar3, hk9.Vertical, wceVar, ((i5 << 6) & 896) | 3078 | ((i5 << 3) & 57344));
            f3 = f4;
            wfxVar2 = wfxVar3;
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            wfxVar2 = wfxVar;
            f3 = f2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk9(this, o7lVar2, wfxVar2, f3, i2, i3, (byte) 0);
        }
    }

    public g7 I() {
        g7 g7Var;
        g7 g7Var2 = g7.h;
        if (g7Var2 != null) {
            return g7Var2;
        }
        synchronized (this) {
            g7Var = g7.h;
            if (g7Var == null) {
                g7 g7Var3 = new g7(g7.j(y8c.a()), new z6((byte) 0));
                g7.h = g7Var3;
                g7Var = g7Var3;
            }
        }
        return g7Var;
    }

    @Override // defpackage.ur3
    public byte[] a(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    @Override // defpackage.wly
    public float b() {
        return Float.NaN;
    }

    @Override // defpackage.i42, defpackage.l42
    public float c() {
        return 0.0f;
    }

    @Override // defpackage.dr4
    public long d() {
        Instant instant = Clock.systemUTC().instant();
        return TimeUnit.SECONDS.toNanos(instant.getEpochSecond()) + ((long) instant.getNano());
    }

    @Override // defpackage.wly
    public long e() {
        int i2 = vz4.k;
        return vz4.j;
    }

    @Override // defpackage.i42
    public void f(j39 j39Var, int i2, int[] iArr, huh huhVar, int[] iArr2) {
        if (huhVar == huh.Ltr) {
            al6.x0(i2, iArr, iArr2, false);
        } else {
            al6.x0(i2, iArr, iArr2, true);
        }
    }

    @Override // defpackage.q33
    public boolean g(float f2) {
        throw new IllegalStateException("not implemented");
    }

    @Override // defpackage.q33
    public iih h() {
        throw new IllegalStateException("not implemented");
    }

    @Override // defpackage.q33
    public boolean i(float f2) {
        return false;
    }

    @Override // defpackage.q33
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        Object objC = lxcVar.c(new ftr(j9i.class, Executor.class));
        objC.getClass();
        return oo3.J((Executor) objC);
    }

    @Override // defpackage.q33
    public float k() {
        return 0.0f;
    }

    @Override // defpackage.wk6
    public Object l(Task task) throws IOException {
        if (task.isSuccessful()) {
            return (Bundle) task.getResult();
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
    }

    @Override // defpackage.l42
    public void m(j39 j39Var, int i2, int[] iArr, int[] iArr2) {
        al6.x0(i2, iArr, iArr2, false);
    }

    @Override // defpackage.mc20
    public Object n(mah mahVar, float f2) {
        switch (this.b) {
            case 3:
                boolean z2 = mahVar.o() == lah.BEGIN_ARRAY;
                if (z2) {
                    mahVar.a();
                }
                double dI = mahVar.i();
                double dI2 = mahVar.i();
                double dI3 = mahVar.i();
                double dI4 = mahVar.o() == lah.NUMBER ? mahVar.i() : 1.0d;
                if (z2) {
                    mahVar.c();
                }
                if (dI <= 1.0d && dI2 <= 1.0d && dI3 <= 1.0d) {
                    dI *= 255.0d;
                    dI2 *= 255.0d;
                    dI3 *= 255.0d;
                    if (dI4 <= 1.0d) {
                        dI4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) dI4, (int) dI, (int) dI2, (int) dI3));
            case 7:
                return Float.valueOf(xah.d(mahVar) * f2);
            case 8:
                return Integer.valueOf(Math.round(xah.d(mahVar) * f2));
            default:
                lah lahVarO = mahVar.o();
                if (lahVarO == lah.BEGIN_ARRAY) {
                    return xah.b(mahVar, f2);
                }
                if (lahVarO == lah.BEGIN_OBJECT) {
                    return xah.b(mahVar, f2);
                }
                if (lahVarO != lah.NUMBER) {
                    i1f.i(lahVarO, "Cannot convert json to point. Next token is ");
                    return null;
                }
                PointF pointF = new PointF(((float) mahVar.i()) * f2, ((float) mahVar.i()) * f2);
                while (mahVar.g()) {
                    mahVar.y();
                }
                return pointF;
        }
    }

    @Override // defpackage.z310
    public t310 o(zns znsVar) {
        znsVar.getClass();
        return null;
    }

    @Override // defpackage.oqw
    public boolean p(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.q33
    public float q() {
        return 1.0f;
    }

    @Override // defpackage.wly
    public yl3 r() {
        return null;
    }

    @Override // defpackage.dr4
    public long s() {
        return System.nanoTime();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0124  */
    /* JADX WARN: Code duplicated, block: B:103:0x0137  */
    /* JADX WARN: Code duplicated, block: B:107:0x0141  */
    /* JADX WARN: Code duplicated, block: B:110:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0152  */
    /* JADX WARN: Code duplicated, block: B:114:0x0156  */
    /* JADX WARN: Code duplicated, block: B:115:0x015b  */
    /* JADX WARN: Code duplicated, block: B:117:0x015f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0162  */
    /* JADX WARN: Code duplicated, block: B:120:0x0166  */
    /* JADX WARN: Code duplicated, block: B:121:0x0169  */
    /* JADX WARN: Code duplicated, block: B:123:0x016d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0172  */
    /* JADX WARN: Code duplicated, block: B:126:0x0176  */
    /* JADX WARN: Code duplicated, block: B:127:0x017a  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:132:0x0216  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8 A[PHI: r18
  0x00c8: PHI (r18v15 int) = (r18v0 int), (r18v6 int), (r18v7 int) binds: [B:70:0x00c6, B:80:0x00e3, B:79:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0101  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a  */
    /* JADX WARN: Code duplicated, block: B:97:0x011d  */
    public void t(final cpy cpyVar, final cpy cpyVar2, final Function0 function0, o7l o7lVar, xp3 xp3Var, boolean z2, boolean z3, e9g e9gVar, x8g x8gVar, int i2, int i3, rk5 rk5Var, final int i4, final int i5, final int i6) {
        int i7;
        final o7l o7lVar2;
        int i8;
        int iOrdinal;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        int i13;
        int i14;
        int i15;
        boolean zJ;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z5;
        final xp3 xp3Var2;
        final boolean z6;
        final e9g e9gVar2;
        final x8g x8gVar2;
        final int i21;
        final int i22;
        wce wceVar;
        final boolean z7;
        f6s f6sVarE;
        o7l o7lVar3;
        xp3 xp3Var3;
        boolean z8;
        boolean z9;
        e9g e9gVar3;
        x8g x8gVar3;
        int i23;
        cpyVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(959856813);
        if ((i4 & 6) == 0) {
            i7 = (wceVar2.h(cpyVar) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= wceVar2.h(cpyVar2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i24 = i6 & 8;
        if (i24 == 0) {
            if ((i4 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i7 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i8 = i6 & 16;
            if (i8 != 0) {
                i7 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (xp3Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = xp3Var.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i7 |= i9;
            }
            i10 = i6 & 32;
            if (i10 != 0) {
                if ((196608 & i4) == 0) {
                    if (wceVar2.i(z2)) {
                        i11 = 131072;
                    } else {
                        i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i11;
                }
                i12 = i6 & 64;
                if (i12 != 0) {
                    i7 |= 1572864;
                    z4 = z3;
                } else {
                    z4 = z3;
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.i(z4)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i7 |= i13;
                    }
                }
                i14 = i6 & 128;
                i15 = 12582912;
                if (i14 == 0) {
                    i7 |= i15;
                } else if ((i4 & 12582912) == 0) {
                    if ((i4 & 16777216) == 0) {
                        zJ = wceVar2.h(e9gVar);
                    } else {
                        zJ = wceVar2.j(e9gVar);
                    }
                    if (zJ) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i7 |= i15;
                }
                i16 = i6 & 256;
                if (i16 != 0) {
                    if ((i4 & 100663296) == 0) {
                        if (wceVar2.h(x8gVar)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i7 |= i17;
                    }
                    i18 = i7 | 805306368;
                    i19 = i5 | 54;
                    if ((i5 & 384) != 0) {
                        if (wceVar2.h(this)) {
                            i23 = 256;
                        } else {
                            i23 = 128;
                        }
                        i19 |= i23;
                    }
                    i20 = i19;
                    if ((i18 & 306783379) == 306783378 || (i20 & 147) != 146) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar2.t0(i18 & 1, z5)) {
                        if (i24 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i8 != 0) {
                            xp3Var3 = xp3.MEDIUM;
                        } else {
                            xp3Var3 = xp3Var;
                        }
                        if (i10 != 0) {
                            z8 = true;
                        } else {
                            z8 = z2;
                        }
                        if (i12 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i14 != 0) {
                            e9gVar3 = c9g.b;
                        } else {
                            e9gVar3 = e9gVar;
                        }
                        if (i16 != 0) {
                            x8gVar3 = null;
                        } else {
                            x8gVar3 = x8gVar;
                        }
                        mx8 mx8Var = zfx.a;
                        b29 b29Var = b29.d;
                        c29 c29Var = c29.d;
                        zp3 zp3Var = new zp3(b29Var, c29Var);
                        float f2 = bq3.a;
                        int i25 = i18 & 1022;
                        int i26 = i18 << 3;
                        wceVar = wceVar2;
                        v(cpyVar, cpyVar2, function0, zp3Var, bq3.a(yx8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0), xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i25 | (i26 & 458752) | (i26 & 3670016) | ((i18 << 12) & 29360128) | ((i18 << 9) & 1879048192), ((i18 >> 21) & 1022) | 27648 | ((i20 << 9) & 458752), 256);
                        xp3Var2 = xp3Var3;
                        z6 = z8;
                        o7lVar2 = o7lVar3;
                        z7 = z9;
                        e9gVar2 = e9gVar3;
                        x8gVar2 = x8gVar3;
                        i21 = 1;
                        i22 = Integer.MAX_VALUE;
                    } else {
                        wceVar2.w0();
                        xp3Var2 = xp3Var;
                        z6 = z2;
                        e9gVar2 = e9gVar;
                        x8gVar2 = x8gVar;
                        i21 = i2;
                        i22 = i3;
                        wceVar = wceVar2;
                        z7 = z4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: vp3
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
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i4 | 1);
                                int iI1 = p45.i0(i5);
                                jy9 jy9Var = this.b;
                                cpy cpyVar3 = cpyVar;
                                cpy cpyVar4 = cpyVar2;
                                Function0 function1 = function0;
                                o7l o7lVar4 = o7lVar2;
                                xp3 xp3Var4 = xp3Var2;
                                boolean z10 = z6;
                                boolean z11 = z7;
                                e9g e9gVar4 = e9gVar2;
                                x8g x8gVar4 = x8gVar2;
                                boolean z12 = i21;
                                int i27 = i22;
                                short s2 = i6;
                                jy9Var.t(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z10, z11, e9gVar4, x8gVar4, z12 ? 1 : 0, i27, (rk5) obj, iI0, iI1, s2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i7 |= 100663296;
                i18 = i7 | 805306368;
                i19 = i5 | 54;
                if ((i5 & 384) != 0) {
                    if (wceVar2.h(this)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i19 |= i23;
                }
                i20 = i19;
                if ((i18 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i18 & 1, z5)) {
                    if (i24 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i8 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i10 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    if (i12 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i14 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i16 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar;
                    }
                    mx8 mx8Var2 = zfx.a;
                    b29 b29Var2 = b29.d;
                    c29 c29Var2 = c29.d;
                    zp3 zp3Var2 = new zp3(b29Var2, c29Var2);
                    float f3 = bq3.a;
                    int i27 = i18 & 1022;
                    int i28 = i18 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var2, bq3.a(yx8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var2.d(wceVar2), wceVar2, 0), xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i27 | (i28 & 458752) | (i28 & 3670016) | ((i18 << 12) & 29360128) | ((i18 << 9) & 1879048192), ((i18 >> 21) & 1022) | 27648 | ((i20 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z6 = z8;
                    o7lVar2 = o7lVar3;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar2 = x8gVar3;
                    i21 = 1;
                    i22 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z6 = z2;
                    e9gVar2 = e9gVar;
                    x8gVar2 = x8gVar;
                    i21 = i2;
                    i22 = i3;
                    wceVar = wceVar2;
                    z7 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: vp3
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
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i4 | 1);
                            int iI1 = p45.i0(i5);
                            jy9 jy9Var = this.b;
                            cpy cpyVar3 = cpyVar;
                            cpy cpyVar4 = cpyVar2;
                            Function0 function1 = function0;
                            o7l o7lVar4 = o7lVar2;
                            xp3 xp3Var4 = xp3Var2;
                            boolean z10 = z6;
                            boolean z11 = z7;
                            e9g e9gVar4 = e9gVar2;
                            x8g x8gVar4 = x8gVar2;
                            boolean z12 = i21;
                            int i29 = i22;
                            short s2 = i6;
                            jy9Var.t(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z10, z11, e9gVar4, x8gVar4, z12 ? 1 : 0, i29, (rk5) obj, iI0, iI1, s2);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 196608;
            i12 = i6 & 64;
            if (i12 != 0) {
                i7 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.i(z4)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i7 |= i13;
                }
            }
            i14 = i6 & 128;
            i15 = 12582912;
            if (i14 == 0) {
                i7 |= i15;
            } else if ((i4 & 12582912) == 0) {
                if ((i4 & 16777216) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i7 |= i15;
            }
            i16 = i6 & 256;
            if (i16 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (wceVar2.h(x8gVar)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i7 |= i17;
                }
                i18 = i7 | 805306368;
                i19 = i5 | 54;
                if ((i5 & 384) != 0) {
                    if (wceVar2.h(this)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i19 |= i23;
                }
                i20 = i19;
                if ((i18 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i18 & 1, z5)) {
                    if (i24 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i8 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i10 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    if (i12 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i14 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i16 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar;
                    }
                    mx8 mx8Var3 = zfx.a;
                    b29 b29Var3 = b29.d;
                    c29 c29Var3 = c29.d;
                    zp3 zp3Var3 = new zp3(b29Var3, c29Var3);
                    float f4 = bq3.a;
                    int i29 = i18 & 1022;
                    int i210 = i18 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var3, bq3.a(yx8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var3.d(wceVar2), wceVar2, 0), xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i29 | (i210 & 458752) | (i210 & 3670016) | ((i18 << 12) & 29360128) | ((i18 << 9) & 1879048192), ((i18 >> 21) & 1022) | 27648 | ((i20 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z6 = z8;
                    o7lVar2 = o7lVar3;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar2 = x8gVar3;
                    i21 = 1;
                    i22 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z6 = z2;
                    e9gVar2 = e9gVar;
                    x8gVar2 = x8gVar;
                    i21 = i2;
                    i22 = i3;
                    wceVar = wceVar2;
                    z7 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: vp3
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
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i4 | 1);
                            int iI1 = p45.i0(i5);
                            jy9 jy9Var = this.b;
                            cpy cpyVar3 = cpyVar;
                            cpy cpyVar4 = cpyVar2;
                            Function0 function1 = function0;
                            o7l o7lVar4 = o7lVar2;
                            xp3 xp3Var4 = xp3Var2;
                            boolean z10 = z6;
                            boolean z11 = z7;
                            e9g e9gVar4 = e9gVar2;
                            x8g x8gVar4 = x8gVar2;
                            boolean z12 = i21;
                            int i211 = i22;
                            short s2 = i6;
                            jy9Var.t(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z10, z11, e9gVar4, x8gVar4, z12 ? 1 : 0, i211, (rk5) obj, iI0, iI1, s2);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 100663296;
            i18 = i7 | 805306368;
            i19 = i5 | 54;
            if ((i5 & 384) != 0) {
                if (wceVar2.h(this)) {
                    i23 = 256;
                } else {
                    i23 = 128;
                }
                i19 |= i23;
            }
            i20 = i19;
            if ((i18 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i18 & 1, z5)) {
                if (i24 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i8 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i10 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i12 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i14 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i16 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar;
                }
                mx8 mx8Var4 = zfx.a;
                b29 b29Var4 = b29.d;
                c29 c29Var4 = c29.d;
                zp3 zp3Var4 = new zp3(b29Var4, c29Var4);
                float f5 = bq3.a;
                int i211 = i18 & 1022;
                int i212 = i18 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var4, bq3.a(yx8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var4.d(wceVar2), wceVar2, 0), xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i211 | (i212 & 458752) | (i212 & 3670016) | ((i18 << 12) & 29360128) | ((i18 << 9) & 1879048192), ((i18 >> 21) & 1022) | 27648 | ((i20 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z6 = z8;
                o7lVar2 = o7lVar3;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar2 = x8gVar3;
                i21 = 1;
                i22 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z6 = z2;
                e9gVar2 = e9gVar;
                x8gVar2 = x8gVar;
                i21 = i2;
                i22 = i3;
                wceVar = wceVar2;
                z7 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: vp3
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
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i4 | 1);
                        int iI1 = p45.i0(i5);
                        jy9 jy9Var = this.b;
                        cpy cpyVar3 = cpyVar;
                        cpy cpyVar4 = cpyVar2;
                        Function0 function1 = function0;
                        o7l o7lVar4 = o7lVar2;
                        xp3 xp3Var4 = xp3Var2;
                        boolean z10 = z6;
                        boolean z11 = z7;
                        e9g e9gVar4 = e9gVar2;
                        x8g x8gVar4 = x8gVar2;
                        boolean z12 = i21;
                        int i213 = i22;
                        short s2 = i6;
                        jy9Var.t(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z10, z11, e9gVar4, x8gVar4, z12 ? 1 : 0, i213, (rk5) obj, iI0, iI1, s2);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 3072;
        o7lVar2 = o7lVar;
        i8 = i6 & 16;
        if (i8 != 0) {
            i7 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (xp3Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = xp3Var.ordinal();
            }
            if (wceVar2.f(iOrdinal)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i7 |= i9;
        }
        i10 = i6 & 32;
        if (i10 != 0) {
            if ((196608 & i4) == 0) {
                if (wceVar2.i(z2)) {
                    i11 = 131072;
                } else {
                    i11 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i11;
            }
            i12 = i6 & 64;
            if (i12 != 0) {
                i7 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.i(z4)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i7 |= i13;
                }
            }
            i14 = i6 & 128;
            i15 = 12582912;
            if (i14 == 0) {
                i7 |= i15;
            } else if ((i4 & 12582912) == 0) {
                if ((i4 & 16777216) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i7 |= i15;
            }
            i16 = i6 & 256;
            if (i16 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (wceVar2.h(x8gVar)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i7 |= i17;
                }
                i18 = i7 | 805306368;
                i19 = i5 | 54;
                if ((i5 & 384) != 0) {
                    if (wceVar2.h(this)) {
                        i23 = 256;
                    } else {
                        i23 = 128;
                    }
                    i19 |= i23;
                }
                i20 = i19;
                if ((i18 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i18 & 1, z5)) {
                    if (i24 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i8 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i10 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    if (i12 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i14 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i16 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar;
                    }
                    mx8 mx8Var5 = zfx.a;
                    b29 b29Var5 = b29.d;
                    c29 c29Var5 = c29.d;
                    zp3 zp3Var5 = new zp3(b29Var5, c29Var5);
                    float f6 = bq3.a;
                    int i213 = i18 & 1022;
                    int i214 = i18 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var5, bq3.a(yx8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var5.d(wceVar2), wceVar2, 0), xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i213 | (i214 & 458752) | (i214 & 3670016) | ((i18 << 12) & 29360128) | ((i18 << 9) & 1879048192), ((i18 >> 21) & 1022) | 27648 | ((i20 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z6 = z8;
                    o7lVar2 = o7lVar3;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar2 = x8gVar3;
                    i21 = 1;
                    i22 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z6 = z2;
                    e9gVar2 = e9gVar;
                    x8gVar2 = x8gVar;
                    i21 = i2;
                    i22 = i3;
                    wceVar = wceVar2;
                    z7 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: vp3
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
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i4 | 1);
                            int iI1 = p45.i0(i5);
                            jy9 jy9Var = this.b;
                            cpy cpyVar3 = cpyVar;
                            cpy cpyVar4 = cpyVar2;
                            Function0 function1 = function0;
                            o7l o7lVar4 = o7lVar2;
                            xp3 xp3Var4 = xp3Var2;
                            boolean z10 = z6;
                            boolean z11 = z7;
                            e9g e9gVar4 = e9gVar2;
                            x8g x8gVar4 = x8gVar2;
                            boolean z12 = i21;
                            int i215 = i22;
                            short s2 = i6;
                            jy9Var.t(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z10, z11, e9gVar4, x8gVar4, z12 ? 1 : 0, i215, (rk5) obj, iI0, iI1, s2);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 100663296;
            i18 = i7 | 805306368;
            i19 = i5 | 54;
            if ((i5 & 384) != 0) {
                if (wceVar2.h(this)) {
                    i23 = 256;
                } else {
                    i23 = 128;
                }
                i19 |= i23;
            }
            i20 = i19;
            if ((i18 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i18 & 1, z5)) {
                if (i24 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i8 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i10 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i12 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i14 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i16 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar;
                }
                mx8 mx8Var6 = zfx.a;
                b29 b29Var6 = b29.d;
                c29 c29Var6 = c29.d;
                zp3 zp3Var6 = new zp3(b29Var6, c29Var6);
                float f7 = bq3.a;
                int i215 = i18 & 1022;
                int i216 = i18 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var6, bq3.a(yx8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var6.d(wceVar2), wceVar2, 0), xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i215 | (i216 & 458752) | (i216 & 3670016) | ((i18 << 12) & 29360128) | ((i18 << 9) & 1879048192), ((i18 >> 21) & 1022) | 27648 | ((i20 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z6 = z8;
                o7lVar2 = o7lVar3;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar2 = x8gVar3;
                i21 = 1;
                i22 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z6 = z2;
                e9gVar2 = e9gVar;
                x8gVar2 = x8gVar;
                i21 = i2;
                i22 = i3;
                wceVar = wceVar2;
                z7 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: vp3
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
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i4 | 1);
                        int iI1 = p45.i0(i5);
                        jy9 jy9Var = this.b;
                        cpy cpyVar3 = cpyVar;
                        cpy cpyVar4 = cpyVar2;
                        Function0 function1 = function0;
                        o7l o7lVar4 = o7lVar2;
                        xp3 xp3Var4 = xp3Var2;
                        boolean z10 = z6;
                        boolean z11 = z7;
                        e9g e9gVar4 = e9gVar2;
                        x8g x8gVar4 = x8gVar2;
                        boolean z12 = i21;
                        int i217 = i22;
                        short s2 = i6;
                        jy9Var.t(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z10, z11, e9gVar4, x8gVar4, z12 ? 1 : 0, i217, (rk5) obj, iI0, iI1, s2);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 196608;
        i12 = i6 & 64;
        if (i12 != 0) {
            i7 |= 1572864;
            z4 = z3;
        } else {
            z4 = z3;
            if ((i4 & 1572864) == 0) {
                if (wceVar2.i(z4)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i7 |= i13;
            }
        }
        i14 = i6 & 128;
        i15 = 12582912;
        if (i14 == 0) {
            i7 |= i15;
        } else if ((i4 & 12582912) == 0) {
            if ((i4 & 16777216) == 0) {
                zJ = wceVar2.h(e9gVar);
            } else {
                zJ = wceVar2.j(e9gVar);
            }
            if (zJ) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i7 |= i15;
        }
        i16 = i6 & 256;
        if (i16 != 0) {
            if ((i4 & 100663296) == 0) {
                if (wceVar2.h(x8gVar)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i7 |= i17;
            }
            i18 = i7 | 805306368;
            i19 = i5 | 54;
            if ((i5 & 384) != 0) {
                if (wceVar2.h(this)) {
                    i23 = 256;
                } else {
                    i23 = 128;
                }
                i19 |= i23;
            }
            i20 = i19;
            if ((i18 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i18 & 1, z5)) {
                if (i24 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i8 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i10 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i12 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i14 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i16 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar;
                }
                mx8 mx8Var7 = zfx.a;
                b29 b29Var7 = b29.d;
                c29 c29Var7 = c29.d;
                zp3 zp3Var7 = new zp3(b29Var7, c29Var7);
                float f8 = bq3.a;
                int i217 = i18 & 1022;
                int i218 = i18 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var7, bq3.a(yx8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var7.d(wceVar2), wceVar2, 0), xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i217 | (i218 & 458752) | (i218 & 3670016) | ((i18 << 12) & 29360128) | ((i18 << 9) & 1879048192), ((i18 >> 21) & 1022) | 27648 | ((i20 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z6 = z8;
                o7lVar2 = o7lVar3;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar2 = x8gVar3;
                i21 = 1;
                i22 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z6 = z2;
                e9gVar2 = e9gVar;
                x8gVar2 = x8gVar;
                i21 = i2;
                i22 = i3;
                wceVar = wceVar2;
                z7 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: vp3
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
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i4 | 1);
                        int iI1 = p45.i0(i5);
                        jy9 jy9Var = this.b;
                        cpy cpyVar3 = cpyVar;
                        cpy cpyVar4 = cpyVar2;
                        Function0 function1 = function0;
                        o7l o7lVar4 = o7lVar2;
                        xp3 xp3Var4 = xp3Var2;
                        boolean z10 = z6;
                        boolean z11 = z7;
                        e9g e9gVar4 = e9gVar2;
                        x8g x8gVar4 = x8gVar2;
                        boolean z12 = i21;
                        int i219 = i22;
                        short s2 = i6;
                        jy9Var.t(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z10, z11, e9gVar4, x8gVar4, z12 ? 1 : 0, i219, (rk5) obj, iI0, iI1, s2);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 100663296;
        i18 = i7 | 805306368;
        i19 = i5 | 54;
        if ((i5 & 384) != 0) {
            if (wceVar2.h(this)) {
                i23 = 256;
            } else {
                i23 = 128;
            }
            i19 |= i23;
        }
        i20 = i19;
        if ((i18 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (wceVar2.t0(i18 & 1, z5)) {
            if (i24 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i8 != 0) {
                xp3Var3 = xp3.MEDIUM;
            } else {
                xp3Var3 = xp3Var;
            }
            if (i10 != 0) {
                z8 = true;
            } else {
                z8 = z2;
            }
            if (i12 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (i14 != 0) {
                e9gVar3 = c9g.b;
            } else {
                e9gVar3 = e9gVar;
            }
            if (i16 != 0) {
                x8gVar3 = null;
            } else {
                x8gVar3 = x8gVar;
            }
            mx8 mx8Var8 = zfx.a;
            b29 b29Var8 = b29.d;
            c29 c29Var8 = c29.d;
            zp3 zp3Var8 = new zp3(b29Var8, c29Var8);
            float f9 = bq3.a;
            int i219 = i18 & 1022;
            int i2110 = i18 << 3;
            wceVar = wceVar2;
            v(cpyVar, cpyVar2, function0, zp3Var8, bq3.a(yx8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var8.d(wceVar2), wceVar2, 0), xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i219 | (i2110 & 458752) | (i2110 & 3670016) | ((i18 << 12) & 29360128) | ((i18 << 9) & 1879048192), ((i18 >> 21) & 1022) | 27648 | ((i20 << 9) & 458752), 256);
            xp3Var2 = xp3Var3;
            z6 = z8;
            o7lVar2 = o7lVar3;
            z7 = z9;
            e9gVar2 = e9gVar3;
            x8gVar2 = x8gVar3;
            i21 = 1;
            i22 = Integer.MAX_VALUE;
        } else {
            wceVar2.w0();
            xp3Var2 = xp3Var;
            z6 = z2;
            e9gVar2 = e9gVar;
            x8gVar2 = x8gVar;
            i21 = i2;
            i22 = i3;
            wceVar = wceVar2;
            z7 = z4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: vp3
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
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i4 | 1);
                    int iI1 = p45.i0(i5);
                    jy9 jy9Var = this.b;
                    cpy cpyVar3 = cpyVar;
                    cpy cpyVar4 = cpyVar2;
                    Function0 function1 = function0;
                    o7l o7lVar4 = o7lVar2;
                    xp3 xp3Var4 = xp3Var2;
                    boolean z10 = z6;
                    boolean z11 = z7;
                    e9g e9gVar4 = e9gVar2;
                    x8g x8gVar4 = x8gVar2;
                    boolean z12 = i21;
                    int i2111 = i22;
                    short s2 = i6;
                    jy9Var.t(cpyVar3, cpyVar4, function1, o7lVar4, xp3Var4, z10, z11, e9gVar4, x8gVar4, z12 ? 1 : 0, i2111, (rk5) obj, iI0, iI1, s2);
                    return Unit.a;
                }
            };
        }
    }

    public String toString() {
        switch (this.b) {
            case 12:
                return "NeverEqualPolicy";
            case 18:
                return "SystemClock{}";
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return "Arrangement#Center";
            default:
                return super.toString();
        }
    }

    public void u(final rwv rwvVar, final o7l o7lVar, ufx ufxVar, final boolean z2, rk5 rk5Var, final int i2) {
        int i3;
        rwvVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-169578615);
        byte b = 4;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(rwvVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(this) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                mx8 mx8Var = zfx.a;
                ufxVar = wy8.d;
            } else {
                wceVar.w0();
            }
            int i4 = i3 & (-897);
            wceVar.x();
            boolean z3 = (i4 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new f3v(rwvVar, (byte) 5);
                wceVar.R0(objO0);
            }
            rj3.a(e78.p(ln1.Z(o7lVar, (Function1) objO0), new d0d(ufxVar, z2, b)), wceVar, 0);
        } else {
            wceVar.w0();
        }
        final ufx ufxVar2 = ufxVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: yhw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.u(rwvVar, o7lVar, ufxVar2, z2, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public void v(final cpy cpyVar, final cpy cpyVar2, final Function0 function0, final zp3 zp3Var, final pl8 pl8Var, final xp3 xp3Var, final boolean z2, final o7l o7lVar, sl8 sl8Var, boolean z3, e9g e9gVar, x8g x8gVar, int i2, int i3, rk5 rk5Var, final int i4, final int i5, final int i6) {
        int i7;
        Function0 function1;
        final sl8 sl8Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        wce wceVar;
        final boolean z4;
        final e9g e9gVar2;
        final x8g x8gVar2;
        final int i14;
        final int i15;
        String strC;
        String strC2;
        cpyVar.getClass();
        function0.getClass();
        zp3Var.getClass();
        xp3Var.getClass();
        o7lVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1752819880);
        if ((i4 & 6) == 0) {
            i7 = (wceVar2.h(cpyVar) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= wceVar2.h(cpyVar2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            function1 = function0;
            i7 |= wceVar2.j(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i4 & 3072) == 0) {
            i7 |= wceVar2.h(zp3Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= wceVar2.h(pl8Var) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i7 |= wceVar2.f(xp3Var.ordinal()) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i4) == 0) {
            i7 |= wceVar2.i(z2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i4) == 0) {
            i7 |= wceVar2.h(o7lVar) ? 8388608 : 4194304;
        }
        int i16 = i6 & 256;
        if (i16 != 0) {
            i7 |= 100663296;
            sl8Var2 = sl8Var;
        } else {
            sl8Var2 = sl8Var;
            if ((i4 & 100663296) == 0) {
                i7 |= wceVar2.h(sl8Var2) ? 67108864 : 33554432;
            }
        }
        int i17 = i6 & 512;
        if (i17 != 0) {
            i9 = i7 | 805306368;
        } else {
            if ((i4 & 805306368) == 0) {
                i8 = i7 | (wceVar2.i(z3) ? 536870912 : 268435456);
            } else {
                i8 = i7;
            }
            i9 = i8;
        }
        int i18 = i6 & 1024;
        if (i18 != 0) {
            i10 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i10 = i5 | ((i5 & 8) == 0 ? wceVar2.h(e9gVar) : wceVar2.j(e9gVar) ? 4 : 2);
        } else {
            i10 = i5;
        }
        int i19 = i6 & 2048;
        if (i19 != 0) {
            i10 |= 48;
        } else if ((i5 & 48) == 0) {
            i10 |= wceVar2.h(x8gVar) ? 32 : 16;
        }
        int i20 = i10;
        int i21 = i6 & 4096;
        if (i21 != 0) {
            i11 = i20 | 384;
        } else {
            int i22 = i20;
            if ((i5 & 384) == 0) {
                i22 |= wceVar2.f(i2) ? 256 : 128;
            }
            i11 = i22;
        }
        int i23 = i6 & 8192;
        if (i23 != 0) {
            i12 = i11 | 3072;
        } else {
            int i24 = i11;
            if ((i5 & 3072) == 0) {
                i12 = i24 | (wceVar2.f(i3) ? 2048 : 1024);
            } else {
                i12 = i24;
            }
        }
        if ((i6 & 16384) != 0) {
            i13 = i12 | 24576;
        } else {
            int i25 = i12;
            if ((i5 & 24576) == 0) {
                i13 = i25 | (wceVar2.i(false) ? 16384 : 8192);
            } else {
                i13 = i25;
            }
        }
        if (wceVar2.t0(i9 & 1, ((i9 & 306783379) == 306783378 && (i13 & 9363) == 9362) ? false : true)) {
            sl8 sl8Var3 = i16 != 0 ? null : sl8Var2;
            boolean z5 = i17 != 0 ? false : z3;
            final e9g e9gVar3 = i18 != 0 ? c9g.b : e9gVar;
            x8g x8gVar3 = i19 != 0 ? null : x8gVar;
            int i26 = i21 != 0 ? 1 : i2;
            int i27 = i23 != 0 ? Integer.MAX_VALUE : i3;
            boolean z6 = z2 && !z5;
            int i28 = i13;
            boolean zI = wceVar2.i(z6) | ((i9 & 896) == 256);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zI || objO0 == pk5Var) {
                objO0 = z6 ? function1 : new au1((byte) 19);
                wceVar2.R0(objO0);
            }
            Function0 function2 = (Function0) objO0;
            if (cpyVar2 == null) {
                wceVar2.F0(45936552);
                wceVar2.C();
                strC = null;
            } else {
                wceVar2.F0(832765817);
                strC = cpyVar2.c(wceVar2, (i9 >> 3) & 14);
                wceVar2.C();
            }
            final boolean z7 = z5;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO1);
            }
            final uhl uhlVar = (uhl) objO1;
            final int i29 = i26;
            boolean zI2 = ((i28 & 57344) == 16384) | wceVar2.i(((Boolean) uhlVar.getValue()).booleanValue());
            Object objO2 = wceVar2.o0();
            if (zI2 || objO2 == pk5Var) {
                wceVar2.R0(x8gVar3);
                objO2 = x8gVar3;
            }
            final x8g x8gVar4 = (x8g) objO2;
            final int i30 = i27;
            o7l o7lVarW = e78.w(phw.b(ut3.H0(phw.t(o7lVar, 96.0f, 0.0f, 2), 0.0f, xp3Var.m670getAccessibilityPaddingD9Ej5fM() / 2.0f, 1), 0.0f, xp3Var.m671getButtonVisualHeightD9Ej5fM(), 1));
            String strC3 = cpyVar.c(wceVar2, i9 & 14);
            if (cpyVar2 == null) {
                wceVar2.F0(46716264);
                wceVar2.C();
                strC2 = null;
            } else {
                wceVar2.F0(832790969);
                strC2 = cpyVar2.c(wceVar2, (i9 >> 3) & 14);
                wceVar2.C();
            }
            yp3 yp3Var = new yp3(strC3, strC2);
            byte b = 0;
            o7l o7lVarB = u2j.B(o7lVarW, yp3Var, wceVar2, 0);
            boolean zH = wceVar2.h(strC) | wceVar2.h(function2);
            Object objO3 = wceVar2.o0();
            if (zH || objO3 == pk5Var) {
                objO3 = new sp3(strC, function2, b);
                wceVar2.R0(objO3);
            }
            o7l o7lVarC = yhv.c(o7lVarB, false, (Function1) objO3);
            pup pupVarD = eo1.d(50);
            owt owtVar = pwt.a;
            owt owtVar2 = new owt(pupVarD, pupVarD, pupVarD, pupVarD);
            float fM672getPaddingHorizontalD9Ej5fM = xp3Var.m672getPaddingHorizontalD9Ej5fM();
            float fM673getPaddingVerticalD9Ej5fM = xp3Var.m673getPaddingVerticalD9Ej5fM();
            x8g x8gVar5 = x8gVar3;
            int i31 = i9 >> 12;
            wceVar = wceVar2;
            sl8 sl8Var4 = sl8Var3;
            al6.I(function2, o7lVarC, z2, sl8Var4, owtVar2, pl8Var, new cso(fM672getPaddingHorizontalD9Ej5fM, fM673getPaddingVerticalD9Ej5fM, fM672getPaddingHorizontalD9Ej5fM, fM673getPaddingVerticalD9Ej5fM), szr.K(-1214369096, wceVar2, new y3e() { // from class: tp3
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
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    vlf vlfVar = vlf.u;
                    ((jdu) obj).getClass();
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        l7l l7lVar = l7l.b;
                        boolean z8 = z7;
                        boolean z9 = z2;
                        zp3 zp3Var2 = zp3Var;
                        xp3 xp3Var2 = xp3Var;
                        if (z8 && z9) {
                            wceVar3.F0(-760152801);
                            hct.k.g(0, 0, wceVar3, phw.g(phw.r(l7lVar, 32.0f), isg.E(xp3Var2.getTextSize(), wceVar3, 0)), zp3Var2.a);
                            wceVar3.w(false);
                        } else {
                            wceVar3.F0(-759778786);
                            ufx ufxVar = z9 ? zp3Var2.a : zp3Var2.b;
                            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar3, 48);
                            int iHashCode = Long.hashCode(wceVar3.T);
                            q2q q2qVarP = wceVar3.p();
                            o7l o7lVarF = e78.F(wceVar3, l7lVar);
                            jk5.j0.getClass();
                            vuh vuhVar = ik5.b;
                            wceVar3.J0();
                            if (wceVar3.S) {
                                wceVar3.o(vuhVar);
                            } else {
                                wceVar3.U0();
                            }
                            h7z.f(wceVar3, iduVarA, ik5.g);
                            h7z.f(wceVar3, q2qVarP, ik5.f);
                            h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                            h7z.e(wceVar3, ik5.k);
                            h7z.f(wceVar3, o7lVarF, ik5.d);
                            x8g x8gVar6 = x8gVar4;
                            if (x8gVar6 == null) {
                                wceVar3.F0(-1344108411);
                                wceVar3.w(false);
                            } else {
                                wceVar3.F0(-1344108410);
                                ofj.p.a(x8gVar6, e9gVar3, null, l7lVar, m8g.Small, ufxVar, wceVar3, 28032, 0);
                                wceVar3.w(false);
                            }
                            tbi tbiVar = new tbi(0, qbi.b, 0);
                            wiy textSize = xp3Var2.getTextSize();
                            Boolean bool = Boolean.FALSE;
                            uhy uhyVar = new uhy(3);
                            Object objO4 = wceVar3.o0();
                            if (objO4 == qk5.a) {
                                objO4 = new vf(uhlVar, (byte) 12);
                                wceVar3.R0(objO4);
                            }
                            vlfVar.t(cpyVar, textSize, null, false, bool, tbiVar, uhyVar, ufxVar, null, (Function1) objO4, i29, i30, null, 0, wceVar3, 24576, 6, 25228);
                            wceVar3.w(true);
                            wceVar3.w(false);
                        }
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, (i31 & 57344) | (i31 & 896) | 805306368 | ((i9 << 9) & 29360128), 72);
            sl8Var2 = sl8Var4;
            x8gVar2 = x8gVar5;
            z4 = z7;
            e9gVar2 = e9gVar3;
            i14 = i29;
            i15 = i30;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            z4 = z3;
            e9gVar2 = e9gVar;
            x8gVar2 = x8gVar;
            i14 = i2;
            i15 = i3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: up3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i4 | 1);
                    int iI1 = p45.i0(i5);
                    this.b.v(cpyVar, cpyVar2, function0, zp3Var, pl8Var, xp3Var, z2, o7lVar, sl8Var2, z4, e9gVar2, x8gVar2, i14, i15, (rk5) obj, iI0, iI1, i6);
                    return Unit.a;
                }
            };
        }
    }

    public void w(final int i2, rk5 rk5Var, o7l o7lVar, final boolean z2) {
        int i3;
        final jy9 jy9Var;
        final o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(663091818);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48 | (wceVar.h(this) ? 256 : 128);
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            jy9Var = this;
            o7lVar2 = o7lVar;
            jy9Var.u(pwt.a, o7lVar2, null, true, wceVar, ((i4 << 3) & SyslogConstants.LOG_ALERT) | 3072 | ((i4 << 6) & 57344));
            z2 = true;
        } else {
            jy9Var = this;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: zhw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    this.b.w(iI0, (rk5) obj, o7lVar2, z2);
                    return Unit.a;
                }
            };
        }
    }

    public void x(float f2, wfx wfxVar, o7l o7lVar, hk9 hk9Var, rk5 rk5Var, int i2) {
        int i3;
        wfxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1644948185);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.e(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(wfxVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.f(hk9Var == null ? -1 : hk9Var.ordinal()) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            float fW = yg8.w(wceVar, R.dimen.space_4);
            rj3.a(e78.w(yg8.n(ut3.E0(o7lVar, new cso(fW, fW, fW, fW)).d((o7l) hk9Var.getModifier().invoke(new fp9(f2))), wfxVar.a(wceVar, (i3 >> 3) & 14).a, bb20.k)), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hi7(this, f2, wfxVar, o7lVar, hk9Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0140  */
    /* JADX WARN: Code duplicated, block: B:107:0x0145  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:110:0x014e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0152  */
    /* JADX WARN: Code duplicated, block: B:113:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x0159  */
    /* JADX WARN: Code duplicated, block: B:116:0x015c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0160  */
    /* JADX WARN: Code duplicated, block: B:119:0x0165  */
    /* JADX WARN: Code duplicated, block: B:121:0x0169  */
    /* JADX WARN: Code duplicated, block: B:122:0x016d  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:127:0x0205  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5 A[PHI: r17
  0x00c5: PHI (r17v15 int) = (r17v0 int), (r17v6 int), (r17v7 int) binds: [B:70:0x00c3, B:80:0x00e0, B:79:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0111  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x012a  */
    public void y(cpy cpyVar, cpy cpyVar2, Function0 function0, o7l o7lVar, xp3 xp3Var, boolean z2, boolean z3, e9g e9gVar, x8g x8gVar, int i2, int i3, rk5 rk5Var, int i4, int i5) {
        int i6;
        o7l o7lVar2;
        int i7;
        int iOrdinal;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4;
        int i12;
        int i13;
        int i14;
        boolean zJ;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z5;
        xp3 xp3Var2;
        boolean z6;
        e9g e9gVar2;
        x8g x8gVar2;
        int i20;
        int i21;
        wce wceVar;
        boolean z7;
        f6s f6sVarE;
        o7l o7lVar3;
        xp3 xp3Var3;
        boolean z8;
        boolean z9;
        e9g e9gVar3;
        x8g x8gVar3;
        cpyVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(807918472);
        if ((i4 & 6) == 0) {
            i6 = (wceVar2.h(cpyVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar2.h(cpyVar2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i22 = i5 & 8;
        if (i22 == 0) {
            if ((i4 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                i6 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (xp3Var == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = xp3Var.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i6 |= i8;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    if (wceVar2.i(z2)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    i6 |= 1572864;
                    z4 = z3;
                } else {
                    z4 = z3;
                    if ((i4 & 1572864) == 0) {
                        if (wceVar2.i(z4)) {
                            i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i12 = 524288;
                        }
                        i6 |= i12;
                    }
                }
                i13 = i5 & 128;
                i14 = 12582912;
                if (i13 == 0) {
                    i6 |= i14;
                } else if ((i4 & 12582912) == 0) {
                    if ((i4 & 16777216) == 0) {
                        zJ = wceVar2.h(e9gVar);
                    } else {
                        zJ = wceVar2.j(e9gVar);
                    }
                    if (zJ) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 256;
                if (i15 != 0) {
                    if ((i4 & 100663296) == 0) {
                        if (wceVar2.h(x8gVar)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i6 |= i16;
                    }
                    i17 = i6 | 805306368;
                    if (wceVar2.h(this)) {
                        i18 = 256;
                    } else {
                        i18 = 128;
                    }
                    i19 = 54 | i18;
                    if ((i17 & 306783379) == 306783378 || (i19 & 147) != 146) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar2.t0(i17 & 1, z5)) {
                        if (i22 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i7 != 0) {
                            xp3Var3 = xp3.MEDIUM;
                        } else {
                            xp3Var3 = xp3Var;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z2;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i13 != 0) {
                            e9gVar3 = c9g.b;
                        } else {
                            e9gVar3 = e9gVar;
                        }
                        if (i15 != 0) {
                            x8gVar3 = null;
                        } else {
                            x8gVar3 = x8gVar;
                        }
                        mx8 mx8Var = zfx.a;
                        l29 l29Var = l29.d;
                        c29 c29Var = c29.d;
                        zp3 zp3Var = new zp3(l29Var, c29Var);
                        float f2 = bq3.a;
                        pl8 pl8VarA = bq3.a(m09.d.d(wceVar2), l29Var.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        int i23 = i17 & 1022;
                        int i24 = i17 << 3;
                        wceVar = wceVar2;
                        v(cpyVar, cpyVar2, function0, zp3Var, pl8VarA, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i23 | (i24 & 458752) | (i24 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                        xp3Var2 = xp3Var3;
                        z6 = z8;
                        o7lVar2 = o7lVar3;
                        z7 = z9;
                        e9gVar2 = e9gVar3;
                        x8gVar2 = x8gVar3;
                        i20 = 1;
                        i21 = Integer.MAX_VALUE;
                    } else {
                        wceVar2.w0();
                        xp3Var2 = xp3Var;
                        z6 = z2;
                        e9gVar2 = e9gVar;
                        x8gVar2 = x8gVar;
                        i20 = i2;
                        i21 = i3;
                        wceVar = wceVar2;
                        z7 = z4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 1);
                    }
                }
                i6 |= 100663296;
                i17 = i6 | 805306368;
                if (wceVar2.h(this)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i19 = 54 | i18;
                if ((i17 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i17 & 1, z5)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i13 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i15 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar;
                    }
                    mx8 mx8Var2 = zfx.a;
                    l29 l29Var2 = l29.d;
                    c29 c29Var2 = c29.d;
                    zp3 zp3Var2 = new zp3(l29Var2, c29Var2);
                    float f3 = bq3.a;
                    pl8 pl8VarA2 = bq3.a(m09.d.d(wceVar2), l29Var2.d(wceVar2), ey8.d.d(wceVar2), c29Var2.d(wceVar2), wceVar2, 0);
                    int i25 = i17 & 1022;
                    int i26 = i17 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var2, pl8VarA2, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i25 | (i26 & 458752) | (i26 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z6 = z8;
                    o7lVar2 = o7lVar3;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar2 = x8gVar3;
                    i20 = 1;
                    i21 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z6 = z2;
                    e9gVar2 = e9gVar;
                    x8gVar2 = x8gVar;
                    i20 = i2;
                    i21 = i3;
                    wceVar = wceVar2;
                    z7 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 1);
                }
            }
            i6 |= 196608;
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.i(z4)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
            }
            i13 = i5 & 128;
            i14 = 12582912;
            if (i13 == 0) {
                i6 |= i14;
            } else if ((i4 & 12582912) == 0) {
                if ((i4 & 16777216) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i6 |= i14;
            }
            i15 = i5 & 256;
            if (i15 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (wceVar2.h(x8gVar)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i6 |= i16;
                }
                i17 = i6 | 805306368;
                if (wceVar2.h(this)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i19 = 54 | i18;
                if ((i17 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i17 & 1, z5)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i13 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i15 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar;
                    }
                    mx8 mx8Var3 = zfx.a;
                    l29 l29Var3 = l29.d;
                    c29 c29Var3 = c29.d;
                    zp3 zp3Var3 = new zp3(l29Var3, c29Var3);
                    float f4 = bq3.a;
                    pl8 pl8VarA3 = bq3.a(m09.d.d(wceVar2), l29Var3.d(wceVar2), ey8.d.d(wceVar2), c29Var3.d(wceVar2), wceVar2, 0);
                    int i27 = i17 & 1022;
                    int i28 = i17 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var3, pl8VarA3, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i27 | (i28 & 458752) | (i28 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z6 = z8;
                    o7lVar2 = o7lVar3;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar2 = x8gVar3;
                    i20 = 1;
                    i21 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z6 = z2;
                    e9gVar2 = e9gVar;
                    x8gVar2 = x8gVar;
                    i20 = i2;
                    i21 = i3;
                    wceVar = wceVar2;
                    z7 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 1);
                }
            }
            i6 |= 100663296;
            i17 = i6 | 805306368;
            if (wceVar2.h(this)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i19 = 54 | i18;
            if ((i17 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i17 & 1, z5)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i13 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i15 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar;
                }
                mx8 mx8Var4 = zfx.a;
                l29 l29Var4 = l29.d;
                c29 c29Var4 = c29.d;
                zp3 zp3Var4 = new zp3(l29Var4, c29Var4);
                float f5 = bq3.a;
                pl8 pl8VarA4 = bq3.a(m09.d.d(wceVar2), l29Var4.d(wceVar2), ey8.d.d(wceVar2), c29Var4.d(wceVar2), wceVar2, 0);
                int i29 = i17 & 1022;
                int i210 = i17 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var4, pl8VarA4, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i29 | (i210 & 458752) | (i210 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z6 = z8;
                o7lVar2 = o7lVar3;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar2 = x8gVar3;
                i20 = 1;
                i21 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z6 = z2;
                e9gVar2 = e9gVar;
                x8gVar2 = x8gVar;
                i20 = i2;
                i21 = i3;
                wceVar = wceVar2;
                z7 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 1);
            }
        }
        i6 |= 3072;
        o7lVar2 = o7lVar;
        i7 = i5 & 16;
        if (i7 != 0) {
            i6 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (xp3Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = xp3Var.ordinal();
            }
            if (wceVar2.f(iOrdinal)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i6 |= i8;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            if ((196608 & i4) == 0) {
                if (wceVar2.i(z2)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i6 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i4 & 1572864) == 0) {
                    if (wceVar2.i(z4)) {
                        i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
            }
            i13 = i5 & 128;
            i14 = 12582912;
            if (i13 == 0) {
                i6 |= i14;
            } else if ((i4 & 12582912) == 0) {
                if ((i4 & 16777216) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i6 |= i14;
            }
            i15 = i5 & 256;
            if (i15 != 0) {
                if ((i4 & 100663296) == 0) {
                    if (wceVar2.h(x8gVar)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i6 |= i16;
                }
                i17 = i6 | 805306368;
                if (wceVar2.h(this)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i19 = 54 | i18;
                if ((i17 & 306783379) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (wceVar2.t0(i17 & 1, z5)) {
                    if (i22 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i7 != 0) {
                        xp3Var3 = xp3.MEDIUM;
                    } else {
                        xp3Var3 = xp3Var;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i13 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i15 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar;
                    }
                    mx8 mx8Var5 = zfx.a;
                    l29 l29Var5 = l29.d;
                    c29 c29Var5 = c29.d;
                    zp3 zp3Var5 = new zp3(l29Var5, c29Var5);
                    float f6 = bq3.a;
                    pl8 pl8VarA5 = bq3.a(m09.d.d(wceVar2), l29Var5.d(wceVar2), ey8.d.d(wceVar2), c29Var5.d(wceVar2), wceVar2, 0);
                    int i211 = i17 & 1022;
                    int i212 = i17 << 3;
                    wceVar = wceVar2;
                    v(cpyVar, cpyVar2, function0, zp3Var5, pl8VarA5, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i211 | (i212 & 458752) | (i212 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                    xp3Var2 = xp3Var3;
                    z6 = z8;
                    o7lVar2 = o7lVar3;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar2 = x8gVar3;
                    i20 = 1;
                    i21 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    z6 = z2;
                    e9gVar2 = e9gVar;
                    x8gVar2 = x8gVar;
                    i20 = i2;
                    i21 = i3;
                    wceVar = wceVar2;
                    z7 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 1);
                }
            }
            i6 |= 100663296;
            i17 = i6 | 805306368;
            if (wceVar2.h(this)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i19 = 54 | i18;
            if ((i17 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i17 & 1, z5)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i13 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i15 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar;
                }
                mx8 mx8Var6 = zfx.a;
                l29 l29Var6 = l29.d;
                c29 c29Var6 = c29.d;
                zp3 zp3Var6 = new zp3(l29Var6, c29Var6);
                float f7 = bq3.a;
                pl8 pl8VarA6 = bq3.a(m09.d.d(wceVar2), l29Var6.d(wceVar2), ey8.d.d(wceVar2), c29Var6.d(wceVar2), wceVar2, 0);
                int i213 = i17 & 1022;
                int i214 = i17 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var6, pl8VarA6, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i213 | (i214 & 458752) | (i214 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z6 = z8;
                o7lVar2 = o7lVar3;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar2 = x8gVar3;
                i20 = 1;
                i21 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z6 = z2;
                e9gVar2 = e9gVar;
                x8gVar2 = x8gVar;
                i20 = i2;
                i21 = i3;
                wceVar = wceVar2;
                z7 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 1);
            }
        }
        i6 |= 196608;
        i11 = i5 & 64;
        if (i11 != 0) {
            i6 |= 1572864;
            z4 = z3;
        } else {
            z4 = z3;
            if ((i4 & 1572864) == 0) {
                if (wceVar2.i(z4)) {
                    i12 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
        }
        i13 = i5 & 128;
        i14 = 12582912;
        if (i13 == 0) {
            i6 |= i14;
        } else if ((i4 & 12582912) == 0) {
            if ((i4 & 16777216) == 0) {
                zJ = wceVar2.h(e9gVar);
            } else {
                zJ = wceVar2.j(e9gVar);
            }
            if (zJ) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i6 |= i14;
        }
        i15 = i5 & 256;
        if (i15 != 0) {
            if ((i4 & 100663296) == 0) {
                if (wceVar2.h(x8gVar)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i6 |= i16;
            }
            i17 = i6 | 805306368;
            if (wceVar2.h(this)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i19 = 54 | i18;
            if ((i17 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i17 & 1, z5)) {
                if (i22 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i7 != 0) {
                    xp3Var3 = xp3.MEDIUM;
                } else {
                    xp3Var3 = xp3Var;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i13 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i15 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar;
                }
                mx8 mx8Var7 = zfx.a;
                l29 l29Var7 = l29.d;
                c29 c29Var7 = c29.d;
                zp3 zp3Var7 = new zp3(l29Var7, c29Var7);
                float f8 = bq3.a;
                pl8 pl8VarA7 = bq3.a(m09.d.d(wceVar2), l29Var7.d(wceVar2), ey8.d.d(wceVar2), c29Var7.d(wceVar2), wceVar2, 0);
                int i215 = i17 & 1022;
                int i216 = i17 << 3;
                wceVar = wceVar2;
                v(cpyVar, cpyVar2, function0, zp3Var7, pl8VarA7, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i215 | (i216 & 458752) | (i216 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
                xp3Var2 = xp3Var3;
                z6 = z8;
                o7lVar2 = o7lVar3;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar2 = x8gVar3;
                i20 = 1;
                i21 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                z6 = z2;
                e9gVar2 = e9gVar;
                x8gVar2 = x8gVar;
                i20 = i2;
                i21 = i3;
                wceVar = wceVar2;
                z7 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 1);
            }
        }
        i6 |= 100663296;
        i17 = i6 | 805306368;
        if (wceVar2.h(this)) {
            i18 = 256;
        } else {
            i18 = 128;
        }
        i19 = 54 | i18;
        if ((i17 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (wceVar2.t0(i17 & 1, z5)) {
            if (i22 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i7 != 0) {
                xp3Var3 = xp3.MEDIUM;
            } else {
                xp3Var3 = xp3Var;
            }
            if (i9 != 0) {
                z8 = true;
            } else {
                z8 = z2;
            }
            if (i11 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (i13 != 0) {
                e9gVar3 = c9g.b;
            } else {
                e9gVar3 = e9gVar;
            }
            if (i15 != 0) {
                x8gVar3 = null;
            } else {
                x8gVar3 = x8gVar;
            }
            mx8 mx8Var8 = zfx.a;
            l29 l29Var8 = l29.d;
            c29 c29Var8 = c29.d;
            zp3 zp3Var8 = new zp3(l29Var8, c29Var8);
            float f9 = bq3.a;
            pl8 pl8VarA8 = bq3.a(m09.d.d(wceVar2), l29Var8.d(wceVar2), ey8.d.d(wceVar2), c29Var8.d(wceVar2), wceVar2, 0);
            int i217 = i17 & 1022;
            int i218 = i17 << 3;
            wceVar = wceVar2;
            v(cpyVar, cpyVar2, function0, zp3Var8, pl8VarA8, xp3Var3, z8, o7lVar3, null, z9, e9gVar3, x8gVar3, 1, Integer.MAX_VALUE, wceVar, i217 | (i218 & 458752) | (i218 & 3670016) | ((i17 << 12) & 29360128) | ((i17 << 9) & 1879048192), ((i17 >> 21) & 1022) | 27648 | ((i19 << 9) & 458752), 256);
            xp3Var2 = xp3Var3;
            z6 = z8;
            o7lVar2 = o7lVar3;
            z7 = z9;
            e9gVar2 = e9gVar3;
            x8gVar2 = x8gVar3;
            i20 = 1;
            i21 = Integer.MAX_VALUE;
        } else {
            wceVar2.w0();
            xp3Var2 = xp3Var;
            z6 = z2;
            e9gVar2 = e9gVar;
            x8gVar2 = x8gVar;
            i20 = i2;
            i21 = i3;
            wceVar = wceVar2;
            z7 = z4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qp3(this, cpyVar, cpyVar2, function0, o7lVar2, xp3Var2, z6, z7, e9gVar2, x8gVar2, i20, i21, i4, i5, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x0160  */
    /* JADX WARN: Code duplicated, block: B:83:0x0176  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public void z(bpy bpyVar, cpy cpyVar, Function0 function0, o7l o7lVar, xp3 xp3Var, boolean z2, boolean z3, e9g e9gVar, int i2, int i3, rk5 rk5Var, int i4, int i5) {
        int i6;
        o7l o7lVar2;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        boolean z5;
        int i11;
        int i12;
        int i13;
        boolean z6;
        xp3 xp3Var2;
        int i14;
        int i15;
        boolean z7;
        o7l o7lVar3;
        wce wceVar;
        boolean z8;
        e9g e9gVar2;
        f6s f6sVarE;
        o7l o7lVar4;
        boolean z9;
        boolean z10;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2037155273);
        if ((i4 & 6) == 0) {
            i6 = (wceVar2.h(bpyVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= wceVar2.h(cpyVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i16 = i5 & 8;
        if (i16 == 0) {
            if ((i4 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i7 = i6 | 24576;
            i8 = i5 & 32;
            if (i8 != 0) {
                if ((196608 & i4) == 0) {
                    z4 = z2;
                    if (wceVar2.i(z4)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i9;
                }
                i10 = i5 & 64;
                if (i10 != 0) {
                    if ((1572864 & i4) == 0) {
                        z5 = z3;
                        if (wceVar2.i(z5)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i7 |= i11;
                    }
                    i12 = 918552576 | i7;
                    i13 = (wceVar2.h(this) ? 256 : 128) | 54;
                    if ((306783379 & i12) == 306783378 || (i13 & 147) != 146) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (wceVar2.t0(i12 & 1, z6)) {
                        if (i16 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        xp3 xp3Var3 = xp3.MEDIUM;
                        if (i8 != 0) {
                            z9 = true;
                        } else {
                            z9 = z4;
                        }
                        if (i10 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        mx8 mx8Var = zfx.a;
                        d29 d29Var = d29.d;
                        c29 c29Var = c29.d;
                        zp3 zp3Var = new zp3(d29Var, c29Var);
                        float f2 = bq3.a;
                        pl8 pl8VarA = bq3.a(d19.d.d(wceVar2), d29Var.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        int i17 = i12 << 3;
                        e9g e9gVar3 = c9g.b;
                        wceVar = wceVar2;
                        v(bpyVar, cpyVar, function0, zp3Var, pl8VarA, xp3Var3, z9, o7lVar4, null, z10, e9gVar3, null, 1, Integer.MAX_VALUE, wceVar, (i12 & 1022) | (i17 & 458752) | (i17 & 3670016) | ((i12 << 12) & 29360128) | ((i12 << 9) & 1879048192), ((i12 >> 21) & 1022) | 27648 | ((i13 << 9) & 458752), 256);
                        xp3Var2 = xp3Var3;
                        z7 = z9;
                        o7lVar3 = o7lVar4;
                        z8 = z10;
                        e9gVar2 = e9gVar3;
                        i14 = 1;
                        i15 = Integer.MAX_VALUE;
                    } else {
                        wceVar2.w0();
                        xp3Var2 = xp3Var;
                        i14 = i2;
                        i15 = i3;
                        z7 = z4;
                        o7lVar3 = o7lVar2;
                        wceVar = wceVar2;
                        z8 = z5;
                        e9gVar2 = e9gVar;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new rp3(this, bpyVar, cpyVar, function0, o7lVar3, xp3Var2, z7, z8, e9gVar2, i14, i15, i4, i5);
                    }
                }
                i7 |= 1572864;
                z5 = z3;
                i12 = 918552576 | i7;
                i13 = (wceVar2.h(this) ? 256 : 128) | 54;
                if ((306783379 & i12) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (wceVar2.t0(i12 & 1, z6)) {
                    if (i16 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    xp3 xp3Var4 = xp3.MEDIUM;
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    mx8 mx8Var2 = zfx.a;
                    d29 d29Var2 = d29.d;
                    c29 c29Var2 = c29.d;
                    zp3 zp3Var2 = new zp3(d29Var2, c29Var2);
                    float f3 = bq3.a;
                    pl8 pl8VarA2 = bq3.a(d19.d.d(wceVar2), d29Var2.d(wceVar2), ey8.d.d(wceVar2), c29Var2.d(wceVar2), wceVar2, 0);
                    int i18 = i12 << 3;
                    e9g e9gVar4 = c9g.b;
                    wceVar = wceVar2;
                    v(bpyVar, cpyVar, function0, zp3Var2, pl8VarA2, xp3Var4, z9, o7lVar4, null, z10, e9gVar4, null, 1, Integer.MAX_VALUE, wceVar, (i12 & 1022) | (i18 & 458752) | (i18 & 3670016) | ((i12 << 12) & 29360128) | ((i12 << 9) & 1879048192), ((i12 >> 21) & 1022) | 27648 | ((i13 << 9) & 458752), 256);
                    xp3Var2 = xp3Var4;
                    z7 = z9;
                    o7lVar3 = o7lVar4;
                    z8 = z10;
                    e9gVar2 = e9gVar4;
                    i14 = 1;
                    i15 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    i14 = i2;
                    i15 = i3;
                    z7 = z4;
                    o7lVar3 = o7lVar2;
                    wceVar = wceVar2;
                    z8 = z5;
                    e9gVar2 = e9gVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new rp3(this, bpyVar, cpyVar, function0, o7lVar3, xp3Var2, z7, z8, e9gVar2, i14, i15, i4, i5);
                }
            }
            i7 = 221184 | i6;
            z4 = z2;
            i10 = i5 & 64;
            if (i10 != 0) {
                if ((1572864 & i4) == 0) {
                    z5 = z3;
                    if (wceVar2.i(z5)) {
                        i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i11 = 524288;
                    }
                    i7 |= i11;
                }
                i12 = 918552576 | i7;
                i13 = (wceVar2.h(this) ? 256 : 128) | 54;
                if ((306783379 & i12) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (wceVar2.t0(i12 & 1, z6)) {
                    if (i16 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    xp3 xp3Var5 = xp3.MEDIUM;
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    mx8 mx8Var3 = zfx.a;
                    d29 d29Var3 = d29.d;
                    c29 c29Var3 = c29.d;
                    zp3 zp3Var3 = new zp3(d29Var3, c29Var3);
                    float f4 = bq3.a;
                    pl8 pl8VarA3 = bq3.a(d19.d.d(wceVar2), d29Var3.d(wceVar2), ey8.d.d(wceVar2), c29Var3.d(wceVar2), wceVar2, 0);
                    int i19 = i12 << 3;
                    e9g e9gVar5 = c9g.b;
                    wceVar = wceVar2;
                    v(bpyVar, cpyVar, function0, zp3Var3, pl8VarA3, xp3Var5, z9, o7lVar4, null, z10, e9gVar5, null, 1, Integer.MAX_VALUE, wceVar, (i12 & 1022) | (i19 & 458752) | (i19 & 3670016) | ((i12 << 12) & 29360128) | ((i12 << 9) & 1879048192), ((i12 >> 21) & 1022) | 27648 | ((i13 << 9) & 458752), 256);
                    xp3Var2 = xp3Var5;
                    z7 = z9;
                    o7lVar3 = o7lVar4;
                    z8 = z10;
                    e9gVar2 = e9gVar5;
                    i14 = 1;
                    i15 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    i14 = i2;
                    i15 = i3;
                    z7 = z4;
                    o7lVar3 = o7lVar2;
                    wceVar = wceVar2;
                    z8 = z5;
                    e9gVar2 = e9gVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new rp3(this, bpyVar, cpyVar, function0, o7lVar3, xp3Var2, z7, z8, e9gVar2, i14, i15, i4, i5);
                }
            }
            i7 |= 1572864;
            z5 = z3;
            i12 = 918552576 | i7;
            i13 = (wceVar2.h(this) ? 256 : 128) | 54;
            if ((306783379 & i12) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (wceVar2.t0(i12 & 1, z6)) {
                if (i16 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                xp3 xp3Var6 = xp3.MEDIUM;
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    z10 = false;
                } else {
                    z10 = z5;
                }
                mx8 mx8Var4 = zfx.a;
                d29 d29Var4 = d29.d;
                c29 c29Var4 = c29.d;
                zp3 zp3Var4 = new zp3(d29Var4, c29Var4);
                float f5 = bq3.a;
                pl8 pl8VarA4 = bq3.a(d19.d.d(wceVar2), d29Var4.d(wceVar2), ey8.d.d(wceVar2), c29Var4.d(wceVar2), wceVar2, 0);
                int i110 = i12 << 3;
                e9g e9gVar6 = c9g.b;
                wceVar = wceVar2;
                v(bpyVar, cpyVar, function0, zp3Var4, pl8VarA4, xp3Var6, z9, o7lVar4, null, z10, e9gVar6, null, 1, Integer.MAX_VALUE, wceVar, (i12 & 1022) | (i110 & 458752) | (i110 & 3670016) | ((i12 << 12) & 29360128) | ((i12 << 9) & 1879048192), ((i12 >> 21) & 1022) | 27648 | ((i13 << 9) & 458752), 256);
                xp3Var2 = xp3Var6;
                z7 = z9;
                o7lVar3 = o7lVar4;
                z8 = z10;
                e9gVar2 = e9gVar6;
                i14 = 1;
                i15 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                i14 = i2;
                i15 = i3;
                z7 = z4;
                o7lVar3 = o7lVar2;
                wceVar = wceVar2;
                z8 = z5;
                e9gVar2 = e9gVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new rp3(this, bpyVar, cpyVar, function0, o7lVar3, xp3Var2, z7, z8, e9gVar2, i14, i15, i4, i5);
            }
        }
        i6 |= 3072;
        o7lVar2 = o7lVar;
        i7 = i6 | 24576;
        i8 = i5 & 32;
        if (i8 != 0) {
            if ((196608 & i4) == 0) {
                z4 = z2;
                if (wceVar2.i(z4)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i9;
            }
            i10 = i5 & 64;
            if (i10 != 0) {
                if ((1572864 & i4) == 0) {
                    z5 = z3;
                    if (wceVar2.i(z5)) {
                        i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i11 = 524288;
                    }
                    i7 |= i11;
                }
                i12 = 918552576 | i7;
                i13 = (wceVar2.h(this) ? 256 : 128) | 54;
                if ((306783379 & i12) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (wceVar2.t0(i12 & 1, z6)) {
                    if (i16 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    xp3 xp3Var7 = xp3.MEDIUM;
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    mx8 mx8Var5 = zfx.a;
                    d29 d29Var5 = d29.d;
                    c29 c29Var5 = c29.d;
                    zp3 zp3Var5 = new zp3(d29Var5, c29Var5);
                    float f6 = bq3.a;
                    pl8 pl8VarA5 = bq3.a(d19.d.d(wceVar2), d29Var5.d(wceVar2), ey8.d.d(wceVar2), c29Var5.d(wceVar2), wceVar2, 0);
                    int i111 = i12 << 3;
                    e9g e9gVar7 = c9g.b;
                    wceVar = wceVar2;
                    v(bpyVar, cpyVar, function0, zp3Var5, pl8VarA5, xp3Var7, z9, o7lVar4, null, z10, e9gVar7, null, 1, Integer.MAX_VALUE, wceVar, (i12 & 1022) | (i111 & 458752) | (i111 & 3670016) | ((i12 << 12) & 29360128) | ((i12 << 9) & 1879048192), ((i12 >> 21) & 1022) | 27648 | ((i13 << 9) & 458752), 256);
                    xp3Var2 = xp3Var7;
                    z7 = z9;
                    o7lVar3 = o7lVar4;
                    z8 = z10;
                    e9gVar2 = e9gVar7;
                    i14 = 1;
                    i15 = Integer.MAX_VALUE;
                } else {
                    wceVar2.w0();
                    xp3Var2 = xp3Var;
                    i14 = i2;
                    i15 = i3;
                    z7 = z4;
                    o7lVar3 = o7lVar2;
                    wceVar = wceVar2;
                    z8 = z5;
                    e9gVar2 = e9gVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new rp3(this, bpyVar, cpyVar, function0, o7lVar3, xp3Var2, z7, z8, e9gVar2, i14, i15, i4, i5);
                }
            }
            i7 |= 1572864;
            z5 = z3;
            i12 = 918552576 | i7;
            i13 = (wceVar2.h(this) ? 256 : 128) | 54;
            if ((306783379 & i12) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (wceVar2.t0(i12 & 1, z6)) {
                if (i16 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                xp3 xp3Var8 = xp3.MEDIUM;
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    z10 = false;
                } else {
                    z10 = z5;
                }
                mx8 mx8Var6 = zfx.a;
                d29 d29Var6 = d29.d;
                c29 c29Var6 = c29.d;
                zp3 zp3Var6 = new zp3(d29Var6, c29Var6);
                float f7 = bq3.a;
                pl8 pl8VarA6 = bq3.a(d19.d.d(wceVar2), d29Var6.d(wceVar2), ey8.d.d(wceVar2), c29Var6.d(wceVar2), wceVar2, 0);
                int i112 = i12 << 3;
                e9g e9gVar8 = c9g.b;
                wceVar = wceVar2;
                v(bpyVar, cpyVar, function0, zp3Var6, pl8VarA6, xp3Var8, z9, o7lVar4, null, z10, e9gVar8, null, 1, Integer.MAX_VALUE, wceVar, (i12 & 1022) | (i112 & 458752) | (i112 & 3670016) | ((i12 << 12) & 29360128) | ((i12 << 9) & 1879048192), ((i12 >> 21) & 1022) | 27648 | ((i13 << 9) & 458752), 256);
                xp3Var2 = xp3Var8;
                z7 = z9;
                o7lVar3 = o7lVar4;
                z8 = z10;
                e9gVar2 = e9gVar8;
                i14 = 1;
                i15 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                i14 = i2;
                i15 = i3;
                z7 = z4;
                o7lVar3 = o7lVar2;
                wceVar = wceVar2;
                z8 = z5;
                e9gVar2 = e9gVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new rp3(this, bpyVar, cpyVar, function0, o7lVar3, xp3Var2, z7, z8, e9gVar2, i14, i15, i4, i5);
            }
        }
        i7 = 221184 | i6;
        z4 = z2;
        i10 = i5 & 64;
        if (i10 != 0) {
            if ((1572864 & i4) == 0) {
                z5 = z3;
                if (wceVar2.i(z5)) {
                    i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i11 = 524288;
                }
                i7 |= i11;
            }
            i12 = 918552576 | i7;
            i13 = (wceVar2.h(this) ? 256 : 128) | 54;
            if ((306783379 & i12) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (wceVar2.t0(i12 & 1, z6)) {
                if (i16 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                xp3 xp3Var9 = xp3.MEDIUM;
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    z10 = false;
                } else {
                    z10 = z5;
                }
                mx8 mx8Var7 = zfx.a;
                d29 d29Var7 = d29.d;
                c29 c29Var7 = c29.d;
                zp3 zp3Var7 = new zp3(d29Var7, c29Var7);
                float f8 = bq3.a;
                pl8 pl8VarA7 = bq3.a(d19.d.d(wceVar2), d29Var7.d(wceVar2), ey8.d.d(wceVar2), c29Var7.d(wceVar2), wceVar2, 0);
                int i113 = i12 << 3;
                e9g e9gVar9 = c9g.b;
                wceVar = wceVar2;
                v(bpyVar, cpyVar, function0, zp3Var7, pl8VarA7, xp3Var9, z9, o7lVar4, null, z10, e9gVar9, null, 1, Integer.MAX_VALUE, wceVar, (i12 & 1022) | (i113 & 458752) | (i113 & 3670016) | ((i12 << 12) & 29360128) | ((i12 << 9) & 1879048192), ((i12 >> 21) & 1022) | 27648 | ((i13 << 9) & 458752), 256);
                xp3Var2 = xp3Var9;
                z7 = z9;
                o7lVar3 = o7lVar4;
                z8 = z10;
                e9gVar2 = e9gVar9;
                i14 = 1;
                i15 = Integer.MAX_VALUE;
            } else {
                wceVar2.w0();
                xp3Var2 = xp3Var;
                i14 = i2;
                i15 = i3;
                z7 = z4;
                o7lVar3 = o7lVar2;
                wceVar = wceVar2;
                z8 = z5;
                e9gVar2 = e9gVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new rp3(this, bpyVar, cpyVar, function0, o7lVar3, xp3Var2, z7, z8, e9gVar2, i14, i15, i4, i5);
            }
        }
        i7 |= 1572864;
        z5 = z3;
        i12 = 918552576 | i7;
        i13 = (wceVar2.h(this) ? 256 : 128) | 54;
        if ((306783379 & i12) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (wceVar2.t0(i12 & 1, z6)) {
            if (i16 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            xp3 xp3Var10 = xp3.MEDIUM;
            if (i8 != 0) {
                z9 = true;
            } else {
                z9 = z4;
            }
            if (i10 != 0) {
                z10 = false;
            } else {
                z10 = z5;
            }
            mx8 mx8Var8 = zfx.a;
            d29 d29Var8 = d29.d;
            c29 c29Var8 = c29.d;
            zp3 zp3Var8 = new zp3(d29Var8, c29Var8);
            float f9 = bq3.a;
            pl8 pl8VarA8 = bq3.a(d19.d.d(wceVar2), d29Var8.d(wceVar2), ey8.d.d(wceVar2), c29Var8.d(wceVar2), wceVar2, 0);
            int i114 = i12 << 3;
            e9g e9gVar10 = c9g.b;
            wceVar = wceVar2;
            v(bpyVar, cpyVar, function0, zp3Var8, pl8VarA8, xp3Var10, z9, o7lVar4, null, z10, e9gVar10, null, 1, Integer.MAX_VALUE, wceVar, (i12 & 1022) | (i114 & 458752) | (i114 & 3670016) | ((i12 << 12) & 29360128) | ((i12 << 9) & 1879048192), ((i12 >> 21) & 1022) | 27648 | ((i13 << 9) & 458752), 256);
            xp3Var2 = xp3Var10;
            z7 = z9;
            o7lVar3 = o7lVar4;
            z8 = z10;
            e9gVar2 = e9gVar10;
            i14 = 1;
            i15 = Integer.MAX_VALUE;
        } else {
            wceVar2.w0();
            xp3Var2 = xp3Var;
            i14 = i2;
            i15 = i3;
            z7 = z4;
            o7lVar3 = o7lVar2;
            wceVar = wceVar2;
            z8 = z5;
            e9gVar2 = e9gVar;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rp3(this, bpyVar, cpyVar, function0, o7lVar3, xp3Var2, z7, z8, e9gVar2, i14, i15, i4, i5);
        }
    }
}
