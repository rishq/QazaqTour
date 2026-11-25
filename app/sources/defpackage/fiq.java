package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fiq extends h {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public final /* synthetic */ kiq d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fiq(kiq kiqVar, View view) {
        super(view);
        this.d = kiqVar;
        this.a = (TextView) view.findViewById(R.id.exo_main_text);
        this.b = (TextView) view.findViewById(R.id.exo_sub_text);
        this.c = (ImageView) view.findViewById(R.id.exo_icon);
        view.setOnClickListener(new edq(this, (byte) 4));
    }
}
