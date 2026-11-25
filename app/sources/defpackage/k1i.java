package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class k1i implements Function0 {
    public final /* synthetic */ byte b;
    public final l1i c;

    public /* synthetic */ k1i(l1i l1iVar, byte b) {
        this.b = b;
        this.c = l1iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        l1i l1iVar = this.c;
        switch (b) {
            case 0:
                aal aalVar = l1iVar.e;
                if (aalVar.k) {
                    return cn1.Z((ll5) aalVar.m.getValue(), l1iVar.f);
                }
                cvt.A(aalVar);
                throw null;
            case 1:
                aal aalVar2 = l1iVar.e;
                if (aalVar2.k) {
                    return Boolean.valueOf(cn1.U((ll5) aalVar2.m.getValue(), l1iVar.f));
                }
                cvt.A(aalVar2);
                throw null;
            default:
                bcj bcjVar = l1iVar.h;
                dgh[] dghVarArr = l1i.j;
                boolean zBooleanValue = ((Boolean) bb20.V(bcjVar, dghVarArr[1])).booleanValue();
                evd evdVar = l1iVar.f;
                aal aalVar3 = l1iVar.e;
                if (zBooleanValue) {
                    return juk.b;
                }
                List list = (List) bb20.V(l1iVar.g, dghVarArr[0]);
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((nro) it.next()).w());
                }
                return oo3.G("package view scope for " + evdVar + " in " + aalVar3.getName(), CollectionsKt.t0(arrayList, new rhx(aalVar3, evdVar)));
        }
    }
}
