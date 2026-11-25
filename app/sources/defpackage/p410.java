package defpackage;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p410 implements wk6 {
    public final List b;

    public p410(vmr vmrVar) {
        vmrVar.getClass();
        List list = vmrVar.d;
        if ((vmrVar.c & 1) == 1) {
            int i = vmrVar.e;
            list.getClass();
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    iz4.p();
                    throw null;
                }
                pmr pmrVarI = (pmr) obj;
                if (i2 >= i) {
                    pmrVarI.getClass();
                    omr omrVarR = pmr.r(pmrVarI);
                    omrVarR.l(true);
                    pmrVarI = omrVarR.c();
                }
                arrayList.add(pmrVarI);
                i2 = i3;
            }
            list = arrayList;
        }
        list.getClass();
        this.b = list;
    }

    public boolean a(t930 t930Var) {
        List list = this.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            n76 n76Var = (n76) obj;
            n76Var.getClass();
            if (n76Var.b(t930Var) && n76Var.c(n76Var.a.a())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            tgj.d().a(k830.a, "Work " + t930Var.a + " constrained by " + CollectionsKt.b0(arrayList, null, null, null, vxr.t, 31));
        }
        return arrayList.isEmpty();
    }

    public pmr b(int i) {
        return (pmr) this.b.get(i);
    }

    @Override // defpackage.wk6
    public /* bridge */ /* synthetic */ Object l(Task task) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b);
        return Tasks.d(arrayList);
    }

    public p410(List list) {
        this.b = list;
    }

    public p410(bfz bfzVar) {
        bfzVar.getClass();
        f93 f93Var = new f93(bfzVar.a, (byte) 0);
        f93 f93Var2 = new f93(bfzVar.b, (byte) 1);
        f93 f93Var3 = new f93(bfzVar.d, (byte) 4);
        r86 r86Var = bfzVar.c;
        List listJ = iz4.j(f93Var, f93Var2, f93Var3, new f93(r86Var, (byte) 2), new f93(r86Var, (byte) 3), new txm(r86Var), new rxm(r86Var));
        listJ.getClass();
        this.b = listJ;
    }
}
