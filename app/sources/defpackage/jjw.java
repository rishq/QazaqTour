package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jjw implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SnapshotStateList c;

    public /* synthetic */ jjw(SnapshotStateList snapshotStateList, byte b) {
        this.b = b;
        this.c = snapshotStateList;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        SnapshotStateList snapshotStateList = this.c;
        switch (b) {
            case 0:
                fvg fvgVar = (fvg) obj;
                if (fvgVar != null) {
                    if (fvgVar instanceof c4r) {
                        snapshotStateList.add(fvgVar);
                    } else if (fvgVar instanceof d4r) {
                        snapshotStateList.remove(((d4r) fvgVar).a);
                    } else if (fvgVar instanceof b4r) {
                        snapshotStateList.remove(((b4r) fvgVar).a);
                    } else if (fvgVar instanceof ar9) {
                        snapshotStateList.add(fvgVar);
                    } else if (fvgVar instanceof br9) {
                        snapshotStateList.remove(((br9) fvgVar).a);
                    } else if (fvgVar instanceof zq9) {
                        snapshotStateList.remove(((zq9) fvgVar).a);
                    }
                }
                break;
            default:
                fvg fvgVar2 = (fvg) obj;
                if (fvgVar2 instanceof c4r) {
                    snapshotStateList.add(fvgVar2);
                } else if (fvgVar2 instanceof d4r) {
                    snapshotStateList.remove(((d4r) fvgVar2).a);
                } else if (fvgVar2 instanceof b4r) {
                    snapshotStateList.remove(((b4r) fvgVar2).a);
                } else if (fvgVar2 instanceof ar9) {
                    snapshotStateList.add(fvgVar2);
                } else if (fvgVar2 instanceof br9) {
                    snapshotStateList.remove(((br9) fvgVar2).a);
                } else if (fvgVar2 instanceof zq9) {
                    snapshotStateList.remove(((zq9) fvgVar2).a);
                }
                break;
        }
        return Unit.a;
    }
}
