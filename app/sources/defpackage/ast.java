package defpackage;

import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ast extends jal {
    public final m7j A;
    public final u5i B;
    public final v78 s;
    public final IQazaqTourService t;
    public final hm2 u;
    public final io6 v;
    public final ynt w;
    public final vnt x;
    public final nht y;
    public final b7j z;

    public ast(v78 v78Var, IQazaqTourService iQazaqTourService, hm2 hm2Var, io6 io6Var, ynt yntVar, vnt vntVar, nht nhtVar, b7j b7jVar, m7j m7jVar, u5i u5iVar) {
        iQazaqTourService.getClass();
        hm2Var.getClass();
        io6Var.getClass();
        yntVar.getClass();
        vntVar.getClass();
        nhtVar.getClass();
        b7jVar.getClass();
        m7jVar.getClass();
        u5iVar.getClass();
        this.s = v78Var;
        this.t = iQazaqTourService;
        this.u = hm2Var;
        this.v = io6Var;
        this.w = yntVar;
        this.x = vntVar;
        this.y = nhtVar;
        this.z = b7jVar;
        this.A = m7jVar;
        this.B = u5iVar;
    }

    public static vf3 b0(long j, ast astVar) {
        astVar.getClass();
        return cn1.j(new cgu(new q1(astVar, j, null, HttpConstants.CR)), h.b);
    }

    public final qgn a0(long j) {
        return oo3.S(h.b, new wrt(this, j, null, (byte) 0)).m();
    }

    public final vf3 c0(fet fetVar) {
        fetVar.getClass();
        return cn1.j(p45.G(new cgu(new zrt(fetVar, this, null)), this.v), h.b);
    }
}
