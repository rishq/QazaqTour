package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vj7 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ vj7(int i, ArrayList arrayList) {
        this.b = (byte) 1;
        this.c = i;
        this.d = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.c;
        ArrayList arrayList = this.d;
        switch (b) {
            case 0:
                idq idqVar = (idq) obj;
                idqVar.getClass();
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    idqVar.h((jdq) it.next(), i2, 0, 0.0f);
                    i2 += i;
                }
                return Unit.a;
            case 1:
                return Boolean.valueOf(i == (arrayList.size() - 1) - ((Integer) obj).intValue());
            case 2:
                idq idqVar2 = (idq) obj;
                idqVar2.getClass();
                int i3 = 0;
                for (Object obj2 : arrayList) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    idqVar2.r((jdq) obj2, i3 * i, 0, 0.0f);
                    i3 = i4;
                }
                return Unit.a;
            default:
                idq idqVar3 = (idq) obj;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    jdq jdqVar = (jdq) arrayList.get(i5);
                    idqVar3.r(jdqVar, 0, (i - jdqVar.c) / 2, 0.0f);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ vj7(ArrayList arrayList, int i, byte b) {
        this.b = b;
        this.d = arrayList;
        this.c = i;
    }
}
