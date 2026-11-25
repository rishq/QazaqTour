package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ikh {
    public int a;
    public final String b;
    public final ArrayList c;
    public nkh d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public nkh h;
    public final ArrayList i;
    public final LinkedHashMap j;
    public final ArrayList k;
    public final ArrayList l;

    public ikh(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = new ArrayList(0);
        this.e = new ArrayList(0);
        new ArrayList(0);
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.i = new ArrayList(0);
        this.j = new LinkedHashMap(0);
        this.k = new ArrayList(0);
        q2l.a.getClass();
        List listA = p2l.a();
        ArrayList arrayList = new ArrayList(jz4.q(10, listA));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((mch) ((q2l) it.next())).getClass();
            arrayList.add(new dch());
        }
        this.l = arrayList;
    }

    public final String a() {
        return this.b;
    }
}
