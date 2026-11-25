package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c950 extends m330 {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c950(d550 d550Var, gt40 gt40Var, byte b) {
        super(d550Var, gt40Var, HttpConstants.CR);
        this.e = b;
    }

    @Override // defpackage.m330
    public Set u(i050 i050Var) {
        switch (this.e) {
            case 1:
                return Collections.EMPTY_SET;
            default:
                return super.u(i050Var);
        }
    }

    @Override // defpackage.m330
    public Set v(i050 i050Var) {
        switch (this.e) {
            case 1:
                return Collections.EMPTY_SET;
            default:
                return super.v(i050Var);
        }
    }
}
