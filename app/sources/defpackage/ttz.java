package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import java.time.LocalDate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ttz implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ttz(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                zs00 zs00Var = (zs00) obj;
                wtz wtzVar = TrailDetailsFragment.A2;
                zs00Var.getClass();
                return Boolean.valueOf(zs00Var.a instanceof s4c);
            case 1:
                Fragment fragment = (Fragment) obj;
                wtz wtzVar2 = TrailDetailsFragment.A2;
                fragment.getClass();
                return fragment.getParentFragment();
            case 2:
                Integer num = (Integer) obj;
                num.intValue();
                wtz wtzVar3 = TrailDetailsFragment.A2;
                return num;
            case 3:
                ool oolVar = (ool) obj;
                oolVar.getClass();
                oolVar.b("trail_details");
                oolVar.a(-1);
                Unit unit = Unit.a;
                oolVar.f = false;
                oolVar.g = false;
                oolVar.b = true;
                return Unit.a;
            case 4:
                ool oolVar2 = (ool) obj;
                oolVar2.getClass();
                oolVar2.b = true;
                return Unit.a;
            case 5:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 6:
                ((LocalDate) obj).getClass();
                return Unit.a;
            case 7:
                qc1 qc1Var = (qc1) obj;
                qc1Var.getClass();
                return qc1.f(qc1Var, 1, uq50.o0(400, 0, null, 6));
            case 8:
                qc1 qc1Var2 = (qc1) obj;
                qc1Var2.getClass();
                return qc1.f(qc1Var2, 0, uq50.o0(400, 0, null, 6));
            case 9:
                qc1 qc1Var3 = (qc1) obj;
                qc1Var3.getClass();
                return qc1.f(qc1Var3, 1, uq50.o0(400, 0, null, 6));
            case 10:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                kiv.a(mivVar);
                return Unit.a;
            case 11:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                kiv.a(mivVar2);
                return Unit.a;
            case 12:
                ((fjz) obj).getClass();
                return Unit.a;
            case 13:
                ((Boolean) obj).getClass();
                return Unit.a;
            case 14:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                kiv.a(mivVar3);
                return Unit.a;
            case 15:
                return Integer.valueOf(((pce) obj).c);
            case 16:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                jg3.l(p9d.TrailStatus, y4cVar, "Closed");
                return Unit.a;
            case 17:
                y4c y4cVar2 = (y4c) obj;
                y4cVar2.getClass();
                jg3.l(p9d.TrailStatus, y4cVar2, "Completed");
                return Unit.a;
            case 18:
                y4c y4cVar3 = (y4c) obj;
                y4cVar3.getClass();
                jg3.l(p9d.TrailStatus, y4cVar3, "Saved");
                return Unit.a;
            case 19:
                y4c y4cVar4 = (y4c) obj;
                y4cVar4.getClass();
                jg3.l(p9d.TrailStatus, y4cVar4, "Closed");
                return Unit.a;
            case 20:
                y4c y4cVar5 = (y4c) obj;
                y4cVar5.getClass();
                y4cVar5.e(p9d.Viewed.getKey());
                y4cVar5.j(true);
                return Unit.a;
            case 21:
                y4c y4cVar6 = (y4c) obj;
                y4cVar6.getClass();
                jg3.l(p9d.TrailStatus, y4cVar6, "Saved");
                return Unit.a;
            case 22:
                y4c y4cVar7 = (y4c) obj;
                y4cVar7.getClass();
                jg3.l(p9d.TrailStatus, y4cVar7, "Completed");
                return Unit.a;
            case 23:
                y4c y4cVar8 = (y4c) obj;
                y4cVar8.getClass();
                jg3.l(p9d.TrailStatus, y4cVar8, "Closed");
                return Unit.a;
            case 24:
                y4c y4cVar9 = (y4c) obj;
                y4cVar9.getClass();
                jg3.l(p9d.TrailStatus, y4cVar9, "Completed");
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                y4c y4cVar10 = (y4c) obj;
                y4cVar10.getClass();
                jg3.l(p9d.TrailStatus, y4cVar10, "Saved");
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                y4c y4cVar11 = (y4c) obj;
                y4cVar11.getClass();
                jg3.l(p9d.TrailStatus, y4cVar11, "Closed");
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                y4c y4cVar12 = (y4c) obj;
                y4cVar12.getClass();
                jg3.l(p9d.TrailStatus, y4cVar12, "Completed");
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                y4c y4cVar13 = (y4c) obj;
                y4cVar13.getClass();
                jg3.l(p9d.TrailStatus, y4cVar13, "Saved");
                return Unit.a;
            default:
                y4c y4cVar14 = (y4c) obj;
                y4cVar14.getClass();
                jg3.l(p9d.TrailStatus, y4cVar14, "Closed");
                return Unit.a;
        }
    }
}
