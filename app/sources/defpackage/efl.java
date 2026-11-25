package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class efl extends c {
    public List b = new ArrayList();
    public Object c;

    public efl(kiq kiqVar) {
        this.c = kiqVar;
    }

    public void a() {
        ((ArrayList) this.b).clear();
        oa2 oa2Var = (oa2) this.c;
        if (oa2Var != null) {
            oa2Var.b();
        }
        notifyDataSetChanged();
    }

    public ArrayList g() {
        return (ArrayList) this.b;
    }

    @Override // androidx.recyclerview.widget.c
    public int getItemCount() {
        if (this.b.isEmpty()) {
            return 0;
        }
        return this.b.size() + 1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    @Override // androidx.recyclerview.widget.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(hiq hiqVar, int i) {
        boolean z;
        zhq zhqVar = ((kiq) this.c).O1;
        if (zhqVar == null) {
            return;
        }
        if (i == 0) {
            k(hiqVar);
            return;
        }
        iiq iiqVar = (iiq) this.b.get(i - 1);
        gbz gbzVar = iiqVar.a.b;
        if (((m2b) zhqVar).t().v.get(gbzVar) != null) {
            z = iiqVar.a.e[iiqVar.b];
        }
        hiqVar.a.setText(iiqVar.c);
        hiqVar.b.setVisibility(z ? 0 : 4);
        hiqVar.itemView.setOnClickListener(new jan(this, zhqVar, gbzVar, iiqVar, (byte) 1));
    }

    public abstract void k(hiq hiqVar);

    public abstract void l(String str);

    public void m(int i) {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
        notifyDataSetChanged();
        oa2 oa2Var = (oa2) this.c;
        if (oa2Var != null) {
            oa2Var.b();
        }
    }

    public void n(int i) {
        m(i);
        oa2 oa2Var = (oa2) this.c;
        if (oa2Var != null) {
            oa2Var.b();
        }
    }

    public void o(oa2 oa2Var) {
        this.c = oa2Var;
    }

    @Override // androidx.recyclerview.widget.c
    public h onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new hiq(LayoutInflater.from(((kiq) this.c).getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
    }

    public efl() {
    }
}
