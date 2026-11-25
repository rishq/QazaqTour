package defpackage;

import android.os.Looper;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerFragment;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.mapbox.maps.renderer.MapboxRenderThread;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ci1 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ci1(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ((IntConsumer) this.d).accept(this.c);
                return;
            case 1:
                vd2 vd2Var = (vd2) this.d;
                int i = this.c;
                g2b g2bVar = vd2Var.b;
                String str = va20.a;
                uy2 uy2Var = g2bVar.b.C;
                c2b c2bVar = new c2b(i, (byte) 2);
                uy2Var.getClass();
                ln1.F(Looper.myLooper() == ((n3y) uy2Var.c).a.getLooper());
                uy2Var.a++;
                uy2Var.l(new s41(uy2Var, c2bVar, HttpConstants.CR));
                uy2Var.q(Integer.valueOf(i));
                return;
            case 2:
                ((p14) this.d).a(this.c);
                return;
            case 3:
                LinkedHashSet<u2y> linkedHashSet = (LinkedHashSet) this.d;
                int i2 = this.c;
                for (u2y u2yVar : linkedHashSet) {
                    if (i2 == 5) {
                        synchronized (u2yVar.o) {
                            try {
                                if (u2yVar.l() && u2yVar.p != null) {
                                    u2yVar.k("Close DeferrableSurfaces for CameraDevice error.");
                                    Iterator it = u2yVar.p.iterator();
                                    while (it.hasNext()) {
                                        ((bt8) it.next()).a();
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        u2yVar.getClass();
                    }
                }
                return;
            case 4:
                ContentCardAdapter.m69onViewDetachedFromWindow$lambda0((ContentCardAdapter) this.d, this.c);
                return;
            case 5:
                v2b v2bVar = (v2b) this.d;
                int i3 = this.c;
                cl8 cl8Var = v2bVar.u;
                fz0 fz0VarO = cl8Var.o();
                cl8Var.O(fz0VarO, 1034, new pk8(fz0VarO, i3, (byte) 2));
                return;
            case 6:
                ((GalleryPagerFragment) this.d).a0().e.k(Integer.valueOf(this.c));
                return;
            default:
                MapboxRenderThread.setUserRefreshRate$lambda$19((MapboxRenderThread) this.d, this.c);
                return;
        }
    }
}
