package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class hoh extends w23 {
    public final /* synthetic */ byte b;
    public final bpy c;
    public final bpy d;
    public final qlo e;
    public final int f;
    public final bpy g;
    public final boolean h;
    public final byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hoh(bpy bpyVar, bpy bpyVar2, qlo qloVar, int i, bpy bpyVar3, boolean z, i1r i1rVar, int i2, byte b) {
        super(bpyVar, qloVar);
        this.b = b;
        this.c = bpyVar;
        this.d = bpyVar2;
        this.e = qloVar;
        this.f = i;
        this.g = bpyVar3;
        this.h = z;
        this.i = i2;
    }

    @Override // defpackage.w23
    public final cpy a() {
        byte b = this.b;
        return this.g;
    }

    @Override // defpackage.w23
    public final int b() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.f;
    }

    @Override // defpackage.w23
    public final boolean d() {
        switch (this.b) {
        }
        return false;
    }

    @Override // defpackage.w23
    public boolean e() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.h;
    }

    @Override // defpackage.w23
    public final boolean f() {
        switch (this.b) {
        }
        return false;
    }

    @Override // defpackage.w23
    public final int g() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.i;
    }

    @Override // defpackage.q2k
    public final qlo getOverlayType() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.e;
    }

    @Override // defpackage.w23
    public final cpy h() {
        byte b = this.b;
        return this.d;
    }

    @Override // defpackage.w23
    public final cpy i() {
        byte b = this.b;
        return this.c;
    }
}
