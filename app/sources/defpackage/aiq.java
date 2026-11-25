package defpackage;

import android.widget.ImageView;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aiq extends efl {
    public final /* synthetic */ byte d;
    public final /* synthetic */ kiq e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aiq(kiq kiqVar, byte b) {
        super(kiqVar);
        this.d = b;
        this.e = kiqVar;
    }

    @Override // defpackage.efl
    /* JADX INFO: renamed from: i */
    public void onBindViewHolder(hiq hiqVar, int i) {
        switch (this.d) {
            case 1:
                super.onBindViewHolder(hiqVar, i);
                if (i > 0) {
                    iiq iiqVar = (iiq) this.b.get(i - 1);
                    hiqVar.b.setVisibility(iiqVar.a.e[iiqVar.b] ? 0 : 4);
                }
                break;
            default:
                super.onBindViewHolder(hiqVar, i);
                break;
        }
    }

    @Override // defpackage.efl
    public final void k(hiq hiqVar) {
        boolean z;
        switch (this.d) {
            case 0:
                hiqVar.a.setText(R.string.exo_track_selection_auto);
                zhq zhqVar = this.e.O1;
                zhqVar.getClass();
                hiqVar.b.setVisibility(p(((m2b) zhqVar).t()) ? 4 : 0);
                hiqVar.itemView.setOnClickListener(new edq(this, (byte) 3));
                break;
            default:
                hiqVar.a.setText(R.string.exo_track_selection_none);
                int i = 0;
                while (true) {
                    if (i < this.b.size()) {
                        iiq iiqVar = (iiq) this.b.get(i);
                        if (iiqVar.a.e[iiqVar.b]) {
                            z = false;
                        } else {
                            i++;
                        }
                    } else {
                        z = true;
                    }
                }
                hiqVar.b.setVisibility(z ? 0 : 4);
                hiqVar.itemView.setOnClickListener(new edq(this, (byte) 5));
                break;
        }
    }

    @Override // defpackage.efl
    public final void l(String str) {
        switch (this.d) {
            case 0:
                this.e.n.c[1] = str;
                break;
        }
    }

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(h hVar, int i) {
        switch (this.d) {
            case 1:
                onBindViewHolder((hiq) hVar, i);
                break;
            default:
                super.onBindViewHolder(hVar, i);
                break;
        }
    }

    public boolean p(yez yezVar) {
        for (int i = 0; i < this.b.size(); i++) {
            if (yezVar.v.containsKey(((iiq) this.b.get(i)).a.b)) {
                return true;
            }
        }
        return false;
    }

    public void q(List list) {
        kiq kiqVar = this.e;
        ImageView imageView = kiqVar.E;
        boolean z = false;
        for (int i = 0; i < ((cqs) list).e; i++) {
            iiq iiqVar = (iiq) ((cqs) list).get(i);
            if (iiqVar.a.e[iiqVar.b]) {
                z = true;
                break;
            }
        }
        if (imageView != null) {
            imageView.setImageDrawable(z ? kiqVar.G1 : kiqVar.H1);
            imageView.setContentDescription(z ? kiqVar.I1 : kiqVar.J1);
        }
        this.b = list;
    }

    private final void r(String str) {
    }
}
