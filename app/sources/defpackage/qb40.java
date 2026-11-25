package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qb40 {
    public static final qb40 d = new qb40();
    public final x99 a;
    public final ypu b;
    public final wa40 c;

    public qb40() {
        x99 x99Var = new x99();
        x99Var.a = new ArrayList();
        x99Var.b = new ArrayList();
        x99Var.c = new ArrayList();
        ypu ypuVar = new ypu(HttpConstants.CR);
        wa40 wa40Var = new wa40();
        this.a = x99Var;
        this.b = ypuVar;
        this.c = wa40Var;
    }

    public static wa40 a() {
        return d.c;
    }
}
