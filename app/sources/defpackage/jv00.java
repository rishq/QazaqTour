package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class jv00 {
    public static final tfg a = isg.H(new h3j(R.string.trip_assistant_result_loading_message_finding_trails, 2131232791), new h3j(R.string.trip_assistant_result_loading_message_analyzing_reviews, 2131232788), new h3j(R.string.trip_assistant_result_loading_message_checking_time_of_year, 2131232790), new h3j(R.string.trip_assistant_result_loading_message_accounting_preferences, 2131232787), new h3j(R.string.trip_assistant_result_loading_message_generating_schedule, 2131232789));

    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x0187  */
    /* JADX WARN: Code duplicated, block: B:60:0x0191  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void a(int i, int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        int i3;
        Function0 function1;
        int i4;
        boolean z;
        Function0 function2;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar3;
        pk5 pk5Var;
        Function0 function3;
        Object objO0;
        hqw hqwVar;
        Object objO1;
        vuh vuhVar;
        Object objO2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-354307214);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            o7lVar2 = o7lVar;
        } else if ((i & 6) == 0) {
            o7lVar2 = o7lVar;
            i3 = i | (wceVar.h(o7lVar2) ? 4 : 2);
        } else {
            o7lVar2 = o7lVar;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= wceVar.j(function1) ? 32 : 16;
            }
            i4 = i3;
            if ((i4 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                l7lVar = l7l.b;
                if (i5 != 0) {
                    o7lVar3 = l7lVar;
                } else {
                    o7lVar3 = o7lVar2;
                }
                pk5Var = qk5.a;
                if (i6 != 0) {
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new wi00((byte) 14);
                        wceVar.R0(objO2);
                    }
                    function3 = (Function0) objO2;
                } else {
                    function3 = function1;
                }
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = b.b(0);
                    wceVar.R0(objO0);
                }
                hqwVar = (hqw) objO0;
                Unit unit = Unit.a;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new j5z(hqwVar, null, (byte) 6);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, unit, (Function2) objO1);
                o7l o7lVarD = phw.d(o7lVar3, 1.0f);
                mok mokVarC = rj3.c(jy9.g, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarD);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar, mokVarC, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var4);
                zfx.b.getClass();
                x05 x05VarA = v05.a(new j42(y29.G, true, new b31((byte) 25)), jy9.p, wceVar, 48);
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
                keh.f(Integer.valueOf(hqwVar.g()), null, uq50.o0(1000, 0, null, 6), null, sm30.f, wceVar, 24960, 10);
                function2 = function3;
                jy9.r.y(new bpy(R.string.trip_assistant_result_cancel_button_text), new bpy(R.string.trip_assistant_result_cancel_button_click_label), function2, null, null, false, false, null, null, 0, 0, wceVar, (i4 << 3) & 896, 4088);
                wceVar.w(true);
                wceVar.w(true);
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                function2 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new iv00(o7lVar2, function2, i, i2);
            }
        }
        i3 |= 48;
        function1 = function0;
        i4 = i3;
        if ((i4 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar3 = l7lVar;
            } else {
                o7lVar3 = o7lVar2;
            }
            pk5Var = qk5.a;
            if (i6 != 0) {
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new wi00((byte) 14);
                    wceVar.R0(objO2);
                }
                function3 = (Function0) objO2;
            } else {
                function3 = function1;
            }
            objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqwVar = (hqw) objO0;
            Unit unit2 = Unit.a;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new j5z(hqwVar, null, (byte) 6);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit2, (Function2) objO1);
            o7l o7lVarD2 = phw.d(o7lVar3, 1.0f);
            mok mokVarC2 = rj3.c(jy9.g, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarD2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, mokVarC2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF3, wa1Var8);
            zfx.b.getClass();
            x05 x05VarA2 = v05.a(new j42(y29.G, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            keh.f(Integer.valueOf(hqwVar.g()), null, uq50.o0(1000, 0, null, 6), null, sm30.f, wceVar, 24960, 10);
            function2 = function3;
            jy9.r.y(new bpy(R.string.trip_assistant_result_cancel_button_text), new bpy(R.string.trip_assistant_result_cancel_button_click_label), function2, null, null, false, false, null, null, 0, 0, wceVar, (i4 << 3) & 896, 4088);
            wceVar.w(true);
            wceVar.w(true);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            function2 = function1;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iv00(o7lVar2, function2, i, i2);
        }
    }
}
