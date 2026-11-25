package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sx8 extends FrameLayout {
    public rx8 b;
    public View c;

    public final void a(Context context) {
        View view = this.c;
        Drawable drawableQ = cn1.Q(context, R.drawable.denali_pill_background);
        if (drawableQ != null) {
            drawableQ.setTintList(this.b.c);
        } else {
            drawableQ = null;
        }
        view.setBackground(drawableQ);
        view.setSelected(this.b.f);
        view.setOnClickListener(new go(new yb8((Object) new yb8((Object) view, (Object) this, (byte) 21), (Object) this, (byte) 20), (byte) 9));
        ImageView imageView = (ImageView) findViewById(R.id.denali_pill_drawable_start);
        if (imageView != null) {
            if (this.b.d == null || !imageView.isSelected()) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                imageView.setImageDrawable(this.b.d);
            }
            imageView.setImageTintList(this.b.b);
            imageView.setSelected(this.b.f);
        }
        TextView textView = (TextView) findViewById(R.id.denali_pill_text);
        if (textView != null) {
            textView.setText(this.b.a);
            textView.setSelected(this.b.f);
            if (textView.isSelected()) {
                textView.setTextAppearance(R.style.DenaliText_TextBold100);
            } else {
                textView.setTextAppearance(R.style.DenaliText_Text100);
            }
            textView.setTextColor(this.b.b);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.denali_pill_drawable_end);
        if (imageView2 != null) {
            if (this.b.e == null) {
                imageView2.setVisibility(8);
            }
            imageView2.setImageDrawable(this.b.e);
            imageView2.setImageTintList(this.b.b);
            imageView2.setSelected(this.b.f);
        }
    }
}
