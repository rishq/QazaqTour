package defpackage;

import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vu8 {
    public final aa a;
    public final fa b;
    public final hz0 c;
    public final vca d;
    public final to6 e;
    public final io6 f;

    public vu8(aa aaVar, fa faVar, hz0 hz0Var, vca vcaVar, to6 to6Var, io6 io6Var) {
        faVar.getClass();
        hz0Var.getClass();
        vcaVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        this.a = aaVar;
        this.b = faVar;
        this.c = hz0Var;
        this.d = vcaVar;
        this.e = to6Var;
        this.f = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(q qVar, yk6 yk6Var) {
        uu8 uu8Var;
        if (yk6Var instanceof uu8) {
            uu8Var = (uu8) yk6Var;
            int i = uu8Var.j;
            if ((i & Level.ALL_INT) != 0) {
                uu8Var.j = i - Level.ALL_INT;
            } else {
                uu8Var = new uu8(this, yk6Var);
            }
        } else {
            uu8Var = new uu8(this, yk6Var);
        }
        Object obj = uu8Var.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = uu8Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            y.a("DeleteAccountConfirmationDialog", "Delete user request successful; logging out and clearing stack");
            String string = qVar.getString(R.string.delete_account_your_account_has_been_deleted);
            string.getClass();
            uu8Var.j = 1;
            if (b(qVar, string, uu8Var) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        this.c.b(new qgj(yk0.DeletedAccount));
        this.b.a();
        return Unit.a;
    }

    public final Object b(q qVar, String str, yk6 yk6Var) {
        Object objK0 = ln1.K0(this.f, new qx5(qVar, str, null, (byte) 29), yk6Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }
}
