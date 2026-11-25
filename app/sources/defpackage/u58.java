package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u58 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ u58(String str, List list, byte b) {
        this.b = b;
        this.c = str;
        this.d = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        int i = 1;
        List list = this.d;
        String str = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1(str);
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ufuVarI1.I(i, (String) it.next());
                        i++;
                    }
                    ufuVarI1.g1();
                    return Integer.valueOf(swi.z(ofuVar));
                } finally {
                    ufuVarI1.close();
                }
            case 1:
                ofuVar.getClass();
                ufu ufuVarI2 = ofuVar.i1(str);
                try {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ufuVarI2.p(i, ((Number) it2.next()).longValue());
                        i++;
                    }
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI2.g1()) {
                        arrayList.add(Long.valueOf(ufuVarI2.getLong(0)));
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI2.close();
                }
            case 2:
                ofuVar.getClass();
                ufu ufuVarI3 = ofuVar.i1(str);
                try {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ufuVarI3.p(i, ((Number) it3.next()).longValue());
                        i++;
                    }
                    ufuVarI3.g1();
                    return Unit.a;
                } finally {
                    ufuVarI3.close();
                }
            default:
                ofuVar.getClass();
                ufu ufuVarI4 = ofuVar.i1(str);
                try {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        ufuVarI4.p(i, ((Number) it4.next()).longValue());
                        i++;
                    }
                    ufuVarI4.g1();
                    return Unit.a;
                } finally {
                    ufuVarI4.close();
                }
        }
    }
}
