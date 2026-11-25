package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q3b {
    public static final float a;
    public static final float b;
    public static final float c;

    static {
        mx8 mx8Var = zfx.a;
        zfx.b.getClass();
        a = y29.C;
        b = 12.0f;
        c = 20.0f;
    }

    public static final void a(final l3b l3bVar, final boolean z, final boolean z2, final Function0 function0, rk5 rk5Var, final int i) {
        int i2;
        f6s f6sVarE;
        Function2 function2;
        Pair pair;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(158289987);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(l3bVar) : wceVar.j(l3bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            if (l3bVar == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 1;
                function2 = new Function2() { // from class: m3b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).intValue();
                                q3b.a(l3bVar, z, z2, function0, (rk5) obj, p45.i0(i | 1));
                                break;
                            case 1:
                                ((Integer) obj2).intValue();
                                q3b.a(l3bVar, z, z2, function0, (rk5) obj, p45.i0(i | 1));
                                break;
                            default:
                                ((Integer) obj2).intValue();
                                q3b.a(l3bVar, z, z2, function0, (rk5) obj, p45.i0(i | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                if (l3bVar instanceof j3b) {
                    j3b j3bVar = (j3b) l3bVar;
                    pair = new Pair(j3bVar.a, j3bVar.b);
                } else {
                    if (!(l3bVar instanceof k3b)) {
                        k530.a();
                        return;
                    }
                    if (z) {
                        k3b k3bVar = (k3b) l3bVar;
                        pair = new Pair(z2 ? k3bVar.b : k3bVar.a, function0);
                    } else {
                        f6sVarE = wceVar.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        final byte b3 = 2;
                        function2 = new Function2() { // from class: m3b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                switch (b3) {
                                    case 0:
                                        ((Integer) obj2).intValue();
                                        q3b.a(l3bVar, z, z2, function0, (rk5) obj, p45.i0(i | 1));
                                        break;
                                    case 1:
                                        ((Integer) obj2).intValue();
                                        q3b.a(l3bVar, z, z2, function0, (rk5) obj, p45.i0(i | 1));
                                        break;
                                    default:
                                        ((Integer) obj2).intValue();
                                        q3b.a(l3bVar, z, z2, function0, (rk5) obj, p45.i0(i | 1));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    }
                }
                cpy cpyVar = (cpy) pair.b;
                Function0 function1 = (Function0) pair.c;
                jy9 jy9Var = jy9.r;
                l7l l7lVar = l7l.b;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                zfx.b.getClass();
                jy9Var.y(cpyVar, null, function1, e78.T(ut3.J0(o7lVarE, 0.0f, y29.C, 0.0f, 0.0f, 13), "ExpandableTrailCardList.ExpandAction"), null, false, false, null, null, 0, 0, wceVar, 48, 4080);
                e78.d(wceVar, phw.g(l7lVar, y29.H));
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b4 = 0;
            function2 = new Function2() { // from class: m3b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).intValue();
                            q3b.a(l3bVar, z, z2, function0, (rk5) obj, p45.i0(i | 1));
                            break;
                        case 1:
                            ((Integer) obj2).intValue();
                            q3b.a(l3bVar, z, z2, function0, (rk5) obj, p45.i0(i | 1));
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            q3b.a(l3bVar, z, z2, function0, (rk5) obj, p45.i0(i | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0163  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:129:0x021b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0224  */
    /* JADX WARN: Code duplicated, block: B:133:0x022c  */
    /* JADX WARN: Code duplicated, block: B:134:0x022e  */
    /* JADX WARN: Code duplicated, block: B:138:0x023d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0254  */
    /* JADX WARN: Code duplicated, block: B:142:0x0256  */
    /* JADX WARN: Code duplicated, block: B:148:0x0268  */
    /* JADX WARN: Code duplicated, block: B:151:0x027e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0280  */
    /* JADX WARN: Code duplicated, block: B:158:0x0292  */
    /* JADX WARN: Code duplicated, block: B:161:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:169:0x0327  */
    /* JADX WARN: Code duplicated, block: B:171:0x0343  */
    /* JADX WARN: Code duplicated, block: B:174:0x034f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0301 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f A[LOOP:0: B:91:0x0119->B:93:0x011f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x0145  */
    /* JADX WARN: Code duplicated, block: B:99:0x015f  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(tfg tfgVar, Function1 function1, o7l o7lVar, Function1 function2, Function2 function3, boolean z, l3b l3bVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z2;
        boolean z3;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        boolean z4;
        int i4;
        o7l o7lVar5;
        boolean z5;
        ArrayList arrayList;
        Iterator it;
        int i5;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVar;
        k3b k3bVar;
        int i6;
        tfg tfgVar2;
        int i7;
        vuh vuhVar;
        Iterator it2;
        int i8;
        boolean zH;
        Object objO1;
        Object next;
        o7l o7lVar6;
        int i9;
        yhz yhzVar;
        boolean z6;
        boolean zH2;
        Object objO2;
        int i10;
        boolean z7;
        boolean zH3;
        Object objO3;
        boolean z8;
        boolean zH4;
        Object objO4;
        tfg tfgVar3;
        boolean zJ;
        int i11;
        int i12;
        int i13;
        Function1 function4 = function1;
        tfgVar.getClass();
        List list = tfgVar.b;
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(52969880);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function4) ? 32 : 16;
        }
        int i14 = i2 & 4;
        if (i14 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (wceVar.j(function2)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i3 |= i13;
            }
            if ((i & 24576) == 0) {
                if (wceVar.j(function3)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i3 |= i12;
            }
            if ((196608 & i) != 0) {
                i3 |= ((i2 & 32) == 0 || !wceVar.i(z)) ? AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM : 131072;
            }
            if ((i & 1572864) == 0) {
                if ((i & 2097152) == 0) {
                    zJ = wceVar.h(l3bVar);
                } else {
                    zJ = wceVar.j(l3bVar);
                }
                if (zJ) {
                    i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i3 & 1, z2)) {
                wceVar.y0();
                if ((i & 1) != 0 || wceVar.R()) {
                    if (i14 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if ((i2 & 32) != 0) {
                        if (list.size() > 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i3 &= -458753;
                    } else {
                        z4 = z;
                    }
                    boolean z9 = z4;
                    i4 = i3;
                    o7lVar5 = o7lVar4;
                    z5 = z9;
                } else {
                    wceVar.w0();
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                    o7l o7lVar7 = o7lVar2;
                    i4 = i3;
                    o7lVar5 = o7lVar7;
                    z5 = z;
                }
                wceVar.x();
                arrayList = new ArrayList(jz4.q(10, tfgVar));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new v30(((yhz) it.next()).a));
                    i4 = i4;
                }
                i5 = i4;
                Object[] objArr = {arrayList};
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new qba((byte) 27);
                    wceVar.R0(objO0);
                }
                uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
                if (l3bVar instanceof k3b) {
                    k3bVar = (k3b) l3bVar;
                } else {
                    k3bVar = null;
                }
                if (k3bVar != null || ((Boolean) uhlVar.getValue()).booleanValue() || list.size() <= 5) {
                    i6 = 0;
                    wceVar.F0(1774085909);
                    wceVar.w(false);
                    tfgVar2 = tfgVar;
                } else {
                    wceVar.F0(1773954376);
                    boolean zF = ((i5 & 14) == 4) | wceVar.f(5);
                    Object objO5 = wceVar.o0();
                    if (zF || objO5 == pk5Var) {
                        objO5 = isg.c0(CollectionsKt.F0(5, tfgVar));
                        wceVar.R0(objO5);
                    }
                    tfgVar2 = (tfg) objO5;
                    i6 = 0;
                    wceVar.w(false);
                }
                if (k3bVar != null || list.size() <= 5) {
                    i7 = i6;
                } else {
                    i7 = 1;
                }
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, i6);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar5);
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
                wceVar.F0(1868337432);
                it2 = tfgVar2.b.iterator();
                i8 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    o7lVar6 = o7lVar5;
                    i9 = i8 + 1;
                    if (i8 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    yhzVar = (yhz) next;
                    if ((i5 & SyslogConstants.LOG_ALERT) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zH2 = z6 | wceVar.h(yhzVar);
                    objO2 = wceVar.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new n3b(function4, yhzVar, (byte) 0);
                        wceVar.R0(objO2);
                    }
                    Function0 function0 = (Function0) objO2;
                    i10 = i5;
                    Iterator it3 = it2;
                    if ((i10 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zH3 = z7 | wceVar.h(yhzVar);
                    objO3 = wceVar.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new n3b(function2, yhzVar, (byte) 1);
                        wceVar.R0(objO3);
                    }
                    Function0 function5 = (Function0) objO3;
                    if ((i10 & 57344) == 16384) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zH4 = z8 | wceVar.h(yhzVar);
                    objO4 = wceVar.o0();
                    if (zH4 || objO4 == pk5Var) {
                        objO4 = new o3b(function3, yhzVar, (byte) 0);
                        wceVar.R0(objO4);
                    }
                    pk5 pk5Var2 = pk5Var;
                    tfgVar3 = tfgVar2;
                    wce wceVar2 = wceVar;
                    uhl uhlVar2 = uhlVar;
                    c(i9, yhzVar, z5, function0, function5, (Function0) objO4, null, wceVar2, (i10 >> 9) & 896);
                    boolean z10 = z5;
                    wceVar = wceVar2;
                    if (i9 < tfgVar3.b.size()) {
                        wceVar.F0(-944788482);
                        mx8 mx8Var = zfx.a;
                        j62.i(null, hz8.d.d(wceVar), 0.0f, wceVar, 0, 13);
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-944692382);
                        wceVar.w(false);
                    }
                    function4 = function1;
                    uhlVar = uhlVar2;
                    o7lVar5 = o7lVar6;
                    pk5Var = pk5Var2;
                    i8 = i9;
                    z5 = z10;
                    tfgVar2 = tfgVar3;
                    it2 = it3;
                    i5 = i10;
                }
                int i15 = i5;
                o7l o7lVar8 = o7lVar5;
                boolean z11 = z5;
                pk5 pk5Var3 = pk5Var;
                wceVar.w(false);
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                zH = wceVar.h(uhlVar);
                objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var3) {
                    objO1 = new ki7(uhlVar, (byte) 5);
                    wceVar.R0(objO1);
                }
                a(l3bVar, i7, zBooleanValue, (Function0) objO1, wceVar, (i15 >> 18) & 14);
                wceVar.w(true);
                o7lVar3 = o7lVar8;
                z3 = z11;
            } else {
                wceVar.w0();
                z3 = z;
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ow2(tfgVar, function1, o7lVar3, function2, function3, z3, l3bVar, i, i2);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        if ((i & 3072) == 0) {
            if (wceVar.j(function2)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i3 |= i13;
        }
        if ((i & 24576) == 0) {
            if (wceVar.j(function3)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i3 |= i12;
        }
        if ((196608 & i) != 0) {
            i3 |= ((i2 & 32) == 0 || !wceVar.i(z)) ? AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM : 131072;
        }
        if ((i & 1572864) == 0) {
            if ((i & 2097152) == 0) {
                zJ = wceVar.h(l3bVar);
            } else {
                zJ = wceVar.j(l3bVar);
            }
            if (zJ) {
                i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i11 = 524288;
            }
            i3 |= i11;
        }
        if ((i3 & 599187) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i3 & 1, z2)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if (i14 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if ((i2 & 32) != 0) {
                    if (list.size() > 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i3 &= -458753;
                } else {
                    z4 = z;
                }
                boolean z12 = z4;
                i4 = i3;
                o7lVar5 = o7lVar4;
                z5 = z12;
            } else {
                if (i14 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if ((i2 & 32) != 0) {
                    if (list.size() > 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i3 &= -458753;
                } else {
                    z4 = z;
                }
                boolean z13 = z4;
                i4 = i3;
                o7lVar5 = o7lVar4;
                z5 = z13;
            }
            wceVar.x();
            arrayList = new ArrayList(jz4.q(10, tfgVar));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new v30(((yhz) it.next()).a));
                i4 = i4;
            }
            i5 = i4;
            Object[] objArr2 = {arrayList};
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new qba((byte) 27);
                wceVar.R0(objO0);
            }
            uhlVar = (uhl) al6.M0(objArr2, (Function0) objO0, wceVar, 48);
            if (l3bVar instanceof k3b) {
                k3bVar = (k3b) l3bVar;
            } else {
                k3bVar = null;
            }
            if (k3bVar != null) {
                i6 = 0;
                wceVar.F0(1774085909);
                wceVar.w(false);
                tfgVar2 = tfgVar;
            } else {
                i6 = 0;
                wceVar.F0(1774085909);
                wceVar.w(false);
                tfgVar2 = tfgVar;
            }
            if (k3bVar != null) {
                i7 = i6;
            } else {
                i7 = i6;
            }
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, i6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVar5);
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
            wceVar.F0(1868337432);
            it2 = tfgVar2.b.iterator();
            i8 = 0;
            while (it2.hasNext()) {
                next = it2.next();
                o7lVar6 = o7lVar5;
                i9 = i8 + 1;
                if (i8 >= 0) {
                    iz4.p();
                    throw null;
                }
                yhzVar = (yhz) next;
                if ((i5 & SyslogConstants.LOG_ALERT) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zH2 = z6 | wceVar.h(yhzVar);
                objO2 = wceVar.o0();
                if (zH2) {
                    objO2 = new n3b(function4, yhzVar, (byte) 0);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new n3b(function4, yhzVar, (byte) 0);
                    wceVar.R0(objO2);
                }
                Function0 function6 = (Function0) objO2;
                i10 = i5;
                Iterator it4 = it2;
                if ((i10 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zH3 = z7 | wceVar.h(yhzVar);
                objO3 = wceVar.o0();
                if (zH3) {
                    objO3 = new n3b(function2, yhzVar, (byte) 1);
                    wceVar.R0(objO3);
                } else {
                    objO3 = new n3b(function2, yhzVar, (byte) 1);
                    wceVar.R0(objO3);
                }
                Function0 function7 = (Function0) objO3;
                if ((i10 & 57344) == 16384) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zH4 = z8 | wceVar.h(yhzVar);
                objO4 = wceVar.o0();
                if (zH4) {
                    objO4 = new o3b(function3, yhzVar, (byte) 0);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new o3b(function3, yhzVar, (byte) 0);
                    wceVar.R0(objO4);
                }
                pk5 pk5Var4 = pk5Var;
                tfgVar3 = tfgVar2;
                wce wceVar3 = wceVar;
                uhl uhlVar3 = uhlVar;
                c(i9, yhzVar, z5, function6, function7, (Function0) objO4, null, wceVar3, (i10 >> 9) & 896);
                boolean z14 = z5;
                wceVar = wceVar3;
                if (i9 < tfgVar3.b.size()) {
                    wceVar.F0(-944788482);
                    mx8 mx8Var2 = zfx.a;
                    j62.i(null, hz8.d.d(wceVar), 0.0f, wceVar, 0, 13);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    wceVar.F0(-944692382);
                    wceVar.w(false);
                }
                function4 = function1;
                uhlVar = uhlVar3;
                o7lVar5 = o7lVar6;
                pk5Var = pk5Var4;
                i8 = i9;
                z5 = z14;
                tfgVar2 = tfgVar3;
                it2 = it4;
                i5 = i10;
            }
            int i16 = i5;
            o7l o7lVar9 = o7lVar5;
            boolean z15 = z5;
            pk5 pk5Var5 = pk5Var;
            wceVar.w(false);
            boolean zBooleanValue2 = ((Boolean) uhlVar.getValue()).booleanValue();
            zH = wceVar.h(uhlVar);
            objO1 = wceVar.o0();
            if (zH) {
                objO1 = new ki7(uhlVar, (byte) 5);
                wceVar.R0(objO1);
            } else {
                objO1 = new ki7(uhlVar, (byte) 5);
                wceVar.R0(objO1);
            }
            a(l3bVar, i7, zBooleanValue2, (Function0) objO1, wceVar, (i16 >> 18) & 14);
            wceVar.w(true);
            o7lVar3 = o7lVar9;
            z3 = z15;
        } else {
            wceVar.w0();
            z3 = z;
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ow2(tfgVar, function1, o7lVar3, function2, function3, z3, l3bVar, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r9v4, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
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
    public static final void c(int i, final yhz yhzVar, final boolean z, final Function0 function0, final Function0 function1, final Function0 function2, o7l o7lVar, rk5 rk5Var, final int i2) {
        final int i3;
        int i4;
        yhz yhzVar2;
        Function0 function3;
        Function0 function4;
        final o7l o7lVar2;
        ?? r9;
        l7l l7lVar;
        ?? r0;
        boolean z2;
        ?? r10;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1485408396);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = (wceVar.f(i3) ? 4 : 2) | i2;
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            yhzVar2 = yhzVar;
            i4 |= wceVar.h(yhzVar2) ? 32 : 16;
        } else {
            yhzVar2 = yhzVar;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function3 = function1;
            i4 |= wceVar.j(function3) ? 16384 : 8192;
        } else {
            function3 = function1;
        }
        if ((196608 & i2) == 0) {
            function4 = function2;
            i4 |= wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function4 = function2;
        }
        int i5 = i4 | 1572864;
        if (wceVar.t0(i5 & 1, (599187 & i5) != 599186)) {
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar2);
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
            if (z) {
                wceVar.F0(1561402657);
                vlf vlfVar = vlf.u;
                o7l o7lVarQ = phw.q(ut3.J0(e78.T(l7lVar2, "ExpandableTrailCardList.NumericalRankLabel"), 0.0f, 0.0f, a, 0.0f, 11), b, 0.0f, 0.0f, 0.0f, 14);
                apy apyVarF = dpy.f(String.valueOf(i3));
                riy riyVar = riy.Size200;
                mx8 mx8Var = zfx.a;
                r0 = 1;
                l7lVar = l7lVar2;
                z2 = false;
                vlfVar.y(apyVarF, o7lVarQ, null, o29.d, riyVar, null, null, 0, 0, null, wceVar, 24624, 0, 996);
                wce wceVar2 = wceVar;
                wceVar2.w(false);
                r10 = wceVar2;
            } else {
                l7lVar = l7lVar2;
                r0 = 1;
                z2 = false;
                wceVar.F0(1561821002);
                wceVar.w(false);
                r10 = wceVar;
            }
            ?? r12 = (i5 & 7168) == 2048 ? r0 : z2;
            Object objO0 = r10.o0();
            if (r12 != 0 || objO0 == qk5.a) {
                objO0 = new hua(function0, (byte) 3);
                r10.R0(objO0);
            }
            int i6 = i5 >> 6;
            waj.C(yhzVar2, ut3.H0(b.c(l7lVar, false, null, null, (Function0) objO0, 15), 0.0f, c, r0), function3, function4, function0, r10, ((i5 >> 3) & 14) | (i6 & 896) | (i6 & 7168) | ((i5 << 3) & 57344), 0);
            r10.w(r0);
            o7lVar2 = l7lVar;
            r9 = r10;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            r9 = wceVar;
        }
        f6s f6sVarE = r9.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: p3b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q3b.c(i3, yhzVar, z, function0, function1, function2, o7lVar2, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }
}
