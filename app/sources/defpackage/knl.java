package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class knl implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pp00 c;

    public /* synthetic */ knl(pp00 pp00Var, byte b) {
        this.b = b;
        this.c = pp00Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        pp00 pp00Var = this.c;
        switch (b) {
            case 0:
                return Boolean.valueOf(pp00Var.h());
            case 1:
                return Boolean.valueOf(!Intrinsics.f(((nqw) pp00Var.d).getValue(), pp00Var.a.j0()) || pp00Var.h() || ((Boolean) ((nqw) pp00Var.h).getValue()).booleanValue());
            default:
                return Long.valueOf(pp00Var.b());
        }
    }
}
