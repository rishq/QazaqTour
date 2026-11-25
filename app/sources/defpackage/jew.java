package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jew {
    public final Context a;
    public final uyd b;
    public wyu c = syu.INSTANCE;
    public final oyo d;
    public final w7f e;
    public final k35 f;

    public jew(Context context, uyd uydVar, odw odwVar, pdw pdwVar, ldw ldwVar, ldw ldwVar2, o35 o35Var, long j, qdw qdwVar) {
        this.a = context;
        this.b = uydVar;
        o35Var.getClass();
        l8i l8iVar = o35Var.a;
        m7i lifecycle = l8iVar.getLifecycle();
        i9n i9nVar = o35.c;
        n35 n35Var = new n35();
        n35Var.c = j;
        n35Var.d = odwVar;
        n35Var.e = pdwVar;
        n35Var.b = context;
        n35Var.f = qdwVar;
        l75 l75Var = o35Var.b;
        byte b = 4;
        oyo oyoVar = new oyo(l8iVar, new cyo(lifecycle, i9nVar, n35Var, new skd(vbh.B(l8iVar.getLifecycle()), l75Var.a, l75Var.b, "SingleCommunityFeedPostFragment")), o35.d, new z64(o35Var, b), null);
        this.d = oyoVar;
        w7f w7fVar = new w7f();
        this.e = w7fVar;
        k35 k35Var = new k35();
        k35Var.setStateRestorationPolicy(njs.PREVENT_WHEN_EMPTY);
        k35Var.registerAdapterDataObserver(new j35(k35Var, (byte) 0));
        k35Var.k(a.c(oyoVar), true);
        this.f = k35Var;
        zm5 zm5Var = new zm5(new c[]{w7fVar, k35Var});
        iew iewVar = new iew(this, ldwVar, ldwVar2);
        xg3 xg3Var = new xg3(this, b);
        RecyclerView recyclerView = uydVar.w;
        recyclerView.setAdapter(zm5Var);
        recyclerView.j(iewVar);
        recyclerView.addOnLayoutChangeListener(xg3Var);
    }

    public final void a(wyu wyuVar) {
        wyuVar.getClass();
        boolean z = wyuVar instanceof pyu;
        byte b = 11;
        uyd uydVar = this.b;
        if (z) {
            RecyclerView recyclerView = uydVar.w;
            recyclerView.post(new a6e(recyclerView, this, b));
            return;
        }
        if (wyuVar instanceof qyu) {
            RecyclerView recyclerView2 = uydVar.w;
            recyclerView2.post(new b6e(recyclerView2, this, b));
            return;
        }
        if (!(wyuVar instanceof vyu)) {
            if (wyuVar instanceof syu) {
                return;
            }
            k530.a();
            return;
        }
        String strM552constructorimpl = jys.m552constructorimpl(((vyu) wyuVar).b);
        esu esuVar = new esu(1, this, jew.class, "scrollCommentToPosition", "scrollCommentToPosition-mj57aTA(I)V", 0, (byte) 20);
        k35 k35Var = this.f;
        k35Var.getClass();
        strM552constructorimpl.getClass();
        k35Var.f = new i35((byte) 0, strM552constructorimpl, esuVar);
    }
}
