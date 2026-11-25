package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.IndexedValue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ibw {
    public final String a;
    public final ArrayList b = new ArrayList();
    public Pair c = new Pair("V", null);

    public ibw(phm phmVar, String str, String str2) {
        this.a = str2;
    }

    public final void a(String str, c7h... c7hVarArr) {
        f310 f310Var;
        str.getClass();
        if (c7hVarArr.length == 0) {
            f310Var = null;
        } else {
            u52 u52VarC0 = w52.c0(c7hVarArr);
            int iA = rjk.a(jz4.q(10, u52VarC0));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            Iterator it = u52VarC0.iterator();
            while (true) {
                s3 s3Var = (s3) it;
                if (!((Iterator) s3Var.d).hasNext()) {
                    break;
                }
                IndexedValue indexedValue = (IndexedValue) s3Var.next();
                linkedHashMap.put(Integer.valueOf(indexedValue.a), (c7h) indexedValue.b);
            }
            f310Var = new f310(linkedHashMap);
        }
        this.b.add(new Pair(str, f310Var));
    }

    public final void b(vch vchVar) {
        vchVar.getClass();
        this.c = new Pair(vchVar.getDesc(), null);
    }

    public final void c(String str, c7h... c7hVarArr) {
        str.getClass();
        u52 u52VarC0 = w52.c0(c7hVarArr);
        int iA = rjk.a(jz4.q(10, u52VarC0));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it = u52VarC0.iterator();
        while (true) {
            s3 s3Var = (s3) it;
            if (!((Iterator) s3Var.d).hasNext()) {
                this.c = new Pair(str, new f310(linkedHashMap));
                return;
            } else {
                IndexedValue indexedValue = (IndexedValue) s3Var.next();
                linkedHashMap.put(Integer.valueOf(indexedValue.a), (c7h) indexedValue.b);
            }
        }
    }
}
