package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t140 extends sy30 {
    public final ArrayList d;
    public final ArrayList e;
    public final gi40 f;

    public t140(String str, ArrayList arrayList, List list, gi40 gi40Var) {
        super(str);
        this.d = new ArrayList();
        this.f = gi40Var;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.d.add(((b140) it.next()).d());
            }
        }
        this.e = new ArrayList(list);
    }

    @Override // defpackage.sy30
    public final b140 a(gi40 gi40Var, List list) {
        g540 g540Var;
        gi40 gi40VarJ = this.f.j();
        g620 g620Var = (g620) gi40VarJ.d;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            g540Var = b140.p1;
            if (i >= size) {
                break;
            }
            if (i < list.size()) {
                gi40VarJ.o((String) arrayList.get(i), ((g620) gi40Var.d).p(gi40Var, (b140) list.get(i)));
            } else {
                gi40VarJ.o((String) arrayList.get(i), g540Var);
            }
            i++;
        }
        for (b140 b140Var : this.e) {
            b140 b140VarP = g620Var.p(gi40VarJ, b140Var);
            if (b140VarP instanceof c340) {
                b140VarP = g620Var.p(gi40VarJ, b140Var);
            }
            if (b140VarP instanceof gx30) {
                return ((gx30) b140VarP).b;
            }
        }
        return g540Var;
    }

    @Override // defpackage.sy30, defpackage.b140
    public final b140 i() {
        return new t140(this);
    }

    public t140(t140 t140Var) {
        super(t140Var.b);
        ArrayList arrayList = new ArrayList(t140Var.d.size());
        this.d = arrayList;
        arrayList.addAll(t140Var.d);
        ArrayList arrayList2 = new ArrayList(t140Var.e.size());
        this.e = arrayList2;
        arrayList2.addAll(t140Var.e);
        this.f = t140Var.f;
    }
}
