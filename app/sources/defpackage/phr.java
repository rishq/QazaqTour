package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class phr implements mok {
    public final /* synthetic */ shr a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;

    /* JADX WARN: Multi-variable type inference failed */
    public phr(shr shrVar, long j, int i, int i2, int i3) {
        this.a = shrVar;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        list.getClass();
        List list2 = list;
        final ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((znk) it.next()).S(this.b));
        }
        int size = arrayList.size();
        final shr shrVar = this.a;
        int iB = shrVar.b(size);
        int iC = shrVar.c(arrayList.size());
        final int i = this.c;
        final byte b = this.d;
        final int i2 = this.e;
        return ook.w0(ookVar, iB, iC, new Function1() { // from class: ohr
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                int i4 = i;
                int i5 = 0;
                int i6 = i4;
                int i7 = 0;
                for (Object obj2 : arrayList) {
                    int i8 = i5 + 1;
                    if (i5 < 0) {
                        iz4.p();
                        throw null;
                    }
                    jdq jdqVar = (jdq) obj2;
                    idqVar.r(jdqVar, i6, i7, 0.0f);
                    shr shrVar2 = shrVar;
                    boolean z = shrVar2 instanceof qhr;
                    int i9 = i2;
                    if (z) {
                        if (i8 % b == 0) {
                            i6 = i4;
                            i7 = jdqVar.c + i9 + i7;
                        } else {
                            i3 = jdqVar.b;
                        }
                        i5 = i8;
                    } else {
                        if (!(shrVar2 instanceof rhr)) {
                            k530.a();
                            return null;
                        }
                        i3 = jdqVar.b;
                    }
                    i6 = i3 + i9 + i6;
                    i5 = i8;
                }
                return Unit.a;
            }
        });
    }
}
