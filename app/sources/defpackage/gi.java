package defpackage;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gi implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long d;

    public /* synthetic */ gi(Object obj, long j, byte b) {
        this.b = b;
        this.c = obj;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Context context = (Context) this.c;
                Long lValueOf = Long.valueOf(this.d);
                ydg ydgVar = obq.c;
                ri1.a.getClass();
                return obq.h(lValueOf, ydgVar, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), 2);
            case 1:
                return obq.i((Context) this.c, Long.valueOf(this.d));
            default:
                j5l j5lVar = (j5l) this.c;
                long j = this.d;
                j5lVar.d = nuv.g(new f0q(j), j5lVar.d);
                return Unit.a;
        }
    }
}
