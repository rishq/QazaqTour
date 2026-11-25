package defpackage;

import com.bumptech.glide.Registry$NoSourceEncoderAvailableException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nh8 {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public e0f c;
    public Object d;
    public int e;
    public int f;
    public Class g;
    public yna h;
    public bbo i;
    public uu3 j;
    public Class k;
    public boolean l;
    public boolean m;
    public wgh n;
    public o5r o;
    public kh9 p;
    public boolean q;
    public boolean r;

    public final ArrayList a() {
        boolean z = this.m;
        ArrayList arrayList = this.b;
        if (!z) {
            this.m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i = 0; i < size; i++) {
                s6l s6lVar = (s6l) arrayListB.get(i);
                wgh wghVar = s6lVar.a;
                List list = s6lVar.b;
                if (!arrayList.contains(wghVar)) {
                    arrayList.add(s6lVar.a);
                }
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (!arrayList.contains(list.get(i2))) {
                        arrayList.add(list.get(i2));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z = this.l;
        ArrayList arrayList = this.a;
        if (!z) {
            this.l = true;
            arrayList.clear();
            List listF = this.c.a().f(this.d);
            int size = listF.size();
            for (int i = 0; i < size; i++) {
                s6l s6lVarA = ((u6l) listF.get(i)).a(this.d, this.e, this.f, this.i);
                if (s6lVarA != null) {
                    arrayList.add(s6lVarA);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final x0j c(Class cls) {
        x0j x0jVar;
        Class cls2;
        Class cls3;
        Class cls4;
        x0j x0jVar2;
        ArrayList arrayList;
        abt abtVar;
        Class cls5 = cls;
        bqs bqsVarA = this.c.a();
        Class cls6 = this.g;
        Class cls7 = this.k;
        y0j y0jVar = bqsVarA.i;
        xcl xclVar = (xcl) y0jVar.b.getAndSet(null);
        if (xclVar == null) {
            xclVar = new xcl();
        }
        xclVar.a = cls5;
        xclVar.b = cls6;
        xclVar.c = cls7;
        synchronized (y0jVar.a) {
            x0jVar = (x0j) y0jVar.a.get(xclVar);
        }
        y0jVar.b.set(xclVar);
        bqsVarA.i.getClass();
        if (y0j.c.equals(x0jVar)) {
            return null;
        }
        if (x0jVar != null) {
            return x0jVar;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls8 : bqsVarA.c.N(cls5, cls6)) {
            for (Class cls9 : bqsVarA.f.a(cls8, cls7)) {
                phm phmVar = bqsVarA.c;
                synchronized (phmVar) {
                    arrayList = new ArrayList();
                    Iterator it = ((ArrayList) phmVar.c).iterator();
                    while (it.hasNext()) {
                        List<pat> list = (List) ((HashMap) phmVar.d).get((String) it.next());
                        if (list != null) {
                            for (pat patVar : list) {
                                if (patVar.a.isAssignableFrom(cls5) && cls8.isAssignableFrom(patVar.b)) {
                                    arrayList.add(patVar.c);
                                }
                            }
                        }
                    }
                }
                j3a j3aVar = bqsVarA.f;
                synchronized (j3aVar) {
                    if (cls9.isAssignableFrom(cls8)) {
                        abtVar = gsv.u;
                    } else {
                        Iterator it2 = j3aVar.a.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                            }
                            yn00 yn00Var = (yn00) it2.next();
                            if (yn00Var.a.isAssignableFrom(cls8) && cls9.isAssignableFrom(yn00Var.b)) {
                                abtVar = yn00Var.c;
                                break;
                            }
                            cls5 = cls;
                        }
                    }
                }
                arrayList2.add(new sh8(cls5, cls8, cls9, arrayList, abtVar, bqsVarA.j));
                cls5 = cls;
            }
            cls5 = cls;
        }
        if (arrayList2.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            x0jVar2 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            x0jVar2 = new x0j(cls2, cls3, cls4, arrayList2, bqsVarA.j);
        }
        y0j y0jVar2 = bqsVarA.i;
        synchronized (y0jVar2.a) {
            y0jVar2.a.put(new xcl(cls2, cls3, cls4), x0jVar2 != null ? x0jVar2 : y0j.c);
        }
        return x0jVar2;
    }

    public final uaa d(Object obj) {
        uaa uaaVar;
        yaa yaaVar = this.c.a().b;
        Class<?> cls = obj.getClass();
        synchronized (yaaVar) {
            for (xaa xaaVar : yaaVar.a) {
                if (xaaVar.a.isAssignableFrom(cls)) {
                    uaaVar = xaaVar.b;
                }
            }
            uaaVar = null;
        }
        if (uaaVar != null) {
            return uaaVar;
        }
        throw new Registry$NoSourceEncoderAvailableException(fbu.i(obj.getClass(), "Failed to find source encoder for data class: "));
    }

    public final po00 e(Class cls) {
        po00 po00Var = (po00) this.j.get(cls);
        if (po00Var == null) {
            for (Map.Entry entry : (c52) this.j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    po00Var = (po00) entry.getValue();
                    break;
                }
            }
        }
        if (po00Var != null) {
            return po00Var;
        }
        if (!this.j.isEmpty() || !this.q) {
            return xb10.b;
        }
        i1f.w("Missing transformation for ", cls, ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        return null;
    }
}
