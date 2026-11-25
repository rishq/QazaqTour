package defpackage;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u8k extends fi3 {
    public final /* synthetic */ byte b;
    public final ftg c;
    public final g6q d;
    public final jt e;
    public final v2y f;
    public final mi3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8k(mi3 mi3Var, ViewGroup viewGroup, l8i l8iVar, byte b) {
        super(viewGroup);
        this.b = b;
        byte b2 = 11;
        switch (b) {
            case 1:
                super(viewGroup);
                mi3Var.getClass();
                this.g = (ki3) mi3Var;
                ftg ftgVar = new ftg((byte) 14);
                this.c = ftgVar;
                g6q g6qVar = (g6q) z68.c(q6c.n(viewGroup), R.layout.photo_bottom_sheet_container, viewGroup, false);
                g6qVar.s(l8iVar);
                g6qVar.u(this);
                g6qVar.v(ftgVar);
                this.d = g6qVar;
                jt jtVar = new jt(this);
                this.e = jtVar;
                g6qVar.v.setAdapter(jtVar);
                ln1.m0((mgl) ftgVar.d, (mgl) ftgVar.c, new kjy(this, viewGroup, b2));
                this.f = myh.b(new hny((Object) viewGroup, (Object) this, (byte) 19));
                break;
            default:
                mi3Var.getClass();
                this.g = (ji3) mi3Var;
                ftg ftgVar2 = new ftg((byte) 14);
                this.c = ftgVar2;
                g6q g6qVar2 = (g6q) z68.c(q6c.n(viewGroup), R.layout.photo_bottom_sheet_container, viewGroup, false);
                g6qVar2.s(l8iVar);
                g6qVar2.u(this);
                g6qVar2.v(ftgVar2);
                this.d = g6qVar2;
                jt jtVar2 = new jt(this);
                this.e = jtVar2;
                g6qVar2.v.setAdapter(jtVar2);
                ln1.m0((mgl) ftgVar2.d, (mgl) ftgVar2.c, new voh(this, viewGroup, (byte) 16));
                this.f = myh.b(new xfi(viewGroup, this, b2));
                break;
        }
    }

    @Override // defpackage.fi3
    public final muu a() {
        switch (this.b) {
            case 0:
                break;
        }
        return (muu) this.f.getValue();
    }

    @Override // defpackage.fi3
    public final void b(x0 x0Var) {
        byte b = this.b;
        g6q g6qVar = this.d;
        jt jtVar = this.e;
        ftg ftgVar = this.c;
        int i = -1;
        switch (b) {
            case 0:
                if (x0Var instanceof spj) {
                    spj spjVar = (spj) x0Var;
                    List<a8k> list = spjVar.e;
                    a8k a8kVar = spjVar.d;
                    ((mgl) ftgVar.f).k(list);
                    ArrayList arrayList = new ArrayList();
                    for (a8k a8kVar2 : list) {
                        boolean zE = gn1.E(a8kVar, a8kVar2);
                        pd00 trailPhoto = a8kVar2.getTrailPhoto();
                        w8q w8qVar = trailPhoto != null ? new w8q(trailPhoto, zE) : null;
                        if (w8qVar != null) {
                            arrayList.add(w8qVar);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        if (((w8q) it.next()).b) {
                            i = i2;
                            y.a("MapPhotosBottomSheetController", "selected photo is " + a8kVar.getRemoteId() + " photos count: " + arrayList.size());
                            ((mgl) ftgVar.d).k(Integer.valueOf(arrayList.size()));
                            ((mgl) ftgVar.c).k(Integer.valueOf(i));
                            tx8 tx8Var = new tx8(jtVar.c, arrayList, (byte) 1);
                            jtVar.c = arrayList;
                            oo3.v(tx8Var, true).c(jtVar);
                            RecyclerView recyclerView = g6qVar.v;
                            recyclerView.getClass();
                            a3j.I(recyclerView, i);
                        } else {
                            i2++;
                        }
                        break;
                    }
                    y.a("MapPhotosBottomSheetController", "selected photo is " + a8kVar.getRemoteId() + " photos count: " + arrayList.size());
                    ((mgl) ftgVar.d).k(Integer.valueOf(arrayList.size()));
                    ((mgl) ftgVar.c).k(Integer.valueOf(i));
                    tx8 tx8Var2 = new tx8(jtVar.c, arrayList, (byte) 1);
                    jtVar.c = arrayList;
                    oo3.v(tx8Var2, true).c(jtVar);
                    RecyclerView recyclerView2 = g6qVar.v;
                    recyclerView2.getClass();
                    a3j.I(recyclerView2, i);
                    break;
                }
                break;
            default:
                if (x0Var instanceof tpj) {
                    tpj tpjVar = (tpj) x0Var;
                    long j = tpjVar.d;
                    List<pd00> list2 = tpjVar.e;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                    for (pd00 pd00Var : list2) {
                        arrayList2.add(new w8q(pd00Var, pd00Var.getRemoteId() == j));
                    }
                    mgl mglVar = (mgl) ftgVar.g;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((w8q) it2.next()).a);
                    }
                    mglVar.k(arrayList3);
                    Iterator it3 = arrayList2.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i3 = -1;
                        } else if (!((w8q) it3.next()).b) {
                            i3++;
                        }
                    }
                    y.a("MapPhotosBottomSheetController", "selected photo is " + j + " photos count: " + arrayList2.size());
                    ((mgl) ftgVar.d).k(Integer.valueOf(arrayList2.size()));
                    ((mgl) ftgVar.c).k(Integer.valueOf(i3));
                    tx8 tx8Var3 = new tx8(jtVar.c, arrayList2, (byte) 1);
                    jtVar.c = arrayList2;
                    oo3.v(tx8Var3, true).c(jtVar);
                    if (i3 != -1 && i3 < arrayList2.size()) {
                        RecyclerView recyclerView3 = g6qVar.v;
                        recyclerView3.getClass();
                        a3j.I(recyclerView3, i3);
                        break;
                    }
                }
                break;
        }
    }

    public ijc c() {
        hpk hpkVar = ((ji3) this.g).b;
        String str = (String) ((mgl) this.c.h).d();
        if (str == null) {
            str = "";
        }
        return new ijc((dsm) hpkVar.c, str);
    }
}
