package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gnj implements Function0 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ gnj(ArrayList arrayList, Function1 function1) {
        this.d = arrayList;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ArrayList arrayList = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    function1.invoke(it.next());
                }
                break;
            default:
                function1.invoke(new blw(arrayList.size()));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ gnj(Function1 function1, ArrayList arrayList) {
        this.c = function1;
        this.d = arrayList;
    }
}
