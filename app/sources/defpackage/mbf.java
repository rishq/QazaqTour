package defpackage;

import androidx.viewpager2.widget.ViewPager2;
import com.qazaqtour.guides.ui.a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mbf implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mbf(Object obj, int i, Object obj2, byte b) {
        this.b = b;
        this.e = obj;
        this.d = i;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        byte b2 = 0;
        int iIntValue = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                long jLongValue = l.longValue();
                ((rud) obj3).invoke(l);
                ((Function1) obj2).invoke(a.d(jLongValue, iIntValue, pcf.Save));
                return Unit.a;
            case 1:
                Long l2 = (Long) obj;
                long jLongValue2 = l2.longValue();
                ((rud) obj3).invoke(l2);
                ((Function1) obj2).invoke(a.d(jLongValue2, iIntValue, pcf.TrailDetails));
                return Unit.a;
            case 2:
                Long l3 = (Long) obj;
                long jLongValue3 = l3.longValue();
                ((rud) obj3).invoke(l3);
                ((Function1) obj2).invoke(a.d(jLongValue3, iIntValue, pcf.MapDetails));
                return Unit.a;
            case 3:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                Boolean bool = (Boolean) ((Function2) obj3).invoke(guhVar, Integer.valueOf(iIntValue));
                bool.getClass();
                ((uhl) obj2).setValue(bool);
                return Unit.a;
            case 4:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                List list = ((e7v) obj3).a;
                m0iVar.f(list.size(), null, new sk(list, (byte) 21), new gh5(true, 2039820996, new mel(list, (b9f) obj2, iIntValue, b2)));
                return Unit.a;
            case 5:
                String str = (String) obj3;
                bih bihVar = (bih) obj;
                bihVar.getClass();
                String str2 = "io.embrace.networkcapturerule" + str;
                Integer numD = ((t4w) ((twm) obj2).j).d(rr4.l("io.embrace.networkcapturerule", str));
                if (numD != null) {
                    iIntValue = numD.intValue();
                }
                bihVar.W0(str2, Integer.valueOf(iIntValue - 1));
                return Unit.a;
            case 6:
                ((vie) obj).getClass();
                ((lf7) obj3).E0(iIntValue, (b1u) obj2);
                return Boolean.TRUE;
            case 7:
                nyu nyuVar = (nyu) obj3;
                jdq jdqVar = (jdq) obj2;
                idq idqVar = (idq) obj;
                int iG = nyuVar.p.g();
                if (iG < 0) {
                    iG = 0;
                }
                if (iG <= iIntValue) {
                    iIntValue = iG;
                }
                int i = -iIntValue;
                boolean z = nyuVar.q;
                int i2 = z ? 0 : i;
                if (!z) {
                    i = 0;
                }
                idqVar.b = true;
                idq.v(idqVar, jdqVar, i2, i);
                Unit unit = Unit.a;
                idqVar.b = false;
                return Unit.a;
            case 8:
                s2j.e0((ViewPager2) obj3, (w5z) obj2, iIntValue);
                return Unit.a;
            default:
                bg20 bg20Var = (bg20) obj3;
                jdq jdqVar2 = (jdq) obj2;
                idq idqVar2 = (idq) obj;
                int i3 = bg20Var.c;
                fly flyVar = bg20Var.b;
                uo00 uo00Var = bg20Var.d;
                fny fnyVar = (fny) bg20Var.e.invoke();
                flyVar.b(lbo.Vertical, uq50.H(idqVar2, i3, uo00Var, fnyVar != null ? fnyVar.a : null, false, jdqVar2.b), iIntValue, jdqVar2.c);
                idqVar2.r(jdqVar2, 0, Math.round(-flyVar.a()), 0.0f);
                return Unit.a;
        }
    }

    public /* synthetic */ mbf(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.c = obj2;
        this.d = i;
    }
}
