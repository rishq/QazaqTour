package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c4z {
    public static final bx9 a = new bx9(new e3z((byte) 1), (byte) 1);

    public static final void a(final i5z i5zVar, final Function1 function1, final Function1 function2, final Function1 function3, final Function0 function0, final o7l o7lVar, final float f, final float f2, rk5 rk5Var, final int i) {
        wce wceVar;
        f6s f6sVarE;
        Function2 function4;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(255100692);
        int i2 = wceVar2.S ? -wceVar2.I.v : wceVar2.G.i;
        int i3 = i | (wceVar2.h(i5zVar) ? 4 : 2) | (wceVar2.j(function3) ? 2048 : 1024) | (wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.e(f) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.e(f2) ? 8388608 : 4194304);
        if (wceVar2.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(new z1o(0L), vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new kbx(uhlVar, (byte) 6);
                wceVar2.R0(objO1);
            }
            o7l o7lVarF = eo1.F(o7lVarD, (Function1) objO1);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarF, d19.d.d(wceVar2), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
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
            h7z.f(wceVar2, o7lVarF2, ik5.d);
            wceVar2.F0(1768257400);
            guh guhVar = i5zVar.c;
            wceVar2.F0(1768272775);
            if (guhVar.h()) {
                long jC = guhVar.C(0L);
                int iG = (int) (guhVar.g() >> 32);
                int iG2 = (int) (guhVar.g() & 4294967295L);
                int i4 = (int) (jC >> 32);
                int i5 = (int) (jC & 4294967295L);
                zis zisVarD = cn1.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i5))) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i5) + iG2)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4) + iG)) << 32));
                float f3 = zisVarD.a;
                wceVar = wceVar2;
                b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), !szr.D(wceVar2), null, szr.K(-1427890725, wceVar2, new bdq(i5zVar, zisVarD, f2, f, function1, (ln1.r0(Float.intBitsToFloat((int) (((((long) Float.floatToRawIntBits(cy3.a(zisVarD.c, f3, 2.0f, f3))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(zisVarD.b)))) >> 32)) - Float.intBitsToFloat((int) (((z1o) uhlVar.getValue()).a >> 32)), wceVar2) - f) / (((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenWidthDp - (2.0f * f)), function2, function0, function3, uhlVar)), wceVar, 3072, 4);
                jwo.r(wceVar, false, false, true);
            } else {
                if (i2 >= 0) {
                    if (wceVar2.S) {
                        ekw ekwVar = wceVar2.I;
                        while (wceVar2.S) {
                            wceVar2.w(ekwVar.C(ekwVar.v));
                        }
                    }
                    zjw zjwVar = wceVar2.G;
                    while (true) {
                        int i6 = zjwVar.i;
                        if (i6 <= i2) {
                            break;
                        } else {
                            wceVar2.w(zjwVar.l(i6));
                        }
                    }
                } else {
                    int i7 = -i2;
                    ekw ekwVar2 = wceVar2.I;
                    while (true) {
                        int i8 = ekwVar2.v;
                        if (i8 <= i7) {
                            break;
                        } else {
                            wceVar2.w(ekwVar2.C(i8));
                        }
                    }
                }
                f6sVarE = wceVar2.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b = 0;
                function4 = new Function2(i5zVar, function1, function2, function3, function0, o7lVar, f, f2, i, b) { // from class: b4z
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ i5z c;
                    public final /* synthetic */ Function1 d;
                    public final /* synthetic */ Function1 e;
                    public final /* synthetic */ Function1 f;
                    public final /* synthetic */ Function0 g;
                    public final /* synthetic */ o7l h;
                    public final /* synthetic */ float i;
                    public final /* synthetic */ float j;

                    {
                        this.b = b;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.b) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(25009);
                                c4z.a(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, iI0);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iI1 = p45.i0(25009);
                                c4z.a(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, iI1);
                                break;
                        }
                        return Unit.a;
                    }
                };
            }
            f6sVarE.d = function4;
        }
        wceVar = wceVar2;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 1;
            function4 = new Function2(i5zVar, function1, function2, function3, function0, o7lVar, f, f2, i, b2) { // from class: b4z
                public final /* synthetic */ byte b;
                public final /* synthetic */ i5z c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ Function1 e;
                public final /* synthetic */ Function1 f;
                public final /* synthetic */ Function0 g;
                public final /* synthetic */ o7l h;
                public final /* synthetic */ float i;
                public final /* synthetic */ float j;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(25009);
                            c4z.a(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(25009);
                            c4z.a(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:55:0x011d  */
    /* JADX WARN: Code duplicated, block: B:57:0x014b  */
    /* JADX WARN: Code duplicated, block: B:60:0x015a  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void b(y3z y3zVar, o7l o7lVar, float f, float f2, Function1 function1, final gh5 gh5Var, rk5 rk5Var, final int i, final int i2) {
        float f3;
        int i3;
        int i4;
        int i5;
        Function1 function2;
        int i6;
        int i7;
        boolean z;
        o7l o7lVar2;
        final float f4;
        final Function1 function3;
        final float f5;
        f6s f6sVarE;
        int i8;
        pk5 pk5Var;
        Function1 function4;
        float f6;
        float f7;
        Object objO0;
        Object objO1;
        Object objO2;
        Object objO3;
        Object objO4;
        y3z y3zVar2 = y3zVar;
        y3zVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1096975143);
        int i9 = i | (wceVar.j(y3zVar2) ? 4 : 2) | 48;
        if ((i2 & 4) == 0) {
            f3 = f;
            int i10 = wceVar.e(f3) ? 256 : 128;
            i3 = i9 | i10;
            i4 = i3 | 3072;
            i5 = i2 & 16;
            if (i5 != 0) {
                i7 = i3 | 27648;
                function2 = function1;
            } else {
                function2 = function1;
                if (wceVar.j(function2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i7 = i4 | i6;
            }
            if ((74899 & i7) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i7 & 1, z)) {
                wceVar.y0();
                i8 = i & 1;
                pk5Var = qk5.a;
                if (i8 != 0 || wceVar.R()) {
                    if ((i2 & 4) != 0) {
                        f3 = y29.G;
                    }
                    l7l l7lVar = l7l.b;
                    if (i5 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new fmy((byte) 12);
                            wceVar.R0(objO0);
                        }
                        function2 = (Function1) objO0;
                    }
                    function4 = function2;
                    f6 = f3;
                    o7lVar2 = l7lVar;
                    f7 = 4.0f;
                } else {
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    f7 = f2;
                    function4 = function2;
                    f6 = f3;
                }
                wceVar.x();
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new ylx(1, y3zVar2, y3z.class, "onTooltipViewed", "onTooltipViewed(Lcom/alltrails/shared/tooltips/domain/Tooltip;)V", 0, (byte) 14);
                    wceVar.R0(objO1);
                }
                Function1 function5 = (Function1) ((dfh) objO1);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new ylx(1, y3zVar, y3z.class, "onTooltipDismissed", "onTooltipDismissed(Lcom/alltrails/shared/tooltips/domain/Tooltip;)V", 0, HttpConstants.CR);
                    wceVar.R0(objO2);
                }
                Function1 function6 = (Function1) ((dfh) objO2);
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new jxw(0, y3zVar, y3z.class, "onSequenceCtaClicked", "onSequenceCtaClicked()V", 0, HttpConstants.CR);
                    wceVar.R0(objO3);
                }
                Function0 function0 = (Function0) ((dfh) objO3);
                objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    y3zVar2 = y3zVar;
                    objO4 = new jxw(0, y3zVar2, y3z.class, "onTooltipExternalCtaAction", "onTooltipExternalCtaAction()V", 0, (byte) 14);
                    wceVar.R0(objO4);
                } else {
                    y3zVar2 = y3zVar;
                }
                isg.b(a.a(y3zVar2), szr.K(75612185, wceVar, new y7b(gh5Var, ut3.d0(y3zVar2.e3(), wceVar, 0), function5, function6, function4, function0, o7lVar2, f6, f7, (Function0) ((dfh) objO4))), wceVar, 48);
                function3 = function4;
                f5 = f6;
                f4 = f7;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                f4 = f2;
                function3 = function2;
                f5 = f3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final y3z y3zVar3 = y3zVar2;
                final o7l o7lVar3 = o7lVar2;
                f6sVarE.d = new Function2(o7lVar3, f5, f4, function3, gh5Var, i, i2) { // from class: a4z
                    public final /* synthetic */ o7l c;
                    public final /* synthetic */ float d;
                    public final /* synthetic */ float e;
                    public final /* synthetic */ Function1 f;
                    public final /* synthetic */ gh5 g;
                    public final /* synthetic */ byte h;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.h = i2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(196617);
                        c4z.b(this.b, this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0, this.h);
                        return Unit.a;
                    }
                };
            }
        }
        f3 = f;
        i3 = i9 | i10;
        i4 = i3 | 3072;
        i5 = i2 & 16;
        if (i5 != 0) {
            i7 = i3 | 27648;
            function2 = function1;
        } else {
            function2 = function1;
            if (wceVar.j(function2)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i7 = i4 | i6;
        }
        if ((74899 & i7) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i7 & 1, z)) {
            wceVar.y0();
            i8 = i & 1;
            pk5Var = qk5.a;
            if (i8 != 0) {
                if ((i2 & 4) != 0) {
                    f3 = y29.G;
                }
                l7l l7lVar2 = l7l.b;
                if (i5 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new fmy((byte) 12);
                        wceVar.R0(objO0);
                    }
                    function2 = (Function1) objO0;
                }
                function4 = function2;
                f6 = f3;
                o7lVar2 = l7lVar2;
                f7 = 4.0f;
            } else {
                if ((i2 & 4) != 0) {
                    f3 = y29.G;
                }
                l7l l7lVar3 = l7l.b;
                if (i5 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new fmy((byte) 12);
                        wceVar.R0(objO0);
                    }
                    function2 = (Function1) objO0;
                }
                function4 = function2;
                f6 = f3;
                o7lVar2 = l7lVar3;
                f7 = 4.0f;
            }
            wceVar.x();
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ylx(1, y3zVar2, y3z.class, "onTooltipViewed", "onTooltipViewed(Lcom/alltrails/shared/tooltips/domain/Tooltip;)V", 0, (byte) 14);
                wceVar.R0(objO1);
            }
            Function1 function7 = (Function1) ((dfh) objO1);
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new ylx(1, y3zVar, y3z.class, "onTooltipDismissed", "onTooltipDismissed(Lcom/alltrails/shared/tooltips/domain/Tooltip;)V", 0, HttpConstants.CR);
                wceVar.R0(objO2);
            }
            Function1 function8 = (Function1) ((dfh) objO2);
            objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new jxw(0, y3zVar, y3z.class, "onSequenceCtaClicked", "onSequenceCtaClicked()V", 0, HttpConstants.CR);
                wceVar.R0(objO3);
            }
            Function0 function9 = (Function0) ((dfh) objO3);
            objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                y3zVar2 = y3zVar;
                objO4 = new jxw(0, y3zVar2, y3z.class, "onTooltipExternalCtaAction", "onTooltipExternalCtaAction()V", 0, (byte) 14);
                wceVar.R0(objO4);
            } else {
                y3zVar2 = y3zVar;
            }
            isg.b(a.a(y3zVar2), szr.K(75612185, wceVar, new y7b(gh5Var, ut3.d0(y3zVar2.e3(), wceVar, 0), function7, function8, function4, function9, o7lVar2, f6, f7, (Function0) ((dfh) objO4))), wceVar, 48);
            function3 = function4;
            f5 = f6;
            f4 = f7;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            f4 = f2;
            function3 = function2;
            f5 = f3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final y3z y3zVar4 = y3zVar2;
            final o7l o7lVar4 = o7lVar2;
            f6sVarE.d = new Function2(o7lVar4, f5, f4, function3, gh5Var, i, i2) { // from class: a4z
                public final /* synthetic */ o7l c;
                public final /* synthetic */ float d;
                public final /* synthetic */ float e;
                public final /* synthetic */ Function1 f;
                public final /* synthetic */ gh5 g;
                public final /* synthetic */ byte h;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.h = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(196617);
                    c4z.b(this.b, this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0, this.h);
                    return Unit.a;
                }
            };
        }
    }

    public static o7l c(o7l o7lVar, List list, g4z g4zVar, String str, boolean z, int i) {
        if ((i & 2) != 0) {
            g4zVar = null;
        }
        Object obj = str;
        if ((i & 4) != 0) {
            obj = Unit.a;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        o7lVar.getClass();
        list.getClass();
        obj.getClass();
        return e78.p(o7lVar, new ml(obj, z, list, g4zVar));
    }
}
