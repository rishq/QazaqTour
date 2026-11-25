package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tw1 implements m8i {
    public final /* synthetic */ SnapshotStateList a;
    public final /* synthetic */ uhl b;
    public final /* synthetic */ uhl c;

    public tw1(r8i r8iVar, SnapshotStateList snapshotStateList, uhl uhlVar, uhl uhlVar2) {
        this.a = snapshotStateList;
        this.b = uhlVar;
        this.c = uhlVar2;
    }

    @Override // defpackage.m8i
    public final void a() {
        this.b.setValue(Boolean.FALSE);
        SnapshotStateList snapshotStateList = this.a;
        Iterator it = lwi.Z(snapshotStateList).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            uhl uhlVar = this.c;
            if (!zHasNext) {
                uhlVar.setValue(null);
                return;
            }
            rgy rgyVar = (rgy) it.next();
            ivu ivuVar = (ivu) uhlVar.getValue();
            if (ivuVar != null) {
                rgyVar.getClass();
                ivuVar.setChildNodes(CollectionsKt.o0(rgyVar, ivuVar.m));
            }
            snapshotStateList.remove(rgyVar);
            rgyVar.a();
        }
    }
}
