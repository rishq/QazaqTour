package defpackage;

import android.content.res.Resources;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w6o implements hd6 {
    public final long a;
    public final boolean b;
    public final goi c;
    public final ki8 d;
    public final u8h e;

    public w6o(long j, boolean z, goi goiVar, ki8 ki8Var, u8h u8hVar) {
        u8hVar.getClass();
        this.a = j;
        this.b = z;
        this.c = goiVar;
        this.d = ki8Var;
        this.e = u8hVar;
    }

    @Override // defpackage.hd6
    public final void a(ContentListFragment contentListFragment) {
        Pair pair;
        Resources resources = contentListFragment.getResources();
        resources.getClass();
        goi goiVar = this.c;
        if (goiVar instanceof foi) {
            pair = new Pair(resources.getString(R.string.plan_tab_favorites_title), hzi.INSTANCE);
        } else if (goiVar instanceof eoi) {
            String string = resources.getString(R.string.custom_routes_list_item_title);
            string.getClass();
            pair = new Pair(string, new fzi(this.b, this.a));
        } else {
            if (!(goiVar instanceof doi)) {
                k530.a();
                return;
            }
            doi doiVar = (doi) goiVar;
            String str = doiVar.b;
            ListId listId = doiVar.a;
            pair = new Pair(str, new kzi(this.a, this.b, listId.c, listId.b, 48));
        }
        Object obj = pair.b;
        obj.getClass();
        String str2 = (String) obj;
        qzi qziVar = (qzi) pair.c;
        l8i viewLifecycleOwner = contentListFragment.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new unf((Object) this, (Object) contentListFragment, (Object) qziVar, (Object) str2, (Continuation) null, (byte) 23), 3);
    }
}
