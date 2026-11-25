package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import java.io.File;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bj implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bj(hom homVar, o7l o7lVar, boolean z, Function0 function0, int i) {
        this.b = (byte) 18;
        this.e = homVar;
        this.f = o7lVar;
        this.c = z;
        this.d = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v19 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ?? r3;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        boolean z = this.c;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                e250.e(this.c, (pm9) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                pjf.r(this.c, (i1r) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 2:
                Set set = (Set) obj5;
                Function1 function1 = (Function1) obj3;
                Function0 function0 = (Function0) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e78.d(wceVar, phw.g(l7lVar, y29.E));
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        objO0 = new qq(function1, (byte) 2);
                        wceVar.R0(objO0);
                    }
                    Function1 function2 = (Function1) objO0;
                    boolean zH2 = wceVar.h(function1) | wceVar.j(set);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new pb(function1, set, (byte) 7);
                        wceVar.R0(objO1);
                    }
                    oy2.b(set, this.c, function2, (Function0) objO1, function0, null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 3:
                Function2 function3 = (Function2) obj5;
                iy5 iy5Var = (iy5) obj3;
                Function0 function4 = (Function0) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, y29.D, 0.0f, 0.0f, 13);
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    if (iy5Var == iy5.Garmin) {
                        wceVar2.F0(1580293020);
                        hvo.i(z, function4, wceVar2, 6);
                        r3 = 0;
                        wceVar2.w(false);
                    } else {
                        r3 = 0;
                        wceVar2.F0(1580467922);
                        wceVar2.w(false);
                    }
                    wceVar2.w(true);
                    if (function3 == null) {
                        wceVar2.F0(885492301);
                    } else {
                        wceVar2.F0(305658932);
                        function3.invoke(wceVar2, Integer.valueOf((int) r3));
                    }
                    wceVar2.w(r3);
                } else {
                    wceVar2.w0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                gn1.x(this.c, (w5x) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ml6.g((w5x) obj5, this.c, (lf7) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                kf60.p((ku4) obj5, this.c, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                c0f.j((wo9) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                j62.n((String) obj5, this.c, (Function1) obj3, (Function0) obj4, (rk5) obj, p45.i0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                oy2.j((rn5) obj5, this.c, (Function0) obj4, (sn5) obj3, (rk5) obj, p45.i0(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                hbb.b((tfg) obj5, (uab) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                gn1.o((bgb) obj5, this.c, (mf00) obj4, (ofy) obj3, (rk5) obj, p45.i0(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                fos.k((rsf) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                yqk.m((joh) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                k4q.t((gz10) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                egj.b(this.c, (a1o) obj5, (mex) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                bti.h((gvl) obj5, this.c, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case 17:
                npm npmVar = (npm) obj5;
                jom jomVar = (jom) obj4;
                t6m t6mVar = (t6m) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (!wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    wceVar3.w0();
                } else if (z) {
                    wceVar3.F0(-974283245);
                    bgm.d(npmVar, jomVar, t6mVar, wceVar3, 0);
                    wceVar3.w(false);
                } else {
                    wceVar3.F0(-974275201);
                    cqm.d(npmVar.d, wceVar3, 0);
                    wceVar3.w(false);
                }
                break;
            case 18:
                ((Integer) obj2).getClass();
                mcj.f((hom) obj5, (o7l) obj3, this.c, (Function0) obj4, (rk5) obj, p45.i0(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                qej.C((cpy) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                c8j.s((qtn) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(9));
                break;
            case 21:
                File file = (File) obj5;
                Function0 function5 = (Function0) obj4;
                Function0 function6 = (Function0) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    o7l o7lVarV = phw.v(phw.d(l7lVar, 1.0f), 3);
                    ka3 ka3Var = jy9.g;
                    mok mokVarC = rj3.c(ka3Var, false);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarV);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar2);
                    } else {
                        wceVar4.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar4, mokVarC, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar4, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar4, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar4, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar4, o7lVarF2, wa1Var4);
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    fk3 fk3Var = fk3.a;
                    o7l o7lVarA = fk3Var.a(o7lVarD, ka3Var);
                    mx8 mx8Var = zfx.a;
                    w19 w19Var = w19.d;
                    long jD = w19Var.d(wceVar4);
                    ejs ejsVar = bb20.k;
                    o7l o7lVarN = yg8.n(o7lVarA, jD, ejsVar);
                    pcg pcgVar = new pcg((Context) wceVar4.n(AndroidCompositionLocals_androidKt.b));
                    pcgVar.c = file;
                    p45.c(pcgVar.a(), uq50.d0(wceVar4, R.string.default_trail_image_content_description), o7lVarN, null, ofj.g, wceVar4, 1572864, 4024);
                    rj3.a(yg8.n(fk3Var.a(phw.d(l7lVar, 1.0f), ka3Var), w19Var.d(wceVar4), ejsVar), wceVar4, 0);
                    o7l o7lVarJ1 = ut3.J0(fk3Var.a(l7lVar, jy9.c), 0.0f, 60.0f, 0.0f, 0.0f, 13);
                    zfx.b.getClass();
                    float f = y29.G;
                    o7l o7lVarJ2 = ut3.J0(o7lVarJ1, f, 0.0f, 0.0f, 0.0f, 14);
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    v5g.f(bx8.D, a8g.SMALL, function5, uq50.d0(wceVar4, R.string.observation_close_error_content_description), uq50.d0(wceVar4, R.string.close_button_content_description), o7lVarJ2, wceVar4, 48, 0);
                    o7l o7lVarA2 = fk3Var.a(l7lVar, ka3Var);
                    x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.p, wceVar4, 48);
                    int iHashCode3 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP3 = wceVar4.p();
                    o7l o7lVarF3 = e78.F(wceVar4, o7lVarA2);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar2);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA, wa1Var);
                    h7z.f(wceVar4, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar4, wa1Var3, wceVar4, qa0Var);
                    h7z.f(wceVar4, o7lVarF3, wa1Var4);
                    hct.k.g(0, 2, wceVar4, null, f29.d);
                    vlf.u.I(new bpy(R.string.observation_loading_result), null, new uhy(3), l29.d, uiy.Size300, 0, 0, null, null, null, wceVar4, 24576, 0, 994);
                    wceVar4.w(true);
                    if (z) {
                        wceVar4.F0(421385018);
                        jy9.r.E(new bpy(R.string.observation_save_to_logbook_cta), new bpy(R.string.observation_save_to_logbook_cta), function6, ut3.J0(phw.e(ut3.H0(o41.O(fk3Var.a(l7lVar, jy9.j)), f, 0.0f, 2), 1.0f), 0.0f, 0.0f, 0.0f, 54.0f, 7), xp3.MEDIUM, false, false, null, null, 0, 0, wceVar4, 24576, 4064);
                        wceVar4.w(false);
                    } else {
                        wceVar4.F0(421918683);
                        wceVar4.w(false);
                    }
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                break;
            case 22:
                ((Integer) obj2).getClass();
                j61.H(p45.i0(1), (rk5) obj, (Function0) obj4, (Function0) obj3, (Function0) obj5, this.c);
                break;
            case 23:
                ((Integer) obj2).getClass();
                uhj.i((m1i) obj5, (cpn) obj4, this.c, (y3e) obj3, (rk5) obj, p45.i0(9));
                break;
            case 24:
                ((Integer) obj2).getClass();
                gfj.a((vn9) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                mbj.r((kzp) obj5, (gyp) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                isi.A(this.c, (Function0) obj4, (Function0) obj3, (o7l) obj5, (rk5) obj, p45.i0(1));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                qej.u((mpm) obj5, this.c, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                x5v.c((y3v) obj5, this.c, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                r9j.u((String) obj5, this.c, (Function0) obj4, (x8g) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bj(File file, Function0 function0, boolean z, Function0 function1) {
        this.b = (byte) 21;
        this.e = file;
        this.d = function0;
        this.c = z;
        this.f = function1;
    }

    public /* synthetic */ bj(Object obj, Object obj2, boolean z, Object obj3, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.d = obj2;
        this.c = z;
        this.f = obj3;
    }

    public /* synthetic */ bj(Object obj, boolean z, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.d = obj2;
        this.f = obj3;
    }

    public /* synthetic */ bj(String str, boolean z, Function1 function1, Function0 function0, int i) {
        this.b = (byte) 8;
        this.e = str;
        this.c = z;
        this.f = function1;
        this.d = function0;
    }

    public /* synthetic */ bj(Set set, boolean z, Function1 function1, Function0 function0) {
        this.b = (byte) 2;
        this.e = set;
        this.c = z;
        this.f = function1;
        this.d = function0;
    }

    public /* synthetic */ bj(Function2 function2, iy5 iy5Var, boolean z, Function0 function0) {
        this.b = (byte) 3;
        this.e = function2;
        this.f = iy5Var;
        this.c = z;
        this.d = function0;
    }

    public /* synthetic */ bj(boolean z, npm npmVar, jom jomVar, t6m t6mVar) {
        this.b = (byte) 17;
        this.c = z;
        this.e = npmVar;
        this.d = jomVar;
        this.f = t6mVar;
    }

    public /* synthetic */ bj(boolean z, Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.c = z;
        this.e = obj;
        this.d = obj2;
        this.f = obj3;
    }

    public /* synthetic */ bj(boolean z, Function0 function0, Function0 function1, Object obj, int i, byte b) {
        this.b = b;
        this.c = z;
        this.d = function0;
        this.f = function1;
        this.e = obj;
    }
}
