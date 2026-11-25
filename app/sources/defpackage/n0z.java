package defpackage;

import ch.qos.logback.classic.spi.CallerData;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n0z extends lxy {
    public final boolean e;
    public final ArrayList f;

    public n0z(ecw ecwVar, boolean z, ArrayList arrayList) {
        super(oxy.SUBSTITUTION, ecwVar, null, null);
        this.e = z;
        this.f = arrayList;
    }

    @Override // defpackage.lxy
    public final boolean a(lxy lxyVar) {
        return lxyVar instanceof n0z;
    }

    @Override // defpackage.lxy
    public final String e() {
        StringBuilder sb = new StringBuilder("${");
        sb.append(this.e ? CallerData.NA : "");
        Iterator it = this.f.iterator();
        StringBuilder sb2 = new StringBuilder();
        while (it.hasNext()) {
            sb2.append(((lxy) it.next()).e());
        }
        sb.append(sb2.toString());
        sb.append("}");
        return sb.toString();
    }

    @Override // defpackage.lxy
    public final boolean equals(Object obj) {
        return super.equals(obj) && ((n0z) obj).f.equals(this.f);
    }

    @Override // defpackage.lxy
    public final int hashCode() {
        return this.f.hashCode() + ((this.a.hashCode() + 41) * 41);
    }

    @Override // defpackage.lxy
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            sb.append(((lxy) it.next()).toString());
        }
        return "'${" + sb.toString() + "}'";
    }
}
