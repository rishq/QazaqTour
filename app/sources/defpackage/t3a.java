package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t3a implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ t3a(uhl uhlVar, uhl uhlVar2, byte b) {
        this.b = b;
        this.c = uhlVar;
        this.d = uhlVar2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        byte b = this.b;
        uhl uhlVar = this.d;
        uhl uhlVar2 = this.c;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                uhlVar2.setValue(str);
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                uhlVar2.setValue(str2);
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 2:
                eny enyVar = (eny) obj;
                enyVar.getClass();
                if (!((Boolean) uhlVar2.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.valueOf(enyVar.e()));
                }
                return Unit.a;
            default:
                lrq lrqVar = (lrq) obj;
                lrqVar.getClass();
                eu20 eu20VarS = swi.S(lrqVar, (Map) uhlVar2.getValue());
                if (eu20VarS != null) {
                    ((fu20) uhlVar.getValue()).G4(eu20VarS);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
