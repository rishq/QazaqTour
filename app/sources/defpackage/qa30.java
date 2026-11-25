package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qa30 implements vl5, f8i {
    public final a41 b;
    public final cm5 c;
    public boolean d;
    public m7i e;
    public gh5 f = ui5.a;

    public qa30(a41 a41Var, cm5 cm5Var) {
        this.b = a41Var;
        this.c = cm5Var;
    }

    public final void a(Function2 function2) {
        this.b.setOnReadyForComposition(new ba1(this, (gh5) function2, (byte) 5));
    }

    @Override // defpackage.vl5
    public final void dispose() {
        if (!this.d) {
            this.d = true;
            this.b.getView().setTag(R.id.wrapped_composition_tag, null);
            m7i m7iVar = this.e;
            if (m7iVar != null) {
                m7iVar.c(this);
            }
            this.e = null;
        }
        this.c.dispose();
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        if (j7iVar == j7i.ON_DESTROY) {
            dispose();
        } else {
            if (j7iVar != j7i.ON_CREATE || this.d) {
                return;
            }
            a(this.f);
        }
    }
}
