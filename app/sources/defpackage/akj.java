package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class akj extends unh implements Function0 {
    public final /* synthetic */ ckj h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;
    public final /* synthetic */ ldq k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akj(ckj ckjVar, long j, long j2, ldq ldqVar) {
        super(0);
        this.h = ckjVar;
        this.i = j;
        this.j = j2;
        this.k = ldqVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ckj ckjVar = this.h;
        ckjVar.T0().b = false;
        ckjVar.T0().c = this.i;
        ckjVar.T0().d = this.j;
        Function1 function1C = this.k.b.c();
        if (function1C != null) {
            function1C.invoke(ckjVar.T0());
        }
        return Unit.a;
    }
}
