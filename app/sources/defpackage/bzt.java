package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bzt {
    public final hz0 a;
    public final un8 b;
    public final LinkedHashMap c;

    public bzt(hz0 hz0Var, un8 un8Var) {
        hz0Var.getClass();
        this.a = hz0Var;
        this.b = un8Var;
        this.c = new LinkedHashMap();
    }

    public final void a(v30 v30Var, r30 r30Var, gm0 gm0Var, em0 em0Var) {
        Long lValueOf = v30Var != null ? Long.valueOf(v30Var.a) : null;
        this.a.b(new abm(em0Var, gm0Var, ((pcz) this.b.c).W.isRecording(), r30Var != null ? Long.valueOf(r30Var.a) : null, lValueOf));
    }

    public final void b(v30 v30Var, r30 r30Var, gm0 gm0Var) {
        LinkedHashMap linkedHashMap = this.c;
        if (linkedHashMap.containsKey(gm0Var) && Intrinsics.f(linkedHashMap.get(gm0Var), r30Var)) {
            return;
        }
        linkedHashMap.put(gm0Var, r30Var);
        this.a.b(new bbm(gm0Var, ((pcz) this.b.c).W.isRecording(), r30Var != null ? Long.valueOf(r30Var.a) : null, v30Var != null ? Long.valueOf(v30Var.a) : null));
    }
}
