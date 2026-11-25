package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pl7 implements ta10 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pl7(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // defpackage.ta10
    public final void invoke() {
        Object value;
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                yq7 yq7Var = (yq7) obj3;
                is7 is7Var = (is7) obj2;
                br7 br7Var = (br7) obj;
                at7 at7Var = yq7Var.N;
                List list = is7Var.a;
                List list2 = is7Var.c;
                at7Var.v(isg.c0(list));
                at7Var.w(is7Var.b);
                e6x e6xVar = yq7Var.V;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, br7Var));
                yq7Var.O7(list2, false);
                at7Var.i(br7Var.a, list2);
                break;
            default:
                dl dlVar = (dl) obj3;
                ((at7) dlVar.c).v((List) obj2);
                ((e6x) dlVar.g).l((Set) obj);
                break;
        }
    }
}
