package defpackage;

import com.qazaqtour.qazaqtour.db.MetadataUpdater$UidNameItem;
import com.qazaqtour.qazaqtour.db.a;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class db1 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ db1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                hb1 hb1Var = (hb1) obj5;
                ue1 ue1Var = (ue1) obj4;
                Function1 function1 = (Function1) obj3;
                zks zksVar = (zks) obj2;
                se1 se1Var = (se1) obj;
                ue1 ue1Var2 = hb1Var.c;
                cn3.w0(se1Var, ue1Var2);
                nqw nqwVar = (nqw) se1Var.e;
                Object objC = hb1Var.c(nqwVar.getValue());
                if (!Intrinsics.f(objC, nqwVar.getValue())) {
                    ((nqw) ue1Var2.c).setValue(objC);
                    ((nqw) ue1Var.c).setValue(objC);
                    if (function1 != null) {
                        function1.invoke(hb1Var);
                    }
                    se1Var.a();
                    zksVar.b = true;
                } else if (function1 != null) {
                    function1.invoke(hb1Var);
                }
                return Unit.a;
            default:
                ggz.b bVar = (ggz.b) obj5;
                a aVar = (a) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                hvp hvpVar = (hvp) obj2;
                MetadataUpdater$UidNameItem metadataUpdater$UidNameItem = (MetadataUpdater$UidNameItem) obj;
                metadataUpdater$UidNameItem.getClass();
                try {
                    String uid = metadataUpdater$UidNameItem.getUid();
                    String name = metadataUpdater$UidNameItem.getName();
                    Integer sortOrder = metadataUpdater$UidNameItem.getSortOrder();
                    ggz ggzVar = new ggz(bVar, 0L, uid, name, true, sortOrder != null ? sortOrder.intValue() : 0);
                    aVar.c.checkAttributeExistsAndIsActiveAndNamedCorrectlyAndOrdered(ggzVar);
                    arrayList.add(ggzVar);
                    hvpVar.e("Checked attribute " + ggzVar.getUid());
                    break;
                } catch (Exception e) {
                    StringBuilder sbW = rr4.w("Error with item ", metadataUpdater$UidNameItem.getName(), " - ", metadataUpdater$UidNameItem.getUid(), " - ");
                    sbW.append(e);
                    hvpVar.e(sbW.toString());
                }
                return metadataUpdater$UidNameItem;
        }
    }
}
