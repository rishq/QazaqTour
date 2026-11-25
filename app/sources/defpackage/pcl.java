package defpackage;

import androidx.media3.common.a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pcl {
    public final bbz a;
    public final uez b;
    public final jbz c;
    public final vz00 d;
    public final boolean e;
    public final boolean f;
    public int g;
    public a h;

    public pcl(bbz bbzVar, uez uezVar, jbz jbzVar) {
        this.a = bbzVar;
        this.b = uezVar;
        this.c = jbzVar;
        int i = bbzVar.b;
        a aVar = bbzVar.g;
        this.e = i == 2;
        this.f = Objects.equals(aVar.p, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(aVar.p) ? new vz00((byte) 0) : null;
    }
}
