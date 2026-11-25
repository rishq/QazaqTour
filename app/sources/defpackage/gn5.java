package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class gn5 implements Function {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gn5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return ((qk) obj2).invoke(obj);
            case 1:
                return (f7a) ((b7a) obj2).invoke(obj);
            case 2:
                c1v c1vVar = (c1v) obj2;
                ut2 ut2Var = (ut2) obj;
                nhj nhjVar = c1vVar.b;
                bu2 bu2Var = (bu2) c1vVar.e.apply(ut2Var);
                if (bu2Var == null) {
                    bu2Var = bu2.c;
                }
                return b1v.g ? new j5c(nhjVar, ut2Var, bu2Var) : new b1v(nhjVar, ut2Var, bu2Var);
            case 3:
                ArrayList arrayList = (ArrayList) obj2;
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getKey() != null) {
                    rbc.f();
                    return null;
                }
                if (entry.getKey() == null && entry.getValue() == null) {
                    return new yps(new tm20(new ArrayList(arrayList)));
                }
                rbc.f();
                return null;
            case 4:
                i1v i1vVar = (i1v) obj2;
                ut2 ut2Var2 = (ut2) obj;
                du2 du2Var = i1vVar.e;
                List list = i1vVar.c;
                cu2 cu2Var = (cu2) i1vVar.h.apply(ut2Var2);
                if (cu2Var == null) {
                    cu2Var = cu2.a;
                }
                return new h1v(du2Var, ut2Var2, list, cu2Var);
            default:
                s1v s1vVar = (s1v) obj2;
                ut2 ut2Var3 = (ut2) obj;
                xaz xazVar = s1vVar.b;
                pv2 pv2Var = (pv2) s1vVar.d.apply(ut2Var3);
                if (pv2Var == null) {
                    pv2Var = pv2.b;
                }
                return o1v.e ? new p5c(xazVar, ut2Var3, pv2Var) : new o1v(xazVar, ut2Var3, pv2Var);
        }
    }
}
