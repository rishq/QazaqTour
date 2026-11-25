package defpackage;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dd5 implements Comparator {
    public final /* synthetic */ Function1[] b;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        for (Function1 function1 : this.b) {
            int iB = ed5.b((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
            if (iB != 0) {
                return iB;
            }
        }
        return 0;
    }
}
