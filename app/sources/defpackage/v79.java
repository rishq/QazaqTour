package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v79 {
    public static final /* synthetic */ dgh[] j = {new lkr(v79.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0), new lkr(v79.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0)};
    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final ybj d;
    public final ybj e;
    public final ccj f;
    public final bcj g;
    public final bcj h;
    public final /* synthetic */ w79 i;

    public v79(w79 w79Var, List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.i = w79Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            ckl cklVarY = szr.y((dkl) w79Var.b.b, ((xlr) ((s4) obj)).g);
            Object arrayList = linkedHashMap.get(cklVarY);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cklVarY, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.a = a(linkedHashMap);
        w79 w79Var2 = this.i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : list2) {
            ckl cklVarY2 = szr.y((dkl) w79Var2.b.b, ((emr) ((s4) obj2)).g);
            Object arrayList2 = linkedHashMap2.get(cklVarY2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(cklVarY2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        this.b = a(linkedHashMap2);
        ((b79) this.i.b.a).c.getClass();
        w79 w79Var3 = this.i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj3 : list3) {
            ckl cklVarY3 = szr.y((dkl) w79Var3.b.b, ((rmr) ((s4) obj3)).p());
            Object arrayList3 = linkedHashMap3.get(cklVarY3);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap3.put(cklVarY3, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        this.c = a(linkedHashMap3);
        byte b = 0;
        this.d = ((b79) this.i.b.a).a.b(new t79(this, b));
        byte b2 = 1;
        this.e = ((b79) this.i.b.a).a.b(new t79(this, b2));
        this.f = ((b79) this.i.b.a).a.c(new t79(this, (byte) 2));
        w79 w79Var4 = this.i;
        fcj fcjVar = ((b79) w79Var4.b.a).a;
        u79 u79Var = new u79(this, w79Var4, b);
        fcjVar.getClass();
        this.g = new bcj(fcjVar, u79Var);
        w79 w79Var5 = this.i;
        fcj fcjVar2 = ((b79) w79Var5.b.a).a;
        u79 u79Var2 = new u79(this, w79Var5, b2);
        fcjVar2.getClass();
        this.h = new bcj(fcjVar2, u79Var2);
    }

    public static LinkedHashMap a(LinkedHashMap linkedHashMap) throws IOException {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<s4> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
            for (s4 s4Var : iterable) {
                int iC = s4Var.c();
                int iF = ps4.f(iC) + iC;
                if (iF > 4096) {
                    iF = 4096;
                }
                ps4 ps4VarK = ps4.k(byteArrayOutputStream, iF);
                ps4VarK.x(iC);
                s4Var.f(ps4VarK);
                ps4VarK.l();
                arrayList.add(Unit.a);
            }
            linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap2;
    }
}
