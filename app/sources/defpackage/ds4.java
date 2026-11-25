package defpackage;

import android.content.Context;
import androidx.fragment.app.y;
import com.bumptech.glide.a;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ds4 {
    public final HashMap a = new HashMap();

    public ds4(hw5 hw5Var) {
    }

    public m7t a(Context context, a aVar, m7i m7iVar, y yVar, boolean z) {
        ta20.w();
        ta20.w();
        HashMap map = this.a;
        m7t m7tVar = (m7t) map.get(m7iVar);
        if (m7tVar != null) {
            return m7tVar;
        }
        h8i h8iVar = new h8i(m7iVar);
        m7t m7tVar2 = new m7t(aVar, h8iVar, new ga6(), context);
        map.put(m7iVar, m7tVar2);
        h8iVar.b(new q8i(this, m7iVar));
        if (z) {
            m7tVar2.onStart();
        }
        return m7tVar2;
    }

    public ds4() {
    }
}
