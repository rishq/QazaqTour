package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vqp implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SnapshotStateList c;

    public /* synthetic */ vqp(SnapshotStateList snapshotStateList, byte b) {
        this.b = b;
        this.c = snapshotStateList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        SnapshotStateList snapshotStateList = this.c;
        switch (b) {
            case 0:
                uqp uqpVar = (uqp) obj;
                uqpVar.getClass();
                snapshotStateList.add(uqpVar);
                return Unit.a;
            default:
                ((gj9) obj).getClass();
                return new j83(snapshotStateList, (byte) 2);
        }
    }
}
