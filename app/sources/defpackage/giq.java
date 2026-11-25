package defpackage;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class giq extends c {
    public final String[] b;
    public final String[] c;
    public final Drawable[] d;
    public final /* synthetic */ kiq e;

    public giq(kiq kiqVar, String[] strArr, Drawable[] drawableArr) {
        this.e = kiqVar;
        this.b = strArr;
        this.c = new String[strArr.length];
        this.d = drawableArr;
    }

    public final boolean a(int i) {
        kiq kiqVar = this.e;
        zhq zhqVar = kiqVar.O1;
        if (zhqVar == null) {
            return false;
        }
        if (i != 0) {
            return i != 1 || (((m2b) zhqVar).u(30) && ((m2b) kiqVar.O1).u(29));
        }
        return ((m2b) zhqVar).u(13);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.b.length;
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        fiq fiqVar = (fiq) hVar;
        if (a(i)) {
            fiqVar.itemView.setLayoutParams(new vjs(-1, -2));
        } else {
            fiqVar.itemView.setLayoutParams(new vjs(0, 0));
        }
        fiqVar.a.setText(this.b[i]);
        String str = this.c[i];
        TextView textView = fiqVar.b;
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
        Drawable drawable = this.d[i];
        ImageView imageView = fiqVar.c;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        kiq kiqVar = this.e;
        return new fiq(kiqVar, LayoutInflater.from(kiqVar.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
    }
}
