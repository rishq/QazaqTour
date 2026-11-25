package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ak7 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ xok i;
    public final /* synthetic */ List j;
    public final /* synthetic */ LinkedHashMap k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak7(xok xokVar, List list, LinkedHashMap linkedHashMap, byte b) {
        super(1);
        this.h = b;
        this.i = xokVar;
        this.j = list;
        this.k = linkedHashMap;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        LinkedHashMap linkedHashMap = this.k;
        List list = this.j;
        xok xokVar = this.i;
        switch (b) {
            case 0:
                xokVar.e((idq) obj, list, linkedHashMap);
                break;
            case 1:
                xokVar.e((idq) obj, list, linkedHashMap);
                break;
            case 2:
                xokVar.e((idq) obj, list, linkedHashMap);
                break;
            default:
                xokVar.e((idq) obj, list, linkedHashMap);
                break;
        }
        return Unit.a;
    }
}
