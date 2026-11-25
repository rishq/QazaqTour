package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s3f extends nah {
    public static final s3f b = new s3f(cn3.i(r3f.Companion.serializer()));

    @Override // defpackage.nah
    public final w8h a(k9h k9hVar) {
        k9hVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (k9h k9hVar2 : l9h.f(k9hVar).b) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            k9h k9hVar3 = l9h.f(k9hVar2).get(0);
            k9hVar3.getClass();
            k9h k9hVar4 = l9h.f(k9hVar2).get(1);
            k9hVar4.getClass();
            arrayList.add(new bah(linkedHashMap));
        }
        return new w8h(arrayList);
    }
}
