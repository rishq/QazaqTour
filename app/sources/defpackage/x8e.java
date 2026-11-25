package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x8e extends h {
    public final GalleryPagerFragment a;
    public final v8e b;

    /* JADX WARN: Illegal instructions before constructor call */
    public x8e(ViewGroup viewGroup, GalleryPagerFragment galleryPagerFragment, l8i l8iVar) {
        viewGroup.getClass();
        l8iVar.getClass();
        View viewInflate = q6c.n(viewGroup).inflate(R.layout.gallery_pager_item, viewGroup, false);
        viewInflate.getClass();
        super(viewInflate);
        this.a = galleryPagerFragment;
        View view = this.itemView;
        int i = v8e.w;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        v8e v8eVar = (v8e) ek20.c(null, view, R.layout.gallery_pager_item);
        v8eVar.s(l8iVar);
        this.b = v8eVar;
    }
}
