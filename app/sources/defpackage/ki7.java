package defpackage;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ki7 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ ki7(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                return (puq) uhlVar.getValue();
            case 1:
                return Boolean.valueOf(!StringsKt.T((CharSequence) uhlVar.getValue()));
            case 2:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 3:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 4:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 5:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 6:
                apy apyVar = new apy("Search experiments and flags");
                String str = (String) uhlVar.getValue();
                apy apyVar2 = new apy("Search experiments and flags");
                apy apyVar3 = new apy("Search experiments and flags");
                o7l o7lVarF0 = ut3.F0(l7l.b, 0.0f);
                mx8 mx8Var = mx8.a;
                return new p2v(apyVar, str, apyVar2, apyVar3, o7lVarF0, 64);
            case 7:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 8:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 9:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 10:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 11:
                uhlVar.setValue(null);
                return Unit.a;
            case 12:
                return Integer.valueOf(gfj.U((Set) uhlVar.getValue()));
            case 13:
                uhlVar.setValue(null);
                return Unit.a;
            case 14:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 15:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 16:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 17:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 18:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 19:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 20:
                return (q0v) uhlVar.getValue();
            case 21:
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 22:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 23:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 24:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            default:
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
        }
    }
}
