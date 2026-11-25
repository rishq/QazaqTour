package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jw8 {
    public final ks a;
    public final SnapshotStateList b;

    public jw8(ks ksVar) {
        ksVar.getClass();
        this.a = ksVar;
        this.b = al6.u0(lw8.a);
    }

    public final void a() {
        SnapshotStateList snapshotStateList = this.b;
        if (snapshotStateList.size() > 1) {
            snapshotStateList.remove(snapshotStateList.size() - 1);
            Object objD0 = CollectionsKt.d0(snapshotStateList);
            pw8 pw8Var = objD0 instanceof pw8 ? (pw8) objD0 : null;
            if (pw8Var != null) {
                f7w f7wVarA = pw8Var.a();
                ks ksVar = this.a;
                if (f7wVarA != ksVar.g()) {
                    ksVar.b(pw8Var.a());
                }
            }
        }
    }

    public final void b(qw8 qw8Var) {
        f7w f7wVarA;
        SnapshotStateList snapshotStateList = this.b;
        if (Intrinsics.f(CollectionsKt.d0(snapshotStateList), qw8Var)) {
            return;
        }
        snapshotStateList.add(qw8Var);
        pw8 pw8Var = qw8Var instanceof pw8 ? (pw8) qw8Var : null;
        if (pw8Var == null || (f7wVarA = pw8Var.a()) == null) {
            return;
        }
        ks ksVar = this.a;
        f7w f7wVar = f7wVarA != ksVar.g() ? f7wVarA : null;
        if (f7wVar != null) {
            ksVar.b(f7wVar);
        }
    }
}
