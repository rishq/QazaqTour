package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.mapbox.common.Cancelable;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j83 implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SnapshotStateList b;

    public /* synthetic */ j83(SnapshotStateList snapshotStateList, byte b) {
        this.a = b;
        this.b = snapshotStateList;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        SnapshotStateList snapshotStateList = this.b;
        switch (b) {
            case 0:
                ListIterator listIterator = snapshotStateList.listIterator();
                while (true) {
                    uei ueiVar = (uei) listIterator;
                    if (!ueiVar.hasNext()) {
                        snapshotStateList.clear();
                    } else {
                        ((Cancelable) ueiVar.next()).cancel();
                    }
                    break;
                }
                break;
            case 1:
                ListIterator listIterator2 = snapshotStateList.listIterator();
                while (true) {
                    uei ueiVar2 = (uei) listIterator2;
                    if (!ueiVar2.hasNext()) {
                        snapshotStateList.clear();
                    } else {
                        ((Cancelable) ueiVar2.next()).cancel();
                    }
                    break;
                }
                break;
            default:
                ListIterator listIterator3 = snapshotStateList.listIterator();
                while (true) {
                    uei ueiVar3 = (uei) listIterator3;
                    if (!ueiVar3.hasNext()) {
                        snapshotStateList.clear();
                    } else {
                        ((l4n) ueiVar3.next()).a();
                    }
                    break;
                }
                break;
        }
    }
}
