package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eev extends efl {
    public final LayoutInflater d;
    public final List e;
    public final cev f;

    public eev(LayoutInflater layoutInflater, List list, cev cevVar) {
        layoutInflater.getClass();
        list.getClass();
        this.d = layoutInflater;
        this.e = list;
        this.f = cevVar;
    }

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        dev devVar = (dev) hVar;
        devVar.getClass();
        x3h x3hVar = (x3h) this.e.get(i);
        devVar.a.setText(x3hVar.b);
        devVar.c.setOnClickListener(new eu(this, x3hVar, (byte) 14));
        devVar.b.setSelected(((ArrayList) this.b).contains(Integer.valueOf(i)));
    }

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        View viewInflate = this.d.inflate(R.layout.trail_detail_more_attribute_item, viewGroup, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i2 = R.id.selection_indicator;
        ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.selection_indicator);
        if (imageView != null) {
            i2 = android.R.id.text1;
            TextView textView = (TextView) h7z.a(viewInflate, android.R.id.text1);
            if (textView != null) {
                return new dev(new yxd(constraintLayout, constraintLayout, imageView, textView, (byte) 4));
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }
}
