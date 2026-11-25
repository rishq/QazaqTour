package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zbn {
    public final ubn a;
    public final List b;
    public final xbn c;

    public zbn(ubn ubnVar, List list, xbn xbnVar) {
        list.getClass();
        this.a = ubnVar;
        this.b = list;
        this.c = xbnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zbn) {
            zbn zbnVar = (zbn) obj;
            if (this.a == zbnVar.a && Intrinsics.f(this.b, zbnVar.b) && Intrinsics.f(this.c, zbnVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b);
        xbn xbnVar = this.c;
        return iB + (xbnVar == null ? 0 : xbnVar.hashCode());
    }

    public final String toString() {
        return "NotificationSettingsSectionConfig(header=" + this.a + ", settings=" + this.b + ", spacer=" + this.c + ")";
    }
}
