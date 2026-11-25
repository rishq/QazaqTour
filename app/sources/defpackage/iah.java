package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class iah extends n3 {
    public final k9h f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iah(u8h u8hVar, k9h k9hVar, String str) {
        super(u8hVar, str);
        u8hVar.getClass();
        k9hVar.getClass();
        this.f = k9hVar;
        this.a.add("primitive");
    }

    @Override // defpackage.n3
    public final k9h H(String str) {
        str.getClass();
        if (Intrinsics.f(str, "primitive")) {
            return this.f;
        }
        k530.l("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // defpackage.n3
    public final k9h V() {
        return this.f;
    }

    @Override // defpackage.zk5
    public final int y(emv emvVar) {
        emvVar.getClass();
        return 0;
    }

    public /* synthetic */ iah(u8h u8hVar, k9h k9hVar) {
        this(u8hVar, k9hVar, null);
    }
}
