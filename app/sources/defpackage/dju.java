package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dju implements txs {
    public ctu b;
    public iju c;
    public String d;
    public Object e;
    public Object[] f;
    public hju g;
    public final de1 h = new de1(this, 19);

    public dju(ctu ctuVar, iju ijuVar, String str, Object obj, Object[] objArr) {
        this.b = ctuVar;
        this.c = ijuVar;
        this.d = str;
        this.e = obj;
        this.f = objArr;
    }

    public final void a() throws Exception {
        String strP0;
        iju ijuVar = this.c;
        if (this.g != null) {
            bwm.t("entry(", this.g, ") is not null");
            return;
        }
        if (ijuVar != null) {
            de1 de1Var = this.h;
            Object objInvoke = de1Var.invoke();
            if (objInvoke == null || ijuVar.d(objInvoke)) {
                this.g = ijuVar.a(this.d, de1Var);
                return;
            }
            if (objInvoke instanceof kqw) {
                kqw kqwVar = (kqw) objInvoke;
                if (kqwVar.b() == jy9.B || kqwVar.b() == vlf.t || kqwVar.b() == ofj.w) {
                    strP0 = "MutableState containing " + kqwVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strP0 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strP0 = al6.p0(objInvoke);
            }
            throw new IllegalArgumentException(strP0);
        }
    }

    @Override // defpackage.txs
    public final void d() throws Exception {
        a();
    }

    @Override // defpackage.txs
    public final void i() {
        hju hjuVar = this.g;
        if (hjuVar != null) {
            ((c9j) hjuVar).y();
        }
    }

    @Override // defpackage.txs
    public final void k() {
        hju hjuVar = this.g;
        if (hjuVar != null) {
            ((c9j) hjuVar).y();
        }
    }
}
