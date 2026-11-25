package defpackage;

import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xmz implements Function0 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function2 c;
    public final /* synthetic */ vnz d;

    public /* synthetic */ xmz(vnz vnzVar, Function2 function2) {
        this.d = vnzVar;
        this.c = function2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        vnz vnzVar = this.d;
        Function2 function2 = this.c;
        switch (b) {
            case 0:
                znz znzVar = ((unz) vnzVar).a;
                int i = znzVar.a.a;
                MapIdentifier mapIdentifier = znzVar.c;
                qc00.Companion.getClass();
                function2.invoke(mapIdentifier, oc00.a(i));
                break;
            default:
                function2.invoke(((unz) vnzVar).a.c, qc00.Downloading);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xmz(Function2 function2, vnz vnzVar) {
        this.c = function2;
        this.d = vnzVar;
    }
}
