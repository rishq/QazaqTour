package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t83 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ iny c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ t83(iny inyVar, Function1 function1, byte b) {
        this.b = b;
        this.c = inyVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Function1 function1 = this.d;
        iny inyVar = this.c;
        switch (b) {
            case 0:
                eny enyVar = (eny) obj;
                if (inyVar != null) {
                    ((nqw) inyVar.a).setValue(enyVar);
                }
                if (function1 != null) {
                    function1.invoke(enyVar);
                }
                return Unit.a;
            default:
                inyVar.c.add(function1);
                return new wx2(inyVar, function1, (byte) 26);
        }
    }
}
