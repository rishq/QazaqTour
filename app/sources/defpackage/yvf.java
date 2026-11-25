package defpackage;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import androidx.media3.common.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yvf extends zvf {
    public static final yvf m;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public final a h;
    public final List i;
    public final Map j;
    public final List k;
    public final ijc l;

    static {
        List list = Collections.EMPTY_LIST;
        m = new yvf("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list, null);
    }

    public yvf(String str, List list, List list2, List list3, List list4, List list5, List list6, a aVar, List list7, boolean z, Map map, List list8, ijc ijcVar) {
        super(str, list, z);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list2.size(); i++) {
            Uri uri = ((xvf) list2.get(i)).a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(arrayList, list3);
        b(arrayList, list4);
        b(arrayList, list5);
        b(arrayList, list6);
        Collections.unmodifiableList(arrayList);
        this.d = Collections.unmodifiableList(list2);
        this.e = Collections.unmodifiableList(list3);
        this.f = Collections.unmodifiableList(list4);
        this.g = Collections.unmodifiableList(list5);
        Collections.unmodifiableList(list6);
        this.h = aVar;
        this.i = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.j = Collections.unmodifiableMap(map);
        this.k = Collections.unmodifiableList(list8);
        this.l = ijcVar;
    }

    public static void b(ArrayList arrayList, List list) {
        for (int i = 0; i < list.size(); i++) {
            Uri uri = ((wvf) list.get(i)).a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList c(List list, List list2, int i) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            Object obj = list.get(i2);
            for (int i3 = 0; i3 < list2.size(); i3++) {
                StreamKey streamKey = (StreamKey) list2.get(i3);
                if (streamKey.c == i && streamKey.d == i2) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.zvf
    public final Object a(List list) {
        ArrayList arrayListC = c(this.d, list, 0);
        List list2 = Collections.EMPTY_LIST;
        return new yvf(this.a, this.b, arrayListC, list2, c(this.f, list, 1), c(this.g, list, 2), list2, this.h, this.i, this.c, this.j, this.k, this.l);
    }
}
