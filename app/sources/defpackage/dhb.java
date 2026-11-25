package defpackage;

import com.alltrails.model.MapIdentifier;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dhb {
    public final /* synthetic */ Map a;
    public final /* synthetic */ Map b;

    public dhb(Map map, Map map2) {
        this.a = map;
        this.b = map2;
    }

    public final MapIdentifier a(y60 y60Var) {
        y60Var.getClass();
        Long l = (Long) this.a.get(Long.valueOf(y60Var.d()));
        if (l == null) {
            l = (Long) this.b.get(Long.valueOf(y60Var.d()));
        }
        return new MapIdentifier(Long.valueOf(y60Var.d()), l, Long.valueOf(y60Var.b()), null, 8, null);
    }
}
