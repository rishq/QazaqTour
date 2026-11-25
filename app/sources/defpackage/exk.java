package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class exk implements fj9 {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ s1w b;
    public final /* synthetic */ ejd c;
    public final /* synthetic */ long d;

    public exk(Function1 function1, s1w s1wVar, ejd ejdVar, long j) {
        this.a = function1;
        this.b = s1wVar;
        this.c = ejdVar;
        this.d = j;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        boolean z = this.b.f;
        ejd ejdVar = this.c;
        this.a.invoke(new pzv(new txk(z, (oyk) ((nqw) ejdVar.a).getValue(), this.d, System.currentTimeMillis(), ((Boolean) ((nqw) ejdVar.b).getValue()).booleanValue())));
    }
}
