package defpackage;

import android.content.Context;
import java.time.LocalDate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bw00 implements Function0 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Context c;
    public final /* synthetic */ float d;
    public final /* synthetic */ uhl e;
    public final /* synthetic */ uhl f;
    public final /* synthetic */ Function1 g;

    public /* synthetic */ bw00(Context context, float f, uhl uhlVar, uhl uhlVar2, Function1 function1) {
        this.c = context;
        this.d = f;
        this.e = uhlVar;
        this.f = uhlVar2;
        this.g = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Function1 function1 = this.g;
        uhl uhlVar = this.f;
        uhl uhlVar2 = this.e;
        switch (b) {
            case 0:
                LocalDate localDateNow = (LocalDate) uhlVar2.getValue();
                if (localDateNow == null) {
                    localDateNow = LocalDate.now();
                }
                LocalDate localDate = localDateNow;
                localDate.getClass();
                LocalDate localDateNow2 = LocalDate.now();
                localDateNow2.getClass();
                aij.K(this.c, localDate, localDateNow2, null, this.d, new o83(function1, uhlVar2, uhlVar, (byte) 2));
                break;
            default:
                LocalDate localDate2 = (LocalDate) uhlVar2.getValue();
                if (localDate2 != null) {
                    LocalDate localDate3 = (LocalDate) uhlVar.getValue();
                    LocalDate localDate4 = localDate3 == null ? localDate2 : localDate3;
                    LocalDate localDatePlusDays = localDate2.plusDays(9L);
                    localDatePlusDays.getClass();
                    aij.K(this.c, localDate4, localDate2, localDatePlusDays, this.d, new y5z(function1, localDate2, uhlVar, (byte) 9));
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bw00(Context context, float f, uhl uhlVar, Function1 function1, uhl uhlVar2) {
        this.c = context;
        this.d = f;
        this.e = uhlVar;
        this.g = function1;
        this.f = uhlVar2;
    }
}
