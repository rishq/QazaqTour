package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dg10 {
    public static final d0r c = new d0r("UpgradeReminderDatastoreKey");
    public final k98 a;
    public final ofy b;

    public dg10(k98 k98Var, ofy ofyVar) {
        k98Var.getClass();
        ofyVar.getClass();
        this.a = k98Var;
        this.b = ofyVar;
    }

    public final Object a(yk6 yk6Var) {
        return p9q.J(this.a, c, Boolean.FALSE, new cg10(this, (byte) 0), yk6Var);
    }

    public final Object b(boolean z, yk6 yk6Var) {
        tfj.i(this.b.a(), "UpgradeReminderDatastoreRepository", d6e.p("setHasRequestedReminder: ", z), null, 12);
        Object objL = p9q.L(this.a, c, Boolean.valueOf(z), new cg10(this, (byte) 1), yk6Var);
        return objL == vo6.COROUTINE_SUSPENDED ? objL : Unit.a;
    }
}
