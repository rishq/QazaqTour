package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.mapbox.geojson.Point;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bq5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ bq5(uhl uhlVar, Function1 function1) {
        this.b = (byte) 2;
        this.d = uhlVar;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        axk axkVar;
        byte b = this.b;
        uhl uhlVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                    function1.invoke(ylo.a);
                }
                uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                return Unit.a;
            case 1:
                function1.invoke((String) uhlVar.getValue());
                return Unit.a;
            case 2:
                uhlVar.setValue(Boolean.TRUE);
                function1.invoke(w9c.a);
                return Unit.a;
            case 3:
                uhlVar.setValue(Boolean.FALSE);
                function1.invoke(wrf.a);
                return Unit.a;
            case 4:
                function1.invoke(new bt1((Point) uhlVar.getValue()));
                function1.invoke(vs1.a);
                return Unit.a;
            case 5:
                axk axkVar2 = ((cxk) uhlVar.getValue()).d;
                cxk cxkVar = (cxk) uhlVar.getValue();
                int i = bxk.a[cxkVar.d.ordinal()];
                if (i == 1) {
                    axkVar = axk.Grid;
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    axkVar = axk.Carousel;
                }
                cxk cxkVarA = cxk.a(cxkVar, 0, axkVar, 7);
                uhlVar.setValue(cxkVarA);
                function1.invoke(new pzv(new yxk(axkVar2, cxkVarA.d)));
                return Unit.a;
            case 6:
                function1.invoke((String) uhlVar.getValue());
                return Unit.a;
            case 7:
                function1.invoke((a) uhlVar.getValue());
                return Unit.a;
            case 8:
                x5t x5tVar = (x5t) uhlVar.getValue();
                t5t t5tVar = x5tVar instanceof t5t ? (t5t) x5tVar : null;
                function1.invoke(t5tVar != null ? Boolean.valueOf(t5tVar.a) : null);
                return Unit.a;
            case 9:
                uhlVar.setValue(Boolean.FALSE);
                function1.invoke(nqu.Lists);
                return Unit.a;
            case 10:
                function1.invoke((pr4) uhlVar.getValue());
                return Unit.a;
            case 11:
                function1.invoke((String) uhlVar.getValue());
                return Unit.a;
            case 12:
                uhlVar.setValue(Boolean.FALSE);
                function1.invoke(em00.Day);
                return Unit.a;
            case 13:
                uhlVar.setValue(Boolean.FALSE);
                function1.invoke(em00.Month);
                return Unit.a;
            case 14:
                function1.invoke((String) uhlVar.getValue());
                return Unit.a;
            case 15:
                function1.invoke(new oo10((UpsellTrigger) ((Pair) uhlVar.getValue()).c));
                return Unit.a;
            default:
                function1.invoke(new no10((ccc) uhlVar.getValue()));
                return Unit.a;
        }
    }

    public /* synthetic */ bq5(Function1 function1, uhl uhlVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = uhlVar;
    }
}
