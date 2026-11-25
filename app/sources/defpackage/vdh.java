package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vdh implements fkh {
    public static final gkh c = new gkh(tos.a.b(vdh.class));
    public boolean a;
    public final ArrayList b = new ArrayList();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!vdh.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        vdh vdhVar = (vdh) obj;
        return this.a == vdhVar.a && this.b.equals(vdhVar.b);
    }

    @Override // defpackage.fkh
    public final gkh getType() {
        return c;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }
}
