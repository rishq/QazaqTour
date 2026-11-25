package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ply {
    public huh a;
    public j39 b;
    public fqd c;
    public ioy d;
    public Object e;
    public final uhl f = b.d(Boolean.TRUE, vlf.t);
    public long g;

    public ply(huh huhVar, j39 j39Var, fqd fqdVar, ioy ioyVar, Object obj) {
        this.a = huhVar;
        this.b = j39Var;
        this.c = fqdVar;
        this.d = ioyVar;
        this.e = obj;
        this.g = jky.a(this.d, this.b, this.c, jky.a, 1);
    }

    public static void a(ply plyVar, huh huhVar, j39 j39Var, ioy ioyVar, int i) {
        if ((i & 1) != 0) {
            huhVar = plyVar.a;
        }
        if ((i & 2) != 0) {
            j39Var = plyVar.b;
        }
        fqd fqdVar = plyVar.c;
        if ((i & 8) != 0) {
            ioyVar = plyVar.d;
        }
        Object obj = plyVar.e;
        huh huhVar2 = plyVar.a;
        uhl uhlVar = plyVar.f;
        if (huhVar == huhVar2 && Intrinsics.f(j39Var, plyVar.b) && Intrinsics.f(fqdVar, plyVar.c) && Intrinsics.f(ioyVar, plyVar.d)) {
            if (Intrinsics.f(obj, plyVar.e)) {
                return;
            }
            plyVar.e = obj;
            ((nqw) uhlVar).setValue(Boolean.TRUE);
            return;
        }
        plyVar.a = huhVar;
        plyVar.b = j39Var;
        plyVar.c = fqdVar;
        plyVar.d = ioyVar;
        ((nqw) uhlVar).setValue(Boolean.TRUE);
    }
}
