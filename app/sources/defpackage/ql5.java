package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ql5 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ eaz c;

    public /* synthetic */ ql5(eaz eazVar, byte b) {
        this.b = b;
        this.c = eazVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        eaz eazVar = this.c;
        switch (b) {
            case 0:
                ofy ofyVar = (ofy) obj;
                ofyVar.getClass();
                ofyVar.j(eazVar);
                break;
            case 1:
                h7a h7aVar = (h7a) obj;
                h7aVar.getClass();
                LinkedHashMap linkedHashMap = h7aVar.b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (Intrinsics.f(((g7a) entry.getKey()).a, eazVar)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.entrySet().iterator();
                while (it.hasNext()) {
                    linkedHashMap.remove(((Map.Entry) it.next()).getKey());
                }
                break;
            default:
                h7a h7aVar2 = (h7a) obj;
                h7aVar2.getClass();
                LinkedHashMap linkedHashMap3 = h7aVar2.b;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                    if (Intrinsics.f(((g7a) entry2.getKey()).a, eazVar)) {
                        linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Iterator it2 = linkedHashMap4.entrySet().iterator();
                while (it2.hasNext()) {
                    linkedHashMap3.remove(((Map.Entry) it2.next()).getKey());
                }
                break;
        }
        return Unit.a;
    }
}
