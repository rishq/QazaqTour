package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tlg implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vlg c;

    public /* synthetic */ tlg(vlg vlgVar, byte b) {
        this.b = b;
        this.c = vlgVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        String str;
        byte b = this.b;
        vlg vlgVar = this.c;
        switch (b) {
            case 0:
                vlgVar.b.a(d6e.w("is_offline", String.valueOf(!((Boolean) obj).booleanValue())));
                return Unit.a;
            default:
                lxm lxmVar = (lxm) obj;
                hz0 hz0Var = vlgVar.b;
                if (Intrinsics.f(lxmVar, hxm.c)) {
                    str = "offline";
                } else if (Intrinsics.f(lxmVar, ixm.c)) {
                    str = "offline_forced";
                } else if (Intrinsics.f(lxmVar, kxm.c)) {
                    str = "satellite";
                } else if (Intrinsics.f(lxmVar, gxm.c)) {
                    str = "low_bandwidth";
                } else {
                    if (!Intrinsics.f(lxmVar, jxm.c)) {
                        k530.a();
                        return null;
                    }
                    str = "online";
                }
                hz0Var.a(rjk.b(new Pair("connection_level", str)));
                return Unit.a;
        }
    }
}
