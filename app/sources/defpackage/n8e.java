package defpackage;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n8e extends c {
    public final GalleryPagerFragment b;
    public final l8i c;
    public List d;

    public n8e(GalleryPagerFragment galleryPagerFragment, l8i l8iVar) {
        l8iVar.getClass();
        this.b = galleryPagerFragment;
        this.c = l8iVar;
        this.d = y9a.b;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        x8e x8eVar = (x8e) hVar;
        x8eVar.getClass();
        y8e y8eVar = (y8e) this.d.get(i);
        y8eVar.getClass();
        w8e w8eVar = (w8e) x8eVar.b;
        w8eVar.v = y8eVar;
        synchronized (w8eVar) {
            w8eVar.x |= 8;
        }
        w8eVar.m(56);
        w8eVar.p();
        z5q z5qVar = x8eVar.b.u;
        z5qVar.getClass();
        unm unmVar = new unm(z5qVar);
        l6q l6qVar = (l6q) y8eVar.i.d();
        b6q b6qVar = (b6q) unmVar.d;
        if (l6qVar != null) {
            z5qVar.u(l6qVar);
            ConstraintLayout constraintLayout = z5qVar.s;
            constraintLayout.removeOnLayoutChangeListener(b6qVar);
            constraintLayout.addOnLayoutChangeListener(b6qVar);
        }
        unmVar.P0(new anc((Object) y8eVar, (Object) x8eVar, (byte) 5));
    }

    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        return new x8e(viewGroup, this.b, this.c);
    }
}
