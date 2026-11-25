package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aog implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bog c;

    public /* synthetic */ aog(bog bogVar, byte b) {
        this.b = b;
        this.c = bogVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        bog bogVar = this.c;
        fr00 fr00Var = (fr00) obj;
        switch (b) {
            case 0:
                fr00Var.getClass();
                bog bogVar2 = (bog) fr00Var;
                g430 g430Var = bogVar.q;
                if (!Intrinsics.f(bogVar2.p, g430Var)) {
                    bogVar2.p = g430Var;
                    bogVar2.d1();
                }
                return er00.SkipSubtreeAndContinueTraversal;
            default:
                fr00Var.getClass();
                bogVar.p = ((bog) fr00Var).q;
                return Boolean.FALSE;
        }
    }
}
