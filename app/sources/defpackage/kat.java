package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kat implements p78, m78 {
    public final rh8 b;
    public final nh8 c;
    public int d;
    public int e = -1;
    public wgh f;
    public List g;
    public int h;
    public volatile s6l i;
    public File j;
    public lat k;

    public kat(nh8 nh8Var, rh8 rh8Var) {
        this.c = nh8Var;
        this.b = rh8Var;
    }

    @Override // defpackage.p78
    public final boolean b() {
        List list;
        ArrayList arrayListM;
        ArrayList arrayListA = this.c.a();
        boolean z = false;
        if (!arrayListA.isEmpty()) {
            nh8 nh8Var = this.c;
            bqs bqsVarA = nh8Var.c.a();
            Class<?> cls = nh8Var.d.getClass();
            Class cls2 = nh8Var.g;
            Class cls3 = nh8Var.k;
            tab tabVar = bqsVarA.h;
            xcl xclVar = (xcl) ((AtomicReference) tabVar.b).getAndSet(null);
            if (xclVar == null) {
                xclVar = new xcl(cls, cls2, cls3);
            } else {
                xclVar.a = cls;
                xclVar.b = cls2;
                xclVar.c = cls3;
            }
            synchronized (((j52) tabVar.c)) {
                list = (List) ((j52) tabVar.c).get(xclVar);
            }
            ((AtomicReference) tabVar.b).set(xclVar);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                p9b p9bVar = bqsVarA.a;
                synchronized (p9bVar) {
                    arrayListM = ((pl40) p9bVar.c).m(cls);
                }
                Iterator it = arrayListM.iterator();
                while (it.hasNext()) {
                    for (Class cls4 : bqsVarA.c.N((Class) it.next(), cls2)) {
                        if (!bqsVarA.f.a(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                            arrayList.add(cls4);
                        }
                    }
                }
                tab tabVar2 = bqsVarA.h;
                List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                synchronized (((j52) tabVar2.c)) {
                    ((j52) tabVar2.c).put(new xcl(cls, cls2, cls3), listUnmodifiableList);
                }
                list2 = arrayList;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List list3 = this.g;
                    if (list3 != null && this.h < list3.size()) {
                        this.i = null;
                        while (!z && this.h < this.g.size()) {
                            List list4 = this.g;
                            int i = this.h;
                            this.h = i + 1;
                            u6l u6lVar = (u6l) list4.get(i);
                            File file = this.j;
                            nh8 nh8Var2 = this.c;
                            this.i = u6lVar.a(file, nh8Var2.e, nh8Var2.f, nh8Var2.i);
                            if (this.i != null && this.c.c(this.i.c.a()) != null) {
                                this.i.c.d(this.c.o, this);
                                z = true;
                            }
                        }
                        return z;
                    }
                    int i2 = this.e + 1;
                    this.e = i2;
                    if (i2 >= list2.size()) {
                        int i3 = this.d + 1;
                        this.d = i3;
                        if (i3 >= arrayListA.size()) {
                            break;
                        }
                        this.e = 0;
                    }
                    wgh wghVar = (wgh) arrayListA.get(this.d);
                    Class cls5 = (Class) list2.get(this.e);
                    po00 po00VarE = this.c.e(cls5);
                    nh8 nh8Var3 = this.c;
                    this.k = new lat(nh8Var3.c.a, wghVar, nh8Var3.n, nh8Var3.e, nh8Var3.f, po00VarE, cls5, nh8Var3.i);
                    File fileB = nh8Var3.h.a().b(this.k);
                    this.j = fileB;
                    if (fileB != null) {
                        this.f = wghVar;
                        this.g = this.c.c.a().f(fileB);
                        this.h = 0;
                    }
                }
            } else if (!File.class.equals(this.c.k)) {
                StringBuilder sb = new StringBuilder("Failed to find any load path from ");
                sb.append(this.c.d.getClass());
                cjd.h(sb, " to ", this.c.k);
                return false;
            }
        }
        return false;
    }

    @Override // defpackage.p78
    public final void cancel() {
        s6l s6lVar = this.i;
        if (s6lVar != null) {
            s6lVar.c.cancel();
        }
    }

    @Override // defpackage.m78
    public final void f(Exception exc) {
        this.b.a(this.k, exc, this.i.c, c98.RESOURCE_DISK_CACHE);
    }

    @Override // defpackage.m78
    public final void n(Object obj) {
        this.b.c(this.f, obj, this.i.c, c98.RESOURCE_DISK_CACHE, this.k);
    }
}
