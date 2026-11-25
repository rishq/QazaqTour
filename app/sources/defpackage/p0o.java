package defpackage;

import java.time.LocalDate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p0o implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p0o(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.e = obj2;
        this.d = obj3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.d;
        Object obj4 = this.e;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((chg) obj5).j((bws) obj4, (Function1) obj3, (rk5) obj, p45.i0(385));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((chg) obj5).r((cws) obj4, (Function1) obj3, (rk5) obj, p45.i0(385));
                break;
            case 2:
                ((Integer) obj2).getClass();
                z7j.e((pdo) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                tho.i((hc20) obj5, (String) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                r9j.h((zjo) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ghj.h((gso) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                rzi.j((b9) obj5, (String) obj4, (f5p) obj3, (rk5) obj, p45.i0(9));
                break;
            case 7:
                String str = (String) obj5;
                yy4 yy4Var = (yy4) obj4;
                f5p f5pVar = (f5p) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                z = (iIntValue & 3) != 2;
                int i = iIntValue & 1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i, z)) {
                    zvz.f(str, yy4Var, f5pVar, null, null, wceVar, 64, 24);
                } else {
                    wceVar.w0();
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                rzi.b((g8) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                szi.h((ckp) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                p2j.l((ty) obj5, (String) obj4, (f5p) obj3, (rk5) obj, p45.i0(9));
                break;
            case 11:
                ((Integer) obj2).getClass();
                p2j.f((ny) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                ((q5p) obj5).e((k6p) obj4, (Function1) obj3, (rk5) obj, p45.i0(393));
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((elv) obj5).E((Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(385));
                break;
            case 14:
                Function0 function0 = (Function0) obj5;
                vap vapVar = (vap) obj4;
                w5x w5xVar = (w5x) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    xap xapVar = (xap) w5xVar.getValue();
                    boolean zJ = wceVar2.j(vapVar);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == pk5Var) {
                        f5p f5pVar2 = new f5p(0, vapVar, vap.class, "onDownloadClick", "onDownloadClick()V", 0, (byte) 8);
                        wceVar2.R0(f5pVar2);
                        objO0 = f5pVar2;
                    }
                    Function0 function1 = (Function0) ((dfh) objO0);
                    boolean zJ2 = wceVar2.j(vapVar);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        f5p f5pVar3 = new f5p(0, vapVar, vap.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 9);
                        wceVar2.R0(f5pVar3);
                        objO1 = f5pVar3;
                    }
                    d8j.j(xapVar, function0, function1, (Function0) ((dfh) objO1), wceVar2, 8);
                } else {
                    wceVar2.w0();
                }
                break;
            case 15:
                ((Integer) obj2).getClass();
                s9j.e((gkp) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 16:
                String str2 = (String) obj5;
                yy4 yy4Var2 = (yy4) obj4;
                Function0 function2 = (Function0) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                z = (iIntValue3 & 3) != 2;
                int i2 = iIntValue3 & 1;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(i2, z)) {
                    zvz.f(str2, yy4Var2, function2, null, null, wceVar3, 64, 24);
                } else {
                    wceVar3.w0();
                }
                break;
            case 17:
                ((Integer) obj2).getClass();
                baj.f((g1g) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                afp.d((b9p) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                afp.a((Integer) obj5, (Double) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                zfj.i((meq) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                thj.h((bqp) obj5, (String) obj4, (f5p) obj3, (rk5) obj, p45.i0(9));
                break;
            case 22:
                String str3 = (String) obj5;
                yy4 yy4Var3 = (yy4) obj4;
                f5p f5pVar4 = (f5p) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                z = (iIntValue4 & 3) != 2;
                int i3 = iIntValue4 & 1;
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(i3, z)) {
                    zvz.f(str3, yy4Var3, f5pVar4, null, null, wceVar4, 64, 24);
                } else {
                    wceVar4.w0();
                }
                break;
            case 23:
                ((Integer) obj2).getClass();
                thj.a((vpp) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                aij.c((tfg) obj5, (String) obj4, (njp) obj3, (rk5) obj, p45.i0(385));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                String str4 = (String) obj5;
                yiy yiyVar = (yiy) obj4;
                Function1 function3 = (Function1) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    woy woyVar = new woy(str4);
                    boolean zH = wceVar5.h(function3);
                    Object objO2 = wceVar5.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new s5p(function3, (byte) 5);
                        wceVar5.R0(objO2);
                    }
                    vlfVar.z(woyVar, yiyVar, null, null, null, 0, 0, (Function2) objO2, null, null, wceVar5, 0, 1916);
                } else {
                    wceVar5.w0();
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                t2j.k((r3c) obj5, (Function0) obj4, (vi7) obj3, (rk5) obj, p45.i0(9));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                pgj.f((ayp) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                ((n93) obj5).f((LocalDate) obj4, (Function0) obj3, (rk5) obj, p45.i0(385));
                break;
            default:
                ((Integer) obj2).getClass();
                tsi.m((String) obj5, (String) obj4, (tfg) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ p0o(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.e = obj2;
        this.d = obj3;
    }

    public /* synthetic */ p0o(Object obj, Function1 function1, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = function1;
        this.e = o7lVar;
    }
}
