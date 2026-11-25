package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ib1 extends df1 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib1(List list, byte b) {
        super((Object) list, (byte) 1);
        this.d = b;
    }

    @Override // defpackage.rb1
    public final t33 a0() {
        switch (this.d) {
            case 0:
                return new yz4((List) this.c, (byte) 0);
            case 1:
                return new yz4((List) this.c, (byte) 1);
            case 2:
                return new jsq((List) this.c, (byte) 0);
            case 3:
                return new jsq((List) this.c, (byte) 1);
            default:
                return new bxv((List) this.c);
        }
    }
}
