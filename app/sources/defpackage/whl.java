package defpackage;

import android.util.SparseArray;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class whl implements egh {
    public final /* synthetic */ byte a;
    public final egh b;
    public final emv c;

    public whl(egh eghVar, byte b) {
        this.a = b;
        eghVar.getClass();
        switch (b) {
            case 1:
                egh eghVarSerializer = cww.Companion.serializer(eghVar);
                this.b = eghVarSerializer;
                this.c = eghVarSerializer.getDescriptor();
                break;
            default:
                this.b = eghVar;
                al6 al6VarB = eghVar.getDescriptor().b();
                this.c = al6VarB instanceof e5r ? ut3.P("kotlinx.coroutines.flow.MutableStateFlow", (e5r) al6VarB) : ut3.Q("kotlinx.coroutines.flow.MutableStateFlow", eghVar.getDescriptor());
                break;
        }
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        byte b = this.a;
        egh eghVar = this.b;
        switch (b) {
            case 0:
                return al6.O(xh8Var.f(eghVar));
            case 1:
                cww cwwVar = (cww) xh8Var.f(eghVar);
                List list = cwwVar.a;
                int size = list.size();
                List list2 = cwwVar.b;
                if (size != list2.size()) {
                    k530.l("Failed requirement.");
                    return null;
                }
                SparseArray sparseArray = new SparseArray(list.size());
                int size2 = list.size();
                for (int i = 0; i < size2; i++) {
                    sparseArray.append(((Number) list.get(i)).intValue(), list2.get(i));
                }
                return sparseArray;
            default:
                List list3 = (List) xh8Var.f((a52) eghVar);
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.addAll(CollectionsKt.M0(list3));
                return snapshotStateList;
        }
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        byte b = this.a;
        emv emvVar = this.c;
        switch (b) {
            case 0:
            case 1:
                return emvVar;
            default:
                return (ra30) emvVar;
        }
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        byte b = this.a;
        egh eghVar = this.b;
        switch (b) {
            case 0:
                vhl vhlVar = (vhl) obj;
                vhlVar.getClass();
                taaVar.v(eghVar, ((e6x) vhlVar).getValue());
                break;
            case 1:
                SparseArray sparseArray = (SparseArray) obj;
                sparseArray.getClass();
                int size = sparseArray.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(Integer.valueOf(sparseArray.keyAt(i)));
                }
                int size2 = sparseArray.size();
                ArrayList arrayList2 = new ArrayList(size2);
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList2.add(sparseArray.valueAt(i2));
                }
                taaVar.v(eghVar, new cww(arrayList, arrayList2));
                break;
            default:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                snapshotStateList.getClass();
                taaVar.v((a52) eghVar, snapshotStateList);
                break;
        }
    }

    public whl(lol lolVar) {
        this.a = (byte) 2;
        a52 a52Var = new a52(lolVar, (byte) 0);
        this.b = a52Var;
        this.c = ut3.Q("androidx.compose.runtime.SnapshotStateList", (z42) a52Var.c);
    }
}
