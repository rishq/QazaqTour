package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wnj extends h {
    public final ImageView a;

    /* JADX WARN: Illegal instructions before constructor call */
    public wnj(ViewGroup viewGroup) {
        viewGroup.getClass();
        Context context = viewGroup.getContext();
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.getClass();
        View viewInflate = layoutInflaterFrom.inflate(R.layout.image_pager_viewholder, viewGroup, false);
        viewInflate.getClass();
        super(viewInflate);
        View view = this.itemView;
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        if (imageView != null) {
            this.a = imageView;
        } else {
            k530.m("imageView type not found when expected");
            throw null;
        }
    }
}
