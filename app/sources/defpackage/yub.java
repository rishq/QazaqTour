package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.shared.tooltips.domain.Tooltip;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yub {
    /* JADX WARN: Code duplicated, block: B:268:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:269:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:273:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:275:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:280:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:284:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:285:0x0500  */
    /* JADX WARN: Code duplicated, block: B:288:0x0539  */
    /* JADX WARN: Code duplicated, block: B:289:0x053d  */
    public static final void a(final r3c r3cVar, final wvb wvbVar, final yho yhoVar, final uor uorVar, final huj hujVar, final ugb ugbVar, final w5x w5xVar, final boolean z, final boolean z2, final pm9 pm9Var, final bpy bpyVar, final d4y d4yVar, final dhb dhbVar, final boolean z3, final boolean z4, final r5w r5wVar, final z7b z7bVar, final Function0 function0, final Function0 function1, final Function1 function2, final boolean z5, final p8o p8oVar, final ygz ygzVar, final ybb ybbVar, final acb acbVar, final ybb ybbVar2, final Function0 function3, final boolean z6, final Function1 function4, final uu1 uu1Var, final Function0 function5, final Function1 function6, rk5 rk5Var, final int i, final int i2) {
        int i3;
        wce wceVar;
        wa1 wa1Var;
        wce wceVar2;
        l7l l7lVar;
        boolean z7;
        boolean z8;
        wa1 wa1Var2;
        qa0 qa0Var;
        boolean z9;
        boolean z10;
        pk5 pk5Var;
        int i4;
        wvb wvbVar2;
        Object objB;
        r5w r5wVar2;
        boolean z11;
        boolean z12;
        Object objO0;
        f7w f7wVar;
        f7w f7wVar2;
        boolean z13;
        uvb uvbVar;
        r3cVar.getClass();
        wvbVar.getClass();
        hujVar.getClass();
        ugbVar.getClass();
        w5xVar.getClass();
        pm9Var.getClass();
        d4yVar.getClass();
        r5wVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        p8oVar.getClass();
        ygzVar.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-429665722);
        int i5 = (wceVar3.j(r3cVar) ? 4 : 2) | i | (wceVar3.h(wvbVar) ? 32 : 16) | (wceVar3.h(yhoVar) ? 256 : 128) | (wceVar3.h(uorVar) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i5 |= (i & 32768) == 0 ? wceVar3.h(hujVar) : wceVar3.j(hujVar) ? 16384 : 8192;
        }
        int i6 = i & 196608;
        int i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i6 == 0) {
            i5 |= wceVar3.h(ugbVar) ? 131072 : 65536;
        }
        int i8 = i5 | (wceVar3.h(w5xVar) ? 1048576 : 524288) | (wceVar3.i(z) ? 8388608 : 4194304) | (wceVar3.i(z2) ? 67108864 : 33554432) | (wceVar3.h(pm9Var) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar3.h(bpyVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar3.j(d4yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar3.h(dhbVar) : wceVar3.j(dhbVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar3.i(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar3.i(z4) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i3 |= (i2 & 262144) == 0 ? wceVar3.h(r5wVar) : wceVar3.j(r5wVar) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= wceVar3.j(z7bVar) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= wceVar3.j(function0) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= wceVar3.j(function1) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= wceVar3.j(function2) ? 536870912 : 268435456;
        }
        int i9 = i3;
        int i10 = 64 | (wceVar3.i(z5) ? 4 : 2) | (wceVar3.j(p8oVar) ? 32 : 16) | (wceVar3.h(ygzVar) ? 256 : 128) | (wceVar3.j(ybbVar) ? 2048 : 1024) | (wceVar3.j(acbVar) ? 16384 : 8192);
        if (wceVar3.j(ybbVar2)) {
            i7 = 131072;
        }
        int i11 = i10 | i7 | (wceVar3.j(function3) ? 1048576 : 524288) | (wceVar3.i(z6) ? 8388608 : 4194304) | (wceVar3.j(function4) ? 67108864 : 33554432) | (wceVar3.j(uu1Var) ? 536870912 : 268435456);
        if (wceVar3.t0(i8 & 1, ((i8 & 306783379) == 306783378 && (i9 & 306783379) == 306783378 && (i11 & 306783379) == 306783378 && (((wceVar3.j(function5) ? (char) 4 : (char) 2) | (wceVar3.j(function6) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            vvb vvbVar = wvbVar instanceof vvb ? (vvb) wvbVar : null;
            float f = (vvbVar == null && yhoVar == null && (uorVar == null || !uorVar.b) && !z6) ? y29.E : 0.0f;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var3 = ik5.g;
            h7z.f(wceVar3, mokVarC, wa1Var3);
            wa1 wa1Var4 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var5 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var5);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar3, qa0Var2);
            wa1 wa1Var6 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var6);
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, jy9.o, wceVar3, 0);
            int iHashCode2 = Long.hashCode(wceVar3.T);
            q2q q2qVarP2 = wceVar3.p();
            o7l o7lVarF2 = e78.F(wceVar3, l7lVar2);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(vuhVar);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, wa1Var3);
            h7z.f(wceVar3, q2qVarP2, wa1Var4);
            u.A(iHashCode2, wceVar3, wa1Var5, wceVar3, qa0Var2);
            h7z.f(wceVar3, o7lVarF2, wa1Var6);
            boolean z14 = r3cVar.r;
            fk3 fk3Var = fk3.a;
            y05 y05Var = y05.a;
            if (z14) {
                wa1Var = wa1Var3;
                wceVar2 = wceVar3;
                l7lVar = l7lVar2;
                z7 = true;
                z8 = false;
                wa1Var2 = wa1Var4;
                qa0Var = qa0Var2;
                wceVar2.F0(1403435136);
                wceVar2.w(false);
            } else {
                wceVar3.F0(1399677626);
                boolean z15 = vvbVar != null;
                boolean z16 = ((i8 & 57344) == 16384 || ((i8 & 32768) != 0 && wceVar3.h(hujVar))) | ((i8 & 14) == 4 || wceVar3.h(r3cVar));
                int i12 = i8 & SyslogConstants.LOG_ALERT;
                boolean zI = z16 | (i12 == 32) | ((i8 & 458752) == 131072) | wceVar3.i(z15);
                Object objO1 = wceVar3.o0();
                pk5 pk5Var2 = qk5.a;
                if (zI || objO1 == pk5Var2) {
                    pk5Var = pk5Var2;
                    i4 = 0;
                    wvbVar2 = wvbVar;
                    objB = pqw.b(new qd1((Object) hujVar, (Object) wvbVar, (Object) r3cVar, z15, (Object) ugbVar, (byte) 2));
                    wceVar3.R0(objB);
                } else {
                    pk5Var = pk5Var2;
                    objB = objO1;
                    i4 = 0;
                    wvbVar2 = wvbVar;
                }
                w5x w5xVar2 = (w5x) objB;
                o7l o7lVarJ0 = ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, f, 7);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar3, i4);
                int iHashCode3 = Long.hashCode(wceVar3.T);
                q2q q2qVarP3 = wceVar3.p();
                o7l o7lVarF3 = e78.F(wceVar3, o7lVarJ0);
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                wa1Var = wa1Var3;
                h7z.f(wceVar3, iduVarA, wa1Var);
                h7z.f(wceVar3, q2qVarP3, wa1Var4);
                u.A(iHashCode3, wceVar3, wa1Var5, wceVar3, qa0Var2);
                h7z.f(wceVar3, o7lVarF3, wa1Var6);
                mok mokVarC2 = rj3.c(ka3Var, false);
                int iHashCode4 = Long.hashCode(wceVar3.T);
                q2q q2qVarP4 = wceVar3.p();
                o7l o7lVarF4 = e78.F(wceVar3, l7lVar2);
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, mokVarC2, wa1Var);
                h7z.f(wceVar3, q2qVarP4, wa1Var4);
                u.A(iHashCode4, wceVar3, wa1Var5, wceVar3, qa0Var2);
                h7z.f(wceVar3, o7lVarF4, wa1Var6);
                Object objO2 = wceVar3.o0();
                pk5 pk5Var3 = pk5Var;
                if (objO2 == pk5Var3) {
                    objO2 = new gxs(z7bVar);
                    wceVar3.R0(objO2);
                }
                gxs gxsVar = (gxs) objO2;
                if ((i9 & 458752) != 131072) {
                    r5wVar2 = r5wVar;
                    boolean z17 = (i9 & 262144) != 0 && wceVar3.h(r5wVar2);
                    if (i12 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z17 | z11;
                    objO0 = wceVar3.o0();
                    if (z12 || objO0 == pk5Var3) {
                        f7wVar = r5wVar2.a;
                        f7wVar2 = f7w.Collapsed;
                        if (f7wVar != f7wVar2 && r5wVar2.b == f7wVar2 && (wvbVar2 instanceof uvb)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objO0 = Boolean.valueOf(z13);
                        wceVar3.R0(objO0);
                    }
                    boolean zBooleanValue = ((Boolean) objO0).booleanValue();
                    rgb.c((vgb) w5xVar2.getValue(), gxsVar, phw.e(fk3Var.a(l7lVar2, jy9.i), 1.0f), wceVar3, 0);
                    o7l o7lVarT = e78.T(fk3Var.a(l7lVar2, jy9.j), "animatingInteractiveParkComponent");
                    if (wvbVar2 instanceof uvb) {
                        uvbVar = (uvb) wvbVar2;
                    } else {
                        uvbVar = null;
                    }
                    wa1Var2 = wa1Var4;
                    l7lVar = l7lVar2;
                    qa0Var = qa0Var2;
                    hvo.a(uvbVar, zBooleanValue, function2, o7lVarT, wceVar3, (i9 >> 21) & 896);
                    o7l o7lVarA = fk3Var.a(l7lVar, jy9.k);
                    x05 x05VarA2 = v05.a(g42Var, jy9.q, wceVar3, 48);
                    int iHashCode5 = Long.hashCode(wceVar3.T);
                    q2q q2qVarP5 = wceVar3.p();
                    o7l o7lVarF5 = e78.F(wceVar3, o7lVarA);
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA2, wa1Var);
                    h7z.f(wceVar3, q2qVarP5, wa1Var2);
                    u.A(iHashCode5, wceVar3, wa1Var5, wceVar3, qa0Var);
                    h7z.f(wceVar3, o7lVarF5, wa1Var6);
                    j740.b(y05Var, ((Boolean) w5xVar.getValue()).booleanValue(), null, null, null, null, szr.K(1350721301, wceVar3, new y3e() { // from class: vub
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar4 = (wce) rk5Var2;
                            if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                zfx.b.getClass();
                                pjf.j(z, z2, pm9Var, bpyVar, function0, function1, ut3.J0(l7l.b, 0.0f, 0.0f, 32.0f, y29.E, 3), wceVar4, 0);
                            } else {
                                wceVar4.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar3, 1572870, 30);
                    wceVar2 = wceVar3;
                    z7 = true;
                    wceVar2.w(true);
                    wceVar2.w(true);
                    wceVar2.w(true);
                    z8 = false;
                    wceVar2.w(false);
                } else {
                    r5wVar2 = r5wVar;
                }
                if (i12 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z17 | z11;
                objO0 = wceVar3.o0();
                if (z12) {
                    f7wVar = r5wVar2.a;
                    f7wVar2 = f7w.Collapsed;
                    if (f7wVar != f7wVar2) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    objO0 = Boolean.valueOf(z13);
                    wceVar3.R0(objO0);
                } else {
                    f7wVar = r5wVar2.a;
                    f7wVar2 = f7w.Collapsed;
                    if (f7wVar != f7wVar2) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    objO0 = Boolean.valueOf(z13);
                    wceVar3.R0(objO0);
                }
                boolean zBooleanValue2 = ((Boolean) objO0).booleanValue();
                rgb.c((vgb) w5xVar2.getValue(), gxsVar, phw.e(fk3Var.a(l7lVar2, jy9.i), 1.0f), wceVar3, 0);
                o7l o7lVarT2 = e78.T(fk3Var.a(l7lVar2, jy9.j), "animatingInteractiveParkComponent");
                if (wvbVar2 instanceof uvb) {
                    uvbVar = (uvb) wvbVar2;
                } else {
                    uvbVar = null;
                }
                wa1Var2 = wa1Var4;
                l7lVar = l7lVar2;
                qa0Var = qa0Var2;
                hvo.a(uvbVar, zBooleanValue2, function2, o7lVarT2, wceVar3, (i9 >> 21) & 896);
                o7l o7lVarA2 = fk3Var.a(l7lVar, jy9.k);
                x05 x05VarA3 = v05.a(g42Var, jy9.q, wceVar3, 48);
                int iHashCode6 = Long.hashCode(wceVar3.T);
                q2q q2qVarP6 = wceVar3.p();
                o7l o7lVarF6 = e78.F(wceVar3, o7lVarA2);
                wceVar3.J0();
                if (wceVar3.S) {
                    wceVar3.o(vuhVar);
                } else {
                    wceVar3.U0();
                }
                h7z.f(wceVar3, x05VarA3, wa1Var);
                h7z.f(wceVar3, q2qVarP6, wa1Var2);
                u.A(iHashCode6, wceVar3, wa1Var5, wceVar3, qa0Var);
                h7z.f(wceVar3, o7lVarF6, wa1Var6);
                j740.b(y05Var, ((Boolean) w5xVar.getValue()).booleanValue(), null, null, null, null, szr.K(1350721301, wceVar3, new y3e() { // from class: vub
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((od1) obj).getClass();
                        wce wceVar4 = (wce) rk5Var2;
                        if (wceVar4.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                            zfx.b.getClass();
                            pjf.j(z, z2, pm9Var, bpyVar, function0, function1, ut3.J0(l7l.b, 0.0f, 0.0f, 32.0f, y29.E, 3), wceVar4, 0);
                        } else {
                            wceVar4.w0();
                        }
                        return Unit.a;
                    }
                }), wceVar3, 1572870, 30);
                wceVar2 = wceVar3;
                z7 = true;
                wceVar2.w(true);
                wceVar2.w(true);
                wceVar2.w(true);
                z8 = false;
                wceVar2.w(false);
            }
            if (vvbVar == null) {
                wceVar2.F0(1403517875);
                mok mokVarC3 = rj3.c(ka3Var, z8);
                int iHashCode7 = Long.hashCode(wceVar2.N());
                q2q q2qVarP7 = wceVar2.p();
                o7l o7lVarF7 = e78.F(wceVar2, l7lVar);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVarC3, wa1Var);
                h7z.f(wceVar2, q2qVarP7, wa1Var2);
                u.A(iHashCode7, wceVar2, wa1Var5, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF7, wa1Var6);
                float f2 = y29.D;
                l7l l7lVar3 = l7lVar;
                wce wceVar4 = wceVar2;
                z9 = true;
                int i13 = i8 >> 3;
                int i14 = i11 >> 6;
                waj.g(yhoVar, uorVar, ybbVar2, function3, ut3.J0(l7lVar3, f2, 0.0f, f2, f2, 2), z6, wceVar4, (i13 & 896) | (i13 & SyslogConstants.LOG_ALERT) | 6 | (i14 & 7168) | (i14 & 57344) | (3670016 & (i11 >> 3)));
                q2j.F(a.c(Tooltip.Explore.TapPins.INSTANCE), phw.e(fk3Var.a(l7lVar3, jy9.j), 1.0f), z3, wceVar4, ((i9 >> 3) & 896) | 6, 0);
                wceVar2 = wceVar4;
                wceVar2.w(true);
                z10 = false;
                wceVar2.w(false);
            } else {
                z9 = z7;
                z10 = z8;
                wceVar2.F0(1404545184);
                wceVar2.w(z10);
            }
            boolean z18 = vvbVar != null ? z9 : z10;
            wce wceVar5 = wceVar2;
            final vvb vvbVar2 = vvbVar;
            j740.b(y05Var, z18, null, null, null, null, szr.K(433743642, wceVar5, new y3e() { // from class: wub
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((od1) obj).getClass();
                    wce wceVar6 = (wce) rk5Var2;
                    if (wceVar6.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                        vvb vvbVar3 = vvbVar2;
                        if (vvbVar3 == null) {
                            return Unit.a;
                        }
                        p8o p8oVar2 = p8oVar;
                        boolean zJ = wceVar6.j(p8oVar2);
                        Object objO3 = wceVar6.o0();
                        pk5 pk5Var4 = qk5.a;
                        if (zJ || objO3 == pk5Var4) {
                            ux4 ux4Var = new ux4(1, p8oVar2, p8o.class, "cardClicked", "cardClicked(Lcom/alltrails/infra/trails/model/AlltrailsTrail$Identity;Ljava/lang/Integer;Z)V", 0, (byte) 6);
                            wceVar6.R0(ux4Var);
                            objO3 = ux4Var;
                        }
                        Function1 function7 = (Function1) objO3;
                        ygz ygzVar2 = ygzVar;
                        boolean zJ2 = wceVar6.j(ygzVar2);
                        Object objO4 = wceVar6.o0();
                        if (zJ2 || objO4 == pk5Var4) {
                            ux4 ux4Var2 = new ux4(1, ygzVar2, ygz.class, "favoriteIconClicked", "favoriteIconClicked(Lcom/alltrails/infra/trails/model/AlltrailsTrail$Identity;Ljava/lang/Integer;Z)V", 0, (byte) 7);
                            wceVar6.R0(ux4Var2);
                            objO4 = ux4Var2;
                        }
                        Function1 function8 = (Function1) objO4;
                        boolean zJ3 = wceVar6.j(ygzVar2);
                        Object objO5 = wceVar6.o0();
                        if (zJ3 || objO5 == pk5Var4) {
                            ux4 ux4Var3 = new ux4(1, ygzVar2, ygz.class, "mapDownloadIconClicked", "mapDownloadIconClicked-pZ71gJ4(Lcom/alltrails/model/MapIdentifier;Ljava/lang/Integer;Lcom/alltrails/explore/search/domain/park/ParkCanonicalId;)V", 0, (byte) 8);
                            wceVar6.R0(ux4Var3);
                            objO5 = ux4Var3;
                        }
                        Function1 function9 = (Function1) objO5;
                        function7.getClass();
                        function8.getClass();
                        function9.getClass();
                        Function0 function10 = function5;
                        function10.getClass();
                        Function1 function11 = function6;
                        function11.getClass();
                        Object objO6 = wceVar6.o0();
                        if (objO6 == pk5Var4) {
                            wxs wxsVar = new wxs(uu1Var, function7, function8, function9, ybbVar, function10, function11);
                            wceVar6.R0(wxsVar);
                            objO6 = wxsVar;
                        }
                        sao.b(vvbVar3, d4yVar, dhbVar, z5, (wxs) objO6, acbVar, function4, z4, null, wceVar6, 0);
                    } else {
                        wceVar6.w0();
                    }
                    return Unit.a;
                }
            }), wceVar5, 1572870, 30);
            wceVar = wceVar5;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: xub
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    yub.a(r3cVar, wvbVar, yhoVar, uorVar, hujVar, ugbVar, w5xVar, z, z2, pm9Var, bpyVar, d4yVar, dhbVar, z3, z4, r5wVar, z7bVar, function0, function1, function2, z5, p8oVar, ygzVar, ybbVar, acbVar, ybbVar2, function3, z6, function4, uu1Var, function5, function6, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }
}
