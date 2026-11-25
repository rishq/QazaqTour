package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uj5 extends RuntimeException {
    public final ygl b;
    public final ygl c;
    public final igl d;
    public final int e;

    public uj5(ygl yglVar, ygl yglVar2, igl iglVar, int i, Exception exc) {
        super(exc);
        this.b = yglVar;
        this.c = yglVar2;
        this.d = iglVar;
        this.e = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List listC;
        StringBuilder sb = new StringBuilder("\n            |Failed to execute op number ");
        sb.append(this.e);
        sb.append(":\n            |");
        olv olvVarA = slv.a(new tj5(this, null));
        if (olvVarA.hasNext()) {
            Object next = olvVarA.next();
            if (olvVarA.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (olvVarA.hasNext()) {
                    arrayList.add(olvVarA.next());
                }
                listC = arrayList;
            } else {
                listC = a.c(next);
            }
        } else {
            listC = y9a.b;
        }
        sb.append(CollectionsKt.b0(CollectionsKt.G0(50, listC), "\n", null, null, null, 62));
        sb.append("\n            ");
        return ndx.d(sb.toString());
    }
}
