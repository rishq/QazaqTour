package defpackage;

import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rcn {
    public static final String e = String.valueOf(UUID.randomUUID().getLeastSignificantBits());
    public final hz0 a;
    public final b01 b;
    public final hm2 c;
    public final Gson d;

    public rcn(hz0 hz0Var, b01 b01Var, hm2 hm2Var, Gson gson) {
        hz0Var.getClass();
        b01Var.getClass();
        gson.getClass();
        this.a = hz0Var;
        this.b = b01Var;
        this.c = hm2Var;
        this.d = gson;
    }

    public static ArrayList d(kr10 kr10Var, Gson gson) {
        List list = kr10Var.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(gson.toJson(it.next()));
        }
        return arrayList;
    }

    public final void a(qig qigVar) {
        u85 u85Var;
        ef0 ef0Var;
        qigVar.getClass();
        t7n t7nVar = qigVar.b;
        int i = qigVar.a;
        if (t7nVar instanceof d7n) {
            u85Var = new u85(false, i, "", ef0.ConnectCta);
        } else if (t7nVar instanceof r7n) {
            r7n r7nVar = (r7n) t7nVar;
            boolean z = !r7nVar.h();
            long j = i;
            String strB = r7nVar.b();
            if (r7nVar instanceof g7n) {
                ef0Var = ef0.Comments;
            } else if (r7nVar instanceof h7n) {
                ef0Var = ef0.Likes;
            } else if (r7nVar instanceof k7n) {
                ef0Var = ef0.AcceptedFollowRequest;
            } else if (r7nVar instanceof l7n) {
                ef0Var = ef0.NewFollowRequest;
            } else if (r7nVar instanceof o7n) {
                ef0Var = ef0.NewFollowRequests;
            } else {
                if (!(r7nVar instanceof n7n)) {
                    k530.a();
                    return;
                }
                ef0Var = ef0.NewFollower;
            }
            u85Var = new u85(z, j, strB, ef0Var);
        } else {
            u85Var = null;
        }
        if (u85Var != null) {
            this.a.b(u85Var);
        }
    }

    public final void b(gf0 gf0Var, kf0 kf0Var) {
        gf0Var.getClass();
        kf0Var.getClass();
        this.a.b(new a95(gf0Var, if0.Notifications, kf0Var, null));
    }

    public final void c(kf0 kf0Var) {
        kf0Var.getClass();
        this.a.b(new c95(if0.Notifications, kf0Var, null));
    }
}
