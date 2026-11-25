package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o920 {
    public final boolean a;
    public final xr10 b;
    public final Map c;

    public o920(boolean z, xr10 xr10Var, Map map) {
        xr10Var.getClass();
        map.getClass();
        this.a = z;
        this.b = xr10Var;
        this.c = map;
    }

    public static ey10 a(blc blcVar) {
        if (blcVar instanceof ukc) {
            ukc ukcVar = (ukc) blcVar;
            ggz activity = ukcVar.getActivity().getActivity();
            String name = activity != null ? activity.getName() : null;
            a contentPrivacy = ukcVar.getContentPrivacy();
            if (contentPrivacy == null) {
                contentPrivacy = a.d.INSTANCE;
            }
            if (name != null) {
                return new by10(name, contentPrivacy);
            }
        }
        return cy10.b;
    }
}
