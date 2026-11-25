package defpackage;

import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kl5 extends hm20 {
    public final /* synthetic */ byte a;
    public final Object b;

    public kl5() {
        this.a = (byte) 0;
        this.b = new ArrayList(3);
    }

    @Override // defpackage.hm20
    public void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    Iterator it = ((ArrayList) obj).iterator();
                    while (it.hasNext()) {
                        ((hm20) it.next()).a(i);
                    }
                } catch (ConcurrentModificationException e) {
                    i1f.n("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                    return;
                }
                break;
            case 1:
                ((yyd) obj).b(false);
                break;
        }
    }

    @Override // defpackage.hm20
    public void b(int i, float f, int i2) {
        switch (this.a) {
            case 0:
                try {
                    Iterator it = ((ArrayList) this.b).iterator();
                    while (it.hasNext()) {
                        ((hm20) it.next()).b(i, f, i2);
                    }
                } catch (ConcurrentModificationException e) {
                    i1f.n("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.hm20
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    Iterator it = ((ArrayList) obj).iterator();
                    while (it.hasNext()) {
                        ((hm20) it.next()).c(i);
                    }
                } catch (ConcurrentModificationException e) {
                    i1f.n("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                    return;
                }
                break;
            case 1:
                ((yyd) obj).b(false);
                break;
            case 2:
                ((GalleryPagerFragment) obj).b0().F6(i);
                break;
            default:
                ((yzg) obj).s();
                break;
        }
    }

    public /* synthetic */ kl5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
