package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t2w extends c {
    public final boolean b;
    public List c = y9a.b;
    public Function1 d;

    public t2w(boolean z) {
        this.b = z;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        v2w v2wVar = (v2w) hVar;
        v2wVar.getClass();
        u2w u2wVar = (u2w) this.c.get(i);
        ImageView imageView = v2wVar.a;
        imageView.setImageDrawable(u2wVar.c);
        int i2 = u2wVar.d;
        imageView.setPadding(i2, i2, i2, i2);
        v2wVar.b.setText(u2wVar.b);
        boolean z = u2wVar.e;
        ConstraintLayout constraintLayout = v2wVar.c;
        if (z) {
            constraintLayout.setOnClickListener(new eu(this, u2wVar, (byte) 15));
        } else {
            constraintLayout.setOnClickListener(null);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.share_target_item, viewGroup, false);
        int i2 = R.id.shareTargetBackground;
        ConstraintLayout constraintLayout = (ConstraintLayout) h7z.a(viewInflate, R.id.shareTargetBackground);
        if (constraintLayout != null) {
            i2 = R.id.shareTargetImage;
            ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.shareTargetImage);
            if (imageView != null) {
                i2 = R.id.shareTargetTitle;
                TextView textView = (TextView) h7z.a(viewInflate, R.id.shareTargetTitle);
                if (textView != null) {
                    yxd yxdVar = new yxd((FrameLayout) viewInflate, constraintLayout, imageView, textView, (byte) 3);
                    textView.setVisibility(doy.c(this.b));
                    return new v2w(yxdVar);
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }
}
