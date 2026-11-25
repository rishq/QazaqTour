package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsService;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ll00 implements k710 {
    public final v78 a;
    public final IAllTrailsService b;
    public final hm2 c;
    public final s5k d;
    public final i710 e;
    public final wng f;

    public ll00(v78 v78Var, IAllTrailsService iAllTrailsService, hm2 hm2Var, s5k s5kVar, i710 i710Var, wng wngVar) {
        this.a = v78Var;
        this.b = iAllTrailsService;
        this.c = hm2Var;
        this.d = s5kVar;
        this.e = i710Var;
        this.f = wngVar;
    }

    public final vf3 a(int i, long j, v710 v710Var) {
        nw3 nw3VarI = cn1.i(new vf3(new kl00(this, j, i, v710Var), (byte) 2));
        return cn1.j(this.e.c(new onu((byte) 6), nw3VarI), h.b);
    }
}
