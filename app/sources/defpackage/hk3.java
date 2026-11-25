package defpackage;

import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import java.io.File;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hk3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hk3(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006f  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ehu ehuVar;
        Object next;
        ehu ehuVar2;
        byte b = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                gh5 gh5Var = (gh5) obj4;
                ik3 ik3Var = (ik3) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gh5Var.invoke(ik3Var, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                oie.p((File) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                na4 na4Var = (na4) obj4;
                y3e y3eVar = (y3e) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarF0 = ut3.F0(l7l.b, na4Var.m572getPaddingD9Ej5fM());
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarF0);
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
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    y3eVar.invoke(fk3.a, wceVar2, 6);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                ((y94) obj4).c((String) obj3, (rk5) obj, p45.i0(55));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                aa4.c((x8g) obj4, (String) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                cb60.a((uh) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                ta20.c((jf4) obj4, (o7l) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                nn1.d((qrw) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                cd2.n((Integer) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                doj.c((uoy) obj4, (x1a) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                ((chg) obj4).l((o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                wx4.e((bw4) obj4, (pw4) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                wx4.b((ex4) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 13:
                cls clsVar = (cls) obj3;
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                ((Unit) obj).getClass();
                element.getClass();
                int i = clsVar.b;
                clsVar.b = i + 1;
                ((CoroutineContext[]) obj4)[i] = element;
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                oie.i((ln5) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                c0f.e((to5) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                sao.h((ea9) obj4, (nz5) obj3, (rk5) obj, p45.i0(65));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                sao.e((ba9) obj4, (nz5) obj3, (rk5) obj, p45.i0(65));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                ((jj6) obj4).a((ij6) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                ((nk6) obj4).i((tfg) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 20:
                String str = (String) obj4;
                dp6 dp6Var = (dp6) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    bb20.b(str, null, new ioy(dp6Var.getTextColor().a(wceVar3, 0).a, roy.g(13), grd.d, null, h39.d, roy.l(4294967296L, 0.025f), null, 0, roy.l(8589934592L, 1.5f), null, null, 0, 16645912), null, 0, false, 0, 0, null, wceVar3, 0, 1018);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                ml6.k((fs6) obj4, (o7l) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                v5g.l((uy6) obj4, (uad) obj3, (rk5) obj, p45.i0(73));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                ((g37) obj4).e((f47) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                sao.t((onx) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                int i2 = CustomRouteEditorActivity.z;
                ((CustomRouteEditorActivity) obj4).s((poh) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                cm60.h((di7) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                bpy bpyVar = (bpy) obj4;
                ehu ehuVar3 = (ehu) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    vlf.u.J(bpyVar, null, null, null, ehuVar3.getStyle(), 0, 0, null, null, null, wceVar4, 0, 1006);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                tfg tfgVar = (tfg) obj4;
                f8x f8xVar = (f8x) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    Iterator it = tfgVar.b.iterator();
                    while (it.hasNext()) {
                        gn1.t((uj7) it.next(), f8xVar, wceVar5, 0);
                    }
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            default:
                bpy bpyVar2 = (bpy) obj4;
                fhx fhxVar = (fhx) obj;
                fhxVar.getClass();
                long j = ((b96) obj2).a;
                if (b96.d(j)) {
                    Iterator<E> it2 = ehu.getEntries().iterator();
                    do {
                        if (it2.hasNext()) {
                            next = it2.next();
                            ehuVar2 = (ehu) next;
                        } else {
                            next = null;
                        }
                        ehuVar = (ehu) next;
                        if (ehuVar == null) {
                            ehuVar = (ehu) CollectionsKt.d0(ehu.getEntries());
                        }
                    } while (((znk) CollectionsKt.U(fhxVar.j(ehuVar2, new gh5(true, -2033170385, new hk3(bpyVar2, ehuVar2, (byte) 27))))).S(e96.b(0, 0, 0, 0, 15)).b > b96.h(j));
                    ehuVar = (ehu) next;
                    if (ehuVar == null) {
                        ehuVar = (ehu) CollectionsKt.d0(ehu.getEntries());
                    }
                } else {
                    ehuVar = (ehu) CollectionsKt.U(ehu.getEntries());
                }
                jdq jdqVarS = ((znk) CollectionsKt.U(fhxVar.j(hhx.Placement, new gh5(true, -496452654, new x87(ehuVar, obj3, bpyVar2, (byte) 4))))).S(j);
                return ook.w0(fhxVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 5));
        }
    }

    public /* synthetic */ hk3(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
