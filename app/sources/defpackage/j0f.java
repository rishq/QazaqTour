package defpackage;

import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j0f {
    public HashMap a;

    public j0f(List list) {
        list.getClass();
        HashMap map = new HashMap();
        this.a = map;
        map.put("tilejson", new Value("2.1.0"));
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new Value((String) it.next()));
        }
        map.put("tiles", new Value((List<Value>) arrayList));
    }

    public j0f(byte b) {
        switch (b) {
            case 1:
                this.a = new HashMap();
                new HashMap();
                break;
            default:
                this.a = new HashMap();
                break;
        }
    }
}
