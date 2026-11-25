package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class emd {
    public final short a;
    public final List b;
    public final List c;
    public final List d;

    /* JADX WARN: Type inference failed for: r3v2, types: [int, short] */
    public emd(emd emdVar) {
        this.b = Collections.unmodifiableList((ArrayList) emdVar.b);
        this.c = Collections.unmodifiableList((ArrayList) emdVar.c);
        this.d = Collections.unmodifiableList((ArrayList) emdVar.d);
        this.a = emdVar.a;
    }

    public emd(h3l h3lVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.c = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.d = arrayList3;
        this.a = (short) 5000;
        arrayList.add(h3lVar);
        arrayList2.add(h3lVar);
        arrayList3.add(h3lVar);
    }
}
