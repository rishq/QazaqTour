package defpackage;

import android.content.Context;
import android.view.View;
import com.alltrails.invalid.localmunity.service.privacy.a;
import java.time.LocalDate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hip implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ hip(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                uhlVar.setValue(str);
                return Unit.a;
            case 1:
                LocalDate localDate = (LocalDate) obj;
                localDate.getClass();
                uhlVar.setValue(localDate);
                return Unit.a;
            case 2:
                uhlVar.setValue((guh) obj);
                return Unit.a;
            case 3:
                Context context = (Context) obj;
                context.getClass();
                return new ajq(context, uhlVar);
            case 4:
                View view = (View) obj;
                view.getClass();
                uhlVar.setValue(view);
                return Unit.a;
            case 5:
                uug uugVar = (uug) obj;
                long j = uugVar.a;
                uhlVar.setValue(uugVar);
                return Unit.a;
            case 6:
                a aVar = (a) obj;
                aVar.getClass();
                uhlVar.setValue(aVar);
                return Unit.a;
            case 7:
                String str2 = (String) obj;
                str2.getClass();
                uhlVar.setValue(str2);
                return Unit.a;
            case 8:
                String str3 = (String) obj;
                str3.getClass();
                uhlVar.setValue(str3);
                return Unit.a;
            case 9:
                String str4 = (String) obj;
                str4.getClass();
                uhlVar.setValue(str4);
                return Unit.a;
            case 10:
                String str5 = (String) obj;
                str5.getClass();
                uhlVar.setValue(str5);
                return Unit.a;
            case 11:
                String str6 = (String) obj;
                str6.getClass();
                uhlVar.setValue(str6);
                return Unit.a;
            case 12:
                nnx nnxVar = (nnx) obj;
                nnxVar.getClass();
                uhlVar.setValue(nnxVar);
                return Unit.a;
            case 13:
                rkx rkxVar = (rkx) obj;
                rkxVar.getClass();
                uhlVar.setValue(rkxVar);
                return Unit.a;
            case 14:
                rkx rkxVar2 = (rkx) obj;
                rkxVar2.getClass();
                uhlVar.setValue(rkxVar2);
                return Unit.a;
            case 15:
                nnx nnxVar2 = (nnx) obj;
                nnxVar2.getClass();
                uhlVar.setValue(nnxVar2);
                return Unit.a;
            case 16:
                ovs ovsVar = (ovs) obj;
                ovsVar.getClass();
                uhlVar.setValue(ovsVar);
                return Unit.a;
            case 17:
                String str7 = (String) obj;
                str7.getClass();
                uhlVar.setValue(str7);
                return Unit.a;
            case 18:
                rkx rkxVar3 = (rkx) obj;
                rkxVar3.getClass();
                uhlVar.setValue(rkxVar3);
                return Unit.a;
            case 19:
                rkx rkxVar4 = (rkx) obj;
                rkxVar4.getClass();
                uhlVar.setValue(rkxVar4);
                return Unit.a;
            case 20:
                rkx rkxVar5 = (rkx) obj;
                rkxVar5.getClass();
                uhlVar.setValue(rkxVar5);
                return Unit.a;
            case 21:
                Integer num = (Integer) obj;
                num.getClass();
                ((Function1) uhlVar.getValue()).invoke(num);
                return Unit.a;
            case 22:
                String str8 = (String) obj;
                str8.getClass();
                uhlVar.setValue(str8);
                return Unit.a;
            case 23:
                String str9 = (String) obj;
                str9.getClass();
                uhlVar.setValue(str9);
                return Unit.a;
            case 24:
                fp9 fp9Var = (fp9) obj;
                float f = fp9Var.b;
                uhlVar.setValue(fp9Var);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                uhlVar.setValue(bool);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                guh guhVar = (guh) obj;
                guhVar.getClass();
                uhlVar.setValue(guhVar);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((k72) obj).getClass();
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                uhlVar.setValue((lfv) obj);
                return Unit.a;
            default:
                pr4 pr4Var = (pr4) obj;
                pr4Var.getClass();
                uhlVar.setValue(pr4Var);
                return Unit.a;
        }
    }
}
