package defpackage;

import com.alltrails.alltrails.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s3n implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;

    public /* synthetic */ s3n(o7l o7lVar, byte b) {
        this.b = b;
        this.c = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        o7l o7lVar = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                isi.o(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVar);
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
                    vlf vlfVar = vlf.u;
                    bpy bpyVar = new bpy(R.string.permission_prompt_camera_required);
                    riy riyVar = riy.Size300;
                    mx8 mx8Var = zfx.a;
                    vlfVar.y(bpyVar, null, new uhy(3), l29.d, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
                    zfx.b.getClass();
                    vlfVar.I(jwo.g(l7lVar, y29.C, wceVar, R.string.observation_camera_not_available_only_upload), ut3.H0(l7lVar, y29.D, 0.0f, 2), new uhy(3), o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 992);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                j61.r(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                tho.e(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                r9j.i(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 5:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                jy9 jy9Var = jy9.G;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarF0 = ut3.F0(phw.e(o7lVar, 1.0f), yg8.w(wceVar2, R.dimen.space_16));
                    j42 j42Var = new j42(20.0f, true, new b31((byte) 25));
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar2, 0);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar2, x05VarA2, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar2, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar2, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                    bx9 bx9Var = biw.a;
                    jy9Var.F(phw.e(phw.g(l7lVar, yg8.w(wceVar2, R.dimen.space_16)), 0.8f), 0.0f, false, wceVar2, 0, 6);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    x05 x05VarA3 = v05.a(new j42(yg8.w(wceVar2, R.dimen.space_12), true, new b31((byte) 25)), ia3Var, wceVar2, 0);
                    int iHashCode3 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, o7lVarE);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA3, wa1Var);
                    h7z.f(wceVar2, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF3, wa1Var4);
                    wceVar2.F0(-1721156601);
                    ArrayList arrayList = new ArrayList(5);
                    for (int i = 0; i < 5; i++) {
                        jy9Var.F(phw.e(phw.g(l7lVar, yg8.w(wceVar2, R.dimen.space_8)), 1.0f), 0.0f, false, wceVar2, 0, 6);
                        arrayList.add(Unit.a);
                    }
                    jwo.r(wceVar2, false, true, true);
                } else {
                    wceVar2.w0();
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                rzi.c(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                p2j.g(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                s2j.p(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                u2j.i(o7lVar, (rk5) obj, p45.i0(7));
                break;
            case 10:
                ((Integer) obj2).getClass();
                r9j.l(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                baj.h(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                waj.n(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                mbj.p(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                thj.b(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                tsi.l(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                s9j.r(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                s9j.p(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                mbj.q(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                gfj.k(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                pgj.d(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                h1q.k(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                t2j.s(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                str.c(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                qej.t(o7lVar, (rk5) obj, p45.i0(7));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                zfj.q(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                pgj.m(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                qri.m(o7lVar, (rk5) obj, p45.i0(1));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                bti.q(o7lVar, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                bti.e(o7lVar, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ s3n(o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = o7lVar;
    }
}
