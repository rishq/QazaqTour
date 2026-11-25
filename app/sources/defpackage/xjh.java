package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xjh implements ckh {
    public int a;
    public String b;
    public String m;
    public nkh n;
    public final ArrayList s;
    public final ArrayList c = new ArrayList(0);
    public final ArrayList d = new ArrayList(1);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList(0);
    public final ArrayList h = new ArrayList(1);
    public final ArrayList i = new ArrayList(0);
    public final ArrayList j = new ArrayList(0);
    public final ArrayList k = new ArrayList(0);
    public final ArrayList l = new ArrayList(0);
    public final ArrayList o = new ArrayList(0);
    public final ArrayList p = new ArrayList(0);
    public final ArrayList q = new ArrayList(0);
    public final LinkedHashMap r = new LinkedHashMap(0);

    public xjh() {
        q2l.a.getClass();
        List listA = p2l.a();
        ArrayList arrayList = new ArrayList(jz4.q(10, listA));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((mch) ((q2l) it.next())).getClass();
            arrayList.add(new ubh());
        }
        this.s = arrayList;
    }

    @Override // defpackage.ckh
    public final ArrayList a() {
        return this.f;
    }

    @Override // defpackage.ckh
    public final ArrayList b() {
        return this.g;
    }

    @Override // defpackage.ckh
    public final ArrayList c() {
        return this.e;
    }

    public final ArrayList d() {
        return this.h;
    }

    public final String e() {
        return this.m;
    }

    public final String f() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        Intrinsics.l("name");
        throw null;
    }
}
