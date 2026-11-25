package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jj6 {
    public final SnapshotStateList a = new SnapshotStateList();

    public static void b(jj6 jj6Var, Function2 function2, gh5 gh5Var, Function0 function0, int i) {
        if ((i & 8) != 0) {
            gh5Var = null;
        }
        jj6Var.a.add(new gh5(true, -1789283891, new kzh(function2, jj6Var, gh5Var, function0)));
    }

    public final void a(ij6 ij6Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-798501095);
        int i2 = (wceVar.h(ij6Var) ? 4 : 2) | i | (wceVar.h(this) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            SnapshotStateList snapshotStateList = this.a;
            int size = snapshotStateList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((y3e) snapshotStateList.get(i3)).invoke(ij6Var, wceVar, Integer.valueOf(i2 & 14));
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(this, ij6Var, i, (byte) 18);
        }
    }
}
