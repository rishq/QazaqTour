package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kjz {
    public static ArrayList a(List list) {
        ggz ggzVar;
        Object next;
        Set<String> set = ljz.f;
        ArrayList arrayList = new ArrayList();
        for (String str : set) {
            kjz kjzVar = ljz.d;
            ljz ljzVar = null;
            if (list != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.f(((ggz) next).getUid(), str));
                ggzVar = (ggz) next;
            } else {
                ggzVar = null;
            }
            if (ggzVar != null) {
                if (ggzVar.getAttributeType() != ggz.b.Obstacle) {
                    ggzVar = null;
                }
                if (ggzVar != null) {
                    String uid = ggzVar.getUid();
                    uid.getClass();
                    String name = ggzVar.getName();
                    name.getClass();
                    ljzVar = new ljz(uid, name, (x8g) ljz.e.get(ggzVar.getUid()));
                }
            }
            if (ljzVar != null) {
                arrayList.add(ljzVar);
            }
        }
        return arrayList;
    }
}
