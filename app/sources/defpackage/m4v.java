package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m4v extends c {
    public final x4j b;
    public final y4j c;
    public final v4j d;
    public List e = y9a.b;

    public m4v(x4j x4jVar, y4j y4jVar, v4j v4jVar) {
        this.b = x4jVar;
        this.c = y4jVar;
        this.d = v4jVar;
    }

    public final int a(int i) {
        Iterator it = this.e.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((l7v) it.next()) instanceof j7v) {
                return i - Math.max(i2, 0);
            }
            i2++;
        }
        i2 = -1;
        return i - Math.max(i2, 0);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        return ((l7v) this.e.get(i)).a();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        hVar.getClass();
        if (hVar instanceof b6v) {
            Object obj = this.e.get(i);
            j7v j7vVar = obj instanceof j7v ? (j7v) obj : null;
            if (j7vVar != null) {
                ((b6v) hVar).a(j7vVar.a);
                hVar.itemView.setOnClickListener(new l4v(this, j7vVar, i, (byte) 0));
                return;
            }
            return;
        }
        if (hVar instanceof f4v) {
            Object obj2 = this.e.get(i);
            if ((obj2 instanceof g7v ? (g7v) obj2 : null) != null) {
                f4v f4vVar = (f4v) hVar;
                f4vVar.a.setOnClickListener(new edq(this, (byte) 15));
                f4vVar.b.setText(R.string.nearby_search_label);
                return;
            }
            return;
        }
        if (hVar instanceof e4v) {
            Object obj3 = this.e.get(i);
            e7v e7vVar = obj3 instanceof e7v ? (e7v) obj3 : null;
            if (e7vVar != null) {
                ((e4v) hVar).a.setContent(new gh5(true, -1522105634, new d4v(e7vVar, this.d, a(i), (byte) 0)));
            }
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        if (i == 0) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.search_nearby_list_item, viewGroup, false);
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
            int i2 = R.id.suggestion_icon;
            if (((ImageView) h7z.a(viewInflate, R.id.suggestion_icon)) != null) {
                i2 = R.id.suggestion_text;
                TextView textView = (TextView) h7z.a(viewInflate, R.id.suggestion_text);
                if (textView != null) {
                    return new f4v(new i94(constraintLayout, constraintLayout, textView, (byte) 9));
                }
            }
            k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
            return null;
        }
        if (i == 1) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.search_header_list_item, viewGroup, false);
            if (viewInflate2 != null) {
                return new hdq((TextView) viewInflate2);
            }
            k530.j("rootView");
            return null;
        }
        if (i == 2) {
            return new b6v(hi.c(LayoutInflater.from(viewGroup.getContext()), viewGroup));
        }
        if (i != 3) {
            k530.f("ViewHolder type not supported");
            return null;
        }
        Context context = viewGroup.getContext();
        context.getClass();
        return new e4v(new ComposeView(context, null, 6));
    }
}
