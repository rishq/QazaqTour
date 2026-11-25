package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ve3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xe3 c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ ve3(xe3 xe3Var, ArrayList arrayList, byte b) {
        this.b = b;
        this.c = xe3Var;
        this.d = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ArrayList arrayList = this.d;
        xe3 xe3Var = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                bvt bvtVar = xe3Var.a;
                khg.x0(bvtVar, false, true, new ij((byte) 12));
                khg.x0(bvtVar, false, true, new ve3(xe3Var, arrayList, (byte) 1));
                break;
            default:
                ofuVar.getClass();
                xe3Var.b.D(ofuVar, arrayList);
                break;
        }
        return Unit.a;
    }
}
