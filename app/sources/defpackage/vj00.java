package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vj00 extends c {
    public final xhs b;
    public final long c;
    public final xhs d;
    public final v93 e;
    public List f;

    public vj00(xhs xhsVar, long j, xhs xhsVar2) {
        this.b = xhsVar;
        this.c = j;
        this.d = xhsVar2;
        v93 v93Var = new v93();
        this.e = v93Var;
        new zhd(v93Var, (byte) 0);
        this.f = y9a.b;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.f.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i, List list) {
        mk00 mk00Var = (mk00) hVar;
        mk00Var.getClass();
        list.getClass();
        this.e.g(Integer.valueOf(i));
        if (list.isEmpty()) {
            super.onBindViewHolder(mk00Var, i, list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof List) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mk00Var.a(i, (List) it.next());
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i2 = v3h.w;
        v3h v3hVar = (v3h) z68.c(layoutInflaterFrom, R.layout.item_photo_collection_rounded, viewGroup, false);
        v3hVar.getClass();
        return new mk00(v3hVar, this.c, this.b, this.d);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        mk00 mk00Var = (mk00) hVar;
        mk00Var.getClass();
        this.e.g(Integer.valueOf(i));
        mk00Var.a(i, ((ck00) this.f.get(i)).a());
    }
}
