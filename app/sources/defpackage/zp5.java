package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zp5 extends w23 {
    public final bpy b;
    public final bpy c;
    public final qlo d;
    public final int e;
    public final cpy f;
    public final boolean g;
    public final boolean h;
    public final i1r i;
    public final byte j;

    public /* synthetic */ zp5(bpy bpyVar, bpy bpyVar2, qlo qloVar, int i, bpy bpyVar3, i1r i1rVar, int i2, int i3) {
        this(bpyVar, bpyVar2, qloVar, i, (i3 & 32) != 0 ? null : bpyVar3, (i3 & 64) == 0, false, (i3 & 256) != 0 ? null : i1rVar, i2);
    }

    @Override // defpackage.w23
    public final cpy a() {
        return this.f;
    }

    @Override // defpackage.w23
    public final int b() {
        return this.e;
    }

    @Override // defpackage.w23
    public i1r c() {
        return this.i;
    }

    @Override // defpackage.w23
    public final boolean e() {
        return this.g;
    }

    @Override // defpackage.w23
    public final boolean f() {
        return this.h;
    }

    @Override // defpackage.w23
    public final int g() {
        return this.j;
    }

    @Override // defpackage.q2k
    public final qlo getOverlayType() {
        return this.d;
    }

    @Override // defpackage.w23
    public final cpy h() {
        return this.c;
    }

    @Override // defpackage.w23
    public final cpy i() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zp5(bpy bpyVar, bpy bpyVar2, qlo qloVar, int i, cpy cpyVar, boolean z, boolean z2, i1r i1rVar, int i2) {
        super(bpyVar, qloVar);
        this.b = bpyVar;
        this.c = bpyVar2;
        this.d = qloVar;
        this.e = i;
        this.f = cpyVar;
        this.g = z;
        this.h = z2;
        this.i = i1rVar;
        this.j = i2;
    }
}
