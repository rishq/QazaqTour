package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uwl {
    public final SnapshotStateList a;

    public uwl(kol kolVar) {
        this.a = al6.u0(kolVar);
    }

    public final kol a() {
        return (kol) CollectionsKt.d0(this.a);
    }

    public final void b() {
        SnapshotStateList snapshotStateList = this.a;
        if (snapshotStateList.size() == 1) {
            return;
        }
        oz4.D(snapshotStateList);
    }

    public final void c() {
        SnapshotStateList snapshotStateList = this.a;
        zu00 zu00Var = zu00.a;
        int iIndexOf = snapshotStateList.indexOf(zu00Var);
        if (iIndexOf < 0) {
            snapshotStateList.add(zu00Var);
        } else {
            while (snapshotStateList.size() > iIndexOf + 1) {
                snapshotStateList.remove(snapshotStateList.size() - 1);
            }
        }
    }

    public uwl(SnapshotStateList snapshotStateList) {
        snapshotStateList.getClass();
        this.a = snapshotStateList;
    }
}
