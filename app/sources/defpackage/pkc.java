package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.MapDownloadIndicatorView;
import com.alltrails.magicimagepager.MagicImagePager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pkc extends vb3 {
    public final dpc e;
    public final int f;
    public final ooc g;
    public final l8i h;
    public final n0g i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pkc(dpc dpcVar, int i, ooc oocVar, l8i l8iVar, n0g n0gVar) {
        super(dpcVar.b);
        l8iVar.getClass();
        this.e = dpcVar;
        this.f = i;
        this.g = oocVar;
        this.h = l8iVar;
        this.i = n0gVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        nkc nkcVar = (nkc) dj20Var;
        nkcVar.getClass();
        dpc dpcVar = this.e;
        Iterator it = iz4.j(new idg(dpcVar.c, dpcVar.d), new jdg(dpcVar.e)).iterator();
        while (it.hasNext()) {
            q(nkcVar, (kdg) it.next());
        }
    }

    @Override // defpackage.ub3
    public final void c(dj20 dj20Var, int i, List list) {
        nkc nkcVar = (nkc) dj20Var;
        nkcVar.getClass();
        list.getClass();
        if (list.isEmpty()) {
            b(nkcVar, i);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof List) {
                arrayList.add(obj);
            }
        }
        for (hdg hdgVar : jz4.r(arrayList)) {
            if (hdgVar != null) {
                if (hdgVar instanceof fdg) {
                    if (!Intrinsics.f(((fdg) hdgVar).a, edg.a)) {
                        k530.a();
                        return;
                    }
                    d0f.s((ImageView) nkcVar.s.c);
                } else if (hdgVar instanceof gdg) {
                    q(nkcVar, ((gdg) hdgVar).a);
                }
            }
            k530.a();
            return;
        }
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        dpc dpcVar = this.e;
        lvp lvpVar = dpcVar.e;
        ub3Var.getClass();
        if (ub3Var instanceof pkc) {
            pkc pkcVar = (pkc) ub3Var;
            dpc dpcVar2 = pkcVar.e;
            lvp lvpVar2 = dpcVar2.e;
            if (pkcVar.c == this.c) {
                List listW = p45.w(y9a.b, (lvpVar2 instanceof kvp) && (lvpVar instanceof kvp) && ((Number) ((kvp) lvpVar2).a).intValue() != ((Number) ((kvp) lvpVar).a).intValue(), edg.a);
                ArrayList arrayList = new ArrayList(jz4.q(10, listW));
                Iterator it = listW.iterator();
                while (it.hasNext()) {
                    arrayList.add(new fdg((edg) it.next()));
                }
                List listJ = iz4.j(new idg(dpcVar2.c, dpcVar2.d), new jdg(lvpVar2));
                List listJ2 = iz4.j(new idg(dpcVar.c, dpcVar.d), new jdg(lvpVar));
                ArrayList arrayList2 = new ArrayList();
                int i = 0;
                for (Object obj : listJ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    if (!Intrinsics.f((kdg) obj, (kdg) listJ2.get(i))) {
                        arrayList2.add(obj);
                    }
                    i = i2;
                }
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new gdg((kdg) it2.next()));
                }
                return jz4.r(iz4.j(arrayList, arrayList3));
            }
        }
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_image_slider_card_layout;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        pkc pkcVar = ub3Var instanceof pkc ? (pkc) ub3Var : null;
        return Intrinsics.f(pkcVar != null ? pkcVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = nkc.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        nkc nkcVar = (nkc) ek20.c(null, view, R.layout.feed_image_slider_card_layout);
        s7j.U(nkcVar, this.h);
        return nkcVar;
    }

    @Override // defpackage.ub3
    public final void n(o8f o8fVar) {
        nkc nkcVar = (nkc) o8fVar.b;
        MagicImagePager magicImagePager = nkcVar.u;
        p0g p0gVar = new p0g(iz4.j((ImageView) nkcVar.s.c, magicImagePager.getGradient()), this.i);
        l8i l8iVar = this.h;
        l8iVar.getClass();
        magicImagePager.j = new mks(magicImagePager.f, p0gVar);
        l8iVar.getLifecycle().a(magicImagePager.k);
    }

    @Override // defpackage.ub3
    public final void o(o8f o8fVar) {
        ((nkc) o8fVar.b).u.b(this.h);
    }

    public final void q(nkc nkcVar, kdg kdgVar) {
        i94 i94Var = nkcVar.s;
        if (kdgVar != null) {
            if (kdgVar instanceof jdg) {
                ImageView imageView = (ImageView) i94Var.c;
                Integer num = (Integer) yg8.i0(((jdg) kdgVar).a);
                imageView.setSelected((num != null ? num.intValue() : 0) > 0);
                return;
            } else if (kdgVar instanceof idg) {
                idg idgVar = (idg) kdgVar;
                ((MapDownloadIndicatorView) i94Var.d).setVisibility(8);
                ((ImageView) i94Var.c).setOnClickListener(new eu(this, idgVar, (byte) 5));
                MagicImagePager magicImagePager = nkcVar.u;
                magicImagePager.setOnItemClickedListener(new b6a((Object) this, (Object) idgVar, (byte) 25));
                magicImagePager.setNumImages(idgVar.a.b);
                magicImagePager.setMagicImagePagerLoader(new ydc(idgVar, nkcVar, (byte) 3));
                return;
            }
        }
        k530.a();
    }
}
