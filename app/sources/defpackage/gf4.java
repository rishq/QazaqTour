package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gf4 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ gf4(ArrayList arrayList, byte b) {
        this.b = b;
        this.c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int size;
        y60 y60Var;
        byte b = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                size = arrayList.size();
                break;
            case 1:
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ysb ysbVar = ((yob) it.next()).d;
                    v30 v30Var = (ysbVar == null || (y60Var = ysbVar.c) == null) ? null : new v30(y60Var.b);
                    if (v30Var != null) {
                        arrayList2.add(v30Var);
                    }
                }
                return CollectionsKt.Q0(arrayList2);
            case 2:
                size = arrayList.size();
                break;
            default:
                size = arrayList.size();
                break;
        }
        return Integer.valueOf(size);
    }
}
