package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class au4 implements mok {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public au4(int i, int i2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        list.getClass();
        List list2 = list;
        final ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((znk) it.next()).S(e96.b(0, 0, 0, 0, 15)));
        }
        final int i = this.c;
        final int i2 = this.b;
        final boolean z = this.d;
        return ook.w0(ookVar, this.a, i2, new Function1() { // from class: zt4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                idq idqVar = (idq) obj;
                idqVar.getClass();
                ArrayList arrayList2 = arrayList;
                int i3 = 0;
                for (Object obj2 : arrayList2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    idqVar.h((jdq) obj2, (i2 * i3) - (i3 > 0 ? i * i3 : 0), 0, (z && i3 == arrayList2.size() + (-1)) ? 1.0f : 0.0f);
                    i3 = i4;
                }
                return Unit.a;
            }
        });
    }
}
