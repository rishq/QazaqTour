package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface nuu {
    default Map a() {
        Map map;
        nnl nnlVar = (nnl) CollectionsKt.f0(b());
        if (nnlVar != null && (map = nnlVar.c) != null) {
            return map;
        }
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        return aaaVar;
    }

    List b();

    List c();

    gh5 getContent();

    Object getKey();
}
