package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w6w {
    public final float a;
    public final lr b;
    public final me c;
    public final o1 d;
    public final List e;
    public final LinkedHashMap f;
    public final float g;
    public final float h;

    public w6w(Map map, float f, lr lrVar, me meVar, o1 o1Var) {
        f8v f8vVar;
        f7w sheetState;
        this.a = f;
        this.b = lrVar;
        this.c = meVar;
        this.d = o1Var;
        this.e = CollectionsKt.B0(map.values(), new y0o((byte) 29));
        psg.K(map);
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iA = rjk.a(jz4.q(10, setEntrySet));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Map.Entry entry : setEntrySet) {
            f8v f8vVar2 = (f8v) entry.getKey();
            c8v c8vVar = (c8v) entry.getValue();
            f7w sheetState2 = f8vVar2.getSheetState();
            q9v q9vVar = c8vVar.b;
            float f2 = this.a;
            float fB = b(f8vVar2, true);
            q9vVar.getClass();
            if (!q9vVar.equals(o9v.a)) {
                if (q9vVar instanceof p9v) {
                    fB += ((p9v) q9vVar).a;
                } else if (q9vVar.equals(k9v.a)) {
                    fB = f2;
                } else if (q9vVar instanceof n9v) {
                    fB = (1.0f * f2) - ((n9v) q9vVar).a;
                } else if (q9vVar.equals(l9v.a)) {
                    fB = 0.0f;
                } else {
                    if (!(q9vVar instanceof m9v)) {
                        k530.a();
                        throw null;
                    }
                    fB = f2 * ((m9v) q9vVar).a;
                }
            }
            linkedHashMap.put(sheetState2, (fp9) ixr.i(new fp9(fB), new fp9(0.0f), new fp9(f2)));
        }
        this.f = linkedHashMap;
        fp9 fp9Var = (fp9) CollectionsKt.g0(linkedHashMap.values());
        fp9 fp9Var2 = new fp9(fp9Var != null ? fp9Var.b : 0.0f);
        lr lrVar2 = this.b;
        c8v c8vVar2 = (c8v) CollectionsKt.f0(this.e);
        Object obj = (Comparable) lrVar2.invoke((c8vVar2 == null || (f8vVar = c8vVar2.a) == null || (sheetState = f8vVar.getSheetState()) == null) ? f7w.Collapsed : sheetState);
        fp9Var2 = fp9Var2.compareTo(obj) < 0 ? obj : fp9Var2;
        fp9 fp9Var3 = new fp9(this.a);
        float f3 = (fp9Var2.compareTo(fp9Var3) > 0 ? fp9Var3 : fp9Var2).b;
        this.g = f3;
        fp9 fp9Var4 = new fp9(b(f8v.Expanded, true) - f3);
        fp9 fp9Var5 = new fp9(0.0f);
        this.h = (fp9Var4.compareTo(fp9Var5) < 0 ? fp9Var5 : fp9Var4).b;
    }

    public final f7w a(f7w f7wVar) {
        Object obj;
        f7w f7wVar2;
        f7wVar.getClass();
        LinkedHashMap linkedHashMap = this.f;
        if (!linkedHashMap.containsKey(f7wVar)) {
            Iterator it = linkedHashMap.entrySet().iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    fp9 fp9Var = (fp9) ((Map.Entry) next).getValue();
                    float f = fp9Var.b;
                    do {
                        Object next2 = it.next();
                        fp9 fp9Var2 = (fp9) ((Map.Entry) next2).getValue();
                        float f2 = fp9Var2.b;
                        if (fp9Var.compareTo(fp9Var2) > 0) {
                            next = next2;
                            fp9Var = fp9Var2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry != null && (f7wVar2 = (f7w) entry.getKey()) != null) {
                return f7wVar2;
            }
        }
        return f7wVar;
    }

    public final float b(f8v f8vVar, boolean z) {
        List list = this.e;
        ArrayList<c8v> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((c8v) obj).a.getOrder$infra_ui_denali() <= f8vVar.getOrder$infra_ui_denali()) {
                arrayList.add(obj);
            }
        }
        float f = ((fp9) this.b.invoke(f8vVar.getSheetState())).b + (z ? ((fp9) this.d.invoke(f8vVar.getSheetState())).b : 0.0f);
        for (c8v c8vVar : arrayList) {
            f += ((fp9) this.c.invoke(c8vVar, c8vVar.a(f8vVar.getSheetState()))).b;
        }
        return f;
    }
}
