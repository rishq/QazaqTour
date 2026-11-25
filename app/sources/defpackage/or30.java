package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class or30 extends sy30 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ or30(String str, byte b) {
        super(str);
        this.d = b;
    }

    @Override // defpackage.sy30
    public final b140 a(gi40 gi40Var, List list) {
        byte b = this.d;
        g540 g540Var = b140.p1;
        switch (b) {
            case 0:
                return new ow30(Double.valueOf(0.0d));
            case 1:
                return g540Var;
            case 2:
            case 3:
                return this;
            default:
                return g540Var;
        }
    }
}
