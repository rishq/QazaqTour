package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.seemoreview.ExpandableTextView;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w5z extends c {
    public final swf b;
    public final HashMap c = new HashMap();
    public List d = y9a.b;
    public final hpr e = new hpr();

    public w5z(swf swfVar) {
        this.b = swfVar;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        a6z a6zVar = (a6z) this.d.get(i);
        if (a6zVar != null && (a6zVar instanceof a6z)) {
            return 0;
        }
        k530.a();
        return 0;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        ajy ajyVar = (ajy) hVar;
        ajyVar.getClass();
        a6z a6zVar = (a6z) this.d.get(i);
        i94 i94Var = ajyVar.b;
        a6zVar.getClass();
        if (a6zVar instanceof a6z) {
            ((ExpandableTextView) i94Var.c).setOriginalText(a6zVar.c);
            ((ExpandableTextView) i94Var.c).setOnSeeMoreClicked(new ycv((Object) ajyVar, (Object) a6zVar, (byte) 26));
        }
        qgn<Boolean> sizeChanged = ((ExpandableTextView) ajyVar.b.c).getSizeChanged();
        b7s b7sVar = new b7s(new cs((Object) this, i, (byte) 12), (byte) 27);
        h5e h5eVar = cn1.g;
        g5e g5eVar = cn1.e;
        sizeChanged.getClass();
        vnh vnhVar = new vnh(b7sVar, h5eVar, g5eVar);
        sizeChanged.b(vnhVar);
        ajyVar.a.d();
        al5 al5Var = ajyVar.a;
        cj9[] cj9VarArr = {vnhVar};
        if (al5Var.c) {
            cj9VarArr[0].dispose();
        } else {
            synchronized (al5Var) {
                try {
                    if (al5Var.c) {
                        cj9VarArr[0].dispose();
                    } else {
                        sce sceVar = al5Var.b;
                        if (sceVar == null) {
                            sceVar = new sce(2);
                            al5Var.b = sceVar;
                        }
                        cj9 cj9Var = cj9VarArr[0];
                        cn1.d0(cj9Var, "A Disposable in the disposables array is null");
                        sceVar.a(cj9Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.c.put(Integer.valueOf(i), ajyVar.itemView);
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        if (i != 0) {
            k530.f("TopContentAdapter has invalid viewholder type");
            return null;
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.trail_detail_text_content, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        ExpandableTextView expandableTextView = (ExpandableTextView) h7z.a(viewInflate, R.id.textContentSeeMore);
        if (expandableTextView != null) {
            return new ajy(new i94(frameLayout, frameLayout, expandableTextView, (byte) 11), this.b);
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.textContentSeeMore)));
        return null;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(h hVar) {
        ajy ajyVar = (ajy) hVar;
        ajyVar.getClass();
        ajyVar.a.d();
        super.onViewRecycled(ajyVar);
    }
}
