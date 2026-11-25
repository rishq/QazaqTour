package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d000 {
    public final /* synthetic */ dol a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ fqw c;
    public final /* synthetic */ hqw d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ w5x f;
    public final /* synthetic */ uhl g;

    public d000(dol dolVar, Function1 function1, fqw fqwVar, hqw hqwVar, Function0 function0, uhl uhlVar, uhl uhlVar2) {
        this.a = dolVar;
        this.b = function1;
        this.c = fqwVar;
        this.d = hqwVar;
        this.e = function0;
        this.f = uhlVar;
        this.g = uhlVar2;
    }

    public final void a(etz etzVar) {
        if (!(etzVar instanceof irz)) {
            this.b.invoke(etzVar);
        } else {
            zti.Z(this.a, new zoz(((irz) etzVar).a()));
        }
    }
}
