package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tx8 extends ie9 {
    public final /* synthetic */ byte a;
    public final List b;
    public final ArrayList c;

    public tx8(List list, ArrayList arrayList, byte b) {
        this.a = b;
        list.getClass();
        switch (b) {
            case 2:
                this.b = list;
                this.c = arrayList;
                break;
            case 3:
                this.b = list;
                this.c = arrayList;
                break;
            default:
                this.b = list;
                this.c = arrayList;
                break;
        }
    }

    @Override // defpackage.ie9
    public final boolean areContentsTheSame(int i, int i2) {
        byte b = this.a;
        List list = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                return Intrinsics.f(arrayList.get(i2), list.get(i));
            case 1:
                return Intrinsics.f((w8q) list.get(i), (w8q) arrayList.get(i2));
            case 2:
                a6z a6zVar = (a6z) arrayList.get(i2);
                a6z a6zVar2 = (a6z) list.get(i);
                if (a6zVar == null || !(a6zVar instanceof a6z)) {
                    k530.a();
                    return false;
                }
                if (a6zVar2 instanceof a6z) {
                    return Intrinsics.f(a6zVar.c, a6zVar2.c);
                }
                return false;
            default:
                return Intrinsics.f(arrayList.get(i2), list.get(i));
        }
    }

    @Override // defpackage.ie9
    public final boolean areItemsTheSame(int i, int i2) {
        byte b = this.a;
        List list = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                return Intrinsics.f(((ux8) arrayList.get(i2)).a, ((ux8) list.get(i)).a);
            case 1:
                return gn1.F(((w8q) list.get(i)).a, ((w8q) arrayList.get(i2)).a);
            case 2:
                return Intrinsics.f(((a6z) list.get(i)).a, ((a6z) arrayList.get(i2)).a);
            default:
                return ((ck00) arrayList.get(i2)).b.equals(((ck00) list.get(i)).b);
        }
    }

    @Override // defpackage.ie9
    public Object getChangePayload(int i, int i2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        List list = this.b;
        switch (b) {
            case 1:
                w8q w8qVar = (w8q) list.get(i);
                w8q w8qVar2 = (w8q) arrayList.get(i2);
                ArrayList arrayList2 = new ArrayList();
                boolean z = w8qVar.b;
                boolean z2 = w8qVar2.b;
                pd00 pd00Var = w8qVar2.a;
                if (z != z2) {
                    arrayList2.add(new x8q(z2));
                }
                if (!w8qVar.a.equals(pd00Var)) {
                    arrayList2.add(new y8q(pd00Var));
                }
                return arrayList2;
            case 2:
            default:
                return super.getChangePayload(i, i2);
            case 3:
                ck00 ck00Var = (ck00) list.get(i);
                ck00 ck00Var2 = (ck00) arrayList.get(i2);
                ck00Var.getClass();
                ck00Var2.getClass();
                List listA = ck00Var2.a();
                List listA2 = ck00Var.a();
                ArrayList arrayList3 = new ArrayList();
                int i3 = 0;
                for (Object obj : listA) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    if (!Intrinsics.f((fk00) obj, (fk00) listA2.get(i3))) {
                        arrayList3.add(obj);
                    }
                    i3 = i4;
                }
                return arrayList3;
        }
    }

    @Override // defpackage.ie9
    public final int getNewListSize() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return arrayList.size();
    }

    @Override // defpackage.ie9
    public final int getOldListSize() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.b.size();
    }

    public tx8(ArrayList arrayList, List list) {
        this.a = (byte) 0;
        list.getClass();
        this.c = arrayList;
        this.b = list;
    }
}
