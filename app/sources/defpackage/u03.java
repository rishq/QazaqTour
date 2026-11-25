package defpackage;

import com.qazaqtour.qazaqtour.ui.sharing.ShareActivity;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u03 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w5x c;

    public /* synthetic */ u03(w5x w5xVar, byte b) {
        this.b = b;
        this.c = w5xVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        w5x w5xVar = this.c;
        switch (b) {
            case 0:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.f(true);
                rdtVar.x(new z03(((Number) w5xVar.getValue()).floatValue(), (byte) 0));
                return Unit.a;
            case 1:
                ((j39) obj).getClass();
                mug mugVar = (mug) w5xVar.getValue();
                long j = mugVar.a;
                return mugVar;
            case 2:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                rdtVar2.s(((Number) w5xVar.getValue()).floatValue());
                rdtVar2.v(((Number) w5xVar.getValue()).floatValue());
                rdtVar2.A(go00.a(0.0f, 0.5f));
                return Unit.a;
            case 3:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                float fD = bhw.d(yr9Var.e());
                float fFloatValue = ((Number) w5xVar.getValue()).floatValue() * 2.0f * fD;
                List list = sk6.a;
                yr9.K(yr9Var, new rci(CollectionsKt.t0(list, CollectionsKt.U(list)), null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue)) & 4294967295L), (Float.floatToRawIntBits(fD) << 32) | (((long) Float.floatToRawIntBits(fFloatValue + fD)) & 4294967295L), 1), 0L, 0L, 0.3f, null, 118);
                return Unit.a;
            case 4:
                rdt rdtVar3 = (rdt) obj;
                rdtVar3.getClass();
                rdtVar3.c(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 5:
                rdt rdtVar4 = (rdt) obj;
                rdtVar4.getClass();
                rdtVar4.c(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 6:
                rdt rdtVar5 = (rdt) obj;
                rdtVar5.getClass();
                rdtVar5.c(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 7:
                rdt rdtVar6 = (rdt) obj;
                rdtVar6.getClass();
                rdtVar6.c(((ll7) w5xVar.getValue()).b);
                return Unit.a;
            case 8:
                rdt rdtVar7 = (rdt) obj;
                rdtVar7.getClass();
                rdtVar7.c(((ll7) w5xVar.getValue()).e);
                return Unit.a;
            case 9:
                rdt rdtVar8 = (rdt) obj;
                rdtVar8.getClass();
                rdtVar8.c(((ll7) w5xVar.getValue()).a);
                return Unit.a;
            case 10:
                ((j39) obj).getClass();
                return new mug(((long) ((Number) w5xVar.getValue()).intValue()) & 4294967295L);
            case 11:
                rdt rdtVar9 = (rdt) obj;
                rdtVar9.getClass();
                rdtVar9.r(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 12:
                rdt rdtVar10 = (rdt) obj;
                rdtVar10.getClass();
                rdtVar10.C(((Number) w5xVar.getValue()).intValue());
                return Unit.a;
            case 13:
                rdt rdtVar11 = (rdt) obj;
                rdtVar11.getClass();
                rdtVar11.r(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 14:
                rdt rdtVar12 = (rdt) obj;
                rdtVar12.getClass();
                rdtVar12.s(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 15:
                rdt rdtVar13 = (rdt) obj;
                rdtVar13.getClass();
                rdtVar13.c(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 16:
                rdt rdtVar14 = (rdt) obj;
                rdtVar14.getClass();
                rdtVar14.c(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 17:
                rdt rdtVar15 = (rdt) obj;
                rdtVar15.getClass();
                rdtVar15.r(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 18:
                int iIntValue = ((Integer) obj).intValue();
                int i = ShareActivity.I;
                kf4 kf4Var = ((jf4) ((nf4) w5xVar.getValue()).a.b.get(iIntValue)).a;
                return Boolean.TRUE;
            case 19:
                int iIntValue2 = ((Integer) obj).intValue();
                int i2 = ShareActivity.I;
                return Boolean.valueOf(((e1x) ((u1x) w5xVar.getValue()).a.b.get(iIntValue2)).a.a());
            case 20:
                ir9 ir9Var = (ir9) obj;
                ir9Var.getClass();
                for (Map.Entry entry : ((Map) w5xVar.getValue()).entrySet()) {
                    ir9Var.a((f7w) entry.getKey(), ((h7w) entry.getValue()).a);
                }
                return Unit.a;
            case 21:
                rdt rdtVar16 = (rdt) obj;
                rdtVar16.getClass();
                rdtVar16.c(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            case 22:
                rdt rdtVar17 = (rdt) obj;
                rdtVar17.getClass();
                rdtVar17.C(((Number) w5xVar.getValue()).floatValue());
                return Unit.a;
            default:
                rdt rdtVar18 = (rdt) obj;
                rdtVar18.getClass();
                rdtVar18.c((float) Math.pow(((Number) w5xVar.getValue()).floatValue(), 6.0d));
                return Unit.a;
        }
    }
}
