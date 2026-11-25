package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j900 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ j900(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                jg3.l(p9d.TrailStatus, y4cVar, "Closed");
                return Unit.a;
            case 1:
                y4c y4cVar2 = (y4c) obj;
                y4cVar2.getClass();
                y4cVar2.e(p9d.Viewed.getKey());
                y4cVar2.j(true);
                return Unit.a;
            case 2:
                y4c y4cVar3 = (y4c) obj;
                y4cVar3.getClass();
                jg3.l(p9d.TrailStatus, y4cVar3, "Saved");
                return Unit.a;
            case 3:
                y4c y4cVar4 = (y4c) obj;
                y4cVar4.getClass();
                jg3.l(p9d.TrailStatus, y4cVar4, "Completed");
                return Unit.a;
            case 4:
                y4c y4cVar5 = (y4c) obj;
                y4cVar5.getClass();
                jg3.l(p9d.TrailStatus, y4cVar5, "Closed");
                return Unit.a;
            case 5:
                ((miv) obj).getClass();
                return Unit.a;
            case 6:
                return Unit.a;
            case 7:
                y.b("TrailPhotoEditFragment", "Error saving trail photo", (Throwable) obj);
                return Unit.a;
            case 8:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 9:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 10:
                y4c y4cVar6 = (y4c) obj;
                y4cVar6.getClass();
                y4cVar6.e(p9d.Viewed.getKey());
                y4cVar6.j(true);
                return Unit.a;
            case 11:
                y4c y4cVar7 = (y4c) obj;
                y4cVar7.getClass();
                jg3.l(p9d.TrailStatus, y4cVar7, "Saved");
                return Unit.a;
            case 12:
                y4c y4cVar8 = (y4c) obj;
                y4cVar8.getClass();
                jg3.l(p9d.TrailStatus, y4cVar8, "Completed");
                return Unit.a;
            case 13:
                y4c y4cVar9 = (y4c) obj;
                y4cVar9.getClass();
                jg3.l(p9d.TrailStatus, y4cVar9, "Closed");
                return Unit.a;
            case 14:
                y4c y4cVar10 = (y4c) obj;
                y4cVar10.getClass();
                jg3.l(p9d.MapPinType, y4cVar10, "CustomRoutePin");
                return Unit.a;
            case 15:
                y4c y4cVar11 = (y4c) obj;
                y4cVar11.getClass();
                jg3.l(p9d.TrailStatus, y4cVar11, "Closed");
                return Unit.a;
            case 16:
                y4c y4cVar12 = (y4c) obj;
                y4cVar12.getClass();
                jg3.l(p9d.TrailStatus, y4cVar12, "Completed");
                return Unit.a;
            case 17:
                y4c y4cVar13 = (y4c) obj;
                y4cVar13.getClass();
                jg3.l(p9d.TrailStatus, y4cVar13, "Saved");
                return Unit.a;
            case 18:
                y4c y4cVar14 = (y4c) obj;
                y4cVar14.getClass();
                jg3.l(p9d.TrailStatus, y4cVar14, "Closed");
                return Unit.a;
            case 19:
                y4c y4cVar15 = (y4c) obj;
                y4cVar15.getClass();
                jg3.l(p9d.TrailStatus, y4cVar15, "Completed");
                return Unit.a;
            case 20:
                y4c y4cVar16 = (y4c) obj;
                y4cVar16.getClass();
                jg3.l(p9d.TrailStatus, y4cVar16, "Saved");
                return Unit.a;
            case 21:
                y4c y4cVar17 = (y4c) obj;
                y4cVar17.getClass();
                jg3.l(p9d.TrailStatus, y4cVar17, "Closed");
                return Unit.a;
            case 22:
                y4c y4cVar18 = (y4c) obj;
                y4cVar18.getClass();
                jg3.l(p9d.TrailStatus, y4cVar18, "Completed");
                return Unit.a;
            case 23:
                y4c y4cVar19 = (y4c) obj;
                y4cVar19.getClass();
                jg3.l(p9d.TrailStatus, y4cVar19, "Saved");
                return Unit.a;
            case 24:
                y4c y4cVar20 = (y4c) obj;
                y4cVar20.getClass();
                jg3.l(p9d.TrailStatus, y4cVar20, "Saved");
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                y4c y4cVar21 = (y4c) obj;
                y4cVar21.getClass();
                jg3.l(p9d.TrailStatus, y4cVar21, "Completed");
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                y4c y4cVar22 = (y4c) obj;
                y4cVar22.getClass();
                jg3.l(p9d.TrailStatus, y4cVar22, "Closed");
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                y4c y4cVar23 = (y4c) obj;
                y4cVar23.getClass();
                jg3.l(p9d.MapPinType, y4cVar23, "CustomRoutePin");
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                qc1 qc1Var = (qc1) obj;
                qc1Var.getClass();
                return qc1.f(qc1Var, 0, uq50.o0(400, 0, null, 6));
            default:
                qc1 qc1Var2 = (qc1) obj;
                qc1Var2.getClass();
                return qc1.g(qc1Var2, 2, uq50.o0(400, 0, null, 6));
        }
    }
}
