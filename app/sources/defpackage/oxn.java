package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.infra.deeplink.navtypes.CameraEntryPoint;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class oxn {
    public static final void a(final dol dolVar, final ywn ywnVar, final emn emnVar, final htn htnVar, final wpn wpnVar, final jrn jrnVar, final boolean z, final h44 h44Var, final Function0 function0, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function0 function5, int i, rk5 rk5Var, final int i2, final int i3, final int i4) {
        int i5;
        Function1 function6;
        int i6;
        wce wceVar;
        int i7;
        dolVar.getClass();
        emnVar.getClass();
        wpnVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1204929705);
        int i8 = i2 | (wceVar2.j(dolVar) ? 4 : 2) | (wceVar2.j(ywnVar) ? 32 : 16) | (wceVar2.j(emnVar) ? 256 : 128) | (wceVar2.j(htnVar) ? 2048 : 1024) | (wceVar2.j(wpnVar) ? 16384 : 8192) | (wceVar2.j(jrnVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(h44Var) ? 8388608 : 4194304) | (wceVar2.j(function0) ? 67108864 : 33554432);
        if ((i2 & 805306368) == 0) {
            i8 |= wceVar2.j(function1) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar2.j(function2) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.j(function3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            function6 = function4;
            i5 |= wceVar2.j(function6) ? 256 : 128;
        } else {
            function6 = function4;
        }
        int i9 = i5 | (wceVar2.j(function5) ? 2048 : 1024);
        int i10 = i4 & 16384;
        if (i10 != 0) {
            i6 = i9 | 24576;
        } else {
            i6 = i9 | (wceVar2.f(i) ? 16384 : 8192);
        }
        if (wceVar2.t0(i8 & 1, ((i8 & 306783379) == 306783378 && (i6 & 9363) == 9362) ? false : true)) {
            int i11 = i10 != 0 ? 0 : i;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new s2n((byte) 28);
                wceVar2.R0(objO0);
            }
            Function1 function7 = (Function1) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new s2n((byte) 29);
                wceVar2.R0(objO1);
            }
            Function1 function8 = (Function1) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new ixn((byte) 0);
                wceVar2.R0(objO2);
            }
            Function1 function9 = (Function1) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = new ixn((byte) 1);
                wceVar2.R0(objO3);
            }
            Function1 function10 = (Function1) objO3;
            boolean zJ = ((i6 & 57344) == 16384) | ((i8 & 896) == 256 || wceVar2.j(emnVar)) | wceVar2.j(dolVar) | ((29360128 & i8) == 8388608 || wceVar2.j(h44Var)) | ((i8 & 7168) == 2048 || wceVar2.j(htnVar)) | ((234881024 & i8) == 67108864) | ((i6 & SyslogConstants.LOG_ALERT) == 32) | ((i6 & 896) == 256) | ((i6 & 7168) == 2048) | ((i8 & 57344) == 16384 || wceVar2.j(wpnVar)) | ((458752 & i8) == 131072 || wceVar2.j(jrnVar)) | ((1879048192 & i8) == 536870912) | ((i6 & 14) == 4);
            Object objO4 = wceVar2.o0();
            if (zJ || objO4 == pk5Var) {
                wceVar = wceVar2;
                final Function1 function11 = function6;
                final int i12 = i11;
                Function1 function12 = new Function1() { // from class: jxn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        vnl vnlVar = (vnl) obj;
                        vnlVar.getClass();
                        final emn emnVar2 = emnVar;
                        final dol dolVar2 = dolVar;
                        final boolean z2 = z;
                        final int i13 = i12;
                        final h44 h44Var2 = h44Var;
                        final htn htnVar2 = htnVar;
                        final Function0 function13 = function0;
                        final Function1 function14 = function3;
                        final Function1 function15 = function11;
                        final Function0 function16 = function5;
                        gh5 gh5Var = new gh5(true, 805663350, new a4e() { // from class: lxn
                            @Override // defpackage.a4e
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                nml nmlVar = (nml) obj3;
                                ((Integer) obj5).getClass();
                                ((ic1) obj2).getClass();
                                nmlVar.getClass();
                                Unit unit = Unit.a;
                                wce wceVar3 = (wce) ((rk5) obj4);
                                emn emnVar3 = emnVar2;
                                boolean zJ2 = wceVar3.j(emnVar3);
                                Object objO5 = wceVar3.o0();
                                pk5 pk5Var2 = qk5.a;
                                if (zJ2 || objO5 == pk5Var2) {
                                    objO5 = new dwn(emnVar3, (byte) 1);
                                    wceVar3.R0(objO5);
                                }
                                isg.f(unit, (Function1) objO5, wceVar3);
                                CameraEntryPoint cameraEntryPoint = ((mwn) gfj.j0(nmlVar, tos.a.b(mwn.class))).b;
                                dol dolVar3 = dolVar2;
                                boolean z3 = dolVar3.b.o() != null;
                                boolean zJ3 = wceVar3.j(dolVar3);
                                Object objO6 = wceVar3.o0();
                                if (zJ3 || objO6 == pk5Var2) {
                                    objO6 = new tj2(dolVar3, (byte) 5);
                                    wceVar3.R0(objO6);
                                }
                                Function0 function17 = (Function0) objO6;
                                htn htnVar3 = htnVar2;
                                boolean zJ4 = wceVar3.j(htnVar3) | wceVar3.j(dolVar3) | wceVar3.j(emnVar3);
                                Object objO7 = wceVar3.o0();
                                if (zJ4 || objO7 == pk5Var2) {
                                    objO7 = new psi(htnVar3, dolVar3, emnVar3, (byte) 27);
                                    wceVar3.R0(objO7);
                                }
                                Function2 function18 = (Function2) objO7;
                                Function1 function19 = function14;
                                boolean zH = wceVar3.h(function19);
                                Object objO8 = wceVar3.o0();
                                if (zH || objO8 == pk5Var2) {
                                    objO8 = new qhm(function19, (byte) 29);
                                    wceVar3.R0(objO8);
                                }
                                Function0 function20 = (Function0) objO8;
                                Function1 function21 = function15;
                                boolean zH2 = wceVar3.h(function21);
                                Object objO9 = wceVar3.o0();
                                if (zH2 || objO9 == pk5Var2) {
                                    objO9 = new hxn(function21, (byte) 0);
                                    wceVar3.R0(objO9);
                                }
                                j61.v(emnVar3, cameraEntryPoint, z2, z3, i13, h44Var2, function17, function18, function13, function20, (Function0) objO9, function16, wceVar3, 262152);
                                return unit;
                            }
                        });
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        y9a y9aVar = y9a.b;
                        uos uosVar = tos.a;
                        uq50.s(vnlVar, uosVar.b(mwn.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                        uq50.s(vnlVar, uosVar.b(rwn.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -1073394401, new bae(dolVar2, wpnVar, function15, function14, function13, function16)));
                        uq50.s(vnlVar, uosVar.b(uwn.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 1567635390, new fv1(jrnVar, function13, dolVar2, htnVar2, (byte) 12)));
                        uq50.s(vnlVar, uosVar.b(xwn.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, -86302115, new jjb(emnVar2, htnVar2, function13, dolVar2, function14, function1, function2)));
                        return Unit.a;
                    }
                };
                i7 = i12;
                wceVar.R0(function12);
                objO4 = function12;
            } else {
                i7 = i11;
                wceVar = wceVar2;
            }
            p45.h(dolVar, ywnVar, null, null, null, function7, function8, function9, function10, (Function1) objO4, wceVar, (i8 & 14) | 920125440 | (i8 & SyslogConstants.LOG_ALERT), 1084);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            i7 = i;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final int i13 = i7;
            f6sVarE.d = new Function2() { // from class: kxn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    oxn.a(dolVar, ywnVar, emnVar, htnVar, wpnVar, jrnVar, z, h44Var, function0, function1, function2, function3, function4, function5, i13, (rk5) obj, iI0, iI1, i4);
                    return Unit.a;
                }
            };
        }
    }
}
