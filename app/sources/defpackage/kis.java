package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kis extends efl {
    public List d = y9a.b;

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        pis pisVar = (pis) hVar;
        pisVar.getClass();
        jis jisVar = (jis) this.d.get(i);
        jisVar.getClass();
        p03 p03Var = pisVar.a;
        ImageView imageView = (ImageView) p03Var.d;
        ImageView imageView2 = (ImageView) p03Var.e;
        ConstraintLayout constraintLayout = (ConstraintLayout) p03Var.b;
        imageView.setImageResource(jisVar.c);
        ((TextView) p03Var.f).setText(jisVar.a);
        ((TextView) p03Var.g).setText(jisVar.b);
        TextView textView = (TextView) p03Var.c;
        String str = jisVar.d;
        textView.setText(str);
        byte b = 0;
        if (StringsKt.T(str)) {
            textView.setVisibility(8);
            imageView2.setVisibility(8);
        } else {
            textView.setVisibility(0);
            imageView2.setVisibility(0);
        }
        constraintLayout.setOnClickListener(null);
        constraintLayout.setClickable(false);
        constraintLayout.setFocusable(false);
        tj20.m(constraintLayout, v7.h, pisVar.b.getString(R.string.accessibility_telemetry_copy_description), new bis(pisVar, (byte) 2));
        constraintLayout.setOnLongClickListener(new ois(pisVar, jisVar, b));
    }

    @Override // defpackage.efl, androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.recording_telemetry_item, viewGroup, false);
        int i2 = R.id.icon;
        ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.icon);
        if (imageView != null) {
            i2 = R.id.next_page_indicator;
            ImageView imageView2 = (ImageView) h7z.a(viewInflate, R.id.next_page_indicator);
            if (imageView2 != null) {
                i2 = R.id.telemetry_edit_button;
                TextView textView = (TextView) h7z.a(viewInflate, R.id.telemetry_edit_button);
                if (textView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                    i2 = R.id.telemetry_label;
                    TextView textView2 = (TextView) h7z.a(viewInflate, R.id.telemetry_label);
                    if (textView2 != null) {
                        i2 = R.id.telemetry_value;
                        TextView textView3 = (TextView) h7z.a(viewInflate, R.id.telemetry_value);
                        if (textView3 != null) {
                            return new pis(new p03(constraintLayout, imageView, imageView2, textView, textView2, textView3));
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }
}
