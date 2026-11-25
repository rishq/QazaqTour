package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kw1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ kw1(uhl uhlVar, Function0 function0, byte b) {
        this.b = b;
        this.d = uhlVar;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uhl uhlVar = this.d;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 1:
                uhlVar.setValue(Boolean.TRUE);
                function0.invoke();
                break;
            case 2:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    function0.invoke();
                }
                break;
            case 3:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 4:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 5:
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    function0.invoke();
                }
                break;
            case 6:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 7:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 8:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 9:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 10:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 11:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 12:
                function0.invoke();
                uhlVar.setValue(Boolean.TRUE);
                break;
            case 13:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 14:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 15:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 16:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 17:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 18:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 19:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                function0.invoke();
                break;
            case 20:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 21:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 22:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 23:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case 24:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                uhlVar.setValue(Boolean.FALSE);
                function0.invoke();
                break;
            default:
                if (function0 != null) {
                    function0.invoke();
                } else {
                    uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ kw1(Function0 function0, uhl uhlVar, byte b) {
        this.b = b;
        this.c = function0;
        this.d = uhlVar;
    }
}
