package defpackage;

import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vf implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ vf(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                ((k72) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 1:
                pk6 pk6Var = (pk6) obj;
                pk6Var.getClass();
                uhlVar.setValue(pk6Var);
                return Unit.a;
            case 2:
                uhlVar.setValue((guh) obj);
                return Unit.a;
            case 3:
                ((gj9) obj).getClass();
                return new ik(uhlVar, (byte) 5);
            case 4:
                ((Boolean) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 5:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                uhlVar.setValue(new uug(guhVar.g()));
                return Unit.a;
            case 6:
                ivu ivuVar = (ivu) obj;
                ivuVar.getClass();
                uhlVar.setValue(ivuVar);
                return Unit.a;
            case 7:
                eny enyVar = (eny) obj;
                enyVar.getClass();
                if (enyVar.b.f == 3) {
                    uhlVar.setValue(Boolean.TRUE);
                }
                return Unit.a;
            case 8:
                dvh dvhVar = (dvh) obj;
                dvhVar.getClass();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    dvhVar.a();
                }
                return Unit.a;
            case 9:
                uhlVar.setValue((guh) obj);
                return Unit.a;
            case 10:
                ciy ciyVar = (ciy) obj;
                uhlVar.setValue(ciyVar.c ? ciyVar.b : ciyVar.a);
                return Unit.a;
            case 11:
                List list = (List) obj;
                if (uhlVar != null) {
                    uhlVar.setValue(list);
                }
                return Unit.a;
            case 12:
                eny enyVar2 = (eny) obj;
                enyVar2.getClass();
                uhlVar.setValue(Boolean.valueOf(enyVar2.e()));
                return Unit.a;
            case 13:
                ck6 ck6Var = (ck6) obj;
                ck6Var.getClass();
                uhlVar.setValue(isg.c0(CollectionsKt.t0((tfg) uhlVar.getValue(), new mk6(ck6Var.a, ck6Var.b))));
                return Unit.a;
            case 14:
                z1o z1oVar = (z1o) obj;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (z1oVar.a >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (z1oVar.a & 4294967295L)))));
                nk6 nk6Var = nk6.a;
                uhlVar.setValue(new z1o(jFloatToRawIntBits));
                return Unit.a;
            case 15:
                u330 u330Var = (u330) obj;
                int i = CustomRouteEditorActivity.z;
                u330Var.getClass();
                uhlVar.setValue(new k330(u330Var.c, u330Var.b, u330Var.a));
                return Unit.a;
            case 16:
                tfg tfgVar = (tfg) obj;
                tfgVar.getClass();
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (uqp uqpVar : tfgVar.b) {
                    long j = uqpVar.a;
                    long j2 = uqpVar.b;
                    arrayList.add(new aci(new zbi(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (uqpVar.a & 4294967295L))), new zbi(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)))));
                }
                uhlVar.setValue(new nci(isg.c0(arrayList)));
                return Unit.a;
            case 17:
                puq puqVar = (puq) obj;
                puqVar.getClass();
                uhlVar.setValue(puqVar);
                return Unit.a;
            case 18:
                guh guhVar2 = (guh) obj;
                guhVar2.getClass();
                uhlVar.setValue(new uug(guhVar2.g()));
                return Unit.a;
            case 19:
                String str = (String) obj;
                str.getClass();
                uhlVar.setValue(str);
                return Unit.a;
            case 20:
                String str2 = (String) obj;
                str2.getClass();
                uhlVar.setValue(str2);
                return Unit.a;
            case 21:
                String str3 = (String) obj;
                str3.getClass();
                uhlVar.setValue(str3);
                return Unit.a;
            case 22:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                uhlVar.setValue(bool);
                return Unit.a;
            case 23:
                Float f = (Float) obj;
                f.getClass();
                ((Function1) uhlVar.getValue()).invoke(f);
                return Unit.a;
            case 24:
                String str4 = (String) obj;
                str4.getClass();
                uhlVar.setValue(str4);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                String str5 = (String) obj;
                str5.getClass();
                uhlVar.setValue(str5);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                guh guhVar3 = (guh) obj;
                guhVar3.getClass();
                uhlVar.setValue(guhVar3);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                x9r x9rVar = (x9r) obj;
                x9rVar.getClass();
                uhlVar.setValue(new v9r(x9rVar.a, x9rVar.b, x9rVar.c, x9rVar.d));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                u330 u330Var2 = (u330) obj;
                u330Var2.getClass();
                uhlVar.setValue(new k330(u330Var2.c, u330Var2.b, u330Var2.a));
                return Unit.a;
            default:
                fp9 fp9Var = (fp9) obj;
                float f2 = fp9Var.b;
                uhlVar.setValue(fp9Var);
                return Unit.a;
        }
    }
}
