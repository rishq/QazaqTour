package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m51 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ArrayList i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m51(ArrayList arrayList, byte b) {
        super(1);
        this.h = b;
        this.i = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        ArrayList arrayList = this.i;
        switch (b) {
            case 0:
                idq idqVar = (idq) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    idqVar.r((jdq) arrayList.get(i), 0, 0, 0.0f);
                }
                break;
            case 1:
                idq idqVar2 = (idq) obj;
                int size2 = arrayList.size() - 1;
                if (size2 >= 0) {
                    int i2 = 0;
                    while (true) {
                        idqVar2.r((jdq) arrayList.get(i2), 0, 0, 0.0f);
                        if (i2 != size2) {
                            i2++;
                        }
                    }
                }
                break;
            default:
                idq idqVar3 = (idq) obj;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    idq.v(idqVar3, (jdq) arrayList.get(i3), 0, 0);
                }
                break;
        }
        return Unit.a;
    }
}
