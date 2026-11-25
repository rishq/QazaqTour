package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u1v implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ v1v c;

    public /* synthetic */ u1v(v1v v1vVar, byte b) {
        this.b = b;
        this.c = v1vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        v1v v1vVar = this.c;
        rn4 rn4Var = (rn4) obj;
        switch (b) {
            case 0:
                rn4Var.getClass();
                cn3.q0(adx.a);
                rn4.a(rn4Var, LinkHeader.Parameters.Type, gdx.b);
                rn4.a(rn4Var, "value", ut3.V("kotlinx.serialization.Sealed<" + v1vVar.a.A() + '>', jmv.u, new emv[0], new u1v(v1vVar, (byte) 1)));
                List list = v1vVar.b;
                list.getClass();
                rn4Var.b = list;
                break;
            default:
                rn4Var.getClass();
                for (Map.Entry entry : v1vVar.e.entrySet()) {
                    rn4.a(rn4Var, (String) entry.getKey(), ((egh) entry.getValue()).getDescriptor());
                }
                break;
        }
        return Unit.a;
    }
}
