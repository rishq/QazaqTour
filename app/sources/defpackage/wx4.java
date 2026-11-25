package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wx4 {
    static {
        isg.H(new qw4(new ex4("Rick", "Smith", "Owner", 1111L, true, true, lwi.e0("7c89b28f-4768-4178-8a2d-dc0605dc51b8")), true, tu5.a, false, true), new qw4(new ex4("Morty", "Sanchez", "", 2222L, false, false, lwi.e0("18263e37-8f58-431d-905d-7284197843d7")), false, new uu5(new apy("Follow")), false, true));
        isg.G(new qw4(new ex4("Morty", "Sanchez", "", 2222L, false, false, null), false, new uu5(new apy("Follow")), false, true));
    }

    public static final void a(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-357626758);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            float fW = yg8.w(wceVar, R.dimen.space_24);
            float fW2 = yg8.w(wceVar, R.dimen.space_24);
            float fW3 = yg8.w(wceVar, R.dimen.space_8);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(ut3.J0(l7lVar, fW, 0.0f, fW2, fW3, 2), 1.0f);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new aj(function0, (byte) 7);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(o7lVarE, true, null, null, (Function0) objO0, 14);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            vlf vlfVar = vlf.j;
            w8g w8gVar = new w8g(R.drawable.ic_denali_plus);
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, yg8.w(wceVar, R.dimen.space_16), 0.0f, 11);
            boolean z2 = i3 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new aj(function0, (byte) 8);
                wceVar.R0(objO1);
            }
            vlfVar.r(w8gVar, "Add Collaborators", "Add Collaborators", o7lVarJ0, false, null, null, null, (Function0) objO1, wceVar, 432, 240);
            vlf.u.C(new bpy(R.string.collaborators_drawer_add_collaborators), tiy.Size200, null, null, new uhy(5), null, 0, 0, null, wceVar, 48, 0, 1004);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i, (byte) 6);
        }
    }

    public static final void b(ex4 ex4Var, Function0 function0, rk5 rk5Var, int i) {
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1903492833);
        int i2 = (wceVar.h(ex4Var) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            function1 = function0;
            egc.p.x(dpy.f(ex4Var.f ? hza.d(wceVar, -399449829, R.string.collaborators_drawer_action_leave, wceVar, false) : hza.d(wceVar, -399447428, R.string.collaborators_drawer_action_remove, wceVar, false)), phw.c(l7l.b, 1.0f), null, null, function1, 0, 0, wceVar, ((i2 << 9) & 57344) | 48, 108);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(ex4Var, function1, i, (byte) 12);
        }
    }

    public static final void c(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1087132375);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 3);
        }
    }

    public static final void d(qw4 qw4Var, Function0 function0, Function0 function1, Function0 function2, pw4 pw4Var, rk5 rk5Var, int i) {
        qw4 qw4Var2;
        Function0 function3;
        boolean z;
        boolean z2;
        qw4Var.getClass();
        wu5 wu5Var = qw4Var.c;
        boolean z3 = qw4Var.b;
        ex4 ex4Var = qw4Var.a;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        pw4Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-957185520);
        int i2 = i | (wceVar.h(qw4Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.f(pw4Var.ordinal()) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            float fW = yg8.w(wceVar, R.dimen.space_8);
            float fW2 = yg8.w(wceVar, R.dimen.space_24);
            l7l l7lVar = l7l.b;
            o7l o7lVarC = b.c(ut3.G0(l7lVar, fW2, fW), false, null, null, function2, 15);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            p9q.b(ex4Var, qw2.Large.m634getImageSizeD9Ej5fM(), function2, wceVar, (i2 >> 3) & 896);
            wceVar.w(true);
            o7l o7lVarC2 = phw.c(l7lVar, 1.0f);
            ja3 ja3Var = jy9.m;
            o7l o7lVarH0 = ut3.H0(o7lVarC2.d(new tf20(ja3Var)), yg8.w(wceVar, R.dimen.space_16), 0.0f, 2);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o7l o7lVarD = o7lVarH0.d(new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarD);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlf vlfVar = vlf.u;
            String str = ex4Var.a;
            String str2 = ex4Var.c;
            vlfVar.I(new apy(String.format(uq50.d0(wceVar, R.string.user_full_name), Arrays.copyOf(new Object[]{str, ex4Var.b}, 2))), null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            int i3 = vx4.a[pw4Var.ordinal()];
            if (i3 == 1) {
                z = false;
                wceVar.F0(-101206303);
                qw4Var2 = qw4Var;
                if (qw4Var2.e) {
                    wceVar.F0(-101153696);
                    int i4 = i2 & SyslogConstants.LOG_ALERT;
                    function3 = function0;
                    b(ex4Var, function3, wceVar, i4);
                    wceVar.w(false);
                } else {
                    function3 = function0;
                    if (!z3 || ex4Var.c.length() <= 0) {
                        wceVar.F0(-100914717);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-101006973);
                        c(str2, wceVar, 0);
                        wceVar.w(false);
                    }
                }
                wceVar.w(false);
                Unit unit = Unit.a;
            } else {
                if (i3 != 2) {
                    throw yjx.p(wceVar, 550922384, false);
                }
                wceVar.F0(-100829808);
                if (!z3 || ex4Var.c.length() <= 0) {
                    z = false;
                    wceVar.F0(-100675645);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-100767901);
                    z = false;
                    c(str2, wceVar, 0);
                    wceVar.w(false);
                }
                wceVar.w(z);
                Unit unit2 = Unit.a;
                qw4Var2 = qw4Var;
                function3 = function0;
            }
            wceVar.w(true);
            if (pw4Var != pw4.ViewCollaborators || wu5Var.equals(tu5.a)) {
                boolean z4 = z;
                z2 = true;
                wceVar.F0(578629590);
                wceVar.w(z4);
            } else {
                wceVar.F0(578067405);
                o7l o7lVarD2 = phw.c(l7lVar, 1.0f).d(new tf20(ja3Var));
                x05 x05VarA3 = v05.a(g42Var, ia3Var, wceVar, 0);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarD2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA3, wa1Var);
                h7z.f(wceVar, q2qVarP4, wa1Var2);
                u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF4, wa1Var4);
                o2o.c(wu5Var, qw4Var2.d, function1, phw.b(l7lVar, 89.0f, 0.0f, 2), xp3.SMALL, wceVar, (i2 & 896) | 27648);
                z2 = true;
                wceVar.w(true);
                wceVar.w(false);
            }
            wceVar.w(z2);
        } else {
            qw4Var2 = qw4Var;
            function3 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(qw4Var2, function3, function1, function2, pw4Var, i, (byte) 3);
        }
    }

    public static final void e(bw4 bw4Var, pw4 pw4Var, rk5 rk5Var, int i) {
        wce wceVar;
        uhl uhlVarD0;
        int i2;
        bw4 bw4Var2 = bw4Var;
        bw4Var2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2059366895);
        int i3 = (wceVar2.j(bw4Var2) ? 4 : 2) | i | (wceVar2.f(pw4Var.ordinal()) ? 32 : 16);
        byte b = 1;
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            int i4 = vx4.a[pw4Var.ordinal()];
            if (i4 == 1) {
                wceVar2.F0(-928330177);
                uhlVarD0 = ut3.d0(bw4Var2.z, wceVar2, 0);
                wceVar2.w(false);
            } else {
                if (i4 != 2) {
                    throw yjx.p(wceVar2, -928333292, false);
                }
                wceVar2.F0(-928326881);
                uhlVarD0 = ut3.d0(bw4Var2.B, wceVar2, 0);
                wceVar2.w(false);
            }
            boolean zH = wceVar2.h((uw4) uhlVarD0.getValue());
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new nb4(bw4Var2, pw4Var, (byte) 5);
                wceVar2.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            uw4 uw4Var = (uw4) uhlVarD0.getValue();
            int i5 = i3 & 14;
            boolean z = i5 == 4 || wceVar2.j(bw4Var2);
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new kw4(bw4Var2, b);
                wceVar2.R0(objO1);
            }
            Function1 function2 = (Function1) objO1;
            boolean z2 = i5 == 4 || wceVar2.j(bw4Var2);
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var) {
                i2 = i5;
                jg2 jg2Var = new jg2(0, bw4Var2, bw4.class, "onAddCollaboratorsClicked", "onAddCollaboratorsClicked()V", 0, HttpConstants.CR);
                wceVar2.R0(jg2Var);
                objO2 = jg2Var;
            } else {
                i2 = i5;
            }
            Function0 function0 = (Function0) ((dfh) objO2);
            boolean z3 = i2 == 4 || wceVar2.j(bw4Var2);
            Object objO3 = wceVar2.o0();
            if (z3 || objO3 == pk5Var) {
                ft4 ft4Var = new ft4(1, bw4Var2, bw4.class, "onNewOwnerSelected", "onNewOwnerSelected-9IwX_e4(J)V", 0, (byte) 3);
                wceVar2.R0(ft4Var);
                objO3 = ft4Var;
            }
            Function1 function3 = (Function1) ((dfh) objO3);
            boolean z4 = i2 == 4 || wceVar2.j(bw4Var2);
            Object objO4 = wceVar2.o0();
            if (z4 || objO4 == pk5Var) {
                objO4 = new ux4(1, bw4Var2, bw4.class, "onConnectButtonClicked", "onConnectButtonClicked-9IwX_e4(J)Lkotlinx/coroutines/Job;", 8, (byte) 0);
                wceVar2.R0(objO4);
            }
            wceVar = wceVar2;
            f(uw4Var, function2, function1, function0, function3, (Function1) objO4, wceVar, 0);
        } else {
            bw4Var2 = bw4Var2;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(bw4Var2, pw4Var, i, (byte) 11);
        }
    }

    public static final void f(uw4 uw4Var, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function1 function4, rk5 rk5Var, int i) {
        Function1 function5;
        Function1 function6;
        Function0 function7;
        Function1 function8;
        Function1 function9;
        Iterable iterable;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1663343225);
        int i2 = (wceVar.h(uw4Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            function5 = function1;
            i2 |= wceVar.j(function5) ? 32 : 16;
        } else {
            function5 = function1;
        }
        if ((i & 384) == 0) {
            function6 = function2;
            i2 |= wceVar.j(function6) ? 256 : 128;
        } else {
            function6 = function2;
        }
        if ((i & 3072) == 0) {
            function7 = function0;
            i2 |= wceVar.j(function7) ? 2048 : 1024;
        } else {
            function7 = function0;
        }
        if ((i & 24576) == 0) {
            function8 = function3;
            i2 |= wceVar.j(function8) ? 16384 : 8192;
        } else {
            function8 = function3;
        }
        if ((196608 & i) == 0) {
            function9 = function4;
            i2 |= wceVar.j(function9) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function9 = function4;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new zhl(Boolean.TRUE);
                wceVar.R0(objO0);
            }
            zhl zhlVar = (zhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new zhl(Boolean.FALSE);
                wceVar.R0(objO1);
            }
            zhl zhlVar2 = (zhl) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            wceVar.F0(-744984904);
            if (uw4Var != null) {
                if (uw4Var instanceof rw4) {
                    iterable = y9a.b;
                } else if (uw4Var instanceof tw4) {
                    iterable = ((tw4) uw4Var).a;
                }
                Iterable iterable2 = iterable;
                ArrayList arrayList = new ArrayList(jz4.q(10, iterable2));
                Iterator it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList.add(p9q.F(((qw4) it.next()).a.d, wceVar));
                }
                wceVar.w(false);
                tfg tfgVarC0 = isg.c0(arrayList);
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new k9(uhlVar, (byte) 17);
                    wceVar.R0(objO3);
                }
                wgj.o(tfgVarC0, (Function0) objO3, wceVar, 384);
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                if ((uw4Var instanceof tw4) && zBooleanValue) {
                    zhlVar.q0(Boolean.FALSE);
                    zhlVar2.q0(Boolean.TRUE);
                }
                j740.d(zhlVar2, null, bpa.f(uq50.o0(yg8.I(wceVar, android.R.integer.config_mediumAnimTime), 0, null, 6), 2), bpa.g(uq50.o0(yg8.I(wceVar, android.R.integer.config_mediumAnimTime), 0, null, 6), 2), null, szr.K(-2017080737, wceVar, new dl4((Object) uw4Var, function5, function6, function7, function8, function9, (byte) 1)), wceVar, 196608, 18);
                j740.d(zhlVar, null, bpa.f(uq50.o0(yg8.I(wceVar, android.R.integer.config_mediumAnimTime), 0, null, 6), 2), bpa.g(uq50.o0(yg8.I(wceVar, android.R.integer.config_mediumAnimTime), 0, null, 6), 2), null, c5q.a, wceVar, 196608, 18);
            }
            k530.a();
            return;
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) uw4Var, (Object) function1, (Object) function2, (Object) function0, (Object) function3, (Object) function4, i, (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v19 */
    public static final void g(String str, pw4 pw4Var, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function1 function4, tfg tfgVar, rk5 rk5Var, int i) {
        int i2;
        Function1 function5;
        Function1 function6;
        tfg tfgVar2;
        ?? r2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1672170469);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.f(pw4Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function5 = function1;
            i2 |= wceVar.j(function5) ? 256 : 128;
        } else {
            function5 = function1;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function6 = function3;
            i2 |= wceVar.j(function6) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function6 = function3;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            tfgVar2 = tfgVar;
            i2 |= wceVar.h(tfgVar2) ? 8388608 : 4194304;
        } else {
            tfgVar2 = tfgVar;
        }
        if (wceVar.t0(i2 & 1, (i2 & 4793491) != 4793490)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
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
            h(str, wceVar, i2 & 14);
            boolean z = ((i2 & 458752) == 131072) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((57344 & i2) == 16384) | ((29360128 & i2) == 8388608) | ((i2 & 7168) == 2048) | ((3670016 & i2) == 1048576) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                r2 = 1;
                tx4 tx4Var = new tx4(pw4Var, tfgVar2, function0, function2, function4, function5, function6, (byte) 0);
                wceVar.R0(tx4Var);
                objO0 = tx4Var;
            } else {
                r2 = 1;
            }
            mri.e(0, r2, wceVar, null, (Function1) objO0);
            wceVar.w(r2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p94(str, pw4Var, function1, function2, function0, function3, function4, tfgVar, i);
        }
    }

    public static final void h(String str, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-424691751);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7l o7lVarW = phw.w(phw.e(ut3.J0(l7l.b, 0.0f, yg8.w(wceVar, R.dimen.space_8), 0.0f, 20.0f, 5), 1.0f), 2);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarW);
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
            vlf.u.y(dpy.f(str), null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dr(str, i, (byte) 3);
        }
    }
}
