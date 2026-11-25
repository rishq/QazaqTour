package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x8h implements emv {
    public static final x8h b = new x8h();
    public static final String c = "kotlinx.serialization.json.JsonArray";
    public final /* synthetic */ z42 a;

    public x8h() {
        emv descriptor = o9h.a.getDescriptor();
        descriptor.getClass();
        this.a = new z42(descriptor, (byte) 0);
    }

    @Override // defpackage.emv
    public final al6 b() {
        return aex.v;
    }

    @Override // defpackage.emv
    public final boolean c() {
        return false;
    }

    @Override // defpackage.emv
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // defpackage.emv
    public final int e() {
        return 1;
    }

    @Override // defpackage.emv
    public final String f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.emv
    public final List g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.emv
    public final List getAnnotations() {
        return y9a.b;
    }

    @Override // defpackage.emv
    public final emv h(int i) {
        return this.a.h(i);
    }

    @Override // defpackage.emv
    public final String i() {
        return c;
    }

    @Override // defpackage.emv
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.emv
    public final boolean j(int i) {
        this.a.j(i);
        return false;
    }
}
