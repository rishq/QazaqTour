package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ke2 implements sy0, w2d {
    public final boolean a;
    public final boolean b;

    public ke2(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("has_map_downloaded", new gc0(this.a));
        linkedHashMap.put("was_map_deletion_successful", new gc0(this.b));
        un8Var.B("Audit_Map_Download", linkedHashMap);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AuditMapDownload : ", sjk.e(new Pair("has_map_downloaded", Boolean.valueOf(this.a)), new Pair("was_map_deletion_successful", Boolean.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ke2)) {
            return false;
        }
        ke2 ke2Var = (ke2) obj;
        return this.a == ke2Var.a && this.b == ke2Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return yjx.k("AuditMapDownloadEvent(has_map_downloaded=", this.a, ", was_map_deletion_successful=", this.b, ")");
    }
}
