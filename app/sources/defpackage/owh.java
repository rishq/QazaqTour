package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class owh implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ List e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ owh(uhl uhlVar, ArrayList arrayList, List list, boolean z, byte b) {
        this.b = b;
        this.c = uhlVar;
        this.d = arrayList;
        this.e = list;
        this.f = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        boolean z = this.f;
        List list = this.e;
        ArrayList arrayList = this.d;
        uhl uhlVar = this.c;
        idq idqVar = (idq) obj;
        switch (b) {
            case 0:
                idqVar.b = true;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((qwh) arrayList.get(i)).k(idqVar, z);
                }
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((qwh) list.get(i2)).k(idqVar, z);
                }
                Unit unit = Unit.a;
                idqVar.b = false;
                uhlVar.getValue();
                break;
            default:
                idqVar.b = true;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((t0i) arrayList.get(i3)).l(idqVar, z);
                }
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((t0i) list.get(i4)).l(idqVar, z);
                }
                Unit unit2 = Unit.a;
                idqVar.b = false;
                uhlVar.getValue();
                break;
        }
        return Unit.a;
    }
}
