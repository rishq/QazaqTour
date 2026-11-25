package defpackage;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mju implements iju, iqu {
    public final /* synthetic */ jju b;
    public p8i c;
    public gqu d;

    public mju(jju jjuVar) {
        this.b = jjuVar;
        Object objF = jjuVar.f("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objF instanceof Bundle ? (Bundle) objF : null;
        if (bundle != null && this.d == null) {
            gqu gquVar = new gqu(new hqu(this, new de1(this, (byte) 21)));
            this.d = gquVar;
            gquVar.a(bundle);
        }
        jjuVar.a("androidx.savedstate.SavedStateRegistry", new lju(this, (byte) 0));
    }

    @Override // defpackage.iju
    public final hju a(String str, Function0 function0) {
        return this.b.a(str, function0);
    }

    @Override // defpackage.iju
    public final boolean d(Object obj) {
        return this.b.d(obj);
    }

    @Override // defpackage.iju
    public final Map e() {
        return this.b.e();
    }

    @Override // defpackage.iju
    public final Object f(String str) {
        return this.b.f(str);
    }

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        p8i p8iVar = this.c;
        if (p8iVar != null) {
            return p8iVar;
        }
        p8i p8iVar2 = new p8i(this, false);
        this.c = p8iVar2;
        return p8iVar2;
    }

    @Override // defpackage.iqu
    public final fqu getSavedStateRegistry() {
        gqu gquVar = this.d;
        if (gquVar == null) {
            gqu gquVar2 = new gqu(new hqu(this, new de1(this, (byte) 21)));
            this.d = gquVar2;
            gquVar2.a(null);
            gquVar = gquVar2;
        }
        return gquVar.b;
    }
}
