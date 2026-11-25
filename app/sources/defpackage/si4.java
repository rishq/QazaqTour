package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class si4 implements egh {
    public static final si4 a = new si4();
    public static final gmv b = ut3.U("kotlin.CharSequence", new emv[0]);

    public static CharSequence a(xh8 xh8Var) {
        if (!(xh8Var instanceof qpu)) {
            wg3.l(nn1.t(b.a, xh8Var));
            return null;
        }
        qpu qpuVar = (qpu) xh8Var;
        Bundle bundle = qpuVar.c;
        String str = qpuVar.e;
        str.getClass();
        CharSequence charSequence = bundle.getCharSequence(str);
        if (charSequence != null) {
            return charSequence;
        }
        baj.X(str);
        throw null;
    }

    public static void b(taa taaVar, CharSequence charSequence) {
        charSequence.getClass();
        if (!(taaVar instanceof rpu)) {
            wg3.l(nn1.w(b.a, taaVar));
            return;
        }
        rpu rpuVar = (rpu) taaVar;
        Bundle bundle = rpuVar.u;
        String str = rpuVar.w;
        str.getClass();
        bundle.putCharSequence(str, charSequence);
    }

    @Override // defpackage.egh
    public final /* bridge */ /* synthetic */ Object deserialize(xh8 xh8Var) {
        return a(xh8Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final /* bridge */ /* synthetic */ void serialize(taa taaVar, Object obj) {
        b(taaVar, (CharSequence) obj);
    }
}
