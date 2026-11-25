package defpackage;

import io.ktor.http.CodecsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v81 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v81(boolean z, StringBuilder sb, boolean z2) {
        this.b = (byte) 1;
        this.c = z;
        this.e = sb;
        this.d = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        boolean z = this.d;
        boolean z2 = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                miv mivVar = (miv) obj;
                long jA = ((g2o) obj2).a();
                mivVar.d(egv.a, new dgv(z2 ? ehf.SelectionStart : ehf.SelectionEnd, jA, z ? cgv.Left : cgv.Right, (9223372034707292159L & jA) != 9205357640488583168L));
                return Unit.a;
            case 1:
                return CodecsKt.encodeURLQueryComponent$lambda$4$lambda$3(z2, (StringBuilder) obj2, z, ((Byte) obj).byteValue());
            case 2:
                q3c q3cVar = (q3c) obj2;
                ug5 ug5Var = q3cVar.l;
                r3c r3cVarU4 = q3cVar.U4();
                ug5Var.getClass();
                r3cVarU4.getClass();
                return r3c.m(r3cVarU4, null, null, null, null, false, null, null, false, false, null, null, null, null, false, false, null, this.c, this.d, false, null, null, null, null, 33161215);
            default:
                dcn dcnVar = (dcn) obj2;
                ((ecn) obj).getClass();
                fcn fcnVar = dcnVar.e;
                ecn ecnVarB6 = dcnVar.U4();
                boolean z3 = (z2 && z) ? false : true;
                fcnVar.getClass();
                ecnVarB6.getClass();
                return ecn.c(ecnVarB6, null, z3, !z2, false, false, fbn.a, 25);
        }
    }

    public /* synthetic */ v81(Object obj, boolean z, boolean z2, byte b) {
        this.b = b;
        this.e = obj;
        this.c = z;
        this.d = z2;
    }
}
