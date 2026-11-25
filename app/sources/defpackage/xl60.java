package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xl60 implements sl60 {
    public static final /* synthetic */ int c = 0;
    public final List a;
    public final List b;

    static {
        tl60.a(Collections.EMPTY_SET);
    }

    public /* synthetic */ xl60(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public static f000 a(int i, int i2) {
        return new f000(i, i2);
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Set g() {
        List list = this.a;
        int size = list.size();
        List list2 = this.b;
        ArrayList arrayList = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i = 0; i < size2; i++) {
            Collection collection = (Collection) ((wl60) list2.get(i)).g();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSet = new HashSet(size < 3 ? size + 1 : size < 1073741824 ? (int) ((size / 0.75f) + 1.0f) : Integer.MAX_VALUE);
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object objG = ((wl60) list.get(i2)).g();
            objG.getClass();
            hashSet.add(objG);
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            for (Object obj : (Collection) arrayList.get(i3)) {
                obj.getClass();
                hashSet.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
