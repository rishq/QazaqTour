package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: loaded from: classes4.dex */
public final class xos implements Function1 {
    public final boolean b;

    public xos(boolean z) {
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KTypeProjection kTypeProjection = (KTypeProjection) obj;
        kTypeProjection.getClass();
        return (this.b ? "(raw) " : "") + kTypeProjection;
    }
}
