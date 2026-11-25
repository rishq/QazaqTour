package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ibe extends kbe {
    public final doj d;
    public final zae e;
    public final String f;
    public final boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ibe(bpy bpyVar, String str, String str2, doj dojVar, zae zaeVar, String str3, boolean z, int i) {
        super(bpyVar, str, str2);
        str3 = (i & 32) != 0 ? null : str3;
        z = (i & 64) != 0 ? false : z;
        this.d = dojVar;
        this.e = zaeVar;
        this.f = str3;
        this.g = z;
    }
}
