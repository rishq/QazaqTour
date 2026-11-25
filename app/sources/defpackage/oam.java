package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oam implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ aum c;

    public /* synthetic */ oam(aum aumVar, byte b) {
        this.b = b;
        this.c = aumVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        byte b = this.b;
        aum aumVar = this.c;
        switch (b) {
            case 0:
                aumVar.R(y010.b);
                break;
            case 1:
                aumVar.R(ax.b);
                break;
            case 2:
                aumVar.R(v53.b);
                break;
            case 3:
                aumVar.R(new acy(i9y.PickAnotherPoint));
                break;
            case 4:
                aumVar.R(z010.b);
                break;
            case 5:
                aumVar.R(new acy(i9y.BuildCustomRoute));
                break;
            case 6:
                aumVar.R(new acy(i9y.Dismissed));
                break;
            case 7:
                e6x e6xVar = aumVar.l.v;
                do {
                    value = e6xVar.getValue();
                    ((Boolean) value).getClass();
                } while (!e6xVar.k(value, Boolean.FALSE));
                break;
            case 8:
                aumVar.R(w53.b);
                break;
            default:
                aumVar.R(x53.b);
                break;
        }
        return Unit.a;
    }
}
