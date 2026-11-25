package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kbx implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ kbx(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                uhlVar.setValue(bool);
                return Unit.a;
            case 1:
                ((k72) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 2:
                ((i72) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 3:
                String str = (String) obj;
                str.getClass();
                uhlVar.setValue(str);
                return Unit.a;
            case 4:
                yr9 yr9Var = (yr9) obj;
                long j = ((vz4) uhlVar.getValue()).a;
                float fX0 = yr9Var.x0(34.0f);
                float fX1 = yr9Var.x0(14.0f);
                float f = fX1 / 2.0f;
                float f2 = fX0 - f;
                yr9.O0(yr9Var, j, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.H0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f) << 32), (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.H0() & 4294967295L))))) | (Float.floatToRawIntBits(f2) << 32), fX1, 1, null, 480);
                return Unit.a;
            case 5:
                ((Function1) uhlVar.getValue()).invoke((z1o) obj);
                return Unit.a;
            case 6:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                uhlVar.setValue(new z1o(guhVar.C(0L)));
                return Unit.a;
            case 7:
                ((k72) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 8:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                uhlVar.setValue(bool2);
                return Unit.a;
            case 9:
                ((k72) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 10:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                uhlVar.setValue(bool3);
                return Unit.a;
            case 11:
                uhlVar.setValue(Integer.valueOf((int) (((uug) obj).a & 4294967295L)));
                return Unit.a;
            case 12:
                ((j39) obj).getClass();
                return new mug(((long) gmk.b(Float.intBitsToFloat((int) (((z1o) uhlVar.getValue()).a & 4294967295L)))) & 4294967295L);
            case 13:
                String str2 = (String) obj;
                str2.getClass();
                uhlVar.setValue(str2);
                return Unit.a;
            case 14:
                fp9 fp9Var = (fp9) obj;
                float f3 = fp9Var.b;
                uhlVar.setValue(fp9Var);
                return Unit.a;
            default:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                uhlVar.setValue(Integer.valueOf((int) (guhVar2.g() & 4294967295L)));
                return Unit.a;
        }
    }
}
