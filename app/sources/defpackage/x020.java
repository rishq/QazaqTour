package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x020 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a120 c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ x020(a120 a120Var, ArrayList arrayList, byte b) {
        this.b = b;
        this.c = a120Var;
        this.d = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ArrayList arrayList = this.d;
        a120 a120Var = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                return Integer.valueOf(a120Var.c.G(ofuVar, arrayList));
            default:
                ofuVar.getClass();
                a120Var.b.D(ofuVar, arrayList);
                return Unit.a;
        }
    }
}
