package defpackage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o83 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ uhl e;

    public /* synthetic */ o83(uhl uhlVar, Function1 function1, uhl uhlVar2) {
        this.b = (byte) 1;
        this.c = uhlVar;
        this.d = function1;
        this.e = uhlVar2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.e;
        uhl uhlVar2 = this.c;
        Function1 function1 = this.d;
        switch (b) {
            case 0:
                vly vlyVar = (vly) obj;
                uhlVar2.setValue(vlyVar);
                boolean zF = Intrinsics.f((String) uhlVar.getValue(), vlyVar.a.c);
                vf1 vf1Var = vlyVar.a;
                uhlVar.setValue(vf1Var.c);
                if (!zF) {
                    function1.invoke(vf1Var.c);
                }
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                for (int i = 0; i < str.length(); i++) {
                    if (!Character.isDigit(str.charAt(i))) {
                    }
                    break;
                }
                uhlVar2.setValue(str);
                Long lP0 = StringsKt.p0(10, str);
                if (lP0 != null) {
                    long jLongValue = lP0.longValue();
                    function1.invoke(Long.valueOf(jLongValue));
                    List list = (List) uhlVar.getValue();
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(wf8.a((wf8) it.next(), null, jLongValue, false, false, 27));
                    }
                    uhlVar.setValue(arrayList);
                }
                break;
            default:
                LocalDate localDate = (LocalDate) obj;
                localDate.getClass();
                uhlVar2.setValue(localDate);
                LocalDate localDate2 = (LocalDate) uhlVar.getValue();
                if (localDate2 == null || localDate2.isBefore(localDate)) {
                    localDate2 = null;
                } else {
                    LocalDate localDatePlusDays = localDate.plusDays(9L);
                    localDatePlusDays.getClass();
                    if (localDate2.isAfter(localDatePlusDays)) {
                        localDate2 = null;
                    }
                }
                uhlVar.setValue(localDate2);
                LocalDate localDate3 = (LocalDate) uhlVar.getValue();
                function1.invoke(localDate3 != null ? new fuy(localDate, localDate3) : null);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ o83(Function1 function1, uhl uhlVar, uhl uhlVar2, byte b) {
        this.b = b;
        this.d = function1;
        this.c = uhlVar;
        this.e = uhlVar2;
    }
}
