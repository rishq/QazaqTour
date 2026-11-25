package defpackage;

import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import java.time.YearMonth;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c4p implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ c4p(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b;
        byte b2 = this.b;
        gj8 gj8Var = gj8.a;
        boolean z = true;
        switch (b2) {
            case 0:
                qc1 qc1Var = (qc1) obj;
                qc1Var.getClass();
                return qc1.f(qc1Var, 0, uq50.o0(400, 0, null, 6));
            case 1:
                qc1 qc1Var2 = (qc1) obj;
                qc1Var2.getClass();
                return qc1.g(qc1Var2, 1, uq50.o0(400, 0, null, 6));
            case 2:
                zs00 zs00Var = (zs00) obj;
                int i = ParkActivity.L;
                zs00Var.getClass();
                v810 v810Var = zs00Var.a;
                if (v810Var == null) {
                    b = -1;
                } else if (v810Var instanceof ucp) {
                    b = 0;
                } else {
                    b = v810Var instanceof x02 ? (byte) 1 : (byte) -2;
                }
                if (b != 0 && b != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                qc1 qc1Var3 = (qc1) obj;
                qc1Var3.getClass();
                return qc1.f(qc1Var3, 0, uq50.o0(400, 0, null, 6));
            case 4:
                qc1 qc1Var4 = (qc1) obj;
                qc1Var4.getClass();
                return qc1.g(qc1Var4, 1, uq50.o0(400, 0, null, 6));
            case 5:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 6:
                qc1 qc1Var5 = (qc1) obj;
                qc1Var5.getClass();
                return qc1.f(qc1Var5, 2, uq50.o0(400, 0, null, 6));
            case 7:
                qc1 qc1Var6 = (qc1) obj;
                qc1Var6.getClass();
                return qc1.g(qc1Var6, 3, uq50.o0(400, 0, null, 6));
            case 8:
                qc1 qc1Var7 = (qc1) obj;
                qc1Var7.getClass();
                return qc1.f(qc1Var7, 2, uq50.o0(400, 0, null, 6));
            case 9:
                qc1 qc1Var8 = (qc1) obj;
                qc1Var8.getClass();
                return qc1.g(qc1Var8, 3, uq50.o0(400, 0, null, 6));
            case 10:
                ool oolVar = (ool) obj;
                oolVar.getClass();
                oolVar.b = true;
                return Unit.a;
            case 11:
                qc1 qc1Var9 = (qc1) obj;
                qc1Var9.getClass();
                return qc1.f(qc1Var9, 0, uq50.o0(400, 0, null, 6));
            case 12:
                qc1 qc1Var10 = (qc1) obj;
                qc1Var10.getClass();
                return qc1.g(qc1Var10, 1, uq50.o0(400, 0, null, 6));
            case 13:
                ((qc1) obj).getClass();
                return bpa.f(uq50.o0(400, 0, null, 6), 2);
            case 14:
                ((qc1) obj).getClass();
                return bpa.g(uq50.o0(400, 0, null, 6), 2);
            case 15:
                ((qc1) obj).getClass();
                return bpa.f(uq50.o0(400, 0, null, 6), 2);
            case 16:
                ((qc1) obj).getClass();
                return bpa.g(uq50.o0(400, 0, null, 6), 2);
            case 17:
                ((qc1) obj).getClass();
                return ipa.b;
            case 18:
                ((qc1) obj).getClass();
                return w1b.b;
            case 19:
                ((qc1) obj).getClass();
                return ipa.b;
            case 20:
                ((qc1) obj).getClass();
                return w1b.b;
            case 21:
                qc1 qc1Var11 = (qc1) obj;
                qc1Var11.getClass();
                return qc1.f(qc1Var11, 0, uq50.o0(400, 0, null, 6));
            case 22:
                qc1 qc1Var12 = (qc1) obj;
                qc1Var12.getClass();
                return qc1.g(qc1Var12, 1, uq50.o0(400, 0, null, 6));
            case 23:
                zi8 zi8Var = (zi8) obj;
                zi8Var.c(jg3.c(zi8Var, "parks"), new dj8("parkId"));
                ij8 ij8Var = ij8.a;
                zi8Var.c(new cj8("parks"), ij8Var);
                jj8 jj8Var = jj8.a;
                zi8Var.d(jj8Var, ij8Var);
                zi8Var.d(gj8Var, jj8Var, ij8Var);
                return Unit.a;
            case 24:
                zi8 zi8Var2 = (zi8) obj;
                zi8Var2.c(jg3.c(zi8Var2, "partner-collections"), new ej8("slug"));
                zi8Var2.d(new cj8("partner-collections"), new ej8("slug"));
                zi8Var2.d(gj8Var, new cj8("partner-collections"), new ej8("slug"));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Float f = (Float) obj;
                f.floatValue();
                return f;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Boolean) obj).getClass();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((miv) obj).getClass();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                YearMonth yearMonth = (YearMonth) obj;
                yearMonth.getClass();
                return yearMonth.plusMonths(1L);
            default:
                o4q o4qVar = (o4q) obj;
                o4qVar.getClass();
                return d6e.i(o4qVar.a, "pet-");
        }
    }
}
