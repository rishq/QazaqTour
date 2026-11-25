package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ej5 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ ej5(String str, ArrayList arrayList, byte b) {
        this.b = b;
        this.c = str;
        this.d = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        int i = 1;
        ArrayList arrayList = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.k(mivVar, 0);
                jiv.g(mivVar, str);
                jiv.h(mivVar, arrayList);
                return Unit.a;
            case 1:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1(str);
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ufuVarI1.p(i, ((Number) it.next()).longValue());
                        i++;
                    }
                    ufuVarI1.g1();
                    return Unit.a;
                } finally {
                    ufuVarI1.close();
                }
            case 2:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1(str);
                try {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ufuVarI2.p(i, ((Number) it2.next()).longValue());
                        i++;
                    }
                    ufuVarI2.g1();
                    return Unit.a;
                } finally {
                    ufuVarI2.close();
                }
            case 3:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1(str);
                try {
                    Iterator it3 = arrayList.iterator();
                    int i2 = 1;
                    while (it3.hasNext()) {
                        ufuVarI3.p(i2, ((Number) it3.next()).longValue());
                        i2++;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI3.g1()) {
                        arrayList2.add(new oj00(ufuVarI3.getLong(0), ufuVarI3.Q0(1), ufuVarI3.isNull(2) ? null : ufuVarI3.Q0(2), ufuVarI3.isNull(3) ? null : ufuVarI3.Q0(3), ufuVarI3.isNull(4) ? null : ufuVarI3.Q0(4), ufuVarI3.isNull(5) ? null : ufuVarI3.Q0(5)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI3.close();
                }
            default:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.k(mivVar2, 0);
                jiv.g(mivVar2, str);
                jiv.h(mivVar2, arrayList);
                return Unit.a;
        }
    }
}
