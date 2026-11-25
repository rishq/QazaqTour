package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yx implements Function2 {
    public final /* synthetic */ gh5 b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ Function2 d;
    public final /* synthetic */ Function2 e;
    public final /* synthetic */ rwv f;
    public final /* synthetic */ long g;
    public final /* synthetic */ long h;

    public yx(gh5 gh5Var, o7l o7lVar, Function2 function2, Function2 function3, rwv rwvVar, long j, long j2) {
        this.b = gh5Var;
        this.c = o7lVar;
        this.d = function2;
        this.e = function3;
        this.f = rwvVar;
        this.g = j;
        this.h = j2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Number) obj2).intValue();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
            zx.b(this.b, this.c, this.d, this.e, this.f, this.g, this.h, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}
