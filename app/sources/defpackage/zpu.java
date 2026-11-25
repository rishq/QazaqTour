package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zpu extends r5 {
    public final /* synthetic */ aqu d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpu(iqu iquVar, Bundle bundle, aqu aquVar) {
        super(iquVar, bundle);
        this.d = aquVar;
    }

    @Override // defpackage.r5
    public final bl20 e(String str, Class cls, spu spuVar) {
        y62 y62Var = (y62) this.d.a.get(cls);
        if (y62Var == null) {
            k530.l(fbu.i(cls, "Unknown model class "));
            return null;
        }
        try {
            bl20 bl20VarA = y62Var.a(spuVar);
            bl20VarA.getClass();
            return bl20VarA;
        } catch (Exception e) {
            i1f.q(e);
            return null;
        }
    }
}
