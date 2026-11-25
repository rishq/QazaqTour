package defpackage;

import com.alltrails.infra.db.database.user.UserDatabase;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class me00 implements uin, pe5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oe00 c;
    public final /* synthetic */ long d;

    public /* synthetic */ me00(oe00 oe00Var, long j, byte b) {
        this.b = b;
        this.c = oe00Var;
        this.d = j;
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        oe00 oe00Var = this.c;
        sd00 sd00Var = oe00Var.s.A;
        long j = this.d;
        pd00 pd00VarA = sd00Var.a(j);
        if (pd00VarA != null) {
            long remoteId = pd00VarA.getRemoteId();
            de00 de00Var = oe00Var.w;
            byte b = 20;
            if (remoteId != 0) {
                UserDatabase userDatabase = de00Var.a.b;
                khg.x0(userDatabase.Q().a, false, true, new f9s(j, (byte) 22));
                khg.x0(userDatabase.P().a, false, true, new f9s(j, b));
            } else {
                UserDatabase userDatabase2 = de00Var.a.b;
                khg.x0(userDatabase2.Q().a, false, true, new f9s(j, (byte) 25));
                khg.x0(userDatabase2.P().a, false, true, new f9s(j, b));
            }
        }
        ee5Var.a();
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        byte b = this.b;
        byte b2 = 20;
        long j = this.d;
        oe00 oe00Var = this.c;
        switch (b) {
            case 0:
                UserDatabase userDatabase = oe00Var.w.a.b;
                khg.x0(userDatabase.Q().a, false, true, new f9s(j, (byte) 25));
                khg.x0(userDatabase.P().a, false, true, new f9s(j, b2));
                ihnVar.a();
                break;
            default:
                UserDatabase userDatabase2 = oe00Var.w.a.b;
                xd00 xd00Var = (xd00) khg.x0(userDatabase2.Q().a, true, false, new f9s(j, (byte) 24));
                if (xd00Var != null) {
                    khg.x0(userDatabase2.P().a, false, true, new f9s(xd00Var.a, b2));
                }
                khg.x0(userDatabase2.Q().a, false, true, new f9s(j, (byte) 23));
                ihnVar.a();
                break;
        }
    }
}
