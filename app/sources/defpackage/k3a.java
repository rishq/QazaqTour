package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k3a implements p8f {
    public final ArrayList b;

    public k3a() {
        this.b = new ArrayList();
    }

    @Override // defpackage.p8f
    public Object a(Object obj) {
        return (String) obj;
    }

    @Override // defpackage.p8f
    public Iterator b() {
        return this.b.iterator();
    }

    public k3a(ArrayList arrayList) {
        this.b = arrayList;
    }
}
