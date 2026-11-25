package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class diq extends c {
    public final String[] b;
    public final float[] c;
    public int d;
    public final /* synthetic */ kiq e;

    public diq(kiq kiqVar, String[] strArr, float[] fArr) {
        this.e = kiqVar;
        this.b = strArr;
        this.c = fArr;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.b.length;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        hiq hiqVar = (hiq) hVar;
        String[] strArr = this.b;
        if (i < strArr.length) {
            hiqVar.a.setText(strArr[i]);
        }
        byte b = 1;
        if (i == this.d) {
            hiqVar.itemView.setSelected(true);
            hiqVar.b.setVisibility(0);
        } else {
            hiqVar.itemView.setSelected(false);
            hiqVar.b.setVisibility(4);
        }
        hiqVar.itemView.setOnClickListener(new unj(this, i, b));
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new hiq(LayoutInflater.from(this.e.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
    }
}
