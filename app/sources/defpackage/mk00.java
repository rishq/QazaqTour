package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.h;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mk00 extends h {
    public final v3h a;
    public final long b;
    public final xhs c;
    public final xhs d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk00(v3h v3hVar, long j, xhs xhsVar, xhs xhsVar2) {
        super(v3hVar.d);
        v3hVar.getClass();
        this.a = v3hVar;
        this.b = j;
        this.c = xhsVar;
        this.d = xhsVar2;
        v3hVar.v.d();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fc  */
    public final void a(int i, List list) {
        byte b;
        mk00 mk00Var = this;
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fk00 fk00Var = (fk00) it.next();
            if (fk00Var != null) {
                boolean z = fk00Var instanceof dk00;
                v3h v3hVar = mk00Var.a;
                if (z) {
                    v3hVar.v.d();
                    tsi tsiVar = ((dk00) fk00Var).a;
                    if (tsiVar instanceof ak00) {
                        ImageView imageView = v3hVar.s;
                        imageView.getClass();
                        oy2.N(imageView, ((ak00) tsiVar).b, new zwz(0, mk00Var, mk00.class, "hideShimmer", "hideShimmer()V", 0, (byte) 20));
                        v3hVar.t.setOnClickListener(new unj(mk00Var, i, (byte) 2));
                    } else {
                        if (!(tsiVar instanceof bk00)) {
                            k530.a();
                            return;
                        }
                        pd00 pd00Var = ((bk00) tsiVar).b;
                        String strC = obq.c(((bk00) tsiVar).b, mk00Var.itemView.getContext());
                        String localPath = pd00Var.getLocalPath();
                        if (localPath == null || StringsKt.T(localPath)) {
                            if (strC != null) {
                                ImageView imageView2 = v3hVar.s;
                                imageView2.getClass();
                                mk00Var = this;
                                oy2.R(imageView2, new String[]{strC}, null, null, null, new zwz(0, mk00Var, mk00.class, "hideShimmer", "hideShimmer()V", 0, (byte) 22), null, null, null, null, null, 4062);
                            }
                            b = 1;
                            if (mk00Var.b != ((bk00) tsiVar).b.getUser().getRemoteId()) {
                                v3hVar.t.setOnLongClickListener(new ois(mk00Var, fk00Var, b));
                            } else {
                                v3hVar.t.setOnLongClickListener(null);
                            }
                            v3hVar.t.setOnClickListener(new l4v(mk00Var, fk00Var, i, b));
                        } else {
                            String localPath2 = pd00Var.getLocalPath();
                            localPath2.getClass();
                            File file = new File(localPath2);
                            ImageView imageView3 = v3hVar.s;
                            imageView3.getClass();
                            oy2.P(imageView3, file, new zwz(0, mk00Var, mk00.class, "hideShimmer", "hideShimmer()V", 0, (byte) 21), strC, null, 24);
                        }
                        mk00Var = this;
                        b = 1;
                        if (mk00Var.b != ((bk00) tsiVar).b.getUser().getRemoteId()) {
                            v3hVar.t.setOnLongClickListener(new ois(mk00Var, fk00Var, b));
                        } else {
                            v3hVar.t.setOnLongClickListener(null);
                        }
                        v3hVar.t.setOnClickListener(new l4v(mk00Var, fk00Var, i, b));
                    }
                } else if (fk00Var instanceof ek00) {
                    View view = v3hVar.t;
                    boolean z2 = ((ek00) fk00Var).a;
                    view.setSelected(z2);
                    v3hVar.u.setSelected(z2);
                }
            }
            k530.a();
            return;
        }
    }
}
