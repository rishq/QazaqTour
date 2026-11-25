package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qah extends oah {
    public final List l;
    public final int m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qah(u8h u8hVar, bah bahVar, emv emvVar) {
        super(u8hVar, bahVar, emvVar, (String) null, 24);
        u8hVar.getClass();
        emvVar.getClass();
        List listM0 = CollectionsKt.M0(bahVar.b.keySet());
        this.l = listM0;
        this.m = listM0.size() * 2;
        this.n = -1;
    }

    @Override // defpackage.oah, defpackage.n3
    public final k9h H(String str) {
        str.getClass();
        return this.n % 2 == 0 ? l9h.b(str) : (k9h) sjk.c(str, this.f);
    }

    @Override // defpackage.oah, defpackage.n3
    public final String T(emv emvVar, int i) {
        emvVar.getClass();
        return (String) this.l.get(i / 2);
    }

    @Override // defpackage.n3, defpackage.zk5
    public final void a(emv emvVar) {
        emvVar.getClass();
    }

    @Override // defpackage.oah, defpackage.zk5
    public final int y(emv emvVar) {
        emvVar.getClass();
        int i = this.n;
        if (i >= this.m - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.n = i2;
        return i2;
    }
}
