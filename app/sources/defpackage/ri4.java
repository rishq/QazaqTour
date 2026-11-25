package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ri4 implements egh {
    public static final ri4 a = new ri4();
    public static final gmv b = ut3.U("kotlin.collections.List<kotlin.CharSequence>", new emv[0]);

    @Override // defpackage.egh
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List deserialize(xh8 xh8Var) {
        if (!(xh8Var instanceof qpu)) {
            wg3.l(nn1.t(b.a, xh8Var));
            return null;
        }
        qpu qpuVar = (qpu) xh8Var;
        Bundle bundle = qpuVar.c;
        String str = qpuVar.e;
        str.getClass();
        ArrayList<CharSequence> charSequenceArrayList = bundle.getCharSequenceArrayList(str);
        if (charSequenceArrayList != null) {
            return charSequenceArrayList;
        }
        baj.X(str);
        throw null;
    }

    @Override // defpackage.egh
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void serialize(taa taaVar, List list) {
        list.getClass();
        if (!(taaVar instanceof rpu)) {
            wg3.l(nn1.w(b.a, taaVar));
            return;
        }
        rpu rpuVar = (rpu) taaVar;
        Bundle bundle = rpuVar.u;
        String str = rpuVar.w;
        str.getClass();
        bundle.putCharSequenceArrayList(str, mbj.p0(list));
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }
}
