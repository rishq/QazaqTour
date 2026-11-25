package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dc8 c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ rb8(dc8 dc8Var, ArrayList arrayList, byte b) {
        this.b = b;
        this.c = dc8Var;
        this.d = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ArrayList arrayList = this.d;
        dc8 dc8Var = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                dc8Var.E.D(ofuVar, arrayList);
                break;
            case 1:
                ofuVar.getClass();
                dc8Var.F.D(ofuVar, arrayList);
                break;
            case 2:
                ofuVar.getClass();
                dc8Var.p.D(ofuVar, arrayList);
                break;
            case 3:
                ofuVar.getClass();
                dc8Var.j.D(ofuVar, arrayList);
                break;
            case 4:
                ofuVar.getClass();
                dc8Var.C.D(ofuVar, arrayList);
                break;
            case 5:
                ofuVar.getClass();
                dc8Var.D.D(ofuVar, arrayList);
                break;
            case 6:
                ofuVar.getClass();
                dc8Var.e.D(ofuVar, arrayList);
                break;
            case 7:
                ofuVar.getClass();
                dc8Var.G.D(ofuVar, arrayList);
                break;
            default:
                ofuVar.getClass();
                dc8Var.K.D(ofuVar, arrayList);
                break;
        }
        return Unit.a;
    }
}
