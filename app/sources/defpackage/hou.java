package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class hou {
    /* JADX WARN: Code duplicated, block: B:112:0x0205  */
    /* JADX WARN: Code duplicated, block: B:216:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:220:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:230:0x0505  */
    /* JADX WARN: Code duplicated, block: B:234:0x0514  */
    /* JADX WARN: Code duplicated, block: B:237:0x0528  */
    /* JADX WARN: Code duplicated, block: B:238:0x052a  */
    /* JADX WARN: Code duplicated, block: B:242:0x0534  */
    /* JADX WARN: Code duplicated, block: B:249:0x0550  */
    /* JADX WARN: Code duplicated, block: B:253:0x0559  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r12v4, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r12v6, types: [wce] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v9 */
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
    public static final void a(final tfg tfgVar, final boolean z, final Function1 function1, final nqu nquVar, final imi imiVar, final osu osuVar, final lse lseVar, final Function0 function0, final Function0 function2, final ncr ncrVar, final usf usfVar, final j4y j4yVar, final jpu jpuVar, final iou iouVar, o7l o7lVar, nqu nquVar2, final Function1 function3, boolean z2, Function0 function4, rk5 rk5Var, final int i) {
        tfg tfgVar2;
        imi imiVar2;
        final o7l o7lVar2;
        final nqu nquVar3;
        ?? r12;
        Function2 function5;
        f6s f6sVar;
        nqu nquVar4;
        nqu nquVar5;
        Object obj;
        Object obj2;
        boolean z3;
        boolean z4;
        String str;
        tfg tfgVar3;
        float f;
        final uhl uhlVar;
        final imi imiVar3;
        Function1 function6;
        int i2;
        pk5 pk5Var;
        l7l l7lVar;
        int i3;
        ?? r7;
        ?? r13;
        Object obj3;
        Object vauVar;
        int i4;
        pk5 pk5Var2;
        boolean z5;
        ?? r10;
        nqu nquVar6;
        uhl uhlVar2;
        Object obj4;
        pk5 pk5Var3;
        final byte b;
        Object obj5;
        byte b2;
        Object objO0;
        pk5 pk5Var4;
        byte b3;
        int i5;
        Object obj6;
        char c;
        Object obj7;
        char c2;
        Object objO1;
        enl enlVar;
        final boolean z6 = z2;
        final Function0 function7 = function4;
        vlf vlfVar = vlf.t;
        tfgVar.getClass();
        List list = tfgVar.b;
        function1.getClass();
        nquVar.getClass();
        imiVar.getClass();
        osuVar.getClass();
        lseVar.getClass();
        function0.getClass();
        function2.getClass();
        ncrVar.getClass();
        j4yVar.getClass();
        jpuVar.getClass();
        iouVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1727709020);
        int i6 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.f(nquVar.ordinal()) ? 2048 : 1024) | (wceVar.j(imiVar) ? 16384 : 8192) | (wceVar.j(osuVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(lseVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function0) ? 8388608 : 4194304) | (wceVar.j(function2) ? 67108864 : 33554432) | (wceVar.h(ncrVar) ? 536870912 : 268435456);
        int i7 = 8 | (wceVar.j(usfVar) ? 4 : 2) | (wceVar.h(j4yVar) ? 32 : 16) | (wceVar.h(jpuVar) ? 256 : 128) | (wceVar.h(iouVar) ? 2048 : 1024) | 221184 | (wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.i(z6) ? 8388608 : 4194304) | (wceVar.j(function7) ? 67108864 : 33554432);
        if (wceVar.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (38347923 & i7) == 38347922) ? false : true)) {
            final nqu nquVar7 = nqu.Lists;
            if (list.isEmpty()) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                function5 = new Function2(z, function1, nquVar, imiVar, osuVar, lseVar, function0, function2, ncrVar, usfVar, j4yVar, jpuVar, iouVar, nquVar7, function3, z6, function7, i) { // from class: fou
                    public final /* synthetic */ boolean c;
                    public final /* synthetic */ Function1 d;
                    public final /* synthetic */ nqu e;
                    public final /* synthetic */ imi f;
                    public final /* synthetic */ osu g;
                    public final /* synthetic */ lse h;
                    public final /* synthetic */ Function0 i;
                    public final /* synthetic */ Function0 j;
                    public final /* synthetic */ ncr k;
                    public final /* synthetic */ usf l;
                    public final /* synthetic */ j4y m;
                    public final /* synthetic */ jpu n;
                    public final /* synthetic */ iou o;
                    public final /* synthetic */ nqu p;
                    public final /* synthetic */ Function1 q;
                    public final /* synthetic */ boolean r;
                    public final /* synthetic */ Function0 s;

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj8, Object obj9) {
                        ((Integer) obj9).getClass();
                        int iI0 = p45.i0(294913);
                        hou.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, l7l.b, this.p, this.q, this.r, this.s, (rk5) obj8, iI0);
                        return Unit.a;
                    }
                };
                f6sVar = f6sVarE;
            } else {
                dol dolVarP = ghj.P(new vwl[0], wceVar);
                nml nmlVar = (nml) chj.C(dolVarP, wceVar).getValue();
                String str2 = (nmlVar == null || (enlVar = nmlVar.c) == null) ? null : (String) enlVar.c.e;
                if (Intrinsics.f(str2, "saved/lists")) {
                    nquVar4 = nquVar7;
                } else if (Intrinsics.f(str2, "saved/downloaded_maps")) {
                    nquVar4 = nqu.DownloadedMaps;
                } else if (Intrinsics.f(str2, "saved/parks")) {
                    nquVar4 = nqu.Parks;
                } else if (Intrinsics.f(str2, "saved/areas")) {
                    nquVar4 = nqu.Areas;
                } else if (Intrinsics.f(str2, "saved/downloads")) {
                    nquVar4 = nqu.SavedTabDownloads;
                } else {
                    nquVar4 = Intrinsics.f(str2, "saved/invites") ? nqu.Invites : null;
                }
                if (nquVar4 == null) {
                    nquVar5 = nquVar;
                } else {
                    if (!list.contains(nquVar4)) {
                        nquVar4 = null;
                    }
                    if (nquVar4 != null) {
                        nquVar5 = nquVar4;
                    } else {
                        nquVar5 = nquVar;
                    }
                }
                Object objO2 = wceVar.o0();
                pk5 pk5Var5 = qk5.a;
                Object obj8 = objO2;
                if (objO2 == pk5Var5) {
                    kqw kqwVarD = b.d(Boolean.FALSE, vlfVar);
                    wceVar.R0(kqwVarD);
                    obj8 = kqwVarD;
                }
                uhl uhlVar3 = (uhl) obj8;
                boolean z7 = z && jpuVar.a;
                Boolean boolValueOf = Boolean.valueOf(z);
                boolean z8 = z7;
                int i8 = i7 & 7168;
                boolean z9 = ((i6 & SyslogConstants.LOG_ALERT) == 32) | (i8 == 2048);
                Object objO3 = wceVar.o0();
                if (z9 || objO3 == pk5Var5) {
                    egt egtVar = new egt(z, iouVar, null, (byte) 10);
                    wceVar.R0(egtVar);
                    obj = egtVar;
                } else {
                    obj = objO3;
                }
                int i9 = i6 >> 3;
                isg.k(wceVar, boolValueOf, (Function2) obj);
                Object objO4 = wceVar.o0();
                Object obj9 = objO4;
                if (objO4 == pk5Var5) {
                    to6 to6VarY = isg.y(h.b, wceVar);
                    wceVar.R0(to6VarY);
                    obj9 = to6VarY;
                }
                to6 to6Var = (to6) obj9;
                boolean z10 = (((Boolean) uhlVar3.getValue()).booleanValue() || z8 || z2) ? false : true;
                Boolean boolValueOf2 = Boolean.valueOf(z10);
                boolean zI = ((i7 & 3670016) == 1048576) | wceVar.i(z10);
                Object objO5 = wceVar.o0();
                if (zI || objO5 == pk5Var5) {
                    neb nebVar = new neb(function3, z10, null, (byte) 3);
                    wceVar.R0(nebVar);
                    obj2 = nebVar;
                } else {
                    obj2 = objO5;
                }
                isg.k(wceVar, boolValueOf2, (Function2) obj2);
                int i10 = i6 & 14;
                boolean zH = ((i6 & 7168) == 2048) | (i10 == 4) | wceVar.h(str2) | wceVar.j(dolVarP);
                Object objO6 = wceVar.o0();
                if (zH || objO6 == pk5Var5) {
                    z3 = true;
                    z4 = false;
                    str = str2;
                    zx5 zx5Var = new zx5(nquVar, tfgVar, str, dolVarP, null, (byte) 24);
                    tfgVar3 = tfgVar;
                    wceVar.R0(zx5Var);
                    objO6 = zx5Var;
                } else {
                    z3 = true;
                    tfgVar3 = tfgVar;
                    z4 = false;
                    str = str2;
                }
                isg.l(nquVar, tfgVar3, str, (Function2) objO6, wceVar);
                Object objO7 = wceVar.o0();
                Object obj10 = objO7;
                if (objO7 == pk5Var5) {
                    kqw kqwVarD2 = b.d(Boolean.FALSE, vlfVar);
                    wceVar.R0(kqwVarD2);
                    obj10 = kqwVarD2;
                }
                uhl uhlVar4 = (uhl) obj10;
                Object objO8 = wceVar.o0();
                Object obj11 = objO8;
                if (objO8 == pk5Var5) {
                    kqw kqwVarD3 = b.d(e250.S((nsw) imiVar.l.getValue()), vlfVar);
                    wceVar.R0(kqwVarD3);
                    obj11 = kqwVarD3;
                }
                uhl uhlVar5 = (uhl) obj11;
                l7l l7lVar2 = l7l.b;
                o7l o7lVarY = o41.Y(phw.d(l7lVar2, 1.0f));
                mok mokVarC = rj3.c(jy9.c, z4);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarY);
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
                boolean z11 = i8 == 2048 ? z3 : false;
                Object objO9 = wceVar.o0();
                if (z11 || objO9 == pk5Var5) {
                    f = 1.0f;
                    vau vauVar2 = new vau(0, iouVar, iou.class, "onSearchClick", "onSearchClick()V", 0, (byte) 22);
                    wceVar.R0(vauVar2);
                    objO9 = vauVar2;
                } else {
                    f = 1.0f;
                }
                Function0 function8 = (Function0) ((dfh) objO9);
                o7l o7lVarD = phw.d(l7lVar2, f);
                gh5 gh5VarK = szr.K(-911172442, wceVar, new cou(dolVarP, nquVar7, imiVar, osuVar, lseVar, usfVar, j4yVar, uhlVar5, uhlVar4, uhlVar3, (byte) 1));
                int i11 = i6 & 896;
                int i12 = 57344 & i6;
                int i13 = i6 >> 6;
                int i14 = (i6 & 1022) | 32768 | i12 | (458752 & i13) | (i13 & 3670016) | (i9 & 234881024) | ((i7 << 24) & 1879048192);
                nqu nquVar8 = nquVar5;
                b(tfgVar, z, function1, nquVar8, imiVar, function0, function2, function8, ncrVar, j4yVar, o7lVarD, gh5VarK, wceVar, i14);
                final imi imiVar4 = imiVar;
                if (z8) {
                    wceVar.F0(1751986418);
                    f9j.k(jpuVar, iouVar, null, wceVar, (i7 >> 6) & 126);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1752126724);
                    wceVar.w(false);
                }
                if (((Boolean) uhlVar3.getValue()).booleanValue()) {
                    wceVar.F0(1752189313);
                    g1s g1sVar = imiVar4.p;
                    boolean z12 = i12 == 16384 || wceVar.j(imiVar4);
                    Object objO10 = wceVar.o0();
                    if (z12) {
                        pk5Var3 = pk5Var5;
                    } else {
                        pk5Var3 = pk5Var5;
                        if (objO10 != pk5Var3) {
                            uhlVar = uhlVar3;
                            b = 0;
                            obj5 = objO10;
                        }
                        Function0 function9 = (Function0) obj5;
                        if (i12 != 16384 || wceVar.j(imiVar4)) {
                            b2 = 1;
                        } else {
                            b2 = b;
                        }
                        objO0 = wceVar.o0();
                        if (b2 == 0 || objO0 == pk5Var3) {
                            pk5Var4 = pk5Var3;
                            sfs sfsVar = new sfs(1, imiVar, imi.class, "onRecentlyViewedTrailClick", "onRecentlyViewedTrailClick-gfrnxcY(J)V", 0, (byte) 27);
                            imiVar4 = imiVar;
                            wceVar.R0(sfsVar);
                            objO0 = sfsVar;
                        } else {
                            pk5Var4 = pk5Var3;
                        }
                        Function1 function10 = (Function1) ((dfh) objO0);
                        if (i12 != 16384 || wceVar.j(imiVar4)) {
                            b3 = 1;
                        } else {
                            b3 = b;
                        }
                        i5 = b3 | (wceVar.j(to6Var) ? 1 : 0);
                        Object objO11 = wceVar.o0();
                        obj6 = objO11;
                        if (i5 == 0 || objO11 == pk5Var4) {
                            lgt lgtVar = new lgt(imiVar4, to6Var, (byte) 24);
                            wceVar.R0(lgtVar);
                            obj6 = lgtVar;
                        }
                        Function1 function11 = (Function1) obj6;
                        if (i11 == 256) {
                            c = 1;
                        } else {
                            c = b;
                        }
                        Object objO12 = wceVar.o0();
                        obj7 = objO12;
                        if (c == 0 || objO12 == pk5Var4) {
                            bq5 bq5Var = new bq5(function1, uhlVar, (byte) 9);
                            wceVar.R0(bq5Var);
                            obj7 = bq5Var;
                        }
                        Function0 function12 = (Function0) obj7;
                        if (i12 != 16384 || wceVar.j(imiVar4)) {
                            c2 = 1;
                        } else {
                            c2 = b;
                        }
                        objO1 = wceVar.o0();
                        if (c2 == 0 || objO1 == pk5Var4) {
                            i3 = i11;
                            vau vauVar3 = new vau(0, imiVar, imi.class, "onRecentlyViewedEmptyCtaClick", "onRecentlyViewedEmptyCtaClick()V", 0, (byte) 23);
                            imiVar3 = imiVar;
                            wceVar.R0(vauVar3);
                            objO1 = vauVar3;
                        } else {
                            imiVar3 = imiVar4;
                            i3 = i11;
                        }
                        Function0 function13 = (Function0) ((dfh) objO1);
                        l7lVar = l7lVar2;
                        o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
                        mx8 mx8Var = zfx.a;
                        o7l o7lVarO = o41.O(yg8.n(o7lVarD2, py8.d.d(wceVar), bb20.k));
                        i2 = i12;
                        pk5Var = pk5Var4;
                        ?? r8 = b;
                        function6 = function1;
                        lwi.v(g1sVar, function9, function10, function11, function12, function13, o7lVarO, wceVar, 0);
                        ?? r14 = wceVar;
                        r14.w(r8);
                        r7 = r8;
                        r13 = r14;
                    }
                    uhlVar = uhlVar3;
                    b = 0;
                    Function0 function14 = new Function0() { // from class: gou
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b;
                            uhl uhlVar6 = uhlVar;
                            imi imiVar5 = imiVar4;
                            switch (b4) {
                                case 0:
                                    imiVar5.o.l(null);
                                    uhlVar6.setValue(Boolean.FALSE);
                                    break;
                                default:
                                    imiVar5.o.l(null);
                                    uhlVar6.setValue(Boolean.FALSE);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function14);
                    obj5 = function14;
                    Function0 function15 = (Function0) obj5;
                    if (i12 != 16384) {
                        b2 = 1;
                    } else {
                        b2 = 1;
                    }
                    objO0 = wceVar.o0();
                    if (b2 == 0) {
                        pk5Var4 = pk5Var3;
                        sfs sfsVar2 = new sfs(1, imiVar, imi.class, "onRecentlyViewedTrailClick", "onRecentlyViewedTrailClick-gfrnxcY(J)V", 0, (byte) 27);
                        imiVar4 = imiVar;
                        wceVar.R0(sfsVar2);
                        objO0 = sfsVar2;
                    } else {
                        pk5Var4 = pk5Var3;
                        sfs sfsVar3 = new sfs(1, imiVar, imi.class, "onRecentlyViewedTrailClick", "onRecentlyViewedTrailClick-gfrnxcY(J)V", 0, (byte) 27);
                        imiVar4 = imiVar;
                        wceVar.R0(sfsVar3);
                        objO0 = sfsVar3;
                    }
                    Function1 function16 = (Function1) ((dfh) objO0);
                    if (i12 != 16384) {
                        b3 = 1;
                    } else {
                        b3 = 1;
                    }
                    i5 = b3 | (wceVar.j(to6Var) ? 1 : 0);
                    Object objO13 = wceVar.o0();
                    obj6 = objO13;
                    if (i5 == 0) {
                        lgt lgtVar2 = new lgt(imiVar4, to6Var, (byte) 24);
                        wceVar.R0(lgtVar2);
                        obj6 = lgtVar2;
                    } else {
                        lgt lgtVar3 = new lgt(imiVar4, to6Var, (byte) 24);
                        wceVar.R0(lgtVar3);
                        obj6 = lgtVar3;
                    }
                    Function1 function17 = (Function1) obj6;
                    if (i11 == 256) {
                        c = 1;
                    } else {
                        c = b;
                    }
                    Object objO14 = wceVar.o0();
                    obj7 = objO14;
                    if (c == 0) {
                        bq5 bq5Var2 = new bq5(function1, uhlVar, (byte) 9);
                        wceVar.R0(bq5Var2);
                        obj7 = bq5Var2;
                    } else {
                        bq5 bq5Var3 = new bq5(function1, uhlVar, (byte) 9);
                        wceVar.R0(bq5Var3);
                        obj7 = bq5Var3;
                    }
                    Function0 function18 = (Function0) obj7;
                    if (i12 != 16384) {
                        c2 = 1;
                    } else {
                        c2 = 1;
                    }
                    objO1 = wceVar.o0();
                    if (c2 == 0) {
                        i3 = i11;
                        vau vauVar4 = new vau(0, imiVar, imi.class, "onRecentlyViewedEmptyCtaClick", "onRecentlyViewedEmptyCtaClick()V", 0, (byte) 23);
                        imiVar3 = imiVar;
                        wceVar.R0(vauVar4);
                        objO1 = vauVar4;
                    } else {
                        i3 = i11;
                        vau vauVar5 = new vau(0, imiVar, imi.class, "onRecentlyViewedEmptyCtaClick", "onRecentlyViewedEmptyCtaClick()V", 0, (byte) 23);
                        imiVar3 = imiVar;
                        wceVar.R0(vauVar5);
                        objO1 = vauVar5;
                    }
                    Function0 function19 = (Function0) ((dfh) objO1);
                    l7lVar = l7lVar2;
                    o7l o7lVarD3 = phw.d(l7lVar, 1.0f);
                    mx8 mx8Var2 = zfx.a;
                    o7l o7lVarO2 = o41.O(yg8.n(o7lVarD3, py8.d.d(wceVar), bb20.k));
                    i2 = i12;
                    pk5Var = pk5Var4;
                    ?? r9 = b;
                    function6 = function1;
                    lwi.v(g1sVar, function15, function16, function17, function18, function19, o7lVarO2, wceVar, 0);
                    ?? r15 = wceVar;
                    r15.w(r9);
                    r7 = r9;
                    r13 = r15;
                } else {
                    uhlVar = uhlVar3;
                    imiVar3 = imiVar4;
                    function6 = function1;
                    i2 = i12;
                    pk5Var = pk5Var5;
                    l7lVar = l7lVar2;
                    i3 = i11;
                    r7 = 0;
                    wceVar.F0(1753114756);
                    wceVar.w(false);
                    r13 = wceVar;
                }
                final byte b4 = 1;
                r13.w(true);
                ?? r11 = r10 != CollectionsKt.U(tfgVar) ? 1 : r7;
                int i15 = (i3 == 256 ? 1 : r7) | (i10 == 4 ? 1 : r7);
                Object objO15 = r13.o0();
                if (i15 != 0 || objO15 == pk5Var) {
                    tfgVar2 = tfgVar;
                    ngr ngrVar = new ngr(function6, tfgVar2, (byte) 22);
                    r13.R0(ngrVar);
                    obj3 = ngrVar;
                } else {
                    tfgVar2 = tfgVar;
                    obj3 = objO15;
                }
                yg8.b(r7, r7, r13, (Function0) obj3, r11);
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                ?? r16 = (i2 == 16384 || r13.j(imiVar3)) ? 1 : r7;
                Object objO16 = r13.o0();
                Object obj12 = objO16;
                if (r16 != 0 || objO16 == pk5Var) {
                    final uhl uhlVar6 = uhlVar;
                    Function0 function20 = new Function0() { // from class: gou
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b5 = b4;
                            uhl uhlVar7 = uhlVar6;
                            imi imiVar5 = imiVar3;
                            switch (b5) {
                                case 0:
                                    imiVar5.o.l(null);
                                    uhlVar7.setValue(Boolean.FALSE);
                                    break;
                                default:
                                    imiVar5.o.l(null);
                                    uhlVar7.setValue(Boolean.FALSE);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    r13.R0(function20);
                    obj12 = function20;
                }
                yg8.b(r7, r7, r13, (Function0) obj12, zBooleanValue);
                ?? r17 = i8 == 2048 ? 1 : r7;
                Object objO17 = r13.o0();
                if (r17 != 0 || objO17 == pk5Var) {
                    i4 = i2;
                    pk5Var2 = pk5Var;
                    z5 = z8;
                    r10 = r7 == true ? 1 : 0;
                    nquVar6 = r10;
                    imiVar2 = imiVar;
                    vauVar = new vau(0, iouVar, iou.class, "onBackClick", "onBackClick()V", 0, (byte) 21);
                    r13.R0(vauVar);
                } else {
                    imiVar2 = imiVar3;
                    i4 = i2;
                    z5 = z8;
                    pk5Var2 = pk5Var;
                    r10 = r7;
                    vauVar = objO17;
                    nquVar6 = nquVar8;
                }
                yg8.b(r10, r10, r13, (Function0) ((dfh) vauVar), z5);
                z6 = z2;
                function7 = function4;
                yg8.b((i7 >> 21) & 126, r10, r13, function7, z6);
                if (((Boolean) uhlVar4.getValue()).booleanValue() && nquVar6 == nquVar7) {
                    r13.F0(714412186);
                    vli vliVar = (vli) uhlVar5.getValue();
                    ?? r5 = (i4 == 16384 || r13.j(imiVar2)) ? 1 : r10;
                    Object objO18 = r13.o0();
                    if (r5 != 0 || objO18 == pk5Var2) {
                        uhlVar2 = uhlVar4;
                        lgt lgtVar4 = new lgt(imiVar2, uhlVar2, (byte) 25);
                        r13.R0(lgtVar4);
                        obj4 = lgtVar4;
                    } else {
                        uhlVar2 = uhlVar4;
                        obj4 = objO18;
                    }
                    Function1 function21 = (Function1) obj4;
                    Object objO19 = r13.o0();
                    Object obj13 = objO19;
                    if (objO19 == pk5Var2) {
                        kmt kmtVar = new kmt(uhlVar2, (byte) 2);
                        r13.R0(kmtVar);
                        obj13 = kmtVar;
                    }
                    cb60.j(vliVar, function21, (Function0) obj13, r13, 384);
                    r13.w(r10);
                } else {
                    r13.F0(714754302);
                    r13.w(r10);
                }
                nquVar3 = nquVar7;
                o7lVar2 = l7lVar;
                r12 = r13;
            }
            f6sVar.d = function5;
        }
        tfgVar2 = tfgVar;
        imiVar2 = imiVar;
        wceVar.w0();
        o7lVar2 = o7lVar;
        nquVar3 = nquVar2;
        r12 = wceVar;
        f6s f6sVarE2 = r12.E();
        if (f6sVarE2 != null) {
            final boolean z13 = z6;
            final Function0 function22 = function7;
            final imi imiVar5 = imiVar2;
            final tfg tfgVar4 = tfgVar2;
            function5 = new Function2(z, function1, nquVar, imiVar5, osuVar, lseVar, function0, function2, ncrVar, usfVar, j4yVar, jpuVar, iouVar, o7lVar2, nquVar3, function3, z13, function22, i) { // from class: eou
                public final /* synthetic */ boolean c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ nqu e;
                public final /* synthetic */ imi f;
                public final /* synthetic */ osu g;
                public final /* synthetic */ lse h;
                public final /* synthetic */ Function0 i;
                public final /* synthetic */ Function0 j;
                public final /* synthetic */ ncr k;
                public final /* synthetic */ usf l;
                public final /* synthetic */ j4y m;
                public final /* synthetic */ jpu n;
                public final /* synthetic */ iou o;
                public final /* synthetic */ o7l p;
                public final /* synthetic */ nqu q;
                public final /* synthetic */ Function1 r;
                public final /* synthetic */ boolean s;
                public final /* synthetic */ Function0 t;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj14, Object obj15) {
                    ((Integer) obj15).getClass();
                    int iI0 = p45.i0(294913);
                    hou.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, (rk5) obj14, iI0);
                    return Unit.a;
                }
            };
            f6sVar = f6sVarE2;
            f6sVar.d = function5;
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
    public static final void b(final tfg tfgVar, final boolean z, Function1 function1, nqu nquVar, final imi imiVar, final Function0 function0, final Function0 function2, final Function0 function3, final ncr ncrVar, final j4y j4yVar, final o7l o7lVar, gh5 gh5Var, rk5 rk5Var, final int i) {
        wce wceVar;
        gh5 gh5Var2;
        Object tqgVar;
        zyu zyuVar;
        int i2;
        boolean z2;
        Function1 function4 = function1;
        final nqu nquVar2 = nquVar;
        tfgVar.getClass();
        List list = tfgVar.b;
        function4.getClass();
        nquVar2.getClass();
        imiVar.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        ncrVar.getClass();
        j4yVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1311441903);
        int i3 = i | (wceVar2.h(tfgVar) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.j(function4) ? 256 : 128) | (wceVar2.f(nquVar2.ordinal()) ? 2048 : 1024) | (wceVar2.j(imiVar) ? 16384 : 8192);
        if ((i & 196608) == 0) {
            i3 |= wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i3 |= wceVar2.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i4 = i3 | (wceVar2.j(function3) ? 8388608 : 4194304);
        if ((i & 100663296) == 0) {
            i4 |= (i & 134217728) == 0 ? wceVar2.h(ncrVar) : wceVar2.j(ncrVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= wceVar2.h(j4yVar) ? 536870912 : 268435456;
        }
        if (wceVar2.t0(i4 & 1, (306783379 & i4) != 306783378)) {
            pur purVar = j4yVar.a;
            boolean zH = wceVar2.h(purVar);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new xy4(purVar, (byte) 1);
                wceVar2.R0(objO0);
            }
            nvm nvmVar = (nvm) objO0;
            boolean z3 = !j4yVar.a();
            boolean z4 = (1879048192 & i4) == 536870912;
            Object objO1 = wceVar2.o0();
            if (z4 || objO1 == pk5Var) {
                objO1 = new hm(j4yVar, null, (byte) 1);
                wceVar2.R0(objO1);
            }
            isg.k(wceVar2, nquVar2, (Function2) objO1);
            mcj.p(purVar, j4yVar.a(), ((Boolean) ((nqw) j4yVar.c).getValue()).booleanValue(), wceVar2, 0);
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarX = p45.X(ut3.J0(o7lVarD, 0.0f, y29.E, 0.0f, 0.0f, 13), nvmVar, null);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarX);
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
            wceVar = wceVar2;
            nquVar2 = nquVar;
            tb20.d(cy3.f(wceVar2, o7lVarF, ik5.d, R.string.saved), z3, mcj.d0(purVar), null, szr.K(-1242075093, wceVar2, new d97(nquVar, imiVar, function0, z, function3, ncrVar, function2)), wceVar, 24576, 8);
            int iIndexOf = list.indexOf(nquVar2);
            zyu zyuVarL = szr.L(wceVar);
            int i5 = i4 & 14;
            boolean z5 = i5 == 4;
            Object objO2 = wceVar.o0();
            if (z5 || objO2 == pk5Var) {
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new c5y(new bpy(((nqu) it.next()).getTabTitleRes())));
                }
                objO2 = isg.c0(arrayList);
                wceVar.R0(objO2);
            }
            tfg tfgVar2 = (tfg) objO2;
            Integer numValueOf = Integer.valueOf(zyuVarL.f());
            int i6 = i4 & 7168;
            boolean zH2 = (i5 == 4) | (i6 == 2048) | wceVar.h(zyuVarL);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                zyuVar = zyuVarL;
                i2 = 4;
                z2 = false;
                tqgVar = new tqg(nquVar2, tfgVar, zyuVar, null, (byte) 29);
                nquVar2 = nquVar2;
                wceVar.R0(tqgVar);
            } else {
                i2 = 4;
                zyuVar = zyuVarL;
                tqgVar = objO3;
                z2 = false;
            }
            isg.l(nquVar2, tfgVar, numValueOf, (Function2) tqgVar, wceVar);
            a0t a0tVar = a0t.r;
            o7l o7lVarV = phw.v(phw.e(l7l.b, 1.0f), 3);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarV, y29.G, y29.C);
            boolean z6 = (i6 == 2048 ? true : z2) | (i5 == i2 ? true : z2) | ((i4 & 896) == 256 ? true : z2);
            Object objO4 = wceVar.o0();
            if (z6 || objO4 == pk5Var) {
                function4 = function1;
                objO4 = new qks(tfgVar, function4, nquVar2, (byte) 9);
                wceVar.R0(objO4);
            } else {
                function4 = function1;
            }
            a0tVar.Y(tfgVar2, iIndexOf, (Function1) objO4, o7lVarG0, null, false, zyuVar, wceVar, 0, 48);
            gh5Var2 = gh5Var;
            hza.i(6, gh5Var2, wceVar, true);
        } else {
            wceVar = wceVar2;
            gh5Var2 = gh5Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final gh5 gh5Var3 = gh5Var2;
            final Function1 function5 = function4;
            f6sVarE.d = new Function2() { // from class: dou
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    hou.b(tfgVar, z, function5, nquVar2, imiVar, function0, function2, function3, ncrVar, j4yVar, o7lVar, gh5Var3, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }
}
