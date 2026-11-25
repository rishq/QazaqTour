package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class us00 {
    public final Context a;
    public final q810 b;

    public us00(Context context, q810 q810Var) {
        q810Var.getClass();
        this.a = context;
        this.b = q810Var;
    }

    public final void a(ss00 ss00Var) {
        b810 b810Var;
        ss00Var.getClass();
        bx8 bx8Var = bx8.s;
        int i = ts00.a[ss00Var.ordinal()];
        Context context = this.a;
        if (i == 1) {
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            String string = context.getString(R.string.collab_list_delete_list_success);
            string.getClass();
            b810Var = new b810(bx8Var, string, a810.Info, null, null, 242);
        } else if (i == 2) {
            String string2 = context.getString(R.string.collab_list_invite_error);
            string2.getClass();
            b810Var = new b810(null, string2, a810.Info, null, null, 242);
        } else {
            if (i != 3) {
                k530.a();
                return;
            }
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            String string3 = context.getString(R.string.collaborator_removed_snackbar_text);
            string3.getClass();
            b810Var = new b810(bx8Var, string3, a810.Info, null, null, 242);
        }
        this.b.a(xu4.b, b810Var);
    }
}
