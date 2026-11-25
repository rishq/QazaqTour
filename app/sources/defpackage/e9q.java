package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e9q extends h {
    public final u8k a;
    public final q6q b;

    /* JADX WARN: Illegal instructions before constructor call */
    public e9q(ViewGroup viewGroup, u8k u8kVar) {
        viewGroup.getClass();
        View viewInflate = q6c.n(viewGroup).inflate(R.layout.photo_exhibit_item, viewGroup, false);
        viewInflate.getClass();
        super(viewInflate);
        this.a = u8kVar;
        q6q q6qVar = (q6q) z68.a(this.itemView);
        if (q6qVar != null) {
            this.b = q6qVar;
        } else {
            k530.m("ItemPhotoCollectionBinding couldn't bind");
            throw null;
        }
    }

    public final void a(List list) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z8q z8qVar = (z8q) it.next();
            if (z8qVar != null) {
                boolean z = z8qVar instanceof x8q;
                q6q q6qVar = this.b;
                if (z) {
                    q6qVar.u.setVisibility(((x8q) z8qVar).a ? 0 : 8);
                } else if (z8qVar instanceof y8q) {
                    pd00 pd00Var = ((y8q) z8qVar).a;
                    Context context = this.itemView.getContext();
                    ydg ydgVar = obq.a;
                    long remoteId = pd00Var.getRemoteId();
                    feg fegVar = feg.c;
                    ri1.a.getClass();
                    String strB = obq.b(remoteId, fegVar, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
                    if (mbj.h0(pd00Var.getLocalPath())) {
                        String localPath = pd00Var.getLocalPath();
                        localPath.getClass();
                        File file = new File(localPath);
                        ImageView imageView = q6qVar.t;
                        imageView.getClass();
                        oy2.P(imageView, file, null, strB, null, 26);
                    } else {
                        ImageView imageView2 = q6qVar.t;
                        imageView2.getClass();
                        oy2.R(imageView2, new String[]{strB}, null, null, null, null, null, null, null, null, null, 4094);
                    }
                    q6qVar.s.setOnClickListener(new eu(this, pd00Var, (byte) 12));
                }
            }
            k530.a();
            return;
        }
    }
}
