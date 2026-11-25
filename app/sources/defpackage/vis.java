package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vis extends wis {
    public vis(String str, List list, List list2, ofy ofyVar) {
        ais aisVar = new ais((byte) 6);
        list.getClass();
        list2.getClass();
        ofyVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!list2.contains(((ifu) obj).a)) {
                arrayList.add(obj);
            }
        }
        super(str, arrayList, ofyVar, aisVar);
    }
}
