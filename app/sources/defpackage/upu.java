package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class upu implements v0s, equ {
    public final spu b;
    public final whl c;
    public final opu d;
    public final lju e;
    public Object f = elv.p;

    public upu(spu spuVar, whl whlVar, opu opuVar, lju ljuVar) {
        this.b = spuVar;
        this.c = whlVar;
        this.d = opuVar;
        this.e = ljuVar;
    }

    @Override // defpackage.equ
    public final Bundle a() {
        if (Intrinsics.f(this.f, elv.p)) {
            aaa.b.getClass();
            return ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        }
        Object obj = this.f;
        aaa.b.getClass();
        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        new rpu(bundleX, this.d).v(this.c, obj);
        return bundleX;
    }

    @Override // defpackage.p0s
    public final Object getValue(Object obj, dgh dghVar) {
        zt9 zt9Var = this.b.b;
        dghVar.getClass();
        if (Intrinsics.f(this.f, elv.p)) {
            zt9Var.S("for_you_back_stack", this);
            Bundle bundle = (Bundle) zt9Var.h("for_you_back_stack");
            this.f = bundle == null ? this.e.invoke() : new qpu(bundle, this.d).f(this.c);
        }
        return this.f;
    }

    @Override // defpackage.v0s
    public final void setValue(Object obj, dgh dghVar, Object obj2) {
        dghVar.getClass();
        if (Intrinsics.f(this.f, elv.p)) {
            this.b.b.S("for_you_back_stack", this);
        }
        this.f = obj2;
    }
}
