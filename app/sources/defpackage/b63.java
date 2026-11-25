package defpackage;

import com.alltrails.alltrails.ui.photo.BasePhotoFragment;
import com.alltrails.alltrails.ui.util.HackyViewPager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b63 implements cm20 {
    public final /* synthetic */ BasePhotoFragment a;

    public b63(BasePhotoFragment basePhotoFragment) {
        this.a = basePhotoFragment;
    }

    @Override // defpackage.cm20
    public final void b(int i) {
        BasePhotoFragment basePhotoFragment = this.a;
        basePhotoFragment.a0(((HackyViewPager) basePhotoFragment.i.c).getCurrentItem());
    }

    @Override // defpackage.cm20
    public final void c(int i) {
        this.a.e0();
    }

    @Override // defpackage.cm20
    public final void a(int i, float f) {
    }
}
