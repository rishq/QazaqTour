package defpackage;

import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b5c extends Value {
    public Object a;

    public b5c(List list) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(uny.e(it.next()));
        }
        super((List<Value>) arrayList);
        this.a = list;
    }

    public b5c(long j) {
        super(j);
        this.a = Long.valueOf(j);
    }

    public b5c(boolean z) {
        super(z);
        this.a = Boolean.valueOf(z);
    }

    public b5c(String str) {
        super(str);
        this.a = str;
    }

    public b5c(double d) {
        super(d);
        this.a = Double.valueOf(d);
    }

    public b5c(y4c y4cVar) {
        ArrayList arrayList = new ArrayList();
        String str = y4cVar.a;
        arrayList.add(new Value(str));
        ArrayList arrayList2 = y4cVar.b;
        arrayList.addAll(arrayList2);
        super((List<Value>) arrayList);
        if ("literal".equals(str)) {
            this.a = ((b5c) CollectionsKt.d0(arrayList2)).a;
        }
    }
}
